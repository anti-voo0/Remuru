package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbwz extends zzbll {
    private final zzblc zzf;
    private zzbli zzg;
    private zzbjj zzh = zzbjj.IDLE;

    zzbwz(zzblc zzblcVar) {
        j0.F(zzblcVar, "helper");
        this.zzf = zzblcVar;
    }

    private final void zzg(zzbjj zzbjjVar, zzblj zzbljVar) {
        this.zzh = zzbjjVar;
        this.zzf.zzb(zzbjjVar, zzbljVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final zzbng zza(zzblh zzblhVar) {
        Boolean bool;
        List listZzc = zzblhVar.zzc();
        if (listZzc.isEmpty()) {
            zzbng zzbngVar = zzbng.zzi;
            String strValueOf = String.valueOf(zzblhVar.zzc());
            String strValueOf2 = String.valueOf(zzblhVar.zzd());
            zzbng zzbngVarZze = zzbngVar.zze(androidx.fragment.app.c.a(new StringBuilder(strValueOf.length() + 55 + strValueOf2.length()), "NameResolver returned no usable address. addrs=", strValueOf, ", attrs=", strValueOf2));
            zzb(zzbngVarZze);
            return zzbngVarZze;
        }
        if ((zzblhVar.zze() instanceof zzbwv) && (bool = ((zzbwv) zzblhVar.zze()).zza) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(listZzc);
            Collections.shuffle(arrayList, new Random());
            listZzc = arrayList;
        }
        zzbli zzbliVar = this.zzg;
        if (zzbliVar == null) {
            zzblc zzblcVar = this.zzf;
            zzbkx zzbkxVarZzd = zzbkz.zzd();
            zzbkxVarZzd.zzb(listZzc);
            zzbli zzbliVarZza = zzblcVar.zza(zzbkxVarZzd.zzc());
            zzbliVarZza.zza(new zzbwu(this, zzbliVarZza));
            this.zzg = zzbliVarZza;
            zzg(zzbjj.CONNECTING, new zzbww(zzble.zza(zzbliVarZza, null)));
            zzbliVarZza.zzc();
        } else {
            zzbliVar.zzd(listZzc);
        }
        return zzbng.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final void zzb(zzbng zzbngVar) {
        zzbli zzbliVar = this.zzg;
        if (zzbliVar != null) {
            zzbliVar.zzb();
            this.zzg = null;
        }
        zzg(zzbjj.TRANSIENT_FAILURE, new zzbww(zzble.zzb(zzbngVar)));
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final void zzc() {
        zzbli zzbliVar = this.zzg;
        if (zzbliVar != null) {
            zzbliVar.zzb();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final void zzd() {
        zzbli zzbliVar = this.zzg;
        if (zzbliVar != null) {
            zzbliVar.zzc();
        }
    }

    final /* synthetic */ void zze(zzbli zzbliVar, zzbjk zzbjkVar) {
        zzblj zzbwwVar;
        zzbjj zzbjjVarZzc = zzbjkVar.zzc();
        if (zzbjjVarZzc == zzbjj.SHUTDOWN) {
            return;
        }
        zzbjj zzbjjVar = zzbjj.TRANSIENT_FAILURE;
        if (zzbjjVarZzc == zzbjjVar || zzbjjVarZzc == zzbjj.IDLE) {
            this.zzf.zzc();
        }
        if (this.zzh == zzbjjVar) {
            if (zzbjjVarZzc == zzbjj.CONNECTING) {
                return;
            }
            if (zzbjjVarZzc == zzbjj.IDLE) {
                zzd();
                return;
            }
        }
        int iOrdinal = zzbjjVarZzc.ordinal();
        if (iOrdinal != 0) {
            byte[] bArr = null;
            if (iOrdinal == 1) {
                zzbwwVar = new zzbww(zzble.zza(zzbliVar, null));
            } else if (iOrdinal == 2) {
                zzbwwVar = new zzbww(zzble.zzb(zzbjkVar.zzd()));
            } else {
                if (iOrdinal != 3) {
                    throw new IllegalArgumentException("Unsupported state:".concat(String.valueOf(zzbjjVarZzc)));
                }
                zzbwwVar = new zzbwy(this, bArr);
            }
        } else {
            zzbwwVar = new zzbww(zzble.zzd());
        }
        zzg(zzbjjVarZzc, zzbwwVar);
    }

    final /* synthetic */ zzblc zzf() {
        return this.zzf;
    }
}