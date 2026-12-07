package com.loc;

import android.content.Context;
import android.os.Build;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ErrorLogManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakReference<bx> f91617a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f91618b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static WeakReference<cq> f91619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference<cq> f91620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String[] f91621e = new String[10];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f91622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f91623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f91624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static x f91625i;

    private static x a(String str) {
        List<x> listA = au.a();
        if (listA == null) {
            listA = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (x xVar : listA) {
                if (au.a(xVar.f(), str)) {
                    return xVar;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return y.a();
                } catch (l e10) {
                    e10.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    x xVarB = y.b();
                    xVarB.a(true);
                    return xVarB;
                } catch (l e11) {
                    e11.printStackTrace();
                }
            }
        }
        return null;
    }

    private static String b() {
        StringBuilder sb2 = new StringBuilder();
        try {
            for (int i10 = f91622f; i10 < 10 && i10 <= 9; i10++) {
                sb2.append(f91621e[i10]);
            }
            for (int i11 = 0; i11 < f91622f; i11++) {
                sb2.append(f91621e[i11]);
            }
        } catch (Throwable th) {
            aw.b(th, "alg", "gLI");
        }
        return sb2.toString();
    }

    static void c(Context context) {
        WeakReference<cq> weakReference = f91619c;
        if (weakReference == null || weakReference.get() == null) {
            f91619c = new WeakReference<>(new cp(context, 3600000, "hKey", new cr(context)));
        }
        a(context, f91619c.get(), au.f91594d);
    }

    static void d(Context context) {
        WeakReference<cq> weakReference = f91620d;
        if (weakReference == null || weakReference.get() == null) {
            f91620d = new WeakReference<>(new cp(context, 3600000, "gKey", new cr(context)));
        }
        a(context, f91620d.get(), au.f91592b);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0104 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00b8 -> B:107:0x00fb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(List<x> list) {
        bn bnVar;
        FileInputStream fileInputStream;
        File file;
        try {
            try {
                file = new File("/data/anr/traces.txt");
            } catch (Throwable th) {
                aw.b(th, "alg", "getA");
            }
        } catch (FileNotFoundException unused) {
            bnVar = null;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            bnVar = null;
            fileInputStream = null;
        }
        if (!file.exists()) {
            return null;
        }
        fileInputStream = new FileInputStream(file);
        try {
            if (fileInputStream.available() > 1024000) {
                fileInputStream.skip(r3 - 1024000);
            }
            bnVar = new bn(fileInputStream, bm.f91645b);
            boolean z10 = false;
            while (true) {
                try {
                    String strTrim = bnVar.a().trim();
                    if (strTrim.contains("pid")) {
                        while (!strTrim.startsWith("\"main\"")) {
                            strTrim = bnVar.a();
                        }
                        z10 = true;
                    }
                    if (!strTrim.equals("") || !z10) {
                        if (z10) {
                            try {
                                if (f91622f > 9) {
                                    f91622f = 0;
                                }
                                String[] strArr = f91621e;
                                int i10 = f91622f;
                                strArr[i10] = strTrim;
                                f91622f = i10 + 1;
                            } catch (Throwable th3) {
                                aw.b(th3, "alg", "aDa");
                            }
                            int i11 = f91624h;
                            if (i11 == 5) {
                                break;
                            }
                            if (f91623g) {
                                f91624h = i11 + 1;
                            } else {
                                Iterator<x> it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        x next = it.next();
                                        boolean zB = au.b(next.f(), strTrim);
                                        f91623g = zB;
                                        if (zB) {
                                            f91625i = next;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (EOFException unused2) {
                } catch (FileNotFoundException unused3) {
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        aw.b(th, "alg", "getA");
                        if (bnVar != null) {
                            try {
                                bnVar.close();
                            } catch (Throwable th5) {
                                aw.b(th5, "alg", "getA");
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (f91623g) {
                        }
                    } finally {
                    }
                }
            }
            try {
                bnVar.close();
            } catch (Throwable th6) {
                aw.b(th6, "alg", "getA");
            }
            fileInputStream.close();
            break;
        } catch (FileNotFoundException unused4) {
            bnVar = null;
        } catch (Throwable th7) {
            th = th7;
            bnVar = null;
        }
        if (f91623g) {
            return b();
        }
        return null;
        if (bnVar != null) {
            try {
                bnVar.close();
            } catch (Throwable th8) {
                aw.b(th8, "alg", "getA");
            }
        }
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        if (f91623g) {
        }
    }

    static void b(Context context) {
        co coVar = new co(f91618b);
        f91618b = false;
        a(context, coVar, au.f91593c);
    }

    static void a(Context context) {
        String strA;
        x xVar;
        List<x> listA = au.a();
        if (listA == null || listA.size() == 0 || (strA = a(listA)) == null || "".equals(strA) || (xVar = f91625i) == null) {
            return;
        }
        a(context, xVar, 2, "ANR", strA);
    }

    private static void a(final Context context, final cq cqVar, final String str) {
        ct.a().b(new cu() { // from class: com.loc.ax.1
            @Override // com.loc.cu
            public final void a() {
                try {
                    synchronized (ax.class) {
                        try {
                            bx bxVarA = cd.a(ax.f91617a);
                            cd.a(context, bxVarA, str, 1000, 4096000, "1");
                            bxVarA.f91827f = cqVar;
                            if (bxVarA.f91828g == null) {
                                bxVarA.f91828g = new ch(new cg(context, new cl(), new bh(new bj(new bk())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", m.f(context), p.k(), p.p(context), m.c(context), Build.MODEL, m.b(context), m.d(context), Build.VERSION.RELEASE));
                            }
                            bxVarA.f91829h = 3600000;
                            by.a(bxVarA);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    aw.b(th2, "lg", "pul");
                }
            }
        });
    }

    private static void a(Context context, x xVar, int i10, String str, String str2) {
        String str3;
        String strA = cd.a();
        String strA2 = cd.a(context, xVar);
        m.a(context);
        String strA3 = cd.a(strA2, strA, i10, str, str2);
        if (strA3 == null || "".equals(strA3)) {
            return;
        }
        String strB = t.b(str2);
        if (i10 == 1) {
            str3 = au.f91592b;
        } else if (i10 == 2) {
            str3 = au.f91594d;
        } else if (i10 != 0) {
            return;
        } else {
            str3 = au.f91593c;
        }
        String str4 = str3;
        bx bxVarA = cd.a(f91617a);
        cd.a(context, bxVarA, str4, 1000, 4096000, "1");
        if (bxVarA.f91826e == null) {
            bxVarA.f91826e = new bg(new bh(new bj(new bk())));
        }
        try {
            by.a(strB, y.a(strA3.replaceAll("\n", "<br/>")), bxVarA);
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, Throwable th, int i10, String str, String str2) {
        String strA = y.a(th);
        x xVarA = a(strA);
        if (a(xVarA)) {
            String strReplaceAll = strA.replaceAll("\n", "<br/>");
            String string = th.toString();
            if (string == null || "".equals(string)) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            if (str != null) {
                sb2.append("class:");
                sb2.append(str);
            }
            if (str2 != null) {
                androidx.concurrent.futures.a.a(sb2, " method:", str2, "$<br/>");
            }
            sb2.append(strReplaceAll);
            a(context, xVarA, i10, string, sb2.toString());
        }
    }

    static void a(x xVar, Context context, String str, String str2) {
        if (!a(xVar) || str == null || "".equals(str)) {
            return;
        }
        a(context, xVar, 1, str, str2);
    }

    private static boolean a(x xVar) {
        return xVar != null && xVar.e();
    }
}