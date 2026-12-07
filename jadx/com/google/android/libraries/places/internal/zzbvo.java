package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.annotations.e;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
final class zzbvo extends WeakReference {
    private static final boolean zza = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));
    private static final RuntimeException zzb;
    private final ReferenceQueue zzc;
    private final ConcurrentMap zzd;
    private final String zze;
    private final Reference zzf;
    private final AtomicBoolean zzg;

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        zzb = runtimeException;
    }

    zzbvo(zzbvp zzbvpVar, zzblq zzblqVar, ReferenceQueue referenceQueue, ConcurrentMap concurrentMap) {
        super(zzbvpVar, referenceQueue);
        this.zzg = new AtomicBoolean();
        this.zzf = new SoftReference(zza ? new RuntimeException("ManagedChannel allocation site") : zzb);
        this.zze = zzblqVar.toString();
        this.zzc = referenceQueue;
        this.zzd = concurrentMap;
        concurrentMap.put(this, this);
        zza(referenceQueue);
    }

    @e
    static int zza(ReferenceQueue referenceQueue) {
        int i10 = 0;
        while (true) {
            zzbvo zzbvoVar = (zzbvo) referenceQueue.poll();
            if (zzbvoVar == null) {
                return i10;
            }
            RuntimeException runtimeException = (RuntimeException) zzbvoVar.zzf.get();
            zzbvoVar.zzc();
            if (!zzbvoVar.zzg.get()) {
                i10++;
                Level level = Level.SEVERE;
                if (zzbvp.zzc.isLoggable(level)) {
                    String property = System.getProperty("line.separator");
                    LogRecord logRecord = new LogRecord(level, v0.a(new StringBuilder(String.valueOf(property).length() + 127), "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*", property, "    Make sure to call shutdown()/shutdownNow()"));
                    logRecord.setLoggerName(zzbvp.zzc.getName());
                    logRecord.setParameters(new Object[]{zzbvoVar.zze});
                    logRecord.setThrown(runtimeException);
                    zzbvp.zzc.log(logRecord);
                }
            }
        }
    }

    private final void zzc() {
        super.clear();
        this.zzd.remove(this);
        this.zzf.clear();
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        zzc();
        zza(this.zzc);
    }

    final /* synthetic */ void zzb() {
        if (this.zzg.getAndSet(true)) {
            return;
        }
        clear();
    }
}