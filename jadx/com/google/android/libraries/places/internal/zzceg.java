package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.b0;
import com.google.common.base.j0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
final class zzceg extends zzblj {
    private final List zza;
    private final AtomicInteger zzb;
    private final int zzc;

    public zzceg(List list, AtomicInteger atomicInteger) {
        j0.e(!list.isEmpty(), "empty list");
        this.zza = list;
        j0.F(atomicInteger, "index");
        this.zzb = atomicInteger;
        Iterator it = list.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((zzblj) it.next()).hashCode();
        }
        this.zzc = iHashCode;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzceg)) {
            return false;
        }
        zzceg zzcegVar = (zzceg) obj;
        if (zzcegVar == this) {
            return true;
        }
        if (this.zzc == zzcegVar.zzc && this.zzb == zzcegVar.zzb) {
            List list = this.zza;
            int size = list.size();
            List list2 = zzcegVar.zza;
            if (size == list2.size() && new HashSet(list).containsAll(list2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzc;
    }

    public final String toString() {
        b0.b bVarB = b0.b(zzceg.class);
        bVarB.f("subchannelPickers", this.zza);
        return bVarB.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzblj
    public final zzble zza(zzblf zzblfVar) {
        int andIncrement = this.zzb.getAndIncrement() & Integer.MAX_VALUE;
        List list = this.zza;
        return ((zzblj) list.get(andIncrement % list.size())).zza(zzblfVar);
    }
}