package com.msrtechnologiesbd.ReUnionHub.base;

import org.springframework.data.domain.Page;

import java.util.List;
/**
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since September 27, 2025
 * @version 0.0.1
 */
public interface BaseService<M> {
    M save(M obj, Long userId);

    M update(M obj, Long userId);

    boolean delete(M obj, Long userId);

    M getById(Long id, Long userId);
    List<BaseDropdownModel> getDropdownList(Long userId);
    Page<M> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId);

}
