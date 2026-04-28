package com.campus.express.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class ExpressInboundDTO {

    @NotBlank(message = "快递单号不能为空")
    @Size(min = 5, max = 50, message = "快递单号长度应在5-50个字符之间")
    private String expressNo;

    @NotBlank(message = "快递公司不能为空")
    @Size(max = 50, message = "快递公司名称不能超过50个字符")
    private String expressCompany;

    @Size(max = 50, message = "发件人姓名不能超过50个字符")
    private String senderName;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "发件人手机号格式不正确")
    private String senderPhone;

    @NotBlank(message = "收件人姓名不能为空")
    @Size(max = 50, message = "收件人姓名不能超过50个字符")
    private String receiverName;

    @NotBlank(message = "收件人电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "收件人手机号格式不正确")
    private String receiverPhone;

    @Size(max = 200, message = "收件人地址不能超过200个字符")
    private String receiverAddress;

    private Long courierId;

    @Size(max = 50, message = "快递员姓名不能超过50个字符")
    private String courierName;

    @Size(max = 20, message = "快递类型不能超过20个字符")
    private String packageType;

    private Double weight;

    @Size(max = 20, message = "柜子编号不能超过20个字符")
    private String cabinetNo;

    @Size(max = 500, message = "备注不能超过500个字符")
    private String remarks;

    public String getExpressNo() {
        return expressNo;
    }

    public void setExpressNo(String expressNo) {
        this.expressNo = expressNo;
    }

    public String getExpressCompany() {
        return expressCompany;
    }

    public void setExpressCompany(String expressCompany) {
        this.expressCompany = expressCompany;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getSenderPhone() {
        return senderPhone;
    }

    public void setSenderPhone(String senderPhone) {
        this.senderPhone = senderPhone;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getReceiverPhone() {
        return receiverPhone;
    }

    public void setReceiverPhone(String receiverPhone) {
        this.receiverPhone = receiverPhone;
    }

    public String getReceiverAddress() {
        return receiverAddress;
    }

    public void setReceiverAddress(String receiverAddress) {
        this.receiverAddress = receiverAddress;
    }

    public Long getCourierId() {
        return courierId;
    }

    public void setCourierId(Long courierId) {
        this.courierId = courierId;
    }

    public String getCourierName() {
        return courierName;
    }

    public void setCourierName(String courierName) {
        this.courierName = courierName;
    }

    public String getPackageType() {
        return packageType;
    }

    public void setPackageType(String packageType) {
        this.packageType = packageType;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public String getCabinetNo() {
        return cabinetNo;
    }

    public void setCabinetNo(String cabinetNo) {
        this.cabinetNo = cabinetNo;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
