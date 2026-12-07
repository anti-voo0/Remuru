package com.google.zxing.client.result;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: AddressBookDoCoMoResultParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {
    private static String t(String str) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf < 0) {
            return str;
        }
        return str.substring(iIndexOf + 1) + StringUtil.SPACE + str.substring(0, iIndexOf);
    }

    @Override // com.google.zxing.client.result.u
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public d k(com.google.zxing.n nVar) {
        String[] strArrF;
        String strC = u.c(nVar);
        if (!strC.startsWith("MECARD:") || (strArrF = u.f("N:", strC, ';', true)) == null) {
            return null;
        }
        String strT = t(strArrF[0]);
        String strG = u.g("SOUND:", strC, ';', true);
        String[] strArrF2 = u.f("TEL:", strC, ';', true);
        String[] strArrF3 = u.f("EMAIL:", strC, ';', true);
        String strG2 = u.g("NOTE:", strC, ';', false);
        String[] strArrF4 = u.f("ADR:", strC, ';', true);
        String strG3 = u.g("BDAY:", strC, ';', true);
        return new d(u.j(strT), null, strG, strArrF2, null, strArrF3, null, null, strG2, strArrF4, null, u.g("ORG:", strC, ';', true), !u.d(strG3, 8) ? null : strG3, null, u.f("URL:", strC, ';', true), null);
    }
}