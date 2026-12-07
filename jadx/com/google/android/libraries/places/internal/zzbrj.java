package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbrj implements zzbpe {
    private final zzbpe zza;
    private volatile boolean zzb;
    private List zzc = new ArrayList();

    public zzbrj(zzbpe zzbpeVar) {
        this.zza = zzbpeVar;
    }

    private final void zzg(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.zzb) {
                    runnable.run();
                } else {
                    this.zzc.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbpe
    public final void zza(zzbma zzbmaVar) {
        zzg(new zzbrh(this, zzbmaVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbzu
    public final void zzb(zzbzt zzbztVar) {
        if (this.zzb) {
            this.zza.zzb(zzbztVar);
        } else {
            zzg(new zzbrf(this, zzbztVar));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbpe
    public final void zzc(zzbng zzbngVar, zzbpd zzbpdVar, zzbma zzbmaVar) {
        zzg(new zzbri(this, zzbngVar, zzbpdVar, zzbmaVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbzu
    public final void zzd() {
        if (this.zzb) {
            this.zza.zzd();
        } else {
            zzg(new zzbrg(this));
        }
    }

    public final void zze() {
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                try {
                    if (this.zzc.isEmpty()) {
                        this.zzc = null;
                        this.zzb = true;
                        return;
                    } else {
                        list = this.zzc;
                        this.zzc = arrayList;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            list.clear();
            arrayList = list;
        }
    }

    final /* synthetic */ zzbpe zzf() {
        return this.zza;
    }
}