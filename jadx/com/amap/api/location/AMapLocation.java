package com.amap.api.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.loc.fv;
import com.loc.gd;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AMapLocation extends Location implements Parcelable, Cloneable {
    public static final int ERROR_CODE_AIRPLANEMODE_WIFIOFF = 18;
    public static final int ERROR_CODE_FAILURE_AUTH = 7;
    public static final int ERROR_CODE_FAILURE_CELL = 11;
    public static final int ERROR_CODE_FAILURE_COARSE_LOCATION = 20;
    public static final int ERROR_CODE_FAILURE_CONNECTION = 4;
    public static final int ERROR_CODE_FAILURE_INIT = 9;
    public static final int ERROR_CODE_FAILURE_LOCATION = 6;
    public static final int ERROR_CODE_FAILURE_LOCATION_PARAMETER = 3;
    public static final int ERROR_CODE_FAILURE_LOCATION_PERMISSION = 12;
    public static final int ERROR_CODE_FAILURE_NOENOUGHSATELLITES = 14;
    public static final int ERROR_CODE_FAILURE_NOWIFIANDAP = 13;
    public static final int ERROR_CODE_FAILURE_PARSER = 5;
    public static final int ERROR_CODE_FAILURE_SIMULATION_LOCATION = 15;
    public static final int ERROR_CODE_FAILURE_WIFI_INFO = 2;
    public static final int ERROR_CODE_INVALID_PARAMETER = 1;
    public static final int ERROR_CODE_NOCGI_WIFIOFF = 19;
    public static final int ERROR_CODE_NO_COMPENSATION_CACHE = 33;
    public static final int ERROR_CODE_SERVICE_FAIL = 10;
    public static final int ERROR_CODE_UNKNOWN = 8;
    public static final int GPS_ACCURACY_BAD = 0;
    public static final int GPS_ACCURACY_GOOD = 1;
    public static final int GPS_ACCURACY_UNKNOWN = -1;
    public static final int LOCATION_COMPENSATION = 10;
    public static final int LOCATION_SUCCESS = 0;
    public static final int LOCATION_TYPE_AMAP = 7;
    public static final int LOCATION_TYPE_CELL = 6;
    public static final int LOCATION_TYPE_COARSE_LOCATION = 11;
    public static final int LOCATION_TYPE_FAST = 3;
    public static final int LOCATION_TYPE_FIX_CACHE = 4;
    public static final int LOCATION_TYPE_GPS = 1;
    public static final int LOCATION_TYPE_LAST_LOCATION_CACHE = 9;
    public static final int LOCATION_TYPE_NETWORK = 12;
    public static final int LOCATION_TYPE_OFFLINE = 8;
    public static final int LOCATION_TYPE_SAME_REQ = 2;
    public static final int LOCATION_TYPE_WIFI = 5;
    public static final int TRUSTED_LEVEL_BAD = 4;
    public static final int TRUSTED_LEVEL_HIGH = 1;
    public static final int TRUSTED_LEVEL_LOW = 3;
    public static final int TRUSTED_LEVEL_NORMAL = 2;
    private int A;
    private String B;
    private int C;
    private boolean D;
    private String E;
    private boolean F;
    private String G;
    private int H;
    private int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f71682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f71683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    AMapLocationQualityReport f71684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f71687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f71688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f71689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f71690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f71691j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f71692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f71693l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f71694m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f71695n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f71696o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f71697p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f71698q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f71699r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f71700s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double f71701t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private double f71702u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private double f71703v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f71704w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f71705x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Bundle f71706y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f71707z;
    public static final String COORD_TYPE_WGS84 = "WGS84";
    public static final String COORD_TYPE_GCJ02 = "GCJ02";
    public static final Parcelable.Creator<AMapLocation> CREATOR = new Parcelable.Creator<AMapLocation>() { // from class: com.amap.api.location.AMapLocation.1
        private static AMapLocation a(Parcel parcel) {
            AMapLocation aMapLocation = new AMapLocation((Location) Location.CREATOR.createFromParcel(parcel));
            aMapLocation.f71689h = parcel.readString();
            aMapLocation.f71690i = parcel.readString();
            aMapLocation.B = parcel.readString();
            aMapLocation.f71682a = parcel.readString();
            aMapLocation.f71686e = parcel.readString();
            aMapLocation.f71688g = parcel.readString();
            aMapLocation.f71692k = parcel.readString();
            aMapLocation.f71687f = parcel.readString();
            aMapLocation.f71697p = parcel.readInt();
            aMapLocation.f71698q = parcel.readString();
            aMapLocation.f71683b = parcel.readString();
            aMapLocation.F = parcel.readInt() != 0;
            aMapLocation.f71696o = parcel.readInt() != 0;
            aMapLocation.f71701t = parcel.readDouble();
            aMapLocation.f71699r = parcel.readString();
            aMapLocation.f71700s = parcel.readInt();
            aMapLocation.f71702u = parcel.readDouble();
            aMapLocation.D = parcel.readInt() != 0;
            aMapLocation.f71695n = parcel.readString();
            aMapLocation.f71691j = parcel.readString();
            aMapLocation.f71685d = parcel.readString();
            aMapLocation.f71693l = parcel.readString();
            aMapLocation.A = parcel.readInt();
            aMapLocation.C = parcel.readInt();
            aMapLocation.f71694m = parcel.readString();
            aMapLocation.E = parcel.readString();
            aMapLocation.G = parcel.readString();
            aMapLocation.H = parcel.readInt();
            aMapLocation.I = parcel.readInt();
            return aMapLocation;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AMapLocation createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AMapLocation[] newArray(int i10) {
            return a(i10);
        }

        private static AMapLocation[] a(int i10) {
            return new AMapLocation[i10];
        }
    };

    public AMapLocation(Location location) {
        super(location);
        this.f71685d = "";
        this.f71686e = "";
        this.f71687f = "";
        this.f71688g = "";
        this.f71689h = "";
        this.f71690i = "";
        this.f71691j = "";
        this.f71692k = "";
        this.f71693l = "";
        this.f71694m = "";
        this.f71695n = "";
        this.f71696o = true;
        this.f71697p = 0;
        this.f71698q = "success";
        this.f71699r = "";
        this.f71700s = 0;
        this.f71701t = 0.0d;
        this.f71702u = 0.0d;
        this.f71703v = 0.0d;
        this.f71704w = 0.0f;
        this.f71705x = 0.0f;
        this.f71706y = null;
        this.A = 0;
        this.B = "";
        this.C = -1;
        this.D = false;
        this.E = "";
        this.F = false;
        this.f71682a = "";
        this.f71683b = "";
        this.f71684c = new AMapLocationQualityReport();
        this.G = "GCJ02";
        this.H = 1;
        this.f71701t = location.getLatitude();
        this.f71702u = location.getLongitude();
        this.f71703v = location.getAltitude();
        this.f71705x = location.getBearing();
        this.f71704w = location.getSpeed();
        this.f71707z = location.getProvider();
        this.f71706y = location.getExtras() != null ? new Bundle(location.getExtras()) : null;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AMapLocation m1clone() {
        try {
            super.clone();
        } catch (Throwable unused) {
        }
        AMapLocation aMapLocation = new AMapLocation(this);
        try {
            aMapLocation.setLatitude(this.f71701t);
            aMapLocation.setLongitude(this.f71702u);
            aMapLocation.setAdCode(this.f71689h);
            aMapLocation.setAddress(this.f71690i);
            aMapLocation.setAoiName(this.B);
            aMapLocation.setBuildingId(this.f71682a);
            aMapLocation.setCity(this.f71686e);
            aMapLocation.setCityCode(this.f71688g);
            aMapLocation.setCountry(this.f71692k);
            aMapLocation.setDistrict(this.f71687f);
            aMapLocation.setErrorCode(this.f71697p);
            aMapLocation.setErrorInfo(this.f71698q);
            aMapLocation.setFloor(this.f71683b);
            aMapLocation.setFixLastLocation(this.F);
            aMapLocation.setOffset(this.f71696o);
            aMapLocation.setLocationDetail(this.f71699r);
            aMapLocation.setLocationType(this.f71700s);
            aMapLocation.setMock(this.D);
            aMapLocation.setNumber(this.f71695n);
            aMapLocation.setPoiName(this.f71691j);
            aMapLocation.setProvince(this.f71685d);
            aMapLocation.setRoad(this.f71693l);
            aMapLocation.setSatellites(this.A);
            aMapLocation.setGpsAccuracyStatus(this.C);
            aMapLocation.setStreet(this.f71694m);
            aMapLocation.setDescription(this.E);
            aMapLocation.setExtras(getExtras());
            AMapLocationQualityReport aMapLocationQualityReport = this.f71684c;
            if (aMapLocationQualityReport != null) {
                aMapLocation.setLocationQualityReport(aMapLocationQualityReport.m3clone());
            }
            aMapLocation.setCoordType(this.G);
            aMapLocation.setTrustedLevel(this.H);
            aMapLocation.setConScenario(this.I);
        } catch (Throwable th) {
            fv.a(th, "AMapLocation", "clone");
        }
        return aMapLocation;
    }

    @Override // android.location.Location, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.location.Location
    public float getAccuracy() {
        return super.getAccuracy();
    }

    public String getAdCode() {
        return this.f71689h;
    }

    public String getAddress() {
        return this.f71690i;
    }

    @Override // android.location.Location
    public double getAltitude() {
        return this.f71703v;
    }

    public String getAoiName() {
        return this.B;
    }

    @Override // android.location.Location
    public float getBearing() {
        return this.f71705x;
    }

    public String getBuildingId() {
        return this.f71682a;
    }

    public String getCity() {
        return this.f71686e;
    }

    public String getCityCode() {
        return this.f71688g;
    }

    public int getConScenario() {
        return this.I;
    }

    public String getCoordType() {
        return this.G;
    }

    public String getCountry() {
        return this.f71692k;
    }

    public String getDescription() {
        return this.E;
    }

    public String getDistrict() {
        return this.f71687f;
    }

    public int getErrorCode() {
        return this.f71697p;
    }

    public String getErrorInfo() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f71698q);
        if (this.f71697p != 0) {
            sb2.append(" 请到http://lbs.amap.com/api/android-location-sdk/guide/utilities/errorcode/查看错误码说明");
            sb2.append(",错误详细信息:" + this.f71699r);
        }
        return sb2.toString();
    }

    @Override // android.location.Location
    public Bundle getExtras() {
        return this.f71706y;
    }

    public String getFloor() {
        return this.f71683b;
    }

    public int getGpsAccuracyStatus() {
        return this.C;
    }

    @Override // android.location.Location
    public double getLatitude() {
        return this.f71701t;
    }

    public String getLocationDetail() {
        return this.f71699r;
    }

    public AMapLocationQualityReport getLocationQualityReport() {
        return this.f71684c;
    }

    public int getLocationType() {
        return this.f71700s;
    }

    @Override // android.location.Location
    public double getLongitude() {
        return this.f71702u;
    }

    public String getPoiName() {
        return this.f71691j;
    }

    @Override // android.location.Location
    public String getProvider() {
        return this.f71707z;
    }

    public String getProvince() {
        return this.f71685d;
    }

    public String getRoad() {
        return this.f71693l;
    }

    public int getSatellites() {
        return this.A;
    }

    @Override // android.location.Location
    public float getSpeed() {
        return this.f71704w;
    }

    public String getStreet() {
        return this.f71694m;
    }

    public String getStreetNum() {
        return this.f71695n;
    }

    public int getTrustedLevel() {
        return this.H;
    }

    public boolean isFixLastLocation() {
        return this.F;
    }

    @Override // android.location.Location
    public boolean isMock() {
        return this.D;
    }

    public boolean isOffset() {
        return this.f71696o;
    }

    public void setAdCode(String str) {
        this.f71689h = str;
    }

    public void setAddress(String str) {
        this.f71690i = str;
    }

    @Override // android.location.Location
    public void setAltitude(double d10) {
        super.setAltitude(d10);
        this.f71703v = d10;
    }

    public void setAoiName(String str) {
        this.B = str;
    }

    @Override // android.location.Location
    public void setBearing(float f10) {
        super.setBearing(f10);
        while (f10 < 0.0f) {
            f10 += 360.0f;
        }
        while (f10 >= 360.0f) {
            f10 -= 360.0f;
        }
        this.f71705x = f10;
    }

    public void setBuildingId(String str) {
        this.f71682a = str;
    }

    public void setCity(String str) {
        this.f71686e = str;
    }

    public void setCityCode(String str) {
        this.f71688g = str;
    }

    public void setConScenario(int i10) {
        this.I = i10;
    }

    public void setCoordType(String str) {
        this.G = str;
    }

    public void setCountry(String str) {
        this.f71692k = str;
    }

    public void setDescription(String str) {
        this.E = str;
    }

    public void setDistrict(String str) {
        this.f71687f = str;
    }

    public void setErrorCode(int i10) {
        if (this.f71697p != 0) {
            return;
        }
        this.f71698q = gd.a(i10);
        this.f71697p = i10;
    }

    public void setErrorInfo(String str) {
        this.f71698q = str;
    }

    @Override // android.location.Location
    public void setExtras(Bundle bundle) {
        super.setExtras(bundle);
        this.f71706y = bundle == null ? null : new Bundle(bundle);
    }

    public void setFixLastLocation(boolean z10) {
        this.F = z10;
    }

    public void setFloor(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = str.replace("F", "");
            try {
                Integer.parseInt(str);
            } catch (Throwable th) {
                fv.a(th, "AmapLoc", "setFloor");
                str = null;
            }
        }
        this.f71683b = str;
    }

    public void setGpsAccuracyStatus(int i10) {
        this.C = i10;
    }

    @Override // android.location.Location
    public void setLatitude(double d10) {
        this.f71701t = d10;
    }

    public void setLocationDetail(String str) {
        this.f71699r = str;
    }

    public void setLocationQualityReport(AMapLocationQualityReport aMapLocationQualityReport) {
        if (aMapLocationQualityReport == null) {
            return;
        }
        this.f71684c = aMapLocationQualityReport;
    }

    public void setLocationType(int i10) {
        this.f71700s = i10;
    }

    @Override // android.location.Location
    public void setLongitude(double d10) {
        this.f71702u = d10;
    }

    @Override // android.location.Location
    public void setMock(boolean z10) {
        this.D = z10;
    }

    public void setNumber(String str) {
        this.f71695n = str;
    }

    public void setOffset(boolean z10) {
        this.f71696o = z10;
    }

    public void setPoiName(String str) {
        this.f71691j = str;
    }

    @Override // android.location.Location
    public void setProvider(String str) {
        super.setProvider(str);
        this.f71707z = str;
    }

    public void setProvince(String str) {
        this.f71685d = str;
    }

    public void setRoad(String str) {
        this.f71693l = str;
    }

    public void setSatellites(int i10) {
        this.A = i10;
    }

    @Override // android.location.Location
    public void setSpeed(float f10) {
        super.setSpeed(f10);
        this.f71704w = f10;
    }

    public void setStreet(String str) {
        this.f71694m = str;
    }

    public void setTrustedLevel(int i10) {
        this.H = i10;
    }

    public JSONObject toJson(int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return jSONObject;
                    }
                }
                jSONObject.put("provider", getProvider());
                jSONObject.put("lon", getLongitude());
                jSONObject.put("lat", getLatitude());
                jSONObject.put("accuracy", getAccuracy());
                jSONObject.put("isOffset", this.f71696o);
                jSONObject.put("isFixLastLocation", this.F);
                jSONObject.put("coordType", this.G);
                return jSONObject;
            }
            try {
                jSONObject.put("altitude", getAltitude());
                jSONObject.put("speed", getSpeed());
                jSONObject.put("bearing", getBearing());
            } catch (Throwable unused) {
            }
            jSONObject.put("citycode", this.f71688g);
            jSONObject.put("adcode", this.f71689h);
            jSONObject.put("country", this.f71692k);
            jSONObject.put("province", this.f71685d);
            jSONObject.put("city", this.f71686e);
            jSONObject.put("district", this.f71687f);
            jSONObject.put("road", this.f71693l);
            jSONObject.put("street", this.f71694m);
            jSONObject.put("number", this.f71695n);
            jSONObject.put("poiname", this.f71691j);
            jSONObject.put("errorCode", this.f71697p);
            jSONObject.put("errorInfo", this.f71698q);
            jSONObject.put("locationType", this.f71700s);
            jSONObject.put("locationDetail", this.f71699r);
            jSONObject.put("aoiname", this.B);
            jSONObject.put("address", this.f71690i);
            jSONObject.put("poiid", this.f71682a);
            jSONObject.put("floor", this.f71683b);
            jSONObject.put("description", this.E);
            jSONObject.put("time", getTime());
            jSONObject.put("provider", getProvider());
            jSONObject.put("lon", getLongitude());
            jSONObject.put("lat", getLatitude());
            jSONObject.put("accuracy", getAccuracy());
            jSONObject.put("isOffset", this.f71696o);
            jSONObject.put("isFixLastLocation", this.F);
            jSONObject.put("coordType", this.G);
            return jSONObject;
        } catch (Throwable th) {
            fv.a(th, "AmapLoc", "toStr");
            return null;
        }
    }

    public String toStr() {
        return toStr(1);
    }

    @Override // android.location.Location
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("latitude=" + this.f71701t + "#");
            stringBuffer.append("longitude=" + this.f71702u + "#");
            stringBuffer.append("province=" + this.f71685d + "#");
            stringBuffer.append("coordType=" + this.G + "#");
            stringBuffer.append("city=" + this.f71686e + "#");
            stringBuffer.append("district=" + this.f71687f + "#");
            stringBuffer.append("cityCode=" + this.f71688g + "#");
            stringBuffer.append("adCode=" + this.f71689h + "#");
            stringBuffer.append("address=" + this.f71690i + "#");
            stringBuffer.append("country=" + this.f71692k + "#");
            stringBuffer.append("road=" + this.f71693l + "#");
            stringBuffer.append("poiName=" + this.f71691j + "#");
            stringBuffer.append("street=" + this.f71694m + "#");
            stringBuffer.append("streetNum=" + this.f71695n + "#");
            stringBuffer.append("aoiName=" + this.B + "#");
            stringBuffer.append("poiid=" + this.f71682a + "#");
            stringBuffer.append("floor=" + this.f71683b + "#");
            stringBuffer.append("errorCode=" + this.f71697p + "#");
            stringBuffer.append("errorInfo=" + this.f71698q + "#");
            stringBuffer.append("locationDetail=" + this.f71699r + "#");
            stringBuffer.append("description=" + this.E + "#");
            stringBuffer.append("locationType=" + this.f71700s + "#");
            StringBuilder sb2 = new StringBuilder("conScenario=");
            sb2.append(this.I);
            stringBuffer.append(sb2.toString());
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    @Override // android.location.Location, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        try {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f71689h);
            parcel.writeString(this.f71690i);
            parcel.writeString(this.B);
            parcel.writeString(this.f71682a);
            parcel.writeString(this.f71686e);
            parcel.writeString(this.f71688g);
            parcel.writeString(this.f71692k);
            parcel.writeString(this.f71687f);
            parcel.writeInt(this.f71697p);
            parcel.writeString(this.f71698q);
            parcel.writeString(this.f71683b);
            parcel.writeInt(this.F ? 1 : 0);
            parcel.writeInt(this.f71696o ? 1 : 0);
            parcel.writeDouble(this.f71701t);
            parcel.writeString(this.f71699r);
            parcel.writeInt(this.f71700s);
            parcel.writeDouble(this.f71702u);
            parcel.writeInt(this.D ? 1 : 0);
            parcel.writeString(this.f71695n);
            parcel.writeString(this.f71691j);
            parcel.writeString(this.f71685d);
            parcel.writeString(this.f71693l);
            parcel.writeInt(this.A);
            parcel.writeInt(this.C);
            parcel.writeString(this.f71694m);
            parcel.writeString(this.E);
            parcel.writeString(this.G);
            parcel.writeInt(this.H);
            parcel.writeInt(this.I);
        } catch (Throwable th) {
            fv.a(th, "AMapLocation", "writeToParcel");
        }
    }

    public AMapLocation(String str) {
        super(str);
        this.f71685d = "";
        this.f71686e = "";
        this.f71687f = "";
        this.f71688g = "";
        this.f71689h = "";
        this.f71690i = "";
        this.f71691j = "";
        this.f71692k = "";
        this.f71693l = "";
        this.f71694m = "";
        this.f71695n = "";
        this.f71696o = true;
        this.f71697p = 0;
        this.f71698q = "success";
        this.f71699r = "";
        this.f71700s = 0;
        this.f71701t = 0.0d;
        this.f71702u = 0.0d;
        this.f71703v = 0.0d;
        this.f71704w = 0.0f;
        this.f71705x = 0.0f;
        this.f71706y = null;
        this.A = 0;
        this.B = "";
        this.C = -1;
        this.D = false;
        this.E = "";
        this.F = false;
        this.f71682a = "";
        this.f71683b = "";
        this.f71684c = new AMapLocationQualityReport();
        this.G = "GCJ02";
        this.H = 1;
        this.f71707z = str;
    }

    public String toStr(int i10) {
        JSONObject json;
        try {
            json = toJson(i10);
        } catch (Throwable th) {
            fv.a(th, "AMapLocation", "toStr part2");
            json = null;
        }
        if (json == null) {
            return null;
        }
        return json.toString();
    }
}