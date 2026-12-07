package androidx.media3.common;

import android.util.Pair;

/* JADX INFO: compiled from: OverlaySettings.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f48245a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pair<Float, Float> f48246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pair<Float, Float> f48247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pair<Float, Float> f48248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f48249e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f48250f = 1.0f;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        f48246b = Pair.create(fValueOf, fValueOf);
        f48247c = Pair.create(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(1.0f);
        f48248d = Pair.create(fValueOf2, fValueOf2);
    }

    default float a() {
        return 1.0f;
    }

    default Pair<Float, Float> b() {
        return f48248d;
    }

    default float c() {
        return 0.0f;
    }

    default Pair<Float, Float> d() {
        return f48247c;
    }

    default float e() {
        return 1.0f;
    }

    default Pair<Float, Float> f() {
        return f48246b;
    }
}