package com.google.android.libraries.places.internal;

import java.lang.reflect.Method;
import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzccc extends zzccg {
    private final zzccb zzb;
    private final zzccb zzc;
    private final zzccb zzd;
    private final zzccb zze;
    private final int zzf;

    public zzccc(zzccb zzccbVar, zzccb zzccbVar2, Method method, Method method2, zzccb zzccbVar3, zzccb zzccbVar4, Provider provider, int i10) {
        super(provider);
        this.zzb = zzccbVar;
        this.zzc = zzccbVar2;
        this.zzd = zzccbVar3;
        this.zze = zzccbVar4;
        this.zzf = i10;
    }

    @Override // com.google.android.libraries.places.internal.zzccg
    public final void zza(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.zzb.zzb(sSLSocket, Boolean.TRUE);
            this.zzc.zzb(sSLSocket, str);
        }
        zzccb zzccbVar = this.zze;
        if (zzccbVar.zza(sSLSocket)) {
            zzccbVar.zzc(sSLSocket, zzccg.zzg(list));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccg
    public final String zzb(SSLSocket sSLSocket) {
        byte[] bArr;
        zzccb zzccbVar = this.zzd;
        if (zzccbVar.zza(sSLSocket) && (bArr = (byte[]) zzccbVar.zzc(sSLSocket, new Object[0])) != null) {
            return new String(bArr, zzccj.zzb);
        }
        return null;
    }

    @Override // com.google.android.libraries.places.internal.zzccg
    public final int zzc() {
        return this.zzf;
    }
}