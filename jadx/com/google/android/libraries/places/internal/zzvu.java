package com.google.android.libraries.places.internal;

import android.annotation.SuppressLint;
import android.os.Build;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import kotlin.text.Typography;
import org.apache.commons.io.j;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzvu extends zzvm {
    static final boolean zza;
    static final boolean zzb;
    static final boolean zzc;
    private static final AtomicReference zzd;
    private static final AtomicLong zzf;
    private static final ConcurrentLinkedQueue zzg;
    private volatile zzul zze;

    static {
        String str = Build.FINGERPRINT;
        zza = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        zzb = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        zzc = "eng".equals(str3) || "userdebug".equals(str3);
        zzd = new AtomicReference();
        zzf = new AtomicLong();
        zzg = new ConcurrentLinkedQueue();
    }

    private zzvu(String str) {
        super(str);
        if (zza || zzb) {
            this.zze = new zzvn().zza(zza());
        } else if (zzc) {
            this.zze = zzvy.zze().zzb(false).zza(zza());
        } else {
            this.zze = null;
        }
    }

    public static zzul zze(String str) {
        AtomicReference atomicReference = zzd;
        if (atomicReference.get() != null) {
            return ((zzvo) atomicReference.get()).zza(str);
        }
        int length = str.length();
        while (true) {
            length--;
            if (length >= 0) {
                char cCharAt = str.charAt(length);
                if (cCharAt != '$') {
                    if (cCharAt == '.') {
                        break;
                    }
                } else {
                    str = str.replace(Typography.f108788c, j.f116242a);
                    break;
                }
            } else {
                break;
            }
        }
        zzvu zzvuVar = new zzvu(str);
        ConcurrentLinkedQueue concurrentLinkedQueue = zzvs.zza;
        concurrentLinkedQueue.offer(zzvuVar);
        if (atomicReference.get() != null) {
            while (true) {
                zzvu zzvuVar2 = (zzvu) concurrentLinkedQueue.poll();
                if (zzvuVar2 == null) {
                    break;
                }
                zzvuVar2.zze = ((zzvo) atomicReference.get()).zza(zzvuVar2.zza());
            }
            zzf();
        }
        return zzvuVar;
    }

    private static void zzf() {
        while (true) {
            zzvt zzvtVar = (zzvt) zzg.poll();
            if (zzvtVar == null) {
                return;
            }
            zzf.getAndDecrement();
            zzul zzulVarZza = zzvtVar.zza();
            zzuj zzujVarZzb = zzvtVar.zzb();
            if (zzujVarZzb.zzk() || zzulVarZza.zzb(zzujVarZzb.zze())) {
                zzulVarZza.zzc(zzujVarZzb);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzul
    public final boolean zzb(Level level) {
        return this.zze == null || this.zze.zzb(level);
    }

    @Override // com.google.android.libraries.places.internal.zzul
    @SuppressLint({"LongLogTag"})
    public final void zzc(zzuj zzujVar) {
        if (this.zze != null) {
            this.zze.zzc(zzujVar);
            return;
        }
        if (zzf.incrementAndGet() > 20) {
            zzg.poll();
        }
        zzg.offer(new zzvt(this, zzujVar));
        if (this.zze != null) {
            zzf();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvm, com.google.android.libraries.places.internal.zzul
    public final void zzd(RuntimeException runtimeException, zzuj zzujVar) {
        if (this.zze != null) {
            this.zze.zzd(runtimeException, zzujVar);
        }
    }
}