package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzblh {
    private final List zza;
    private final zzbik zzb;

    @h
    private final Object zzc;

    /* synthetic */ zzblh(List list, zzbik zzbikVar, Object obj, byte[] bArr) {
        j0.F(list, "addresses");
        this.zza = Collections.unmodifiableList(new ArrayList(list));
        j0.F(zzbikVar, "attributes");
        this.zzb = zzbikVar;
        this.zzc = obj;
    }

    public static zzblg zza() {
        return new zzblg();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzblh)) {
            return false;
        }
        zzblh zzblhVar = (zzblh) obj;
        return d0.a(this.zza, zzblhVar.zza) && d0.a(this.zzb, zzblhVar.zzb) && d0.a(this.zzc, zzblhVar.zzc);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("addresses", this.zza);
        bVarC.f("attributes", this.zzb);
        bVarC.f("loadBalancingPolicyConfig", this.zzc);
        return bVarC.toString();
    }

    public final zzblg zzb() {
        zzblg zzblgVar = new zzblg();
        zzblgVar.zza(this.zza);
        zzblgVar.zzb(this.zzb);
        zzblgVar.zzc(this.zzc);
        return zzblgVar;
    }

    public final List zzc() {
        return this.zza;
    }

    public final zzbik zzd() {
        return this.zzb;
    }

    @h
    public final Object zze() {
        return this.zzc;
    }
}