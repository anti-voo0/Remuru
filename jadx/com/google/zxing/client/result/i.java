package com.google.zxing.client.result;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: EmailAddressResultParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f90558g = Pattern.compile(",");

    @Override // com.google.zxing.client.result.u
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public h k(com.google.zxing.n nVar) {
        String[] strArr;
        String[] strArr2;
        String str;
        String str2;
        String str3;
        String strC = u.c(nVar);
        if (!strC.startsWith("mailto:") && !strC.startsWith("MAILTO:")) {
            if (j.s(strC)) {
                return new h(strC);
            }
            return null;
        }
        String strSubstring = strC.substring(7);
        int iIndexOf = strSubstring.indexOf(63);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        try {
            String strP = u.p(strSubstring);
            String[] strArrSplit = !strP.isEmpty() ? f90558g.split(strP) : null;
            Map<String, String> mapM = u.m(strC);
            if (mapM != null) {
                if (strArrSplit == null && (str3 = (String) ((HashMap) mapM).get("to")) != null) {
                    strArrSplit = f90558g.split(str3);
                }
                HashMap map = (HashMap) mapM;
                String str4 = (String) map.get("cc");
                String[] strArrSplit2 = str4 != null ? f90558g.split(str4) : null;
                String str5 = (String) map.get("bcc");
                String[] strArrSplit3 = str5 != null ? f90558g.split(str5) : null;
                String str6 = (String) map.get("subject");
                str2 = (String) map.get("body");
                strArr2 = strArrSplit3;
                strArr = strArrSplit2;
                str = str6;
            } else {
                strArr = null;
                strArr2 = null;
                str = null;
                str2 = null;
            }
            return new h(strArrSplit, strArr, strArr2, str, str2);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}