package c0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AssistChipTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0013\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u00158\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001b\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013R\u0017\u0010\u001e\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010\"\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b!\u0010\u0013R\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b#\u0010\bR\u001a\u0010&\u001a\u00020\u00158\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b%\u0010\bR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b'\u0010\bR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u00100\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b+\u0010\u0011\u001a\u0004\b/\u0010\u0013R\u001a\u00102\u001a\u00020\u00158\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u00104\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u0010\u0011\u001a\u0004\b3\u0010\u0013R\u0017\u00106\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b1\u0010\u0011\u001a\u0004\b5\u0010\u0013R\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010:\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u0010\u0011\u001a\u0004\b9\u0010\u0013R\u0017\u0010<\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b7\u0010\u0011\u001a\u0004\b;\u0010\u0013R\u0017\u0010?\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b=\u0010\u0011\u001a\u0004\b>\u0010\u0013R\u0017\u0010A\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010\u0011\u001a\u0004\b@\u0010\u0013R\u0017\u0010E\u001a\u00020B8\u0006¢\u0006\f\n\u0004\b;\u0010C\u001a\u0004\b\u0006\u0010DR\u0017\u0010H\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bF\u0010\u0011\u001a\u0004\bG\u0010\u0013R\u0017\u0010I\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b>\u0010\u0011\u001a\u0004\b\u000b\u0010\u0013R\u001a\u0010K\u001a\u00020\u00158\u0006X\u0086D¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010M\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bL\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010N\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b@\u0010\u0011\u001a\u0004\b=\u0010\u0013R\u0017\u0010O\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\bF\u0010\u0013R\u0017\u0010Q\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bP\u0010\u0011\u001a\u0004\bJ\u0010\u0013R\u0017\u0010R\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010T\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bS\u0010\u0011\u001a\u0004\bP\u0010\u0013¨\u0006U"}, d2 = {"Lc0/g;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "a", "()F", "ContainerHeight", "Lc0/j2;", "c", "Lc0/j2;", "()Lc0/j2;", "ContainerShape", "Lc0/u;", "d", "Lc0/u;", "e", "()Lc0/u;", "DisabledLabelTextColor", "", "f", "DisabledLabelTextOpacity", "g", "DraggedContainerElevation", "i", "DraggedLabelTextColor", "h", "j", "ElevatedContainerColor", "k", "ElevatedContainerElevation", "l", "ElevatedDisabledContainerColor", "m", "ElevatedDisabledContainerElevation", "n", "ElevatedDisabledContainerOpacity", "o", "ElevatedFocusContainerElevation", "p", "ElevatedHoverContainerElevation", "q", "ElevatedPressedContainerElevation", "r", "FlatContainerElevation", "s", "FlatDisabledOutlineColor", "t", "FlatDisabledOutlineOpacity", "u", "FlatFocusOutlineColor", "v", "FlatOutlineColor", "w", "FlatOutlineWidth", "y", "FocusIndicatorColor", "z", "FocusLabelTextColor", "x", "B", "HoverLabelTextColor", "E", "LabelTextColor", "Lc0/f3;", "Lc0/f3;", "()Lc0/f3;", "LabelTextFont", "A", "H", "PressedLabelTextColor", "DisabledIconColor", "C", "DisabledIconOpacity", "D", "DraggedIconColor", "FocusIconColor", "HoverIconColor", "G", "IconColor", "IconSize", "I", "PressedIconColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAssistChipTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssistChipTokens.kt\nandroidx/compose/material3/tokens/AssistChipTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,59:1\n118#2:60\n118#2:61\n118#2:62\n*S KotlinDebug\n*F\n+ 1 AssistChipTokens.kt\nandroidx/compose/material3/tokens/AssistChipTokens\n*L\n24#1:60\n43#1:61\n56#1:62\n*E\n"})
public final class g {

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
    public static final g f67105a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f67106b = (float) 32.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final j2 f67107c = j2.CornerSmall;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final u f67108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f67109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f67110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final u f67111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final u f67112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f67113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final u f67114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f67115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f67116l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f67117m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f67118n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f67119o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f67120p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final u f67121q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final float f67122r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final u f67123s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final u f67124t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f67125u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final u f67126v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final u f67127w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final u f67128x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final u f67129y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final f3 f67130z;

    static {
        u uVar = u.OnSurface;
        f67108d = uVar;
        f67109e = 0.38f;
        e0 e0Var = e0.f67017a;
        f67110f = e0Var.e();
        f67111g = uVar;
        f67112h = u.SurfaceContainerLow;
        f67113i = e0Var.b();
        f67114j = uVar;
        f67115k = e0Var.a();
        f67116l = 0.12f;
        f67117m = e0Var.b();
        f67118n = e0Var.c();
        f67119o = e0Var.b();
        f67120p = e0Var.a();
        f67121q = uVar;
        f67122r = 0.12f;
        f67123s = uVar;
        f67124t = u.OutlineVariant;
        f67125u = (float) 1.0d;
        f67126v = u.Secondary;
        f67127w = uVar;
        f67128x = uVar;
        f67129y = uVar;
        f67130z = f3.LabelLarge;
        A = uVar;
        B = uVar;
        C = 0.38f;
        u uVar2 = u.Primary;
        D = uVar2;
        E = uVar2;
        F = uVar2;
        G = uVar2;
        H = (float) 18.0d;
        I = uVar2;
    }

    private g() {
    }

    @qd.l
    public final u A() {
        return F;
    }

    @qd.l
    public final u B() {
        return f67128x;
    }

    @qd.l
    public final u C() {
        return G;
    }

    public final float D() {
        return H;
    }

    @qd.l
    public final u E() {
        return f67129y;
    }

    @qd.l
    public final f3 F() {
        return f67130z;
    }

    @qd.l
    public final u G() {
        return I;
    }

    @qd.l
    public final u H() {
        return A;
    }

    public final float a() {
        return f67106b;
    }

    @qd.l
    public final j2 b() {
        return f67107c;
    }

    @qd.l
    public final u c() {
        return B;
    }

    public final float d() {
        return C;
    }

    @qd.l
    public final u e() {
        return f67108d;
    }

    public final float f() {
        return f67109e;
    }

    public final float g() {
        return f67110f;
    }

    @qd.l
    public final u h() {
        return D;
    }

    @qd.l
    public final u i() {
        return f67111g;
    }

    @qd.l
    public final u j() {
        return f67112h;
    }

    public final float k() {
        return f67113i;
    }

    @qd.l
    public final u l() {
        return f67114j;
    }

    public final float m() {
        return f67115k;
    }

    public final float n() {
        return f67116l;
    }

    public final float o() {
        return f67117m;
    }

    public final float p() {
        return f67118n;
    }

    public final float q() {
        return f67119o;
    }

    public final float r() {
        return f67120p;
    }

    @qd.l
    public final u s() {
        return f67121q;
    }

    public final float t() {
        return f67122r;
    }

    @qd.l
    public final u u() {
        return f67123s;
    }

    @qd.l
    public final u v() {
        return f67124t;
    }

    public final float w() {
        return f67125u;
    }

    @qd.l
    public final u x() {
        return E;
    }

    @qd.l
    public final u y() {
        return f67126v;
    }

    @qd.l
    public final u z() {
        return f67127w;
    }
}