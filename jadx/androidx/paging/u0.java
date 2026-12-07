package androidx.paging;

import androidx.paging.k2;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitialDataSource.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0002\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0002\u0010\u0010J1\u0010\u0011\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/paging/u0;", "", "K", "V", "Landroidx/paging/k2;", "<init>", "()V", "Landroidx/paging/k2$c;", "params", "Landroidx/paging/k2$b;", "callback", "", "M", "(Landroidx/paging/k2$c;Landroidx/paging/k2$b;)V", "Landroidx/paging/k2$d;", "Landroidx/paging/k2$a;", "(Landroidx/paging/k2$d;Landroidx/paging/k2$a;)V", "I", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u0<K, V> extends k2<K, V> {
    @Override // androidx.paging.k2
    public void I(@qd.l k2.d<K> params, @qd.l k2.a<K, V> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        callback.a(EmptyList.f107855a, null);
    }

    @Override // androidx.paging.k2
    public void K(@qd.l k2.d<K> params, @qd.l k2.a<K, V> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        callback.a(EmptyList.f107855a, null);
    }

    @Override // androidx.paging.k2
    public void M(@qd.l k2.c<K> params, @qd.l k2.b<K, V> callback) {
        Intrinsics.p(params, "params");
        Intrinsics.p(callback, "callback");
        callback.a(EmptyList.f107855a, 0, 0, null, null);
    }
}