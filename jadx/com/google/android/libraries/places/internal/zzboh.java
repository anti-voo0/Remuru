package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.annotations.e;
import java.util.Objects;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
public final class zzboh {
    final /* synthetic */ zzbom zza;
    private final zzblc zzb;
    private zzbll zzc;
    private zzbln zzd;

    zzboh(zzbom zzbomVar, zzblc zzblcVar) {
        Objects.requireNonNull(zzbomVar);
        this.zza = zzbomVar;
        this.zzb = zzblcVar;
        zzbln zzblnVarZzb = zzbomVar.zzc().zzb(zzbomVar.zzd());
        this.zzd = zzblnVarZzb;
        if (zzblnVarZzb != null) {
            this.zzc = zzblnVarZzb.zza(zzblcVar);
        } else {
            String strZzd = zzbomVar.zzd();
            throw new IllegalStateException(v0.a(new StringBuilder(String.valueOf(strZzd).length() + w.f117721q3), "Could not find policy '", strZzd, "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files."));
        }
    }

    final zzbng zza(zzblh zzblhVar) {
        zzbzj zzbzjVar = (zzbzj) zzblhVar.zze();
        byte[] bArr = null;
        if (zzbzjVar == null) {
            try {
                zzbom zzbomVar = this.zza;
                zzbzjVar = new zzbzj(zzbomVar.zzb(zzbomVar.zzd(), "using default policy"), null);
            } catch (zzbol e10) {
                this.zzb.zzb(zzbjj.TRANSIENT_FAILURE, new zzboj(zzbng.zzh.zze(e10.getMessage())));
                this.zzc.zzc();
                this.zzd = null;
                this.zzc = new zzbok(bArr);
                return zzbng.zza;
            }
        }
        if (this.zzd == null || !zzbzjVar.zza.zzd().equals(this.zzd.zzd())) {
            zzblc zzblcVar = this.zzb;
            zzblcVar.zzb(zzbjj.CONNECTING, new zzboi(bArr));
            this.zzc.zzc();
            zzbln zzblnVar = zzbzjVar.zza;
            this.zzd = zzblnVar;
            zzbll zzbllVar = this.zzc;
            this.zzc = zzblnVar.zza(zzblcVar);
            ((zzbuq) zzblcVar).zzb.zzV().zzb(2, "Load balancer changed from {0} to {1}", zzbllVar.getClass().getSimpleName(), this.zzc.getClass().getSimpleName());
        }
        Object obj = zzbzjVar.zzb;
        if (obj != null) {
            ((zzbuq) this.zzb).zzb.zzV().zzb(1, "Load-balancing config: {0}", obj);
        }
        zzbll zzbllVar2 = this.zzc;
        zzblg zzblgVarZza = zzblh.zza();
        zzblgVarZza.zza(zzblhVar.zzc());
        zzblgVarZza.zzb(zzblhVar.zzd());
        zzblgVarZza.zzc(obj);
        return zzbllVar2.zza(zzblgVarZza.zzd());
    }

    final void zzb() {
        this.zzc.zzc();
        this.zzc = null;
    }

    @e
    public final zzbll zzc() {
        return this.zzc;
    }
}