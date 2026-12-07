package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import com.google.common.collect.k6;
import com.google.common.collect.w7;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzati extends zzbka {
    private final k6 zza;
    private final LinkedHashMap zzb;
    private final Queue zzc;
    private final LinkedHashMap zzd;
    private final Set zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private zzbma zzi;
    private zzbng zzj;
    private zzbma zzk;

    zzati(zzbis zzbisVar, k6 k6Var, Set set, Executor executor) {
        super(zzbisVar);
        this.zzb = new LinkedHashMap();
        this.zzc = new ArrayDeque();
        this.zzd = new LinkedHashMap();
        this.zza = k6Var;
        this.zzf = k6Var.size();
        this.zze = set;
    }

    private final boolean zzf() {
        return !this.zzb.isEmpty();
    }

    private final void zzg() {
        if (this.zzg) {
            Queue<zzath> queue = this.zzc;
            for (zzath zzathVar : queue) {
                Iterator it = w7.B(this.zza.subList(0, zzathVar.zzd())).iterator();
                while (it.hasNext()) {
                    Iterator it2 = w7.B((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        if (this.zze.contains((zzasi) it2.next())) {
                            j0.F(zzathVar.zzc(), "Response message cannot be null");
                        }
                    }
                    if (!zzathVar.zza()) {
                        return;
                    } else {
                        zzathVar.zze(zzathVar.zzd() - 1);
                    }
                }
            }
            while (!queue.isEmpty() && ((zzath) queue.peek()).zzb()) {
                zze().zzb(((zzath) queue.poll()).zzc());
            }
            zzh();
        }
    }

    private final void zzh() {
        if (!zzf() && this.zzc.isEmpty() && this.zzh) {
            Iterator it = w7.B(this.zza).iterator();
            while (it.hasNext()) {
                for (zzasi zzasiVar : w7.B((List) it.next())) {
                    zzbng zzbngVar = this.zzj;
                    zzbma zzbmaVar = this.zzk;
                    zzbngVar.getClass();
                    zzbmaVar.getClass();
                    this.zze.contains(zzasiVar);
                }
            }
            if (this.zzd.isEmpty()) {
                zze().zzc(this.zzj, this.zzk);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zza(zzbma zzbmaVar) {
        this.zzi = zzbmaVar;
        zzbmaVar.getClass();
        Iterator it = w7.B(this.zza.subList(0, this.zzf)).iterator();
        while (it.hasNext()) {
            this.zzf--;
            Iterator it2 = w7.B((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.zze.contains((zzasi) it2.next());
            }
            if (zzf()) {
                return;
            }
        }
        zze().zza(this.zzi);
        this.zzg = true;
        zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzb(Object obj) {
        this.zzc.add(new zzath(this, obj, this.zza.size()));
        zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzc(zzbng zzbngVar, zzbma zzbmaVar) {
        this.zzj = zzbngVar;
        this.zzk = zzbmaVar;
        this.zzh = true;
        zzh();
    }
}