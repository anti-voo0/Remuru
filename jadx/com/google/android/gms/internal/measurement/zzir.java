package com.google.android.gms.internal.measurement;

import android.content.Context;
import androidx.camera.core.k;
import com.google.android.gms.internal.measurement.zzin;
import com.google.common.base.e0;
import com.google.common.base.j0;
import com.google.common.base.s0;
import com.google.common.base.t;
import com.google.common.base.t0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import tb.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzir<T> {
    private static final Object zza = new Object();

    @h
    private static volatile zziy zzb;
    private static volatile boolean zzc;
    private static zzjc zzd;
    private static final AtomicInteger zze;
    private final zziz zzf;
    private final String zzg;
    private Object zzh;
    private volatile int zzi;
    private volatile T zzj;
    private final boolean zzk;
    private volatile boolean zzl;

    static {
        new AtomicReference();
        zzd = new zzjc(new zzjf() { // from class: com.google.android.gms.internal.measurement.zzis
            @Override // com.google.android.gms.internal.measurement.zzjf
            public final boolean zza() {
                return zzir.zzd();
            }
        });
        zze = new AtomicInteger();
    }

    static /* synthetic */ zzir zza(zziz zzizVar, String str, Boolean bool, boolean z10) {
        return new zziu(zzizVar, str, bool, true);
    }

    @h
    private final T zzb(zziy zziyVar) {
        Object objZza;
        zzif zzifVarZza = this.zzf.zzb != null ? zzip.zza(zziyVar.zza(), this.zzf.zzb) ? this.zzf.zzg ? zzic.zza(zziyVar.zza().getContentResolver(), zzio.zza(zzio.zza(zziyVar.zza(), this.zzf.zzb.getLastPathSegment())), new Runnable() { // from class: com.google.android.gms.internal.measurement.zziq
            @Override // java.lang.Runnable
            public final void run() {
                zzir.zzc();
            }
        }) : zzic.zza(zziyVar.zza().getContentResolver(), this.zzf.zzb, new Runnable() { // from class: com.google.android.gms.internal.measurement.zziq
            @Override // java.lang.Runnable
            public final void run() {
                zzir.zzc();
            }
        }) : null : zzja.zza(zziyVar.zza(), this.zzf.zza, new Runnable() { // from class: com.google.android.gms.internal.measurement.zziq
            @Override // java.lang.Runnable
            public final void run() {
                zzir.zzc();
            }
        });
        if (zzifVarZza == null || (objZza = zzifVarZza.zza(zzb())) == null) {
            return null;
        }
        return zza(objZza);
    }

    public static void zzc() {
        zze.incrementAndGet();
    }

    static /* synthetic */ boolean zzd() {
        return true;
    }

    private final T zze() {
        return (T) this.zzh;
    }

    abstract T zza(Object obj);

    private zzir(zziz zzizVar, String str, T t10, boolean z10) {
        this.zzi = -1;
        String str2 = zzizVar.zza;
        if (str2 == null && zzizVar.zzb == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (str2 != null && zzizVar.zzb != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.zzf = zzizVar;
        this.zzg = str;
        this.zzh = t10;
        this.zzk = z10;
        this.zzl = false;
    }

    static /* synthetic */ zzir zza(zziz zzizVar, String str, Double d10, boolean z10) {
        return new zzix(zzizVar, str, d10, true);
    }

    static /* synthetic */ zzir zza(zziz zzizVar, String str, Long l10, boolean z10) {
        return new zziv(zzizVar, str, l10, true);
    }

    static /* synthetic */ zzir zza(zziz zzizVar, String str, String str2, boolean z10) {
        return new zziw(zzizVar, str, str2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:8:0x001c, B:10:0x0020, B:12:0x0029, B:14:0x0039, B:20:0x0055, B:22:0x0060, B:35:0x0080, B:38:0x0088, B:39:0x008d, B:40:0x0091, B:25:0x0067, B:34:0x007c, B:28:0x006e, B:31:0x0075, B:41:0x0095), top: B:47:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T zza() {
        T tZzb;
        if (!this.zzk) {
            j0.h0(zzd.zza(this.zzg), "Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.");
        }
        int i10 = zze.get();
        if (this.zzi < i10) {
            synchronized (this) {
                try {
                    if (this.zzi < i10) {
                        zziy zziyVar = zzb;
                        e0<zzil> e0VarA = e0.a();
                        String strZza = null;
                        if (zziyVar != null) {
                            e0VarA = zziyVar.zzb().get();
                            if (e0VarA.e()) {
                                zzil zzilVarD = e0VarA.d();
                                zziz zzizVar = this.zzf;
                                strZza = zzilVarD.zza(zzizVar.zzb, zzizVar.zza, zzizVar.zzd, this.zzg);
                            }
                        }
                        j0.h0(zziyVar != null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        if (this.zzf.zzf) {
                            tZzb = zza(zziyVar);
                            if (tZzb == null && (tZzb = zzb(zziyVar)) == null) {
                                tZzb = zze();
                            }
                            if (e0VarA.e()) {
                                tZzb = strZza == null ? zze() : zza((Object) strZza);
                            }
                            this.zzj = tZzb;
                            this.zzi = i10;
                        } else {
                            tZzb = zzb(zziyVar);
                            if (tZzb == null && (tZzb = zza(zziyVar)) == null) {
                            }
                            if (e0VarA.e()) {
                            }
                            this.zzj = tZzb;
                            this.zzi = i10;
                        }
                    }
                } finally {
                }
            }
        }
        return this.zzj;
    }

    public final String zzb() {
        return zza(this.zzf.zzd);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0048, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004d, code lost:
    
        throw r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void zzb(final Context context) {
        if (zzb != null || context == null) {
            return;
        }
        Object obj = zza;
        synchronized (obj) {
            try {
                if (zzb == null) {
                    synchronized (obj) {
                        zziy zziyVar = zzb;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (zziyVar == null || zziyVar.zza() != context) {
                            if (zziyVar != null) {
                                zzic.zzc();
                                zzja.zza();
                                zzik.zza();
                            }
                            zzb = new zzhz(context, t0.b(new s0() { // from class: com.google.android.gms.internal.measurement.zzit
                                @Override // com.google.common.base.s0
                                public final Object get() {
                                    return zzin.zza.zza(context);
                                }
                            }));
                            zze.incrementAndGet();
                        }
                    }
                }
            } finally {
            }
        }
    }

    @h
    private final T zza(zziy zziyVar) {
        t<Context, Boolean> tVar;
        zziz zzizVar = this.zzf;
        if (!zzizVar.zze && ((tVar = zzizVar.zzh) == null || tVar.apply(zziyVar.zza()).booleanValue())) {
            zzik zzikVarZza = zzik.zza(zziyVar.zza());
            zziz zzizVar2 = this.zzf;
            Object objZza = zzikVarZza.zza(zzizVar2.zze ? null : zza(zzizVar2.zzc));
            if (objZza != null) {
                return zza(objZza);
            }
        }
        return null;
    }

    private final String zza(String str) {
        return (str == null || !str.isEmpty()) ? k.a(str, this.zzg) : this.zzg;
    }
}