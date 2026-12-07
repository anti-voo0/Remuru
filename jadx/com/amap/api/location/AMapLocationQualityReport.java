package com.amap.api.location;

import com.amap.api.location.AMapLocationClientOption;
import com.loc.fv;

/* JADX INFO: loaded from: classes3.dex */
public class AMapLocationQualityReport implements Cloneable {
    public static final int GPS_STATUS_MODE_SAVING = 3;
    public static final int GPS_STATUS_NOGPSPERMISSION = 4;
    public static final int GPS_STATUS_NOGPSPROVIDER = 1;
    public static final int GPS_STATUS_OFF = 2;
    public static final int GPS_STATUS_OK = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f71743b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71744c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71745d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71746e = "UNKNOWN";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f71747f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f71748g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AMapLocationClientOption.AMapLocationMode f71742a = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AMapLocationQualityReport m3clone() {
        AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
        try {
            super.clone();
        } catch (Throwable unused) {
        }
        try {
            aMapLocationQualityReport.setGpsStatus(this.f71744c);
            aMapLocationQualityReport.setGPSSatellites(this.f71745d);
            aMapLocationQualityReport.setWifiAble(this.f71743b);
            aMapLocationQualityReport.setNetUseTime(this.f71747f);
            aMapLocationQualityReport.setNetworkType(this.f71746e);
            aMapLocationQualityReport.setLocationMode(this.f71742a);
            aMapLocationQualityReport.setInstallHighDangerMockApp(this.f71748g);
        } catch (Throwable th) {
            fv.a(th, "AMapLocationQualityReport", "clone");
        }
        return aMapLocationQualityReport;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getAdviseMessage() {
        String str;
        String str2;
        StringBuffer stringBuffer = new StringBuffer();
        AMapLocationClientOption.AMapLocationMode aMapLocationMode = this.f71742a;
        if (aMapLocationMode != AMapLocationClientOption.AMapLocationMode.Battery_Saving) {
            int i10 = this.f71744c;
            if (i10 != 0) {
                if (i10 == 1) {
                    str2 = "您的设备没有GPS模块或者GPS模块异常，无法进行GPS定位\n";
                } else if (i10 == 2) {
                    str2 = "您的设备关闭了GPS定位功能，开启GPS定位功能有助于提高定位的精确度\n";
                } else if (i10 == 3) {
                    str2 = "您的设备当前设置的定位模式不包含GPS定位，选择包含GPS模式的定位模式有助于提高定位的精确度\n";
                } else if (i10 == 4) {
                    str2 = "您的设置禁用了GPS定位权限，开启GPS定位权限有助于提高定位的精确度\n";
                }
                stringBuffer.append(str2);
            } else if (aMapLocationMode == AMapLocationClientOption.AMapLocationMode.Device_Sensors && this.f71745d < 4) {
                str2 = "当前GPS信号弱，位置更新可能会延迟\n";
                stringBuffer.append(str2);
            }
        }
        if (this.f71742a != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
            if (!"DISCONNECTED".equals(this.f71746e)) {
                str = "2G".equals(this.f71746e) ? "您的设备网络状态不太好，网络定位可能会有延迟\n" : "您的设备未连接到网络，无法进行网络定位\n";
                if (!this.f71743b) {
                    stringBuffer.append("您的设备WIFI开关已关闭，打开WIFI开关有助于提高定位的成功率\n");
                }
            }
            stringBuffer.append(str);
            if (!this.f71743b) {
            }
        }
        return stringBuffer.toString();
    }

    public int getGPSSatellites() {
        return this.f71745d;
    }

    public int getGPSStatus() {
        return this.f71744c;
    }

    public long getNetUseTime() {
        return this.f71747f;
    }

    public String getNetworkType() {
        return this.f71746e;
    }

    public boolean isInstalledHighDangerMockApp() {
        return this.f71748g;
    }

    public boolean isWifiAble() {
        return this.f71743b;
    }

    public void setGPSSatellites(int i10) {
        this.f71745d = i10;
    }

    public void setGpsStatus(int i10) {
        this.f71744c = i10;
    }

    public void setInstallHighDangerMockApp(boolean z10) {
        this.f71748g = z10;
    }

    public void setLocationMode(AMapLocationClientOption.AMapLocationMode aMapLocationMode) {
        this.f71742a = aMapLocationMode;
    }

    public void setNetUseTime(long j10) {
        this.f71747f = j10;
    }

    public void setNetworkType(String str) {
        this.f71746e = str;
    }

    public void setWifiAble(boolean z10) {
        this.f71743b = z10;
    }
}