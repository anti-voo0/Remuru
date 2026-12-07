package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import com.google.common.base.v0;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbtw implements Runnable {
    private static final Logger zza = Logger.getLogger(zzbtw.class.getName());
    private final Runnable zzb;

    public zzbtw(Runnable runnable) {
        j0.F(runnable, "task");
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.run();
        } catch (Throwable th) {
            zza.logp(Level.SEVERE, "io.grpc.internal.LogExceptionRunnable", "run", "Exception while executing runnable ".concat(String.valueOf(this.zzb)), th);
            v0.w(th);
            throw new AssertionError(th);
        }
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        return androidx.fragment.app.v0.a(new StringBuilder(strValueOf.length() + 22), "LogExceptionRunnable(", strValueOf, ")");
    }
}