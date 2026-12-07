package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.col.s.b2;
import com.amap.api.col.s.e;
import com.amap.api.col.s.q0;
import com.amap.api.services.core.AMapException;
import java.util.Map;

/* JADX INFO: compiled from: BasicHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<T, V> extends r0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected T f70897n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Context f70900q;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected boolean f70896m = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f70899p = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f70901r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected String f70902s = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f70898o = 1;

    public a(Context context, T t10) {
        this.f70900q = context;
        this.f70897n = t10;
        this.f70917b = com.amap.api.services.core.b.c().f();
        this.f70916a = com.amap.api.services.core.b.c().b();
    }

    private String J() {
        String strA = a();
        if (strA == null) {
            return null;
        }
        try {
            int iIndexOf = strA.indexOf(".com/");
            int iIndexOf2 = strA.indexOf("?");
            return iIndexOf2 == -1 ? strA.substring(iIndexOf + 5) : strA.substring(iIndexOf + 5, iIndexOf2);
        } catch (Throwable unused) {
            return null;
        }
    }

    private V K() throws AMapException {
        Object obj;
        e eVarB;
        e.c cVarA;
        Object obj2;
        try {
            e.b bVarI = I();
            boolean zH = e.b().h(bVarI);
            boolean z10 = false;
            int i10 = 0;
            boolean z11 = false;
            V vF = null;
            while (i10 < this.f70898o) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        try {
                            int iE = com.amap.api.services.core.b.c().e();
                            q0.a.f71389a.c(this.f70900q);
                            a2.l();
                            if (zH && (cVarA = e.b().a(bVarI)) != null && (obj2 = cVarA.f70988a) != null) {
                                try {
                                    n.d(this.f70900q, bVarI.f70986a, cVarA.f70989b);
                                    z11 = true;
                                    vF = (V) obj2;
                                } catch (bh e10) {
                                    e = e10;
                                    z11 = true;
                                    vF = (V) obj2;
                                    n.c(this.f70900q, J(), System.currentTimeMillis() - jCurrentTimeMillis, z10);
                                    i10++;
                                    if (i10 >= this.f70898o) {
                                        if (!"http连接失败 - ConnectionException".equals(e.getMessage()) && !"socket 连接异常 - SocketException".equals(e.getMessage()) && !"未知的错误".equals(e.a()) && !"服务器连接失败 - UnknownServiceException".equals(e.getMessage())) {
                                            throw new AMapException(e.a(), 1, e.e());
                                        }
                                        throw new AMapException("http或socket连接失败 - ConnectionException", 1, e.e());
                                    }
                                    try {
                                        Thread.sleep(this.f70901r * 1000);
                                        if (zH && !z11) {
                                            e.b().e(bVarI, vF);
                                        }
                                    } catch (InterruptedException unused) {
                                        if (!"http连接失败 - ConnectionException".equals(e.getMessage()) && !"socket 连接异常 - SocketException".equals(e.getMessage()) && !"服务器连接失败 - UnknownServiceException".equals(e.getMessage())) {
                                            throw new AMapException(e.a(), 1, e.e());
                                        }
                                        throw new AMapException("http或socket连接失败 - ConnectionException", 1, e.e());
                                    }
                                    if (zH && !z11) {
                                        e.b().e(bVarI, obj);
                                    }
                                    throw th;
                                } catch (AMapException e11) {
                                    e = e11;
                                    z11 = true;
                                    vF = (V) obj2;
                                    n.c(this.f70900q, J(), System.currentTimeMillis() - jCurrentTimeMillis, z10);
                                    i10++;
                                    if (i10 >= this.f70898o) {
                                        throw e;
                                    }
                                    if (zH && !z11) {
                                        eVarB = e.b();
                                        eVarB.e(bVarI, vF);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z11 = true;
                                    obj = obj2;
                                    if (zH) {
                                        e.b().e(bVarI, obj);
                                    }
                                    throw th;
                                }
                            }
                            if (vF == null) {
                                g(iE == 1 ? b2.c.HTTP : b2.c.HTTPS);
                                c2 c2VarD = this.f70896m ? v1.d(this) : a2.n(this);
                                byte[] bArr = c2VarD.f70961a;
                                this.f70902s = c2VarD.f70964d;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                vF = F(bArr);
                                n.c(this.f70900q, J(), jCurrentTimeMillis2 - jCurrentTimeMillis, true);
                            }
                            i10 = this.f70898o;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = vF;
                    }
                } catch (bh e12) {
                    e = e12;
                } catch (AMapException e13) {
                    e = e13;
                }
                if (!zH || z11) {
                    z10 = false;
                } else {
                    eVarB = e.b();
                    eVarB.e(bVarI, vF);
                }
            }
            return vF;
        } catch (AMapException e14) {
            throw e14;
        } catch (Throwable th4) {
            th4.printStackTrace();
            throw new AMapException("未知错误");
        }
    }

    protected abstract V E(String str) throws AMapException;

    protected V F(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, "utf-8");
        } catch (Exception e10) {
            d3.h(e10, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        d3.j(str);
        return E(str);
    }

    protected abstract String G();

    public final V H() throws AMapException {
        String string;
        if (this.f70897n == null) {
            return null;
        }
        try {
            return K();
        } catch (AMapException e10) {
            String strJ = J();
            String str = this.f70902s;
            if (strJ != null) {
                String strE = e10.e();
                if (e10.c() == 0) {
                    int iB = e10.b();
                    if (iB == 0) {
                        string = "4";
                    } else {
                        int iPow = (int) Math.pow(10.0d, Math.floor(Math.log10(iB)));
                        string = String.valueOf((iPow * 4) + (iB % iPow));
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(e10.b());
                    string = sb2.toString();
                }
                if (string != null && string.length() > 0) {
                    i1.i(c3.a(true), strJ, strE, str, string);
                }
            }
            throw e10;
        }
    }

    protected e.b I() {
        return null;
    }

    @Override // com.amap.api.col.s.b2
    public final String k() {
        return "sea";
    }

    @Override // com.amap.api.col.s.b2
    public Map<String, String> n() {
        return null;
    }

    @Override // com.amap.api.col.s.b2
    public Map<String, String> o() {
        return null;
    }
}