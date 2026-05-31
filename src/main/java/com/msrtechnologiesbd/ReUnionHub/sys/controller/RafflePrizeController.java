package com.msrtechnologiesbd.ReUnionHub.sys.controller;

import com.msrtechnologiesbd.ReUnionHub.base.BaseController;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RafflePrizeDto;
import com.msrtechnologiesbd.ReUnionHub.sys.services.RafflePrizeService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.*;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.DELETE_MESSAGE_BN;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.DELETE_MESSAGE_FAILED;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.DELETE_MESSAGE_FAILED_BN;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.EXTERNAL_MEDIA_TYPE;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.GET_OBJECT_BY_ID;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.OBJECT_ID;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.PAGEABLE_DATA_PATH;

@RestController
@AllArgsConstructor
@RequestMapping(SYSTEM_ADMIN_END_POINT+"raffle-prize")
public class RafflePrizeController implements BaseController<RafflePrizeDto> {
    private final BaseUtils baseUtils;
    private final RafflePrizeService rafflePrizeService;
    private final AuthTokenUtils authTokenUtils;

    @Override
    @PostMapping()
    public BaseResponse save(@Valid @RequestBody RafflePrizeDto body, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(rafflePrizeService.save(body, authTokenUtils.getUserIdFromRequest(request)), SAVE_MESSAGE, SAVE_MESSAGE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    @PutMapping
    public BaseResponse update(@Valid @RequestBody RafflePrizeDto body, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(rafflePrizeService.update(body, authTokenUtils.getUserIdFromRequest(request)), SAVE_MESSAGE, SAVE_MESSAGE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
    @Override
    @DeleteMapping
    public BaseResponse delete(@Valid @RequestBody RafflePrizeDto body, HttpServletRequest request) {
        try {
            if (rafflePrizeService.delete(body, authTokenUtils.getUserIdFromRequest(request))) {
                return baseUtils.generateSuccessResponse(null, DELETE_MESSAGE, DELETE_MESSAGE_BN);
            } else {
                return baseUtils.generateSuccessResponse(null, DELETE_MESSAGE_FAILED, DELETE_MESSAGE_FAILED_BN);
            }
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    @GetMapping(value = GET_OBJECT_BY_ID, produces = EXTERNAL_MEDIA_TYPE)
    public BaseResponse getById(@PathVariable(OBJECT_ID) Long id, HttpServletRequest request) {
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
            return baseUtils.generateSuccessResponse(rafflePrizeService.getPageableAllData(basePageableRequest,authTokenUtils.getUserIdFromRequest(request)));
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
}
