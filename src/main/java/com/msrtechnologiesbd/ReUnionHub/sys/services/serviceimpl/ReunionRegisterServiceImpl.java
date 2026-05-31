package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.ReunionRegistrationDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.FeeConfiguration;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.Guest;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.ReunionRegistration;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.AppUser;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.PasswordPolicy;
import com.msrtechnologiesbd.ReUnionHub.sys.model.CalculationResult;
import com.msrtechnologiesbd.ReUnionHub.sys.model.RegisterRequestModel;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.*;
import com.msrtechnologiesbd.ReUnionHub.sys.services.PlatformConfigurationService;
import com.msrtechnologiesbd.ReUnionHub.sys.services.ReunionRegistrationService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.FeeType;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.GuestType;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.ParticipantType;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.RegistrationStatus;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.naming.NameNotFoundException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.USER_TYPE_ID_STUDENT;


@Service
@AllArgsConstructor
public class ReunionRegisterServiceImpl implements ReunionRegistrationService {

    private final PasswordPolicyRepo passwordPolicyRepo;
    private final PasswordEncoder passwordEncoder;
    private final BaseUtils baseUtils;
    private final ModelMapper modelMapper;
    private final ReunionRegistrationRepo reunionRegistrationRepo;
    private final AppUserRepo appUserRepo;
    private final FeeConfigurationRepo feeConfigurationRepo;
    private final PlatformConfigurationRepo platformConfigurationRepo;
    private final PlatformConfigurationService platformConfigurationService;
    private final GuestRepo guestRepo;

    @Override
    @Transactional
    public ReunionRegistrationDto save(RegisterRequestModel obj) {
        // check username already exists
        boolean usernameExists = appUserRepo.findByUsername(obj.getEmail()).isPresent();
        if (usernameExists) { throw new RuntimeException("User already exists");}


        // create app user
        AppUser appUser = generateAppUserEntity(obj.getEmail(), obj.getFullName(), obj.getPassword());
        appUser = appUserRepo.save(appUser);

        // create reunion registration
        ReunionRegistration entity = generateReunionRegistrationEntity(obj);
        entity.setAppUser(appUser);
        // 4. CALCULATION START (NEW PART)
        CalculationResult result = calculateTotal(obj);

        entity.setTotalAmount(result.getTotalAmount());

        entity = reunionRegistrationRepo.save(entity);

        // 5. create guests (NEW)
        createGuests(entity, obj);

        return generateDto(entity);

    }

