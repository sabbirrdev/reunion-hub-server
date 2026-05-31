package com.msrtechnologiesbd.ReUnionHub.base;
import jakarta.servlet.http.HttpServletRequest;
/**
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since September 27, 2025
 * @version 0.0.1
 */
public interface BaseController<B> {
    BaseResponse save(B body, HttpServletRequest request);

    BaseResponse update(B body, HttpServletRequest request);

    BaseResponse delete(B body, HttpServletRequest request);

    BaseResponse getById(Long id, HttpServletRequest request);

    BaseResponse getDropdownList(HttpServletRequest request);
    BaseResponse getAllPageableData(BasePageableRequest basePageableRequest, HttpServletRequest request);
}
