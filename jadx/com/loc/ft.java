package com.loc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.fragment.app.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: Req.java */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"NewApi"})
public final class ft {
    protected static String I;
    protected static String K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f92406a = "1";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected short f92407b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f92408c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f92409d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f92410e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f92411f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f92412g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f92413h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f92414i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f92415j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected String f92416k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected String f92417l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected String f92418m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected String f92419n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected String f92420o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f92421p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected String f92422q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected String f92423r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected String f92424s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected String f92425t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected String f92426u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected String f92427v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected String f92428w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected String f92429x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected String f92430y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f92431z = 0;
    protected ArrayList<fc> A = new ArrayList<>();
    protected ArrayList<fc> B = new ArrayList<>();
    protected String C = null;
    protected String D = null;
    protected ArrayList<ei> E = new ArrayList<>();
    protected String F = null;
    protected String G = null;
    protected byte[] H = null;
    private byte[] Q = null;
    private int R = 0;
    protected String J = null;
    protected String L = null;
    protected String M = null;
    protected String N = null;
    protected int O = 0;
    private List<fe> S = null;
    private List<fc> T = Collections.synchronizedList(new ArrayList());
    final int P = 3;

    private static int a(String str, byte[] bArr, int i10) {
        try {
            if (TextUtils.isEmpty(str)) {
                bArr[i10] = 0;
                return i10 + 1;
            }
            byte[] bytes = str.getBytes("GBK");
            int length = bytes.length;
            if (length > 127) {
                length = 127;
            }
            bArr[i10] = (byte) length;
            int i11 = i10 + 1;
            System.arraycopy(bytes, 0, bArr, i11, length);
            return i11 + length;
        } catch (Throwable th) {
            fv.a(th, "Req", "copyContentWithByteLen");
            bArr[i10] = 0;
            return i10 + 1;
        }
    }

    private void b() {
        String[] strArr = new String[27];
        strArr[0] = this.f92406a;
        strArr[1] = this.f92408c;
        strArr[2] = this.f92409d;
        strArr[3] = this.f92410e;
        strArr[4] = this.f92411f;
        strArr[5] = this.f92412g;
        strArr[6] = this.f92413h;
        strArr[7] = this.f92414i;
        strArr[8] = this.f92417l;
        strArr[9] = this.f92418m;
        strArr[10] = this.f92419n;
        strArr[11] = this.f92420o;
        strArr[12] = this.f92421p;
        strArr[13] = this.f92422q;
        strArr[14] = this.f92423r;
        strArr[15] = this.f92424s;
        strArr[16] = this.f92425t;
        strArr[17] = this.f92426u;
        strArr[18] = this.f92427v;
        strArr[19] = this.f92428w;
        strArr[20] = this.f92429x;
        strArr[21] = this.D;
        strArr[22] = this.F;
        strArr[23] = this.G;
        strArr[24] = I;
        strArr[25] = this.M;
        strArr[26] = this.N;
        for (int i10 = 0; i10 < 27; i10++) {
            if (TextUtils.isEmpty(strArr[i10])) {
                strArr[i10] = "";
            }
        }
        if (TextUtils.isEmpty(this.f92415j) || (!"0".equals(this.f92415j) && !"2".equals(this.f92415j))) {
            this.f92415j = "0";
        }
        if (TextUtils.isEmpty(this.f92416k) || (!"0".equals(this.f92416k) && !"1".equals(this.f92416k))) {
            this.f92416k = "0";
        }
        if (TextUtils.isEmpty(this.f92430y) || (!"1".equals(this.f92430y) && !"2".equals(this.f92430y))) {
            this.f92430y = "0";
        }
        if (!fd.a(this.f92431z)) {
            this.f92431z = 0;
        }
        if (this.H == null) {
            this.H = new byte[0];
        }
    }

