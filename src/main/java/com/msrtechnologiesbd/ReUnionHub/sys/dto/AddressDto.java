package com.msrtechnologiesbd.ReUnionHub.sys.dto;
import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AddressType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class AddressDto extends BaseDto {
    private AddressType addressType;
    private String district;
    private String policeStation;
    private String postOffice;
    private double lat;
    private double lon;
    private String postCode;
    private String houseNo;
    private String roadNo;
    private String address;
}
