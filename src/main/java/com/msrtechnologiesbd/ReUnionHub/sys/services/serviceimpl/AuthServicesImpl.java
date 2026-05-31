package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.*;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.Address;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.AppUser;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.PasswordPolicy;
import com.msrtechnologiesbd.ReUnionHub.sys.model.AuthResponseModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.CustomUserDetails;
import com.msrtechnologiesbd.ReUnionHub.sys.model.LoginRequestModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.RegisterRequestModel;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.AppUserRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.PasswordPolicyRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.AuthService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.ParticipantType;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import javax.naming.NameNotFoundException;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.USER_TYPE_ID_STUDENT;
import static com.msrtechnologiesbd.ReUnionHub.sys.utils.AddressType.SHOP_ADDRESS;

@Service
public class AuthServicesImpl implements AuthService {

    @Autowired
    private AppUserRepo  appUserRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private BaseUtils baseUtils;

    @Autowired
    private PasswordPolicyRepo passwordPolicyRepo;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private AuthTokenUtils authTokenUtils;
    @Value("${app-jwt-expiration-milliseconds}")
    private long expiration;


    @Override
    public AuthResponseModel signIn(LoginRequestModel loginRequestModel) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestModel.getUsername(),
                        loginRequestModel.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        RefreshTokenDto refreshTokenDto = authTokenUtils.generateRefreshToken(loginRequestModel.getUsername());

        return   AuthResponseModel.builder()
                .accessToken(authTokenUtils.generateJWTToken(authentication))
                .refreshToken(refreshTokenDto.getRefreshToken())
                .appUserType(userDetails.getAppUserType())
                .userTypeId(userDetails.getUserTypeId())
                .loginExpierDuration(expiration)
                .build();
    }

    @Override
    public AuthResponseModel signUp(RegisterRequestModel registerRequestModel) {
        AppUser newUser = generateAppUserEntity(registerRequestModel.getEmail(),registerRequestModel.getFullName(),registerRequestModel.getPassword());
        appUserRepo.save(newUser);
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(registerRequestModel.getEmail(), registerRequestModel.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Authenticate User
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        RefreshTokenDto refreshTokenDto = authTokenUtils.generateRefreshToken(registerRequestModel.getEmail());
        return   AuthResponseModel.builder()
                .accessToken(authTokenUtils.generateJWTToken(authentication))
                .refreshToken(refreshTokenDto.getRefreshToken())
                .appUserType(userDetails.getAppUserType())
                .userTypeId(userDetails.getUserTypeId())
                .loginExpierDuration(expiration)
                .build();
    }

    private AppUser generateAppUserEntity(String username,String displayName, String password) {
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
        baseUtils.setEntryUserInfo(entity);
        entity.setEntryUser(0L);
        return  entity;
    }

    private Address generateAddressEntity(AddressDto addressDto) {
        Address entity = new Address();
        BeanUtils.copyProperties(addressDto, entity);
        entity.setAddressType(SHOP_ADDRESS);
        baseUtils.setEntryUserInfo(entity);
        entity.setEntryUser(0L);
        return  entity;
    }



}
