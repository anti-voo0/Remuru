package com.google.zxing.client.result;

/* JADX INFO: compiled from: WifiResultParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends u {
    @Override // com.google.zxing.client.result.u
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public j0 k(com.google.zxing.n nVar) {
        String strSubstring;
        String strG;
        String str;
        boolean z10;
        String strC = u.c(nVar);
        if (!strC.startsWith("WIFI:") || (strG = u.g("S:", (strSubstring = strC.substring(5)), ';', false)) == null || strG.isEmpty()) {
            return null;
        }
        String[] strArrF = u.f("P:", strSubstring, ';', false);
        String str2 = strArrF == null ? null : strArrF[0];
        String[] strArrF2 = u.f("T:", strSubstring, ';', false);
        String str3 = strArrF2 == null ? null : strArrF2[0];
        if (str3 == null) {
            str3 = "nopass";
        }
        String str4 = str3;
        String[] strArrF3 = u.f("PH2:", strSubstring, ';', false);
        String str5 = strArrF3 == null ? null : strArrF3[0];
        String[] strArrF4 = u.f("H:", strSubstring, ';', false);
        String str6 = strArrF4 == null ? null : strArrF4[0];
        if (str6 == null) {
            str = str5;
            z10 = false;
        } else if (str5 != null || "true".equalsIgnoreCase(str6) || "false".equalsIgnoreCase(str6)) {
            str = str5;
            z10 = Boolean.parseBoolean(str6);
        } else {
            z10 = false;
            str = str6;
        }
        String[] strArrF5 = u.f("I:", strSubstring, ';', false);
        String str7 = strArrF5 == null ? null : strArrF5[0];
        String[] strArrF6 = u.f("A:", strSubstring, ';', false);
        String str8 = strArrF6 == null ? null : strArrF6[0];
        String[] strArrF7 = u.f("E:", strSubstring, ';', false);
        return new j0(str4, strG, str2, z10, str7, str8, strArrF7 != null ? strArrF7[0] : null, str);
    }
}