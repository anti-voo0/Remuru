package com.loc;

import com.loc.bm;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: LogEngine.java */
/* JADX INFO: loaded from: classes5.dex */
public final class by {
    public static int a(bx bxVar) {
        bm bmVar = null;
        try {
            try {
                if (bxVar.f91827f.c()) {
                    bxVar.f91827f.a(true);
                    bm bmVarA = bm.a(new File(bxVar.f91822a), bxVar.f91823b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] bArrA = a(bmVarA, bxVar, arrayList);
                        if (bArrA != null && bArrA.length != 0) {
                            av avVar = new av(bArrA, bxVar.f91824c);
                            bp.a();
                            JSONObject jSONObject = new JSONObject(new String(bp.a(avVar).f91808a));
                            if (jSONObject.has("code") && jSONObject.getInt("code") == 1) {
                                cq cqVar = bxVar.f91827f;
                                if (cqVar != null) {
                                    cqVar.a(bArrA.length);
                                }
                                if (bxVar.f91827f.b() < Integer.MAX_VALUE) {
                                    a(bmVarA, arrayList);
                                } else {
                                    try {
                                        bmVarA.d();
                                    } catch (Throwable th) {
                                        aw.b(th, "ofm", "dlo");
                                    }
                                }
                                return bArrA.length;
                            }
                            bmVar = bmVarA;
                        }
                        try {
                            bmVarA.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        return -1;
                    } catch (Throwable th3) {
                        th = th3;
                        bmVar = bmVarA;
                        try {
                            aw.b(th, "leg", "uts");
                            if (bmVar != null) {
                                bmVar.close();
                            }
                            return -1;
                        } catch (Throwable th4) {
                            if (bmVar != null) {
                                try {
                                    bmVar.close();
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
        if (bmVar != null) {
            bmVar.close();
        }
        return -1;
    }

    private static void a(bm bmVar, List<String> list) {
        if (bmVar != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    bmVar.c(it.next());
                }
                bmVar.close();
            } catch (Throwable th) {
                aw.b(th, "ofm", "dlo");
            }
        }
    }

    public static void a(String str, byte[] bArr, bx bxVar) throws Throwable {
        bm bmVarA;
        OutputStream outputStreamA = null;
        try {
            if (a(bxVar.f91822a, str)) {
                return;
            }
            File file = new File(bxVar.f91822a);
            if (!file.exists()) {
                file.mkdirs();
            }
            bmVarA = bm.a(file, bxVar.f91823b);
            try {
                bmVarA.a(bxVar.f91825d);
                byte[] bArrB = bxVar.f91826e.b(bArr);
                bm.a aVarB = bmVarA.b(str);
                outputStreamA = aVarB.a();
                outputStreamA.write(bArrB);
                aVarB.b();
                bmVarA.c();
                try {
                    outputStreamA.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    bmVarA.close();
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
            bmVarA = null;
        }
        if (outputStreamA != null) {
            try {
                outputStreamA.close();
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        }
        if (bmVarA == null) {
            throw th;
        }
        try {
            bmVarA.close();
            throw th;
        } catch (Throwable th6) {
            th6.printStackTrace();
            throw th;
        }
    }

    private static boolean a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            aw.b(th, "leg", "fet");
            return false;
        }
    }

    private static byte[] a(bm bmVar, bx bxVar, List<String> list) {
        try {
            File fileB = bmVar.b();
            if (fileB != null && fileB.exists()) {
                int length = 0;
                for (String str : fileB.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrA = cd.a(bmVar, str2);
                        length += bArrA.length;
                        list.add(str2);
                        if (length > bxVar.f91827f.b()) {
                            break;
                        }
                        bxVar.f91828g.b(bArrA);
                    }
                }
                if (length <= 0) {
                    return null;
                }
                return bxVar.f91828g.a();
            }
        } catch (Throwable th) {
            aw.b(th, "leg", "gCo");
        }
        return new byte[0];
    }
}