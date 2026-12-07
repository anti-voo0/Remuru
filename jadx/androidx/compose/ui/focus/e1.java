package androidx.compose.ui.focus;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OneDimensionalFocusSearch.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/focus/e1;", "Ljava/util/Comparator;", "Landroidx/compose/ui/focus/z0;", "Lkotlin/Comparator;", "<init>", "()V", "Landroidx/compose/ui/node/l0;", "layoutNode", "Landroidx/compose/runtime/collection/d;", "d", "(Landroidx/compose/ui/node/l0;)Landroidx/compose/runtime/collection/d;", "a", "b", "", "(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/z0;)I", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOneDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/FocusableChildrenComparator\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,273:1\n44#2:274\n472#2:275\n472#2:276\n1107#3:277\n1085#3,2:278\n*S KotlinDebug\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/FocusableChildrenComparator\n*L\n252#1:274\n256#1:275\n257#1:276\n264#1:277\n264#1:278,2\n*E\n"})
final class e1 implements Comparator<z0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final e1 f32062a = new e1();

    private e1() {
    }

    private final androidx.compose.runtime.collection.d<androidx.compose.ui.node.l0> d(androidx.compose.ui.node.l0 l0Var) {
        androidx.compose.runtime.collection.d<androidx.compose.ui.node.l0> dVar = new androidx.compose.runtime.collection.d<>(new androidx.compose.ui.node.l0[16], 0);
        while (l0Var != null) {
            dVar.add(0, l0Var);
            l0Var = l0Var.L0();
        }
        return dVar;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(@qd.l z0 z0Var, @qd.l z0 z0Var2) {
        int i10 = 0;
        if (!c1.g(z0Var) || !c1.g(z0Var2)) {
            if (c1.g(z0Var)) {
                return -1;
            }
            return c1.g(z0Var2) ? 1 : 0;
        }
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0Var);
        androidx.compose.ui.node.l0 l0VarZ2 = androidx.compose.ui.node.k.z(z0Var2);
        if (Intrinsics.g(l0VarZ, l0VarZ2)) {
            return 0;
        }
        androidx.compose.runtime.collection.d<androidx.compose.ui.node.l0> dVarD = d(l0VarZ);
        androidx.compose.runtime.collection.d<androidx.compose.ui.node.l0> dVarD2 = d(l0VarZ2);
        int iMin = Math.min(dVarD.J() - 1, dVarD2.J() - 1);
        if (iMin >= 0) {
            while (Intrinsics.g(dVarD.f29587a[i10], dVarD2.f29587a[i10])) {
                if (i10 != iMin) {
                    i10++;
                }
            }
            return Intrinsics.t(((androidx.compose.ui.node.l0) dVarD.f29587a[i10]).M0(), ((androidx.compose.ui.node.l0) dVarD2.f29587a[i10]).M0());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}