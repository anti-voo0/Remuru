package com.google.android.libraries.places.internal;

import com.google.common.base.a0;
import com.google.common.base.j0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import tb.h;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class zzbju {
    static final a0 zza = a0.o(StringUtil.COMMA);
    private static final zzbju zzb = new zzbju(zzbjd.zza, false, new zzbju(new zzbjc(), true, new zzbju()));
    private final Map zzc;
    private final byte[] zzd;

    private zzbju() {
        this.zzc = new LinkedHashMap(0);
        this.zzd = new byte[0];
    }

    public static zzbju zza() {
        return zzb;
    }

    final byte[] zzb() {
        return this.zzd;
    }

    @h
    public final zzbjs zzc(String str) {
        zzbjt zzbjtVar = (zzbjt) this.zzc.get(str);
        if (zzbjtVar != null) {
            return zzbjtVar.zza;
        }
        return null;
    }

    private zzbju(zzbjs zzbjsVar, boolean z10, zzbju zzbjuVar) {
        String strZza = zzbjsVar.zza();
        j0.e(!strZza.contains(","), "Comma is currently not allowed in message encoding");
        int size = zzbjuVar.zzc.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(zzbjuVar.zzc.containsKey(zzbjsVar.zza()) ? size : size + 1);
        for (zzbjt zzbjtVar : zzbjuVar.zzc.values()) {
            String strZza2 = zzbjtVar.zza.zza();
            if (!strZza2.equals(strZza)) {
                linkedHashMap.put(strZza2, new zzbjt(zzbjtVar.zza, zzbjtVar.zzb));
            }
        }
        linkedHashMap.put(strZza, new zzbjt(zzbjsVar, z10));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.zzc = mapUnmodifiableMap;
        a0 a0Var = zza;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((zzbjt) entry.getValue()).zzb) {
                hashSet.add((String) entry.getKey());
            }
        }
        this.zzd = a0Var.k(Collections.unmodifiableSet(hashSet)).getBytes(Charset.forName("US-ASCII"));
    }
}