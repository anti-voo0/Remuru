package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyt implements zzbpe {
    final zzbyu zza;
    final /* synthetic */ zzbyw zzb;

    zzbyt(zzbyw zzbywVar, zzbyu zzbyuVar) {
        Objects.requireNonNull(zzbywVar);
        this.zzb = zzbywVar;
        this.zza = zzbyuVar;
    }

    @h
    private static final Integer zze(zzbma zzbmaVar) {
        String str = (String) zzbmaVar.zzb(zzbyw.zzf);
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbpe
    public final void zza(zzbma zzbmaVar) {
        AtomicInteger atomicInteger;
        int i10;
        int i11;
        zzbyu zzbyuVar = this.zza;
        int i12 = zzbyuVar.zzd;
        if (i12 > 0) {
            zzblw zzblwVar = zzbyw.zze;
            zzbmaVar.zzd(zzblwVar);
            zzbmaVar.zzc(zzblwVar, String.valueOf(i12));
        }
        zzbyw zzbywVar = this.zzb;
        zzbywVar.zzp(zzbyuVar);
        if (zzbywVar.zzQ().zzf == zzbyuVar) {
            if (zzbywVar.zzO() != null) {
                zzbyv zzbyvVarZzO = zzbywVar.zzO();
                do {
                    atomicInteger = zzbyvVarZzO.zzd;
                    i10 = atomicInteger.get();
                    i11 = zzbyvVarZzO.zza;
                    if (i10 == i11) {
                        break;
                    }
                } while (!atomicInteger.compareAndSet(i10, Math.min(zzbyvVarZzO.zzc + i10, i11)));
            }
            zzbno zzbnoVar = (zzbno) zzbywVar.zzF();
            zzbnoVar.zzb(new zzbym(this, zzbmaVar));
            zzbnoVar.zza();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbzu
    public final void zzb(zzbzt zzbztVar) {
        zzbyw zzbywVar = this.zzb;
        zzbyu zzbyuVar = zzbywVar.zzQ().zzf;
        j0.h0(zzbyuVar != null, "Headers should be received prior to messages.");
        if (zzbyuVar != this.zza) {
            zzbsq.zzg(zzbztVar);
            return;
        }
        zzbno zzbnoVar = (zzbno) zzbywVar.zzF();
        zzbnoVar.zzb(new zzbyr(this, zzbztVar));
        zzbnoVar.zza();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ae  */
    @Override // com.google.android.libraries.places.internal.zzbpe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzc(zzbng zzbngVar, zzbpd zzbpdVar, zzbma zzbmaVar) {
        boolean z10;
        zzbyg zzbygVar;
        zzbyw zzbywVar = this.zzb;
        synchronized (zzbywVar.zzK()) {
            try {
                zzbyl zzbylVarZzQ = zzbywVar.zzQ();
                zzbyu zzbyuVar = this.zza;
                zzbyuVar.zzb = true;
                Collection collection = zzbylVarZzQ.zzc;
                if (collection.contains(zzbyuVar)) {
                    ArrayList arrayList = new ArrayList(collection);
                    arrayList.remove(zzbyuVar);
                    zzbylVarZzQ = new zzbyl(zzbylVarZzQ.zzb, Collections.unmodifiableCollection(arrayList), zzbylVarZzQ.zzd, zzbylVarZzQ.zzf, zzbylVarZzQ.zzg, zzbylVarZzQ.zza, zzbylVarZzQ.zzh, zzbylVarZzQ.zze);
                }
                zzbywVar.zzR(zzbylVarZzQ);
                zzbywVar.zzP().zza(zzbngVar.zzg());
            } finally {
            }
        }
        zzbyw zzbywVar2 = this.zzb;
        if (zzbywVar2.zzU().decrementAndGet() == Integer.MIN_VALUE) {
            zzbno zzbnoVar = (zzbno) zzbywVar2.zzF();
            zzbnoVar.zzb(new zzbyp(this));
            zzbnoVar.zza();
            return;
        }
        zzbyu zzbyuVar2 = this.zza;
        if (zzbyuVar2.zzc) {
            zzbywVar2.zzp(zzbyuVar2);
            if (zzbywVar2.zzQ().zzf == zzbyuVar2) {
                zzbywVar2.zzB(zzbngVar, zzbpdVar, zzbmaVar);
                return;
            }
            return;
        }
        zzbpd zzbpdVar2 = zzbpd.MISCARRIED;
        if (zzbpdVar == zzbpdVar2 && zzbywVar2.zzT().incrementAndGet() > 1000) {
            zzbyw zzbywVar3 = this.zzb;
            zzbyu zzbyuVar3 = this.zza;
            zzbywVar3.zzp(zzbyuVar3);
            if (zzbywVar3.zzQ().zzf == zzbyuVar3) {
                zzbywVar3.zzB(zzbng.zzh.zze("Too many transparent retries. Might be a bug in gRPC").zzd(new zzbnj(zzbngVar, null)), zzbpdVar, zzbmaVar);
                return;
            }
            return;
        }
        if (zzbywVar2.zzQ().zzf == null) {
            if (zzbpdVar == zzbpdVar2 || (zzbpdVar == zzbpd.REFUSED && zzbywVar2.zzS().compareAndSet(false, true))) {
                zzbyw zzbywVar4 = this.zzb;
                zzbyu zzbyuVar4 = this.zza;
                zzbyu zzbyuVarZzq = zzbywVar4.zzq(zzbyuVar4.zzd, true);
                if (zzbyuVarZzq != null) {
                    if (zzbywVar4.zzJ()) {
                        synchronized (zzbywVar4.zzK()) {
                            zzbyl zzbylVarZzQ2 = zzbywVar4.zzQ();
                            ArrayList arrayList2 = new ArrayList(zzbylVarZzQ2.zzd);
                            arrayList2.remove(zzbyuVar4);
                            arrayList2.add(zzbyuVarZzq);
                            zzbywVar4.zzR(new zzbyl(zzbylVarZzQ2.zzb, zzbylVarZzQ2.zzc, Collections.unmodifiableCollection(arrayList2), zzbylVarZzQ2.zzf, zzbylVarZzQ2.zzg, zzbylVarZzQ2.zza, zzbylVarZzQ2.zzh, zzbylVarZzQ2.zze));
                        }
                    }
                    this.zzb.zzE().execute(new zzbyq(this, zzbyuVarZzq));
                    return;
                }
                return;
            }
            if (zzbpdVar != zzbpd.DROPPED) {
                zzbywVar2.zzS().set(true);
                if (zzbywVar2.zzJ()) {
                    Integer numZze = zze(zzbmaVar);
                    zzbyw zzbywVar5 = this.zzb;
                    boolean zContains = zzbywVar5.zzI().zzc.contains(zzbngVar.zzg());
                    boolean z11 = (zzbywVar5.zzO() == null || (!zContains && (numZze == null || numZze.intValue() >= 0))) ? false : !zzbywVar5.zzO().zzb();
                    if (zContains && !z11 && !zzbngVar.zzj() && numZze != null && numZze.intValue() > 0) {
                        numZze = 0;
                    }
                    boolean z12 = zContains && !z11;
                    if (z12) {
                        zzbywVar5.zzy(numZze);
                    }
                    synchronized (zzbywVar5.zzK()) {
                        try {
                            zzbyl zzbylVarZzQ3 = zzbywVar5.zzQ();
                            zzbyu zzbyuVar5 = this.zza;
                            ArrayList arrayList3 = new ArrayList(zzbylVarZzQ3.zzd);
                            arrayList3.remove(zzbyuVar5);
                            zzbywVar5.zzR(new zzbyl(zzbylVarZzQ3.zzb, zzbylVarZzQ3.zzc, Collections.unmodifiableCollection(arrayList3), zzbylVarZzQ3.zzf, zzbylVarZzQ3.zzg, zzbylVarZzQ3.zza, zzbylVarZzQ3.zzh, zzbylVarZzQ3.zze));
                            if (!z12 || (!zzbywVar5.zzz(zzbywVar5.zzQ()) && zzbywVar5.zzQ().zzd.isEmpty())) {
                            }
                            return;
                        } finally {
                        }
                    }
                }
                long nanos = 0;
                if (zzbywVar2.zzH() == null) {
                    z10 = false;
                    if (z10) {
                        zzbyu zzbyuVarZzq2 = zzbywVar2.zzq(zzbyuVar2.zzd + 1, false);
                        if (zzbyuVarZzq2 != null) {
                            synchronized (zzbywVar2.zzK()) {
                                zzbygVar = new zzbyg(zzbywVar2.zzK());
                                zzbywVar2.zzZ(zzbygVar);
                            }
                            zzbygVar.zza(this.zzb.zzG().schedule(new zzbyo(this, zzbygVar, zzbyuVarZzq2), nanos, TimeUnit.NANOSECONDS));
                            return;
                        }
                        return;
                    }
                } else {
                    boolean zContains2 = zzbywVar2.zzH().zzf.contains(zzbngVar.zzg());
                    Integer numZze2 = zze(zzbmaVar);
                    boolean z13 = (zzbywVar2.zzO() == null || (!zContains2 && (numZze2 == null || numZze2.intValue() >= 0))) ? false : !zzbywVar2.zzO().zzb();
                    if (zzbywVar2.zzH().zza > zzbyuVar2.zzd + 1 && !z13) {
                        if (numZze2 == null) {
                            if (zContains2) {
                                zzbyx zzbyxVarZzH = zzbywVar2.zzH();
                                long jZzab = zzbywVar2.zzab();
                                long jZzab2 = zzbywVar2.zzab();
                                nanos = zzbyw.zzj(jZzab);
                                zzbywVar2.zzac(Math.min((long) (jZzab2 * zzbyxVarZzH.zzd), zzbywVar2.zzH().zzc));
                                z10 = true;
                            }
                            z10 = false;
                        } else {
                            if (numZze2.intValue() >= 0) {
                                nanos = TimeUnit.MILLISECONDS.toNanos(numZze2.intValue());
                                zzbywVar2.zzac(zzbywVar2.zzH().zzb);
                                z10 = true;
                            }
                            z10 = false;
                        }
                        if (z10) {
                        }
                    }
                }
            } else if (zzbywVar2.zzJ()) {
                zzbywVar2.zzA();
            }
        }
        zzbyw zzbywVar6 = this.zzb;
        zzbyu zzbyuVar6 = this.zza;
        zzbywVar6.zzp(zzbyuVar6);
        if (zzbywVar6.zzQ().zzf == zzbyuVar6) {
            zzbywVar6.zzB(zzbngVar, zzbpdVar, zzbmaVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbzu
    public final void zzd() {
        zzbyw zzbywVar = this.zzb;
        if (zzbywVar.zzm()) {
            zzbno zzbnoVar = (zzbno) zzbywVar.zzF();
            zzbnoVar.zzb(new zzbys(this));
            zzbnoVar.zza();
        }
    }
}