package com.google.firebase.installations;

import androidx.annotation.o0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AwaitListener.java */
/* JADX INFO: loaded from: classes5.dex */
final class b implements OnCompleteListener<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f89433a = new CountDownLatch(1);

    b() {
    }

    public boolean a(long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f89433a.await(j10, timeUnit);
    }

    public void b() {
        this.f89433a.countDown();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(@o0 Task<Void> task) {
        this.f89433a.countDown();
    }
}