package com.google.android.libraries.places.internal;

import android.content.Context;
import com.google.android.datatransport.e;
import com.google.android.datatransport.f;
import com.google.android.datatransport.i;
import com.google.android.datatransport.l;
import com.google.android.datatransport.runtime.x;
import com.google.common.util.concurrent.a2;
import com.google.common.util.concurrent.h1;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzna implements zznb {
    private static final Integer zza = 79508299;
    private final l zzb;
    private final zzev zzc;

    public zzna(l lVar, zzev zzevVar) {
        this.zzb = lVar;
        this.zzc = zzevVar;
    }

    public static l zza(Context context) {
        x.f(context.getApplicationContext());
        return x.c().h("cct").b("LE", zzxl.class, e.b("proto"), zzmz.zza);
    }

    @Override // com.google.android.libraries.places.internal.zznb
    public final void zzb(zzany zzanyVar) {
        h1.c(this.zzc.zza(), new zzmy(this, zzanyVar), a2.c());
    }

    final /* synthetic */ void zzc(zzany zzanyVar) {
        zzaof zzaofVar = (zzaof) zzanyVar.zzG();
        zzxj zzxjVarZza = zzxl.zza();
        zzxjVarZza.zzb(1);
        zzxjVarZza.zza(zzaofVar);
        this.zzb.b(f.l((zzxl) zzxjVarZza.zzG(), i.b(zza)));
    }
}