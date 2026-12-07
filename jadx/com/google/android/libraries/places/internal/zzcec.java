package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcec {
    final Collection zza;
    final int zzb;

    public zzcec(zzbjw zzbjwVar) {
        j0.F(zzbjwVar, "eag");
        if (zzbjwVar.zza().size() < 10) {
            this.zza = zzbjwVar.zza();
        } else {
            this.zza = new HashSet(zzbjwVar.zza());
        }
        Iterator it = zzbjwVar.zza().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((SocketAddress) it.next()).hashCode();
        }
        this.zzb = iHashCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcec)) {
            return false;
        }
        zzcec zzcecVar = (zzcec) obj;
        if (zzcecVar.zzb == this.zzb) {
            Collection collection = zzcecVar.zza;
            int size = collection.size();
            Collection<?> collection2 = this.zza;
            if (size == collection2.size()) {
                return collection.containsAll(collection2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb;
    }

    public final String toString() {
        return this.zza.toString();
    }
}