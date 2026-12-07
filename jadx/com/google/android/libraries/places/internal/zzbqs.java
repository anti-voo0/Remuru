package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import tb.g;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqs implements zzbvu {
    private final Executor zzc;
    private final zzbno zzd;
    private Runnable zze;
    private Runnable zzf;
    private Runnable zzg;
    private zzbvt zzh;
    private final zzbkq zza = zzbkq.zza(zzbqs.class, null);
    private final Object zzb = new Object();

    @g
    private Collection zzi = new LinkedHashSet();
    private volatile zzbqr zzj = new zzbqr(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);

    /* JADX WARN: Multi-variable type inference failed */
    zzbqs(Executor executor, zzbno zzbnoVar) {
        this.zzc = executor;
        this.zzd = zzbnoVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbvu
    public final Runnable zzao(zzbvt zzbvtVar) {
        this.zzh = zzbvtVar;
        this.zze = new zzbqm(this, zzbvtVar);
        this.zzf = new zzbqn(this, zzbvtVar);
        this.zzg = new zzbqo(this, zzbvtVar);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        r4 = new com.google.android.libraries.places.internal.zzbqq(r3, r0, r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r0.zza().zzk() == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r5 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        if (r5.zzh() == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        r4.zzj(r5.zzf());
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        r3.zzi.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        r5 = r3.zzi.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
    
        r3.zzd.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008f, code lost:
    
        return r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.google.android.libraries.places.internal.zzbpc] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.google.android.libraries.places.internal.zzbrz] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.libraries.places.internal.zzbpc] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.google.android.libraries.places.internal.zzbqq, java.lang.Object] */
    @Override // com.google.android.libraries.places.internal.zzbpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzbpc zzb(zzbmf zzbmfVar, zzbma zzbmaVar, zzbio zzbioVar, zzbja[] zzbjaVarArr) {
        ?? zzbrzVar;
        zzble zzbleVarZza;
        zzbqr zzbqrVar;
        int size;
        try {
            zzbxb zzbxbVar = new zzbxb(zzbmfVar, zzbmaVar, zzbioVar, new zzbwh(zzbjaVarArr));
            zzbqr zzbqrVar2 = this.zzj;
            while (true) {
                zzbng zzbngVar = zzbqrVar2.zzb;
                if (zzbngVar != null) {
                    zzbrzVar = new zzbrz(zzbngVar, zzbpd.PROCESSED, zzbjaVarArr);
                    break;
                }
                zzblj zzbljVar = zzbqrVar2.zza;
                byte[] bArr = null;
                if (zzbljVar != null) {
                    zzbleVarZza = zzbljVar.zza(zzbxbVar);
                    zzbio zzbioVarZza = zzbxbVar.zza();
                    zzbpf zzbpfVarZze = zzbsq.zze(zzbleVarZza, zzbioVarZza.zzk());
                    if (zzbpfVarZze != null) {
                        zzbrzVar = zzbpfVarZze.zzb(zzbxbVar.zzc(), zzbxbVar.zzb(), zzbioVarZza, zzbjaVarArr);
                        break;
                    }
                } else {
                    zzbleVarZza = null;
                }
                Object obj = this.zzb;
                synchronized (obj) {
                    try {
                        zzbqrVar = this.zzj;
                        if (zzbqrVar2 == zzbqrVar) {
                            break;
                        }
                    } finally {
                    }
                }
                if (size == 1) {
                    this.zzd.zzb(this.zze);
                }
                for (zzbja zzbjaVar : zzbjaVarArr) {
                }
                zzbqrVar2 = zzbqrVar;
            }
        } catch (Throwable th) {
            this.zzd.zza();
            throw th;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbkv
    public final zzbkq zzc() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbvu
    public final void zzd(zzbng zzbngVar) {
        Runnable runnable;
        synchronized (this.zzb) {
            try {
                if (this.zzj.zzb != null) {
                    return;
                }
                this.zzj = this.zzj.zzb(zzbngVar);
                zzbno zzbnoVar = this.zzd;
                zzbnoVar.zzb(new zzbqp(this, zzbngVar));
                if (!zzf() && (runnable = this.zzg) != null) {
                    zzbnoVar.zzb(runnable);
                    this.zzg = null;
                }
                this.zzd.zza();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbvu
    public final void zze(zzbng zzbngVar) {
        Collection<zzbqq> collection;
        Runnable runnable;
        zzd(zzbngVar);
        synchronized (this.zzb) {
            try {
                collection = this.zzi;
                runnable = this.zzg;
                this.zzg = null;
                if (!collection.isEmpty()) {
                    this.zzi = Collections.EMPTY_LIST;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (runnable != null) {
            for (zzbqq zzbqqVar : collection) {
                Runnable runnableZzo = zzbqqVar.zzo(new zzbrz(zzbngVar, zzbpd.REFUSED, zzbqqVar.zzi()));
                if (runnableZzo != null) {
                    ((zzbra) runnableZzo).zza.zzp();
                }
            }
            zzbno zzbnoVar = this.zzd;
            zzbnoVar.zzb(runnable);
            zzbnoVar.zza();
        }
    }

    public final boolean zzf() {
        boolean z10;
        synchronized (this.zzb) {
            z10 = !this.zzi.isEmpty();
        }
        return z10;
    }

    final void zzg(@h zzblj zzbljVar) {
        Runnable runnable;
        synchronized (this.zzb) {
            this.zzj = this.zzj.zza(zzbljVar);
            if (zzbljVar != null && zzf()) {
                ArrayList arrayList = new ArrayList(this.zzi);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    zzbqq zzbqqVar = (zzbqq) arrayList.get(i11);
                    zzble zzbleVarZza = zzbljVar.zza(zzbqqVar.zzh());
                    zzbio zzbioVarZza = zzbqqVar.zzh().zza();
                    if (zzbioVarZza.zzk() && zzbleVarZza.zzh()) {
                        zzbqqVar.zzj(zzbleVarZza.zzf());
                    }
                    zzbpf zzbpfVarZze = zzbsq.zze(zzbleVarZza, zzbioVarZza.zzk());
                    if (zzbpfVarZze != null) {
                        Executor executorZzj = this.zzc;
                        if (zzbioVarZza.zzj() != null) {
                            executorZzj = zzbioVarZza.zzj();
                        }
                        Runnable runnableZzg = zzbqqVar.zzg(zzbpfVarZze, null);
                        if (runnableZzg != null) {
                            executorZzj.execute(runnableZzg);
                        }
                        arrayList2.add(zzbqqVar);
                    }
                }
                synchronized (this.zzb) {
                    try {
                        if (zzf()) {
                            int size2 = arrayList2.size();
                            while (i10 < size2) {
                                Object obj = arrayList2.get(i10);
                                i10++;
                                this.zzi.remove((zzbqq) obj);
                            }
                            if (this.zzi.isEmpty()) {
                                this.zzi = new LinkedHashSet();
                            }
                            if (!zzf()) {
                                zzbno zzbnoVar = this.zzd;
                                zzbnoVar.zzb(this.zzf);
                                if (this.zzj.zzb != null && (runnable = this.zzg) != null) {
                                    zzbnoVar.zzb(runnable);
                                    this.zzg = null;
                                }
                            }
                            this.zzd.zza();
                        }
                    } finally {
                    }
                }
            }
        }
    }

    final /* synthetic */ Object zzh() {
        return this.zzb;
    }

    final /* synthetic */ zzbno zzi() {
        return this.zzd;
    }

    final /* synthetic */ Runnable zzj() {
        return this.zzf;
    }

    final /* synthetic */ Runnable zzk() {
        return this.zzg;
    }

    final /* synthetic */ void zzl(Runnable runnable) {
        this.zzg = null;
    }

    final /* synthetic */ zzbvt zzm() {
        return this.zzh;
    }

    final /* synthetic */ Collection zzn() {
        return this.zzi;
    }

    final /* synthetic */ zzbqr zzo() {
        return this.zzj;
    }
}