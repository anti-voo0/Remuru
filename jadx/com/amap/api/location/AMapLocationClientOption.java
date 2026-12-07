package com.amap.api.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.loc.fv;

/* JADX INFO: loaded from: classes3.dex */
public class AMapLocationClientOption implements Parcelable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f71711d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f71712e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f71713f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f71714g = 4;
    private boolean A;
    private int B;
    private int C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private float H;
    private AMapLocationPurpose I;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f71716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f71717c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f71718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f71719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f71720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f71721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f71722l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f71723m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f71724n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AMapLocationMode f71725o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f71726q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f71727r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f71728s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f71729t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f71730u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f71731v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f71732w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f71733x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f71734y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private GeoLanguage f71735z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static AMapLocationProtocol f71715p = AMapLocationProtocol.HTTP;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f71710a = "";
    public static final Parcelable.Creator<AMapLocationClientOption> CREATOR = new Parcelable.Creator<AMapLocationClientOption>() { // from class: com.amap.api.location.AMapLocationClientOption.1
        private static AMapLocationClientOption a(Parcel parcel) {
            return new AMapLocationClientOption(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AMapLocationClientOption createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AMapLocationClientOption[] newArray(int i10) {
            return a(i10);
        }

        private static AMapLocationClientOption[] a(int i10) {
            return new AMapLocationClientOption[i10];
        }
    };
    public static boolean OPEN_ALWAYS_SCAN_WIFI = true;
    public static long SCAN_WIFI_INTERVAL = 30000;

    /* JADX INFO: renamed from: com.amap.api.location.AMapLocationClientOption$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f71736a;

        static {
            int[] iArr = new int[AMapLocationPurpose.values().length];
            f71736a = iArr;
            try {
                iArr[AMapLocationPurpose.SignIn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71736a[AMapLocationPurpose.Transport.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71736a[AMapLocationPurpose.Sport.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum AMapLocationMode {
        Battery_Saving,
        Device_Sensors,
        Hight_Accuracy
    }

    public enum AMapLocationProtocol {
        HTTP(0),
        HTTPS(1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f71739a;

        AMapLocationProtocol(int i10) {
            this.f71739a = i10;
        }

        public final int getValue() {
            return this.f71739a;
        }
    }

    public enum AMapLocationPurpose {
        SignIn,
        Transport,
        Sport
    }

    public enum GeoLanguage {
        DEFAULT,
        ZH,
        EN
    }

    public AMapLocationClientOption() {
        this.f71718h = 2000L;
        this.f71719i = fv.f92467i;
        this.f71720j = false;
        this.f71721k = true;
        this.f71722l = true;
        this.f71723m = true;
        this.f71724n = true;
        this.f71725o = AMapLocationMode.Hight_Accuracy;
        this.f71726q = false;
        this.f71727r = false;
        this.f71728s = true;
        this.f71729t = true;
        this.f71730u = false;
        this.f71731v = false;
        this.f71732w = true;
        this.f71733x = 30000L;
        this.f71734y = 30000L;
        this.f71735z = GeoLanguage.DEFAULT;
        this.A = false;
        this.B = 1500;
        this.C = 21600000;
        this.D = false;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = 0.0f;
        this.I = null;
        this.f71716b = false;
        this.f71717c = null;
    }

    private AMapLocationClientOption a(AMapLocationClientOption aMapLocationClientOption) {
        this.f71718h = aMapLocationClientOption.f71718h;
        this.f71720j = aMapLocationClientOption.f71720j;
        this.f71725o = aMapLocationClientOption.f71725o;
        this.f71721k = aMapLocationClientOption.f71721k;
        this.f71726q = aMapLocationClientOption.f71726q;
        this.f71727r = aMapLocationClientOption.f71727r;
        this.D = aMapLocationClientOption.D;
        this.f71722l = aMapLocationClientOption.f71722l;
        this.f71723m = aMapLocationClientOption.f71723m;
        this.f71719i = aMapLocationClientOption.f71719i;
        this.f71728s = aMapLocationClientOption.f71728s;
        this.f71729t = aMapLocationClientOption.f71729t;
        this.f71730u = aMapLocationClientOption.f71730u;
        this.f71731v = aMapLocationClientOption.isSensorEnable();
        this.f71732w = aMapLocationClientOption.isWifiScan();
        this.f71733x = aMapLocationClientOption.f71733x;
        setLocationProtocol(aMapLocationClientOption.getLocationProtocol());
        this.f71735z = aMapLocationClientOption.f71735z;
        setDownloadCoordinateConvertLibrary(isDownloadCoordinateConvertLibrary());
        this.H = aMapLocationClientOption.H;
        this.I = aMapLocationClientOption.I;
        setOpenAlwaysScanWifi(isOpenAlwaysScanWifi());
        setScanWifiInterval(aMapLocationClientOption.getScanWifiInterval());
        this.f71734y = aMapLocationClientOption.f71734y;
        this.C = aMapLocationClientOption.getCacheTimeOut();
        this.A = aMapLocationClientOption.getCacheCallBack();
        this.B = aMapLocationClientOption.getCacheCallBackTime();
        this.E = aMapLocationClientOption.isSelfStartServiceEnable();
        this.F = aMapLocationClientOption.isNoLocReqCgiEnable();
        this.G = aMapLocationClientOption.isSysNetworkLocEnable();
        return this;
    }

    public static String getAPIKEY() {
        return f71710a;
    }

    public static boolean isDownloadCoordinateConvertLibrary() {
        return false;
    }

    public static boolean isOpenAlwaysScanWifi() {
        return OPEN_ALWAYS_SCAN_WIFI;
    }

    public static void setDownloadCoordinateConvertLibrary(boolean z10) {
    }

    public static void setLocationProtocol(AMapLocationProtocol aMapLocationProtocol) {
        f71715p = aMapLocationProtocol;
    }

    public static void setOpenAlwaysScanWifi(boolean z10) {
        OPEN_ALWAYS_SCAN_WIFI = z10;
    }

    public static void setScanWifiInterval(long j10) {
        SCAN_WIFI_INTERVAL = j10;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AMapLocationClientOption m2clone() {
        try {
            super.clone();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return new AMapLocationClientOption().a(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean getCacheCallBack() {
        return this.A;
    }

    public int getCacheCallBackTime() {
        return this.B;
    }

    public int getCacheTimeOut() {
        return this.C;
    }

    public float getDeviceModeDistanceFilter() {
        return this.H;
    }

    public GeoLanguage getGeoLanguage() {
        return this.f71735z;
    }

    public long getGpsFirstTimeout() {
        return this.f71734y;
    }

    public long getHttpTimeOut() {
        return this.f71719i;
    }

    public long getInterval() {
        return this.f71718h;
    }

    public long getLastLocationLifeCycle() {
        return this.f71733x;
    }

    public AMapLocationMode getLocationMode() {
        return this.f71725o;
    }

    public AMapLocationProtocol getLocationProtocol() {
        return f71715p;
    }

    public AMapLocationPurpose getLocationPurpose() {
        return this.I;
    }

    public long getScanWifiInterval() {
        return SCAN_WIFI_INTERVAL;
    }

    public boolean isBeidouFirst() {
        return this.D;
    }

    public boolean isGpsFirst() {
        return this.f71727r;
    }

    public boolean isKillProcess() {
        return this.f71726q;
    }

    public boolean isLocationCacheEnable() {
        return this.f71729t;
    }

    public boolean isMockEnable() {
        return this.f71721k;
    }

    public boolean isNeedAddress() {
        return this.f71722l;
    }

    public boolean isNoLocReqCgiEnable() {
        return this.F;
    }

    public boolean isOffset() {
        return this.f71728s;
    }

    public boolean isOnceLocation() {
        return this.f71720j;
    }

    public boolean isOnceLocationLatest() {
        return this.f71730u;
    }

    public boolean isSelfStartServiceEnable() {
        return this.E;
    }

    public boolean isSensorEnable() {
        return this.f71731v;
    }

    public boolean isSysNetworkLocEnable() {
        return this.G;
    }

    public boolean isWifiActiveScan() {
        return this.f71723m;
    }

    public boolean isWifiScan() {
        return this.f71732w;
    }

    public AMapLocationClientOption setBeidouFirst(boolean z10) {
        this.D = z10;
        return this;
    }

    public void setCacheCallBack(boolean z10) {
        this.A = z10;
    }

    public void setCacheCallBackTime(int i10) {
        this.B = i10;
    }

    public void setCacheTimeOut(int i10) {
        this.C = i10;
    }

    public AMapLocationClientOption setDeviceModeDistanceFilter(float f10) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        this.H = f10;
        return this;
    }

    public AMapLocationClientOption setGeoLanguage(GeoLanguage geoLanguage) {
        this.f71735z = geoLanguage;
        return this;
    }

    public AMapLocationClientOption setGpsFirst(boolean z10) {
        this.f71727r = z10;
        return this;
    }

    public AMapLocationClientOption setGpsFirstTimeout(long j10) {
        if (j10 < 5000) {
            j10 = 5000;
        }
        if (j10 > 30000) {
            j10 = 30000;
        }
        this.f71734y = j10;
        return this;
    }

    public AMapLocationClientOption setHttpTimeOut(long j10) {
        this.f71719i = j10;
        return this;
    }

    public AMapLocationClientOption setInterval(long j10) {
        if (j10 <= 800) {
            j10 = 800;
        }
        this.f71718h = j10;
        return this;
    }

    public AMapLocationClientOption setKillProcess(boolean z10) {
        this.f71726q = z10;
        return this;
    }

    public AMapLocationClientOption setLastLocationLifeCycle(long j10) {
        this.f71733x = j10;
        return this;
    }

    public AMapLocationClientOption setLocationCacheEnable(boolean z10) {
        this.f71729t = z10;
        return this;
    }

    public AMapLocationClientOption setLocationMode(AMapLocationMode aMapLocationMode) {
        this.f71725o = aMapLocationMode;
        return this;
    }

    public AMapLocationClientOption setLocationPurpose(AMapLocationPurpose aMapLocationPurpose) {
        this.I = aMapLocationPurpose;
        if (aMapLocationPurpose != null) {
            int i10 = AnonymousClass2.f71736a[aMapLocationPurpose.ordinal()];
            if (i10 == 1) {
                this.f71725o = AMapLocationMode.Hight_Accuracy;
                this.f71720j = true;
                this.f71730u = true;
                this.f71727r = false;
                this.D = false;
                this.f71721k = false;
                this.f71732w = true;
                this.E = true;
                this.F = true;
                this.G = true;
                int i11 = f71711d;
                int i12 = f71712e;
                if ((i11 & i12) == 0) {
                    this.f71716b = true;
                    f71711d = i11 | i12;
                    this.f71717c = "signin";
                }
            } else {
                if (i10 == 2) {
                    int i13 = f71711d;
                    int i14 = f71713f;
                    if ((i13 & i14) == 0) {
                        this.f71716b = true;
                        f71711d = i13 | i14;
                        this.f71717c = "transport";
                    }
                    this.f71725o = AMapLocationMode.Hight_Accuracy;
                    this.f71720j = false;
                    this.f71730u = false;
                    this.f71727r = true;
                    this.D = false;
                    this.E = true;
                    this.F = true;
                    this.G = true;
                    this.f71721k = false;
                    this.f71732w = true;
                    return this;
                }
                if (i10 == 3) {
                    int i15 = f71711d;
                    int i16 = f71714g;
                    if ((i15 & i16) == 0) {
                        this.f71716b = true;
                        f71711d = i15 | i16;
                        this.f71717c = "sport";
                    }
                    this.f71725o = AMapLocationMode.Hight_Accuracy;
                    this.f71720j = false;
                    this.f71730u = false;
                    this.f71727r = true;
                    this.D = false;
                    this.E = true;
                    this.F = true;
                    this.G = true;
                    this.f71721k = false;
                    this.f71732w = true;
                    return this;
                }
            }
        }
        return this;
    }

    public AMapLocationClientOption setMockEnable(boolean z10) {
        this.f71721k = z10;
        return this;
    }

    public AMapLocationClientOption setNeedAddress(boolean z10) {
        this.f71722l = z10;
        return this;
    }

    public void setNoLocReqCgiEnable(boolean z10) {
        this.F = z10;
    }

    public AMapLocationClientOption setOffset(boolean z10) {
        this.f71728s = z10;
        return this;
    }

    public AMapLocationClientOption setOnceLocation(boolean z10) {
        this.f71720j = z10;
        return this;
    }

    public AMapLocationClientOption setOnceLocationLatest(boolean z10) {
        this.f71730u = z10;
        return this;
    }

    public void setSelfStartServiceEnable(boolean z10) {
        this.E = z10;
    }

    public AMapLocationClientOption setSensorEnable(boolean z10) {
        this.f71731v = z10;
        return this;
    }

    public void setSysNetworkLocEnable(boolean z10) {
        this.G = z10;
    }

    public AMapLocationClientOption setWifiActiveScan(boolean z10) {
        this.f71723m = z10;
        this.f71724n = z10;
        return this;
    }

    public AMapLocationClientOption setWifiScan(boolean z10) {
        this.f71732w = z10;
        this.f71723m = z10 ? this.f71724n : false;
        return this;
    }

    public String toString() {
        return "interval:" + String.valueOf(this.f71718h) + "#isOnceLocation:" + String.valueOf(this.f71720j) + "#locationMode:" + String.valueOf(this.f71725o) + "#locationProtocol:" + String.valueOf(f71715p) + "#isMockEnable:" + String.valueOf(this.f71721k) + "#isKillProcess:" + String.valueOf(this.f71726q) + "#isGpsFirst:" + String.valueOf(this.f71727r) + "#isBeidouFirst:" + String.valueOf(this.D) + "#isSelfStartServiceEnable:" + String.valueOf(this.E) + "#noLocReqCgiEnable:" + String.valueOf(this.F) + "#sysNetworkLocEnable:" + String.valueOf(this.G) + "#isNeedAddress:" + String.valueOf(this.f71722l) + "#isWifiActiveScan:" + String.valueOf(this.f71723m) + "#wifiScan:" + String.valueOf(this.f71732w) + "#httpTimeOut:" + String.valueOf(this.f71719i) + "#isLocationCacheEnable:" + String.valueOf(this.f71729t) + "#isOnceLocationLatest:" + String.valueOf(this.f71730u) + "#sensorEnable:" + String.valueOf(this.f71731v) + "#geoLanguage:" + String.valueOf(this.f71735z) + "#locationPurpose:" + String.valueOf(this.I) + "#callback:" + String.valueOf(this.A) + "#time:" + String.valueOf(this.B) + "#";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f71718h);
        parcel.writeLong(this.f71719i);
        parcel.writeByte(this.f71720j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71721k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71722l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71723m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71724n ? (byte) 1 : (byte) 0);
        AMapLocationMode aMapLocationMode = this.f71725o;
        parcel.writeInt(aMapLocationMode == null ? -1 : aMapLocationMode.ordinal());
        parcel.writeByte(this.f71726q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71727r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.D ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.E ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.G ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71728s ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71729t ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71730u ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71731v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71732w ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f71733x);
        parcel.writeInt(f71715p == null ? -1 : getLocationProtocol().ordinal());
        GeoLanguage geoLanguage = this.f71735z;
        parcel.writeInt(geoLanguage == null ? -1 : geoLanguage.ordinal());
        parcel.writeFloat(this.H);
        AMapLocationPurpose aMapLocationPurpose = this.I;
        parcel.writeInt(aMapLocationPurpose != null ? aMapLocationPurpose.ordinal() : -1);
        parcel.writeInt(OPEN_ALWAYS_SCAN_WIFI ? 1 : 0);
        parcel.writeLong(this.f71734y);
    }

    protected AMapLocationClientOption(Parcel parcel) {
        this.f71718h = 2000L;
        this.f71719i = fv.f92467i;
        this.f71720j = false;
        this.f71721k = true;
        this.f71722l = true;
        this.f71723m = true;
        this.f71724n = true;
        AMapLocationMode aMapLocationMode = AMapLocationMode.Hight_Accuracy;
        this.f71725o = aMapLocationMode;
        this.f71726q = false;
        this.f71727r = false;
        this.f71728s = true;
        this.f71729t = true;
        this.f71730u = false;
        this.f71731v = false;
        this.f71732w = true;
        this.f71733x = 30000L;
        this.f71734y = 30000L;
        GeoLanguage geoLanguage = GeoLanguage.DEFAULT;
        this.f71735z = geoLanguage;
        this.A = false;
        this.B = 1500;
        this.C = 21600000;
        this.D = false;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = 0.0f;
        this.I = null;
        this.f71716b = false;
        this.f71717c = null;
        this.f71718h = parcel.readLong();
        this.f71719i = parcel.readLong();
        this.f71720j = parcel.readByte() != 0;
        this.f71721k = parcel.readByte() != 0;
        this.f71722l = parcel.readByte() != 0;
        this.f71723m = parcel.readByte() != 0;
        this.f71724n = parcel.readByte() != 0;
        int i10 = parcel.readInt();
        this.f71725o = i10 != -1 ? AMapLocationMode.values()[i10] : aMapLocationMode;
        this.f71726q = parcel.readByte() != 0;
        this.f71727r = parcel.readByte() != 0;
        this.D = parcel.readByte() != 0;
        this.E = parcel.readByte() != 0;
        this.F = parcel.readByte() != 0;
        this.G = parcel.readByte() != 0;
        this.f71728s = parcel.readByte() != 0;
        this.f71729t = parcel.readByte() != 0;
        this.f71730u = parcel.readByte() != 0;
        this.f71731v = parcel.readByte() != 0;
        this.f71732w = parcel.readByte() != 0;
        this.f71733x = parcel.readLong();
        int i11 = parcel.readInt();
        f71715p = i11 == -1 ? AMapLocationProtocol.HTTP : AMapLocationProtocol.values()[i11];
        int i12 = parcel.readInt();
        this.f71735z = i12 != -1 ? GeoLanguage.values()[i12] : geoLanguage;
        this.H = parcel.readFloat();
        int i13 = parcel.readInt();
        this.I = i13 != -1 ? AMapLocationPurpose.values()[i13] : null;
        OPEN_ALWAYS_SCAN_WIFI = parcel.readByte() != 0;
        this.f71734y = parcel.readLong();
    }
}