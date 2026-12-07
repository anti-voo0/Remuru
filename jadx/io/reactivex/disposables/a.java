package io.reactivex.disposables;

import io.reactivex.internal.util.k;

/* JADX INFO: compiled from: ActionDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
final class a extends f<qb.a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f98586b = -8219729196779211169L;

    a(qb.a aVar) {
        super(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.reactivex.disposables.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(@pb.f qb.a aVar) {
        try {
            aVar.run();
        } catch (Throwable th) {
            throw k.f(th);
        }
    }
}