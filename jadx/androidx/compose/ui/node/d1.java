package androidx.compose.ui.node;

import androidx.compose.ui.node.l0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MeasureScopeWithLayoutNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/layout/b0;", "scope", "", "Landroidx/compose/ui/layout/e1;", "a", "(Landroidx/compose/ui/layout/b0;)Ljava/util/List;", "Landroidx/compose/ui/node/l0;", "", "b", "(Landroidx/compose/ui/node/l0;)Z", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeasureScopeWithLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasureScopeWithLayoutNode.kt\nandroidx/compose/ui/node/MeasureScopeWithLayoutNodeKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n151#2,2:50\n35#2,5:52\n153#2:57\n1#3:58\n*S KotlinDebug\n*F\n+ 1 MeasureScopeWithLayoutNode.kt\nandroidx/compose/ui/node/MeasureScopeWithLayoutNodeKt\n*L\n32#1:50,2\n32#1:52,5\n32#1:57\n*E\n"})
public final class d1 {

    /* JADX INFO: compiled from: MeasureScopeWithLayoutNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34561a;

        static {
            int[] iArr = new int[l0.e.values().length];
            try {
                iArr[l0.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.e.LookaheadLayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l0.e.Measuring.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l0.e.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[l0.e.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f34561a = iArr;
        }
    }

    @qd.l
    public static final List<List<androidx.compose.ui.layout.e1>> a(@qd.l androidx.compose.ui.layout.b0 b0Var) {
        Intrinsics.n(b0Var, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        l0 l0VarC5 = ((c1) b0Var).C5();
        boolean zB = b(l0VarC5);
        List<l0> listE0 = l0VarC5.e0();
        ArrayList arrayList = new ArrayList(listE0.size());
        int size = listE0.size();
        for (int i10 = 0; i10 < size; i10++) {
            l0 l0Var = listE0.get(i10);
            arrayList.add(zB ? l0Var.U() : l0Var.V());
        }
        return arrayList;
    }

    private static final boolean b(l0 l0Var) {
        int i10 = a.f34561a[l0Var.p0().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        if (i10 == 3 || i10 == 4) {
            return false;
        }
        if (i10 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        l0 l0VarL0 = l0Var.L0();
        if (l0VarL0 != null) {
            return b(l0VarL0);
        }
        throw new IllegalArgumentException("no parent for idle node");
    }
}