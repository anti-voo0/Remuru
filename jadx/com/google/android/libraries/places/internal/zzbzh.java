package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbzh implements Executor, Runnable {
    private static final Logger zza = Logger.getLogger(zzbzh.class.getName());
    private static final zzbze zzb;
    private final Executor zzc;
    private final Queue zzd = new ConcurrentLinkedQueue();
    private volatile int zze = 0;

    static {
        zzbze zzbzgVar;
        byte[] bArr = null;
        try {
            zzbzgVar = new zzbzf(AtomicIntegerFieldUpdater.newUpdater(zzbzh.class, "zze"), bArr);
        } catch (Throwable th) {
            zza.logp(Level.SEVERE, "io.grpc.internal.SerializingExecutor", "getAtomicHelper", "FieldUpdaterAtomicHelper failed", th);
            zzbzgVar = new zzbzg(bArr);
        }
        zzb = zzbzgVar;
    }

    public zzbzh(Executor executor) {
        j0.F(executor, "'executor' must not be null.");
        this.zzc = executor;
    }

    private final void zzc(@h Runnable runnable) {
        if (zzb.zza(this, 0, -1)) {
            try {
                this.zzc.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.zzd.remove(runnable);
                }
                zzb.zzb(this, 0);
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        j0.F(runnable, "'r' must not be null.");
        this.zzd.add(runnable);
        zzc(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                Runnable runnable = (Runnable) this.zzd.poll();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (RuntimeException e10) {
                    Logger logger = zza;
                    Level level = Level.SEVERE;
                    String string = runnable.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 35);
                    sb2.append("Exception while executing runnable ");
                    sb2.append(string);
                    logger.logp(level, "io.grpc.internal.SerializingExecutor", "run", sb2.toString(), (Throwable) e10);
                }
            } catch (Throwable th) {
                zzb.zzb(this, 0);
                throw th;
            }
        }
        zzb.zzb(this, 0);
        if (this.zzd.isEmpty()) {
            return;
        }
        zzc(null);
    }

    final /* synthetic */ int zza() {
        return this.zze;
    }

    final /* synthetic */ void zzb(int i10) {
        this.zze = i10;
    }
}