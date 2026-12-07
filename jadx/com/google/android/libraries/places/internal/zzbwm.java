package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.j0;
import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
final class zzbwm {
    private List zza;
    private int zzb = 0;
    private final boolean zzc;

    zzbwm(List list, boolean z10) {
        this.zzc = z10;
        zzg(list);
    }

    private static final List zzj(List list, List list2) {
        if (list.isEmpty()) {
            return list2;
        }
        if (list2.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list2.size() + list.size());
        for (int i10 = 0; i10 < Math.max(list.size(), list2.size()); i10++) {
            if (i10 < list.size()) {
                arrayList.add((zzbwl) list.get(i10));
            }
            if (i10 < list2.size()) {
                arrayList.add((zzbwl) list2.get(i10));
            }
        }
        return arrayList;
    }

    public final boolean zza() {
        return this.zzb < this.zza.size();
    }

    public final boolean zzb() {
        if (!zza()) {
            return false;
        }
        this.zzb++;
        return zza();
    }

    public final void zzc() {
        this.zzb = 0;
    }

    public final SocketAddress zzd() {
        if (zza()) {
            return ((zzbwl) this.zza.get(this.zzb)).zzc();
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public final zzbik zze() {
        if (zza()) {
            return ((zzbwl) this.zza.get(this.zzb)).zzb();
        }
        throw new IllegalStateException("Index is off the end of the address group list");
    }

    public final List zzf() {
        if (zza()) {
            return Collections.singletonList(((zzbwl) this.zza.get(this.zzb)).zza());
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public final void zzg(List list) {
        List listZzj;
        j0.F(list, "newGroups");
        if (this.zzc) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Boolean bool = null;
            for (int i10 = 0; i10 < list.size(); i10++) {
                zzbjw zzbjwVar = (zzbjw) list.get(i10);
                for (int i11 = 0; i11 < zzbjwVar.zza().size(); i11++) {
                    SocketAddress socketAddress = (SocketAddress) zzbjwVar.zza().get(i11);
                    if ((socketAddress instanceof InetSocketAddress) && (((InetSocketAddress) socketAddress).getAddress() instanceof Inet4Address)) {
                        if (bool == null) {
                            bool = Boolean.FALSE;
                        }
                        arrayList.add(new zzbwl(zzbjwVar.zzb(), socketAddress));
                    } else {
                        if (bool == null) {
                            bool = Boolean.TRUE;
                        }
                        arrayList2.add(new zzbwl(zzbjwVar.zzb(), socketAddress));
                    }
                }
            }
            listZzj = (bool == null || !bool.booleanValue()) ? zzj(arrayList, arrayList2) : zzj(arrayList2, arrayList);
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (int i12 = 0; i12 < list.size(); i12++) {
                zzbjw zzbjwVar2 = (zzbjw) list.get(i12);
                for (int i13 = 0; i13 < zzbjwVar2.zza().size(); i13++) {
                    arrayList3.add(new zzbwl(zzbjwVar2.zzb(), (SocketAddress) zzbjwVar2.zza().get(i13)));
                }
            }
            listZzj = arrayList3;
        }
        this.zza = listZzj;
        this.zzb = 0;
    }

    public final boolean zzh(SocketAddress socketAddress) {
        j0.F(socketAddress, "needle");
        for (int i10 = 0; i10 < this.zza.size(); i10++) {
            if (((zzbwl) this.zza.get(i10)).zzc().equals(socketAddress)) {
                this.zzb = i10;
                return true;
            }
        }
        return false;
    }

    public final int zzi() {
        return this.zza.size();
    }
}