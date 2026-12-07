package c0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CheckboxTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b+\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0006R\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010 \u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\"\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010$\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b#\u0010\u0015\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010&\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b%\u0010\u0015\u001a\u0004\b!\u0010\u0016R\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u0010*\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b)\u0010\u0015\u001a\u0004\b%\u0010\u0016R\u0017\u0010,\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b+\u0010\u0015\u001a\u0004\b'\u0010\u0016R\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u00100\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b/\u0010\u0015\u001a\u0004\b+\u0010\u0016R\u0017\u00102\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b1\u0010\u0015\u001a\u0004\b-\u0010\u0016R\u0017\u00104\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b3\u0010\u0015\u001a\u0004\b/\u0010\u0016R\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u00108\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b7\u0010\u0015\u001a\u0004\b3\u0010\u0016R\u0017\u0010:\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b9\u0010\u0015\u001a\u0004\b5\u0010\u0016R\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010>\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b=\u0010\u0015\u001a\u0004\b9\u0010\u0016R\u0017\u0010@\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b?\u0010\u0015\u001a\u0004\b;\u0010\u0016R\u0017\u0010B\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\b=\u0010\bR\u0017\u0010D\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bC\u0010\u0015\u001a\u0004\b?\u0010\u0016R\u0017\u0010F\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010H\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bG\u0010\u0015\u001a\u0004\bC\u0010\u0016R\u0017\u0010J\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bI\u0010\u0015\u001a\u0004\bE\u0010\u0016R\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0006\u001a\u0004\bG\u0010\bR\u0017\u0010P\u001a\u00020L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bI\u0010OR\u0017\u0010R\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\b\u0006\u0010\bR\u0014\u0010T\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u0010\u0006R\u0017\u0010V\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bU\u0010\u0015\u001a\u0004\bM\u0010\u0016R\u0017\u0010X\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\bQ\u0010\bR\u0017\u0010Z\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bY\u0010\u0015\u001a\u0004\bS\u0010\u0016R\u0017\u0010\\\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\bU\u0010\bR\u0017\u0010^\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b]\u0010\u0015\u001a\u0004\bW\u0010\u0016R\u0017\u0010`\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\bY\u0010\bR\u0017\u0010b\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\ba\u0010\u0015\u001a\u0004\b[\u0010\u0016R\u0017\u0010d\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bc\u0010\u0015\u001a\u0004\b]\u0010\u0016R\u0017\u0010f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\be\u0010\u0006\u001a\u0004\b_\u0010\bR\u0017\u0010h\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bg\u0010\u0015\u001a\u0004\ba\u0010\u0016R\u0017\u0010j\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bi\u0010\u0006\u001a\u0004\bc\u0010\bR\u0017\u0010l\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bk\u0010\u0015\u001a\u0004\be\u0010\u0016R\u0017\u0010n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bm\u0010\u0006\u001a\u0004\bg\u0010\bR\u0017\u0010p\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bo\u0010\u0015\u001a\u0004\bi\u0010\u0016R\u0017\u0010r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bq\u0010\u0006\u001a\u0004\bk\u0010\bR\u0017\u0010t\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bs\u0010\u0015\u001a\u0004\bm\u0010\u0016R\u0017\u0010v\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bu\u0010\u0006\u001a\u0004\bo\u0010\b¨\u0006w"}, d2 = {"Lc0/q;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "a", "()F", "ContainerHeight", "Landroidx/compose/foundation/shape/n;", "c", "Landroidx/compose/foundation/shape/n;", "()Landroidx/compose/foundation/shape/n;", "ContainerShape", "d", "ContainerWidth", "e", "IconSize", "Lc0/u;", "f", "Lc0/u;", "()Lc0/u;", "SelectedContainerColor", "g", "SelectedDisabledContainerColor", "", "h", "SelectedDisabledContainerOpacity", "i", "SelectedDisabledContainerOutlineWidth", "j", "SelectedDisabledIconColor", "k", "SelectedErrorContainerColor", "l", "SelectedErrorFocusContainerColor", "m", "SelectedErrorFocusIconColor", "n", "SelectedErrorFocusOutlineWidth", "o", "SelectedErrorHoverContainerColor", "p", "SelectedErrorHoverIconColor", "q", "SelectedErrorHoverOutlineWidth", "r", "SelectedErrorIconColor", "s", "SelectedErrorPressedContainerColor", "t", "SelectedErrorPressedIconColor", "u", "SelectedErrorPressedOutlineWidth", "v", "SelectedFocusContainerColor", "w", "SelectedFocusIconColor", "x", "SelectedFocusOutlineWidth", "y", "SelectedHoverContainerColor", "z", "SelectedHoverIconColor", "A", "SelectedHoverOutlineWidth", "B", "SelectedIconColor", "C", "SelectedOutlineWidth", "D", "SelectedPressedContainerColor", "E", "SelectedPressedIconColor", "SelectedPressedOutlineWidth", "Lc0/j2;", "G", "Lc0/j2;", "()Lc0/j2;", "StateLayerShape", "H", "StateLayerSize", "I", "UnselectedDisabledContainerOpacity", "J", "UnselectedDisabledOutlineColor", "K", "UnselectedDisabledOutlineWidth", "L", "UnselectedErrorFocusOutlineColor", "M", "UnselectedErrorFocusOutlineWidth", "N", "UnselectedErrorHoverOutlineColor", "O", "UnselectedErrorHoverOutlineWidth", "P", "UnselectedErrorOutlineColor", "Q", "UnselectedErrorPressedOutlineColor", "R", "UnselectedErrorPressedOutlineWidth", "S", "UnselectedFocusOutlineColor", "T", "UnselectedFocusOutlineWidth", "U", "UnselectedHoverOutlineColor", "V", "UnselectedHoverOutlineWidth", "W", "UnselectedOutlineColor", "X", "UnselectedOutlineWidth", "Y", "UnselectedPressedOutlineColor", "Z", "UnselectedPressedOutlineWidth", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCheckboxTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckboxTokens.kt\nandroidx/compose/material3/tokens/CheckboxTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,77:1\n118#2:78\n118#2:79\n118#2:80\n118#2:81\n118#2:82\n118#2:83\n118#2:84\n118#2:85\n118#2:86\n118#2:87\n118#2:88\n118#2:89\n118#2:90\n118#2:91\n118#2:92\n118#2:93\n118#2:94\n118#2:95\n118#2:96\n118#2:97\n118#2:98\n*S KotlinDebug\n*F\n+ 1 CheckboxTokens.kt\nandroidx/compose/material3/tokens/CheckboxTokens\n*L\n25#1:78\n26#1:79\n27#1:80\n28#1:81\n32#1:82\n37#1:83\n40#1:84\n44#1:85\n47#1:86\n50#1:87\n52#1:88\n55#1:89\n57#1:90\n60#1:91\n62#1:92\n64#1:93\n67#1:94\n69#1:95\n71#1:96\n73#1:97\n75#1:98\n*E\n"})
public final class q {
    private static final float A;

