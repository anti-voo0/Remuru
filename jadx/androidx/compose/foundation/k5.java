package androidx.compose.foundation;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Overscroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\u0005R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/k5;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/j;", "overscrollNode", "<init>", "(Landroidx/compose/ui/node/j;)V", "", "rc", "()V", "Pb", "Qb", "sc", "s", "Landroidx/compose/ui/node/j;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverscroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,396:1\n1#2:397\n*E\n"})
final class k5 extends androidx.compose.ui.node.m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.node.j f9709s;

    public k5(@qd.m androidx.compose.ui.node.j jVar) {
        this.f9709s = jVar;
    }

    private final void rc() {
        androidx.compose.ui.node.j jVar;
        g0.d dVarZ;
        androidx.compose.ui.node.j jVar2 = this.f9709s;
        if (jVar2 == null || (dVarZ = jVar2.z()) == null || dVarZ.Lb()) {
            jVar = null;
        } else {
            jVar = this.f9709s;
            Intrinsics.m(jVar);
            gc(jVar);
        }
        this.f9709s = jVar;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        rc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        androidx.compose.ui.node.j jVar = this.f9709s;
        if (jVar != null) {
            nc(jVar);
        }
    }

    public final void sc(@qd.m androidx.compose.ui.node.j jVar) {
        androidx.compose.ui.node.j jVar2 = this.f9709s;
        if (jVar2 != null) {
            nc(jVar2);
        }
        this.f9709s = jVar;
        rc();
    }
}