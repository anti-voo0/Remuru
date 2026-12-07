package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbnx extends zzbob implements zzbpc, zzbwb {
    public static final /* synthetic */ int zza = 0;
    private static final Logger zzb = Logger.getLogger(zzbnx.class.getName());
    private final zzcaa zzc;
    private final zzbsh zzd;
    private final boolean zze;
    private zzbma zzf;
    private volatile boolean zzg;

    protected zzbnx(zzcac zzcacVar, zzbzr zzbzrVar, zzcaa zzcaaVar, zzbma zzbmaVar, zzbio zzbioVar, boolean z10) {
        j0.F(zzbmaVar, "headers");
        j0.F(zzcaaVar, "transportTracer");
        this.zzc = zzcaaVar;
        this.zze = !Boolean.TRUE.equals(zzbioVar.zzi(zzbsq.zzl));
        this.zzd = new zzbwc(this, zzcacVar, zzbzrVar);
        this.zzf = zzbmaVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zza(zzbjr zzbjrVar) {
        zzbma zzbmaVar = this.zzf;
        zzblw zzblwVar = zzbsq.zza;
        zzbmaVar.zzd(zzblwVar);
        this.zzf.zzc(zzblwVar, Long.valueOf(zzbjrVar.zzc(TimeUnit.NANOSECONDS)));
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzb(int i10) {
        this.zzd.zzf(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzc(int i10) {
        zze().zzm(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzd(zzbju zzbjuVar) {
        zze().zzi(zzbjuVar);
    }

    protected abstract zzbnw zze();

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzf(zzbpe zzbpeVar) {
        zze().zza(zzbpeVar);
        zzg().zza(this.zzf, null);
        this.zzf = null;
    }

    protected abstract zzbnu zzg();

    @Override // com.google.android.libraries.places.internal.zzbob
    protected final zzbsh zzh() {
        return this.zzd;
    }

    public final boolean zzi() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzbwb
    public final void zzj(zzcab zzcabVar, boolean z10, boolean z11, int i10) {
        boolean z12 = true;
        if (zzcabVar == null && !z10) {
            z12 = false;
        }
        j0.e(z12, "null frame before EOS");
        zzg().zzb(zzcabVar, z10, z11, i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzk() {
        if (zze().zzc()) {
            return;
        }
        zze().zzj();
        zzh().zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzl(zzbng zzbngVar) {
        j0.e(!zzbngVar.zzj(), "Should not cancel with OK status");
        this.zzg = true;
        zzg().zzc(zzbngVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbob, com.google.android.libraries.places.internal.zzbzs
    public final boolean zzm() {
        return zzp().zzv() && !this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzn(zzbsw zzbswVar) {
        zzbswVar.zzb("remote_addr", zzam().zza(zzbkc.zza));
    }

    protected final zzcaa zzo() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbob
    protected /* bridge */ /* synthetic */ zzboa zzp() {
        throw null;
    }
}