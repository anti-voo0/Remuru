package com.loc;

import android.content.Context;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: Privacy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f92777a = b.Unknow;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d f92778b = d.Unknow;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile String f92779c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile String f92780d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile long f92781e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile a f92782f = a.Unknow;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile long f92783g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile String f92784h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile String f92785i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile long f92786j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile long f92787k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f92788l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile boolean f92789m = true;

    /* JADX INFO: compiled from: Privacy.java */
    public enum a {
        Unknow(-1),
        NotAgree(0),
        DidAgree(1);


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f92799d;

        a(int i10) {
            this.f92799d = i10;
        }

        public final int a() {
            return this.f92799d;
        }

        public static a a(int i10) {
            a aVar = NotAgree;
            if (i10 == aVar.a()) {
                return aVar;
            }
            a aVar2 = DidAgree;
            return i10 == aVar2.a() ? aVar2 : Unknow;
        }
    }

    /* JADX INFO: compiled from: Privacy.java */
    public enum b {
        Unknow(-1),
        NotContain(0),
        DidContain(1);


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f92804d;

        b(int i10) {
            this.f92804d = i10;
        }

        public final int a() {
            return this.f92804d;
        }

        public static b a(int i10) {
            b bVar = NotContain;
            if (i10 == bVar.a()) {
                return bVar;
            }
            b bVar2 = DidContain;
            return i10 == bVar2.a() ? bVar2 : Unknow;
        }
    }

    /* JADX INFO: compiled from: Privacy.java */
    public enum c {
        SuccessCode(0),
        ShowUnknowCode(555570),
        ShowNoShowCode(555571),
        InfoUnknowCode(555572),
        InfoNotContainCode(555573),
        AgreeUnknowCode(555574),
        AgreeNotAgreeCode(555575),
        InvaildUserKeyCode(CameraAccessExceptionCompat.f3217j),
        IllegalArgument(20001);


        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f92815j;

        c(int i10) {
            this.f92815j = i10;
        }

        public final int a() {
            return this.f92815j;
        }
    }

    /* JADX INFO: compiled from: Privacy.java */
    public enum d {
        Unknow(-1),
        NotShow(0),
        DidShow(1);


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f92820d;

        d(int i10) {
            this.f92820d = i10;
        }

        public final int a() {
            return this.f92820d;
        }

        public static d a(int i10) {
            d dVar = NotShow;
            if (i10 == dVar.a()) {
                return dVar;
            }
            d dVar2 = DidShow;
            return i10 == dVar2.a() ? dVar2 : Unknow;
        }
    }

    public static synchronized v a(Context context, x xVar) {
        boolean z10;
        final Context context2;
        try {
            if (context == null || xVar == null) {
                return new v(c.IllegalArgument, xVar);
            }
            if (!f92788l) {
                e(context);
                f92788l = true;
            }
            v vVar = null;
            if (f92778b != d.DidShow) {
                if (f92778b == d.Unknow) {
                    vVar = new v(c.ShowUnknowCode, xVar);
                } else if (f92778b == d.NotShow) {
                    vVar = new v(c.ShowNoShowCode, xVar);
                }
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10 && f92777a != b.DidContain) {
                if (f92777a == b.Unknow) {
                    vVar = new v(c.InfoUnknowCode, xVar);
                } else if (f92777a == b.NotContain) {
                    vVar = new v(c.InfoNotContainCode, xVar);
                }
                z10 = false;
            }
            if (z10 && f92782f != a.DidAgree) {
                if (f92782f == a.Unknow) {
                    vVar = new v(c.AgreeUnknowCode, xVar);
                } else if (f92782f == a.NotAgree) {
                    vVar = new v(c.AgreeNotAgreeCode, xVar);
                }
                z10 = false;
            }
            if (f92787k != f92786j) {
                final long j10 = f92786j;
                f92787k = f92786j;
                try {
                    final JSONObject jSONObject = new JSONObject();
                    jSONObject.put("privacyInfo", f92777a.a());
                    jSONObject.put("privacyShow", f92778b.a());
                    jSONObject.put("showTime", f92781e);
                    jSONObject.put("show2SDK", f92779c);
                    jSONObject.put("show2SDKVer", f92780d);
                    jSONObject.put("privacyAgree", f92782f.a());
                    jSONObject.put("agreeTime", f92783g);
                    jSONObject.put("agree2SDK", f92784h);
                    jSONObject.put("agree2SDKVer", f92785i);
                    final boolean z11 = f92789m;
                    context2 = context;
                    ct.a().b(new cu() { // from class: com.loc.u.2
                        @Override // com.loc.cu
                        public final void a() {
                            if (z11) {
                                ArrayList arrayListB = u.b(u.f(context2));
                                int size = arrayListB.size();
                                int i10 = 0;
                                while (i10 < size) {
                                    Object obj = arrayListB.get(i10);
                                    i10++;
                                    u.a(context2, ((File) obj).getName());
                                }
                            }
                            u.d(context2);
                            u.a(context2, jSONObject, j10);
                            boolean zB = u.b(context2, jSONObject);
                            if (zB) {
                                u.b(context2, u.b(j10));
                            }
                            if (z11) {
                                u.b(context2);
                            }
                            if (zB) {
                                return;
                            }
                            u.a(context2, u.b(j10));
                        }
                    });
                } catch (Throwable unused) {
                    context2 = context;
                }
            } else {
                context2 = context;
                if (f92789m) {
                    ct.a().b(new cu() { // from class: com.loc.u.1
                        @Override // com.loc.cu
                        public final void a() {
                            ArrayList arrayListB = u.b(u.f(context2));
                            int size = arrayListB.size();
                            int i10 = 0;
                            while (i10 < size) {
                                Object obj = arrayListB.get(i10);
                                i10++;
                                u.a(context2, ((File) obj).getName());
                            }
                            u.b(context2);
                        }
                    });
                }
            }
            f92789m = false;
            String strF = m.f(context2);
            if (strF == null || strF.length() <= 0) {
                vVar = new v(c.InvaildUserKeyCode, xVar);
                xVar.a();
                String.format("获取apikey失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(vVar.f92821a.a()), vVar.f92822b);
            }
            if (z10) {
                vVar = new v(c.SuccessCode, xVar);
            } else {
                xVar.a();
                String.format("隐私合规校验失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(vVar.f92821a.a()), vVar.f92822b);
            }
            return vVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(long j10) {
        return String.format("%d-%s", Long.valueOf(j10), "privacy.data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void d(Context context) {
        if (context == null) {
            return;
        }
        if (!f92788l) {
            e(context);
            f92788l = true;
        }
        try {
            be.a(context, "AMap.privacy.data", "AMap.privacy.data", String.format("%d&%d&%d&%s&%s&%d&%d&%s&%s&%d&%d", Integer.valueOf(f92777a.a()), Integer.valueOf(f92778b.a()), Long.valueOf(f92781e), f92779c, f92780d, Integer.valueOf(f92782f.a()), Long.valueOf(f92783g), f92784h, f92785i, Long.valueOf(f92786j), Long.valueOf(f92787k)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static void e(Context context) {
        String strA;
        if (context == null) {
            return;
        }
        try {
            strA = be.a(context, "AMap.privacy.data", "AMap.privacy.data");
        } catch (Throwable th) {
            th.printStackTrace();
            strA = null;
        }
        if (strA == null) {
            return;
        }
        String[] strArrSplit = strA.split("&");
        if (strArrSplit.length != 11) {
            return;
        }
        try {
            f92777a = b.a(Integer.parseInt(strArrSplit[0]));
            f92778b = d.a(Integer.parseInt(strArrSplit[1]));
            f92781e = Long.parseLong(strArrSplit[2]);
            f92780d = strArrSplit[3];
            f92780d = strArrSplit[4];
            f92782f = a.a(Integer.parseInt(strArrSplit[5]));
            f92783g = Long.parseLong(strArrSplit[6]);
            f92784h = strArrSplit[7];
            f92785i = strArrSplit[8];
            f92786j = Long.parseLong(strArrSplit[9]);
            f92787k = Long.parseLong(strArrSplit[10]);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String f(Context context) {
        return androidx.camera.core.k.a(context.getFilesDir().getAbsolutePath(), "/AMap/Privacy/Upload");
    }

    private static String g(Context context) {
        return androidx.camera.core.k.a(context.getFilesDir().getAbsolutePath(), "/AMap/Privacy/Reload");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArrayList<File> b(String str) {
        ArrayList<File> arrayList = new ArrayList<>();
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        arrayList.add(file2);
                    }
                }
            }
        }
        return arrayList;
    }

    static /* synthetic */ void b(Context context) {
        String[] strArrSplit;
        try {
            ArrayList<File> arrayListB = b(g(context));
            int size = arrayListB.size();
            int i10 = 0;
            while (i10 < size) {
                File file = arrayListB.get(i10);
                i10++;
                File file2 = file;
                try {
                    String name = file2.getName();
                    if (name.endsWith("-privacy.data") && (((strArrSplit = name.split("-")) != null || strArrSplit.length == 2) && Long.parseLong(strArrSplit[0]) > 0)) {
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        byte[] bArr = new byte[fileInputStream.available()];
                        fileInputStream.read(bArr);
                        if (b(context, new JSONObject(new String(be.b(context, bArr))))) {
                            file2.delete();
                        }
                    } else {
                        file2.delete();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    static /* synthetic */ void b(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(f(context) + "/" + str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static synchronized void a(Context context, a aVar, x xVar) {
        if (context == null || xVar == null) {
            return;
        }
        try {
            if (!f92788l) {
                e(context);
                f92788l = true;
            }
            if (aVar != f92782f) {
                f92782f = aVar;
                f92784h = xVar.a();
                f92785i = xVar.b();
                long jCurrentTimeMillis = System.currentTimeMillis();
                f92783g = jCurrentTimeMillis;
                f92786j = jCurrentTimeMillis;
                d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context, JSONObject jSONObject) {
        try {
            ay ayVar = new ay();
            ayVar.f91630b = context;
            ayVar.f91629a = jSONObject;
            new bp();
            bv bvVarA = bp.a(ayVar);
            if (bvVarA == null) {
                return false;
            }
            JSONObject jSONObject2 = new JSONObject(y.a(bvVarA.f91808a));
            if (jSONObject2.has("status")) {
                return jSONObject2.getInt("status") == 1;
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private static synchronized void a(Context context, d dVar, b bVar, x xVar) {
        if (context == null || xVar == null) {
            return;
        }
        try {
            if (!f92788l) {
                e(context);
                f92788l = true;
            }
            Boolean bool = Boolean.FALSE;
            if (dVar != f92778b) {
                bool = Boolean.TRUE;
                f92778b = dVar;
            }
            if (bVar != f92777a) {
                bool = Boolean.TRUE;
                f92777a = bVar;
            }
            if (bool.booleanValue()) {
                f92779c = xVar.a();
                f92780d = xVar.b();
                long jCurrentTimeMillis = System.currentTimeMillis();
                f92781e = jCurrentTimeMillis;
                f92786j = jCurrentTimeMillis;
                d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    static /* synthetic */ void a(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(f(context) + "/" + str);
            if (file.exists()) {
                File file2 = new File(g(context) + "/" + str);
                if (!file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                file.renameTo(file2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    static /* synthetic */ void a(Context context, JSONObject jSONObject, long j10) {
        byte[] bArrA;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            bArrA = be.a(context, jSONObject.toString().getBytes());
            String strB = b(j10);
            File file = new File(f(context) + "/" + strB);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(bArrA);
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } catch (Throwable th3) {
            fileOutputStream2 = fileOutputStream;
            th = th3;
            try {
                th.printStackTrace();
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
            } catch (Throwable th5) {
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                }
                throw th5;
            }
        }
    }

    public static void a(Context context, boolean z10, x xVar) {
        a(context, z10 ? a.DidAgree : a.NotAgree, xVar);
    }

    public static void a(Context context, boolean z10, boolean z11, x xVar) {
        a(context, z11 ? d.DidShow : d.NotShow, z10 ? b.DidContain : b.NotContain, xVar);
    }
}