    @qd.l
    private static final u B;
    private static final float C;

    @qd.l
    private static final u D;

    @qd.l
    private static final u E;
    private static final float F;

    @qd.l
    private static final j2 G;
    private static final float H;
    public static final float I = 0.38f;

    @qd.l
    private static final u J;
    private static final float K;

    @qd.l
    private static final u L;
    private static final float M;

    @qd.l
    private static final u N;
    private static final float O;

    @qd.l
    private static final u P;

    @qd.l
    private static final u Q;
    private static final float R;

    @qd.l
    private static final u S;
    private static final float T;

    @qd.l
    private static final u U;
    private static final float V;

    @qd.l
    private static final u W;
    private static final float X;

    @qd.l
    private static final u Y;
    private static final float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final q f67691a = new q();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f67692a0 = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f67693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.shape.n f67694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f67695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f67696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final u f67697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final u f67698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f67699h = 0.38f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f67700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final u f67701j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final u f67702k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final u f67703l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final u f67704m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f67705n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final u f67706o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final u f67707p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f67708q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final u f67709r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final u f67710s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final u f67711t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f67712u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final u f67713v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final u f67714w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final float f67715x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final u f67716y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final u f67717z;

    static {
        float f10 = (float) 18.0d;
        f67693b = f10;
        float f11 = (float) 2.0d;
        f67694c = androidx.compose.foundation.shape.o.h(f11);
        f67695d = f10;
        f67696e = f10;
        u uVar = u.Primary;
        f67697f = uVar;
        u uVar2 = u.OnSurface;
        f67698g = uVar2;
        float f12 = (float) 0.0d;
        f67700i = f12;
        f67701j = u.Surface;
        u uVar3 = u.Error;
        f67702k = uVar3;
        f67703l = uVar3;
        u uVar4 = u.OnError;
        f67704m = uVar4;
        f67705n = f12;
        f67706o = uVar3;
        f67707p = uVar4;
        f67708q = f12;
        f67709r = uVar4;
        f67710s = uVar3;
        f67711t = uVar4;
        f67712u = f12;
        f67713v = uVar;
        u uVar5 = u.OnPrimary;
        f67714w = uVar5;
        f67715x = f12;
        f67716y = uVar;
        f67717z = uVar5;
        A = f12;
        B = uVar5;
        C = f12;
        D = uVar;
        E = uVar5;
        F = f12;
        G = j2.CornerFull;
        H = (float) 40.0d;
        J = uVar2;
        K = f11;
        L = uVar3;
        M = f11;
        N = uVar3;
        O = f11;
        P = uVar3;
        Q = uVar3;
        R = f11;
        S = uVar2;
        T = f11;
        U = uVar2;
        V = f11;
        W = u.OnSurfaceVariant;
        X = f11;
        Y = uVar2;
        Z = f11;
    }

