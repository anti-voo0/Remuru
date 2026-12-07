package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\b\u001a\u00020\u00062\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u00060\u0001j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\b¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/internal/b0;", "Lkotlinx/coroutines/internal/d0;", "<init>", "()V", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/Node;", "", "block", "B", "(Lkotlin/jvm/functions/Function1;)V", "", "C", "()Ljava/lang/Void;", "", "s", "()Z", "isRemoved", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class b0 extends d0 {
    public final void B(@qd.l Function1<? super d0, Unit> function1) {
        Object objJ = j();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        for (d0 d0VarK = (d0) objJ; !d0VarK.equals(this); d0VarK = d0VarK.k()) {
            function1.invoke(d0VarK);
        }
    }

    @qd.l
    public final Void C() {
        throw new IllegalStateException("head cannot be removed");
    }

    @Override // kotlinx.coroutines.internal.d0
    public boolean s() {
        return false;
    }

    @Override // kotlinx.coroutines.internal.d0
    public /* bridge */ /* synthetic */ boolean u() {
        C();
        throw null;
    }
}