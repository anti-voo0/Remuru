package androidx.paging;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InvalidatingPagingSourceFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\nH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R(\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/paging/x0;", "", "Key", "Value", "Landroidx/paging/x3;", "Lkotlin/Function0;", "Landroidx/paging/w3;", "pagingSourceFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "e", "()Ljava/util/List;", "invoke", "()Landroidx/paging/w3;", "", "d", "()V", "a", "Lkotlin/jvm/functions/Function0;", "Lh3/e;", "b", "Lh3/e;", "lock", "c", "Ljava/util/List;", "pagingSources", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInvalidatingPagingSourceFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidatingPagingSourceFactory.kt\nandroidx/paging/InvalidatingPagingSourceFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SynchronizedLock.kt\nandroidx/paging/internal/SynchronizedLockKt\n+ 4 SynchronizedLock.jvmAndAndroid.kt\nandroidx/paging/internal/SynchronizedLock\n*L\n1#1,64:1\n1#2:65\n40#3:66\n40#3:68\n22#4:67\n22#4:69\n*S KotlinDebug\n*F\n+ 1 InvalidatingPagingSourceFactory.kt\nandroidx/paging/InvalidatingPagingSourceFactory\n*L\n48#1:66\n56#1:68\n48#1:67\n56#1:69\n*E\n"})
public final class x0<Key, Value> implements x3<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<w3<Key, Value>> f60842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final h3.e f60843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private List<? extends w3<Key, Value>> f60844c;

    /* JADX WARN: Multi-variable type inference failed */
    public x0(@qd.l Function0<? extends w3<Key, Value>> pagingSourceFactory) {
        Intrinsics.p(pagingSourceFactory, "pagingSourceFactory");
        this.f60842a = pagingSourceFactory;
        this.f60843b = new h3.e();
        this.f60844c = EmptyList.f107855a;
    }

    public final void d() {
        List<? extends w3<Key, Value>> list;
        synchronized (this.f60843b) {
            list = this.f60844c;
            this.f60844c = EmptyList.f107855a;
        }
        for (w3<Key, Value> w3Var : list) {
            if (!w3Var.c()) {
                w3Var.h();
            }
        }
    }

    @qd.l
    @androidx.annotation.m1
    public final List<w3<Key, Value>> e() {
        return this.f60844c;
    }

    @Override // kotlin.jvm.functions.Function0
    @qd.l
    public w3<Key, Value> invoke() {
        w3<Key, Value> w3VarInvoke = this.f60842a.invoke();
        synchronized (this.f60843b) {
            this.f60844c = CollectionsKt.J4(this.f60844c, w3VarInvoke);
            Unit unit = Unit.f107790a;
        }
        return w3VarInvoke;
    }
}