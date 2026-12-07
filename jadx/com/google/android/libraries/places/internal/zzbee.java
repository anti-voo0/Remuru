package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzbee {
    protected volatile zzbet zza;
    private volatile zzbch zzb;
    private volatile boolean zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbee)) {
            return false;
        }
        zzbee zzbeeVar = (zzbee) obj;
        zzbet zzbetVar = this.zza;
        zzbet zzbetVar2 = zzbeeVar.zza;
        if (zzbetVar == null && zzbetVar2 == null) {
            return zzc().equals(zzbeeVar.zzc());
        }
        if (zzbetVar != null && zzbetVar2 != null) {
            return zzbetVar.equals(zzbetVar2);
        }
        if (zzbetVar != null) {
            zzbeeVar.zzd(zzbetVar.zzbL());
            return zzbetVar.equals(zzbeeVar.zza);
        }
        zzd(zzbetVar2.zzbL());
        return this.zza.equals(zzbetVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final zzbet zza(zzbet zzbetVar) {
        zzbet zzbetVar2 = this.zza;
        this.zzb = null;
        this.zza = zzbetVar;
        return zzbetVar2;
    }

    public final int zzb() {
        if (this.zzb != null) {
            return ((zzbcg) this.zzb).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzbv();
        }
        return 0;
    }

    public final zzbch zzc() {
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    return this.zzb;
                }
                if (this.zza == null) {
                    this.zzb = zzbch.zzb;
                } else {
                    this.zzb = this.zza.zzbi();
                }
                return this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void zzd(zzbet zzbetVar) {
        if (this.zza != null) {
            return;
        }
        synchronized (this) {
            if (this.zza != null) {
                return;
            }
            try {
                this.zza = zzbetVar;
                this.zzb = zzbch.zzb;
            } catch (zzbdz unused) {
                this.zzc = true;
                this.zza = zzbetVar;
                this.zzb = zzbch.zzb;
            }
        }
    }
}