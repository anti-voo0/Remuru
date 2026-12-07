package com.google.android.libraries.places.internal;

import androidx.constraintlayout.core.dsl.p;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzasl {
    public static zzbiu zza(final zzceo zzceoVar) {
        return new zzask(new zzceo() { // from class: com.google.android.libraries.places.internal.zzasj
            @Override // com.google.android.libraries.places.internal.zzceo
            public final /* synthetic */ Object zzb() {
                return k6.J(((zzfd) zzceoVar).zza());
            }
        }, 2, zzbet.class, zzbet.class);
    }

    static /* synthetic */ void zzb(zzbmf zzbmfVar, Class cls, boolean z10) throws zzbnh {
        Class clsZzc;
        boolean z11;
        try {
            clsZzc = ((zzbme) (z10 ? zzbmfVar.zzf() : zzbmfVar.zzg())).zzc();
            z11 = false;
        } catch (ClassCastException unused) {
            clsZzc = Object.class;
            z11 = true;
        }
        if (cls.isAssignableFrom(clsZzc)) {
            return;
        }
        String str = true != z10 ? "response" : "request";
        zzbng zzbngVar = zzbng.zzh;
        String strZzb = zzbmfVar.zzb();
        String name = clsZzc.getName();
        String str2 = true != z11 ? "" : ", assumed because method doesn't use ReflectableMarshaller";
        String string = cls.toString();
        StringBuilder sb2 = new StringBuilder(androidx.media3.ui.a.a(str2, name.length() + androidx.media3.ui.a.a(String.valueOf(strZzb), str.length() + 52, 2), 24) + string.length());
        p.a(sb2, "AsyncClientInterceptor: The ", str, " message type of method ", strZzb);
        p.a(sb2, " (", name, str2, ") must be a subclass of ");
        sb2.append(string);
        throw new zzbnh(zzbngVar.zze(sb2.toString()), null);
    }
}