package c0;

import kotlin.Metadata;

/* JADX INFO: compiled from: ExpressiveMotionTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001c\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\u0012\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0014\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u001a\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010\u001c\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u001a\u0010\u001d\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u001f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u0018\u0010\b¨\u0006 "}, d2 = {"Lc0/f0;", "", "<init>", "()V", "", "b", "F", "c", "()F", "SpringDefaultSpatialDamping", "d", "SpringDefaultSpatialStiffness", "a", "SpringDefaultEffectsDamping", "e", "SpringDefaultEffectsStiffness", "f", "g", "SpringFastSpatialDamping", "h", "SpringFastSpatialStiffness", "SpringFastEffectsDamping", "i", "SpringFastEffectsStiffness", "j", "k", "SpringSlowSpatialDamping", "l", "SpringSlowSpatialStiffness", "SpringSlowEffectsDamping", "m", "SpringSlowEffectsStiffness", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f0 f67071a = new f0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f67072b = 0.8f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f67073c = 380.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f67074d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f67075e = 1600.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f67076f = 0.6f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f67077g = 800.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f67078h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f67079i = 3800.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f67080j = 0.8f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f67081k = 200.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f67082l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f67083m = 800.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f67084n = 0;

    private f0() {
    }

    public final float a() {
        return f67074d;
    }

    public final float b() {
        return f67075e;
    }

    public final float c() {
        return f67072b;
    }

    public final float d() {
        return f67073c;
    }

    public final float e() {
        return f67078h;
    }

    public final float f() {
        return f67079i;
    }

    public final float g() {
        return f67076f;
    }

    public final float h() {
        return f67077g;
    }

    public final float i() {
        return f67082l;
    }

    public final float j() {
        return f67083m;
    }

    public final float k() {
        return f67080j;
    }

    public final float l() {
        return f67081k;
    }
}