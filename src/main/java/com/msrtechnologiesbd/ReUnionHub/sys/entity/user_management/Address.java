package com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management;
import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AddressType;
import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "sys_address_book")
@Data
public class Address extends BaseEntity {

    @Column(name = "address_type")
    @Enumerated(EnumType.STRING)
    private AddressType addressType;

    @Column(name = "district",nullable = false)
    private String district;
    @Column(name = "police_station",nullable = false)
    private String policeStation;
    @Column(name = "post_office")
    private String postOffice;
    @Column(name = "lat")
    private double lat;
    @Column(name = "lon")
    private double lon;
    @Column(name = "post_code")
    private String postCode;
    @Column(name = "house_no")
    private String houseNo;
    @Column(name = "road_no")
    private String roadNo;
    @Column(name = "address")
    private String address;

}
