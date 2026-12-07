package com.google.android.libraries.places.internal;

import android.os.Build;
import com.google.common.annotations.e;
import com.google.common.collect.y6;
import java.util.ArrayDeque;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrd {

    @e
    static final zzqo zza;
    public static final /* synthetic */ int zzb = 0;
    private static final AtomicReference zzc;
    private static final WeakHashMap zzd;
    private static final zzrc zze;

    static {
        y6.T("androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl");
        zzc = new AtomicReference(y6.J());
        zza = new zzqo("tiktok_systrace");
        zzd = new WeakHashMap();
        zze = new zzrc();
        new ArrayDeque();
        new ArrayDeque();
    }

    static y6 zza() {
        return (y6) zzc.get();
    }

    static zzrr zzb(boolean z10) {
        zzrp zzrpVarZzd = zzd();
        zzrr zzrrVar = zzrpVarZzd.zzb;
        return (zzrrVar == null || zzrrVar == zzrh.zza) ? zzrg.zzh(zzrpVarZzd) : zzrrVar;
    }

    public static zzrr zzc(zzrp zzrpVar, zzrr zzrrVar) {
        zzrr zzrrVar2;
        zzsa zzsaVar = zzrpVar.zzc;
        zzrr zzrrVar3 = zzrpVar.zzb;
        if (zzrrVar3 != zzrrVar) {
            if (zzrrVar3 == null) {
                zzrpVar.zza = Build.VERSION.SDK_INT >= 29 ? c.a() : zzqq.zza(zza);
            }
            if (zzrpVar.zza) {
                if (zzrrVar3 != null) {
                    zzrrVar2 = zzrrVar != null ? zzrrVar : null;
                    zzrq.zzb(zzrrVar3);
                } else {
                    zzrrVar2 = zzrrVar;
                }
                if (zzrrVar2 != null) {
                    zzrq.zza(zzrrVar2);
                }
            }
            if (zzrrVar3 != zzrrVar) {
                if (zzrrVar == null) {
                    zzrrVar = null;
                }
                zzrpVar.zzb = zzrrVar;
                return zzrrVar3;
            }
        }
        return zzrrVar;
    }

    public static zzrp zzd() {
        return (zzrp) zze.get();
    }

    public static boolean zze() {
        zzrr zzrrVar = zzd().zzb;
        return (zzrrVar == null || zzrrVar == zzrh.zza) ? false : true;
    }
}