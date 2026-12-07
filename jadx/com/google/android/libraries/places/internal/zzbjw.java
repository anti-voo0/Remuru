package com.google.android.libraries.places.internal;

import androidx.constraintlayout.core.dsl.p;
import com.google.common.base.j0;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbjw {
    public static final zzbij zza = zzbij.zza("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    private final List zzb;
    private final zzbik zzc;
    private final int zzd;

    public zzbjw(List list, zzbik zzbikVar) {
        j0.e(!list.isEmpty(), "addrs is empty");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.zzb = listUnmodifiableList;
        j0.F(zzbikVar, "attrs");
        this.zzc = zzbikVar;
        this.zzd = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbjw)) {
            return false;
        }
        zzbjw zzbjwVar = (zzbjw) obj;
        List list = this.zzb;
        int size = list.size();
        List list2 = zzbjwVar.zzb;
        if (size != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!((SocketAddress) list.get(i10)).equals(list2.get(i10))) {
                return false;
            }
        }
        return this.zzc.equals(zzbjwVar.zzc);
    }

    public final int hashCode() {
        return this.zzd;
    }

    public final String toString() {
        zzbik zzbikVar = this.zzc;
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(zzbikVar);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length() + 1);
        p.a(sb2, "[", strValueOf, "/", strValueOf2);
        sb2.append("]");
        return sb2.toString();
    }

    public final List zza() {
        return this.zzb;
    }

    public final zzbik zzb() {
        return this.zzc;
    }
}