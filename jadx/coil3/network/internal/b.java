package coil3.network.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SingleParameterLazy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00060\u0003j\u0002`\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00028\u00012\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcoil3/network/internal/b;", "P", "T", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "Lkotlin/Function1;", "initializer", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "parameter", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", "_value", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b<P, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private Function1<? super P, ? extends T> f69303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private Object f69304b = d.f69305a;

    public b(@l Function1<? super P, ? extends T> function1) {
        this.f69303a = function1;
    }

    public final T a(P p10) {
        T tInvoke;
        T t10 = (T) this.f69304b;
        d dVar = d.f69305a;
        if (t10 != dVar) {
            return t10;
        }
        synchronized (this) {
            tInvoke = (T) this.f69304b;
            if (tInvoke == dVar) {
                Function1<? super P, ? extends T> function1 = this.f69303a;
                Intrinsics.m(function1);
                tInvoke = function1.invoke(p10);
                this.f69304b = tInvoke;
                this.f69303a = null;
            }
        }
        return tInvoke;
    }
}