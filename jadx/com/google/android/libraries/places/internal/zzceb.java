package com.google.android.libraries.places.internal;

import androidx.constraintlayout.core.dsl.p;
import com.google.common.annotations.e;
import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzceb {
    final /* synthetic */ zzced zza;
    private final Object zzb;
    private final zzbll zzc;
    private zzbjj zzd;
    private zzblj zze;

    public zzceb(zzced zzcedVar, Object obj, zzbla zzblaVar) {
        Objects.requireNonNull(zzcedVar);
        this.zza = zzcedVar;
        this.zze = new zzblb(zzble.zzd());
        this.zzb = obj;
        this.zzc = zzblaVar.zza(zza());
        this.zzd = zzbjj.CONNECTING;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(this.zzd);
        String strValueOf3 = String.valueOf(this.zze.getClass());
        String strValueOf4 = String.valueOf(this.zzc);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        StringBuilder sb2 = new StringBuilder(length + 20 + length2 + 15 + strValueOf3.length() + 6 + strValueOf4.length());
        p.a(sb2, "Address = ", strValueOf, ", state = ", strValueOf2);
        return androidx.fragment.app.c.a(sb2, ", picker type: ", strValueOf3, ", lb: ", strValueOf4);
    }

    protected zzcea zza() {
        return new zzcea(this);
    }

    protected final void zzb() {
        this.zzc.zzc();
        this.zzd = zzbjj.SHUTDOWN;
        zzced.zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer$ChildLbState", "shutdown", "Child balancer {0} deleted", this.zzb);
    }

    public final Object zzc() {
        return this.zzb;
    }

    @e
    public final zzbll zzd() {
        return this.zzc;
    }

    @e
    public final zzblj zze() {
        return this.zze;
    }

    public final zzbjj zzf() {
        return this.zzd;
    }

    final /* synthetic */ zzbll zzg() {
        return this.zzc;
    }

    final /* synthetic */ zzbjj zzh() {
        return this.zzd;
    }

    final /* synthetic */ void zzi(zzbjj zzbjjVar) {
        this.zzd = zzbjjVar;
    }

    final /* synthetic */ void zzj(zzblj zzbljVar) {
        this.zze = zzbljVar;
    }
}