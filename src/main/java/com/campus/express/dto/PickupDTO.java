package com.campus.express.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class PickupDTO {

    @NotBlank(message = "快递单号不能为空")
    @Size(min = 5, max = 50, message = "快递单号长度应在5-50个字符之间")
    private String expressNo;

    @NotBlank(message = "取件码不能为空")
    @Pattern(regexp = "^\\d{6}$", message = "取件码必须是6位数字")
    private String pickupCode;

    public String getExpressNo() {
        return expressNo;
    }

    public void setExpressNo(String expressNo) {
        this.expressNo = expressNo;
    }

    public String getPickupCode() {
        return pickupCode;
    }

    public void setPickupCode(String pickupCode) {
        this.pickupCode = pickupCode;
    }
}
