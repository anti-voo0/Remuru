package io.reactivex.subscribers;

import io.reactivex.internal.subscriptions.j;
import io.reactivex.internal.util.i;
import io.reactivex.q;
import org.reactivestreams.w;

/* JADX INFO: compiled from: DefaultSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a<T> implements q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    w f103689a;

    protected final void a() {
        w wVar = this.f103689a;
        this.f103689a = j.CANCELLED;
        wVar.cancel();
    }

    protected void b() {
        c(Long.MAX_VALUE);
    }

    protected final void c(long j10) {
        w wVar = this.f103689a;
        if (wVar != null) {
            wVar.request(j10);
        }
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public final void onSubscribe(w wVar) {
        if (i.f(this.f103689a, wVar, getClass())) {
            this.f103689a = wVar;
            b();
        }
    }
}