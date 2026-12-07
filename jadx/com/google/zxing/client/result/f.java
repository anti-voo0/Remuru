package com.google.zxing.client.result;

/* JADX INFO: compiled from: BookmarkDoCoMoResultParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends a {
    @Override // com.google.zxing.client.result.u
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public c0 k(com.google.zxing.n nVar) {
        String strG = nVar.g();
        if (!strG.startsWith("MEBKM:")) {
            return null;
        }
        String strG2 = u.g("TITLE:", strG, ';', true);
        String[] strArrF = u.f("URL:", strG, ';', true);
        if (strArrF == null) {
            return null;
        }
        String str = strArrF[0];
        if (d0.q(str)) {
            return new c0(str, strG2);
        }
        return null;
    }
}