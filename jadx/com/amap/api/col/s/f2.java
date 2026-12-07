package com.amap.api.col.s;

import com.amap.api.col.s.s1;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: LogEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f2 {
    public static int a(e2 e2Var) {
        s1 s1Var = null;
        try {
            try {
                if (e2Var.f71025f.e()) {
                    e2Var.f71025f.b(true);
                    s1 s1VarB = s1.b(new File(e2Var.f71020a), e2Var.f71021b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] bArrE = e(s1VarB, e2Var, arrayList);
                        if (bArrE != null && bArrE.length != 0) {
                            h1 h1Var = new h1(bArrE, e2Var.f71022c);
                            v1.b();
                            JSONObject jSONObject = new JSONObject(new String(v1.d(h1Var).f70961a));
                            if (jSONObject.has("code") && jSONObject.getInt("code") == 1) {
                                x2 x2Var = e2Var.f71025f;
                                if (x2Var != null) {
                                    x2Var.a(bArrE.length);
                                }
                                if (e2Var.f71025f.d() < Integer.MAX_VALUE) {
                                    b(s1VarB, arrayList);
                                } else {
                                    try {
                                        s1VarB.u();
                                    } catch (Throwable th) {
                                        i1.o(th, "ofm", "dlo");
                                    }
                                }
                                return bArrE.length;
                            }
                            s1Var = s1VarB;
                        }
                        try {
                            s1VarB.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        return -1;
                    } catch (Throwable th3) {
                        th = th3;
                        s1Var = s1VarB;
                        try {
                            i1.o(th, "leg", "uts");
                            if (s1Var != null) {
                                s1Var.close();
                            }
                            return -1;
                        } catch (Throwable th4) {
                            if (s1Var != null) {
                                try {
                                    s1Var.close();
                                } catch (Throwable th5) {
                                    th5.printStackTrace();
                                }
                            }
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
        } catch (Throwable th7) {
            th = th7;
        }
        if (s1Var != null) {
            s1Var.close();
        }
        return -1;
    }

    private static void b(s1 s1Var, List<String> list) {
        if (s1Var != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    s1Var.x(it.next());
                }
                s1Var.close();
            } catch (Throwable th) {
                i1.o(th, "ofm", "dlo");
            }
        }
    }

    public static void c(String str, byte[] bArr, e2 e2Var) throws Throwable {
        s1 s1VarB;
        OutputStream outputStreamB = null;
        try {
            if (d(e2Var.f71020a, str)) {
                return;
            }
            File file = new File(e2Var.f71020a);
            if (!file.exists()) {
                file.mkdirs();
            }
            s1VarB = s1.b(file, e2Var.f71021b);
            try {
                s1VarB.e(e2Var.f71023d);
                byte[] bArrB = e2Var.f71024e.b(bArr);
                s1.d dVarO = s1VarB.o(str);
                outputStreamB = dVarO.b();
                outputStreamB.write(bArrB);
                dVarO.c();
                s1VarB.p();
                try {
                    outputStreamB.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    s1VarB.close();
                    return;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            s1VarB = null;
        }
        if (outputStreamB != null) {
            try {
                outputStreamB.close();
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        }
        if (s1VarB == null) {
            throw th;
        }
        try {
            s1VarB.close();
            throw th;
        } catch (Throwable th6) {
            th6.printStackTrace();
            throw th;
        }
    }

    private static boolean d(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            i1.o(th, "leg", "fet");
            return false;
        }
    }

    private static byte[] e(s1 s1Var, e2 e2Var, List<String> list) {
        try {
            File fileC = s1Var.c();
            if (fileC != null && fileC.exists()) {
                int length = 0;
                for (String str : fileC.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrD = k2.d(s1Var, str2);
                        length += bArrD.length;
                        list.add(str2);
                        if (length > e2Var.f71025f.d()) {
                            break;
                        }
                        e2Var.f71026g.c(bArrD);
                    }
                }
                if (length <= 0) {
                    return null;
                }
                return e2Var.f71026g.a();
            }
        } catch (Throwable th) {
            i1.o(th, "leg", "gCo");
        }
        return new byte[0];
    }
}