    @Override
    public Page<ReunionRegistrationDto> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId) {

        Pageable pageable = PageRequest.of(pageableBodyRequest.getPage(), pageableBodyRequest.getSize(), Sort.by(Sort.Direction.DESC, "id"));
        Page<ReunionRegistration> pageData = reunionRegistrationRepo.findAll(pageable);
        return new PageImpl<>(convertEntityListToDtoList(pageData.stream()), pageable, pageData.getTotalElements()
        );
    }

    @Override
    public Page<ReunionRegistrationDto> getPageableMyRegistration(BasePageableRequest pageableBodyRequest, Long userId) {
        Pageable pageable = PageRequest.of(pageableBodyRequest.getPage(), pageableBodyRequest.getSize(), Sort.by(Sort.Direction.DESC, "id"));
        Page<ReunionRegistration> pageData = reunionRegistrationRepo.findByAppUserId(userId,pageable);
        return new PageImpl<>(convertEntityListToDtoList(pageData.stream()), pageable, pageData.getTotalElements()
        );
    }


    private AppUser generateAppUserEntity(String username, String displayName, String password) {
        AppUser entity = new AppUser();
        // Fetch password policy
        PasswordPolicy passwordPolicy = new PasswordPolicy();
        try{
            passwordPolicy = passwordPolicyRepo.findById(1L).orElseThrow(() -> new NameNotFoundException("PasswordPolicy not found with ID 1"));
        }catch(Exception e){
            // Log and handle the error properly
            System.err.println("Error: " + e.getMessage());
        }
        entity.setUsername(username);
        entity.setPassword(passwordEncoder.encode(password));
        entity.setActive(true);
        entity.setPasswordPolicy(passwordPolicy);
        entity.setAppUserType(ParticipantType.STUDENT);
        entity.setUserTypeId(USER_TYPE_ID_STUDENT);
        entity.setDisplayName(displayName);
        entity.setEntryUser(0L);
        entity.setEntryDate(LocalDateTime.now());
        return  entity;
    }
    private ReunionRegistration generateReunionRegistrationEntity(RegisterRequestModel requestModel) {
        ReunionRegistration entity = new ReunionRegistration();
        BeanUtils.copyProperties(requestModel,entity);
        entity.setRegistrationStatus(RegistrationStatus.PENDING);
        entity.setEntryUser(0L);
        entity.setEntryDate(LocalDateTime.now());
        return  entity;
    }

    private ReunionRegistrationDto generateDto(ReunionRegistration entity) {
        return modelMapper.map(entity, ReunionRegistrationDto.class);
    }

    private List<ReunionRegistrationDto> convertEntityListToDtoList(Stream<ReunionRegistration> entityList) {
        return entityList.map(this::generateDto).collect(Collectors.toList());
    }


    private CalculationResult calculateTotal(RegisterRequestModel obj) {

        // Fee config
        BigDecimal studentFee = defaultIfNull(getFeeAmount(FeeType.STUDENT));
        BigDecimal childFee   = defaultIfNull(getFeeAmount(FeeType.CHILD));
        BigDecimal guestFee   = defaultIfNull(getFeeAmount(FeeType.GUEST));

        int childCount = obj.getChildCount() != null ? obj.getChildCount() : 0;
        int guestCount = obj.getGuestCount() != null ? obj.getGuestCount() : 0;

        // Base fee
        BigDecimal base = studentFee;

        // Guest fees
        BigDecimal childTotal = childFee.multiply(BigDecimal.valueOf(childCount));
        BigDecimal guestTotal = guestFee.multiply(BigDecimal.valueOf(guestCount));

        BigDecimal guestTotalAmount = childTotal.add(guestTotal);

        // Subtotal
        BigDecimal subTotal = base.add(guestTotalAmount);

        // Platform fee
        BigDecimal platformFee = defaultIfNull(getPlatformPercentage(subTotal));

        // Final amount
        BigDecimal total = subTotal.add(platformFee);

        return new CalculationResult(
                base,
                guestTotalAmount,
                platformFee,
                total
        );
    }

    private BigDecimal defaultIfNull(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
    private BigDecimal getFeeAmount(FeeType feeType) {
        return feeConfigurationRepo
                .findFeeConfigurationByFeeTypeAndActive(feeType, true)
                .map(FeeConfiguration::getBaseAmount)
                .orElse(BigDecimal.ZERO);
    }
    private BigDecimal getPlatformPercentage(BigDecimal subTotal) {
        return platformConfigurationService.calculatePlatformCharge(subTotal);
    }

    private void createGuests(ReunionRegistration reg, RegisterRequestModel obj) {

        int childCount = obj.getChildCount() != null ? obj.getChildCount() : 0;
        int guestCount = obj.getGuestCount() != null ? obj.getGuestCount() : 0;

        BigDecimal childFee = getFeeAmount(FeeType.CHILD);
        BigDecimal guestFee = getFeeAmount(FeeType.GUEST);

        List<Guest> guests = new ArrayList<>();

        for (int i = 0; i < childCount; i++) {
            Guest g = new Guest();
            g.setRegistration(reg);
            g.setGuestType(GuestType.CHILD);
            g.setName("Child " + (i + 1));
            g.setFee(childFee);
            g.setEntryUser(0L);
            g.setEntryDate(LocalDateTime.now());
            guests.add(g);
        }

        for (int i = 0; i < guestCount; i++) {
            Guest g = new Guest();
            g.setRegistration(reg);
            g.setGuestType(GuestType.PARENT);
            g.setName("GUEST " + (i + 1));
            g.setFee(guestFee);
            g.setEntryUser(0L);
            g.setEntryDate(LocalDateTime.now());
            guests.add(g);
        }

        guestRepo.saveAll(guests);
    }
}
