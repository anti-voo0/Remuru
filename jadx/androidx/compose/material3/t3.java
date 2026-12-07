package androidx.compose.material3;

import androidx.compose.ui.graphics.h2;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u0006J7\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0006J7\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0006J7\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0006J7\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\rJA\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJA\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001f\u0010\u001eJA\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007¢\u0006\u0004\b \u0010\u001eJ\u0019\u0010$\u001a\u00020#2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010'\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u0014\u0010(\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010)\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0014\u0010*\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0014R\u0014\u0010+\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0017\u00100\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/R\u0017\u00102\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b \u0010-\u001a\u0004\b1\u0010/R\u0014\u00103\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0014R\u0017\u00105\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b4\u0010/R\u0014\u00107\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0014R\u0017\u0010:\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b8\u0010-\u001a\u0004\b9\u0010/R\u0017\u0010>\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b;\u0010\u0014\u001a\u0004\b<\u0010=R\u0017\u0010A\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b?\u0010\u0014\u001a\u0004\b@\u0010=R\u0017\u0010D\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bB\u0010\u0014\u001a\u0004\bC\u0010=R\u0017\u0010G\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bE\u0010\u0014\u001a\u0004\bF\u0010=R\u0011\u0010K\u001a\u00020H8G¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0011\u0010L\u001a\u00020H8G¢\u0006\u0006\u001a\u0004\bE\u0010JR\u0011\u0010N\u001a\u00020H8G¢\u0006\u0006\u001a\u0004\bM\u0010JR\u0011\u0010P\u001a\u00020H8G¢\u0006\u0006\u001a\u0004\bO\u0010JR\u0011\u0010R\u001a\u00020H8G¢\u0006\u0006\u001a\u0004\bQ\u0010JR\u0018\u0010U\u001a\u00020\u0004*\u00020S8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u0010TR\u0018\u0010V\u001a\u00020\u0004*\u00020S8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b8\u0010TR\u0018\u0010W\u001a\u00020\u0004*\u00020S8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010TR\u0018\u0010X\u001a\u00020\u0004*\u00020S8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010TR\u0018\u0010Y\u001a\u00020\u0004*\u00020S8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010TR\u0011\u0010\\\u001a\u00020#8G¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Landroidx/compose/material3/t3;", "", "<init>", "()V", "Landroidx/compose/material3/s3;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/s3;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "b", "(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/s3;", "d", "e", "g", "h", "D", "E", "F", "G", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "Landroidx/compose/material3/u3;", "c", "(FFFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/u3;", "f", "i", "", "enabled", "Landroidx/compose/foundation/l1;", "C", "(ZLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/l1;", "ButtonLeadingSpace", "ButtonTrailingSpace", "ButtonWithIconStartpadding", "SmallStartPadding", "SmallEndPadding", "ButtonVerticalPadding", "Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/foundation/layout/g8;", "k", "()Landroidx/compose/foundation/layout/g8;", "ContentPadding", "j", "ButtonWithIconContentPadding", "TextButtonHorizontalPadding", "z", "TextButtonContentPadding", "l", "TextButtonWithIconHorizontalEndPadding", "m", "A", "TextButtonWithIconContentPadding", "n", "v", "()F", "MinWidth", "o", "u", "MinHeight", "p", "s", "IconSize", "q", "t", "IconSpacing", "Landroidx/compose/ui/graphics/j5;", "y", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "elevatedShape", "r", "filledTonalShape", "x", "outlinedShape", "B", "textShape", "Landroidx/compose/material3/o6;", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/s3;", "defaultButtonColors", "defaultElevatedButtonColors", "defaultFilledTonalButtonColors", "defaultOutlinedButtonColors", "defaultTextButtonColors", "w", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;", "outlinedButtonBorder", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1117:1\n1#2:1118\n113#3:1119\n113#3:1120\n113#3:1121\n113#3:1122\n113#3:1123\n113#3:1124\n113#3:1125\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonDefaults\n*L\n867#1:1119\n466#1:1120\n469#1:1121\n497#1:1122\n512#1:1123\n527#1:1124\n537#1:1125\n*E\n"})
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final t3 f27369a = new t3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f27370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f27371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f27372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f27373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f27374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f27375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f27376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f27377i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f27378j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f27379k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f27380l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f27381m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f27382n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f27383o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f27384p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f27385q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f27386r = 0;

    static {
        c0.i iVar = c0.i.f67226a;
        float fY = iVar.y();
        f27370b = fY;
        float fN = iVar.N();
        f27371c = fN;
        float f10 = 16;
        f27372d = f10;
        c0.n nVar = c0.n.f67532a;
        f27373e = nVar.f();
        f27374f = nVar.k();
        float f11 = 8;
        f27375g = f11;
        androidx.compose.foundation.layout.g8 g8VarI = androidx.compose.foundation.layout.d8.i(fY, f11, fN, f11);
        f27376h = g8VarI;
        f27377i = androidx.compose.foundation.layout.d8.i(f10, f11, fN, f11);
        float f12 = 12;
        f27378j = f12;
        f27379k = androidx.compose.foundation.layout.d8.i(f12, g8VarI.d(), f12, g8VarI.a());
        f27380l = f10;
        f27381m = androidx.compose.foundation.layout.d8.i(f12, g8VarI.d(), f10, g8VarI.a());
        f27382n = 58;
        f27383o = nVar.a();
        f27384p = 18;
        f27385q = nVar.d();
    }

    private t3() {
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 A() {
        return f27381m;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getTextShape")
    public final androidx.compose.ui.graphics.j5 B(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-349121587, i10, -1, "androidx.compose.material3.ButtonDefaults.<get-textShape> (Button.kt:566)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.n.f67532a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 C(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jW;
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-626854767, i10, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonBorder (Button.kt:898)");
        }
        float fG = c0.n.f67532a.g();
        if (z10) {
            h0Var.N(-112346942);
            jW = r6.r(c0.u1.f68012a.o(), h0Var, 6);
            h0Var.J();
        } else {
            h0Var.N(-112259336);
            c0.u1 u1Var = c0.u1.f68012a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(u1Var.o(), h0Var, 6), u1Var.a(), 0.0f, 0.0f, 0.0f, 14, null);
            h0Var.J();
        }
        androidx.compose.foundation.l1 l1VarA = androidx.compose.foundation.m1.a(fG, jW);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1VarA;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s3 D(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1344886725, i10, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:709)");
        }
        s3 s3VarO = o(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s3VarO;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s3 E(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j11 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j12 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j13 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1778526249, i10, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:727)");
        }
        long j14 = j10;
        s3 s3VarC = o(qj.f26453a.a(h0Var, 6)).c(j14, j11, j12, j13);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s3VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s3 F(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1880341584, i10, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:752)");
        }
        s3 s3VarP = p(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s3VarP;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s3 G(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j11 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j12 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j13 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1402274782, i10, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:770)");
        }
        long j14 = j10;
        s3 s3VarC = p(qj.f26453a.a(h0Var, 6)).c(j14, j11, j12, j13);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s3VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s3 a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1449248637, i10, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:572)");
        }
        s3 s3VarL = l(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s3VarL;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s3 b(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j11 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j12 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j13 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-339300779, i10, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:590)");
        }
        long j14 = j10;
        s3 s3VarC = l(qj.f26453a.a(h0Var, 6)).c(j14, j11, j12, j13);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s3VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final u3 c(float f10, float f11, float f12, float f13, float f14, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.s0.f67847a.b();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.s0.f67847a.t();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.s0.f67847a.j();
        }
        if ((i11 & 8) != 0) {
            f13 = c0.s0.f67847a.m();
        }
        float f15 = f13;
        if ((i11 & 16) != 0) {
            f14 = c0.s0.f67847a.d();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1827791191, i10, -1, "androidx.compose.material3.ButtonDefaults.buttonElevation (Button.kt:811)");
        }
        float f16 = f14;
        float f17 = f12;
        u3 u3Var = new u3(f10, f11, f17, f15, f16, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return u3Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s3 d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2025043443, i10, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonColors (Button.kt:617)");
        }
        s3 s3VarM = m(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s3VarM;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s3 e(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j11 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j12 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j13 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1507908383, i10, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonColors (Button.kt:635)");
        }
        long j14 = j10;
        s3 s3VarC = m(qj.f26453a.a(h0Var, 6)).c(j14, j11, j12, j13);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s3VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final u3 f(float f10, float f11, float f12, float f13, float f14, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.c0.f66795a.b();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.c0.f66795a.t();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.c0.f66795a.j();
        }
        if ((i11 & 8) != 0) {
            f13 = c0.c0.f66795a.m();
        }
        float f15 = f13;
        if ((i11 & 16) != 0) {
            f14 = c0.c0.f66795a.d();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1065482445, i10, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonElevation (Button.kt:838)");
        }
        float f16 = f14;
        float f17 = f12;
        u3 u3Var = new u3(f10, f11, f17, f15, f16, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return u3Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s3 g(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(824987837, i10, -1, "androidx.compose.material3.ButtonDefaults.filledTonalButtonColors (Button.kt:663)");
        }
        s3 s3VarN = n(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s3VarN;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s3 h(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j11 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j12 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j13 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1670757653, i10, -1, "androidx.compose.material3.ButtonDefaults.filledTonalButtonColors (Button.kt:682)");
        }
        long j14 = j10;
        s3 s3VarC = n(qj.f26453a.a(h0Var, 6)).c(j14, j11, j12, j13);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s3VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final u3 i(float f10, float f11, float f12, float f13, float f14, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.w0.f68152a.b();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.w0.f68152a.s();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.w0.f68152a.i();
        }
        if ((i11 & 8) != 0) {
            f13 = c0.w0.f68152a.l();
        }
        float f15 = f13;
        if ((i11 & 16) != 0) {
            f14 = 0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(5982871, i10, -1, "androidx.compose.material3.ButtonDefaults.filledTonalButtonElevation (Button.kt:868)");
        }
        float f16 = f14;
        u3 u3Var = new u3(f10, f11, f12, f15, f16, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return u3Var;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 j() {
        return f27377i;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 k() {
        return f27376h;
    }

    @qd.l
    public final s3 l(@qd.l o6 o6Var) {
        s3 s3VarI = o6Var.i();
        if (s3VarI != null) {
            return s3VarI;
        }
        c0.s0 s0Var = c0.s0.f67847a;
        s3 s3Var = new s3(r6.o(o6Var, s0Var.a()), r6.o(o6Var, s0Var.q()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, s0Var.c()), s0Var.e(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, s0Var.h()), s0Var.i(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.b1(s3Var);
        return s3Var;
    }

    @qd.l
    public final s3 m(@qd.l o6 o6Var) {
        s3 s3VarO = o6Var.o();
        if (s3VarO != null) {
            return s3VarO;
        }
        c0.c0 c0Var = c0.c0.f66795a;
        s3 s3Var = new s3(r6.o(o6Var, c0Var.a()), r6.o(o6Var, c0Var.q()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, c0Var.c()), c0Var.e(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, c0Var.h()), c0Var.i(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.g1(s3Var);
        return s3Var;
    }

    @qd.l
    public final s3 n(@qd.l o6 o6Var) {
        s3 s3VarU = o6Var.u();
        if (s3VarU != null) {
            return s3VarU;
        }
        c0.w0 w0Var = c0.w0.f68152a;
        s3 s3Var = new s3(r6.o(o6Var, w0Var.a()), r6.o(o6Var, w0Var.q()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, w0Var.e()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, w0Var.h()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.m1(s3Var);
        return s3Var;
    }

    @qd.l
    public final s3 o(@qd.l o6 o6Var) {
        s3 s3VarH = o6Var.H();
        if (s3VarH != null) {
            return s3VarH;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        c0.u1 u1Var = c0.u1.f68012a;
        long jO = r6.o(o6Var, u1Var.n());
        aVar.getClass();
        s3 s3Var = new s3(j10, jO, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(r6.o(o6Var, u1Var.d()), u1Var.e(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.z1(s3Var);
        return s3Var;
    }

    @qd.l
    public final s3 p(@qd.l o6 o6Var) {
        s3 s3VarW = o6Var.W();
        if (s3VarW != null) {
            return s3VarW;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        long jO = r6.o(o6Var, c0.u.Primary);
        aVar.getClass();
        long j11 = androidx.compose.ui.graphics.h2.f32506n;
        c0.z2 z2Var = c0.z2.f68510a;
        s3 s3Var = new s3(j10, jO, j11, androidx.compose.ui.graphics.h2.w(r6.o(o6Var, z2Var.e()), z2Var.f(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.N1(s3Var);
        return s3Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getElevatedShape")
    public final androidx.compose.ui.graphics.j5 q(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2143958791, i10, -1, "androidx.compose.material3.ButtonDefaults.<get-elevatedShape> (Button.kt:554)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.n.f67532a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getFilledTonalShape")
    public final androidx.compose.ui.graphics.j5 r(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-886584987, i10, -1, "androidx.compose.material3.ButtonDefaults.<get-filledTonalShape> (Button.kt:558)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.n.f67532a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    public final float s() {
        return f27384p;
    }

    public final float t() {
        return f27385q;
    }

    public final float u() {
        return f27383o;
    }

    public final float v() {
        return f27382n;
    }

    @qd.l
    @JvmName(name = "getOutlinedButtonBorder")
    @Deprecated(message = "Please use the version that takes an `enabled` param to get the `BorderStroke` with the correct opacity", replaceWith = @ReplaceWith(expression = "outlinedButtonBorder(enabled)", imports = {}))
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 w(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-563957672, i10, -1, "androidx.compose.material3.ButtonDefaults.<get-outlinedButtonBorder> (Button.kt:886)");
        }
        androidx.compose.foundation.l1 l1VarA = androidx.compose.foundation.m1.a(c0.n.f67532a.g(), r6.r(c0.u1.f68012a.o(), h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1VarA;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getOutlinedShape")
    public final androidx.compose.ui.graphics.j5 x(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2045213065, i10, -1, "androidx.compose.material3.ButtonDefaults.<get-outlinedShape> (Button.kt:562)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.n.f67532a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 y(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1234923021, i10, -1, "androidx.compose.material3.ButtonDefaults.<get-shape> (Button.kt:550)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.n.f67532a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 z() {
        return f27379k;
    }
}