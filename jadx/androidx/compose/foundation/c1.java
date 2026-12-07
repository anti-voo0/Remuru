package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u001d\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010'\u001a\u00020!2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001b\u0010+\u001a\u00020)*\u00020)2\u0006\u0010*\u001a\u00020\u001bH\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/l1;", "border", "Landroidx/compose/ui/graphics/j5;", "shape", "g", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/l1;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "width", "Landroidx/compose/ui/graphics/h2;", "color", "i", "(Landroidx/compose/ui/g0;FJLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/x1;", "brush", "k", "(Landroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/draw/k;", "Landroidx/compose/ui/draw/r;", "n", "(Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;", "Lo0/g;", "topLeft", "Lo0/n;", "borderSize", "", "fillArea", "", "strokeWidthPx", "p", "(Landroidx/compose/ui/draw/k;Landroidx/compose/ui/graphics/x1;JJZF)Landroidx/compose/ui/draw/r;", "Landroidx/compose/ui/graphics/d4;", "targetPath", "Lo0/l;", "roundedRect", "strokeWidth", "m", "(Landroidx/compose/ui/graphics/d4;Lo0/l;FZ)Landroidx/compose/ui/graphics/d4;", "widthPx", "l", "(FLo0/l;)Lo0/l;", "Lo0/a;", "value", "r", "(JF)J", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n*L\n1#1,480:1\n1#2:481\n48#3:482\n53#3:485\n60#4:483\n70#4:486\n53#4,3:488\n23#5:484\n33#6:487\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderKt\n*L\n479#1:482\n479#1:485\n479#1:483\n479#1:486\n479#1:488,3\n479#1:484\n479#1:487\n*E\n"})
public final class c1 {
    public static Unit b(androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        return Unit.f107790a;
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.d4 c(androidx.compose.ui.graphics.d4 d4Var, o0.l lVar, float f10, boolean z10) {
        m(d4Var, lVar, f10, z10);
        return d4Var;
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @qd.l l1 l1Var, @qd.l androidx.compose.ui.graphics.j5 j5Var) {
        return k(g0Var, l1Var.d(), l1Var.c(), j5Var);
    }

    public static /* synthetic */ androidx.compose.ui.g0 h(androidx.compose.ui.g0 g0Var, l1 l1Var, androidx.compose.ui.graphics.j5 j5Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j5Var = androidx.compose.ui.graphics.w4.a();
        }
        return g(g0Var, l1Var, j5Var);
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 i(@qd.l androidx.compose.ui.g0 g0Var, float f10, long j10, @qd.l androidx.compose.ui.graphics.j5 j5Var) {
        return k(g0Var, f10, new androidx.compose.ui.graphics.l5(j10, null), j5Var);
    }

    public static /* synthetic */ androidx.compose.ui.g0 j(androidx.compose.ui.g0 g0Var, float f10, long j10, androidx.compose.ui.graphics.j5 j5Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j5Var = androidx.compose.ui.graphics.w4.a();
        }
        return i(g0Var, f10, j10, j5Var);
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 k(@qd.l androidx.compose.ui.g0 g0Var, float f10, @qd.l androidx.compose.ui.graphics.x1 x1Var, @qd.l androidx.compose.ui.graphics.j5 j5Var) {
        return g0Var.w3(new k1(f10, x1Var, j5Var, null));
    }

    private static final o0.l l(float f10, o0.l lVar) {
        return new o0.l(f10, f10, lVar.v() - f10, lVar.p() - f10, r(lVar.t(), f10), r(lVar.u(), f10), r(lVar.o(), f10), r(lVar.n(), f10), null);
    }

    private static final androidx.compose.ui.graphics.d4 m(androidx.compose.ui.graphics.d4 d4Var, o0.l lVar, float f10, boolean z10) {
        d4Var.reset();
        androidx.compose.ui.graphics.d4.A(d4Var, lVar, null, 2, null);
        if (!z10) {
            androidx.compose.ui.graphics.d4 d4VarA = androidx.compose.ui.graphics.c1.a();
            androidx.compose.ui.graphics.d4.A(d4VarA, l(f10, lVar), null, 2, null);
            androidx.compose.ui.graphics.m4.f32758b.getClass();
            d4Var.V(d4Var, d4VarA, androidx.compose.ui.graphics.m4.f32759c);
        }
        return d4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.draw.r n(androidx.compose.ui.draw.k kVar) {
        return kVar.O(new b1());
    }

    private static final Unit o(androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.draw.r p(androidx.compose.ui.draw.k kVar, final androidx.compose.ui.graphics.x1 x1Var, long j10, long j11, boolean z10, float f10) {
        final long j12;
        if (z10) {
            o0.g.f114490b.getClass();
            j12 = o0.g.f114491c;
        } else {
            j12 = j10;
        }
        final long jE = z10 ? kVar.e() : j11;
        final androidx.compose.ui.graphics.drawscope.i nVar = z10 ? androidx.compose.ui.graphics.drawscope.m.f32414b : new androidx.compose.ui.graphics.drawscope.n(f10, 0.0f, 0, 0, null, 30, null);
        return kVar.O(new Function1() { // from class: androidx.compose.foundation.a1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c1.q(x1Var, j12, jE, nVar, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.graphics.x1 x1Var, long j10, long j11, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        androidx.compose.ui.graphics.drawscope.f.d4(cVar, x1Var, j10, j11, 0.0f, iVar, null, 0, 104, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long r(long j10, float f10) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j10 >> 32)) - f10);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j10 & 4294967295L)) - f10);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }
}