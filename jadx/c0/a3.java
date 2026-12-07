package c0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TimeInputTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b@\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0017\u0010\u001e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u0019\u0010\rR\u0017\u0010 \u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0011\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\"\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b\u001f\u0010\rR\u0017\u0010$\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b!\u0010\u001bR\u0017\u0010&\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u0010(\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010\f\u001a\u0004\b%\u0010\rR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b'\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u00102\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u00104\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b3\u0010\bR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010>\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b=\u0010\f\u001a\u0004\b;\u0010\rR\u0017\u0010@\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010\u0011\u001a\u0004\b=\u0010\u0012R\u0017\u0010B\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bA\u0010\f\u001a\u0004\b?\u0010\rR\u0017\u0010D\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010F\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\bC\u0010\bR\u0017\u0010H\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bE\u0010\bR\u0017\u0010J\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bI\u0010\f\u001a\u0004\bG\u0010\rR\u0017\u0010L\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bI\u0010\bR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\bK\u0010\bR\u0017\u0010O\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bN\u0010\u001a\u001a\u0004\b\f\u0010\u001bR\u0017\u0010Q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bP\u0010\u0006\u001a\u0004\bN\u0010\bR\u0017\u0010S\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bR\u0010\u001a\u001a\u0004\bP\u0010\u001bR\u0017\u0010U\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bR\u0010\bR\u0017\u0010W\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bV\u0010\u001a\u001a\u0004\bT\u0010\u001b¨\u0006X"}, d2 = {"Lc0/a3;", "", "<init>", "()V", "Lc0/u;", "b", "Lc0/u;", "a", "()Lc0/u;", "ContainerColor", "Landroidx/compose/ui/unit/i;", "c", "F", "()F", "ContainerElevation", "Lc0/j2;", "d", "Lc0/j2;", "()Lc0/j2;", "ContainerShape", "e", "FocusIndicatorColor", "f", "HeadlineColor", "Lc0/f3;", "g", "Lc0/f3;", "()Lc0/f3;", "HeadlineFont", "h", "PeriodSelectorContainerHeight", "i", "PeriodSelectorContainerShape", "j", "PeriodSelectorContainerWidth", "k", "PeriodSelectorLabelTextFont", "l", "PeriodSelectorOutlineColor", "m", "PeriodSelectorOutlineWidth", "n", "PeriodSelectorSelectedContainerColor", "o", "PeriodSelectorSelectedFocusLabelTextColor", "p", "PeriodSelectorSelectedHoverLabelTextColor", "q", "PeriodSelectorSelectedLabelTextColor", "r", "PeriodSelectorSelectedPressedLabelTextColor", "s", "PeriodSelectorUnselectedFocusLabelTextColor", "t", "PeriodSelectorUnselectedHoverLabelTextColor", "u", "PeriodSelectorUnselectedLabelTextColor", "v", "PeriodSelectorUnselectedPressedLabelTextColor", "w", "TimeFieldContainerColor", "x", "TimeFieldContainerHeight", "y", "TimeFieldContainerShape", "z", "TimeFieldContainerWidth", "A", "TimeFieldFocusContainerColor", "B", "TimeFieldFocusLabelTextColor", "C", "TimeFieldFocusOutlineColor", "D", "TimeFieldFocusOutlineWidth", "E", "TimeFieldHoverLabelTextColor", "TimeFieldLabelTextColor", "G", "TimeFieldLabelTextFont", "H", "TimeFieldSeparatorColor", "I", "TimeFieldSeparatorFont", "J", "TimeFieldSupportingTextColor", "K", "TimeFieldSupportingTextFont", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nTimeInputTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeInputTokens.kt\nandroidx/compose/material3/tokens/TimeInputTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,61:1\n118#2:62\n118#2:63\n118#2:64\n118#2:65\n118#2:66\n118#2:67\n*S KotlinDebug\n*F\n+ 1 TimeInputTokens.kt\nandroidx/compose/material3/tokens/TimeInputTokens\n*L\n30#1:62\n32#1:63\n35#1:64\n46#1:65\n48#1:66\n52#1:67\n*E\n"})
public final class a3 {

    @qd.l
    private static final u A;

    @qd.l
    private static final u B;

    @qd.l
    private static final u C;
    private static final float D;

    @qd.l
    private static final u E;

    @qd.l
    private static final u F;

    @qd.l
    private static final f3 G;

    @qd.l
    private static final u H;

    @qd.l
    private static final f3 I;

    @qd.l
    private static final u J;

    @qd.l
    private static final f3 K;
    public static final int L = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a3 f66670a = new a3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final u f66671b = u.SurfaceContainerHigh;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f66672c = e0.f67017a.d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final j2 f66673d = j2.CornerExtraLarge;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final u f66674e = u.Secondary;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final u f66675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final f3 f66676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f66677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final j2 f66678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f66679j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final f3 f66680k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final u f66681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f66682m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final u f66683n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final u f66684o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final u f66685p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final u f66686q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final u f66687r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final u f66688s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final u f66689t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final u f66690u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final u f66691v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final u f66692w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final float f66693x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final j2 f66694y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final float f66695z;

    static {
        u uVar = u.OnSurfaceVariant;
        f66675f = uVar;
        f66676g = f3.LabelMedium;
        float f10 = (float) 72.0d;
        f66677h = f10;
        j2 j2Var = j2.CornerSmall;
        f66678i = j2Var;
        f66679j = (float) 52.0d;
        f66680k = f3.TitleMedium;
        f66681l = u.Outline;
        f66682m = (float) 1.0d;
        f66683n = u.TertiaryContainer;
        u uVar2 = u.OnTertiaryContainer;
        f66684o = uVar2;
        f66685p = uVar2;
        f66686q = uVar2;
        f66687r = uVar2;
        f66688s = uVar;
        f66689t = uVar;
        f66690u = uVar;
        f66691v = uVar;
        f66692w = u.SurfaceContainerHighest;
        f66693x = f10;
        f66694y = j2Var;
        f66695z = (float) 96.0d;
        A = u.PrimaryContainer;
        B = u.OnPrimaryContainer;
        C = u.Primary;
        D = (float) 2.0d;
        u uVar3 = u.OnSurface;
        E = uVar3;
        F = uVar3;
        G = f3.DisplayMedium;
        H = uVar3;
        I = f3.DisplayLarge;
        J = uVar;
        K = f3.BodySmall;
    }

    private a3() {
    }

    @qd.l
    public final u A() {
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

    @qd.l
    public final u E() {
        return F;
    }

    @qd.l
    public final f3 F() {
        return G;
    }

    @qd.l
    public final u G() {
        return H;
    }

    @qd.l
    public final f3 H() {
        return I;
    }

    @qd.l
    public final u I() {
        return J;
    }

    @qd.l
    public final f3 J() {
        return K;
    }

    @qd.l
    public final u a() {
        return f66671b;
    }

    public final float b() {
        return f66672c;
    }

    @qd.l
    public final j2 c() {
        return f66673d;
    }

    @qd.l
    public final u d() {
        return f66674e;
    }

    @qd.l
    public final u e() {
        return f66675f;
    }

    @qd.l
    public final f3 f() {
        return f66676g;
    }

    public final float g() {
        return f66677h;
    }

    @qd.l
    public final j2 h() {
        return f66678i;
    }

    public final float i() {
        return f66679j;
    }

    @qd.l
    public final f3 j() {
        return f66680k;
    }

    @qd.l
    public final u k() {
        return f66681l;
    }

    public final float l() {
        return f66682m;
    }

    @qd.l
    public final u m() {
        return f66683n;
    }

    @qd.l
    public final u n() {
        return f66684o;
    }

    @qd.l
    public final u o() {
        return f66685p;
    }

    @qd.l
    public final u p() {
        return f66686q;
    }

    @qd.l
    public final u q() {
        return f66687r;
    }

    @qd.l
    public final u r() {
        return f66688s;
    }

    @qd.l
    public final u s() {
        return f66689t;
    }

    @qd.l
    public final u t() {
        return f66690u;
    }

    @qd.l
    public final u u() {
        return f66691v;
    }

    @qd.l
    public final u v() {
        return f66692w;
    }

    public final float w() {
        return f66693x;
    }

    @qd.l
    public final j2 x() {
        return f66694y;
    }

    public final float y() {
        return f66695z;
    }

    @qd.l
    public final u z() {
        return A;
    }
}