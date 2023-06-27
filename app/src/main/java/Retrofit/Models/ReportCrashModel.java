package Retrofit.Models;

public class ReportCrashModel {

    private String appVersionName="";
    private String appVersionCode="";
    private String deviceModel="";
    private String deviceBrand="";
    private String deviceId="";
    private String androidVersionLevel="";
    private String report="";
    private int type= 1;

    public String getAppVersionName() {
        return appVersionName;
    }

    public void setAppVersionName(String appVersionName) {
        this.appVersionName = appVersionName;
    }

    public String getAppVersionCode() {
        return appVersionCode;
    }

    public void setAppVersionCode(String appVersionCode) {
        this.appVersionCode = appVersionCode;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    public String getDeviceBrand() {
        return deviceBrand;
    }

    public void setDeviceBrand(String deviceBrand) {
        this.deviceBrand = deviceBrand;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getAndroidVersionLevel() {
        return androidVersionLevel;
    }

    public void setAndroidVersionLevel(String androidVersionLevel) {
        this.androidVersionLevel = androidVersionLevel;
    }

    public String getReport() {
        return report;
    }

    public void setReport(String report) {
        this.report = report;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