    private q() {
    }

    public final float A() {
        return C;
    }

    @qd.l
    public final u B() {
        return D;
    }

    @qd.l
    public final u C() {
        return E;
    }

    public final float D() {
        return F;
    }

    @qd.l
    public final j2 E() {
        return G;
    }

    public final float F() {
        return H;
    }

    @qd.l
    public final u G() {
        return J;
    }

    public final float H() {
        return K;
    }

    @qd.l
    public final u I() {
        return L;
    }

    public final float J() {
        return M;
    }

    @qd.l
    public final u K() {
        return N;
    }

    public final float L() {
        return O;
    }

    @qd.l
    public final u M() {
        return P;
    }

    @qd.l
    public final u N() {
        return Q;
    }

    public final float O() {
        return R;
    }

    @qd.l
    public final u P() {
        return S;
    }

    public final float Q() {
        return T;
    }

    @qd.l
    public final u R() {
        return U;
    }

    public final float S() {
        return V;
    }

    @qd.l
    public final u T() {
        return W;
    }

    public final float U() {
        return X;
    }

    @qd.l
    public final u V() {
        return Y;
    }

    public final float W() {
        return Z;
    }

    public final float a() {
        return f67693b;
    }

    @qd.l
    public final androidx.compose.foundation.shape.n b() {
        return f67694c;
    }

    public final float c() {
        return f67695d;
    }

    public final float d() {
        return f67696e;
    }

    @qd.l
    public final u e() {
        return f67697f;
    }

    @qd.l
    public final u f() {
        return f67698g;
    }

    public final float g() {
        return f67700i;
    }

    @qd.l
    public final u h() {
        return f67701j;
    }

    @qd.l
    public final u i() {
        return f67702k;
    }

    @qd.l
    public final u j() {
        return f67703l;
    }

    @qd.l
    public final u k() {
        return f67704m;
    }

    public final float l() {
        return f67705n;
    }

    @qd.l
    public final u m() {
        return f67706o;
    }

    @qd.l
    public final u n() {
        return f67707p;
    }

    public final float o() {
        return f67708q;
    }

    @qd.l
    public final u p() {
        return f67709r;
    }

    @qd.l
    public final u q() {
        return f67710s;
    }

    @qd.l
    public final u r() {
        return f67711t;
    }

    public final float s() {
        return f67712u;
    }

    @qd.l
    public final u t() {
        return f67713v;
    }

    @qd.l
    public final u u() {
        return f67714w;
    }

    public final float v() {
        return f67715x;
    }

    @qd.l
    public final u w() {
        return f67716y;
    }

    @qd.l
    public final u x() {
        return f67717z;
    }

    public final float y() {
        return A;
    }

    @qd.l
    public final u z() {
        return B;
    }
}