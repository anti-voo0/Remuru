package androidx.paging;

import androidx.annotation.c1;
import androidx.paging.r2;
import androidx.paging.w3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitialPagedList.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B1\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/paging/v0;", "", "K", "V", "Landroidx/paging/x;", "Lkotlinx/coroutines/r0;", "coroutineScope", "Lkotlinx/coroutines/m0;", "notifyDispatcher", "backgroundDispatcher", "Landroidx/paging/r2$e;", "config", "initialLastKey", "<init>", "(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/r2$e;Ljava/lang/Object;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v0<K, V> extends x<K, V> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(@qd.l kotlinx.coroutines.r0 coroutineScope, @qd.l kotlinx.coroutines.m0 notifyDispatcher, @qd.l kotlinx.coroutines.m0 backgroundDispatcher, @qd.l r2.e config, @qd.m K k10) {
        super(new i1(notifyDispatcher, new u0()), coroutineScope, notifyDispatcher, backgroundDispatcher, null, config, w3.b.c.f60812f.a(), k10);
        Intrinsics.p(coroutineScope, "coroutineScope");
        Intrinsics.p(notifyDispatcher, "notifyDispatcher");
        Intrinsics.p(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.p(config, "config");
    }
}