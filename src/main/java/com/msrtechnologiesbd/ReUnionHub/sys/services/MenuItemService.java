package com.msrtechnologiesbd.ReUnionHub.sys.services;//package com.msrtechnologiesbd.ReUnionHub.sys.services;
import com.msrtechnologiesbd.ReUnionHub.base.BaseDropdownModel;
import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.MenuItemDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.MenuItem;


import java.util.List;

public interface MenuItemService extends BaseService<MenuItemDto> {
    List<MenuItem> getByAppUserId(Long appUserId);

    List<BaseDropdownModel> getDropdownListByMenuType(String menuTypeString, Long userId);

    List<BaseDropdownModel> getModuleList(Long userId);

//     List<MenuItemDto> getAuthorizedReportList(Integer userId, Integer moduleId);
//
//    List<MenuItem> getPageByAppUserId(Integer appUserId, int userId);


}
