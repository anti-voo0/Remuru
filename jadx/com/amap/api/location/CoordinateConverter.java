package com.amap.api.location;

import android.content.Context;
import android.text.TextUtils;
import com.loc.fv;
import com.loc.fy;
import com.loc.gb;
import com.loc.gd;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class CoordinateConverter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f71753b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f71754c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f71755d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f71756e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f71757f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f71758g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f71759h = 32;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f71760i = 64;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f71762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CoordType f71763k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private DPoint f71764l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    DPoint f71761a = null;

    /* JADX INFO: renamed from: com.amap.api.location.CoordinateConverter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f71765a;

        static {
            int[] iArr = new int[CoordType.values().length];
            f71765a = iArr;
            try {
                iArr[CoordType.BAIDU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71765a[CoordType.MAPBAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71765a[CoordType.MAPABC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71765a[CoordType.SOSOMAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71765a[CoordType.ALIYUN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71765a[CoordType.GOOGLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f71765a[CoordType.GPS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public enum CoordType {
        BAIDU,
        MAPBAR,
        MAPABC,
        SOSOMAP,
        ALIYUN,
        GOOGLE,
        GPS
    }

    public CoordinateConverter(Context context) {
        this.f71762j = context;
    }

    public static float calculateLineDistance(DPoint dPoint, DPoint dPoint2) {
        try {
            return gd.a(dPoint, dPoint2);
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static boolean isAMapDataAvailable(double d10, double d11) {
        return fv.a(d10, d11);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0050. Please report as an issue. */
    public synchronized DPoint convert() throws Exception {
        int i10;
        int i11;
        DPoint dPointA;
        try {
            if (this.f71763k == null) {
                throw new IllegalArgumentException("转换坐标类型不能为空");
            }
            DPoint dPoint = this.f71764l;
            if (dPoint == null) {
                throw new IllegalArgumentException("转换坐标源不能为空");
            }
            if (dPoint.getLongitude() > 180.0d || this.f71764l.getLongitude() < -180.0d) {
                throw new IllegalArgumentException("请传入合理经度");
            }
            if (this.f71764l.getLatitude() > 90.0d || this.f71764l.getLatitude() < -90.0d) {
                throw new IllegalArgumentException("请传入合理纬度");
            }
            boolean z10 = true;
            String str = null;
            switch (AnonymousClass1.f71765a[this.f71763k.ordinal()]) {
                case 1:
                    this.f71761a = fy.a(this.f71764l);
                    i10 = f71753b;
                    i11 = f71754c;
                    if ((i10 & i11) == 0) {
                        str = "baidu";
                        f71753b = i10 | i11;
                    }
                    z10 = false;
                    break;
                case 2:
                    this.f71761a = fy.b(this.f71762j, this.f71764l);
                    i10 = f71753b;
                    i11 = f71755d;
                    if ((i10 & i11) == 0) {
                        str = "mapbar";
                        f71753b = i10 | i11;
                    }
                    z10 = false;
                    break;
                case 3:
                    int i12 = f71753b;
                    int i13 = f71756e;
                    if ((i12 & i13) == 0) {
                        str = "mapabc";
                        f71753b = i12 | i13;
                    } else {
                        z10 = false;
                    }
                    dPointA = this.f71764l;
                    this.f71761a = dPointA;
                    break;
                case 4:
                    int i14 = f71753b;
                    int i15 = f71757f;
                    if ((i14 & i15) == 0) {
                        str = "sosomap";
                        f71753b = i14 | i15;
                    } else {
                        z10 = false;
                    }
                    dPointA = this.f71764l;
                    this.f71761a = dPointA;
                    break;
                case 5:
                    int i16 = f71753b;
                    int i17 = f71758g;
                    if ((i16 & i17) == 0) {
                        str = "aliyun";
                        f71753b = i16 | i17;
                    } else {
                        z10 = false;
                    }
                    dPointA = this.f71764l;
                    this.f71761a = dPointA;
                    break;
                case 6:
                    int i18 = f71753b;
                    int i19 = f71759h;
                    if ((i18 & i19) == 0) {
                        str = "google";
                        f71753b = i18 | i19;
                    } else {
                        z10 = false;
                    }
                    dPointA = this.f71764l;
                    this.f71761a = dPointA;
                    break;
                case 7:
                    int i20 = f71753b;
                    int i21 = f71760i;
                    if ((i20 & i21) == 0) {
                        str = "gps";
                        f71753b = i20 | i21;
                    } else {
                        z10 = false;
                    }
                    dPointA = fy.a(this.f71762j, this.f71764l);
                    this.f71761a = dPointA;
                    break;
                default:
                    z10 = false;
                    break;
            }
            if (z10) {
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("amap_loc_coordinate", str);
                }
                gb.a(this.f71762j, "O021", jSONObject);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f71761a;
    }

    public synchronized CoordinateConverter coord(DPoint dPoint) throws Exception {
        if (dPoint == null) {
            throw new IllegalArgumentException("传入经纬度对象为空");
        }
        if (dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
            throw new IllegalArgumentException("请传入合理经度");
        }
        if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d) {
            throw new IllegalArgumentException("请传入合理纬度");
        }
        this.f71764l = dPoint;
        return this;
    }

    public synchronized CoordinateConverter from(CoordType coordType) {
        this.f71763k = coordType;
        return this;
    }
}