package androidx.compose.ui.layout;

import androidx.compose.ui.layout.o3;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/layout/q;", "Landroidx/compose/ui/layout/o3;", "", "maxSlotsToRetainForReuse", "<init>", "(I)V", "Landroidx/compose/ui/layout/o3$a;", "slotIds", "", "a", "(Landroidx/compose/ui/layout/o3$a;)V", "", "slotId", "reusableSlotId", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "I", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class q implements o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34264a;

    public q(int i10) {
        this.f34264a = i10;
    }

    @Override // androidx.compose.ui.layout.o3
    public void a(@qd.l o3.a aVar) {
        int size = aVar.size();
        int i10 = this.f34264a;
        if (size > i10) {
            aVar.o(i10);
        }
    }

    @Override // androidx.compose.ui.layout.o3
    public boolean b(@qd.m Object obj, @qd.m Object obj2) {
        return true;
    }
}