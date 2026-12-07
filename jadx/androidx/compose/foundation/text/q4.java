package androidx.compose.foundation.text;

import androidx.compose.ui.g0;
import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HeightInLinesModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\u00038\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/text/v4;", "textStyle", "", "minLines", "maxLines", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;II)Landroidx/compose/ui/g0;", "d", "", "h", "(II)V", "a", "I", "DefaultMinLines", "", "typeface", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeightInLinesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,360:1\n110#2:361\n97#3,4:362\n97#3,4:366\n85#4:370\n75#5:371\n75#5:372\n75#5:373\n1047#6,6:374\n1047#6,6:380\n1047#6,3:386\n1050#6,3:391\n1047#6,3:394\n1050#6,3:399\n59#7:389\n59#7:397\n90#8:390\n90#8:398\n*S KotlinDebug\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n*L\n291#1:361\n353#1:362,4\n356#1:366,4\n305#1:370\n298#1:371\n299#1:372\n300#1:373\n303#1:374,6\n305#1:380,6\n315#1:386,3\n315#1:391,3\n327#1:394,3\n327#1:399,3\n323#1:389\n336#1:397\n323#1:390\n336#1:398\n*E\n"})
public final class q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f15176a = 1;

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n*L\n1#1,156:1\n292#2,5:157\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f15177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f15178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f15179d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, int i11, androidx.compose.ui.text.v4 v4Var) {
            super(1);
            this.f15177b = i10;
            this.f15178c = i11;
            this.f15179d = v4Var;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("heightInLines");
            n2Var.b().c("minLines", Integer.valueOf(this.f15177b));
            n2Var.b().c("maxLines", Integer.valueOf(this.f15178c));
            n2Var.b().c("textStyle", this.f15179d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.text.v4 v4Var, int i10, int i11) {
        h(i10, i11);
        return (i10 == 1 && i11 == Integer.MAX_VALUE) ? g0Var : androidx.compose.foundation.k2.f9702n ? g0Var.w3(new o4(v4Var, i10, i11)) : d(g0Var, v4Var, i10, i11);
    }

    public static /* synthetic */ androidx.compose.ui.g0 c(androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 1;
        }
        if ((i12 & 4) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        return b(g0Var, v4Var, i10, i11);
    }

    @qd.l
    public static final androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final androidx.compose.ui.text.v4 v4Var, final int i10, final int i11) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new a(i10, i11, v4Var) : androidx.compose.ui.platform.l2.b(), new Function3() { // from class: androidx.compose.foundation.text.p4
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return q4.f(v4Var, i10, i11, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ androidx.compose.ui.g0 e(androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 1;
        }
        if ((i12 & 4) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        return d(g0Var, v4Var, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 12881, key = 595899793, startOffset = 10580)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 f(androidx.compose.ui.text.v4 v4Var, int i10, int i11, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i12) {
        int iJ;
        int iN;
        float fI4;
        float fI42;
        h0Var.N(595899793);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(595899793, i12, -1, "androidx.compose.foundation.text.legacyHeightInLines.<anonymous> (HeightInLinesModifier.kt:297)");
        }
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        y.b bVar = (y.b) h0Var.f0(androidx.compose.ui.platform.o1.o());
        androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0Var.f0(androidx.compose.ui.platform.o1.u());
        boolean zM = h0Var.M(v4Var) | h0Var.T(xVar.ordinal());
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.ui.text.w4.d(v4Var, xVar);
            h0Var.h0(objR0);
        }
        androidx.compose.ui.text.v4 v4Var2 = (androidx.compose.ui.text.v4) objR0;
        boolean zM2 = h0Var.M(bVar) | h0Var.M(v4Var2);
        Object objR02 = h0Var.r0();
        if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            androidx.compose.ui.text.font.y yVarV = v4Var2.v();
            androidx.compose.ui.text.font.v0 v0VarA = v4Var2.A();
            if (v0VarA == null) {
                androidx.compose.ui.text.font.v0.f36556b.getClass();
                v0VarA = androidx.compose.ui.text.font.v0.f36570p;
            }
            androidx.compose.ui.text.font.q0 q0VarY = v4Var2.y();
            if (q0VarY != null) {
                iJ = q0VarY.j();
            } else {
                androidx.compose.ui.text.font.q0.f36507b.getClass();
                iJ = androidx.compose.ui.text.font.q0.f36508c;
            }
            androidx.compose.ui.text.font.r0 r0VarZ = v4Var2.z();
            if (r0VarZ != null) {
                iN = r0VarZ.n();
            } else {
                androidx.compose.ui.text.font.r0.f36516b.getClass();
                iN = androidx.compose.ui.text.font.r0.f36520f;
            }
            objR02 = bVar.b(yVarV, v0VarA, iJ, iN);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.d9 d9Var = (androidx.compose.runtime.d9) objR02;
        boolean zM3 = h0Var.M(d9Var.getValue()) | h0Var.M(eVar) | h0Var.M(bVar) | h0Var.M(v4Var) | h0Var.T(xVar.ordinal());
        Object objR03 = h0Var.r0();
        if (zM3 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
            objR03 = Integer.valueOf((int) (z6.a(v4Var2, eVar, bVar, z6.d(), 1) & 4294967295L));
            h0Var.h0(objR03);
        }
        int iIntValue = ((Number) objR03).intValue();
        boolean zM4 = h0Var.M(v4Var) | h0Var.M(eVar) | h0Var.M(bVar) | h0Var.T(xVar.ordinal()) | h0Var.M(d9Var.getValue());
        Object objR04 = h0Var.r0();
        if (zM4 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
            objR04 = Integer.valueOf((int) (z6.a(v4Var2, eVar, bVar, z6.d() + '\n' + z6.d(), 2) & 4294967295L));
            h0Var.h0(objR04);
        }
        int iIntValue2 = ((Number) objR04).intValue() - iIntValue;
        Integer numValueOf = i10 == 1 ? null : Integer.valueOf(((i10 - 1) * iIntValue2) + iIntValue);
        Integer numValueOf2 = i11 != Integer.MAX_VALUE ? Integer.valueOf(((i11 - 1) * iIntValue2) + iIntValue) : null;
        g0.a aVar = androidx.compose.ui.g0.O;
        if (numValueOf != null) {
            fI4 = eVar.I4(numValueOf.intValue());
        } else {
            androidx.compose.ui.unit.i.f37235b.getClass();
            fI4 = androidx.compose.ui.unit.i.f37238e;
        }
        if (numValueOf2 != null) {
            fI42 = eVar.I4(numValueOf2.intValue());
        } else {
            androidx.compose.ui.unit.i.f37235b.getClass();
            fI42 = androidx.compose.ui.unit.i.f37238e;
        }
        androidx.compose.ui.g0 g0VarJ = androidx.compose.foundation.layout.u9.j(aVar, fI4, fI42);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarJ;
    }

    private static final Object g(androidx.compose.runtime.d9<? extends Object> d9Var) {
        return d9Var.getValue();
    }

    public static final void h(int i10, int i11) {
        if (!(i10 > 0 && i11 > 0)) {
            androidx.compose.foundation.internal.g.g("both minLines " + i10 + " and maxLines " + i11 + " must be greater than zero");
        }
        if (i10 <= i11) {
            return;
        }
        androidx.compose.foundation.internal.g.g("minLines " + i10 + " must be less than or equal to maxLines " + i11);
    }
}