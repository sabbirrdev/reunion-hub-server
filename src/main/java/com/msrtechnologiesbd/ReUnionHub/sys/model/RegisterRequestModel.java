package com.msrtechnologiesbd.ReUnionHub.sys.model;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.ParticipantType;
import lombok.Data;

@Data
public class RegisterRequestModel {
    private String fullName;
    private String email;
    private String password;
    private String phone;

    private ParticipantType participantType;

    private Integer batchYear;
    private String departmentName;
    private String bloodGroup;
    private String imgUrl;

    private String profession;
    private String company;

    private String tshirtSize;
    private String foodPreference;
    private Integer guestCount;
    private Integer spouseCount;
    private Integer childCount;
    private String specialNotes;

}
