package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyl {
    final boolean zza;

    @h
    final List zzb;
    final Collection zzc;
    final Collection zzd;
    final int zze;

    @h
    final zzbyu zzf;
    final boolean zzg;
    final boolean zzh;

    zzbyl(@h List list, Collection collection, Collection collection2, @h zzbyu zzbyuVar, boolean z10, boolean z11, boolean z12, int i10) {
        this.zzb = list;
        j0.F(collection, "drainedSubstreams");
        this.zzc = collection;
        this.zzf = zzbyuVar;
        this.zzd = collection2;
        this.zzg = z10;
        this.zza = z11;
        this.zzh = z12;
        this.zze = i10;
        j0.h0(!z11 || list == null, "passThrough should imply buffer is null");
        j0.h0((z11 && zzbyuVar == null) ? false : true, "passThrough should imply winningSubstream != null");
        j0.h0(!z11 || (collection.size() == 1 && collection.contains(zzbyuVar)) || (collection.size() == 0 && zzbyuVar.zzb), "passThrough should imply winningSubstream is drained");
        j0.h0((z10 && zzbyuVar == null) ? false : true, "cancelled should imply committed");
    }

    final zzbyl zza(zzbyu zzbyuVar) {
        Collection collectionUnmodifiableCollection;
        j0.h0(!this.zza, "Already passThrough");
        if (zzbyuVar.zzb) {
            collectionUnmodifiableCollection = this.zzc;
        } else {
            Collection collection = this.zzc;
            if (collection.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(zzbyuVar);
            } else {
                ArrayList arrayList = new ArrayList(collection);
                arrayList.add(zzbyuVar);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection2 = collectionUnmodifiableCollection;
        zzbyu zzbyuVar2 = this.zzf;
        boolean z10 = zzbyuVar2 != null;
        List list = this.zzb;
        if (z10) {
            j0.h0(zzbyuVar2 == zzbyuVar, "Another RPC attempt has already committed");
            list = null;
        }
        return new zzbyl(list, collection2, this.zzd, zzbyuVar2, this.zzg, z10, this.zzh, this.zze);
    }

    final zzbyl zzb() {
        return this.zzh ? this : new zzbyl(this.zzb, this.zzc, this.zzd, this.zzf, this.zzg, this.zza, true, this.zze);
    }

    final zzbyl zzc(zzbyu zzbyuVar) {
        Collection collectionUnmodifiableCollection;
        boolean z10 = this.zzh;
        j0.h0(!z10, "hedging frozen");
        zzbyu zzbyuVar2 = this.zzf;
        j0.h0(zzbyuVar2 == null, "already committed");
        Collection collection = this.zzd;
        if (collection == null) {
            collectionUnmodifiableCollection = Collections.singleton(zzbyuVar);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(zzbyuVar);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new zzbyl(this.zzb, this.zzc, collectionUnmodifiableCollection, zzbyuVar2, this.zzg, this.zza, z10, this.zze + 1);
    }
}