package c0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SwitchTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bX\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u0012\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0016\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u001a\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010\u001e\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001b\u0010\rR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u0010)\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(R\u0017\u0010-\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b,\u0010\rR\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b,\u0010\f\u001a\u0004\b.\u0010\rR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u00109\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b6\u0010\f\u001a\u0004\b8\u0010\rR\u0017\u0010;\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b8\u0010\f\u001a\u0004\b:\u0010\rR\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b<\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010E\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bB\u0010\f\u001a\u0004\bD\u0010\rR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\bF\u0010\bR\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\bH\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010L\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\bK\u0010\bR\u0017\u0010N\u001a\u00020%8\u0006¢\u0006\f\n\u0004\bK\u0010'\u001a\u0004\bM\u0010(R\u0017\u0010P\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bM\u0010\f\u001a\u0004\bO\u0010\rR\u0017\u0010R\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bO\u0010\f\u001a\u0004\bQ\u0010\rR\u0017\u0010T\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bQ\u0010\f\u001a\u0004\bS\u0010\rR\u0017\u0010V\u001a\u00020%8\u0006¢\u0006\f\n\u0004\bS\u0010'\u001a\u0004\bU\u0010(R\u0017\u0010X\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bU\u0010\f\u001a\u0004\bW\u0010\rR\u0017\u0010Z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\bY\u0010\bR\u0017\u0010\\\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\b[\u0010\bR\u0017\u0010^\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\b]\u0010\bR\u0017\u0010`\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b]\u0010\u0006\u001a\u0004\b_\u0010\bR\u0017\u0010b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\ba\u0010\bR\u0017\u0010d\u001a\u00020*8\u0006¢\u0006\f\n\u0004\ba\u0010\f\u001a\u0004\bc\u0010\rR\u0017\u0010f\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bc\u0010\f\u001a\u0004\be\u0010\rR\u0017\u0010h\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\be\u0010\u0006\u001a\u0004\bg\u0010\bR\u0017\u0010j\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bg\u0010\u0006\u001a\u0004\bi\u0010\bR\u0017\u0010l\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bi\u0010\u0006\u001a\u0004\bk\u0010\bR\u0017\u0010n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bk\u0010\u0006\u001a\u0004\bm\u0010\bR\u0017\u0010p\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bm\u0010\u0006\u001a\u0004\bo\u0010\bR\u0017\u0010r\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bo\u0010\f\u001a\u0004\bq\u0010\rR\u0017\u0010t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bq\u0010\u0006\u001a\u0004\bs\u0010\bR\u0017\u0010v\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bs\u0010\u0006\u001a\u0004\bu\u0010\bR\u0017\u0010x\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bu\u0010\u0006\u001a\u0004\bw\u0010\bR\u0017\u0010z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bw\u0010\u0006\u001a\u0004\by\u0010\bR\u0017\u0010|\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\by\u0010\u0006\u001a\u0004\b{\u0010\bR\u0017\u0010~\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0006\u001a\u0004\b}\u0010\bR\u0017\u0010\u007f\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b}\u0010\f\u001a\u0004\b&\u0010\rR\u0019\u0010\u0081\u0001\u001a\u00020*8\u0006¢\u0006\r\n\u0005\b\u0080\u0001\u0010\f\u001a\u0004\b+\u0010\r¨\u0006\u0082\u0001"}, d2 = {"Lc0/y2;", "", "<init>", "()V", "Lc0/u;", "b", "Lc0/u;", "a", "()Lc0/u;", "DisabledSelectedHandleColor", "", "c", "F", "()F", "DisabledSelectedHandleOpacity", "d", "DisabledSelectedIconColor", "e", "DisabledSelectedIconOpacity", "f", "DisabledSelectedTrackColor", "g", "DisabledTrackOpacity", "h", "DisabledUnselectedHandleColor", "i", "DisabledUnselectedHandleOpacity", "j", "DisabledUnselectedIconColor", "k", "DisabledUnselectedIconOpacity", "l", "DisabledUnselectedTrackColor", "m", "DisabledUnselectedTrackOutlineColor", "n", "FocusIndicatorColor", "Lc0/j2;", "o", "Lc0/j2;", "()Lc0/j2;", "HandleShape", "Landroidx/compose/ui/unit/i;", "p", "q", "PressedHandleHeight", "r", "PressedHandleWidth", "s", "SelectedFocusHandleColor", "t", "SelectedFocusIconColor", "u", "SelectedFocusTrackColor", "v", "SelectedHandleColor", "w", "SelectedHandleHeight", "x", "SelectedHandleWidth", "y", "SelectedHoverHandleColor", "z", "SelectedHoverIconColor", "A", "SelectedHoverTrackColor", "B", "SelectedIconColor", "C", "SelectedIconSize", "D", "SelectedPressedHandleColor", "E", "SelectedPressedIconColor", "SelectedPressedTrackColor", "G", "SelectedTrackColor", "H", "StateLayerShape", "I", "StateLayerSize", "J", "TrackHeight", "K", "TrackOutlineWidth", "L", "TrackShape", "M", "TrackWidth", "N", "UnselectedFocusHandleColor", "O", "UnselectedFocusIconColor", "P", "UnselectedFocusTrackColor", "Q", "UnselectedFocusTrackOutlineColor", "R", "UnselectedHandleColor", "S", "UnselectedHandleHeight", "T", "UnselectedHandleWidth", "U", "UnselectedHoverHandleColor", "V", "UnselectedHoverIconColor", "W", "UnselectedHoverTrackColor", "X", "UnselectedHoverTrackOutlineColor", "Y", "UnselectedIconColor", "Z", "UnselectedIconSize", "a0", "UnselectedPressedHandleColor", "b0", "UnselectedPressedIconColor", "c0", "UnselectedPressedTrackColor", "d0", "UnselectedPressedTrackOutlineColor", "e0", "UnselectedTrackColor", "f0", "UnselectedTrackOutlineColor", "IconHandleHeight", "g0", "IconHandleWidth", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSwitchTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwitchTokens.kt\nandroidx/compose/material3/tokens/SwitchTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,83:1\n118#2:84\n118#2:85\n118#2:86\n118#2:87\n118#2:88\n118#2:89\n118#2:90\n118#2:91\n118#2:92\n118#2:93\n118#2:94\n118#2:95\n118#2:96\n118#2:97\n*S KotlinDebug\n*F\n+ 1 SwitchTokens.kt\nandroidx/compose/material3/tokens/SwitchTokens\n*L\n38#1:84\n39#1:85\n44#1:86\n45#1:87\n50#1:88\n56#1:89\n57#1:90\n58#1:91\n60#1:92\n66#1:93\n67#1:94\n73#1:95\n80#1:96\n81#1:97\n*E\n"})
public final class y2 {

    @qd.l
    private static final u A;
    private static final float B;

    @qd.l
    private static final u C;

    @qd.l
    private static final u D;

    @qd.l
    private static final u E;

    @qd.l
    private static final u F;

    @qd.l
    private static final j2 G;
    private static final float H;
    private static final float I;
    private static final float J;

    @qd.l
    private static final j2 K;
    private static final float L;

    @qd.l
    private static final u M;

    @qd.l
    private static final u N;

    @qd.l
    private static final u O;

    @qd.l
    private static final u P;

    @qd.l
    private static final u Q;
    private static final float R;
    private static final float S;

    @qd.l
    private static final u T;

    @qd.l
    private static final u U;

    @qd.l
    private static final u V;

    @qd.l
    private static final u W;

    @qd.l
    private static final u X;
    private static final float Y;

    @qd.l
    private static final u Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @qd.l
    private static final u f68406a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    @qd.l
    private static final u f68408b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @qd.l
    private static final u f68410c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final u f68411d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    @qd.l
    private static final u f68412d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f68413e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    @qd.l
    private static final u f68414e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final u f68415f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final float f68416f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f68417g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final float f68418g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final u f68419h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int f68420h0 = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f68421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final u f68422j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f68423k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final u f68424l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final u f68425m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final u f68426n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final j2 f68427o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f68428p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f68429q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final u f68430r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final u f68431s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final u f68432t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final u f68433u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final float f68434v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final float f68435w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final u f68436x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final u f68437y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final u f68438z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final y2 f68405a = new y2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final u f68407b = u.Surface;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f68409c = 1.0f;

    static {
        u uVar = u.OnSurface;
        f68411d = uVar;
        f68413e = 0.38f;
        f68415f = uVar;
        f68417g = 0.12f;
        f68419h = uVar;
        f68421i = 0.38f;
        u uVar2 = u.SurfaceContainerHighest;
        f68422j = uVar2;
        f68423k = 0.38f;
        f68424l = uVar2;
        f68425m = uVar;
        f68426n = u.Secondary;
        j2 j2Var = j2.CornerFull;
        f68427o = j2Var;
        float f10 = (float) 28.0d;
        f68428p = f10;
        f68429q = f10;
        u uVar3 = u.PrimaryContainer;
        f68430r = uVar3;
        u uVar4 = u.OnPrimaryContainer;
        f68431s = uVar4;
        u uVar5 = u.Primary;
        f68432t = uVar5;
        f68433u = u.OnPrimary;
        float f11 = (float) 24.0d;
        f68434v = f11;
        f68435w = f11;
        f68436x = uVar3;
        f68437y = uVar4;
        f68438z = uVar5;
        A = uVar4;
        float f12 = (float) 16.0d;
        B = f12;
        C = uVar3;
        D = uVar4;
        E = uVar5;
        F = uVar5;
        G = j2Var;
        H = (float) 40.0d;
        I = (float) 32.0d;
        J = (float) 2.0d;
        K = j2Var;
        L = (float) 52.0d;
        u uVar6 = u.OnSurfaceVariant;
        M = uVar6;
        N = uVar2;
        O = uVar2;
        u uVar7 = u.Outline;
        P = uVar7;
        Q = uVar7;
        R = f12;
        S = f12;
        T = uVar6;
        U = uVar2;
        V = uVar2;
        W = uVar7;
        X = uVar2;
        Y = f12;
        Z = uVar6;
        f68406a0 = uVar2;
        f68408b0 = uVar2;
        f68410c0 = uVar7;
        f68412d0 = uVar2;
        f68414e0 = uVar7;
        f68416f0 = f11;
        f68418g0 = f11;
    }

    private y2() {
    }

    @qd.l
    public final u A() {
        return f68438z;
    }

    @qd.l
    public final u B() {
        return A;
    }

    public final float C() {
        return B;
    }

    @qd.l
    public final u D() {
        return C;
    }

    @qd.l
    public final u E() {
        return D;
    }

    @qd.l
    public final u F() {
        return E;
    }

    @qd.l
    public final u G() {
        return F;
    }

    @qd.l
    public final j2 H() {
        return G;
    }

    public final float I() {
        return H;
    }

    public final float J() {
        return I;
    }

    public final float K() {
        return J;
    }

    @qd.l
    public final j2 L() {
        return K;
    }

    public final float M() {
        return L;
    }

    @qd.l
    public final u N() {
        return M;
    }

    @qd.l
    public final u O() {
        return N;
    }

    @qd.l
    public final u P() {
        return O;
    }

    @qd.l
    public final u Q() {
        return P;
    }

    @qd.l
    public final u R() {
        return Q;
    }

    public final float S() {
        return R;
    }

    public final float T() {
        return S;
    }

    @qd.l
    public final u U() {
        return T;
    }

    @qd.l
    public final u V() {
        return U;
    }

    @qd.l
    public final u W() {
        return V;
    }

    @qd.l
    public final u X() {
        return W;
    }

    @qd.l
    public final u Y() {
        return X;
    }

    public final float Z() {
        return Y;
    }

    @qd.l
    public final u a() {
        return f68407b;
    }

    @qd.l
    public final u a0() {
        return Z;
    }

    public final float b() {
        return f68409c;
    }

    @qd.l
    public final u b0() {
        return f68406a0;
    }

    @qd.l
    public final u c() {
        return f68411d;
    }

    @qd.l
    public final u c0() {
        return f68408b0;
    }

    public final float d() {
        return f68413e;
    }

    @qd.l
    public final u d0() {
        return f68410c0;
    }

    @qd.l
    public final u e() {
        return f68415f;
    }

    @qd.l
    public final u e0() {
        return f68412d0;
    }

    public final float f() {
        return f68417g;
    }

    @qd.l
    public final u f0() {
        return f68414e0;
    }

    @qd.l
    public final u g() {
        return f68419h;
    }

    public final float h() {
        return f68421i;
    }

    @qd.l
    public final u i() {
        return f68422j;
    }

    public final float j() {
        return f68423k;
    }

    @qd.l
    public final u k() {
        return f68424l;
    }

    @qd.l
    public final u l() {
        return f68425m;
    }

    @qd.l
    public final u m() {
        return f68426n;
    }

    @qd.l
    public final j2 n() {
        return f68427o;
    }

    public final float o() {
        return f68416f0;
    }

    public final float p() {
        return f68418g0;
    }

    public final float q() {
        return f68428p;
    }

    public final float r() {
        return f68429q;
    }

    @qd.l
    public final u s() {
        return f68430r;
    }

    @qd.l
    public final u t() {
        return f68431s;
    }

    @qd.l
    public final u u() {
        return f68432t;
    }

    @qd.l
    public final u v() {
        return f68433u;
    }

    public final float w() {
        return f68434v;
    }

    public final float x() {
        return f68435w;
    }

    @qd.l
    public final u y() {
        return f68436x;
    }

    @qd.l
    public final u z() {
        return f68437y;
    }
}