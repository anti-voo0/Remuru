package c0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InputChipTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\bY\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001d\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010 \u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014R\u001a\u0010#\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010'\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b&\u0010\u0014R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00100\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b.\u0010\u0012\u001a\u0004\b/\u0010\u0014R\u0017\u00102\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b1\u0010\u0014R\u0017\u00104\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b3\u0010\u0014R\u0017\u00106\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b$\u0010\u0012\u001a\u0004\b5\u0010\u0014R\u0017\u00108\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b&\u0010\u0012\u001a\u0004\b7\u0010\u0014R\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010=\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b;\u0010\u0012\u001a\u0004\b<\u0010\u0014R\u0017\u0010?\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b/\u0010\u0012\u001a\u0004\b>\u0010\u0014R\u0017\u0010A\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b1\u0010\u0012\u001a\u0004\b@\u0010\u0014R\u0017\u0010D\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bB\u0010\u0012\u001a\u0004\bC\u0010\u0014R\u0017\u0010G\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bE\u0010\u0012\u001a\u0004\bF\u0010\u0014R\u0017\u0010I\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b3\u0010\u0012\u001a\u0004\bH\u0010\u0014R\u0017\u0010L\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bJ\u0010\u0012\u001a\u0004\bK\u0010\u0014R\u0017\u0010O\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010\u0006\u001a\u0004\bN\u0010\bR\u0017\u0010Q\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b5\u0010\u0012\u001a\u0004\bP\u0010\u0014R\u0017\u0010T\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bR\u0010\r\u001a\u0004\bS\u0010\u000fR\u0017\u0010V\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010W\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010X\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014R\u001a\u0010Y\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u0010Z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010\\\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b[\u0010\u0012\u001a\u0004\bB\u0010\u0014R\u0017\u0010^\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b]\u0010\u0012\u001a\u0004\bJ\u0010\u0014R\u0017\u0010`\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b_\u0010\u0012\u001a\u0004\bR\u0010\u0014R\u0017\u0010b\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\ba\u0010\u0012\u001a\u0004\b\u0006\u0010\u0014R\u0017\u0010c\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b>\u0010\u0012\u001a\u0004\b[\u0010\u0014R\u0017\u0010e\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bd\u0010\u0012\u001a\u0004\bd\u0010\u0014R\u0017\u0010h\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bf\u0010\u0012\u001a\u0004\bg\u0010\u0014R\u0017\u0010j\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b@\u0010\u0012\u001a\u0004\bi\u0010\u0014R\u0017\u0010l\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bg\u0010\u0012\u001a\u0004\bk\u0010\u0014R\u0017\u0010n\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bC\u0010\u0012\u001a\u0004\bm\u0010\u0014R\u0017\u0010p\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bo\u0010\u0012\u001a\u0004\b)\u0010\u0014R\u001a\u0010q\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u0010r\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bi\u0010\u0012\u001a\u0004\bE\u0010\u0014R\u0017\u0010t\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bs\u0010\u0012\u001a\u0004\bM\u0010\u0014R\u0017\u0010u\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bH\u0010\u0012\u001a\u0004\bU\u0010\u0014R\u0017\u0010v\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bk\u0010\u0012\u001a\u0004\b]\u0010\u0014R\u0017\u0010w\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bK\u0010\u0012\u001a\u0004\b_\u0010\u0014R\u0017\u0010x\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\ba\u0010\bR\u0017\u0010y\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bP\u0010\u0012\u001a\u0004\bf\u0010\u0014R\u0017\u0010z\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bm\u0010\u0012\u001a\u0004\bo\u0010\u0014R\u0017\u0010|\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b{\u0010\u0012\u001a\u0004\bs\u0010\u0014R\u0017\u0010~\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b}\u0010\u0012\u001a\u0004\b{\u0010\u0014R\u0018\u0010\u0080\u0001\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u007f\u0010\u0012\u001a\u0004\b}\u0010\u0014¨\u0006\u0081\u0001"}, d2 = {"Lc0/a1;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "c", "()F", "ContainerElevation", "d", "ContainerHeight", "Lc0/j2;", "Lc0/j2;", "e", "()Lc0/j2;", "ContainerShape", "Lc0/u;", "Lc0/u;", "g", "()Lc0/u;", "DisabledLabelTextColor", "", "f", "h", "DisabledLabelTextOpacity", "k", "DisabledSelectedContainerColor", "l", "DisabledSelectedContainerOpacity", "i", "o", "DisabledUnselectedOutlineColor", "j", "p", "DisabledUnselectedOutlineOpacity", "q", "DraggedContainerElevation", "r", "FocusIndicatorColor", "Lc0/f3;", "m", "Lc0/f3;", "s", "()Lc0/f3;", "LabelTextFont", "n", "u", "SelectedContainerColor", "v", "SelectedDraggedLabelTextColor", "y", "SelectedFocusLabelTextColor", "B", "SelectedHoverLabelTextColor", "E", "SelectedLabelTextColor", "G", "SelectedOutlineWidth", "t", "H", "SelectedPressedLabelTextColor", "M", "UnselectedDraggedLabelTextColor", "P", "UnselectedFocusLabelTextColor", "w", "R", "UnselectedFocusOutlineColor", "x", "T", "UnselectedHoverLabelTextColor", "W", "UnselectedLabelTextColor", "z", "Y", "UnselectedOutlineColor", "A", "Z", "UnselectedOutlineWidth", "a0", "UnselectedPressedLabelTextColor", "C", "a", "AvatarShape", "D", "AvatarSize", "DisabledAvatarOpacity", "DisabledLeadingIconColor", "DisabledLeadingIconOpacity", "LeadingIconSize", "I", "SelectedDraggedLeadingIconColor", "J", "SelectedFocusLeadingIconColor", "K", "SelectedHoverLeadingIconColor", "L", "SelectedLeadingIconColor", "SelectedPressedLeadingIconColor", "N", "UnselectedDraggedLeadingIconColor", "O", "Q", "UnselectedFocusLeadingIconColor", "U", "UnselectedHoverLeadingIconColor", "X", "UnselectedLeadingIconColor", "b0", "UnselectedPressedLeadingIconColor", "S", "DisabledTrailingIconColor", "DisabledTrailingIconOpacity", "SelectedDraggedTrailingIconColor", "V", "SelectedFocusTrailingIconColor", "SelectedHoverTrailingIconColor", "SelectedPressedTrailingIconColor", "SelectedTrailingIconColor", "TrailingIconSize", "UnselectedDraggedTrailingIconColor", "UnselectedFocusTrailingIconColor", "c0", "UnselectedHoverTrailingIconColor", "d0", "UnselectedPressedTrailingIconColor", "e0", "UnselectedTrailingIconColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nInputChipTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputChipTokens.kt\nandroidx/compose/material3/tokens/InputChipTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,81:1\n118#2:82\n118#2:83\n118#2:84\n118#2:85\n118#2:86\n118#2:87\n*S KotlinDebug\n*F\n+ 1 InputChipTokens.kt\nandroidx/compose/material3/tokens/InputChipTokens\n*L\n25#1:82\n41#1:83\n49#1:84\n52#1:85\n56#1:86\n74#1:87\n*E\n"})
public final class a1 {
    private static final float A;

