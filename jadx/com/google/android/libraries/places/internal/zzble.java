package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.Arrays;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
public final class zzble {
    private static final zzble zza = new zzble(null, null, zzbng.zza, false);

    @h
    private final zzbli zzb;

    @h
    private final zzbix zzc = null;
    private final zzbng zzd;
    private final boolean zze;

    private zzble(@h zzbli zzbliVar, @h zzbix zzbixVar, zzbng zzbngVar, boolean z10) {
        this.zzb = zzbliVar;
        j0.F(zzbngVar, "status");
        this.zzd = zzbngVar;
        this.zze = z10;
    }

    public static zzble zza(zzbli zzbliVar, @h zzbix zzbixVar) {
        j0.F(zzbliVar, "subchannel");
        return new zzble(zzbliVar, null, zzbng.zza, false);
    }

    public static zzble zzb(zzbng zzbngVar) {
        j0.e(!zzbngVar.zzj(), "error status shouldn't be OK");
        return new zzble(null, null, zzbngVar, false);
    }

    public static zzble zzc(zzbng zzbngVar) {
        j0.e(!zzbngVar.zzj(), "drop status shouldn't be OK");
        return new zzble(null, null, zzbngVar, true);
    }

    public static zzble zzd() {
        return zza;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzble)) {
            return false;
        }
        zzble zzbleVar = (zzble) obj;
        return d0.a(this.zzb, zzbleVar.zzb) && d0.a(this.zzd, zzbleVar.zzd) && d0.a(null, null) && this.zze == zzbleVar.zze;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zzb, this.zzd, null, Boolean.valueOf(this.zze)});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("subchannel", this.zzb);
        bVarC.f("streamTracerFactory", null);
        bVarC.f("status", this.zzd);
        bVarC.g("drop", this.zze);
        bVarC.f("authority-override", null);
        return bVarC.toString();
    }

    @h
    public final zzbli zze() {
        return this.zzb;
    }

    public final zzbng zzf() {
        return this.zzd;
    }

    public final boolean zzg() {
        return this.zze;
    }

    public final boolean zzh() {
        return (this.zzb == null && this.zzd.zzj()) ? false : true;
    }
}