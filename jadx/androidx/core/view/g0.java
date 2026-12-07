package androidx.core.view;

import android.os.Build;
import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: HapticFeedbackConstantsCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f43911a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f43912b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f43913c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f43914d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f43915e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f43916f = 6;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f43917g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f43918h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f43919i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f43920j = 9;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f43921k = 12;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f43922l = 13;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f43923m = 16;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f43924n = 17;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f43925o = 21;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f43926p = 22;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f43927q = 23;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f43928r = 24;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f43929s = 25;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f43930t = 26;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f43931u = 27;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.m1
    static final int f43932v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.m1
    static final int f43933w = 27;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f43934x = 1;

    /* JADX INFO: compiled from: HapticFeedbackConstantsCompat.java */
    @androidx.annotation.c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: HapticFeedbackConstantsCompat.java */
    @androidx.annotation.c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private g0() {
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int a(int i10) {
        if (i10 == -1) {
            return -1;
        }
        int i11 = Build.VERSION.SDK_INT;
        int i12 = 6;
        if (i11 < 34) {
            switch (i10) {
                case 21:
                case 23:
                case 26:
                    i10 = 6;
                    break;
                case 22:
                case 24:
                case 27:
                    i10 = 4;
                    break;
                case 25:
                    i10 = 0;
                    break;
            }
        }
        if (i11 >= 30) {
            i12 = i10;
        } else if (i10 == 12) {
            i12 = 1;
        } else if (i10 != 13) {
            if (i10 != 16) {
                if (i10 == 17) {
                    i12 = 0;
                }
            }
        }
        if (i11 >= 27 || !(i12 == 7 || i12 == 8 || i12 == 9)) {
            return i12;
        }
        return -1;
    }
}