package com.loc;

import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: CollectionUploader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class df {
    public static boolean a(byte[] bArr) {
        String strConcat;
        if (bArr == null) {
            return false;
        }
        try {
            em emVar = new em();
            emVar.f92111b.put("Content-Type", "application/octet-stream");
            emVar.f92111b.put("aps_c_src", Base64.encodeToString(em.a().getBytes(), 2));
            emVar.f92111b.put("aps_c_key", Base64.encodeToString(em.b().getBytes(), 2));
            emVar.f92113d = bArr;
            if (cw.f91921a) {
                strConcat = "http://cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
            } else {
                strConcat = (cw.f91922b ? "https://" : "http://").concat("cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&");
            }
            emVar.f92110a = strConcat;
            en enVarA = ea.b().a(emVar);
            byte[] bArr2 = (enVarA == null || enVarA.f92115a != 200) ? null : enVarA.f92117c;
            if (bArr2 != null) {
                return "true".equals(new String(bArr2, StandardCharsets.UTF_8));
            }
            return false;
        } catch (Exception e10) {
            el.a(e10);
            return false;
        }
    }
}