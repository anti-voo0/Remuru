package com.google.android.libraries.places.internal;

import java.util.Objects;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcba implements Runnable {
    final /* synthetic */ CyclicBarrier zza;
    final /* synthetic */ CountDownLatch zzb;

    zzcba(zzcbe zzcbeVar, CyclicBarrier cyclicBarrier, CountDownLatch countDownLatch) {
        this.zza = cyclicBarrier;
        this.zzb = countDownLatch;
        Objects.requireNonNull(zzcbeVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.await(1000L, TimeUnit.MILLISECONDS);
            this.zzb.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (BrokenBarrierException | TimeoutException unused2) {
        }
    }
}