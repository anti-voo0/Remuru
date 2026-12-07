package com.google.android.libraries.places.internal;

import com.google.common.collect.y6;
import java.util.UUID;
import java.util.function.Consumer;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrg extends zzqt implements zzrr {
    static final zzqw zza = new zzqx();
    public static final /* synthetic */ int zzb = 0;

    private zzrg(UUID uuid, String str, Exception exc, boolean z10, zzrp zzrpVar) {
        super("<missing root>", "", "", 0, uuid, str, zzrpVar);
    }

    public static zzrg zzh(zzrp zzrpVar) {
        final UUID uuidZzc = zzre.zza().zzc();
        String strZzf = zzqt.zzf(uuidZzc);
        y6 y6VarZza = zzrd.zza();
        if (!y6VarZza.isEmpty()) {
            final Exception exc = null;
            y6VarZza.forEach(new Consumer(uuidZzc, exc) { // from class: com.google.android.libraries.places.internal.zzrf
                @Override // java.util.function.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    int i10 = zzrg.zzb;
                    ((zzrt) obj).zza();
                }
            });
        }
        return new zzrg(uuidZzc, strZzf, zza, false, zzrpVar);
    }

    @Override // com.google.android.libraries.places.internal.zzrr
    public final zzrk zzg() {
        return zzrj.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzrr
    public final long zzi() {
        return -1L;
    }

    @Override // com.google.android.libraries.places.internal.zzrr
    public final zzrk zzj() {
        throw null;
    }
}