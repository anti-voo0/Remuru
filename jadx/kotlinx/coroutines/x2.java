package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/x2;", "Lkotlinx/coroutines/internal/b0;", "Lkotlinx/coroutines/f2;", "<init>", "()V", "", "state", "D", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "isActive", "()Z", "a", "()Lkotlinx/coroutines/x2;", "list", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/NodeList\n+ 2 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n*L\n1#1,1583:1\n275#2,6:1584\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/NodeList\n*L\n1510#1:1584,6\n*E\n"})
public final class x2 extends kotlinx.coroutines.internal.b0 implements f2 {
    @qd.l
    public final String D(@qd.l String str) {
        StringBuilder sbA = androidx.appcompat.view.g.a("List{", str, "}[");
        Object objJ = j();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        boolean z10 = true;
        for (kotlinx.coroutines.internal.d0 d0VarK = (kotlinx.coroutines.internal.d0) objJ; !d0VarK.equals(this); d0VarK = d0VarK.k()) {
            if (d0VarK instanceof r2) {
                if (z10) {
                    z10 = false;
                } else {
                    sbA.append(", ");
                }
                sbA.append(d0VarK);
            }
        }
        sbA.append("]");
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @Override // kotlinx.coroutines.f2
    @qd.l
    public x2 a() {
        return this;
    }

    @Override // kotlinx.coroutines.f2
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.d0
    @qd.l
    public String toString() {
        return super.toString();
    }
}