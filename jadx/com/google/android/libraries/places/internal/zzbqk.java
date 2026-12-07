package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqk extends zzbis {
    private final zzbis zza;
    private volatile boolean zzb;
    private List zzc = new ArrayList();

    public zzbqk(zzbis zzbisVar) {
        this.zza = zzbisVar;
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

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zza(zzbma zzbmaVar) {
        if (this.zzb) {
            this.zza.zza(zzbmaVar);
        } else {
            zzg(new zzbqg(this, zzbmaVar));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzb(Object obj) {
        if (this.zzb) {
            this.zza.zzb(obj);
        } else {
            zzg(new zzbqh(this, obj));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzc(zzbng zzbngVar, zzbma zzbmaVar) {
        zzg(new zzbqi(this, zzbngVar, zzbmaVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzd() {
        if (this.zzb) {
            this.zza.zzd();
        } else {
            zzg(new zzbqj(this));
        }
    }

    final void zze() {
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

    final /* synthetic */ zzbis zzf() {
        return this.zza;
    }
}