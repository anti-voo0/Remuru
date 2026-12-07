package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbzd implements Executor {
    private static final Logger zza = Logger.getLogger(zzbzd.class.getName());
    private boolean zzb;
    private ArrayDeque zzc;

    zzbzd() {
    }

    private final void zza() {
        while (true) {
            Runnable runnable = (Runnable) this.zzc.poll();
            if (runnable == null) {
                return;
            }
            try {
                runnable.run();
            } catch (Throwable th) {
                zza.logp(Level.SEVERE, "io.grpc.internal.SerializeReentrantCallsDirectExecutor", "completeQueuedTasks", "Exception while executing runnable ".concat(runnable.toString()), th);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        j0.F(runnable, "'task' must not be null.");
        if (this.zzb) {
            if (this.zzc == null) {
                this.zzc = new ArrayDeque(4);
            }
            this.zzc.add(runnable);
            return;
        }
        this.zzb = true;
        try {
            runnable.run();
            if (this.zzc != null) {
                zza();
            }
            this.zzb = false;
        } catch (Throwable th) {
            try {
                Logger logger = zza;
                Level level = Level.SEVERE;
                String strValueOf = String.valueOf(runnable);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 35);
                sb2.append("Exception while executing runnable ");
                sb2.append(strValueOf);
                logger.logp(level, "io.grpc.internal.SerializeReentrantCallsDirectExecutor", "execute", sb2.toString(), th);
                if (this.zzc != null) {
                    zza();
                }
                this.zzb = false;
            } catch (Throwable th2) {
                if (this.zzc != null) {
                    zza();
                }
                this.zzb = false;
                throw th2;
            }
        }
    }
}