package com.AgileSof.Shield.Dto;

public class AvengerDto {
    private Long avengerNo;

    private String avengerName;

    private String avengerStatus;

    public Long getAvengerNo() {
        return avengerNo;
    }

    public void setAvengerNo(Long avengerNo) {
        this.avengerNo = avengerNo;
    }

    public String getAvengerName() {
        return avengerName;
    }

    public void setAvengerName(String avengerName) {
        this.avengerName = avengerName;
    }

    public String getAvengerStatus() {
        return avengerStatus;
    }

    public void setAvengerStatus(String avengerStatus) {
        this.avengerStatus = avengerStatus;
    }

    public AvengerDto(Long avengerNo, String avengerName, String avengerStatus) {
        this.avengerNo = avengerNo;
        this.avengerName = avengerName;
        this.avengerStatus = avengerStatus;
    }

    public AvengerDto() {
    }

    @Override
    public String toString() {
        return "AvengerDto{" +
                "avengerNo=" + avengerNo +
                ", avengerName='" + avengerName + '\'' +
                ", avengerStatus=" + avengerStatus +
                '}';
    }
}
