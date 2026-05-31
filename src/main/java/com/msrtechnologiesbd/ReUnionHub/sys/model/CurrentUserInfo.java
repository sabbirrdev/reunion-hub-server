package com.msrtechnologiesbd.ReUnionHub.sys.model;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.ParticipantType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CurrentUserInfo {

    private Long userId;           // Unique ID from AppUser
    private String username;          // Username of the user
    private ParticipantType role;         // SELLER, CUSTOMER, ADMIN, etc.
    private Long userTypeId;
    private String displayName;       // Optional: show user-friendly name

}