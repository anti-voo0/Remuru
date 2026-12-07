package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import java.io.InputStream;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbsc implements zzbpc {
    zzbsc() {
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("delegate", zze());
        return bVarC.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zza(zzbjr zzbjrVar) {
        zze().zza(zzbjrVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final zzbik zzam() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzb(int i10) {
        zze().zzb(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzc(int i10) {
        zze().zzc(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzd(zzbju zzbjuVar) {
        zze().zzd(zzbjuVar);
    }

    protected abstract zzbpc zze();

    @Override // com.google.android.libraries.places.internal.zzbpc
    public void zzf(zzbpe zzbpeVar) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzk() {
        zze().zzk();
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzl(zzbng zzbngVar) {
        zze().zzl(zzbngVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final boolean zzm() {
        return zze().zzm();
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzn(zzbsw zzbswVar) {
        zze().zzn(zzbswVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzr() {
        zze().zzr();
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzs(int i10) {
        zze().zzs(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzt(InputStream inputStream) {
        zze().zzt(inputStream);
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzu() {
        zze().zzu();
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzv(zzbjf zzbjfVar) {
        zze().zzv(zzbjfVar);
    }
}