package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.s;
import com.squareup.okhttp.y;
import java.net.Proxy;

/* JADX INFO: compiled from: RequestLine.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m {
    private m() {
    }

    static String a(y yVar, Proxy.Type type) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(yVar.m());
        sb2.append(' ');
        if (b(yVar, type)) {
            sb2.append(yVar.k());
        } else {
            sb2.append(c(yVar.k()));
        }
        sb2.append(" HTTP/1.1");
        return sb2.toString();
    }

    private static boolean b(y yVar, Proxy.Type type) {
        return !yVar.l() && type == Proxy.Type.HTTP;
    }

    public static String c(s sVar) {
        String strM = sVar.m();
        String strO = sVar.o();
        if (strO == null) {
            return strM;
        }
        return strM + '?' + strO;
    }
}