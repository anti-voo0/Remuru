package com.loc;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.view.u0;
import com.loc.bm;
import com.loc.dc;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;

/* JADX INFO: compiled from: CollectionManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class eu implements eo {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static long f92166k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f92167a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    dy f92170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    bx f92171e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f92173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LocationManager f92174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f92175i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<de> f92172f = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    fj f92168b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    fd f92169c = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f92176j = false;

    /* JADX INFO: compiled from: CollectionManager.java */
    static class a implements LocationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private eu f92178a;

        a(eu euVar) {
            this.f92178a = euVar;
        }

        final void a() {
            this.f92178a = null;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                eu euVar = this.f92178a;
                if (euVar != null) {
                    euVar.a(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i10, Bundle bundle) {
        }

        final void a(eu euVar) {
            this.f92178a = euVar;
        }
    }

    /* JADX INFO: compiled from: CollectionManager.java */
    class b extends cu {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f92180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Location f92181c;

        b(int i10) {
            this.f92180b = i10;
        }

        private void b() {
            try {
                fx.a();
                if (this.f92181c != null && eu.this.f92176j) {
                    if (gd.m(eu.this.f92167a)) {
                        fx.a();
                        return;
                    }
                    Bundle extras = this.f92181c.getExtras();
                    int i10 = extras != null ? extras.getInt("satellites") : 0;
                    if (gd.a(this.f92181c, i10)) {
                        return;
                    }
                    fj fjVar = eu.this.f92168b;
                    if (fjVar != null && !fjVar.f92341s) {
                        fjVar.f();
                    }
                    ArrayList<ei> arrayListA = eu.this.f92168b.a();
                    List<eb> listA = eu.this.f92169c.a();
                    dc.a aVar = new dc.a();
                    eh ehVar = new eh();
                    ehVar.f92077i = this.f92181c.getAccuracy();
                    ehVar.f92074f = this.f92181c.getAltitude();
                    ehVar.f92072d = this.f92181c.getLatitude();
                    ehVar.f92076h = this.f92181c.getBearing();
                    ehVar.f92073e = this.f92181c.getLongitude();
                    ehVar.f92078j = this.f92181c.isFromMockProvider();
                    ehVar.f92069a = this.f92181c.getProvider();
                    ehVar.f92075g = this.f92181c.getSpeed();
                    ehVar.f92080l = (byte) i10;
                    ehVar.f92070b = System.currentTimeMillis();
                    ehVar.f92071c = this.f92181c.getTime();
                    ehVar.f92079k = this.f92181c.getTime();
                    aVar.f91978a = ehVar;
                    aVar.f91979b = arrayListA;
                    WifiInfo wifiInfoC = eu.this.f92168b.c();
                    if (wifiInfoC != null) {
                        aVar.f91980c = ei.a(fg.a(wifiInfoC));
                    }
                    aVar.f91981d = fj.f92327z;
                    aVar.f91983f = this.f92181c.getTime();
                    aVar.f91984g = (byte) p.i(eu.this.f92167a);
                    aVar.f91985h = p.n(eu.this.f92167a);
                    aVar.f91982e = eu.this.f92168b.l();
                    aVar.f91987j = gd.a(eu.this.f92167a);
                    aVar.f91986i = listA;
                    de deVarA = dy.a(aVar);
                    if (deVarA == null) {
                        return;
                    }
                    synchronized (eu.this.f92172f) {
                        try {
                            eu.this.f92172f.add(deVarA);
                            if (eu.this.f92172f.size() >= 5) {
                                eu.this.e();
                            }
                        } finally {
                        }
                    }
                    eu.this.d();
                }
            } catch (Throwable th) {
                fv.a(th, "cl", "coll");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void c() {
            List listB;
            fx.a();
            if (gd.m(eu.this.f92167a)) {
                fx.a();
                return;
            }
            bm bmVarA = null;
            try {
                try {
                    long unused = eu.f92166k = System.currentTimeMillis();
                    if (eu.this.f92171e.f91827f.c()) {
                        bmVarA = bm.a(new File(eu.this.f92171e.f91822a), eu.this.f92171e.f91823b);
                        ArrayList arrayList = new ArrayList();
                        byte[] bArrF = eu.f();
                        if (bArrF != null && (listB = eu.b(bmVarA, eu.this.f92171e, arrayList, bArrF)) != null && listB.size() != 0) {
                            eu.this.f92171e.f91827f.a(true);
                            if (dy.a(y.b(dy.a(fk.a(bArrF), q.b(bArrF, dy.a(), y.c()), listB)))) {
                                eu.b(bmVarA, arrayList);
                            }
                            if (bmVarA == null) {
                                return;
                            }
                        }
                    } else if (bmVarA == null) {
                    }
                    bmVarA.close();
                } catch (Throwable th) {
                    try {
                        aw.b(th, "leg", "uts");
                        if (bmVarA != null) {
                            bmVarA.close();
                        }
                    } catch (Throwable th2) {
                        if (bmVarA != null) {
                            try {
                                bmVarA.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable unused3) {
            }
        }

        @Override // com.loc.cu
        public final void a() {
            int i10 = this.f92180b;
            if (i10 == 1) {
                b();
            } else if (i10 == 2) {
                c();
            } else if (i10 == 3) {
                eu.this.g();
            }
        }

        b(eu euVar, Location location) {
            this(1);
            this.f92181c = location;
        }
    }

    eu(Context context) {
        this.f92167a = null;
        this.f92167a = context;
        bx bxVar = new bx();
        this.f92171e = bxVar;
        cd.a(this.f92167a, bxVar, au.f91601k, 100, 1024000, "0");
        bx bxVar2 = this.f92171e;
        int i10 = fu.f92438g;
        boolean z10 = fu.f92436e;
        int i11 = fu.f92437f;
        bxVar2.f91827f = new cp(context, i10, "kKey", new cn(context, z10, i11, i11 * 10, "carrierLocKey"));
        this.f92171e.f91826e = new bf();
    }

    private static int a(byte[] bArr) {
        return ((bArr[0] & 255) << 24) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }

    static /* synthetic */ byte[] f() {
        return a(128);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            fx.a();
            if (gd.m(this.f92167a)) {
                fx.a();
                return;
            }
            ArrayList<de> arrayList = this.f92172f;
            if (arrayList != null && arrayList.size() != 0) {
                ArrayList arrayList2 = new ArrayList();
                synchronized (this.f92172f) {
                    arrayList2.addAll(this.f92172f);
                    this.f92172f.clear();
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArrA = a(256);
                if (bArrA == null) {
                    return;
                }
                byteArrayOutputStream.write(c(bArrA.length));
                byteArrayOutputStream.write(bArrA);
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    de deVar = (de) obj;
                    byte[] bArrB = deVar.b();
                    if (bArrB.length >= 10 && bArrB.length <= 65535) {
                        byte[] bArrB2 = q.b(bArrA, bArrB, y.c());
                        byteArrayOutputStream.write(c(bArrB2.length));
                        byteArrayOutputStream.write(bArrB2);
                        byteArrayOutputStream.write(b(deVar.a()));
                    }
                }
                by.a(Long.toString(System.currentTimeMillis()), byteArrayOutputStream.toByteArray(), this.f92171e);
            }
        } catch (Throwable th) {
            fv.a(th, "clm", "wtD");
        }
    }

    public final void c() {
        fd fdVar;
        try {
            fx.a();
            if (this.f92170d == null || (fdVar = this.f92169c) == null) {
                return;
            }
            dy.a(fdVar.a());
        } catch (Throwable th) {
            fv.a(th, "cl", "upc");
        }
    }

    public final void d() {
        try {
            if (gd.m(this.f92167a)) {
                fx.a();
            } else {
                if (System.currentTimeMillis() - f92166k < 60000) {
                    return;
                }
                ct.a().b(new b(2));
            }
        } catch (Throwable unused) {
        }
    }

    public final void e() {
        try {
            ct.a().b(new b(3));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:14|87|15|16|77|17|(1:(0))(3:101|22|(1:(2:99|25))(3:27|28|(10:33|(7:91|36|37|83|38|39|34)|112|42|97|43|44|89|45|(6:93|50|103|51|111|63)(0))(0)))|105|20) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cc, code lost:
    
        r7.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00d6 A[EXC_TOP_SPLITTER, PHI: r5 r9 r16
      0x00d6: PHI (r5v3 int) = (r5v4 int), (r5v5 int), (r5v5 int) binds: [B:60:0x00f8, B:73:0x00d6, B:50:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x00d6: PHI (r9v1 com.loc.bm$b) = (r9v2 com.loc.bm$b), (r9v3 com.loc.bm$b), (r9v3 com.loc.bm$b) binds: [B:60:0x00f8, B:73:0x00d6, B:50:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x00d6: PHI (r16v3 java.lang.String[]) = (r16v4 java.lang.String[]), (r16v6 java.lang.String[]), (r16v6 java.lang.String[]) binds: [B:60:0x00f8, B:73:0x00d6, B:50:0x00d3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<de> b(bm bmVar, bx bxVar, List<String> list, byte[] bArr) {
        String[] list2;
        String[] strArr;
        bm.b bVarA;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            File fileB = bmVar.b();
            if (fileB != null && fileB.exists() && (list2 = fileB.list()) != null) {
                int length = list2.length;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    String str2 = list2[i11];
                    if (str2.contains(".0")) {
                        InputStream inputStreamA = null;
                        try {
                            str = str2.split("\\.")[i10];
                            try {
                                bVarA = bmVar.a(str);
                            } catch (Throwable unused) {
                                strArr = list2;
                                bVarA = null;
                                if (inputStreamA != null) {
                                    try {
                                        inputStreamA.close();
                                    } catch (Throwable unused2) {
                                    }
                                }
                                if (bVarA != null) {
                                    try {
                                        bVarA.close();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                i11++;
                                list2 = strArr;
                                i10 = 0;
                            }
                        } catch (Throwable unused4) {
                        }
                        if (bVarA != null) {
                            try {
                                inputStreamA = bVarA.a();
                            } catch (Throwable unused5) {
                                strArr = list2;
                            }
                            if (inputStreamA != null) {
                                byte[] bArr2 = new byte[2];
                                inputStreamA.read(bArr2);
                                int iB = gd.b(bArr2);
                                if (iB != 0 && iB <= 65535) {
                                    byte[] bArr3 = new byte[iB];
                                    inputStreamA.read(bArr3);
                                    byte[] bArr4 = new byte[2];
                                    int length2 = i10;
                                    while (inputStreamA.read(bArr4) >= 0) {
                                        try {
                                            byte[] bArr5 = new byte[gd.b(bArr4)];
                                            inputStreamA.read(bArr5);
                                            byte[] bArrA = q.a(bArr3, bArr5, y.c());
                                            length2 += bArrA.length;
                                            byte[] bArr6 = new byte[4];
                                            inputStreamA.read(bArr6);
                                            strArr = list2;
                                            try {
                                                arrayList.add(new de(a(bArr6), q.b(bArr, y.b(bArrA), y.c())));
                                                list2 = strArr;
                                            } catch (Throwable unused6) {
                                                if (inputStreamA != null) {
                                                }
                                                if (bVarA != null) {
                                                }
                                                i11++;
                                                list2 = strArr;
                                                i10 = 0;
                                            }
                                        } catch (Throwable unused7) {
                                            strArr = list2;
                                        }
                                    }
                                    strArr = list2;
                                    i12 += length2;
                                    try {
                                        list.add(str);
                                        try {
                                        } catch (Throwable unused8) {
                                            if (inputStreamA != null) {
                                            }
                                            if (bVarA != null) {
                                            }
                                            i11++;
                                            list2 = strArr;
                                            i10 = 0;
                                        }
                                    } catch (Throwable unused9) {
                                    }
                                    if (i12 <= bxVar.f91827f.b()) {
                                        try {
                                            inputStreamA.close();
                                        } catch (Throwable unused10) {
                                        }
                                        bVarA.close();
                                        i11++;
                                        list2 = strArr;
                                        i10 = 0;
                                    }
                                }
                            } else if (inputStreamA != null) {
                                try {
                                    inputStreamA.close();
                                } catch (Throwable unused11) {
                                }
                            }
                        } else if (bVarA != null) {
                        }
                        bVarA.close();
                    }
                    strArr = list2;
                    i11++;
                    list2 = strArr;
                    i10 = 0;
                }
            }
        } catch (Throwable th) {
            aw.b(th, "aps", "upc");
        }
        return arrayList;
        try {
            bVarA.close();
            break;
        } catch (Throwable unused12) {
        }
        return arrayList;
    }

    private static byte[] c(int i10) {
        return new byte[]{(byte) ((i10 & u0.f44268f) >> 8), (byte) (i10 & 255)};
    }

    @Override // com.loc.eo
    public final en a(em emVar) {
        try {
            fp fpVar = new fp();
            fpVar.a(emVar.f92111b);
            fpVar.b(emVar.f92110a);
            fpVar.a(emVar.f92113d);
            bp.a();
            bv bvVarA = bp.a(fpVar);
            en enVar = new en();
            enVar.f92117c = bvVarA.f91808a;
            enVar.f92116b = bvVarA.f91809b;
            enVar.f92115a = 200;
            return enVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void b() {
        try {
            fx.a();
            Handler handler = this.f92173g;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.loc.eu.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        fj fjVar;
                        try {
                            eu euVar = eu.this;
                            if (euVar.f92170d == null || (fjVar = euVar.f92168b) == null) {
                                return;
                            }
                            dy.b(fjVar.a());
                        } catch (Throwable th) {
                            fv.a(th, "cl", "upwr");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            fv.a(th, "cl", "upw");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(bm bmVar, List<String> list) {
        if (bmVar != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    bmVar.c(it.next());
                }
                bmVar.close();
            } catch (Throwable th) {
                aw.b(th, "aps", "dlo");
            }
        }
    }

    private static byte[] b(int i10) {
        return new byte[]{(byte) ((i10 >> 24) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 8) & 255), (byte) (i10 & 255)};
    }

    final void a() {
        LocationManager locationManager;
        if (gd.m(this.f92167a)) {
            fx.a();
            return;
        }
        try {
            a aVar = this.f92175i;
            if (aVar != null && (locationManager = this.f92174h) != null) {
                locationManager.removeUpdates(aVar);
            }
            a aVar2 = this.f92175i;
            if (aVar2 != null) {
                aVar2.a();
            }
            if (this.f92176j) {
                g();
                this.f92168b.a((eu) null);
                this.f92169c.a((eu) null);
                this.f92169c = null;
                this.f92168b = null;
                this.f92173g = null;
                this.f92176j = false;
            }
        } catch (Throwable th) {
            fv.a(th, "clm", "stc");
        }
    }

    public final void a(Location location) {
        try {
            Handler handler = this.f92173g;
            if (handler != null) {
                handler.post(new b(this, location));
            }
        } catch (Throwable th) {
            aw.b(th, "cl", "olcc");
        }
    }

    public final void a(fd fdVar, fj fjVar, Handler handler) {
        Throwable th;
        LocationManager locationManager;
        fx.a();
        if (!this.f92176j && fdVar != null && fjVar != null && handler != null) {
            if (gd.m(this.f92167a)) {
                fx.a();
                return;
            }
            this.f92176j = true;
            this.f92169c = fdVar;
            this.f92168b = fjVar;
            fjVar.a(this);
            this.f92169c.a(this);
            this.f92173g = handler;
            try {
                if (this.f92174h == null) {
                    try {
                        this.f92174h = (LocationManager) this.f92167a.getSystemService("location");
                    } catch (Throwable th2) {
                        th = th2;
                        fv.a(th, "col", "init");
                    }
                }
                if (this.f92175i == null) {
                    this.f92175i = new a(this);
                }
                this.f92175i.a(this);
                a aVar = this.f92175i;
                if (aVar != null && (locationManager = this.f92174h) != null) {
                    locationManager.requestLocationUpdates("passive", 1000L, -1.0f, aVar);
                }
                if (this.f92170d == null) {
                    try {
                        dy dyVar = new dy("6.4.5", m.f(this.f92167a), "S128DF1572465B890OE3F7A13167KLEI", m.c(this.f92167a), this);
                        this.f92170d = dyVar;
                        dyVar.a(p.k()).b(p.f(this.f92167a)).c(p.a(this.f92167a)).d(p.e(this.f92167a)).e(p.n()).f(p.f()).g(Build.MODEL).h(Build.MANUFACTURER).i(Build.BRAND).a(Build.VERSION.SDK_INT).j(Build.VERSION.RELEASE).a(ei.a(p.h())).k(p.h());
                        dy.b();
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        fv.a(th, "col", "init");
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    private static byte[] a(int i10) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            if (keyGenerator == null) {
                return null;
            }
            keyGenerator.init(i10);
            return keyGenerator.generateKey().getEncoded();
        } catch (Throwable unused) {
            return null;
        }
    }
}