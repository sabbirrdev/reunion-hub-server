package com.msrtechnologiesbd.ReUnionHub.sys.controller;
import com.msrtechnologiesbd.ReUnionHub.base.BaseController;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.PlatformConfigurationDto;
import com.msrtechnologiesbd.ReUnionHub.sys.services.PlatformConfigurationService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.*;

@RestController
@AllArgsConstructor
@RequestMapping(SYSTEM_ADMIN_END_POINT+"platform-configuration")
public class PlatformConfigurationController implements BaseController<PlatformConfigurationDto> {
    private final BaseUtils baseUtils;
    private final PlatformConfigurationService platformConfigurationService;
    private final AuthTokenUtils authTokenUtils;

    @Override
    @PostMapping
    public BaseResponse save(@Valid @RequestBody PlatformConfigurationDto body, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(platformConfigurationService.save(body, authTokenUtils.getUserIdFromRequest(request)), PROCESS_COMPLETE, PROCESS_COMPLETE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    @PutMapping
    public BaseResponse update(@Valid @RequestBody PlatformConfigurationDto body, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(platformConfigurationService.update(body, authTokenUtils.getUserIdFromRequest(request)), PROCESS_COMPLETE, PROCESS_COMPLETE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    @DeleteMapping
    public BaseResponse delete(@Valid @RequestBody PlatformConfigurationDto body, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(platformConfigurationService.delete(body, authTokenUtils.getUserIdFromRequest(request)), PROCESS_COMPLETE, PROCESS_COMPLETE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    public BaseResponse getById(Long id, HttpServletRequest request) {
        return null;
    }

    @Override
    public BaseResponse getDropdownList(HttpServletRequest request) {
        return null;
    }

    @Override
    @PutMapping(value = PAGEABLE_DATA_PATH)
    public BaseResponse getAllPageableData(@Valid @RequestBody BasePageableRequest basePageableRequest, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(platformConfigurationService.getPageableAllData(basePageableRequest, authTokenUtils.getUserIdFromRequest(request)), PROCESS_COMPLETE, PROCESS_COMPLETE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
}
