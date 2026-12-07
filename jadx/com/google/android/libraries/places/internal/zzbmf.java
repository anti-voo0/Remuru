package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.base.b0;
import com.google.common.base.j0;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
public final class zzbmf {
    private final zzbmd zza;
    private final String zzb;

    @h
    private final String zzc;
    private final zzbmc zzd;
    private final zzbmc zze;
    private final boolean zzf;

    zzbmf(zzbmd zzbmdVar, String str, zzbmc zzbmcVar, zzbmc zzbmcVar2, Object obj, boolean z10, boolean z11, boolean z12, byte[] bArr) {
        new AtomicReferenceArray(2);
        j0.F(zzbmdVar, "type");
        this.zza = zzbmdVar;
        j0.F(str, "fullMethodName");
        this.zzb = str;
        int iLastIndexOf = str.lastIndexOf(47);
        this.zzc = iLastIndexOf == -1 ? null : str.substring(0, iLastIndexOf);
        j0.F(zzbmcVar, "requestMarshaller");
        this.zzd = zzbmcVar;
        j0.F(zzbmcVar2, "responseMarshaller");
        this.zze = zzbmcVar2;
        this.zzf = z12;
    }

    public static String zzh(String str, String str2) {
        j0.F(str, "fullServiceName");
        j0.F(str2, "methodName");
        return v0.a(new StringBuilder(str.length() + 1 + str2.length()), str, "/", str2);
    }

    public static zzbmb zzi(zzbmc zzbmcVar, zzbmc zzbmcVar2) {
        zzbmb zzbmbVar = new zzbmb(null);
        zzbmbVar.zza(null);
        zzbmbVar.zzb(null);
        return zzbmbVar;
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("fullMethodName", this.zzb);
        bVarC.f("type", this.zza);
        bVarC.g("idempotent", false);
        bVarC.g("safe", false);
        bVarC.g("sampledToLocalTracing", this.zzf);
        bVarC.f("requestMarshaller", this.zzd);
        bVarC.f("responseMarshaller", this.zze);
        bVarC.f("schemaDescriptor", null);
        bVarC.v();
        return bVarC.toString();
    }

    public final zzbmd zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    @h
    public final String zzc() {
        return this.zzc;
    }

    public final Object zzd(InputStream inputStream) {
        return this.zze.zzb(inputStream);
    }

    public final InputStream zze(Object obj) {
        return this.zzd.zza(obj);
    }

    public final zzbmc zzf() {
        return this.zzd;
    }

    public final zzbmc zzg() {
        return this.zze;
    }
}