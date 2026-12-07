package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzccr {
    private static final zzcey zza;
    private static final zzcco[] zzb;
    private static final Map zzc;

    static {
        zzcey zzceyVar = zzcey.zza;
        zza = zzcex.zza(":");
        zzcco zzccoVar = new zzcco(zzcco.zze, zzcex.zza(""));
        zzcey zzceyVar2 = zzcco.zzb;
        zzcco zzccoVar2 = new zzcco(zzceyVar2, zzcex.zza("GET"));
        zzcco zzccoVar3 = new zzcco(zzceyVar2, zzcex.zza("POST"));
        zzcey zzceyVar3 = zzcco.zzc;
        zzcco zzccoVar4 = new zzcco(zzceyVar3, zzcex.zza("/"));
        zzcco zzccoVar5 = new zzcco(zzceyVar3, zzcex.zza("/index.html"));
        zzcey zzceyVar4 = zzcco.zzd;
        zzcco zzccoVar6 = new zzcco(zzceyVar4, zzcex.zza("http"));
        zzcco zzccoVar7 = new zzcco(zzceyVar4, zzcex.zza("https"));
        zzcey zzceyVar5 = zzcco.zza;
        zzb = new zzcco[]{zzccoVar, zzccoVar2, zzccoVar3, zzccoVar4, zzccoVar5, zzccoVar6, zzccoVar7, new zzcco(zzceyVar5, zzcex.zza("200")), new zzcco(zzceyVar5, zzcex.zza("204")), new zzcco(zzceyVar5, zzcex.zza("206")), new zzcco(zzceyVar5, zzcex.zza("304")), new zzcco(zzceyVar5, zzcex.zza("400")), new zzcco(zzceyVar5, zzcex.zza("404")), new zzcco(zzceyVar5, zzcex.zza("500")), new zzcco("accept-charset", ""), new zzcco("accept-encoding", "gzip, deflate"), new zzcco("accept-language", ""), new zzcco("accept-ranges", ""), new zzcco("accept", ""), new zzcco("access-control-allow-origin", ""), new zzcco("age", ""), new zzcco("allow", ""), new zzcco("authorization", ""), new zzcco("cache-control", ""), new zzcco("content-disposition", ""), new zzcco("content-encoding", ""), new zzcco("content-language", ""), new zzcco("content-length", ""), new zzcco("content-location", ""), new zzcco("content-range", ""), new zzcco("content-type", ""), new zzcco("cookie", ""), new zzcco("date", ""), new zzcco("etag", ""), new zzcco("expect", ""), new zzcco("expires", ""), new zzcco("from", ""), new zzcco("host", ""), new zzcco("if-match", ""), new zzcco("if-modified-since", ""), new zzcco("if-none-match", ""), new zzcco("if-range", ""), new zzcco("if-unmodified-since", ""), new zzcco("last-modified", ""), new zzcco("link", ""), new zzcco("location", ""), new zzcco("max-forwards", ""), new zzcco("proxy-authenticate", ""), new zzcco("proxy-authorization", ""), new zzcco("range", ""), new zzcco("referer", ""), new zzcco("refresh", ""), new zzcco("retry-after", ""), new zzcco("server", ""), new zzcco("set-cookie", ""), new zzcco("strict-transport-security", ""), new zzcco("transfer-encoding", ""), new zzcco("user-agent", ""), new zzcco("vary", ""), new zzcco("via", ""), new zzcco("www-authenticate", "")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        int i10 = 0;
        while (true) {
            zzcco[] zzccoVarArr = zzb;
            int length = zzccoVarArr.length;
            if (i10 >= 61) {
                zzc = Collections.unmodifiableMap(linkedHashMap);
                return;
            } else {
                if (!linkedHashMap.containsKey(zzccoVarArr[i10].zzf)) {
                    linkedHashMap.put(zzccoVarArr[i10].zzf, Integer.valueOf(i10));
                }
                i10++;
            }
        }
    }

    static /* synthetic */ zzcey zza(zzcey zzceyVar) throws IOException {
        int iZzj = zzceyVar.zzj();
        for (int i10 = 0; i10 < iZzj; i10++) {
            byte bZzi = zzceyVar.zzi(i10);
            if (bZzi >= 65 && bZzi <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(zzceyVar.zze()));
            }
        }
        return zzceyVar;
    }
}