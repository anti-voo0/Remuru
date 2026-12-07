package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class zzbjg {
    public static final /* synthetic */ int zza = 0;
    private static final zzbjg zzb = new zzbjg(new zzbjc(), zzbjd.zza);
    private final ConcurrentMap zzc = new ConcurrentHashMap();

    @e
    zzbjg(zzbjf... zzbjfVarArr) {
        for (int i10 = 0; i10 < 2; i10++) {
            zzbjf zzbjfVar = zzbjfVarArr[i10];
            this.zzc.put(zzbjfVar.zza(), zzbjfVar);
        }
    }

    public static zzbjg zza() {
        return zzb;
    }
}