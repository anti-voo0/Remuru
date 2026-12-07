package com.google.android.libraries.places.internal;

import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbxb extends zzblf {
    private final zzbio zza;
    private final zzbma zzb;
    private final zzbmf zzc;
    private final zzbld zzd;

    public zzbxb(zzbmf zzbmfVar, zzbma zzbmaVar, zzbio zzbioVar, zzbld zzbldVar) {
        j0.F(zzbmfVar, "method");
        this.zzc = zzbmfVar;
        j0.F(zzbmaVar, "headers");
        this.zzb = zzbmaVar;
        j0.F(zzbioVar, "callOptions");
        this.zza = zzbioVar;
        j0.F(zzbldVar, "pickDetailsConsumer");
        this.zzd = zzbldVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbxb.class == obj.getClass()) {
            zzbxb zzbxbVar = (zzbxb) obj;
            if (d0.a(this.zza, zzbxbVar.zza) && d0.a(this.zzb, zzbxbVar.zzb) && d0.a(this.zzc, zzbxbVar.zzc) && d0.a(this.zzd, zzbxbVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zzd});
    }

    public final String toString() {
        zzbio zzbioVar = this.zza;
        zzbma zzbmaVar = this.zzb;
        String strValueOf = String.valueOf(this.zzc);
        String strValueOf2 = String.valueOf(zzbmaVar);
        String strValueOf3 = String.valueOf(zzbioVar);
        int length = strValueOf.length();
        StringBuilder sb2 = new StringBuilder(length + 17 + strValueOf2.length() + 13 + strValueOf3.length() + 1);
        p.a(sb2, "[method=", strValueOf, " headers=", strValueOf2);
        return v0.a(sb2, " callOptions=", strValueOf3, "]");
    }

    @Override // com.google.android.libraries.places.internal.zzblf
    public final zzbio zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzblf
    public final zzbma zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzblf
    public final zzbmf zzc() {
        return this.zzc;
    }
}