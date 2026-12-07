package androidx.compose.material3;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: InteractiveComponentSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0017\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/fk;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/g0;", "<init>", "()V", "", "sizePx", "Landroidx/compose/ui/layout/t2;", "placeable", "", "jc", "(ILandroidx/compose/ui/layout/t2;)V", "", "Landroidx/compose/ui/layout/a;", "hc", "()Ljava/util/Map;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "Ljava/util/Map;", "alignmentLinesCache", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nInteractiveComponentSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material3/MinimumInteractiveModifierNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n113#2:201\n152#2:202\n97#2:203\n113#2:204\n97#2:205\n26#3:206\n26#3:207\n1#4:208\n*S KotlinDebug\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material3/MinimumInteractiveModifierNode\n*L\n102#1:201\n102#1:202\n104#1:203\n104#1:204\n106#1:205\n151#1:206\n153#1:207\n*E\n"})
public final class fk extends g0.d implements androidx.compose.ui.node.h, androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f22014q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private Map<androidx.compose.ui.layout.a, Integer> f22015p;

    private final Map<androidx.compose.ui.layout.a, Integer> hc() {
        Map<androidx.compose.ui.layout.a, Integer> map = this.f22015p;
        if (map != null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(2);
        this.f22015p = linkedHashMap;
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ic(int i10, androidx.compose.ui.layout.t2 t2Var, int i11, t2.a aVar) {
        t2.a.P(aVar, t2Var, MathKt.L0((i10 - t2Var.w1()) / 2.0f), MathKt.L0((i11 - t2Var.t1()) / 2.0f), 0.0f, 4, null);
        return Unit.f107790a;
    }

    private final void jc(int i10, androidx.compose.ui.layout.t2 t2Var) {
        Map<androidx.compose.ui.layout.a, Integer> mapHc = hc();
        androidx.compose.ui.layout.t3 t3VarH = xi.h();
        int iRound = Math.round((i10 - t2Var.w1()) / 2.0f);
        if (iRound < 0) {
            iRound = 0;
        }
        mapHc.put(t3VarH, Integer.valueOf(iRound));
        androidx.compose.ui.layout.u uVarI = xi.i();
        int iRound2 = Math.round((i10 - t2Var.t1()) / 2.0f);
        mapHc.put(uVarI, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        float fU = ((androidx.compose.ui.unit.i) androidx.compose.ui.node.i.a(this, xi.g())).u();
        float f10 = 0;
        if (fU < f10) {
            fU = f10;
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        boolean z10 = Lb() && !Float.isNaN(fU) && androidx.compose.ui.unit.i.f(fU, f10) > 0;
        int iF8 = Float.isNaN(fU) ? 0 : h1Var.f8(fU);
        final int iMax = z10 ? Math.max(t2VarZ0.w1(), iF8) : t2VarZ0.w1();
        final int iMax2 = z10 ? Math.max(t2VarZ0.t1(), iF8) : t2VarZ0.t1();
        if (z10) {
            jc(iF8, t2VarZ0);
        }
        Map<androidx.compose.ui.layout.a, Integer> mapZ = this.f22015p;
        if (mapZ == null) {
            mapZ = MapsKt.z();
        }
        return h1Var.k9(iMax, iMax2, mapZ, new Function1() { // from class: androidx.compose.material3.ek
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fk.ic(iMax, t2VarZ0, iMax2, (t2.a) obj);
            }
        });
    }
}