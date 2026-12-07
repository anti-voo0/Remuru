package com.google.zxing.client.result;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;

/* JADX INFO: compiled from: AddressBookAUResultParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends u {
    private static String[] q(String str, String str2) {
        ArrayList arrayList = null;
        for (int i10 = 1; i10 <= 3; i10++) {
            String strG = u.g(str + i10 + ':', str2, StringUtil.CARRIAGE_RETURN, true);
            if (strG == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(3);
            }
            arrayList.add(strG);
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(u.f90601f);
    }

    @Override // com.google.zxing.client.result.u
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public d k(com.google.zxing.n nVar) {
        String strC = u.c(nVar);
        if (!strC.contains("MEMORY") || !strC.contains("\r\n")) {
            return null;
        }
        String[] strArrF = u.f("NAME1:", strC, StringUtil.CARRIAGE_RETURN, true);
        String str = strArrF == null ? null : strArrF[0];
        String[] strArrF2 = u.f("NAME2:", strC, StringUtil.CARRIAGE_RETURN, true);
        String str2 = strArrF2 == null ? null : strArrF2[0];
        String[] strArrQ = q("TEL", strC);
        String[] strArrQ2 = q("MAIL", strC);
        String[] strArrF3 = u.f("MEMORY:", strC, StringUtil.CARRIAGE_RETURN, false);
        String str3 = strArrF3 == null ? null : strArrF3[0];
        String[] strArrF4 = u.f("ADD:", strC, StringUtil.CARRIAGE_RETURN, true);
        String str4 = strArrF4 == null ? null : strArrF4[0];
        return new d(u.j(str), null, str2, strArrQ, null, strArrQ2, null, null, str3, str4 != null ? new String[]{str4} : null, null, null, null, null, null, null);
    }
}