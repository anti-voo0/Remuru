package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbjm {
    static final zzbjn zza;

    static {
        zzbjn zzbnpVar;
        AtomicReference atomicReference = new AtomicReference();
        try {
            zzbnpVar = (zzbjn) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(zzbjn.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e10) {
            atomicReference.set(e10);
            zzbnpVar = new zzbnp();
        } catch (Exception e11) {
            throw new RuntimeException("Storage override failed to initialize", e11);
        }
        zza = zzbnpVar;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            zzbjo.zza.logp(Level.FINE, "io.grpc.Context$LazyStorage", "<clinit>", "Storage override doesn't exist. Using default", th);
        }
    }
}