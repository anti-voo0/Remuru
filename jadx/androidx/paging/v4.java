package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "Key", "Value", "Lkotlinx/coroutines/r0;", "scope", "Landroidx/paging/h4;", "delegate", "Landroidx/paging/u4;", "a", "(Lkotlinx/coroutines/r0;Landroidx/paging/h4;)Landroidx/paging/u4;", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class v4 {
    @qd.l
    public static final <Key, Value> u4<Key, Value> a(@qd.l kotlinx.coroutines.r0 scope, @qd.l h4<Key, Value> delegate) {
        Intrinsics.p(scope, "scope");
        Intrinsics.p(delegate, "delegate");
        return new n4(scope, delegate);
    }
}