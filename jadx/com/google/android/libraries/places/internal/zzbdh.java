package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbdh extends zzbbw {
    private final zzbdm zza;

    public zzbdh(zzbdm zzbdmVar) {
        this.zza = zzbdmVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbfb
    public final /* synthetic */ Object zzb(zzbck zzbckVar, zzbcx zzbcxVar) throws zzbdz {
        int i10 = zzbdm.zzd;
        zzbdm zzbdmVarZzbq = this.zza.zzbq();
        try {
            zzbfh zzbfhVarZzb = zzbfd.zza().zzb(zzbdmVarZzbq.getClass());
            zzbfhVarZzb.zzg(zzbdmVarZzbq, zzbcl.zza(zzbckVar), zzbcxVar);
            zzbfhVarZzb.zzh(zzbdmVarZzbq);
            return zzbdmVarZzbq;
        } catch (zzbdz e10) {
            if (e10.zzb()) {
                throw new zzbdz(e10);
            }
            throw e10;
        } catch (zzbft e11) {
            throw e11.zza();
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzbdz) {
                throw ((zzbdz) e12.getCause());
            }
            throw new zzbdz(e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof zzbdz) {
                throw ((zzbdz) e13.getCause());
            }
            throw e13;
        }
    }
}