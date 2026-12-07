package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.t3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTableReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/e0;", "", "Landroidx/compose/runtime/tooling/d;", "a", "(Landroidx/compose/runtime/composer/linkbuffer/e0;)Ljava/util/List;", "", "group", "", "child", "b", "(Landroidx/compose/runtime/composer/linkbuffer/e0;ILjava/lang/Object;)Ljava/util/List;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTableReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableReader.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableReaderKt\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,495:1\n530#2,7:496\n537#2,5:504\n542#2:513\n952#3:503\n1395#4,4:509\n*S KotlinDebug\n*F\n+ 1 SlotTableReader.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableReaderKt\n*L\n476#1:496,7\n476#1:504,5\n476#1:513\n476#1:503\n476#1:509,4\n*E\n"})
public final class f0 {
    @qd.l
    public static final List<androidx.compose.runtime.tooling.d> a(@qd.l e0 e0Var) {
        return (e0Var.T() || e0Var.U()) ? EmptyList.f107855a : s.h(e0Var.L().q0(), e0Var.C(), Integer.valueOf(e0Var.K()), new o(e0Var));
    }

    @qd.l
    public static final List<androidx.compose.runtime.tooling.d> b(@qd.l e0 e0Var, int i10, @qd.m Object obj) {
        o oVar = new o(e0Var);
        t tVarQ0 = e0Var.L().q0();
        int[] iArrP = tVarQ0.p();
        int i11 = i10;
        while (i11 > 0) {
            oVar.f(e0Var.N(i11), e0Var.P(i11), tVarQ0.R(i11), obj);
            obj = tVarQ0.e(i11);
            i11 = iArrP[i11 + 2];
        }
        if (!(i11 != 0)) {
            t3.a("Traversing parent of group not in the slot table: ", i10);
        }
        return oVar.i();
    }
}