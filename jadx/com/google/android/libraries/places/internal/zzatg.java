package com.google.android.libraries.places.internal;

import com.google.common.collect.k6;
import com.google.common.collect.y9;
import com.google.common.util.concurrent.a2;
import com.google.common.util.concurrent.t1;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzatg extends zzbit {
    private final zzbip zza;
    private final zzbmf zzb;
    private final k6 zzc;
    private final Executor zzd;
    private final zzbio zzj;
    private int zzk;
    private zzatf zzl;
    private int zzn;
    private zzbis zzo;
    private zzbma zzp;
    private final zzate zzr;
    private zzbit zzt;
    private final Set zze = y9.z();
    private final LinkedHashMap zzf = new LinkedHashMap();
    private final Set zzg = y9.z();
    private boolean zzq = false;
    private boolean zzs = false;
    private final Deque zzh = new ArrayDeque();
    private final Queue zzm = new ArrayDeque();
    private final Queue zzi = new ArrayDeque();

    zzatg(zzbip zzbipVar, zzbmf zzbmfVar, zzbio zzbioVar, int i10, k6 k6Var) {
        this.zza = zzbipVar;
        this.zzb = zzbmfVar;
        this.zzj = zzbioVar;
        this.zzc = k6Var;
        this.zzl = zzatf.zzb(k6Var.size());
        Executor executorZzj = zzbioVar.zzj();
        zzate zzateVar = new zzate(executorZzj == null ? a2.c() : executorZzj);
        this.zzr = zzateVar;
        final Executor executorM = a2.m(zzateVar);
        this.zzd = new Executor() { // from class: com.google.android.libraries.places.internal.zzasx
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(final Runnable runnable) {
                final zzatg zzatgVar = this.zza;
                executorM.execute(new Runnable() { // from class: com.google.android.libraries.places.internal.zzasn
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzatgVar.zzp(runnable);
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzA, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void zzl(final zzash zzashVar, final zzatd zzatdVar) {
        Iterator it = zzatdVar.zzd().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!((t1) entry.getValue()).isDone()) {
                break;
            }
            it.remove();
            zzasi zzasiVar = (zzasi) entry.getKey();
            zzato zzatoVarZza = zzato.zza();
            if (zzatoVarZza.zzc().equals(zzatm.CONTINUE_AFTER)) {
                t1 t1VarZzd = zzatoVarZza.zzd();
                zzatdVar.zzd().put(zzasiVar, t1VarZzd);
                t1VarZzd.addListener(zzry.zza(new Runnable() { // from class: com.google.android.libraries.places.internal.zzast
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzl(zzashVar, zzatdVar);
                    }
                }), this.zzd);
            }
            zzx(zzatoVarZza);
        }
        if (zzatdVar.zzd().isEmpty()) {
            zzB();
            zzC();
        }
    }

    private final void zzB() {
        while (true) {
            Deque deque = this.zzh;
            if (deque.isEmpty() || !((zzatd) deque.peek()).zza()) {
                return;
            }
            Object objZzc = ((zzatd) deque.poll()).zzc();
            if (this.zzl.zzg() == 4) {
                this.zzt.zzb(objZzc);
            } else {
                this.zzi.add(objZzc);
            }
        }
    }

    private final void zzC() {
        if (this.zzq) {
            zzatd zzatdVar = (zzatd) this.zzh.peekLast();
            int iZzg = this.zzl.zzg() - 1;
            if (iZzg != 1) {
                if (iZzg == 3 && zzatdVar == null) {
                    this.zzt.zzd();
                    return;
                }
                return;
            }
            if (zzatdVar == null || zzatdVar.zzb()) {
                zzw();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
    public final void zzf(zzbma zzbmaVar) {
        final zzasg zzasgVarZza = zzasg.zza(this.zzb, this.zzj, zzbmaVar, this.zza.zzb());
        k6 k6Var = (k6) this.zzc.get(this.zzl.zze());
        int size = k6Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            zzasi zzasiVar = (zzasi) k6Var.get(i10);
            zzato zzatoVarZza = zzasiVar.zza(zzv(zzasgVarZza));
            if (zzatoVarZza.zzc().equals(zzatm.CONTINUE_AFTER)) {
                t1 t1VarZzd = zzatoVarZza.zzd();
                this.zzf.put(zzasiVar, t1VarZzd);
                t1VarZzd.addListener(zzry.zza(new Runnable() { // from class: com.google.android.libraries.places.internal.zzaso
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzg(zzasgVarZza);
                    }
                }), this.zzd);
            }
            zzx(zzatoVarZza);
            this.zzg.add(zzasiVar);
        }
        if (this.zzf.isEmpty()) {
            zzw();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void zzh(final zzasg zzasgVar) {
        LinkedHashMap linkedHashMap = this.zzf;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!((t1) entry.getValue()).isDone()) {
                break;
            }
            it.remove();
            zzasi zzasiVar = (zzasi) entry.getKey();
            zzato zzatoVarZzb = zzasiVar.zzb(zzv(zzasgVar));
            if (zzatoVarZzb.zzc().equals(zzatm.CONTINUE_AFTER)) {
                t1 t1VarZzd = zzatoVarZzb.zzd();
                linkedHashMap.put(zzasiVar, t1VarZzd);
                t1VarZzd.addListener(zzry.zza(new Runnable() { // from class: com.google.android.libraries.places.internal.zzasp
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzh(zzasgVar);
                    }
                }), this.zzd);
            }
            zzx(zzatoVarZzb);
        }
        if (!linkedHashMap.isEmpty() || this.zzs) {
            return;
        }
        zzw();
    }

    private final zzasg zzv(zzasg zzasgVar) {
        zzbio zzbioVar = this.zzj;
        if (zzbioVar == zzasgVar.zzc()) {
            return zzasgVar;
        }
        return zzasg.zza(this.zzb, zzbioVar, zzasgVar.zzb(), zzasgVar.zzd());
    }

    private final void zzw() {
        zzatf zzatfVarZzc = this.zzl.zzc();
        this.zzl = zzatfVarZzc;
        int iZzg = zzatfVarZzc.zzg() - 1;
        if (iZzg == 0) {
            zzf(this.zzp);
            return;
        }
        if (iZzg != 2) {
            zzy();
            return;
        }
        zzbit zzbitVarZza = this.zza.zza(this.zzb, this.zzj);
        this.zzt = zzbitVarZza;
        zzbitVarZza.zza(this.zzo, this.zzp);
        int i10 = this.zzk;
        if (i10 > 0) {
            this.zzt.zzc(i10);
        }
        Iterator it = this.zzi.iterator();
        while (it.hasNext()) {
            this.zzt.zzb(it.next());
        }
        if (this.zzq && this.zzh.isEmpty()) {
            this.zzt.zzd();
        }
        zzw();
    }

    private final boolean zzx(zzato zzatoVar) {
        int iOrdinal = zzatoVar.zzc().ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            throw null;
        }
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new IllegalStateException("Unrecognized outcome type: ".concat(String.valueOf(zzatoVar.zzc())));
            }
            this.zzl.zza();
            return false;
        }
        final t1 t1VarZzd = zzatoVar.zzd();
        this.zze.add(t1VarZzd);
        t1VarZzd.addListener(zzry.zza(new Runnable() { // from class: com.google.android.libraries.places.internal.zzasq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzi(t1VarZzd);
            }
        }), this.zzd);
        return false;
    }

    private final void zzy() {
        int iZzg = this.zzl.zzg() - 1;
        if (iZzg == 1) {
            for (zzatd zzatdVar : this.zzh) {
                if (zzatdVar.zze() <= this.zzl.zzf()) {
                    zzz(zzatdVar, zzatdVar.zze(), this.zzl.zzf() + 1);
                }
            }
            return;
        }
        if (iZzg != 3) {
            return;
        }
        for (zzatd zzatdVar2 : this.zzh) {
            zzz(zzatdVar2, zzatdVar2.zze(), this.zzl.zzd());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzz(final zzatd zzatdVar, int i10, int i11) {
        final zzash zzashVarZza = zzash.zza(zzatdVar.zzc());
        while (i10 < i11) {
            k6 k6Var = (k6) this.zzc.get(i10);
            int size = k6Var.size();
            for (int i12 = 0; i12 < size; i12++) {
                zzasi zzasiVar = (zzasi) k6Var.get(i12);
                zzato zzatoVarZza = zzato.zza();
                if (zzatoVarZza.zzc().equals(zzatm.CONTINUE_AFTER)) {
                    t1 t1VarZzd = zzatoVarZza.zzd();
                    zzatdVar.zzd().put(zzasiVar, t1VarZzd);
                    t1VarZzd.addListener(zzry.zza(new Runnable() { // from class: com.google.android.libraries.places.internal.zzass
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zzk(zzashVarZza, zzatdVar);
                        }
                    }), this.zzd);
                }
                zzx(zzatoVarZza);
            }
            i10++;
        }
        zzatdVar.zzf(i11);
        if (zzatdVar.zzd().isEmpty()) {
            zzB();
            zzC();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zza(zzbis zzbisVar, final zzbma zzbmaVar) {
        k6 k6Var = this.zzc;
        Set set = this.zzg;
        Executor executor = this.zzd;
        this.zzo = new zzatc(this, new zzatt(new zzati(zzbisVar, k6Var, set, executor)));
        this.zzp = zzbmaVar;
        executor.execute(zzry.zza(new Runnable() { // from class: com.google.android.libraries.places.internal.zzasm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzf(zzbmaVar);
            }
        }));
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzb(final Object obj) {
        this.zzd.execute(zzry.zza(new Runnable() { // from class: com.google.android.libraries.places.internal.zzasr
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzj(obj);
            }
        }));
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzc(final int i10) {
        synchronized (this.zzm) {
            this.zzn += i10;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        Queue queue = this.zzm;
        synchronized (queue) {
            try {
                if (!queue.isEmpty()) {
                    int i11 = this.zzn;
                    for (int i12 = 0; i12 < i11; i12++) {
                        Object objPoll = queue.poll();
                        if (objPoll != null) {
                            arrayDeque.add(objPoll);
                            this.zzn--;
                        }
                    }
                    boolean zIsEmpty = queue.isEmpty();
                    Iterator it = arrayDeque.iterator();
                    while (it.hasNext()) {
                        this.zzo.zzb(it.next());
                    }
                    if (zIsEmpty) {
                        this.zzo.zzc(zzbng.zza, null);
                    }
                }
            } finally {
            }
        }
        this.zzd.execute(zzry.zza(new Runnable() { // from class: com.google.android.libraries.places.internal.zzasu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzm(i10);
            }
        }));
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzd() {
        this.zzd.execute(zzry.zza(new Runnable() { // from class: com.google.android.libraries.places.internal.zzasv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzn();
            }
        }));
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zze(@h final String str, @h final Throwable th) {
        this.zzd.execute(zzry.zza(new Runnable() { // from class: com.google.android.libraries.places.internal.zzasw
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzo(str, th);
            }
        }));
    }

    final /* synthetic */ void zzi(t1 t1Var) {
        this.zze.remove(t1Var);
    }

    final /* synthetic */ void zzj(Object obj) {
        this.zzh.add(new zzatd(this, obj, null));
        zzy();
    }

    final /* synthetic */ void zzm(int i10) {
        if (this.zzs) {
            return;
        }
        if (this.zzl.zzg() == 4) {
            this.zzt.zzc(i10);
        } else {
            this.zzk += i10;
        }
    }

    final /* synthetic */ void zzn() {
        if (this.zzs) {
            return;
        }
        this.zzq = true;
        zzC();
    }

    final /* synthetic */ void zzo(String str, Throwable th) {
        Iterator it = this.zze.iterator();
        while (it.hasNext()) {
            ((t1) it.next()).cancel(true);
        }
        zzbit zzbitVar = this.zzt;
        if (zzbitVar != null) {
            zzbitVar.zze(str, th);
        }
    }

    final /* synthetic */ void zzp(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            this.zzs = true;
            zzbis zzbisVar = this.zzo;
            if (zzbisVar != null) {
                zzbisVar.zzc(zzbng.zzb(th), new zzbma());
                if (this.zzt == null || this.zzl.zzg() != 4) {
                    return;
                }
                this.zzt.zze(null, th);
            }
        }
    }

    final /* synthetic */ Executor zzq() {
        return this.zzd;
    }

    final /* synthetic */ zzatf zzr() {
        return this.zzl;
    }

    final /* synthetic */ zzate zzs() {
        return this.zzr;
    }
}