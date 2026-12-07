package c0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SliderTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\bW\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0017\u0010 \u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u0010\"\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b!\u0010\u0013\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010$\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b#\u0010\u0013\u001a\u0004\b!\u0010\u0014R\u0017\u0010&\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b#\u0010\u001dR\u001a\u0010(\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b%\u0010\bR\u0017\u0010*\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b'\u0010\u001dR\u001a\u0010,\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010.\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u00100\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b/\u0010\u001c\u001a\u0004\b-\u0010\u001dR\u001a\u00102\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u00104\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b3\u0010\u001c\u001a\u0004\b1\u0010\u001dR\u0017\u00106\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b5\u0010\u001c\u001a\u0004\b3\u0010\u001dR\u0017\u00108\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u0010:\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b9\u0010\u001c\u001a\u0004\b7\u0010\u001dR\u0017\u0010<\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b;\u0010\u001c\u001a\u0004\b9\u0010\u001dR\u0017\u0010>\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b=\u0010\u001c\u001a\u0004\b;\u0010\u001dR\u0017\u0010@\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b?\u0010\u0006\u001a\u0004\b=\u0010\bR\u0017\u0010B\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bA\u0010\u0013\u001a\u0004\b?\u0010\u0014R\u0017\u0010D\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010F\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bE\u0010\u001c\u001a\u0004\bC\u0010\u001dR\u0017\u0010H\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bE\u0010\bR\u0017\u0010J\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bI\u0010\u001c\u001a\u0004\bG\u0010\u001dR\u001a\u0010K\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\u0006\u001a\u0004\bI\u0010\bR\u0017\u0010M\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bL\u0010\u001c\u001a\u0004\b\u0006\u0010\u001dR\u0017\u0010O\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010Q\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bP\u0010\u0013\u001a\u0004\bN\u0010\u0014R\u0017\u0010S\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bR\u0010\u001c\u001a\u0004\bP\u0010\u001dR\u0017\u0010U\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bT\u0010\u001c\u001a\u0004\bR\u0010\u001dR\u0017\u0010W\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bV\u0010\u001c\u001a\u0004\bT\u0010\u001dR\u0017\u0010Y\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bX\u0010\u001c\u001a\u0004\bV\u0010\u001dR\u0017\u0010[\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bZ\u0010\u0006\u001a\u0004\bX\u0010\bR\u0017\u0010]\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\\\u0010\u001c\u001a\u0004\bZ\u0010\u001dR\u0017\u0010_\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b^\u0010\u001c\u001a\u0004\b\\\u0010\u001dR\u0017\u0010a\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b`\u0010\u001c\u001a\u0004\b^\u0010\u001dR\u0017\u0010c\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bb\u0010\u001c\u001a\u0004\b`\u0010\u001dR\u0017\u0010e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bd\u0010\u001c\u001a\u0004\bb\u0010\u001dR\u0017\u0010g\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bf\u0010\u0013\u001a\u0004\bd\u0010\u0014R\u0017\u0010i\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bh\u0010\u0006\u001a\u0004\bf\u0010\bR\u0017\u0010k\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\bh\u0010\bR\u0017\u0010m\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bl\u0010\u0006\u001a\u0004\bj\u0010\bR\u0017\u0010o\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bn\u0010\u001c\u001a\u0004\bl\u0010\u001dR\u0017\u0010q\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bp\u0010\u001c\u001a\u0004\bn\u0010\u001dR\u0017\u0010v\u001a\u00020r8\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bp\u0010u¨\u0006w"}, d2 = {"Lc0/m2;", "", "<init>", "()V", "", "b", "F", "a", "()F", "ActiveContainerOpacity", "Landroidx/compose/ui/unit/i;", "c", "ActiveHandleHeight", "d", "ActiveHandleLeadingSpace", "e", "ActiveHandlePadding", "Lc0/j2;", "f", "Lc0/j2;", "()Lc0/j2;", "ActiveHandleShape", "g", "ActiveHandleTrailingSpace", "h", "ActiveHandleWidth", "Lc0/u;", "i", "Lc0/u;", "()Lc0/u;", "ActiveTrackColor", "j", "ActiveTrackHeight", "k", "ActiveTrackShape", "l", "ActiveTrackShapeLeading", "m", "DisabledActiveTrackColor", "n", "DisabledActiveTrackOpacity", "o", "DisabledHandleColor", "p", "DisabledHandleOpacity", "q", "DisabledHandleWidth", "r", "DisabledInactiveTrackColor", "s", "DisabledInactiveTrackOpacity", "t", "DisabledStopColor", "u", "FocusActiveTrackColor", "v", "FocusHandleWidth", "w", "FocusInactiveTrackColor", "x", "FocusStopColor", "y", "HandleColor", "z", "HandleHeight", "A", "HandleShape", "B", "HandleWidth", "C", "HoverHandleColor", "D", "HoverHandleWidth", "E", "HoverStopColor", "InactiveContainerOpacity", "G", "InactiveTrackColor", "H", "InactiveTrackHeight", "I", "InactiveTrackShape", "J", "LabelContainerColor", "K", "LabelTextColor", "L", "PressedActiveTrackColor", "M", "PressedHandleColor", "N", "PressedHandleWidth", "O", "PressedInactiveTrackColor", "P", "PressedStopColor", "Q", "SliderActiveHandleColor", "R", "StopIndicatorColor", "S", "StopIndicatorColorSelected", "T", "StopIndicatorShape", "U", "StopIndicatorSize", "V", "StopIndicatorTrailingSpace", "W", "ValueIndicatorActiveBottomSpace", "X", "ValueIndicatorContainerColor", "Y", "ValueIndicatorLabelTextColor", "Lc0/f3;", "Z", "Lc0/f3;", "()Lc0/f3;", "ValueIndicatorLabelTextFont", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSliderTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SliderTokens.kt\nandroidx/compose/material3/tokens/SliderTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,76:1\n118#2:77\n118#2:78\n118#2:79\n118#2:80\n118#2:81\n118#2:82\n118#2:83\n118#2:84\n118#2:85\n118#2:86\n118#2:87\n118#2:88\n118#2:89\n118#2:90\n118#2:91\n118#2:92\n*S KotlinDebug\n*F\n+ 1 SliderTokens.kt\nandroidx/compose/material3/tokens/SliderTokens\n*L\n25#1:77\n26#1:78\n27#1:79\n29#1:80\n30#1:81\n32#1:82\n39#1:83\n44#1:84\n48#1:85\n50#1:86\n52#1:87\n56#1:88\n62#1:89\n69#1:90\n70#1:91\n71#1:92\n*E\n"})
public final class m2 {

    @qd.l
    private static final j2 A;
    private static final float B;

    @qd.l
    private static final u C;
    private static final float D;

    @qd.l
    private static final u E;
    private static final float F;

    @qd.l
    private static final u G;
    private static final float H;

    @qd.l
    private static final j2 I;

    @qd.l
    private static final u J;

    @qd.l
    private static final u K;

    @qd.l
    private static final u L;

    @qd.l
    private static final u M;
    private static final float N;

    @qd.l
    private static final u O;

    @qd.l
    private static final u P;

    @qd.l
    private static final u Q;

    @qd.l
    private static final u R;

    @qd.l
    private static final u S;

    @qd.l
    private static final j2 T;
    private static final float U;
    private static final float V;
    private static final float W;

    @qd.l
    private static final u X;

    @qd.l
    private static final u Y;

    @qd.l
    private static final f3 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m2 f67505a = new m2();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f67506a0 = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f67507b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f67508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f67509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f67510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final j2 f67511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f67512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f67513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final u f67514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f67515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final j2 f67516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final j2 f67517l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final u f67518m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f67519n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final u f67520o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f67521p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f67522q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final u f67523r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f67524s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final u f67525t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final u f67526u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final float f67527v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final u f67528w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final u f67529x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final u f67530y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final float f67531z;

    static {
        float f10 = (float) 44.0d;
        f67508c = f10;
        float f11 = (float) 6.0d;
        f67509d = f11;
        f67510e = f11;
        j2 j2Var = j2.CornerFull;
        f67511f = j2Var;
        f67512g = f11;
        float f12 = (float) 4.0d;
        f67513h = f12;
        u uVar = u.Primary;
        f67514i = uVar;
        float f13 = (float) 16.0d;
        f67515j = f13;
        f67516k = j2Var;
        f67517l = j2Var;
        u uVar2 = u.OnSurface;
        f67518m = uVar2;
        f67519n = 0.38f;
        f67520o = uVar2;
        f67521p = 0.38f;
        f67522q = f12;
        f67523r = uVar2;
        f67524s = 0.12f;
        f67525t = uVar2;
        f67526u = uVar;
        float f14 = (float) 2.0d;
        f67527v = f14;
        u uVar3 = u.SecondaryContainer;
        f67528w = uVar3;
        f67529x = uVar;
        f67530y = uVar;
        f67531z = f10;
        A = j2Var;
        B = f12;
        C = uVar;
        D = f12;
        E = uVar;
        F = 1.0f;
        G = uVar3;
        H = f13;
        I = j2Var;
        J = uVar;
        u uVar4 = u.InverseOnSurface;
        K = uVar4;
        L = uVar;
        M = uVar;
        N = f14;
        O = uVar3;
        P = uVar;
        Q = uVar;
        R = uVar3;
        S = uVar3;
        T = j2Var;
        U = f12;
        V = f11;
        W = (float) 12.0d;
        X = u.InverseSurface;
        Y = uVar4;
        Z = f3.LabelLarge;
    }

    private m2() {
    }

    public final float A() {
        return B;
    }

    @qd.l
    public final u B() {
        return C;
    }

    public final float C() {
        return D;
    }

    @qd.l
    public final u D() {
        return E;
    }

    public final float E() {
        return F;
    }

    @qd.l
    public final u F() {
        return G;
    }

    public final float G() {
        return H;
    }

    @qd.l
    public final j2 H() {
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

    public final float M() {
        return N;
    }

    @qd.l
    public final u N() {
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
    public final j2 S() {
        return T;
    }

    public final float T() {
        return U;
    }

    public final float U() {
        return V;
    }

    public final float V() {
        return W;
    }

    @qd.l
    public final u W() {
        return X;
    }

    @qd.l
    public final u X() {
        return Y;
    }

    @qd.l
    public final f3 Y() {
        return Z;
    }

    public final float a() {
        return f67507b;
    }

    public final float b() {
        return f67508c;
    }

    public final float c() {
        return f67509d;
    }

    public final float d() {
        return f67510e;
    }

    @qd.l
    public final j2 e() {
        return f67511f;
    }

    public final float f() {
        return f67512g;
    }

    public final float g() {
        return f67513h;
    }

    @qd.l
    public final u h() {
        return f67514i;
    }

    public final float i() {
        return f67515j;
    }

    @qd.l
    public final j2 j() {
        return f67516k;
    }

    @qd.l
    public final j2 k() {
        return f67517l;
    }

    @qd.l
    public final u l() {
        return f67518m;
    }

    public final float m() {
        return f67519n;
    }

    @qd.l
    public final u n() {
        return f67520o;
    }

    public final float o() {
        return f67521p;
    }

    public final float p() {
        return f67522q;
    }

    @qd.l
    public final u q() {
        return f67523r;
    }

    public final float r() {
        return f67524s;
    }

    @qd.l
    public final u s() {
        return f67525t;
    }

    @qd.l
    public final u t() {
        return f67526u;
    }

    public final float u() {
        return f67527v;
    }

    @qd.l
    public final u v() {
        return f67528w;
    }

    @qd.l
    public final u w() {
        return f67529x;
    }

    @qd.l
    public final u x() {
        return f67530y;
    }

    public final float y() {
        return f67531z;
    }

    @qd.l
    public final j2 z() {
        return A;
    }
}