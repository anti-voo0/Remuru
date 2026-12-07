package com.google.android.libraries.places.internal;

import androidx.compose.animation.core.a2;
import com.google.common.base.j0;
import java.lang.Thread;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class zzbno implements Executor {
    private final Thread.UncaughtExceptionHandler zza;
    private final Queue zzb = new ConcurrentLinkedQueue();
    private final AtomicReference zzc = new AtomicReference();

    public zzbno(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        j0.F(uncaughtExceptionHandler, "uncaughtExceptionHandler");
        this.zza = uncaughtExceptionHandler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        zzb(runnable);
        zza();
    }

    public final void zza() {
        while (a2.a(this.zzc, null, Thread.currentThread())) {
            while (true) {
                try {
                    Runnable runnable = (Runnable) this.zzb.poll();
                    if (runnable == null) {
                        break;
                    }
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        this.zza.uncaughtException(Thread.currentThread(), th);
                    }
                } catch (Throwable th2) {
                    this.zzc.set(null);
                    throw th2;
                }
            }
            this.zzc.set(null);
            if (this.zzb.isEmpty()) {
                return;
            }
        }
    }

    public final void zzb(Runnable runnable) {
        j0.F(runnable, "runnable is null");
        this.zzb.add(runnable);
    }

    public final void zzc() {
        j0.h0(Thread.currentThread() == this.zzc.get(), "Not called from the SynchronizationContext");
    }

    public final zzbnn zzd(Runnable runnable, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzbnm zzbnmVar = new zzbnm(runnable);
        return new zzbnn(zzbnmVar, scheduledExecutorService.schedule(new zzbnl(this, zzbnmVar, runnable), j10, timeUnit), null);
    }
}