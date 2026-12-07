package c0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OutlinedSegmentedButtonTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0017\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0011\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0013\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0015\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0017\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\rR\u001a\u0010\u0019\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010 \u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u0010$\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010\f\u001a\u0004\b#\u0010\rR\u0017\u0010&\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b%\u0010\rR\u0017\u0010(\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010\f\u001a\u0004\b'\u0010\rR\u0017\u0010*\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010\f\u001a\u0004\b)\u0010\rR\u0017\u0010,\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b+\u0010\rR\u0017\u0010/\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010\f\u001a\u0004\b.\u0010\rR\u0017\u00101\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b0\u0010\rR\u0017\u00103\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b0\u0010\f\u001a\u0004\b2\u0010\rR\u0017\u00104\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b2\u0010\f\u001a\u0004\b-\u0010\rR\u0017\u00109\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108R\u0017\u0010;\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b:\u0010\f\u001a\u0004\b:\u0010\rR\u0017\u0010=\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b<\u0010\f\u001a\u0004\b<\u0010\rR\u0017\u0010?\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b>\u0010\f\u001a\u0004\b>\u0010\rR\u0017\u0010A\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b@\u0010\f\u001a\u0004\b@\u0010\rR\u0017\u0010D\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bB\u0010\f\u001a\u0004\bC\u0010\rR\u0017\u0010F\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bC\u0010\f\u001a\u0004\bE\u0010\rR\u0017\u0010H\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bE\u0010\f\u001a\u0004\bG\u0010\rR\u0017\u0010I\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bG\u0010\f\u001a\u0004\bB\u0010\rR\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\b\u0018\u0010\b¨\u0006L"}, d2 = {"Lc0/x1;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "a", "()F", "ContainerHeight", "Lc0/u;", "c", "Lc0/u;", "()Lc0/u;", "DisabledIconColor", "", "d", "DisabledIconOpacity", "e", "DisabledLabelTextColor", "f", "DisabledLabelTextOpacity", "g", "DisabledOutlineColor", "h", "DisabledOutlineOpacity", "Lc0/f3;", "i", "Lc0/f3;", "()Lc0/f3;", "LabelTextFont", "j", "OutlineColor", "k", "OutlineWidth", "l", "SelectedContainerColor", "m", "SelectedFocusIconColor", "n", "SelectedFocusLabelTextColor", "o", "SelectedHoverIconColor", "p", "SelectedHoverLabelTextColor", "q", "r", "SelectedLabelTextColor", "s", "SelectedPressedIconColor", "t", "SelectedPressedLabelTextColor", "SelectedIconColor", "Lc0/j2;", "u", "Lc0/j2;", "()Lc0/j2;", "Shape", "v", "UnselectedFocusIconColor", "w", "UnselectedFocusLabelTextColor", "x", "UnselectedHoverIconColor", "y", "UnselectedHoverLabelTextColor", "z", "A", "UnselectedLabelTextColor", "B", "UnselectedPressedIconColor", "C", "UnselectedPressedLabelTextColor", "UnselectedIconColor", "D", "IconSize", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nOutlinedSegmentedButtonTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedSegmentedButtonTokens.kt\nandroidx/compose/material3/tokens/OutlinedSegmentedButtonTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,55:1\n118#2:56\n118#2:57\n118#2:58\n*S KotlinDebug\n*F\n+ 1 OutlinedSegmentedButtonTokens.kt\nandroidx/compose/material3/tokens/OutlinedSegmentedButtonTokens\n*L\n25#1:56\n34#1:57\n53#1:58\n*E\n"})
public final class x1 {

    @qd.l
    private static final u A;

    @qd.l
    private static final u B;

    @qd.l
    private static final u C;
    private static final float D;
    public static final int E = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final x1 f68254a = new x1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f68255b = (float) 40.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final u f68256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f68257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final u f68258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f68259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final u f68260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f68261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final f3 f68262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final u f68263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f68264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final u f68265l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final u f68266m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final u f68267n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final u f68268o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final u f68269p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final u f68270q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final u f68271r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final u f68272s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final u f68273t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final j2 f68274u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final u f68275v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final u f68276w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final u f68277x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final u f68278y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final u f68279z;

    static {
        u uVar = u.OnSurface;
        f68256c = uVar;
        f68257d = 0.38f;
        f68258e = uVar;
        f68259f = 0.38f;
        f68260g = uVar;
        f68261h = 0.12f;
        f68262i = f3.LabelLarge;
        f68263j = u.Outline;
        f68264k = (float) 1.0d;
        f68265l = u.SecondaryContainer;
        u uVar2 = u.OnSecondaryContainer;
        f68266m = uVar2;
        f68267n = uVar2;
        f68268o = uVar2;
        f68269p = uVar2;
        f68270q = uVar2;
        f68271r = uVar2;
        f68272s = uVar2;
        f68273t = uVar2;
        f68274u = j2.CornerFull;
        f68275v = uVar;
        f68276w = uVar;
        f68277x = uVar;
        f68278y = uVar;
        f68279z = uVar;
        A = uVar;
        B = uVar;
        C = uVar;
        D = (float) 18.0d;
    }

    private x1() {
    }

    @qd.l
    public final u A() {
        return f68279z;
    }

    @qd.l
    public final u B() {
        return A;
    }

    @qd.l
    public final u C() {
        return B;
    }

    public final float a() {
        return f68255b;
    }

    @qd.l
    public final u b() {
        return f68256c;
    }

    public final float c() {
        return f68257d;
    }

    @qd.l
    public final u d() {
        return f68258e;
    }

    public final float e() {
        return f68259f;
    }

    @qd.l
    public final u f() {
        return f68260g;
    }

    public final float g() {
        return f68261h;
    }

    public final float h() {
        return D;
    }

    @qd.l
    public final f3 i() {
        return f68262i;
    }

    @qd.l
    public final u j() {
        return f68263j;
    }

    public final float k() {
        return f68264k;
    }

    @qd.l
    public final u l() {
        return f68265l;
    }

    @qd.l
    public final u m() {
        return f68266m;
    }

    @qd.l
    public final u n() {
        return f68267n;
    }

    @qd.l
    public final u o() {
        return f68268o;
    }

    @qd.l
    public final u p() {
        return f68269p;
    }

    @qd.l
    public final u q() {
        return f68273t;
    }

    @qd.l
    public final u r() {
        return f68270q;
    }

    @qd.l
    public final u s() {
        return f68271r;
    }

    @qd.l
    public final u t() {
        return f68272s;
    }

    @qd.l
    public final j2 u() {
        return f68274u;
    }

    @qd.l
    public final u v() {
        return f68275v;
    }

    @qd.l
    public final u w() {
        return f68276w;
    }

    @qd.l
    public final u x() {
        return f68277x;
    }

    @qd.l
    public final u y() {
        return f68278y;
    }

    @qd.l
    public final u z() {
        return C;
    }
}