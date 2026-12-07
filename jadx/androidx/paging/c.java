package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\n\u001a\u00028\u0002\"\u0004\b\u0002\u0010\u00062\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/paging/c;", "", "Key", "Value", "<init>", "()V", "R", "Lkotlin/Function1;", "Landroidx/paging/b;", "block", "b", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lh3/e;", "a", "Lh3/e;", "lock", "Lkotlinx/coroutines/flow/i0;", "Landroidx/paging/q1;", "Lkotlinx/coroutines/flow/i0;", "_loadStates", "c", "Landroidx/paging/b;", "internalState", "Lkotlinx/coroutines/flow/x0;", "()Lkotlinx/coroutines/flow/x0;", "loadStates", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteMediatorAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/AccessorStateHolder\n+ 2 SynchronizedLock.kt\nandroidx/paging/internal/SynchronizedLockKt\n+ 3 SynchronizedLock.jvmAndAndroid.kt\nandroidx/paging/internal/SynchronizedLock\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,432:1\n40#2:433\n22#3:434\n1#4:435\n*S KotlinDebug\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/AccessorStateHolder\n*L\n68#1:433\n68#1:434\n*E\n"})
final class c<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h3.e f59730a = new h3.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<q1> f59731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final b<Key, Value> f59732c;

    public c() {
        q1.f60588f.getClass();
        this.f59731b = kotlinx.coroutines.flow.z0.a(q1.f60589g);
        this.f59732c = new b<>();
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<q1> a() {
        return this.f59731b;
    }

    public final <R> R b(@qd.l Function1<? super b<Key, Value>, ? extends R> block) {
        R rInvoke;
        Intrinsics.p(block, "block");
        synchronized (this.f59730a) {
            rInvoke = block.invoke(this.f59732c);
            this.f59731b.setValue(this.f59732c.g());
        }
        return rInvoke;
    }
}