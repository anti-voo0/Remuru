package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbob implements zzbzs {
    private static final Logger zza = Logger.getLogger(zzbob.class.getName());

    protected abstract zzbsh zzh();

    @Override // com.google.android.libraries.places.internal.zzbzs
    public boolean zzm() {
        throw null;
    }

    protected abstract zzboa zzp();

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzr() {
        zzp().zzl();
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzs(int i10) {
        zzboa zzboaVarZzp = zzp();
        zzboaVarZzp.zzy(new zzbnz(zzboaVarZzp, zzcel.zzb(), i10));
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzt(InputStream inputStream) {
        j0.F(inputStream, "message");
        try {
            if (!zzh().zzc()) {
                zzh().zza(inputStream);
            }
        } finally {
            zzbsq.zzh(inputStream);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzu() {
        if (zzh().zzc()) {
            return;
        }
        zzh().zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzv(zzbjf zzbjfVar) {
        zzbsh zzbshVarZzh = zzh();
        j0.F(zzbjfVar, "compressor");
        zzbshVarZzh.zze(zzbjfVar);
    }

    protected final void zzw(int i10) {
        zzp().zzw(i10);
    }
}