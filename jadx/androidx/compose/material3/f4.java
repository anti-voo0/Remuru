package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Card.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJK\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\rJK\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001a\u0010\u0012J7\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001c\u0010\u0012J7\u0010\u001d\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001d\u0010\u0019J\u0019\u0010!\u001a\u00020 2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"R\u0011\u0010&\u001a\u00020#8G¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020#8G¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0011\u0010*\u001a\u00020#8G¢\u0006\u0006\u001a\u0004\b)\u0010%R\u0018\u0010.\u001a\u00020\u0010*\u00020+8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0018\u00100\u001a\u00020\u0010*\u00020+8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u0010-R\u0018\u00102\u001a\u00020\u0010*\u00020+8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010-¨\u00063"}, d2 = {"Landroidx/compose/material3/f4;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Landroidx/compose/material3/g4;", "c", "(FFFFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/g4;", "f", "p", "Landroidx/compose/material3/e4;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/e4;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "b", "(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/e4;", "d", "e", "n", "o", "", "enabled", "Landroidx/compose/foundation/l1;", "m", "(ZLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/l1;", "Landroidx/compose/ui/graphics/j5;", "l", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "j", "elevatedShape", "k", "outlinedShape", "Landroidx/compose/material3/o6;", "g", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/e4;", "defaultCardColors", "h", "defaultElevatedCardColors", "i", "defaultOutlinedCardColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,847:1\n1#2:848\n1282#3,6:849\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardDefaults\n*L\n623#1:849,6\n*E\n"})
public final class f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f4 f21888a = new f4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f21889b = 0;

    private f4() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e4 a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1876034303, i10, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:472)");
        }
        e4 e4VarG = g(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e4VarG;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e4 b(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j14;
        long j15;
        long j16;
        long jW;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j14 = j10;
        }
        long jG = (i11 & 2) != 0 ? r6.g(j14, h0Var, i10 & 14) : j11;
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j12;
        }
        if ((i11 & 8) != 0) {
            long j17 = jG;
            jW = androidx.compose.ui.graphics.h2.w(j17, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            j16 = j17;
        } else {
            j16 = jG;
            jW = j13;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1589582123, i10, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:490)");
        }
        e4 e4VarC = g(qj.f26453a.a(h0Var, 6)).c(j14, j16, j15, jW);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e4VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final g4 c(float f10, float f11, float f12, float f13, float f14, float f15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.t0.f67921a.b();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.t0.f67921a.m();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.t0.f67921a.h();
        }
        if ((i11 & 8) != 0) {
            f13 = c0.t0.f67921a.j();
        }
        if ((i11 & 16) != 0) {
            f14 = c0.t0.f67921a.g();
        }
        float f16 = f14;
        if ((i11 & 32) != 0) {
            f15 = c0.t0.f67921a.e();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-574898487, i10, -1, "androidx.compose.material3.CardDefaults.cardElevation (Card.kt:400)");
        }
        float f17 = f15;
        float f18 = f12;
        float f19 = f10;
        g4 g4Var = new g4(f19, f11, f18, f13, f16, f17, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return g4Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e4 d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1610137975, i10, -1, "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:518)");
        }
        e4 e4VarH = h(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e4VarH;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e4 e(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j14;
        long j15;
        long j16;
        long jW;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j14 = j10;
        }
        long jG = (i11 & 2) != 0 ? r6.g(j14, h0Var, i10 & 14) : j11;
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j12;
        }
        if ((i11 & 8) != 0) {
            long j17 = jG;
            jW = androidx.compose.ui.graphics.h2.w(j17, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            j16 = j17;
        } else {
            j16 = jG;
            jW = j13;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(139558303, i10, -1, "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:536)");
        }
        e4 e4VarC = h(qj.f26453a.a(h0Var, 6)).c(j14, j16, j15, jW);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e4VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final g4 f(float f10, float f11, float f12, float f13, float f14, float f15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.d0.f66871a.b();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.d0.f66871a.m();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.d0.f66871a.h();
        }
        if ((i11 & 8) != 0) {
            f13 = c0.d0.f66871a.j();
        }
        if ((i11 & 16) != 0) {
            f14 = c0.d0.f66871a.g();
        }
        float f16 = f14;
        if ((i11 & 32) != 0) {
            f15 = c0.d0.f66871a.e();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1154241939, i10, -1, "androidx.compose.material3.CardDefaults.elevatedCardElevation (Card.kt:430)");
        }
        float f17 = f15;
        float f18 = f12;
        float f19 = f10;
        g4 g4Var = new g4(f19, f11, f18, f13, f16, f17, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return g4Var;
    }

    @qd.l
    public final e4 g(@qd.l o6 o6Var) {
        e4 e4VarJ = o6Var.j();
        if (e4VarJ != null) {
            return e4VarJ;
        }
        c0.t0 t0Var = c0.t0.f67921a;
        e4 e4Var = new e4(r6.o(o6Var, t0Var.a()), r6.f(o6Var, r6.o(o6Var, t0Var.a())), androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(r6.o(o6Var, t0Var.d()), t0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, t0Var.a())), androidx.compose.ui.graphics.h2.w(r6.f(o6Var, r6.o(o6Var, t0Var.a())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.c1(e4Var);
        return e4Var;
    }

    @qd.l
    public final e4 h(@qd.l o6 o6Var) {
        e4 e4VarP = o6Var.p();
        if (e4VarP != null) {
            return e4VarP;
        }
        c0.d0 d0Var = c0.d0.f66871a;
        e4 e4Var = new e4(r6.o(o6Var, d0Var.a()), r6.f(o6Var, r6.o(o6Var, d0Var.a())), androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(r6.o(o6Var, d0Var.d()), d0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, d0Var.d())), androidx.compose.ui.graphics.h2.w(r6.f(o6Var, r6.o(o6Var, d0Var.a())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.h1(e4Var);
        return e4Var;
    }

    @qd.l
    public final e4 i(@qd.l o6 o6Var) {
        e4 e4VarI = o6Var.I();
        if (e4VarI != null) {
            return e4VarI;
        }
        c0.v1 v1Var = c0.v1.f68104a;
        e4 e4Var = new e4(r6.o(o6Var, v1Var.a()), r6.f(o6Var, r6.o(o6Var, v1Var.a())), r6.o(o6Var, v1Var.a()), androidx.compose.ui.graphics.h2.w(r6.f(o6Var, r6.o(o6Var, v1Var.a())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.A1(e4Var);
        return e4Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getElevatedShape")
    public final androidx.compose.ui.graphics.j5 j(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-133496185, i10, -1, "androidx.compose.material3.CardDefaults.<get-elevatedShape> (Card.kt:374)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.d0.f66871a.c(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getOutlinedShape")
    public final androidx.compose.ui.graphics.j5 k(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1095404023, i10, -1, "androidx.compose.material3.CardDefaults.<get-outlinedShape> (Card.kt:378)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.v1.f68104a.c(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 l(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1266660211, i10, -1, "androidx.compose.material3.CardDefaults.<get-shape> (Card.kt:370)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.t0.f67921a.c(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 m(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j10;
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-392936593, i10, -1, "androidx.compose.material3.CardDefaults.outlinedCardBorder (Card.kt:613)");
        }
        if (z10) {
            h0Var.N(2106932974);
            j10 = r6.r(c0.v1.f68104a.n(), h0Var, 6);
            h0Var.J();
        } else {
            h0Var.N(2107012365);
            j10 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(r6.r(c0.v1.f68104a.e(), h0Var, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), r6.r(c0.d0.f66871a.a(), h0Var, 6));
            h0Var.J();
        }
        boolean zU = h0Var.U(j10);
        Object objR0 = h0Var.r0();
        if (zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.foundation.m1.a(c0.v1.f68104a.o(), j10);
            h0Var.h0(objR0);
        }
        androidx.compose.foundation.l1 l1Var = (androidx.compose.foundation.l1) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e4 n(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1204388929, i10, -1, "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:567)");
        }
        e4 e4VarI = i(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e4VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e4 o(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j14;
        long j15;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j14 = j10;
        }
        long jG = (i11 & 2) != 0 ? r6.g(j14, h0Var, i10 & 14) : j11;
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j12;
        }
        long jW = (i11 & 8) != 0 ? androidx.compose.ui.graphics.h2.w(r6.g(j14, h0Var, i10 & 14), 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j13;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1112362409, i10, -1, "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:585)");
        }
        e4 e4VarC = i(qj.f26453a.a(h0Var, 6)).c(j14, jG, j15, jW);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e4VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final g4 p(float f10, float f11, float f12, float f13, float f14, float f15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.v1.f68104a.b();
        }
        if ((i11 & 2) != 0) {
            f11 = f10;
        }
        if ((i11 & 4) != 0) {
            f12 = f10;
        }
        if ((i11 & 8) != 0) {
            f13 = f10;
        }
        if ((i11 & 16) != 0) {
            f14 = c0.v1.f68104a.f();
        }
        float f16 = f14;
        if ((i11 & 32) != 0) {
            f15 = c0.v1.f68104a.d();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-97678773, i10, -1, "androidx.compose.material3.CardDefaults.outlinedCardElevation (Card.kt:459)");
        }
        float f17 = f15;
        float f18 = f12;
        float f19 = f10;
        g4 g4Var = new g4(f19, f11, f18, f13, f16, f17, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return g4Var;
    }
}