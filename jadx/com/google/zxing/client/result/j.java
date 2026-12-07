package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: EmailDoCoMoResultParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f90561g = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

    static boolean s(String str) {
        return str != null && f90561g.matcher(str).matches() && str.indexOf(64) >= 0;
    }

    @Override // com.google.zxing.client.result.u
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public h k(com.google.zxing.n nVar) {
        String[] strArrF;
        String strC = u.c(nVar);
        if (!strC.startsWith("MATMSG:") || (strArrF = u.f("TO:", strC, ';', true)) == null) {
            return null;
        }
        for (String str : strArrF) {
            if (!s(str)) {
                return null;
            }
        }
        return new h(strArrF, null, null, u.g("SUB:", strC, ';', false), u.g("BODY:", strC, ';', false));
    }
}