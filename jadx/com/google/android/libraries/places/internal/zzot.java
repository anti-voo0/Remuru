package com.google.android.libraries.places.internal;

import android.content.Context;
import androidx.annotation.h1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzot {
    @l
    public static final zzaow zza(@l Context context, @h1 int i10) {
        Intrinsics.p(context, "context");
        zzaov zzaovVarZzg = zzaow.zzg();
        int i11 = zzou.zza;
        zzaovVarZzg.zza(zzou.zzb(context, i10));
        zzaovVarZzg.zzb(zzou.zzf(context, i10));
        boolean z10 = true;
        if (!zzou.zzc(context, i10) && !zzou.zze(context, i10)) {
            z10 = false;
        }
        zzaovVarZzg.zzc(z10);
        zzaovVarZzg.zzd(zzou.zzd(context, i10));
        zzaovVarZzg.zze(zzou.zza(context, i10));
        zzbdm zzbdmVarZzG = zzaovVarZzg.zzG();
        Intrinsics.o(zzbdmVarZzG, "build(...)");
        return (zzaow) zzbdmVarZzG;
    }
}