    @qd.l
    private static final u B;

    @qd.l
    private static final j2 C;
    private static final float D;
    private static final float E;

    @qd.l
    private static final u F;
    private static final float G;
    private static final float H;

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
    private static final float T;

    @qd.l
    private static final u U;

    @qd.l
    private static final u V;

    @qd.l
    private static final u W;

    @qd.l
    private static final u X;

    @qd.l
    private static final u Y;
    private static final float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a1 f66632a = new a1();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @qd.l
    private static final u f66633a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f66634b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    @qd.l
    private static final u f66635b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f66636c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @qd.l
    private static final u f66637c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final j2 f66638d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    @qd.l
    private static final u f66639d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final u f66640e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    @qd.l
    private static final u f66641e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f66642f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int f66643f0 = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final u f66644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f66645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final u f66646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f66647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f66648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final u f66649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final f3 f66650m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final u f66651n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final u f66652o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final u f66653p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final u f66654q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final u f66655r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f66656s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final u f66657t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final u f66658u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final u f66659v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final u f66660w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final u f66661x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final u f66662y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final u f66663z;

    static {
        e0 e0Var = e0.f67017a;
        f66634b = e0Var.a();
        f66636c = (float) 32.0d;
        f66638d = j2.CornerSmall;
        u uVar = u.OnSurface;
        f66640e = uVar;
        f66642f = 0.38f;
        f66644g = uVar;
        f66645h = 0.12f;
        f66646i = uVar;
        f66647j = 0.12f;
        f66648k = e0Var.e();
        f66649l = u.Secondary;
        f66650m = f3.LabelLarge;
        f66651n = u.SecondaryContainer;
        u uVar2 = u.OnSecondaryContainer;
        f66652o = uVar2;
        f66653p = uVar2;
        f66654q = uVar2;
        f66655r = uVar2;
        f66656s = (float) 0.0d;
        f66657t = uVar2;
        u uVar3 = u.OnSurfaceVariant;
        f66658u = uVar3;
        f66659v = uVar3;
        f66660w = uVar3;
        f66661x = uVar3;
        f66662y = uVar3;
        f66663z = u.OutlineVariant;
        A = (float) 1.0d;
        B = uVar3;
        C = j2.CornerFull;
        D = (float) 24.0d;
        E = 0.38f;
        F = uVar;
        G = 0.38f;
        float f10 = (float) 18.0d;
        H = f10;
        I = uVar2;
        u uVar4 = u.Primary;
        J = uVar4;
        K = uVar4;
        L = uVar4;
        M = uVar4;
        N = uVar3;
        O = uVar4;
        P = uVar4;
        Q = uVar3;
        R = uVar4;
        S = uVar;
        T = 0.38f;
        U = uVar4;
        V = uVar2;
        W = uVar2;
        X = uVar2;
        Y = uVar2;
        Z = f10;
        f66633a0 = uVar4;
        f66635b0 = uVar3;
        f66637c0 = uVar3;
        f66639d0 = uVar3;
        f66641e0 = uVar3;
    }

