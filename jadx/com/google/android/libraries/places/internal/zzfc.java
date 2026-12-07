package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.h1;
import com.google.common.util.concurrent.t1;
import com.google.common.util.concurrent.x;
import com.google.common.util.concurrent.x1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfc implements zzey {

    @l
    private final zzblq zza;

    @l
    private final x1 zzb;

    @l
    private final zzev zzc;

    public zzfc(@l zzblq managedChannel, @l zzev zwiebackCookieManager, @l x1 backgroundExecutorService) {
        Intrinsics.p(managedChannel, "managedChannel");
        Intrinsics.p(zwiebackCookieManager, "zwiebackCookieManager");
        Intrinsics.p(backgroundExecutorService, "backgroundExecutorService");
        this.zza = managedChannel;
        this.zzc = zwiebackCookieManager;
        this.zzb = backgroundExecutorService;
    }

    static /* synthetic */ t1 zzc(zzfc zzfcVar, String cookie) {
        Intrinsics.p(cookie, "cookie");
        zzbhe zzbheVarZzb = zzbhf.zzb(zzfcVar.zza);
        zzbgz zzbgzVarZzc = zzbha.zzc();
        zzbgzVarZzc.zza(cookie);
        return zzcdu.zzb(zzbheVarZzb.zzc().zza(zzbhf.zza(), zzbheVarZzb.zzd()), (zzbha) zzbgzVarZzc.zzG());
    }

    @Override // com.google.android.libraries.places.internal.zzey
    public final void zza() {
        t1 t1VarZza = this.zzc.zza();
        final Function1 function1 = new Function1() { // from class: com.google.android.libraries.places.internal.zzfa
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzfc.zzc(this.zza, (String) obj);
            }
        };
        x xVar = new x() { // from class: com.google.android.libraries.places.internal.zzez
            @Override // com.google.common.util.concurrent.x
            public final /* synthetic */ t1 apply(Object obj) {
                return (t1) function1.invoke(obj);
            }
        };
        x1 x1Var = this.zzb;
        h1.c(h1.A(t1VarZza, xVar, x1Var), new zzfb(this), x1Var);
    }

    @Override // com.google.android.libraries.places.internal.zzey
    public final void zzb() {
        this.zza.zzd();
    }
}