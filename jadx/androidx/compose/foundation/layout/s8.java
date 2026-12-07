package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000f\u001a\u00020\u000e*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J#\u0010\u0019\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J#\u0010\u001a\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u0016R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/foundation/layout/s8;", "Landroidx/compose/foundation/layout/n6;", "Landroidx/compose/ui/node/g0;", "<init>", "()V", "Landroidx/compose/foundation/layout/qa;", "ancestorConsumedInsets", "ic", "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "width", "q0", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "height", "Y", "j0", "b0", "Landroidx/compose/foundation/layout/ja;", "s", "Landroidx/compose/foundation/layout/ja;", "sc", "()Landroidx/compose/foundation/layout/ja;", "insets", "", "Ib", "()Z", "shouldAutoInvalidate", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/RecalculateWindowInsetsModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,734:1\n54#2:735\n59#2:737\n54#2:757\n59#2:766\n85#3:736\n90#3:738\n53#3,3:740\n60#3:744\n70#3:751\n85#3:758\n60#3:760\n90#3:767\n70#3:769\n30#4:739\n65#5:743\n69#5:750\n65#5:759\n69#5:768\n23#6,5:745\n23#6,5:752\n23#6,5:761\n23#6,5:770\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/RecalculateWindowInsetsModifierNode\n*L\n690#1:735\n690#1:737\n695#1:757\n696#1:766\n690#1:736\n690#1:738\n690#1:740,3\n693#1:744\n694#1:751\n695#1:758\n695#1:760\n696#1:767\n696#1:769\n690#1:739\n693#1:743\n694#1:750\n695#1:759\n696#1:768\n693#1:745,5\n694#1:752,5\n695#1:761,5\n696#1:770,5\n*E\n"})
final class s8 extends n6 implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final ja f10408s = new ja(new u6(0, 0, 0, 0), "reset");

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tc(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit uc(s8 s8Var, androidx.compose.ui.layout.e1 e1Var, int i10, int i11, t2.a aVar) {
        androidx.compose.ui.layout.j0 j0VarX = aVar.X();
        if (j0VarX != null) {
            long jH = androidx.compose.ui.layout.k0.h(j0VarX);
            long jB = j0VarX.b();
            long jJ0 = j0VarX.j0((((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (jB >> 32)) << 32));
            long jB2 = androidx.compose.ui.layout.k0.f(j0VarX).b();
            int iRound = Math.round(Float.intBitsToFloat((int) (jH >> 32)));
            int iRound2 = Math.round(Float.intBitsToFloat((int) (jH & 4294967295L)));
            int iRound3 = ((int) (jB2 >> 32)) - Math.round(Float.intBitsToFloat((int) (jJ0 >> 32)));
            int iRound4 = ((int) (jB2 & 4294967295L)) - Math.round(Float.intBitsToFloat((int) (jJ0 & 4294967295L)));
            u6 u6VarF = s8Var.f10408s.f();
            if (u6VarF.b() != iRound || u6VarF.d() != iRound2 || u6VarF.c() != iRound3 || u6VarF.a() != iRound4) {
                s8Var.f10408s.g(new u6(iRound, iRound2, iRound3, iRound4));
                s8Var.lc();
            }
        }
        t2.a.P(aVar, e1Var.Z0(androidx.compose.ui.unit.c.f37204b.c(i10, i11)), 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.U0(i10);
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.Y0(i10);
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l final androidx.compose.ui.layout.e1 e1Var, long j10) {
        if (androidx.compose.ui.unit.c.n(j10) && androidx.compose.ui.unit.c.l(j10)) {
            final int iP = androidx.compose.ui.unit.c.p(j10);
            final int iO = androidx.compose.ui.unit.c.o(j10);
            return androidx.compose.ui.layout.h1.h8(h1Var, iP, iO, null, new Function1() { // from class: androidx.compose.foundation.layout.r8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return s8.uc(this.f10388a, e1Var, iP, iO, (t2.a) obj);
                }
            }, 4, null);
        }
        if (this.f10408s.f().b() != -1) {
            this.f10408s.g(new u6(-1, -1, -1, -1));
            lc();
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.layout.q8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s8.tc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.foundation.layout.n6
    @qd.l
    public qa ic(@qd.l qa qaVar) {
        return this.f10408s.f().b() == -1 ? qaVar : this.f10408s;
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.r0(i10);
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.K0(i10);
    }

    @qd.l
    public final ja sc() {
        return this.f10408s;
    }
}