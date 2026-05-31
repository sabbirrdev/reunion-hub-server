package com.msrtechnologiesbd.ReUnionHub.sys.controller;

import com.msrtechnologiesbd.ReUnionHub.base.BaseController;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.FeeConfigurationDto;
import com.msrtechnologiesbd.ReUnionHub.sys.services.FeeConfigurationService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.*;

@RestController
@AllArgsConstructor
@RequestMapping(SYSTEM_ADMIN_END_POINT+"fee-configuration")
public class FeeConfigurationController implements BaseController<FeeConfigurationDto> {

    private final BaseUtils baseUtils;
    private final FeeConfigurationService feeConfigurationService;
    private final AuthTokenUtils authTokenUtils;

    @Override
    @PostMapping
    public BaseResponse save(@Valid @RequestBody FeeConfigurationDto body, HttpServletRequest request) {

        try {
            return baseUtils.generateSuccessResponse(feeConfigurationService.save(body, authTokenUtils.getUserIdFromRequest(request)), SAVE_MESSAGE, SAVE_MESSAGE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    @PutMapping
    public BaseResponse update(@Valid @RequestBody FeeConfigurationDto body, HttpServletRequest request) {

        try {
            return baseUtils.generateSuccessResponse(feeConfigurationService.update(body, authTokenUtils.getUserIdFromRequest(request)), SAVE_MESSAGE, SAVE_MESSAGE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    @DeleteMapping
    public BaseResponse delete(@Valid @RequestBody FeeConfigurationDto body, HttpServletRequest request) {

        try {
            return baseUtils.generateSuccessResponse(feeConfigurationService.delete(body, authTokenUtils.getUserIdFromRequest(request)), SAVE_MESSAGE, SAVE_MESSAGE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    public BaseResponse getById(Long id, HttpServletRequest request) {

        try {
            return baseUtils.generateSuccessResponse(feeConfigurationService.getById(id, authTokenUtils.getUserIdFromRequest(request)), PROCESS_COMPLETE, PROCESS_COMPLETE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    public BaseResponse getDropdownList(HttpServletRequest request) {
        return null;
    }

    @Override
    @PutMapping(value = PAGEABLE_DATA_PATH)
    public BaseResponse getAllPageableData(@Valid @RequestBody BasePageableRequest basePageableRequest, HttpServletRequest request) {

        try {
            return baseUtils.generateSuccessResponse(feeConfigurationService.getPageableAllData(basePageableRequest, authTokenUtils.getUserIdFromRequest(request)), PROCESS_COMPLETE, PROCESS_COMPLETE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
}
