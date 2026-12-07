package com.loc;

import android.content.Context;
import android.database.Cursor;
import android.net.Proxy;
import android.net.Uri;
import android.text.TextUtils;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: ProxyUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class w {
    private static String a() {
        String defaultHost;
        try {
            defaultHost = Proxy.getDefaultHost();
        } catch (Throwable th) {
            aw.b(th, "pu", "gdh");
            defaultHost = null;
        }
        return defaultHost == null ? "null" : defaultHost;
    }

    private static int b() {
        try {
            return Proxy.getDefaultPort();
        } catch (Throwable th) {
            aw.b(th, "pu", "gdp");
            return -1;
        }
    }

    private static boolean c(Context context) {
        return p.j(context) == 0;
    }

    private static String a(String str) {
        return y.c(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd A[PHI: r10 r11
      0x00bd: PHI (r10v27 java.lang.Object) = (r10v23 java.lang.Object), (r10v32 java.lang.Object) binds: [B:54:0x00ba, B:39:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r11v15 int) = (r11v14 int), (r11v16 int) binds: [B:54:0x00ba, B:39:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0100 A[Catch: all -> 0x00ec, TryCatch #4 {all -> 0x00ec, blocks: (B:66:0x00d7, B:76:0x00f5, B:78:0x0100, B:80:0x0114, B:82:0x011a, B:86:0x0125, B:90:0x012f, B:92:0x0135, B:94:0x013b, B:98:0x0146), top: B:126:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012c A[PHI: r10
      0x012c: PHI (r10v9 java.lang.Object) = (r10v4 java.lang.Object), (r10v11 java.lang.Object) binds: [B:91:0x0133, B:87:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.ContentResolver, android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static java.net.Proxy b(Context context) {
        Cursor cursorQuery;
        Object objA;
        String strL;
        String str;
        int iB;
        boolean z10;
        boolean z11;
        if (!c(context)) {
            return null;
        }
        Uri uri = Uri.parse("content://telephony/carriers/preferapn");
        boolean z12 = false;
        int i10 = 80;
        int i11 = 0;
        try {
            try {
                cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            } finally {
            }
        } catch (SecurityException e10) {
            e = e10;
            i11 = -1;
            cursorQuery = null;
            objA = null;
        } catch (Throwable th) {
            th = th;
            i11 = -1;
            cursorQuery = null;
            objA = null;
        }
        if (cursorQuery != null) {
            try {
            } catch (SecurityException e11) {
                e = e11;
                i11 = -1;
            } catch (Throwable th2) {
                th = th2;
                i11 = -1;
            }
            if (cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("apn"));
                String lowerCase = string;
                objA = uri;
                if (string != null) {
                    Locale locale = Locale.US;
                    lowerCase = string.toLowerCase(locale);
                    objA = locale;
                }
                try {
                    try {
                    } catch (SecurityException e12) {
                        e = e12;
                        aw.b(e, "pu", "ghp");
                        strL = p.l(context);
                        if (strL == null) {
                            String lowerCase2 = strL.toLowerCase(Locale.US);
                            String strA = a();
                            int iB2 = b();
                            if (lowerCase2.indexOf("ctwap") != -1) {
                                objA = objA;
                                if (!TextUtils.isEmpty(strA)) {
                                    objA = objA;
                                    if (!strA.equals("null")) {
                                        objA = strA;
                                        z12 = true;
                                    }
                                }
                                if (!z12) {
                                    objA = a("QMTAuMC4wLjIwMA==");
                                }
                                if (iB2 != -1) {
                                    i10 = iB2;
                                }
                            } else if (lowerCase2.indexOf("wap") != -1) {
                                objA = objA;
                                if (!TextUtils.isEmpty(strA)) {
                                    objA = objA;
                                    if (!strA.equals("null")) {
                                        objA = strA;
                                        z12 = true;
                                    }
                                }
                                if (!z12) {
                                    objA = a("QMTAuMC4wLjE3Mg==");
                                }
                            }
                            if (str == 0) {
                            }
                        } else {
                            i10 = i11;
                        }
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable th3) {
                                th = th3;
                                aw.b(th, "pu", "gPx2");
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        aw.b(th, "pu", "gPx1");
                        th.printStackTrace();
                        str = objA;
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                                str = objA;
                            } catch (Throwable th5) {
                                aw.b(th5, "pu", "gPx2");
                                str = objA;
                            }
                        }
                        if (str == 0) {
                        }
                    }
                } catch (SecurityException e13) {
                    e = e13;
                    objA = null;
                    aw.b(e, "pu", "ghp");
                    strL = p.l(context);
                    if (strL == null) {
                    }
                    if (cursorQuery != null) {
                    }
                    i11 = i10;
                    str = objA;
                    if (str == 0) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                    objA = null;
                    aw.b(th, "pu", "gPx1");
                    th.printStackTrace();
                    str = objA;
                    if (cursorQuery != null) {
                    }
                    if (str == 0) {
                    }
                }
                if (lowerCase == null || !lowerCase.contains("ctwap")) {
                    if (lowerCase == null || !lowerCase.contains("wap")) {
                        i10 = -1;
                        objA = null;
                    } else {
                        String strA2 = a();
                        iB = b();
                        if (TextUtils.isEmpty(strA2) || strA2.equals("null")) {
                            z10 = false;
                            objA = null;
                        } else {
                            objA = strA2;
                            z10 = true;
                        }
                        if (!z10) {
                            objA = a("QMTAuMC4wLjE3Mg==");
                        }
                        if (iB != -1) {
                            i10 = iB;
                        }
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th7) {
                            th = th7;
                            aw.b(th, "pu", "gPx2");
                        }
                    }
                    i11 = i10;
                    str = objA;
                } else {
                    String strA3 = a();
                    iB = b();
                    if (TextUtils.isEmpty(strA3) || strA3.equals("null")) {
                        z11 = false;
                        objA = null;
                    } else {
                        objA = strA3;
                        z11 = true;
                    }
                    if (!z11) {
                        objA = a("QMTAuMC4wLjIwMA==");
                    }
                    if (iB != -1) {
                    }
                    if (cursorQuery != null) {
                    }
                    i11 = i10;
                    str = objA;
                }
            }
        }
        if (str == 0) {
            return null;
        }
        try {
            if (str.length() <= 0 || i11 == -1) {
                return null;
            }
            return new java.net.Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(str, i11));
        } catch (Throwable th8) {
            at.a(th8, "pu", "gp2");
            th8.printStackTrace();
            return null;
        }
    }

    public static java.net.Proxy a(Context context) {
        try {
            return a(context, new URI("http://restsdk.amap.com"));
        } catch (Throwable th) {
            aw.b(th, "pu", "gp");
            return null;
        }
    }

    private static java.net.Proxy a(Context context, URI uri) {
        java.net.Proxy proxy;
        if (c(context)) {
            try {
                List<java.net.Proxy> listSelect = ProxySelector.getDefault().select(uri);
                if (listSelect != null && !listSelect.isEmpty() && (proxy = listSelect.get(0)) != null) {
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        return proxy;
                    }
                }
                return null;
            } catch (Throwable th) {
                aw.b(th, "pu", "gpsc");
            }
        }
        return null;
    }
}