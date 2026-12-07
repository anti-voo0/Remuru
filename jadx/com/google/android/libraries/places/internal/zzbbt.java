package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzbbt;
import com.google.android.libraries.places.internal.zzbbu;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbbt<MessageType extends zzbbu<MessageType, BuilderType>, BuilderType extends zzbbt<MessageType, BuilderType>> implements zzbes {
    private static void zza(List list, int i10) {
        int size = list.size() - i10;
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 26);
        sb2.append("Element at index ");
        sb2.append(size);
        sb2.append(" is null.");
        String string = sb2.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i10) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    protected static void zzv(Iterable iterable, List list) {
        byte[] bArr = zzbdx.zzb;
        iterable.getClass();
        if (iterable instanceof zzbef) {
            List listZza = ((zzbef) iterable).zza();
            zzbef zzbefVar = (zzbef) list;
            int size = list.size();
            for (Object obj : listZza) {
                if (obj == null) {
                    int size2 = zzbefVar.size() - size;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(size2).length() + 26);
                    sb2.append("Element at index ");
                    sb2.append(size2);
                    sb2.append(" is null.");
                    String string = sb2.toString();
                    int size3 = zzbefVar.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(string);
                        }
                        zzbefVar.remove(size3);
                    }
                } else if (obj instanceof zzbch) {
                    zzbefVar.zzb();
                } else if (obj instanceof byte[]) {
                    byte[] bArr2 = (byte[]) obj;
                    zzbch.zzh(bArr2, 0, bArr2.length);
                    zzbefVar.zzb();
                } else {
                    zzbefVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzbfc) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof zzbfe) {
                ((zzbfe) list).zze(list.size() + size4);
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    zza(list, size5);
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size6 = list2.size();
        for (int i10 = 0; i10 < size6; i10++) {
            Object obj3 = list2.get(i10);
            if (obj3 == null) {
                zza(list, size5);
            }
            list.add(obj3);
        }
    }

    @Override // 
    public abstract zzbbt zzt();

    protected abstract zzbbt zzu(zzbbu zzbbuVar);

    @Override // com.google.android.libraries.places.internal.zzbes
    public final /* bridge */ /* synthetic */ zzbes zzw(zzbet zzbetVar) {
        if (zzbL().getClass().isInstance(zzbetVar)) {
            return zzu((zzbbu) zzbetVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.libraries.places.internal.zzbes
    public /* bridge */ /* synthetic */ zzbes zzx(zzbck zzbckVar, zzbcx zzbcxVar) throws IOException {
        throw null;
    }
}