    public final void a(Context context, boolean z10, boolean z11, fd fdVar, fj fjVar, ConnectivityManager connectivityManager, String str, ff ffVar) {
        String str2;
        String str3;
        int i10;
        NetworkInfo activeNetworkInfo;
        String strA;
        ArrayList<ei> arrayList;
        int length;
        String strF = m.f(context);
        int iD = gd.d();
        this.J = str;
        this.S = null;
        if (z11) {
            str2 = "api_serverSDK_130905";
            str3 = "S128DF1572465B890OE3F7A13167KLEI";
        } else {
            str2 = "UC_nlp_20131029";
            str3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        String str4 = str3;
        String str5 = str2;
        StringBuilder sb2 = new StringBuilder();
        int iG = fdVar.g();
        int iH = fdVar.h();
        TelephonyManager telephonyManagerI = fdVar.i();
        ArrayList<fc> arrayListC = fdVar.c();
        ArrayList<fc> arrayListD = fdVar.d();
        ArrayList<ei> arrayListE = fjVar.e();
        String str6 = "1";
        String str7 = iH == 2 ? "1" : "0";
        if (telephonyManagerI != null) {
            if (TextUtils.isEmpty(fv.f92465g)) {
                try {
                    fv.f92465g = p.k();
                } catch (Throwable th) {
                    fv.a(th, "Aps", "getApsReq part4");
                }
            }
            i10 = iD;
            if (TextUtils.isEmpty(fv.f92465g) && Build.VERSION.SDK_INT < 29) {
                fv.f92465g = "888888888888888";
            }
            if (TextUtils.isEmpty(fv.f92466h)) {
                try {
                    fv.f92466h = p.n();
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    fv.a(th2, "Aps", "getApsReq part2");
                }
            }
            if (TextUtils.isEmpty(fv.f92466h) && Build.VERSION.SDK_INT < 29) {
                fv.f92466h = "888888888888888";
            }
        } else {
            i10 = iD;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th3) {
            fv.a(th3, "Aps", "getApsReq part");
            activeNetworkInfo = null;
        }
        boolean zA = fjVar.a(connectivityManager);
        if (gd.a(activeNetworkInfo) != -1) {
            strA = gd.a(connectivityManager);
            if (zA) {
                str6 = "2";
            }
        } else {
            strA = "";
            str6 = strA;
        }
        if ((iG & 4) != 4 || arrayListD.isEmpty()) {
            this.B.clear();
        } else {
            this.B.clear();
            this.B.addAll(arrayListD);
        }
        this.A.clear();
        this.A.addAll(arrayListC);
        StringBuilder sb3 = new StringBuilder();
        if (fjVar.l()) {
            if (zA) {
                fi fiVarN = fjVar.n();
                if (fj.a(fiVarN)) {
                    sb3.append(fiVarN.a());
                    sb3.append(",");
                    int iC = fiVarN.c();
                    if (iC < -128 || iC > 127) {
                        iC = 0;
                    }
                    sb3.append(iC);
                    sb3.append(",");
                    String strB = fiVarN.b();
                    try {
                        length = strB.getBytes("UTF-8").length;
                    } catch (Exception unused2) {
                        length = 32;
                    }
                    if (length >= 32) {
                        strB = "unkwn";
                    }
                    sb3.append(strB.replace("*", "."));
                }
            }
            if (arrayListE != null && (arrayList = this.E) != null) {
                arrayList.clear();
                this.E.addAll(arrayListE);
            }
        } else {
            fjVar.g();
            ArrayList<ei> arrayList2 = this.E;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.f92407b = (short) 0;
        if (!z10) {
            this.f92407b = (short) 2;
        }
        this.f92408c = str5;
        this.f92409d = str4;
        this.f92411f = Build.MODEL;
        this.f92412g = "android" + Build.VERSION.RELEASE;
        this.f92413h = gd.b(context);
        this.f92414i = str7;
        this.f92415j = "0";
        this.f92416k = "0";
        this.f92417l = "0";
        this.f92418m = "0";
        this.f92419n = "0";
        this.f92420o = strF;
        this.f92421p = fv.f92465g;
        this.f92422q = fv.f92466h;
        this.f92424s = String.valueOf(i10);
        this.f92425t = gd.i(context);
        this.f92427v = "6.4.5";
        this.f92428w = null;
        this.f92426u = "";
        this.f92429x = strA;
        this.f92430y = str6;
        this.f92431z = iG;
        this.C = fdVar.l();
        this.F = fj.q();
        this.D = sb3.toString();
        this.O = (int) ((gd.b() - fjVar.r()) / 1000);
        try {
            if (TextUtils.isEmpty(I)) {
                I = p.f(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(K)) {
                K = p.a(context);
            }
        } catch (Throwable unused4) {
        }
        try {
            if (TextUtils.isEmpty(this.M)) {
                this.M = p.f();
            }
        } catch (Throwable unused5) {
        }
        try {
            if (TextUtils.isEmpty(this.N)) {
                this.N = p.e(context);
            }
        } catch (Throwable unused6) {
        }
        try {
            this.S = ffVar.a(this.B, this.E);
            a(this.A, this.B);
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        sb2.delete(0, sb2.length());
        sb3.delete(0, sb3.length());
    }

    private static void a(fc fcVar, List<fc> list) {
        if (fcVar == null || list == null) {
            return;
        }
        int size = list.size();
        if (size == 0) {
            list.add(fcVar);
            return;
        }
        int i10 = -1;
        long jMin = Long.MAX_VALUE;
        int i11 = 0;
        int i12 = -1;
        while (true) {
            if (i11 >= size) {
                i10 = i12;
                break;
            }
            fc fcVar2 = list.get(i11);
            if (fcVar.c() == null || !fcVar.c().equals(fcVar2.c())) {
                jMin = Math.min(jMin, fcVar2.f92272t);
                if (jMin == fcVar2.f92272t) {
                    i12 = i11;
                }
                i11++;
            } else {
                int i13 = fcVar.f92271s;
                if (i13 != fcVar2.f92271s) {
                    fcVar2.f92272t = fcVar.f92272t;
                    fcVar2.f92271s = i13;
                }
            }
        }
        if (i10 >= 0) {
            if (size < 3) {
                list.add(fcVar);
            } else {
                if (fcVar.f92272t <= jMin || i10 >= size) {
                    return;
                }
                list.remove(i10);
                list.add(fcVar);
            }
        }
    }

    private void a(ArrayList<fc> arrayList, ArrayList<fc> arrayList2) {
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                fc fcVar = arrayList2.get(i10);
                i10++;
                fc fcVar2 = fcVar;
                if (fcVar2.f92270r && fcVar2.f92266n) {
                    a(fcVar2, this.T);
                    return;
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        a(arrayList.get(0), this.T);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(43:14|15|21|(9:24|26|(1:28)(1:29)|30|(7:32|(1:34)(1:35)|36|(1:38)(1:39)|40|(1:42)(1:43)|44)(12:(11:47|(1:49)(1:50)|51|(1:53)(1:54)|55|(1:57)(1:58)|59|(1:61)(1:62)|63|(1:65)(1:66)|67)|68|(1:70)(1:71)|(1:73)|76|(1:78)(1:79)|80|(1:82)|83|(1:85)(1:86)|87|(2:89|(2:91|92)(3:93|(11:95|(1:97)(1:98)|99|(1:101)(1:102)|103|(1:105)(1:107)|106|(1:109)|113|(1:415)(8:115|(1:117)(1:118)|119|(1:121)|122|(1:124)|125|414)|126)|413))(1:(2:128|92)(1:129)))|45|68|(0)(0)|(9:73|76|(0)(0)|80|(0)|83|(0)(0)|87|(0)(0))(0))(1:25)|130|(1:136)(3:395|134|135)|137|(1:202)(4:140|(9:142|(4:148|160|(1:162)|163)(1:(3:150|(1:152)|153)(7:(3:156|(1:158)|159)|164|(1:166)|170|(2:189|(5:191|(1:193)|(1:196)|197|(2:199|187)))(2:176|(5:180|(1:182)|(1:185)|186|187))|188|200))|154|164|(2:167|166)(0)|170|(3:172|189|(0))(0)|188|200)|405|201)|203|(2:207|232)(14:208|393|209|210|386|211|(1:213)|214|215|218|(1:220)|224|(2:226|227)|230)|233|(1:235)(7:236|(1:238)(1:239)|(1:241)|242|(10:244|403|245|246|248|(1:253)|254|(1:258)|(2:260|411)(1:412)|261)|410|262)|263|(2:392|264)|(1:266)(3:269|(1:271)|(1:273)(29:274|275|268|277|384|278|(1:280)|281|282|(3:381|284|285)|286|390|288|289|399|290|291|(1:293)(1:295)|294|296|(1:298)|299|(5:301|(1:303)(1:304)|305|(5:397|307|(9:310|(7:338|339|(1:341)|342|343|344|345)(2:(7:318|(1:320)|321|322|401|323|324)(7:328|(7:330|(1:332)|333|334|388|335|336)|346|347|348|349|350)|352)|325|346|347|348|349|350|308)|406|351)|353)|354|(4:356|(1:358)(1:359)|360|(3:362|(6:365|(1:367)|368|(2:370|408)(1:409)|371|363)|407))|372|(1:374)|375|376))|267|268|277|384|278|(0)|281|282|(0)|286|390|288|289|399|290|291|(0)(0)|294|296|(0)|299|(0)|354|(0)|372|(0)|375|376) */
    /* JADX WARN: Can't wrap try/catch for region: R(44:14|15|21|(9:24|26|(1:28)(1:29)|30|(7:32|(1:34)(1:35)|36|(1:38)(1:39)|40|(1:42)(1:43)|44)(12:(11:47|(1:49)(1:50)|51|(1:53)(1:54)|55|(1:57)(1:58)|59|(1:61)(1:62)|63|(1:65)(1:66)|67)|68|(1:70)(1:71)|(1:73)|76|(1:78)(1:79)|80|(1:82)|83|(1:85)(1:86)|87|(2:89|(2:91|92)(3:93|(11:95|(1:97)(1:98)|99|(1:101)(1:102)|103|(1:105)(1:107)|106|(1:109)|113|(1:415)(8:115|(1:117)(1:118)|119|(1:121)|122|(1:124)|125|414)|126)|413))(1:(2:128|92)(1:129)))|45|68|(0)(0)|(9:73|76|(0)(0)|80|(0)|83|(0)(0)|87|(0)(0))(0))(1:25)|130|(1:136)(3:395|134|135)|137|(1:202)(4:140|(9:142|(4:148|160|(1:162)|163)(1:(3:150|(1:152)|153)(7:(3:156|(1:158)|159)|164|(1:166)|170|(2:189|(5:191|(1:193)|(1:196)|197|(2:199|187)))(2:176|(5:180|(1:182)|(1:185)|186|187))|188|200))|154|164|(2:167|166)(0)|170|(3:172|189|(0))(0)|188|200)|405|201)|203|(2:207|232)(14:208|393|209|210|386|211|(1:213)|214|215|218|(1:220)|224|(2:226|227)|230)|233|(1:235)(7:236|(1:238)(1:239)|(1:241)|242|(10:244|403|245|246|248|(1:253)|254|(1:258)|(2:260|411)(1:412)|261)|410|262)|263|392|264|(1:266)(3:269|(1:271)|(1:273)(29:274|275|268|277|384|278|(1:280)|281|282|(3:381|284|285)|286|390|288|289|399|290|291|(1:293)(1:295)|294|296|(1:298)|299|(5:301|(1:303)(1:304)|305|(5:397|307|(9:310|(7:338|339|(1:341)|342|343|344|345)(2:(7:318|(1:320)|321|322|401|323|324)(7:328|(7:330|(1:332)|333|334|388|335|336)|346|347|348|349|350)|352)|325|346|347|348|349|350|308)|406|351)|353)|354|(4:356|(1:358)(1:359)|360|(3:362|(6:365|(1:367)|368|(2:370|408)(1:409)|371|363)|407))|372|(1:374)|375|376))|267|268|277|384|278|(0)|281|282|(0)|286|390|288|289|399|290|291|(0)(0)|294|296|(0)|299|(0)|354|(0)|372|(0)|375|376) */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0728, code lost:
    
        r2 = r2 + 2;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0359 A[PHI: r0
      0x0359: PHI (r0v46 int) = (r0v45 int), (r0v45 int), (r0v153 int) binds: [B:131:0x033e, B:133:0x0343, B:380:0x0359] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06cc A[Catch: all -> 0x06f3, TryCatch #6 {all -> 0x06f3, blocks: (B:264:0x06c8, B:266:0x06cc, B:267:0x06ce, B:269:0x06d4, B:273:0x06e0, B:274:0x06e5), top: B:392:0x06c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x06d4 A[Catch: all -> 0x06f3, TryCatch #6 {all -> 0x06f3, blocks: (B:264:0x06c8, B:266:0x06cc, B:267:0x06ce, B:269:0x06d4, B:273:0x06e0, B:274:0x06e5), top: B:392:0x06c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0709 A[Catch: all -> 0x0728, TryCatch #2 {all -> 0x0728, blocks: (B:278:0x0701, B:280:0x0709, B:281:0x0713), top: B:384:0x0701 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x086b  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x071a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0229 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x026f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] a() {
        int length;
        int i10;
        int length2;
        int i11;
        int i12;
        int length3;
        int length4;
        int i13;
        long jB;
        String str;
        int i14;
        byte b10;
        int length5;
        byte b11;
        int length6;
        int iMin;
        byte b12;
        int length7;
        int length8;
        int i15;
        byte b13;
        char c10;
        int length9;
        int length10;
        byte b14;
        int length11;
        int length12;
        int length13;
        boolean zIsEmpty;
        String str2;
        char c11;
        int i16;
        int length14;
        int length15;
        int i17;
        int i18;
        int length16;
        int length17;
        int i19 = 8;
        byte b15 = 1;
        b();
        byte[] bArr = new byte[2];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = this.H;
        int length18 = bArr3 != null ? bArr3.length + w0.I : 4096;
        byte[] bArr4 = this.Q;
        if (bArr4 == null || length18 > this.R) {
            bArr4 = new byte[length18];
            this.Q = bArr4;
            this.R = length18;
        }
        int i20 = 0;
        bArr4[0] = gd.g(this.f92406a);
        byte[] bArr5 = null;
        byte[] bArrA = gd.a(this.f92407b, (byte[]) null);
        System.arraycopy(bArrA, 0, bArr4, 1, bArrA.length);
        int iA = a(this.f92422q, bArr4, a(this.f92421p, bArr4, a(this.f92413h, bArr4, a(this.f92426u, bArr4, a(this.f92412g, bArr4, a(this.f92411f, bArr4, a(this.f92410e, bArr4, a(this.f92420o, bArr4, a(this.f92409d, bArr4, a(this.f92408c, bArr4, bArrA.length + 1))))))))));
        try {
        } catch (Throwable th) {
            fv.a(th, "Req", "buildV4Dot219");
            bArr4[iA] = 0;
        }
        if (TextUtils.isEmpty(this.f92425t)) {
            bArr4[iA] = 0;
            length = iA + 1;
            int iA2 = a(this.f92429x, bArr4, a(K, bArr4, a(I, bArr4, a(this.f92428w, bArr4, a(this.f92427v, bArr4, length)))));
            bArr4[iA2] = Byte.parseByte(this.f92430y);
            bArr4[iA2 + 1] = Byte.parseByte(this.f92415j);
            int i21 = this.f92431z;
            i10 = i21 & 3;
            bArr4[iA2 + 2] = (byte) i21;
            length2 = iA2 + 3;
            if (i10 != 1 || i10 == 2) {
                i11 = 3;
                byte[] bArrA2 = gd.a(this.A.size() <= 0 ? this.A.get(0).f92253a : 0, (byte[]) null);
                i12 = 4;
                System.arraycopy(bArrA2, 0, bArr4, length2, bArrA2.length);
                int length19 = length2 + bArrA2.length;
                if (i10 != 1) {
                    byte[] bArrA3 = gd.a(this.A.size() > 0 ? this.A.get(0).f92254b : 0, (byte[]) null);
                    System.arraycopy(bArrA3, 0, bArr4, length19, bArrA3.length);
                    int length20 = length19 + bArrA3.length;
                    byte[] bArrA4 = gd.a(this.A.size() > 0 ? this.A.get(0).f92255c : 0, (byte[]) null);
                    System.arraycopy(bArrA4, 0, bArr4, length20, bArrA4.length);
                    length3 = length20 + bArrA4.length;
                    byte[] bArrB = gd.b(this.A.size() > 0 ? this.A.get(0).f92256d : 0, (byte[]) null);
                    System.arraycopy(bArrB, 0, bArr4, length3, bArrB.length);
                    length4 = bArrB.length;
                } else {
                    if (i10 == 2) {
                        byte[] bArrA5 = gd.a(this.A.size() > 0 ? this.A.get(0).f92260h : 0, (byte[]) null);
                        System.arraycopy(bArrA5, 0, bArr4, length19, bArrA5.length);
                        int length21 = length19 + bArrA5.length;
                        byte[] bArrA6 = gd.a(this.A.size() > 0 ? this.A.get(0).f92261i : 0, (byte[]) null);
                        System.arraycopy(bArrA6, 0, bArr4, length21, bArrA6.length);
                        int length22 = length21 + bArrA6.length;
                        byte[] bArrA7 = gd.a(this.A.size() > 0 ? this.A.get(0).f92262j : 0, (byte[]) null);
                        System.arraycopy(bArrA7, 0, bArr4, length22, bArrA7.length);
                        int length23 = length22 + bArrA7.length;
                        byte[] bArrB2 = gd.b(this.A.size() > 0 ? this.A.get(0).f92259g : 0, (byte[]) null);
                        System.arraycopy(bArrB2, 0, bArr4, length23, bArrB2.length);
                        length3 = length23 + bArrB2.length;
                        byte[] bArrB3 = gd.b(this.A.size() > 0 ? this.A.get(0).f92258f : 0, (byte[]) null);
                        System.arraycopy(bArrB3, 0, bArr4, length3, bArrB3.length);
                        length4 = bArrB3.length;
                    }
                    i13 = this.A.size() > 0 ? this.A.get(0).f92263k : 0;
                    if (i13 > 127 || i13 < -128) {
                        i13 = 0;
                    }
                    bArr4[length19] = (byte) i13;
                    int i22 = length19 + 1;
                    jB = this.A.size() <= 0 ? (gd.b() - this.A.get(0).f92272t) / 1000 : 0L;
                    if (jB > okhttp3.internal.ws.g.f115525t) {
                        jB = 65535;
                    }
                    byte[] bArrA8 = gd.a((int) (jB >= 0 ? 0L : jB), bArr);
                    System.arraycopy(bArrA8, 0, bArr4, i22, bArrA8.length);
                    int i23 = length19 + 3;
                    if (i10 != 1) {
                        if (this.A.size() == 0) {
                            bArr4[i23] = 0;
                            length2 = length19 + 4;
                        } else {
                            int size = this.A.size();
                            bArr4[i23] = (byte) size;
                            length2 = length19 + 4;
                            int i24 = 0;
                            while (i24 < size) {
                                byte[] bArrA9 = gd.a(this.A.size() > 0 ? this.A.get(i24).f92255c : 0, bArr5);
                                System.arraycopy(bArrA9, 0, bArr4, length2, bArrA9.length);
                                int length24 = length2 + bArrA9.length;
                                byte[] bArrB4 = gd.b(this.A.size() > 0 ? this.A.get(i24).f92256d : 0, bArr5);
                                System.arraycopy(bArrB4, 0, bArr4, length24, bArrB4.length);
                                int length25 = length24 + bArrB4.length;
                                int i25 = this.A.size() > 0 ? this.A.get(i24).f92263k : 0;
                                if (i25 > 127 || i25 < -128) {
                                    i25 = 0;
                                }
                                bArr4[length25] = (byte) i25;
                                length2 = length25 + 1;
                                if (Double.valueOf(fv.f92459a).doubleValue() >= 5.2d) {
                                    long jB2 = this.A.size() > 0 ? (gd.b() - this.A.get(0).f92272t) / 1000 : 0L;
                                    if (jB2 > okhttp3.internal.ws.g.f115525t) {
                                        jB2 = 65535;
                                    }
                                    if (jB2 < 0) {
                                        jB2 = 0;
                                    }
                                    byte[] bArrA10 = gd.a((int) jB2, bArr);
                                    System.arraycopy(bArrA10, 0, bArr4, length2, bArrA10.length);
                                    length2 += bArrA10.length;
                                }
                                i24++;
                                bArr5 = null;
                            }
                        }
                    } else if (i10 == 2) {
                        bArr4[i23] = 0;
                        length2 = length19 + 4;
                    } else {
                        length2 = i23;
                    }
                }
                length19 = length3 + length4;
                if (this.A.size() > 0) {
                }
                if (i13 > 127) {
                    i13 = 0;
                    bArr4[length19] = (byte) i13;
                    int i222 = length19 + 1;
                    if (this.A.size() <= 0) {
                    }
                    if (jB > okhttp3.internal.ws.g.f115525t) {
                    }
                    byte[] bArrA82 = gd.a((int) (jB >= 0 ? 0L : jB), bArr);
                    System.arraycopy(bArrA82, 0, bArr4, i222, bArrA82.length);
                    int i232 = length19 + 3;
                    if (i10 != 1) {
                    }
                }
            } else {
                i11 = 3;
                i12 = 4;
            }
            str = this.C;
            if (str == null && (this.f92431z & 8) == 8) {
                try {
                    byte[] bytes = str.getBytes("GBK");
                    int iMin2 = Math.min(bytes.length, 60);
                    bArr4[length2] = (byte) iMin2;
                    length2++;
                    System.arraycopy(bytes, 0, bArr4, length2, iMin2);
                    i14 = length2 + iMin2;
                } catch (Exception unused) {
                    bArr4[length2] = 0;
                    i14 = length2 + 1;
                }
            } else {
                bArr4[length2] = 0;
                i14 = length2 + 1;
            }
            ArrayList<fc> arrayList = this.B;
            int size2 = arrayList.size();
            if ((this.f92431z & 4) == i12 || size2 <= 0) {
                b10 = 1;
                bArr4[i14] = 0;
                length5 = i14 + 1;
            } else {
                arrayList.get(0);
                bArr4[i14] = (byte) size2;
                length5 = i14 + 1;
                int i26 = 0;
                while (i26 < size2) {
                    fc fcVar = arrayList.get(i26);
                    int i27 = i19;
                    int i28 = fcVar.f92264l;
                    byte b16 = b15;
                    if (i28 == b15 || i28 == i11 || i28 == 4) {
                        byte b17 = (byte) i28;
                        if (fcVar.f92266n) {
                            b17 = (byte) (b17 | 8);
                        }
                        bArr4[length5] = b17;
                        int i29 = length5 + 1;
                        byte[] bArrA11 = gd.a(fcVar.f92253a, bArr);
                        System.arraycopy(bArrA11, i20, bArr4, i29, bArrA11.length);
                        int length26 = i29 + bArrA11.length;
                        byte[] bArrA12 = gd.a(fcVar.f92254b, bArr);
                        System.arraycopy(bArrA12, i20, bArr4, length26, bArrA12.length);
                        int length27 = length26 + bArrA12.length;
                        byte[] bArrA13 = gd.a(fcVar.f92255c, bArr);
                        System.arraycopy(bArrA13, i20, bArr4, length27, bArrA13.length);
                        length14 = length27 + bArrA13.length;
                        byte[] bArrB5 = gd.b(fcVar.f92256d, bArr2);
                        System.arraycopy(bArrB5, i20, bArr4, length14, bArrB5.length);
                        length15 = bArrB5.length;
                    } else if (i28 == 2) {
                        byte b18 = (byte) i28;
                        if (fcVar.f92266n) {
                            b18 = (byte) (b18 | 8);
                        }
                        bArr4[length5] = b18;
                        int i30 = length5 + 1;
                        byte[] bArrA14 = gd.a(fcVar.f92253a, bArr);
                        System.arraycopy(bArrA14, i20, bArr4, i30, bArrA14.length);
                        int length28 = i30 + bArrA14.length;
                        byte[] bArrA15 = gd.a(fcVar.f92260h, bArr);
                        System.arraycopy(bArrA15, i20, bArr4, length28, bArrA15.length);
                        int length29 = length28 + bArrA15.length;
                        byte[] bArrA16 = gd.a(fcVar.f92261i, bArr);
                        System.arraycopy(bArrA16, i20, bArr4, length29, bArrA16.length);
                        int length30 = length29 + bArrA16.length;
                        byte[] bArrA17 = gd.a(fcVar.f92262j, bArr);
                        System.arraycopy(bArrA17, i20, bArr4, length30, bArrA17.length);
                        int length31 = length30 + bArrA17.length;
                        byte[] bArrB6 = gd.b(fcVar.f92259g, bArr2);
                        System.arraycopy(bArrB6, i20, bArr4, length31, bArrB6.length);
                        length14 = length31 + bArrB6.length;
                        byte[] bArrB7 = gd.b(fcVar.f92258f, bArr2);
                        System.arraycopy(bArrB7, i20, bArr4, length14, bArrB7.length);
                        length15 = bArrB7.length;
                    } else {
                        if (i28 == 5) {
                            byte b19 = (byte) i28;
                            if (fcVar.f92266n) {
                                b19 = (byte) (b19 | 8);
                            }
                            bArr4[length5] = b19;
                            int i31 = length5 + 1;
                            byte[] bArrA18 = gd.a(fcVar.f92253a, bArr);
                            System.arraycopy(bArrA18, i20, bArr4, i31, bArrA18.length);
                            int length32 = i31 + bArrA18.length;
                            byte[] bArrA19 = gd.a(fcVar.f92254b, bArr);
                            System.arraycopy(bArrA19, i20, bArr4, length32, bArrA19.length);
                            int length33 = length32 + bArrA19.length;
                            byte[] bArrA20 = gd.a(fcVar.f92255c, bArr);
                            System.arraycopy(bArrA20, i20, bArr4, length33, bArrA20.length);
                            int length34 = length33 + bArrA20.length;
                            System.arraycopy(gd.a(fcVar.f92257e), i20, bArr4, length34, i27);
                            length5 = length34 + i27;
                        }
                        i17 = fcVar.f92263k;
                        if (i17 <= 127 || i17 < -128) {
                            i17 = 99;
                        }
                        bArr4[length5] = (byte) i17;
                        int i32 = length5 + 1;
                        int i33 = i26;
                        byte[] bArrA21 = gd.a((short) ((gd.b() - fcVar.f92272t) / 1000), bArr);
                        System.arraycopy(bArrA21, 0, bArr4, i32, bArrA21.length);
                        length5 = i32 + bArrA21.length;
                        i18 = fcVar.f92264l;
                        if (i18 != 3 || i18 == 4 || i18 == 5) {
                            if (Double.valueOf(fv.f92459a).doubleValue() >= 5.0d) {
                                int i34 = fcVar.f92267o;
                                if (i34 > 32767) {
                                    i34 = 32767;
                                }
                                byte[] bArrA22 = gd.a(i34 >= 0 ? i34 : 32767, bArr);
                                System.arraycopy(bArrA22, 0, bArr4, length5, bArrA22.length);
                                length5 += bArrA22.length;
                                if (Double.valueOf(fv.f92459a).doubleValue() >= 5.3d) {
                                    byte[] bArrB8 = gd.b(fcVar.f92268p, bArr2);
                                    System.arraycopy(bArrB8, 0, bArr4, length5, bArrB8.length);
                                    length16 = length5 + bArrB8.length;
                                    byte[] bArrB9 = gd.b(fcVar.f92269q, bArr2);
                                    System.arraycopy(bArrB9, 0, bArr4, length16, bArrB9.length);
                                    length17 = bArrB9.length;
                                    length5 = length16 + length17;
                                }
                            }
                        } else if (i18 == b16 && Double.valueOf(fv.f92459a).doubleValue() >= 5.3d) {
                            int i35 = fcVar.f92267o;
                            if (i35 > 32767) {
                                i35 = 32767;
                            }
                            byte[] bArrA23 = gd.a(i35 >= 0 ? i35 : 32767, bArr);
                            System.arraycopy(bArrA23, 0, bArr4, length5, bArrA23.length);
                            int length35 = length5 + bArrA23.length;
                            byte[] bArrB10 = gd.b(fcVar.f92268p, bArr2);
                            System.arraycopy(bArrB10, 0, bArr4, length35, bArrB10.length);
                            length16 = length35 + bArrB10.length;
                            byte[] bArrB11 = gd.b(fcVar.f92269q, bArr2);
                            System.arraycopy(bArrB11, 0, bArr4, length16, bArrB11.length);
                            length17 = bArrB11.length;
                            length5 = length16 + length17;
                        }
                        i26 = i33 + 1;
                        b15 = 1;
                        i19 = 8;
                        i20 = 0;
                        i11 = 3;
                    }
                    length5 = length14 + length15;
                    i17 = fcVar.f92263k;
                    if (i17 <= 127) {
                        i17 = 99;
                    }
                    bArr4[length5] = (byte) i17;
                    int i322 = length5 + 1;
                    int i332 = i26;
                    byte[] bArrA212 = gd.a((short) ((gd.b() - fcVar.f92272t) / 1000), bArr);
                    System.arraycopy(bArrA212, 0, bArr4, i322, bArrA212.length);
                    length5 = i322 + bArrA212.length;
                    i18 = fcVar.f92264l;
                    if (i18 != 3) {
                        if (Double.valueOf(fv.f92459a).doubleValue() >= 5.0d) {
                        }
                    }
                    i26 = i332 + 1;
                    b15 = 1;
                    i19 = 8;
                    i20 = 0;
                    i11 = 3;
                }
                b10 = b15;
            }
            if (!TextUtils.isEmpty(this.D) || this.D.length() == 0) {
                b11 = 0;
                bArr4[length5] = 0;
                length6 = length5 + 1;
            } else {
                bArr4[length5] = b10;
                length6 = length5 + 1;
                try {
                    String[] strArrSplit = this.D.split(",");
                    byte[] bArrA24 = a(strArrSplit[0]);
                    System.arraycopy(bArrA24, 0, bArr4, length6, bArrA24.length);
                    length6 += bArrA24.length;
                    try {
                        byte[] bytes2 = strArrSplit[2].getBytes("GBK");
                        int length36 = bytes2.length;
                        if (length36 > 127) {
                            length36 = 127;
                        }
                        bArr4[length6] = (byte) length36;
                        length6++;
                        System.arraycopy(bytes2, 0, bArr4, length6, length36);
                        i16 = length6 + length36;
                        c11 = 1;
                    } catch (Throwable th2) {
                        fv.a(th2, "Req", "buildV4Dot214");
                        bArr4[length6] = 0;
                        c11 = 1;
                        i16 = length6 + 1;
                    }
                    int i36 = Integer.parseInt(strArrSplit[c11]);
                    if (i36 > 127 || i36 < -128) {
                        i36 = 0;
                    }
                    bArr4[i16] = Byte.parseByte(String.valueOf(i36));
                    length6 = i16 + 1;
                    if (Double.valueOf(fv.f92459a).doubleValue() >= 5.2d) {
                        byte[] bArrA25 = gd.a(this.O, bArr);
                        System.arraycopy(bArrA25, 0, bArr4, length6, bArrA25.length);
                        length6 += bArrA25.length;
                    }
                    b11 = 0;
                } catch (Throwable th3) {
                    fv.a(th3, "Req", "buildV4Dot216");
                    byte[] bArrA26 = a("00:00:00:00:00:00");
                    b11 = 0;
                    System.arraycopy(bArrA26, 0, bArr4, length6, bArrA26.length);
                    int length37 = length6 + bArrA26.length;
                    bArr4[length37] = 0;
                    bArr4[length37 + 1] = Byte.parseByte("0");
                    length6 = length37 + 2;
                }
            }
            ArrayList<ei> arrayList2 = this.E;
            iMin = Math.min(arrayList2.size(), 25);
            if (iMin != 0) {
                bArr4[length6] = b11;
                length7 = length6 + 1;
                b12 = 0;
            } else {
                bArr4[length6] = (byte) iMin;
                int length38 = length6 + 1;
                boolean z10 = gd.c() >= 17;
                long jB3 = z10 ? gd.b() / 1000 : 0L;
                for (int i37 = 0; i37 < iMin; i37++) {
                    ei eiVar = arrayList2.get(i37);
                    byte[] bArrA27 = a(ei.a(eiVar.f92081a));
                    System.arraycopy(bArrA27, 0, bArr4, length38, bArrA27.length);
                    int length39 = length38 + bArrA27.length;
                    try {
                        byte[] bytes3 = eiVar.f92082b.getBytes("GBK");
                        bArr4[length39] = (byte) bytes3.length;
                        length39++;
                        System.arraycopy(bytes3, 0, bArr4, length39, bytes3.length);
                        length8 = length39 + bytes3.length;
                    } catch (Exception unused2) {
                        bArr4[length39] = 0;
                        length8 = length39 + 1;
                    }
                    int i38 = eiVar.f92083c;
                    if (i38 > 127 || i38 < -128) {
                        i38 = 0;
                    }
                    bArr4[length8] = Byte.parseByte(String.valueOf(i38));
                    int i39 = length8 + 1;
                    if (!z10 || (i15 = (int) (jB3 - (eiVar.f92086f / 1000))) < 0) {
                        i15 = 0;
                    }
                    if (i15 > 65535) {
                        i15 = 65535;
                    }
                    byte[] bArrA28 = gd.a(i15, bArr);
                    System.arraycopy(bArrA28, 0, bArr4, i39, bArrA28.length);
                    int length40 = i39 + bArrA28.length;
                    byte[] bArrA29 = gd.a(eiVar.f92084d, bArr);
                    System.arraycopy(bArrA29, 0, bArr4, length40, bArrA29.length);
                    length38 = length40 + bArrA29.length;
                }
                b12 = 0;
                byte[] bArrA30 = gd.a(Integer.parseInt(this.F), bArr);
                System.arraycopy(bArrA30, 0, bArr4, length38, bArrA30.length);
                length7 = length38 + bArrA30.length;
            }
            bArr4[length7] = b12;
            int i40 = length7 + 1;
            try {
                str2 = this.G;
            } catch (Throwable unused3) {
                b13 = 0;
                bArr4[i40] = 0;
                c10 = 1;
                length9 = i40 + 1;
            }
            if (str2 != null) {
                bArr4[i40] = b12;
            } else {
                byte[] bytes4 = str2.getBytes("GBK");
                if (bytes4.length > 127) {
                    bytes4 = null;
                }
                if (bytes4 != null) {
                    bArr4[i40] = (byte) bytes4.length;
                    int i41 = length7 + 2;
                    System.arraycopy(bytes4, 0, bArr4, i41, bytes4.length);
                    length9 = bytes4.length + i41;
                    c10 = 1;
                    b13 = 0;
                    byte[] bArrA31 = new byte[2];
                    bArrA31[b13] = b13;
                    bArrA31[c10] = b13;
                    zIsEmpty = TextUtils.isEmpty(this.J);
                    if (!zIsEmpty) {
                        bArrA31 = gd.a(this.J.length(), bArr);
                    }
                    System.arraycopy(bArrA31, 0, bArr4, length9, 2);
                    int length41 = length9 + 2;
                    if (!zIsEmpty) {
                        try {
                            byte[] bytes5 = this.J.getBytes("GBK");
                            System.arraycopy(bytes5, 0, bArr4, length41, bytes5.length);
                            length41 += bytes5.length;
                        } catch (Throwable unused4) {
                        }
                    }
                    System.arraycopy(gd.a(0, bArr), 0, bArr4, length41, 2);
                    int i42 = length41 + 2;
                    System.arraycopy(new byte[]{0, 0}, 0, bArr4, i42, 2);
                    int i43 = i42 + 2;
                    byte[] bArr6 = this.H;
                    length10 = bArr6 != null ? bArr6.length : 0;
                    byte[] bArrA32 = gd.a(length10, (byte[]) null);
                    System.arraycopy(bArrA32, 0, bArr4, i43, bArrA32.length);
                    int length42 = i43 + bArrA32.length;
                    if (length10 > 0) {
                        byte[] bArr7 = this.H;
                        System.arraycopy(bArr7, 0, bArr4, length42, bArr7.length);
                        length42 += this.H.length;
                    }
                    if (Double.valueOf(fv.f92459a).doubleValue() >= 5.0d) {
                        List<fc> list = this.T;
                        int size3 = list != null ? list.size() : 0;
                        bArr4[length42] = (byte) size3;
                        int i44 = length42 + 1;
                        byte[] bArr8 = new byte[i44];
                        System.arraycopy(bArr4, 0, bArr8, 0, i44);
                        if (size3 > 0) {
                            try {
                                length11 = i44;
                            } catch (Throwable unused5) {
                                b14 = 0;
                            }
                            for (fc fcVar2 : this.T) {
                                int i45 = fcVar2.f92264l;
                                if (i45 == 1 || i45 == 3 || i45 == 4) {
                                    byte b20 = (byte) i45;
                                    if (fcVar2.f92266n) {
                                        b20 = (byte) (b20 | 8);
                                    }
                                    bArr4[length11] = b20;
                                    int i46 = length11 + 1;
                                    byte[] bArrA33 = gd.a(fcVar2.f92255c, bArr);
                                    System.arraycopy(bArrA33, 0, bArr4, i46, bArrA33.length);
                                    length12 = i46 + bArrA33.length;
                                    byte[] bArrB12 = gd.b(fcVar2.f92256d, bArr2);
                                    System.arraycopy(bArrB12, 0, bArr4, length12, bArrB12.length);
                                    length13 = bArrB12.length;
                                } else {
                                    if (i45 == 2) {
                                        byte b21 = (byte) i45;
                                        if (fcVar2.f92266n) {
                                            b21 = (byte) (b21 | 8);
                                        }
                                        bArr4[length11] = b21;
                                        int i47 = length11 + 1;
                                        byte[] bArrA34 = gd.a(fcVar2.f92260h, bArr);
                                        try {
                                            System.arraycopy(bArrA34, 0, bArr4, i47, bArrA34.length);
                                            int length43 = i47 + bArrA34.length;
                                            byte[] bArrA35 = gd.a(fcVar2.f92261i, bArr);
                                            System.arraycopy(bArrA35, 0, bArr4, length43, bArrA35.length);
                                            length12 = length43 + bArrA35.length;
                                            byte[] bArrA36 = gd.a(fcVar2.f92262j, bArr);
                                            System.arraycopy(bArrA36, 0, bArr4, length12, bArrA36.length);
                                            length13 = bArrA36.length;
                                        } catch (Throwable unused6) {
                                            b14 = 0;
                                        }
                                    } else {
                                        if (i45 == 5) {
                                            byte b22 = (byte) i45;
                                            if (fcVar2.f92266n) {
                                                b22 = (byte) (b22 | 8);
                                            }
                                            bArr4[length11] = b22;
                                            int i48 = length11 + 1;
                                            byte[] bArrA37 = gd.a(fcVar2.f92255c, bArr);
                                            try {
                                                System.arraycopy(bArrA37, 0, bArr4, i48, bArrA37.length);
                                                int length44 = i48 + bArrA37.length;
                                                System.arraycopy(gd.a(fcVar2.f92257e), 0, bArr4, length44, 8);
                                                length11 = length44 + 8;
                                            } catch (Throwable unused7) {
                                                b14 = 0;
                                            }
                                        }
                                        byte[] bArrA38 = gd.a((short) ((gd.b() - fcVar2.f92272t) / 1000), bArr);
                                        System.arraycopy(bArrA38, 0, bArr4, length11, bArrA38.length);
                                        length11 += bArrA38.length;
                                    }
                                    System.arraycopy(bArr8, b14, bArr4, b14, i44);
                                    bArr4[length42] = b14;
                                }
                                length11 = length12 + length13;
                                byte[] bArrA382 = gd.a((short) ((gd.b() - fcVar2.f92272t) / 1000), bArr);
                                System.arraycopy(bArrA382, 0, bArr4, length11, bArrA382.length);
                                length11 += bArrA382.length;
                            }
                            i44 = length11;
                        }
                        length42 = a(this.M, bArr4, i44);
                    }
                    if (Double.valueOf(fv.f92459a).doubleValue() >= 5.2d) {
                        List<fe> list2 = this.S;
                        int size4 = list2 == null ? 0 : list2.size();
                        bArr4[length42] = (byte) size4;
                        length42++;
                        if (size4 > 0) {
                            for (fe feVar : this.S) {
                                int iCurrentTimeMillis = ((int) (System.currentTimeMillis() - feVar.f92302d)) / 1000;
                                if (iCurrentTimeMillis > 65535) {
                                    iCurrentTimeMillis = 65535;
                                }
                                System.arraycopy(gd.a(iCurrentTimeMillis, bArr), 0, bArr4, length42, 2);
                                System.arraycopy(gd.b((int) Math.round(feVar.f92301c * 1.0E7d), bArr2), 0, bArr4, length42 + 2, 4);
                                System.arraycopy(gd.b((int) Math.round(feVar.f92300b * 1.0E7d), bArr2), 0, bArr4, length42 + 6, 4);
                                int i49 = length42 + 10;
                                float f10 = feVar.f92303e;
                                if (f10 > 65535.0f) {
                                    f10 = 65535.0f;
                                }
                                System.arraycopy(gd.a((int) f10, bArr), 0, bArr4, i49, 2);
                                System.arraycopy(gd.a((short) ((feVar.f92306h | (feVar.f92299a << 13) | (feVar.f92305g << 6)) & 65535), bArr), 0, bArr4, length42 + 12, 2);
                                length42 += 14;
                            }
                        }
                    }
                    if (Double.valueOf(fv.f92459a).doubleValue() >= 5.3d) {
                        length42 = a(this.N, bArr4, length42);
                    }
                    byte[] bArr9 = new byte[length42];
                    System.arraycopy(bArr4, 0, bArr9, 0, length42);
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr9);
                    byte[] bArrA39 = gd.a(crc32.getValue());
                    byte[] bArr10 = new byte[length42 + 8];
                    System.arraycopy(bArr9, 0, bArr10, 0, length42);
                    System.arraycopy(bArrA39, 0, bArr10, length42, 8);
                    return bArr10;
                }
                bArr4[i40] = 0;
            }
            length9 = length7 + 2;
            c10 = 1;
            b13 = 0;
            byte[] bArrA312 = new byte[2];
            bArrA312[b13] = b13;
            bArrA312[c10] = b13;
            zIsEmpty = TextUtils.isEmpty(this.J);
            if (!zIsEmpty) {
            }
            System.arraycopy(bArrA312, 0, bArr4, length9, 2);
            int length412 = length9 + 2;
            if (!zIsEmpty) {
            }
            System.arraycopy(gd.a(0, bArr), 0, bArr4, length412, 2);
            int i422 = length412 + 2;
            System.arraycopy(new byte[]{0, 0}, 0, bArr4, i422, 2);
            int i432 = i422 + 2;
            byte[] bArr62 = this.H;
            if (bArr62 != null) {
            }
            byte[] bArrA322 = gd.a(length10, (byte[]) null);
            System.arraycopy(bArrA322, 0, bArr4, i432, bArrA322.length);
            int length422 = i432 + bArrA322.length;
            if (length10 > 0) {
            }
            if (Double.valueOf(fv.f92459a).doubleValue() >= 5.0d) {
            }
            if (Double.valueOf(fv.f92459a).doubleValue() >= 5.2d) {
            }
            if (Double.valueOf(fv.f92459a).doubleValue() >= 5.3d) {
            }
            byte[] bArr92 = new byte[length422];
            System.arraycopy(bArr4, 0, bArr92, 0, length422);
            CRC32 crc322 = new CRC32();
            crc322.update(bArr92);
            byte[] bArrA392 = gd.a(crc322.getValue());
            byte[] bArr102 = new byte[length422 + 8];
            System.arraycopy(bArr92, 0, bArr102, 0, length422);
            System.arraycopy(bArrA392, 0, bArr102, length422, 8);
            return bArr102;
        }
        byte[] bArrA40 = a(this.f92425t);
        bArr4[iA] = (byte) bArrA40.length;
        int i50 = iA + 1;
        System.arraycopy(bArrA40, 0, bArr4, i50, bArrA40.length);
        length = i50 + bArrA40.length;
        int iA22 = a(this.f92429x, bArr4, a(K, bArr4, a(I, bArr4, a(this.f92428w, bArr4, a(this.f92427v, bArr4, length)))));
        bArr4[iA22] = Byte.parseByte(this.f92430y);
        bArr4[iA22 + 1] = Byte.parseByte(this.f92415j);
        int i212 = this.f92431z;
        i10 = i212 & 3;
        bArr4[iA22 + 2] = (byte) i212;
        length2 = iA22 + 3;
        if (i10 != 1) {
            i11 = 3;
            byte[] bArrA210 = gd.a(this.A.size() <= 0 ? this.A.get(0).f92253a : 0, (byte[]) null);
            i12 = 4;
            System.arraycopy(bArrA210, 0, bArr4, length2, bArrA210.length);
            int length192 = length2 + bArrA210.length;
            if (i10 != 1) {
            }
            length192 = length3 + length4;
            if (this.A.size() > 0) {
            }
            if (i13 > 127) {
            }
        }
        str = this.C;
        if (str == null) {
            bArr4[length2] = 0;
            i14 = length2 + 1;
        }
        ArrayList<fc> arrayList3 = this.B;
        int size22 = arrayList3.size();
        if ((this.f92431z & 4) == i12) {
            b10 = 1;
            bArr4[i14] = 0;
            length5 = i14 + 1;
        }
        if (TextUtils.isEmpty(this.D)) {
            b11 = 0;
            bArr4[length5] = 0;
            length6 = length5 + 1;
        }
        ArrayList<ei> arrayList22 = this.E;
        iMin = Math.min(arrayList22.size(), 25);
        if (iMin != 0) {
        }
        bArr4[length7] = b12;
        int i402 = length7 + 1;
        str2 = this.G;
        if (str2 != null) {
        }
        length9 = length7 + 2;
        c10 = 1;
        b13 = 0;
        byte[] bArrA3122 = new byte[2];
        bArrA3122[b13] = b13;
        bArrA3122[c10] = b13;
        zIsEmpty = TextUtils.isEmpty(this.J);
        if (!zIsEmpty) {
        }
        System.arraycopy(bArrA3122, 0, bArr4, length9, 2);
        int length4122 = length9 + 2;
        if (!zIsEmpty) {
        }
        System.arraycopy(gd.a(0, bArr), 0, bArr4, length4122, 2);
        int i4222 = length4122 + 2;
        System.arraycopy(new byte[]{0, 0}, 0, bArr4, i4222, 2);
        int i4322 = i4222 + 2;
        byte[] bArr622 = this.H;
        if (bArr622 != null) {
        }
        byte[] bArrA3222 = gd.a(length10, (byte[]) null);
        System.arraycopy(bArrA3222, 0, bArr4, i4322, bArrA3222.length);
        int length4222 = i4322 + bArrA3222.length;
        if (length10 > 0) {
        }
        if (Double.valueOf(fv.f92459a).doubleValue() >= 5.0d) {
        }
        if (Double.valueOf(fv.f92459a).doubleValue() >= 5.2d) {
        }
        if (Double.valueOf(fv.f92459a).doubleValue() >= 5.3d) {
        }
        byte[] bArr922 = new byte[length4222];
        System.arraycopy(bArr4, 0, bArr922, 0, length4222);
        CRC32 crc3222 = new CRC32();
        crc3222.update(bArr922);
        byte[] bArrA3922 = gd.a(crc3222.getValue());
        byte[] bArr1022 = new byte[length4222 + 8];
        System.arraycopy(bArr922, 0, bArr1022, 0, length4222);
        System.arraycopy(bArrA3922, 0, bArr1022, length4222, 8);
        return bArr1022;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017 A[Catch: all -> 0x0010, LOOP:0: B:10:0x0015->B:11:0x0017, LOOP_END, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000c, B:13:0x001f, B:15:0x0022, B:17:0x002b, B:18:0x0033, B:9:0x0012, B:11:0x0017), top: B:23:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] a(String str) {
        int i10;
        String[] strArrSplit = str.split(":");
        byte[] bArr = new byte[6];
        if (strArrSplit != null) {
            try {
                if (strArrSplit.length != 6) {
                    strArrSplit = new String[6];
                    for (i10 = 0; i10 < 6; i10++) {
                        strArrSplit[i10] = "0";
                    }
                }
            } catch (Throwable th) {
                fv.a(th, "Req", "getMacBa ".concat(str));
                return a("00:00:00:00:00:00");
            }
        } else {
            strArrSplit = new String[6];
            while (i10 < 6) {
            }
        }
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (strArrSplit[i11].length() > 2) {
                strArrSplit[i11] = strArrSplit[i11].substring(0, 2);
            }
            bArr[i11] = (byte) Integer.parseInt(strArrSplit[i11], 16);
        }
        return bArr;
    }
}