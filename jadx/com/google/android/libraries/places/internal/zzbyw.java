package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.j0;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbyw implements zzbpc {
    private static final Random zzD;
    private static final boolean zzE;
    private static final zzbng zza;

    @e
    static final zzblw zze;

    @e
    static final zzblw zzf;
    private long zzA;
    private zzbng zzB;
    private boolean zzC;
    private final zzbmf zzb;
    private final Executor zzc;
    private final ScheduledExecutorService zzg;
    private final zzbma zzh;

    @h
    private final zzbyx zzi;

    @h
    private final zzbsr zzj;
    private final boolean zzk;
    private final zzbyf zzm;
    private final long zzn;
    private final long zzo;

    @h
    private final zzbyv zzp;
    private zzbyj zzv;
    private long zzw;
    private zzbpe zzx;
    private zzbyg zzy;
    private zzbyg zzz;
    private final Executor zzd = new zzbno(new zzbxn(this));
    private final Object zzl = new Object();
    private final zzbsw zzq = new zzbsw();
    private volatile zzbyl zzr = new zzbyl(new ArrayList(8), Collections.EMPTY_LIST, null, null, false, false, false, 0);
    private final AtomicBoolean zzs = new AtomicBoolean();
    private final AtomicInteger zzt = new AtomicInteger();
    private final AtomicInteger zzu = new AtomicInteger();

    static {
        zzblv zzblvVar = zzbma.zza;
        zze = zzblw.zzc("grpc-previous-rpc-attempts", zzblvVar);
        zzf = zzblw.zzc("grpc-retry-pushback-ms", zzblvVar);
        zza = zzbng.zzb.zze("Stream thrown away because RetriableStream committed");
        zzD = new Random();
        zzE = zzbsq.zzj("GRPC_EXPERIMENTAL_XDS_RLS_LB", true);
    }

    zzbyw(zzbmf zzbmfVar, zzbma zzbmaVar, zzbyf zzbyfVar, long j10, long j11, Executor executor, ScheduledExecutorService scheduledExecutorService, @h zzbyx zzbyxVar, @h zzbsr zzbsrVar, @h zzbyv zzbyvVar) {
        this.zzb = zzbmfVar;
        this.zzm = zzbyfVar;
        this.zzn = j10;
        this.zzo = j11;
        this.zzc = executor;
        this.zzg = scheduledExecutorService;
        this.zzh = zzbmaVar;
        this.zzi = zzbyxVar;
        if (zzbyxVar != null) {
            this.zzA = zzbyxVar.zzb;
        }
        this.zzj = zzbsrVar;
        j0.e(zzbyxVar == null || zzbsrVar == null, "Should not provide both retryPolicy and hedgingPolicy");
        this.zzk = zzbsrVar != null;
        this.zzp = zzbyvVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @h
    /* JADX INFO: renamed from: zzaf, reason: merged with bridge method [inline-methods] */
    public final Runnable zzo(zzbyu zzbyuVar) {
        List list;
        Collection collectionSingleton;
        boolean z10;
        Future future;
        Future future2;
        synchronized (this.zzl) {
            try {
                if (this.zzr.zzf != null) {
                    return null;
                }
                Collection collection = this.zzr.zzc;
                zzbyl zzbylVar = this.zzr;
                j0.h0(zzbylVar.zzf == null, "Already committed");
                List list2 = zzbylVar.zzb;
                if (zzbylVar.zzc.contains(zzbyuVar)) {
                    list = null;
                    collectionSingleton = Collections.singleton(zzbyuVar);
                    z10 = true;
                } else {
                    list = list2;
                    collectionSingleton = Collections.EMPTY_LIST;
                    z10 = false;
                }
                this.zzr = new zzbyl(list, collectionSingleton, zzbylVar.zzd, zzbyuVar, zzbylVar.zzg, z10, zzbylVar.zzh, zzbylVar.zze);
                this.zzm.zza(-this.zzw);
                zzbyg zzbygVar = this.zzy;
                boolean z11 = zzbygVar != null ? zzbygVar.zzc : false;
                if (zzbygVar != null) {
                    Future futureZzb = zzbygVar.zzb();
                    this.zzy = null;
                    future = futureZzb;
                } else {
                    future = null;
                }
                zzbyg zzbygVar2 = this.zzz;
                if (zzbygVar2 != null) {
                    Future futureZzb2 = zzbygVar2.zzb();
                    this.zzz = null;
                    future2 = futureZzb2;
                } else {
                    future2 = null;
                }
                return new zzbxp(this, collection, zzbyuVar, future, z11, future2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @h
    /* JADX INFO: renamed from: zzag, reason: merged with bridge method [inline-methods] */
    public final zzbyu zzq(int i10, boolean z10) {
        AtomicInteger atomicInteger;
        int i11;
        do {
            atomicInteger = this.zzu;
            i11 = atomicInteger.get();
            if (i11 < 0) {
                return null;
            }
        } while (!atomicInteger.compareAndSet(i11, i11 + 1));
        zzbyu zzbyuVar = new zzbyu(i10);
        zzbya zzbyaVar = new zzbya(this, new zzbye(this, zzbyuVar));
        zzbma zzbmaVar = this.zzh;
        zzbma zzbmaVar2 = new zzbma();
        zzbmaVar2.zzf(zzbmaVar);
        if (i10 > 0) {
            zzbmaVar2.zzc(zze, String.valueOf(i10));
        }
        zzbyuVar.zza = zzh(zzbmaVar2, zzbyaVar, i10, z10);
        return zzbyuVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0037, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0039, code lost:
    
        r10 = (com.google.android.libraries.places.internal.zzbno) r9.zzd;
        r10.zzb(r1);
        r10.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0044, code lost:
    
        if (r4 != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
    
        r10.zza.zzf(new com.google.android.libraries.places.internal.zzbyt(r9, r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        r0 = r10.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r9.zzr.zzf != r10) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
    
        r10 = r9.zzB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        r10 = com.google.android.libraries.places.internal.zzbyw.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        r0.zzl(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0060, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        r2 = r3.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        if (r5 >= r2) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        r7 = (com.google.android.libraries.places.internal.zzbyd) r3.get(r5);
        r7.zza(r10);
        r4 = r4 | (r7 instanceof com.google.android.libraries.places.internal.zzbyk);
        r7 = r9.zzr;
        r8 = r7.zzf;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009f, code lost:
    
        if (r8 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a1, code lost:
    
        if (r8 != r10) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a3, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a7, code lost:
    
        if (r7.zzg == false) goto L62;
     */
    /* JADX INFO: renamed from: zzah, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzx(zzbyu zzbyuVar) {
        int iMin;
        zzbyb zzbybVar = null;
        int i10 = 0;
        boolean z10 = false;
        ArrayList arrayList = null;
        while (true) {
            synchronized (this.zzl) {
                try {
                    zzbyl zzbylVar = this.zzr;
                    zzbyu zzbyuVar2 = zzbylVar.zzf;
                    if (zzbyuVar2 == null || zzbyuVar2 == zzbyuVar) {
                        if (!zzbylVar.zzg) {
                            List list = zzbylVar.zzb;
                            if (i10 == list.size()) {
                                this.zzr = zzbylVar.zza(zzbyuVar);
                                if (!zzm()) {
                                    return;
                                } else {
                                    zzbybVar = new zzbyb(this);
                                }
                            } else {
                                if (zzbyuVar.zzb) {
                                    return;
                                }
                                iMin = Math.min(i10 + 128, list.size());
                                if (arrayList == null) {
                                    arrayList = new ArrayList(list.subList(i10, iMin));
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(list.subList(i10, iMin));
                                }
                            }
                        }
                    }
                } finally {
                }
            }
            i10 = iMin;
        }
    }

    private final void zzai(zzbyd zzbydVar) {
        Collection collection;
        synchronized (this.zzl) {
            try {
                if (!this.zzr.zza) {
                    this.zzr.zzb.add(zzbydVar);
                }
                collection = this.zzr.zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zzbydVar.zza((zzbyu) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzaj, reason: merged with bridge method [inline-methods] */
    public final boolean zzz(zzbyl zzbylVar) {
        return zzbylVar.zzf == null && zzbylVar.zze < this.zzj.zza && !zzbylVar.zzh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzak, reason: merged with bridge method [inline-methods] */
    public final void zzA() {
        Future future;
        synchronized (this.zzl) {
            try {
                zzbyg zzbygVar = this.zzz;
                future = null;
                if (zzbygVar != null) {
                    Future futureZzb = zzbygVar.zzb();
                    this.zzz = null;
                    future = futureZzb;
                }
                this.zzr = this.zzr.zzb();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzal, reason: merged with bridge method [inline-methods] */
    public final void zzB(zzbng zzbngVar, zzbpd zzbpdVar, zzbma zzbmaVar) {
        this.zzv = new zzbyj(zzbngVar, zzbpdVar, zzbmaVar);
        if (this.zzu.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            zzbno zzbnoVar = (zzbno) this.zzd;
            zzbnoVar.zzb(new zzbyc(this, zzbngVar, zzbpdVar, zzbmaVar));
            zzbnoVar.zza();
        }
    }

    public static long zzj(long j10) {
        return (long) (j10 * (zzE ? (zzD.nextDouble() * 0.8d) + 0.4d : zzD.nextDouble()));
    }

    final /* synthetic */ zzbmf zzD() {
        return this.zzb;
    }

    final /* synthetic */ Executor zzE() {
        return this.zzc;
    }

    final /* synthetic */ Executor zzF() {
        return this.zzd;
    }

    final /* synthetic */ ScheduledExecutorService zzG() {
        return this.zzg;
    }

    final /* synthetic */ zzbyx zzH() {
        return this.zzi;
    }

    final /* synthetic */ zzbsr zzI() {
        return this.zzj;
    }

    final /* synthetic */ boolean zzJ() {
        return this.zzk;
    }

    final /* synthetic */ Object zzK() {
        return this.zzl;
    }

    final /* synthetic */ zzbyf zzL() {
        return this.zzm;
    }

    final /* synthetic */ long zzM() {
        return this.zzn;
    }

    final /* synthetic */ long zzN() {
        return this.zzo;
    }

    final /* synthetic */ zzbyv zzO() {
        return this.zzp;
    }

    final /* synthetic */ zzbsw zzP() {
        return this.zzq;
    }

    final /* synthetic */ zzbyl zzQ() {
        return this.zzr;
    }

    final /* synthetic */ void zzR(zzbyl zzbylVar) {
        this.zzr = zzbylVar;
    }

    final /* synthetic */ AtomicBoolean zzS() {
        return this.zzs;
    }

    final /* synthetic */ AtomicInteger zzT() {
        return this.zzt;
    }

    final /* synthetic */ AtomicInteger zzU() {
        return this.zzu;
    }

    final /* synthetic */ zzbyj zzV() {
        return this.zzv;
    }

    final /* synthetic */ long zzW() {
        return this.zzw;
    }

    final /* synthetic */ void zzX(long j10) {
        this.zzw = j10;
    }

    final /* synthetic */ zzbpe zzY() {
        return this.zzx;
    }

    final /* synthetic */ void zzZ(zzbyg zzbygVar) {
        this.zzy = zzbygVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zza(zzbjr zzbjrVar) {
        zzai(new zzbxr(this, zzbjrVar));
    }

    final /* synthetic */ void zzaa(zzbyg zzbygVar) {
        this.zzz = zzbygVar;
    }

    final /* synthetic */ long zzab() {
        return this.zzA;
    }

    final /* synthetic */ void zzac(long j10) {
        this.zzA = j10;
    }

    final /* synthetic */ boolean zzad() {
        return this.zzC;
    }

    final /* synthetic */ void zzae(boolean z10) {
        this.zzC = true;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final zzbik zzam() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzb(int i10) {
        zzai(new zzbxw(this, i10));
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzc(int i10) {
        zzai(new zzbxv(this, i10));
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzd(zzbju zzbjuVar) {
        zzai(new zzbxs(this, zzbjuVar));
    }

    @h
    abstract zzbng zze();

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzf(zzbpe zzbpeVar) {
        zzbyg zzbygVar;
        zzbyv zzbyvVar;
        this.zzx = zzbpeVar;
        zzbng zzbngVarZze = zze();
        if (zzbngVarZze != null) {
            zzl(zzbngVarZze);
            return;
        }
        synchronized (this.zzl) {
            this.zzr.zzb.add(new zzbyk(this));
        }
        zzbyu zzbyuVarZzq = zzq(0, false);
        if (zzbyuVarZzq == null) {
            return;
        }
        if (this.zzk) {
            Object obj = this.zzl;
            synchronized (obj) {
                try {
                    this.zzr = this.zzr.zzc(zzbyuVarZzq);
                    zzbygVar = null;
                    if (zzz(this.zzr) && ((zzbyvVar = this.zzp) == null || zzbyvVar.zza())) {
                        zzbygVar = new zzbyg(obj);
                        this.zzz = zzbygVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (zzbygVar != null) {
                zzbygVar.zza(this.zzg.schedule(new zzbyi(this, zzbygVar), this.zzj.zzb, TimeUnit.NANOSECONDS));
            }
        }
        zzx(zzbyuVarZzq);
    }

    abstract void zzg();

    abstract zzbpc zzh(zzbma zzbmaVar, zzbix zzbixVar, int i10, boolean z10);

    final void zzi(Object obj) {
        zzbyl zzbylVar = this.zzr;
        if (zzbylVar.zza) {
            zzbylVar.zzf.zza.zzt(this.zzb.zze(obj));
        } else {
            zzai(new zzbxz(this, obj));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzk() {
        zzai(new zzbxu(this));
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzl(zzbng zzbngVar) {
        zzbyu zzbyuVar;
        zzbyu zzbyuVar2 = new zzbyu(0);
        zzbyuVar2.zza = new zzbwe();
        Runnable runnableZzo = zzo(zzbyuVar2);
        if (runnableZzo != null) {
            synchronized (this.zzl) {
                this.zzr = this.zzr.zza(zzbyuVar2);
            }
            runnableZzo.run();
            zzB(zzbngVar, zzbpd.PROCESSED, new zzbma());
            return;
        }
        synchronized (this.zzl) {
            try {
                if (this.zzr.zzc.contains(this.zzr.zzf)) {
                    zzbyuVar = this.zzr.zzf;
                } else {
                    this.zzB = zzbngVar;
                    zzbyuVar = null;
                }
                zzbyl zzbylVar = this.zzr;
                this.zzr = new zzbyl(zzbylVar.zzb, zzbylVar.zzc, zzbylVar.zzd, zzbylVar.zzf, true, zzbylVar.zza, zzbylVar.zzh, zzbylVar.zze);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzbyuVar != null) {
            zzbyuVar.zza.zzl(zzbngVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final boolean zzm() {
        Iterator it = this.zzr.zzc.iterator();
        while (it.hasNext()) {
            if (((zzbyu) it.next()).zza.zzm()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final void zzn(zzbsw zzbswVar) {
        zzbyl zzbylVar;
        synchronized (this.zzl) {
            zzbswVar.zzb("closed", this.zzq);
            zzbylVar = this.zzr;
        }
        zzbyu zzbyuVar = zzbylVar.zzf;
        if (zzbyuVar != null) {
            zzbsw zzbswVar2 = new zzbsw();
            zzbyuVar.zza.zzn(zzbswVar2);
            zzbswVar.zzb("committed", zzbswVar2);
            return;
        }
        zzbsw zzbswVar3 = new zzbsw();
        for (zzbyu zzbyuVar2 : zzbylVar.zzc) {
            zzbsw zzbswVar4 = new zzbsw();
            zzbyuVar2.zza.zzn(zzbswVar4);
            zzbswVar3.zza(zzbswVar4);
        }
        zzbswVar.zzb("open", zzbswVar3);
    }

    final /* synthetic */ void zzp(zzbyu zzbyuVar) {
        Runnable runnableZzo = zzo(zzbyuVar);
        if (runnableZzo != null) {
            this.zzc.execute(runnableZzo);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzr() {
        zzai(new zzbxx(this));
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzs(int i10) {
        zzbyl zzbylVar = this.zzr;
        if (zzbylVar.zza) {
            zzbylVar.zzf.zza.zzs(i10);
        } else {
            zzai(new zzbxy(this, i10));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzt(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzu() {
        zzbyl zzbylVar = this.zzr;
        if (zzbylVar.zza) {
            zzbylVar.zzf.zza.zzu();
        } else {
            zzai(new zzbxt(this));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbzs
    public final void zzv(zzbjf zzbjfVar) {
        zzai(new zzbxq(this, zzbjfVar));
    }

    final /* synthetic */ void zzy(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            zzA();
            return;
        }
        Object obj = this.zzl;
        synchronized (obj) {
            try {
                zzbyg zzbygVar = this.zzz;
                if (zzbygVar == null) {
                    return;
                }
                Future futureZzb = zzbygVar.zzb();
                zzbyg zzbygVar2 = new zzbyg(obj);
                this.zzz = zzbygVar2;
                if (futureZzb != null) {
                    futureZzb.cancel(false);
                }
                zzbygVar2.zza(this.zzg.schedule(new zzbyi(this, zzbygVar2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}