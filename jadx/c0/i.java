package c0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BaselineButtonTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\bR\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u001b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0018\u0010\rR\u001a\u0010\u001e\u001a\u00020\u001c8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001a\u0010\rR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\"\u001a\u00020\u001c8\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b\u001f\u0010\rR\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b!\u0010\bR\u001a\u0010&\u001a\u00020\u001c8\u0006X\u0086D¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b#\u0010\rR\u0017\u0010(\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010\f\u001a\u0004\b%\u0010\rR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b'\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010.\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010\f\u001a\u0004\b+\u0010\rR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u00102\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u00104\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u00106\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b5\u0010\f\u001a\u0004\b3\u0010\rR\u0017\u00108\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b7\u0010\f\u001a\u0004\b5\u0010\rR\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010>\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010@\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b?\u0010\f\u001a\u0004\b=\u0010\rR\u0017\u0010B\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bA\u0010\f\u001a\u0004\b?\u0010\rR\u0017\u0010D\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bC\u0010\u0013\u001a\u0004\bA\u0010\u0014R\u0017\u0010F\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\bC\u0010\bR\u0017\u0010H\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bE\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\u0006\u001a\u0004\bG\u0010\bR\u0017\u0010K\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\bI\u0010\u0014R\u0017\u0010M\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bL\u0010\u0013\u001a\u0004\b\f\u0010\u0014R\u0017\u0010O\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010Q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bP\u0010\u0006\u001a\u0004\bN\u0010\bR\u0017\u0010S\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\u0006\u001a\u0004\bP\u0010\bR\u0017\u0010U\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bR\u0010\bR\u0017\u0010W\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bV\u0010\u0006\u001a\u0004\bT\u0010\bR\u0017\u0010Y\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bX\u0010\u0006\u001a\u0004\bV\u0010\bR\u0017\u0010[\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bZ\u0010\u0006\u001a\u0004\bX\u0010\bR\u0017\u0010]\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\\\u0010\f\u001a\u0004\bZ\u0010\rR\u0017\u0010_\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\b\\\u0010\bR\u0017\u0010a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b`\u0010\u0006\u001a\u0004\b^\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\b`\u0010\bR\u0017\u0010e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\bb\u0010\bR\u0017\u0010g\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bf\u0010\u0006\u001a\u0004\bd\u0010\bR\u0017\u0010i\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bh\u0010\u0006\u001a\u0004\bf\u0010\bR\u0017\u0010k\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\bh\u0010\bR\u0017\u0010m\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bl\u0010\u0006\u001a\u0004\bj\u0010\b¨\u0006n"}, d2 = {"Lc0/i;", "", "<init>", "()V", "Lc0/u;", "b", "Lc0/u;", "a", "()Lc0/u;", "ContainerColor", "Landroidx/compose/ui/unit/i;", "c", "F", "()F", "ContainerElevation", "d", "ContainerHeight", "Lc0/j2;", "e", "Lc0/j2;", "()Lc0/j2;", "ContainerShapeRound", "f", "ContainerShapeSquare", "g", "DisabledContainerColor", "h", "DisabledContainerElevation", "", "i", "DisabledContainerOpacity", "j", "DisabledIconColor", "k", "DisabledIconOpacity", "l", "DisabledLabelTextColor", "m", "DisabledLabelTextOpacity", "n", "FocusedContainerElevation", "o", "FocusedIconColor", "p", "FocusedLabelTextColor", "q", "HoveredContainerElevation", "r", "HoveredIconColor", "s", "HoveredLabelTextColor", "t", "IconColor", "u", "IconLabelSpace", "v", "IconSize", "w", "LabelTextColor", "x", "LabelTextSelectedColor", "y", "LabelTextUnselectedColor", "z", "LeadingSpace", "A", "PressedContainerElevation", "B", "PressedContainerShape", "C", "PressedIconColor", "D", "PressedLabelTextColor", "E", "SelectedContainerColor", "SelectedContainerShapeRound", "G", "SelectedContainerShapeSquare", "H", "SelectedFocusedIconColor", "I", "SelectedFocusedLabelTextColor", "J", "SelectedHoveredIconColor", "K", "SelectedHoveredLabelTextColor", "L", "SelectedIconColor", "M", "SelectedPressedIconColor", "N", "SelectedPressedLabelTextColor", "O", "TrailingSpace", "P", "UnselectedContainerColor", "Q", "UnselectedFocusedIconColor", "R", "UnselectedFocusedLabelTextColor", "S", "UnselectedHoveredIconColor", "T", "UnselectedHoveredLabelTextColor", "U", "UnselectedIconColor", "V", "UnselectedPressedIconColor", "W", "UnselectedPressedLabelTextColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nBaselineButtonTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaselineButtonTokens.kt\nandroidx/compose/material3/tokens/BaselineButtonTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,73:1\n118#2:74\n118#2:75\n118#2:76\n118#2:77\n118#2:78\n*S KotlinDebug\n*F\n+ 1 BaselineButtonTokens.kt\nandroidx/compose/material3/tokens/BaselineButtonTokens\n*L\n26#1:74\n43#1:75\n44#1:76\n48#1:77\n63#1:78\n*E\n"})
public final class i {
    private static final float A;

    @qd.l
    private static final j2 B;

    @qd.l
    private static final u C;

    @qd.l
    private static final u D;

    @qd.l
    private static final u E;

    @qd.l
    private static final j2 F;

    @qd.l
    private static final j2 G;

