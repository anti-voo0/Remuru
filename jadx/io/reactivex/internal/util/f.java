package io.reactivex.internal.util;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: BlockingIgnoringReceiver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f extends CountDownLatch implements qb.g<Throwable>, qb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f103350a;

    public f() {
        super(1);
    }

    @Override // qb.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void accept(Throwable th) {
        this.f103350a = th;
        countDown();
    }

    @Override // qb.a
    public void run() {
        countDown();
    }
}