package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: EasingFunctions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\bS\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u0017\u0010\u000e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0004\"\u0017\u0010\u0011\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\"\u0017\u0010\u0014\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0004\"\u0017\u0010\u0017\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0004\"\u0017\u0010\u001a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u0004\"\u0017\u0010\u001d\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\u0004\"\u0017\u0010 \u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0002\u001a\u0004\b\u001f\u0010\u0004\"\u0017\u0010#\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b!\u0010\u0002\u001a\u0004\b\"\u0010\u0004\"\u0017\u0010&\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b$\u0010\u0002\u001a\u0004\b%\u0010\u0004\"\u0017\u0010(\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b'\u0010\u0004\"\u0017\u0010*\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0002\u001a\u0004\b)\u0010\u0004\"\u0017\u0010-\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b+\u0010\u0002\u001a\u0004\b,\u0010\u0004\"\u0017\u00100\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b.\u0010\u0002\u001a\u0004\b/\u0010\u0004\"\u0017\u00102\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b)\u0010\u0002\u001a\u0004\b1\u0010\u0004\"\u0017\u00104\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0002\u001a\u0004\b3\u0010\u0004\"\u0017\u00107\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b5\u0010\u0002\u001a\u0004\b6\u0010\u0004\"\u0017\u0010:\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b8\u0010\u0002\u001a\u0004\b9\u0010\u0004\"\u0017\u0010<\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u0002\u001a\u0004\b;\u0010\u0004\"\u0017\u0010?\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b=\u0010\u0002\u001a\u0004\b>\u0010\u0004\"\u0017\u0010A\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b@\u0010\u0002\u001a\u0004\b8\u0010\u0004\"\u0017\u0010C\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b/\u0010\u0002\u001a\u0004\bB\u0010\u0004\"\u0017\u0010E\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0002\u001a\u0004\bD\u0010\u0004\"\u0017\u0010G\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bF\u0010\u0002\u001a\u0004\b+\u0010\u0004\"\u0017\u0010I\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bD\u0010\u0002\u001a\u0004\bH\u0010\u0004\"\u0017\u0010J\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b6\u0010\u0002\u001a\u0004\b=\u0010\u0004\"\u0017\u0010K\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b>\u0010\u0002\u001a\u0004\b5\u0010\u0004\"\u0017\u0010M\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b'\u0010\u0002\u001a\u0004\bL\u0010\u0004\"\u0017\u0010N\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0002\u001a\u0004\bF\u0010\u0004\"\u0017\u0010P\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b1\u0010\u0002\u001a\u0004\bO\u0010\u0004\"\u0017\u0010Q\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b9\u0010\u0002\u001a\u0004\b.\u0010\u0004\"\u0017\u0010R\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\"\u0010\u0002\u001a\u0004\b@\u0010\u0004¨\u0006S"}, d2 = {"Landroidx/compose/animation/core/l0;", "a", "Landroidx/compose/animation/core/l0;", "m", "()Landroidx/compose/animation/core/l0;", "Ease", "b", "J", "EaseOut", "c", "n", "EaseIn", "d", "u", "EaseInOut", "e", "I", "EaseInSine", "f", "T", "EaseOutSine", "g", "E", "EaseInOutSine", "h", "r", "EaseInCubic", "i", "N", "EaseOutCubic", "j", "y", "EaseInOutCubic", "k", "H", "EaseInQuint", "l", "S", "EaseOutQuint", "D", "EaseInOutQuint", "q", "EaseInCirc", "o", "M", "EaseOutCirc", "p", "x", "EaseInOutCirc", "F", "EaseInQuad", "Q", "EaseOutQuad", "s", "B", "EaseInOutQuad", "t", "G", "EaseInQuart", "R", "EaseOutQuart", "v", "C", "EaseInOutQuart", "w", "EaseInExpo", "P", "EaseOutExpo", "A", "EaseInOutExpo", "z", "EaseInBack", "K", "EaseOutBack", "EaseInOutBack", "EaseInElastic", "O", "EaseOutElastic", "EaseInOutElastic", "L", "EaseOutBounce", "EaseInBounce", "EaseInOutBounce", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final l0 f6923a = new e0(0.25f, 0.1f, 0.25f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final l0 f6924b = new e0(0.0f, 0.0f, 0.58f, 1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final l0 f6925c = new e0(0.42f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final l0 f6926d = new e0(0.42f, 0.0f, 0.58f, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final l0 f6927e = new e0(0.12f, 0.0f, 0.39f, 0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final l0 f6928f = new e0(0.61f, 1.0f, 0.88f, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final l0 f6929g = new e0(0.37f, 0.0f, 0.63f, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final l0 f6930h = new e0(0.32f, 0.0f, 0.67f, 0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final l0 f6931i = new e0(0.33f, 1.0f, 0.68f, 1.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final l0 f6932j = new e0(0.65f, 0.0f, 0.35f, 1.0f);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final l0 f6933k = new e0(0.64f, 0.0f, 0.78f, 0.0f);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final l0 f6934l = new e0(0.22f, 1.0f, 0.36f, 1.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final l0 f6935m = new e0(0.83f, 0.0f, 0.17f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final l0 f6936n = new e0(0.55f, 0.0f, 1.0f, 0.45f);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final l0 f6937o = new e0(0.0f, 0.55f, 0.45f, 1.0f);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final l0 f6938p = new e0(0.85f, 0.0f, 0.15f, 1.0f);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final l0 f6939q = new e0(0.11f, 0.0f, 0.5f, 0.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final l0 f6940r = new e0(0.5f, 1.0f, 0.89f, 1.0f);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final l0 f6941s = new e0(0.45f, 0.0f, 0.55f, 1.0f);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final l0 f6942t = new e0(0.5f, 0.0f, 0.75f, 0.0f);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final l0 f6943u = new e0(0.25f, 1.0f, 0.5f, 1.0f);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final l0 f6944v = new e0(0.76f, 0.0f, 0.24f, 1.0f);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final l0 f6945w = new e0(0.7f, 0.0f, 0.84f, 0.0f);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final l0 f6946x = new e0(0.16f, 1.0f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final l0 f6947y = new e0(0.87f, 0.0f, 0.13f, 1.0f);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final l0 f6948z = new e0(0.36f, 0.0f, 0.66f, -0.56f);

    @qd.l
    private static final l0 A = new e0(0.34f, 1.56f, 0.64f, 1.0f);

    @qd.l
    private static final l0 B = new e0(0.68f, -0.6f, 0.32f, 1.6f);

    @qd.l
    private static final l0 C = new m0();

    @qd.l
    private static final l0 D = new n0();

    @qd.l
    private static final l0 E = new o0();

    @qd.l
    private static final l0 F = new p0();

    @qd.l
    private static final l0 G = new q0();

    @qd.l
    private static final l0 H = new r0();

    @qd.l
    public static final l0 A() {
        return f6947y;
    }

    @qd.l
    public static final l0 B() {
        return f6941s;
    }

    @qd.l
    public static final l0 C() {
        return f6944v;
    }

    @qd.l
    public static final l0 D() {
        return f6935m;
    }

    @qd.l
    public static final l0 E() {
        return f6929g;
    }

    @qd.l
    public static final l0 F() {
        return f6939q;
    }

    @qd.l
    public static final l0 G() {
        return f6942t;
    }

    @qd.l
    public static final l0 H() {
        return f6933k;
    }

    @qd.l
    public static final l0 I() {
        return f6927e;
    }

    @qd.l
    public static final l0 J() {
        return f6924b;
    }

    @qd.l
    public static final l0 K() {
        return A;
    }

    @qd.l
    public static final l0 L() {
        return F;
    }

    @qd.l
    public static final l0 M() {
        return f6937o;
    }

    @qd.l
    public static final l0 N() {
        return f6931i;
    }

    @qd.l
    public static final l0 O() {
        return D;
    }

    @qd.l
    public static final l0 P() {
        return f6946x;
    }

    @qd.l
    public static final l0 Q() {
        return f6940r;
    }

    @qd.l
    public static final l0 R() {
        return f6943u;
    }

    @qd.l
    public static final l0 S() {
        return f6934l;
    }

    @qd.l
    public static final l0 T() {
        return f6928f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float g(float f10) {
        return 1 - F.a(1.0f - f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        if (f10 == 1.0f) {
            return 1.0f;
        }
        float f11 = f10 * 10.0f;
        return (float) s0.a(f11 - 10.75f, 2.0943951023931953d, -((float) Math.pow(2.0f, f11 - 10.0f)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float i(float f10) {
        if (f10 < 0.5d) {
            return (1 - F.a(1.0f - (f10 * 2.0f))) / 2.0f;
        }
        return (F.a((f10 * 2.0f) - 1.0f) + 1) / 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        if (f10 == 1.0f) {
            return 1.0f;
        }
        if (0.0f > f10 || f10 > 0.5f) {
            double d10 = 2.0f;
            return ((float) ((Math.sin(((double) ((f10 * 20.0f) - 11.125f)) * 1.3962634015954636d) * ((double) ((float) Math.pow(d10, ((-20.0f) * f10) + 10.0f)))) / d10)) + 1.0f;
        }
        float f11 = f10 * 20.0f;
        return (float) ((-s0.a(f11 - 11.125f, 1.3962634015954636d, (float) Math.pow(r0, f11 - 10.0f))) / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(float f10) {
        if (f10 < 0.36363637f) {
            return 7.5625f * f10 * f10;
        }
        if (f10 < 0.72727275f) {
            float f11 = f10 - 0.54545456f;
            return (7.5625f * f11 * f11) + 0.75f;
        }
        if (f10 < 0.90909094f) {
            float f12 = f10 - 0.8181818f;
            return (7.5625f * f12 * f12) + 0.9375f;
        }
        float f13 = f10 - 0.95454544f;
        return (7.5625f * f13 * f13) + 0.984375f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float l(float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        if (f10 == 1.0f) {
            return 1.0f;
        }
        return (float) (s0.a((f10 * 10.0f) - 0.75f, 2.0943951023931953d, (float) Math.pow(2.0f, (-10.0f) * f10)) + ((double) 1.0f));
    }

    @qd.l
    public static final l0 m() {
        return f6923a;
    }

    @qd.l
    public static final l0 n() {
        return f6925c;
    }

    @qd.l
    public static final l0 o() {
        return f6948z;
    }

    @qd.l
    public static final l0 p() {
        return G;
    }

    @qd.l
    public static final l0 q() {
        return f6936n;
    }

    @qd.l
    public static final l0 r() {
        return f6930h;
    }

    @qd.l
    public static final l0 s() {
        return C;
    }

    @qd.l
    public static final l0 t() {
        return f6945w;
    }

    @qd.l
    public static final l0 u() {
        return f6926d;
    }

    @qd.l
    public static final l0 v() {
        return B;
    }

    @qd.l
    public static final l0 w() {
        return H;
    }

    @qd.l
    public static final l0 x() {
        return f6938p;
    }

    @qd.l
    public static final l0 y() {
        return f6932j;
    }

    @qd.l
    public static final l0 z() {
        return E;
    }
}