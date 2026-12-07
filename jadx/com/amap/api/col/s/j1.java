package com.amap.api.col.s;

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
/* JADX INFO: loaded from: classes3.dex */
public class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakReference<e2> f71169a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f71170b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static WeakReference<x2> f71171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference<x2> f71172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String[] f71173e = new String[10];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f71174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f71175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f71176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static t0 f71177i;

    /* JADX INFO: compiled from: ErrorLogManager.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f71178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f71179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x2 f71180c;

        a(Context context, String str, x2 x2Var) {
            this.f71178a = context;
            this.f71179b = str;
            this.f71180c = x2Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                synchronized (j1.class) {
                    try {
                        e2 e2VarA = k2.a(j1.f71169a);
                        k2.c(this.f71178a, e2VarA, this.f71179b, 1000, 4096000, "1");
                        e2VarA.f71025f = this.f71180c;
                        if (e2VarA.f71026g == null) {
                            Context context = this.f71178a;
                            e2VarA.f71026g = new o2(new n2(context, new s2(), new o1(new q1(new r1())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", k0.i(context), o0.V(this.f71178a), o0.U(this.f71178a), k0.f(this.f71178a), Build.MODEL, k0.d(this.f71178a), k0.g(this.f71178a), Build.VERSION.RELEASE));
                        }
                        e2VarA.f71027h = 3600000;
                        f2.a(e2VarA);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                i1.o(th2, "lg", "pul");
            }
        }
    }

    private static t0 a(String str) {
        List<t0> listB = g1.b();
        if (listB == null) {
            listB = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (t0 t0Var : listB) {
                if (g1.f(t0Var.i(), str)) {
                    return t0Var;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return u0.a();
                } catch (bh e10) {
                    e10.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    t0 t0VarQ = u0.q();
                    t0VarQ.b();
                    return t0VarQ;
                } catch (bh e11) {
                    e11.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0104 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00b8 -> B:107:0x00fb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String b(List<t0> list) {
        t1 t1Var;
        FileInputStream fileInputStream;
        File file;
        try {
            try {
                file = new File("/data/anr/traces.txt");
            } catch (Throwable th) {
                i1.o(th, "alg", "getA");
            }
        } catch (FileNotFoundException unused) {
            t1Var = null;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            t1Var = null;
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
            t1Var = new t1(fileInputStream, s1.f71401p);
            boolean z10 = false;
            while (true) {
                try {
                    String strTrim = t1Var.a().trim();
                    if (strTrim.contains("pid")) {
                        while (!strTrim.startsWith("\"main\"")) {
                            strTrim = t1Var.a();
                        }
                        z10 = true;
                    }
                    if (!strTrim.equals("") || !z10) {
                        if (z10) {
                            try {
                                if (f71174f > 9) {
                                    f71174f = 0;
                                }
                                String[] strArr = f71173e;
                                int i10 = f71174f;
                                strArr[i10] = strTrim;
                                f71174f = i10 + 1;
                            } catch (Throwable th3) {
                                i1.o(th3, "alg", "aDa");
                            }
                            int i11 = f71176h;
                            if (i11 == 5) {
                                break;
                            }
                            if (f71175g) {
                                f71176h = i11 + 1;
                            } else {
                                Iterator<t0> it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        t0 next = it.next();
                                        boolean zH = g1.h(next.i(), strTrim);
                                        f71175g = zH;
                                        if (zH) {
                                            f71177i = next;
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
                        i1.o(th, "alg", "getA");
                        if (t1Var != null) {
                            try {
                                t1Var.close();
                            } catch (Throwable th5) {
                                i1.o(th5, "alg", "getA");
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (f71175g) {
                        }
                    } finally {
                    }
                }
            }
            try {
                t1Var.close();
            } catch (Throwable th6) {
                i1.o(th6, "alg", "getA");
            }
            fileInputStream.close();
            break;
        } catch (FileNotFoundException unused4) {
            t1Var = null;
        } catch (Throwable th7) {
            th = th7;
            t1Var = null;
        }
        if (f71175g) {
            return j();
        }
        return null;
        if (t1Var != null) {
            try {
                t1Var.close();
            } catch (Throwable th8) {
                i1.o(th8, "alg", "getA");
            }
        }
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        if (f71175g) {
        }
    }

    static void d(Context context) {
        String strB;
        t0 t0Var;
        List<t0> listB = g1.b();
        if (listB == null || listB.size() == 0 || (strB = b(listB)) == null || "".equals(strB) || (t0Var = f71177i) == null) {
            return;
        }
        e(context, t0Var, 2, "ANR", strB);
    }

    private static void e(Context context, t0 t0Var, int i10, String str, String str2) {
        String str3;
        String strB = u0.b(System.currentTimeMillis());
        String strB2 = k2.b(context, t0Var);
        k0.a(context);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strB2);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(strB);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i10);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str);
        stringBuffer.append("\",\"detail\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\"");
        String string = stringBuffer.toString();
        if (string == null || "".equals(string)) {
            return;
        }
        String strD = s0.d(str2);
        if (i10 == 1) {
            str3 = g1.f71066b;
        } else if (i10 == 2) {
            str3 = g1.f71068d;
        } else if (i10 != 0) {
            return;
        } else {
            str3 = g1.f71067c;
        }
        String str4 = str3;
        e2 e2VarA = k2.a(f71169a);
        k2.c(context, e2VarA, str4, 1000, 4096000, "1");
        if (e2VarA.f71024e == null) {
            e2VarA.f71024e = new n1(new o1(new q1(new r1())));
        }
        try {
            f2.c(strD, u0.p(string.replaceAll("\n", "<br/>")), e2VarA);
        } catch (Throwable unused) {
        }
    }

    private static void f(Context context, x2 x2Var, String str) {
        i1.n().submit(new a(context, str, x2Var));
    }

    public static void g(Context context, Throwable th, int i10, String str, String str2) {
        String strE = u0.e(th);
        t0 t0VarA = a(strE);
        if (i(t0VarA)) {
            String strReplaceAll = strE.replaceAll("\n", "<br/>");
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
            e(context, t0VarA, i10, string, sb2.toString());
        }
    }

    static void h(t0 t0Var, Context context, String str, String str2) {
        if (!i(t0Var) || str == null || "".equals(str)) {
            return;
        }
        e(context, t0Var, 1, str, str2);
    }

    private static boolean i(t0 t0Var) {
        return t0Var != null && t0Var.h();
    }

    private static String j() {
        StringBuilder sb2 = new StringBuilder();
        try {
            for (int i10 = f71174f; i10 < 10 && i10 <= 9; i10++) {
                sb2.append(f71173e[i10]);
            }
            for (int i11 = 0; i11 < f71174f; i11++) {
                sb2.append(f71173e[i11]);
            }
        } catch (Throwable th) {
            i1.o(th, "alg", "gLI");
        }
        return sb2.toString();
    }

    static void k(Context context) {
        v2 v2Var = new v2(f71170b);
        f71170b = false;
        f(context, v2Var, g1.f71067c);
    }

    static void l(Context context) {
        WeakReference<x2> weakReference = f71171c;
        if (weakReference == null || weakReference.get() == null) {
            f71171c = new WeakReference<>(new w2(context, 3600000, "hKey", new y2(context)));
        }
        f(context, f71171c.get(), g1.f71068d);
    }

    static void m(Context context) {
        WeakReference<x2> weakReference = f71172d;
        if (weakReference == null || weakReference.get() == null) {
            f71172d = new WeakReference<>(new w2(context, 3600000, "gKey", new y2(context)));
        }
        f(context, f71172d.get(), g1.f71066b);
    }
}