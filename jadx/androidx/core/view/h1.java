package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;
import androidx.annotation.c1;

/* JADX INFO: compiled from: PointerIconCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f43964b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f43965c = 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f43966d = 1001;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f43967e = 1002;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f43968f = 1003;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f43969g = 1004;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f43970h = 1006;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f43971i = 1007;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f43972j = 1008;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f43973k = 1009;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f43974l = 1010;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f43975m = 1011;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f43976n = 1012;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f43977o = 1013;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f43978p = 1014;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f43979q = 1015;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f43980r = 1016;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f43981s = 1017;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f43982t = 1018;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f43983u = 1019;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f43984v = 1020;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f43985w = 1021;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f43986x = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointerIcon f43987a;

    /* JADX INFO: compiled from: PointerIconCompat.java */
    @androidx.annotation.x0(24)
    static class a {
        private a() {
        }

        static PointerIcon a(Bitmap bitmap, float f10, float f11) {
            return PointerIcon.create(bitmap, f10, f11);
        }

        static PointerIcon b(Context context, int i10) {
            return PointerIcon.getSystemIcon(context, i10);
        }

        static PointerIcon c(Resources resources, int i10) {
            return PointerIcon.load(resources, i10);
        }
    }

    private h1(PointerIcon pointerIcon) {
        this.f43987a = pointerIcon;
    }

    public static h1 a(Bitmap bitmap, float f10, float f11) {
        return new h1(PointerIcon.create(bitmap, f10, f11));
    }

    public static h1 c(Context context, int i10) {
        return new h1(PointerIcon.getSystemIcon(context, i10));
    }

    public static h1 d(Resources resources, int i10) {
        return new h1(PointerIcon.load(resources, i10));
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public Object b() {
        return this.f43987a;
    }
}