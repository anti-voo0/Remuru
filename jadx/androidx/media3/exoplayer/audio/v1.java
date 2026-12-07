package androidx.media3.exoplayer.audio;

import android.os.Build;
import androidx.annotation.c1;
import com.google.common.collect.y6;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: compiled from: IamfUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class v1 {

    @androidx.annotation.m1
    public static final y6<Integer> A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f51149a = "IamfUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f51150b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f51151c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f51152d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f51153e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f51154f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f51155g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f51156h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f51157i = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f51158j = 6;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f51159k = 7;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f51160l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f51161m = 9;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f51162n = 10;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f51163o = 11;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f51164p = 12;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f51165q = 13;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f51166r = 14;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.x0(32)
    private static final int f51167s = 82172;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.x0(32)
    private static final int f51168t = 88316;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.x0(32)
    private static final int f51169u = 744444;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.x0(32)
    private static final int f51170v = 3890172;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.x0(32)
    private static final int f51171w = 9126140;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.x0(32)
    private static final int f51172x = 33904892;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.x0(32)
    public static final int f51173y = 67108860;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.annotation.x0(32)
    private static final int f51174z = 81980;

    /* JADX INFO: compiled from: IamfUtil.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    static {
        A = Build.VERSION.SDK_INT < 32 ? y6.S(12, 252, 6396, 4) : y6.U(12, 252, 6396, 4, 3145980, Integer.valueOf(f51167s), 737532, Integer.valueOf(f51171w), Integer.valueOf(f51172x), 202070268, Integer.valueOf(f51169u), Integer.valueOf(f51173y), 743676, 3152124, Integer.valueOf(f51168t), Integer.valueOf(f51174z), 205215996, Integer.valueOf(f51170v));
    }

    private v1() {
    }

    public static int a(int i10) {
        if (i10 == 0) {
            return 12;
        }
        if (i10 == 1) {
            return 252;
        }
        if (i10 == 8) {
            return 6396;
        }
        if (i10 == 12) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 32) {
            switch (i10) {
                case 2:
                    return f51167s;
                case 3:
                    return 737532;
                case 4:
                    return f51171w;
                case 5:
                    return f51172x;
                case 6:
                    return f51169u;
                case 7:
                    return f51173y;
                case 9:
                    return 743676;
                case 10:
                    return f51168t;
                case 11:
                    return f51174z;
                case 13:
                    return f51170v;
            }
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported output layout: ", i10));
    }

    private static int b(List<Integer> list) {
        for (Integer num : list) {
            int iIntValue = num.intValue();
            if (A.contains(num)) {
                return iIntValue;
            }
        }
        return 0;
    }

    public static int c(e eVar) {
        int iB = b(eVar.o());
        if (iB != 0) {
            return iB;
        }
        int iB2 = b(eVar.p());
        if (iB2 != 0) {
            return iB2;
        }
        return 12;
    }

    public static int d(int i10) {
        if (i10 == 4) {
            return 12;
        }
        if (i10 == 12) {
            return 0;
        }
        if (i10 == 252) {
            return 1;
        }
        if (i10 == 6396) {
            return 8;
        }
        if (Build.VERSION.SDK_INT >= 32) {
            switch (i10) {
                case f51174z /* 81980 */:
                    return 11;
                case f51167s /* 82172 */:
                case 3145980:
                    return 2;
                case f51168t /* 88316 */:
                case 3152124:
                    return 10;
                case 737532:
                    return 3;
                case 743676:
                    return 9;
                case f51169u /* 744444 */:
                case 202070268:
                    return 6;
                case f51170v /* 3890172 */:
                case 205215996:
                    return 13;
                case f51171w /* 9126140 */:
                    return 4;
                case f51172x /* 33904892 */:
                    return 5;
                case f51173y /* 67108860 */:
                    return 7;
            }
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported channel mask: ", i10));
    }

    public static int e(e eVar, boolean z10) {
        if (!eVar.o().isEmpty()) {
            if (z10) {
                return 14;
            }
            int iB = b(eVar.o());
            if (iB != 0) {
                return d(iB);
            }
            androidx.media3.common.util.c0.n("IamfUtil", "No spatializer channel mask is compatible with IAMF, falling back to speaker layout.");
        }
        int iB2 = b(eVar.p());
        if (iB2 != 0) {
            return d(iB2);
        }
        return 0;
    }
}