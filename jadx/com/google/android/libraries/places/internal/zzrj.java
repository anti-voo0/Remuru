package com.google.android.libraries.places.internal;

import androidx.collection.o3;
import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzrj extends zzrk {
    static final zzrk zza;

    static {
        zzrk zzrkVarZzb = new zzrj(null, new o3(0)).zzb();
        zza = zzrkVarZzb;
        zzrj zzrjVar = new zzrj(zzrkVarZzb, new o3(), null);
        boolean z10 = !zzrjVar.zzh();
        Boolean bool = Boolean.TRUE;
        j0.h0(z10, "Can't mutate after handing to trace");
        zzri zzriVar = zzrk.zza;
        j0.h0(!zzrjVar.zzd(zzriVar), "Key already present");
        zzrjVar.zzg().put(zzriVar, bool);
        zzrjVar.zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private zzrj(zzrk zzrkVar, o3 o3Var) {
        super(null, o3Var, 0 == true ? 1 : 0);
    }

    /* synthetic */ zzrj(zzrk zzrkVar, o3 o3Var, byte[] bArr) {
        super(zzrkVar, o3Var, null);
    }
}