    private a1() {
    }

    @qd.l
    public final u A() {
        return V;
    }

    @qd.l
    public final u B() {
        return f66654q;
    }

    @qd.l
    public final u C() {
        return K;
    }

    @qd.l
    public final u D() {
        return W;
    }

    @qd.l
    public final u E() {
        return f66655r;
    }

    @qd.l
    public final u F() {
        return L;
    }

    public final float G() {
        return f66656s;
    }

    @qd.l
    public final u H() {
        return f66657t;
    }

    @qd.l
    public final u I() {
        return M;
    }

    @qd.l
    public final u J() {
        return X;
    }

    @qd.l
    public final u K() {
        return Y;
    }

    public final float L() {
        return Z;
    }

    @qd.l
    public final u M() {
        return f66658u;
    }

    @qd.l
    public final u N() {
        return N;
    }

    @qd.l
    public final u O() {
        return f66633a0;
    }

    @qd.l
    public final u P() {
        return f66659v;
    }

    @qd.l
    public final u Q() {
        return O;
    }

    @qd.l
    public final u R() {
        return f66660w;
    }

    @qd.l
    public final u S() {
        return f66635b0;
    }

    @qd.l
    public final u T() {
        return f66661x;
    }

    @qd.l
    public final u U() {
        return P;
    }

    @qd.l
    public final u V() {
        return f66637c0;
    }

    @qd.l
    public final u W() {
        return f66662y;
    }

    @qd.l
    public final u X() {
        return Q;
    }

    @qd.l
    public final u Y() {
        return f66663z;
    }

    public final float Z() {
        return A;
    }

    @qd.l
    public final j2 a() {
        return C;
    }

    @qd.l
    public final u a0() {
        return B;
    }

    public final float b() {
        return D;
    }

    @qd.l
    public final u b0() {
        return R;
    }

    public final float c() {
        return f66634b;
    }

    @qd.l
    public final u c0() {
        return f66639d0;
    }

    public final float d() {
        return f66636c;
    }

    @qd.l
    public final u d0() {
        return f66641e0;
    }

    @qd.l
    public final j2 e() {
        return f66638d;
    }

    public final float f() {
        return E;
    }

    @qd.l
    public final u g() {
        return f66640e;
    }

    public final float h() {
        return f66642f;
    }

    @qd.l
    public final u i() {
        return F;
    }

    public final float j() {
        return G;
    }

    @qd.l
    public final u k() {
        return f66644g;
    }

    public final float l() {
        return f66645h;
    }

    @qd.l
    public final u m() {
        return S;
    }

    public final float n() {
        return T;
    }

    @qd.l
    public final u o() {
        return f66646i;
    }

    public final float p() {
        return f66647j;
    }

    public final float q() {
        return f66648k;
    }

    @qd.l
    public final u r() {
        return f66649l;
    }

    @qd.l
    public final f3 s() {
        return f66650m;
    }

    public final float t() {
        return H;
    }

    @qd.l
    public final u u() {
        return f66651n;
    }

    @qd.l
    public final u v() {
        return f66652o;
    }

    @qd.l
    public final u w() {
        return I;
    }

    @qd.l
    public final u x() {
        return U;
    }

    @qd.l
    public final u y() {
        return f66653p;
    }

    @qd.l
    public final u z() {
        return J;
    }
}