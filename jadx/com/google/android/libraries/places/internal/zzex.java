package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.h1;
import com.google.common.util.concurrent.t1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzex implements zzasi {
    private static final zzblw zzb = zzblw.zzc("Cookie", zzbma.zza);

    @m
    private t1 zza;

    @l
    private final zzev zzc;

    public zzex(@l zzev zwiebackCookieManager) {
        Intrinsics.p(zwiebackCookieManager, "zwiebackCookieManager");
        this.zzc = zwiebackCookieManager;
    }

    @Override // com.google.android.libraries.places.internal.zzasi
    @l
    public final zzato zza(@l zzasg context) {
        Intrinsics.p(context, "context");
        t1 t1VarZza = this.zzc.zza();
        this.zza = t1VarZza;
        zzato zzatoVarZzb = zzato.zzb(t1VarZza);
        Intrinsics.o(zzatoVarZzb, "continueAfter(...)");
        return zzatoVarZzb;
    }

    @Override // com.google.android.libraries.places.internal.zzasi
    @l
    public final zzato zzb(@l zzasg context) {
        Intrinsics.p(context, "context");
        t1 t1Var = this.zza;
        if (t1Var == null) {
            zzato zzatoVarZza = zzato.zza();
            Intrinsics.o(zzatoVarZza, "proceed(...)");
            return zzatoVarZza;
        }
        try {
            Object objJ = h1.j(t1Var);
            Intrinsics.o(objJ, "getDone(...)");
            String str = (String) objJ;
            if (!str.equals("")) {
                zzbma zzbmaVarZzb = context.zzb();
                zzblw zzblwVar = zzb;
                StringBuilder sb2 = new StringBuilder(str.length() + 4);
                sb2.append("NID=");
                sb2.append(str);
                zzbmaVarZzb.zzc(zzblwVar, sb2.toString());
            }
        } catch (Exception unused) {
        }
        zzato zzatoVarZza2 = zzato.zza();
        Intrinsics.o(zzatoVarZza2, "proceed(...)");
        return zzatoVarZza2;
    }
}