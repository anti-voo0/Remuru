package io.reactivex.disposables;

import org.reactivestreams.w;

/* JADX INFO: compiled from: SubscriptionDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
final class i extends f<w> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f98594b = -707001650852963139L;

    i(w wVar) {
        super(wVar);
    }

    @Override // io.reactivex.disposables.f
    protected void a(@pb.f w wVar) {
        wVar.cancel();
    }

    protected void b(@pb.f w wVar) {
        wVar.cancel();
    }
}