    @qd.l
    private static final u H;

    @qd.l
    private static final u I;

    @qd.l
    private static final u J;

    @qd.l
    private static final u K;

    @qd.l
    private static final u L;

    @qd.l
    private static final u M;

    @qd.l
    private static final u N;
    private static final float O;

    @qd.l
    private static final u P;

    @qd.l
    private static final u Q;

    @qd.l
    private static final u R;

    @qd.l
    private static final u S;

    @qd.l
    private static final u T;

    @qd.l
    private static final u U;

    @qd.l
    private static final u V;

    @qd.l
    private static final u W;
    public static final int X = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final i f67226a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final u f67227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f67228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f67229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final j2 f67230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final j2 f67231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final u f67232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f67233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f67234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final u f67235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f67236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final u f67237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f67238m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f67239n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final u f67240o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final u f67241p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f67242q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final u f67243r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final u f67244s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final u f67245t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f67246u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final float f67247v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final u f67248w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final u f67249x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final u f67250y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final float f67251z;

    static {
        u uVar = u.Primary;
        f67227b = uVar;
        e0 e0Var = e0.f67017a;
        f67228c = e0Var.a();
        f67229d = (float) 40.0d;
        j2 j2Var = j2.CornerFull;
        f67230e = j2Var;
        j2 j2Var2 = j2.CornerMedium;
        f67231f = j2Var2;
        f67232g = u.OnSurface;
        f67233h = e0Var.a();
        f67234i = 0.1f;
        u uVar2 = u.OnSurfaceVariant;
        f67235j = uVar2;
        f67236k = 0.38f;
        f67237l = uVar2;
        f67238m = 0.38f;
        f67239n = e0Var.a();
        u uVar3 = u.OnPrimary;
        f67240o = uVar3;
        f67241p = uVar3;
        f67242q = e0Var.b();
        f67243r = uVar3;
        f67244s = uVar3;
        f67245t = uVar3;
        f67246u = (float) 8.0d;
        f67247v = (float) 20.0d;
        f67248w = uVar3;
        f67249x = uVar3;
        f67250y = uVar2;
        float f10 = (float) 24.0d;
        f67251z = f10;
        A = e0Var.a();
        B = j2.CornerSmall;
        C = uVar3;
        D = uVar3;
        E = uVar;
        F = j2Var;
        G = j2Var2;
        H = uVar3;
        I = uVar3;
        J = uVar3;
        K = uVar3;
        L = uVar3;
        M = uVar3;
        N = uVar3;
        O = f10;
        P = u.SurfaceContainer;
        Q = uVar2;
        R = uVar2;
        S = uVar2;
        T = uVar2;
        U = uVar2;
        V = uVar2;
        W = uVar2;
    }

    private i() {
    }

    @qd.l
    public final j2 A() {
        return B;
    }

    @qd.l
    public final u B() {
        return C;
    }

    @qd.l
    public final u C() {
        return D;
    }

    @qd.l
    public final u D() {
        return E;
    }

    @qd.l
    public final j2 E() {
        return F;
    }

    @qd.l
    public final j2 F() {
        return G;
    }

    @qd.l
    public final u G() {
        return H;
    }

    @qd.l
    public final u H() {
        return I;
    }

    @qd.l
    public final u I() {
        return J;
    }

    @qd.l
    public final u J() {
        return K;
    }

    @qd.l
    public final u K() {
        return L;
    }

    @qd.l
    public final u L() {
        return M;
    }

    @qd.l
    public final u M() {
        return N;
    }

    public final float N() {
        return O;
    }

    @qd.l
    public final u O() {
        return P;
    }

    @qd.l
    public final u P() {
        return Q;
    }

    @qd.l
    public final u Q() {
        return R;
    }

    @qd.l
    public final u R() {
        return S;
    }

    @qd.l
    public final u S() {
        return T;
    }

    @qd.l
    public final u T() {
        return U;
    }

    @qd.l
    public final u U() {
        return V;
    }

    @qd.l
    public final u V() {
        return W;
    }

    @qd.l
    public final u a() {
        return f67227b;
    }

    public final float b() {
        return f67228c;
    }

    public final float c() {
        return f67229d;
    }

    @qd.l
    public final j2 d() {
        return f67230e;
    }

    @qd.l
    public final j2 e() {
        return f67231f;
    }

    @qd.l
    public final u f() {
        return f67232g;
    }

    public final float g() {
        return f67233h;
    }

    public final float h() {
        return f67234i;
    }

    @qd.l
    public final u i() {
        return f67235j;
    }

    public final float j() {
        return f67236k;
    }

    @qd.l
    public final u k() {
        return f67237l;
    }

    public final float l() {
        return f67238m;
    }

    public final float m() {
        return f67239n;
    }

    @qd.l
    public final u n() {
        return f67240o;
    }

    @qd.l
    public final u o() {
        return f67241p;
    }

    public final float p() {
        return f67242q;
    }

    @qd.l
    public final u q() {
        return f67243r;
    }

    @qd.l
    public final u r() {
        return f67244s;
    }

    @qd.l
    public final u s() {
        return f67245t;
    }

    public final float t() {
        return f67246u;
    }

    public final float u() {
        return f67247v;
    }

    @qd.l
    public final u v() {
        return f67248w;
    }

    @qd.l
    public final u w() {
        return f67249x;
    }

    @qd.l
    public final u x() {
        return f67250y;
    }

    public final float y() {
        return f67251z;
    }

    public final float z() {
        return A;
    }
}