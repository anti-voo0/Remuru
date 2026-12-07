package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.VolleyError;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: BasicNetwork.java */
/* JADX INFO: loaded from: classes3.dex */
public class g implements com.android.volley.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f72672d = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    protected final o f72673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f72674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final h f72675c;

    @Deprecated
    public g(o oVar) {
        this(oVar, new h(4096));
    }

    @Deprecated
    protected static Map<String, String> b(com.android.volley.i[] iVarArr) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (int i10 = 0; i10 < iVarArr.length; i10++) {
            treeMap.put(iVarArr[i10].a(), iVarArr[i10].b());
        }
        return treeMap;
    }

    @Override // com.android.volley.j
    public com.android.volley.l a(com.android.volley.n<?> nVar) throws VolleyError {
        IOException iOException;
        n nVar2;
        byte[] bArr;
        com.android.volley.n<?> nVar3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            try {
                n nVarB = this.f72674b.b(nVar, m.c(nVar.getCacheEntry()));
                try {
                    int iE = nVarB.e();
                    List<com.android.volley.i> listD = nVarB.d();
                    if (iE == 304) {
                        return v.b(nVar, SystemClock.elapsedRealtime() - jElapsedRealtime, listD);
                    }
                    InputStream inputStreamA = nVarB.a();
                    byte[] bArrC = inputStreamA != null ? v.c(inputStreamA, nVarB.c(), this.f72675c) : new byte[0];
                    try {
                        v.d(SystemClock.elapsedRealtime() - jElapsedRealtime, nVar, bArrC, iE);
                        if (iE < 200 || iE > 299) {
                            throw new IOException();
                        }
                        return new com.android.volley.l(iE, bArrC, false, SystemClock.elapsedRealtime() - jElapsedRealtime, (List) listD);
                    } catch (IOException e10) {
                        e = e10;
                        nVar3 = nVar;
                        nVar2 = nVarB;
                        bArr = bArrC;
                        iOException = e;
                        v.a(nVar3, v.e(nVar3, iOException, jElapsedRealtime, nVar2, bArr));
                        nVar = nVar3;
                    }
                } catch (IOException e11) {
                    e = e11;
                    bArr = null;
                    nVar2 = nVarB;
                    nVar3 = nVar;
                }
            } catch (IOException e12) {
                iOException = e12;
                nVar2 = null;
                bArr = null;
                nVar3 = nVar;
            }
            v.a(nVar3, v.e(nVar3, iOException, jElapsedRealtime, nVar2, bArr));
            nVar = nVar3;
        }
    }

    @Deprecated
    public g(o oVar, h hVar) {
        this.f72673a = oVar;
        this.f72674b = new a(oVar);
        this.f72675c = hVar;
    }

    public g(e eVar) {
        this(eVar, new h(4096));
    }

    public g(e eVar, h hVar) {
        this.f72674b = eVar;
        this.f72673a = eVar;
        this.f72675c = hVar;
    }
}