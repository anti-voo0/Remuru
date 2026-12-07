package c0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SuggestionChipTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0014\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001b\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u001d\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010\"\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b!\u0010\u0012R\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b#\u0010\bR\u001a\u0010&\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b%\u0010\bR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b'\u0010\bR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u00100\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b+\u0010\u0011\u001a\u0004\b/\u0010\u0012R\u001a\u00102\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u00104\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u0010\u0011\u001a\u0004\b3\u0010\u0012R\u0017\u00106\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b1\u0010\u0011\u001a\u0004\b5\u0010\u0012R\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010:\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u0010\u0011\u001a\u0004\b9\u0010\u0012R\u0017\u0010<\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b7\u0010\u0011\u001a\u0004\b;\u0010\u0012R\u0017\u0010>\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010\u0011\u001a\u0004\b=\u0010\u0012R\u0017\u0010@\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b;\u0010\u0011\u001a\u0004\b?\u0010\u0012R\u0017\u0010F\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010H\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b=\u0010\u0011\u001a\u0004\bG\u0010\u0012R\u0017\u0010J\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bI\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010K\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b?\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010L\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bD\u0010\u0011\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010N\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bM\u0010\u0011\u001a\u0004\bB\u0010\u0012R\u0017\u0010O\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\bI\u0010\u0012R\u0017\u0010P\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bG\u0010\u0011\u001a\u0004\bM\u0010\u0012R\u0017\u0010R\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\b\u0006\u0010\bR\u0017\u0010T\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bS\u0010\u0011\u001a\u0004\bQ\u0010\u0012¨\u0006U"}, d2 = {"Lc0/x2;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "a", "()F", "ContainerHeight", "Lc0/j2;", "c", "Lc0/j2;", "()Lc0/j2;", "ContainerShape", "Lc0/u;", "d", "Lc0/u;", "()Lc0/u;", "DisabledLabelTextColor", "", "e", "DisabledLabelTextOpacity", "f", "g", "DraggedContainerElevation", "h", "DraggedLabelTextColor", "j", "ElevatedContainerColor", "i", "k", "ElevatedContainerElevation", "l", "ElevatedDisabledContainerColor", "m", "ElevatedDisabledContainerElevation", "n", "ElevatedDisabledContainerOpacity", "o", "ElevatedFocusContainerElevation", "p", "ElevatedHoverContainerElevation", "q", "ElevatedPressedContainerElevation", "r", "FlatContainerElevation", "s", "FlatDisabledOutlineColor", "t", "FlatDisabledOutlineOpacity", "u", "FlatFocusOutlineColor", "v", "FlatOutlineColor", "w", "FlatOutlineWidth", "x", "FocusIndicatorColor", "y", "FocusLabelTextColor", "A", "HoverLabelTextColor", "C", "LabelTextColor", "Lc0/f3;", "z", "Lc0/f3;", "D", "()Lc0/f3;", "LabelTextFont", "G", "PressedLabelTextColor", "B", "DisabledLeadingIconColor", "DisabledLeadingIconOpacity", "DraggedLeadingIconColor", "E", "FocusLeadingIconColor", "HoverLeadingIconColor", "LeadingIconColor", "H", "LeadingIconSize", "I", "PressedLeadingIconColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSuggestionChipTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuggestionChipTokens.kt\nandroidx/compose/material3/tokens/SuggestionChipTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,59:1\n118#2:60\n118#2:61\n118#2:62\n*S KotlinDebug\n*F\n+ 1 SuggestionChipTokens.kt\nandroidx/compose/material3/tokens/SuggestionChipTokens\n*L\n24#1:60\n43#1:61\n56#1:62\n*E\n"})
public final class x2 {

    @qd.l
    private static final u A;

    @qd.l
    private static final u B;
    private static final float C;

    @qd.l
    private static final u D;

    @qd.l
    private static final u E;

    @qd.l
    private static final u F;

    @qd.l
    private static final u G;
    private static final float H;

    @qd.l
    private static final u I;
    public static final int J = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final x2 f68280a = new x2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f68281b = (float) 32.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final j2 f68282c = j2.CornerSmall;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final u f68283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f68284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f68285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final u f68286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final u f68287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f68288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final u f68289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f68290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f68291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f68292m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f68293n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f68294o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f68295p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final u f68296q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final float f68297r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final u f68298s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final u f68299t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f68300u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final u f68301v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final u f68302w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final u f68303x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final u f68304y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final f3 f68305z;

    static {
        u uVar = u.OnSurface;
        f68283d = uVar;
        f68284e = 0.38f;
        e0 e0Var = e0.f67017a;
        f68285f = e0Var.e();
        u uVar2 = u.OnSurfaceVariant;
        f68286g = uVar2;
        f68287h = u.SurfaceContainerLow;
        f68288i = e0Var.b();
        f68289j = uVar;
        f68290k = e0Var.a();
        f68291l = 0.12f;
        f68292m = e0Var.b();
        f68293n = e0Var.c();
        f68294o = e0Var.b();
        f68295p = e0Var.a();
        f68296q = uVar;
        f68297r = 0.12f;
        f68298s = uVar2;
        f68299t = u.OutlineVariant;
        f68300u = (float) 1.0d;
        f68301v = u.Secondary;
        f68302w = uVar2;
        f68303x = uVar2;
        f68304y = uVar2;
        f68305z = f3.LabelLarge;
        A = uVar2;
        B = uVar;
        C = 0.38f;
        u uVar3 = u.Primary;
        D = uVar3;
        E = uVar3;
        F = uVar3;
        G = uVar3;
        H = (float) 18.0d;
        I = uVar3;
    }

    private x2() {
    }

    @qd.l
    public final u A() {
        return f68303x;
    }

    @qd.l
    public final u B() {
        return F;
    }

    @qd.l
    public final u C() {
        return f68304y;
    }

    @qd.l
    public final f3 D() {
        return f68305z;
    }

    @qd.l
    public final u E() {
        return G;
    }

    public final float F() {
        return H;
    }

    @qd.l
    public final u G() {
        return A;
    }

    @qd.l
    public final u H() {
        return I;
    }

    public final float a() {
        return f68281b;
    }

    @qd.l
    public final j2 b() {
        return f68282c;
    }

    @qd.l
    public final u c() {
        return f68283d;
    }

    public final float d() {
        return f68284e;
    }

    @qd.l
    public final u e() {
        return B;
    }

    public final float f() {
        return C;
    }

    public final float g() {
        return f68285f;
    }

    @qd.l
    public final u h() {
        return f68286g;
    }

    @qd.l
    public final u i() {
        return D;
    }

    @qd.l
    public final u j() {
        return f68287h;
    }

    public final float k() {
        return f68288i;
    }

    @qd.l
    public final u l() {
        return f68289j;
    }

    public final float m() {
        return f68290k;
    }

    public final float n() {
        return f68291l;
    }

    public final float o() {
        return f68292m;
    }

    public final float p() {
        return f68293n;
    }

    public final float q() {
        return f68294o;
    }

    public final float r() {
        return f68295p;
    }

    @qd.l
    public final u s() {
        return f68296q;
    }

    public final float t() {
        return f68297r;
    }

    @qd.l
    public final u u() {
        return f68298s;
    }

    @qd.l
    public final u v() {
        return f68299t;
    }

    public final float w() {
        return f68300u;
    }

    @qd.l
    public final u x() {
        return f68301v;
    }

    @qd.l
    public final u y() {
        return f68302w;
    }

    @qd.l
    public final u z() {
        return E;
    }
}