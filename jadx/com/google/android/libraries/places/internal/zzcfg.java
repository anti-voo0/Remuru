package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcfg {

    @l
    private static final zzcff zza = new zzcff(new byte[0], 0, 0, false, false);
    private static final int zzb;

    @l
    private static final AtomicReference[] zzc;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iHighestOneBit = Integer.highestOneBit((iAvailableProcessors + iAvailableProcessors) - 1);
        zzb = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        zzc = atomicReferenceArr;
    }

    @JvmStatic
    @l
    public static final zzcff zza() {
        AtomicReference atomicReferenceZzc = zzc();
        zzcff zzcffVar = zza;
        zzcff zzcffVar2 = (zzcff) atomicReferenceZzc.getAndSet(zzcffVar);
        if (zzcffVar2 == zzcffVar) {
            return new zzcff();
        }
        if (zzcffVar2 == null) {
            atomicReferenceZzc.set(null);
            return new zzcff();
        }
        atomicReferenceZzc.set(zzcffVar2.zzf);
        zzcffVar2.zzf = null;
        zzcffVar2.zzc = 0;
        return zzcffVar2;
    }

    @JvmStatic
    public static final void zzb(@l zzcff segment) {
        Intrinsics.p(segment, "segment");
        if (segment.zzf != null || segment.zzg != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.zzd) {
            return;
        }
        AtomicReference atomicReferenceZzc = zzc();
        zzcff zzcffVar = zza;
        zzcff zzcffVar2 = (zzcff) atomicReferenceZzc.getAndSet(zzcffVar);
        if (zzcffVar2 != zzcffVar) {
            int i10 = zzcffVar2 != null ? zzcffVar2.zzc : 0;
            if (i10 >= 65536) {
                atomicReferenceZzc.set(zzcffVar2);
                return;
            }
            segment.zzf = zzcffVar2;
            segment.zzb = 0;
            segment.zzc = i10 + 8192;
            atomicReferenceZzc.set(segment);
        }
    }

    private static final AtomicReference zzc() {
        return zzc[(int) (Thread.currentThread().getId() & (((long) zzb) - 1))];
    }
}