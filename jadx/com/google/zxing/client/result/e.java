package com.google.zxing.client.result;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;

/* JADX INFO: compiled from: BizcardResultParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends a {
    private static String s(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        return str + StringUtil.SPACE + str2;
    }

    private static String[] t(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList(3);
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        if (str3 != null) {
            arrayList.add(str3);
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[size]);
    }

    @Override // com.google.zxing.client.result.u
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public d k(com.google.zxing.n nVar) {
        String strC = u.c(nVar);
        if (!strC.startsWith("BIZCARD:")) {
            return null;
        }
        String strS = s(u.g("N:", strC, ';', true), u.g("X:", strC, ';', true));
        String strG = u.g("T:", strC, ';', true);
        String strG2 = u.g("C:", strC, ';', true);
        return new d(u.j(strS), null, null, t(u.g("B:", strC, ';', true), u.g("M:", strC, ';', true), u.g("F:", strC, ';', true)), null, u.j(u.g("E:", strC, ';', true)), null, null, null, u.f("A:", strC, ';', true), null, strG2, null, strG, null, null);
    }
}