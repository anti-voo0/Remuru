package com.loc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CgiManager.java */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"NewApi"})
public final class fd {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TelephonyManager f92274b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    SignalStrength f92276d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f92280h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private fb f92285m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @SuppressLint({"NewApi"})
    private TelephonyManager$CellInfoCallback f92289q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private eu f92296x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f92281i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f92282j = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<fc> f92273a = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f92283k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList<fc> f92284l = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f92286n = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    PhoneStateListener f92275c = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f92287o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object f92288p = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f92290r = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f92277e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    StringBuilder f92278f = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f92291s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f92292t = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f92279g = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile boolean f92293u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile boolean f92294v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile boolean f92295w = false;

    /* JADX INFO: compiled from: CgiManager.java */
    @SuppressLint({"NewApi"})
    class a extends TelephonyManager$CellInfoCallback {
        a() {
        }

        public final void onCellInfo(List<CellInfo> list) {
            try {
                fx.a();
                StringBuilder sb2 = new StringBuilder("noLocReqCgiEnable:");
                sb2.append(fd.this.f92294v);
                sb2.append(" isStartLocation:");
                sb2.append(fd.this.f92293u);
                fx.a();
                if ((fd.this.f92294v || fd.this.f92293u) && gd.b() - fd.this.f92286n >= 500) {
                    fd.d(fd.this);
                    fd.this.a(fd.this.v());
                    fd.this.a(list);
                    fd.this.f92286n = gd.b();
                }
            } catch (SecurityException e10) {
                fd.this.f92279g = e10.getMessage();
            } catch (Throwable th) {
                fv.a(th, "Cgi", "cellInfo");
            }
        }
    }

    /* JADX INFO: compiled from: CgiManager.java */
    class b extends PhoneStateListener {
        b() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellInfoChanged(List<CellInfo> list) {
            try {
                fx.a();
                StringBuilder sb2 = new StringBuilder("noLocReqCgiEnable:");
                sb2.append(fd.this.f92294v);
                sb2.append(" isStartLocation:");
                sb2.append(fd.this.f92293u);
                fx.a();
                if (fd.this.f92294v || fd.this.f92293u) {
                    if (fd.this.f92296x != null) {
                        fd.this.f92296x.c();
                    }
                    if (gd.b() - fd.this.f92286n < 500) {
                        return;
                    }
                    fd.this.a(fd.this.v());
                    fd.this.a(list);
                    fd.this.f92286n = gd.b();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellLocationChanged(CellLocation cellLocation) {
            fx.a();
            StringBuilder sb2 = new StringBuilder("noLocReqCgiEnable:");
            sb2.append(fd.this.f92294v);
            sb2.append(" isStartLocation:");
            sb2.append(fd.this.f92293u);
            fx.a();
            if ((fd.this.f92294v || fd.this.f92293u) && gd.b() - fd.this.f92286n >= 500) {
                try {
                    fd.this.a(cellLocation);
                    fd.this.a(fd.this.w());
                    fd.this.f92286n = gd.b();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onDataConnectionStateChanged(int i10) {
            super.onDataConnectionStateChanged(i10);
            fx.a();
        }

        @Override // android.telephony.PhoneStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            try {
                fx.a();
                StringBuilder sb2 = new StringBuilder("noLocReqCgiEnable:");
                sb2.append(fd.this.f92294v);
                sb2.append(" isStartLocation:");
                sb2.append(fd.this.f92293u);
                fx.a();
                if (fd.this.f92294v || fd.this.f92293u) {
                    int state = serviceState.getState();
                    if (state == 0) {
                        fd.this.a(false, false);
                    } else {
                        if (state != 1) {
                            return;
                        }
                        fd.this.j();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthChanged(int i10) {
            super.onSignalStrengthChanged(i10);
            fx.a();
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
            fx.a();
            StringBuilder sb2 = new StringBuilder("noLocReqCgiEnable:");
            sb2.append(fd.this.f92294v);
            sb2.append(" isStartLocation:");
            sb2.append(fd.this.f92293u);
            fx.a();
            if (signalStrength == null) {
                return;
            }
            fd fdVar = fd.this;
            fdVar.f92276d = signalStrength;
            if (fdVar.f92294v || fd.this.f92293u) {
                try {
                    if (fd.this.f92296x != null) {
                        fd.this.f92296x.c();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public fd(Context context, Handler handler) {
        this.f92274b = null;
        this.f92285m = null;
        fx.a();
        this.f92280h = context;
        if (this.f92274b == null) {
            this.f92274b = (TelephonyManager) gd.a(context, "phone");
        }
        o();
        fb fbVar = new fb(context, "cellAge", handler);
        this.f92285m = fbVar;
        fbVar.a();
    }

    private static int b(int i10) {
        return (i10 * 2) - 113;
    }

    private void o() {
        if (this.f92274b == null) {
            return;
        }
        p();
    }

    private void p() {
        try {
            if (this.f92275c == null) {
                this.f92275c = new b();
            }
            int i10 = Build.VERSION.SDK_INT;
            int i11 = 336;
            if (i10 < 31) {
                fx.b();
            } else if (this.f92280h.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                this.f92292t = "hasFineLocPerm";
                fx.b();
            } else {
                this.f92292t = "hasNoFineLocPerm";
                fx.b();
                i11 = 320;
            }
            if (i10 >= 31) {
                boolean z10 = this.f92280h.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                boolean z11 = this.f92280h.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
                if (z10 && z11) {
                    i11 |= 1024;
                }
                fx.b();
                this.f92291s = z10 ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                this.f92292t = z11 ? "hasFineLocPerm" : "hasNoFineLocPerm";
                fx.b();
            } else {
                fx.b();
                i11 |= 1024;
            }
            PhoneStateListener phoneStateListener = this.f92275c;
            if (phoneStateListener != null) {
                this.f92274b.listen(phoneStateListener, i11);
                this.f92295w = true;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private int q() {
        fc fcVarE = e();
        if (fcVarE != null) {
            return fcVarE.f92264l;
        }
        return 0;
    }

    private CellLocation r() {
        TelephonyManager telephonyManager = this.f92274b;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                fx.a();
                this.f92279g = null;
                return cellLocation;
            } catch (SecurityException e10) {
                this.f92279g = e10.getMessage();
            } catch (Throwable th) {
                this.f92279g = null;
                fv.a(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    private List<CellInfo> s() {
        TelephonyManager telephonyManager = this.f92274b;
        if (telephonyManager == null) {
            return null;
        }
        List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
        fx.a();
        return allCellInfo;
    }

    private boolean t() {
        return !this.f92277e && gd.b() - this.f92286n >= 45000;
    }

    private void u() {
        PhoneStateListener phoneStateListener;
        TelephonyManager telephonyManager = this.f92274b;
        if (telephonyManager != null && (phoneStateListener = this.f92275c) != null) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
                this.f92295w = false;
            } catch (Throwable th) {
                fv.a(th, "CgiManager", "destroy");
            }
        }
        this.f92275c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CellLocation v() {
        if (this.f92274b == null) {
            return null;
        }
        return r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public List<CellInfo> w() {
        List<CellInfo> listS;
        try {
            if (gd.c() < 18 || this.f92274b == null) {
                return null;
            }
            try {
                listS = s();
                try {
                    this.f92279g = null;
                    return listS;
                } catch (SecurityException e10) {
                    e = e10;
                    this.f92279g = e.getMessage();
                    return listS;
                }
            } catch (SecurityException e11) {
                e = e11;
                listS = null;
            }
        } catch (Throwable th) {
            fv.a(th, "Cgi", "getNewCells");
            return null;
        }
    }

    public final synchronized ArrayList<fc> d() {
        ArrayList<fc> arrayList;
        arrayList = new ArrayList<>();
        ArrayList<fc> arrayList2 = this.f92284l;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                fc fcVar = arrayList2.get(i10);
                i10++;
                arrayList.add(fcVar.clone());
            }
        }
        return arrayList;
    }

    public final synchronized fc f() {
        if (this.f92277e) {
            return null;
        }
        ArrayList<fc> arrayList = this.f92284l;
        if (arrayList.size() <= 0) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            fc fcVar = arrayList.get(i10);
            i10++;
            fc fcVar2 = fcVar;
            if (fcVar2.f92266n) {
                return fcVar2.clone();
            }
        }
        return arrayList.get(0).clone();
    }

    public final int g() {
        return q() | (this.f92281i ? 4 : 0) | (this.f92282j ? 8 : 0);
    }

    public final int h() {
        return q() & 3;
    }

    public final TelephonyManager i() {
        return this.f92274b;
    }

    final synchronized void j() {
        this.f92279g = null;
        this.f92273a.clear();
        this.f92284l.clear();
        this.f92281i = false;
        this.f92282j = false;
    }

    public final String k() {
        return this.f92279g;
    }

    public final String l() {
        return this.f92283k;
    }

    public final synchronized String m() {
        try {
            if (this.f92277e) {
                j();
            }
            StringBuilder sb2 = this.f92278f;
            if (sb2 == null) {
                this.f92278f = new StringBuilder();
            } else {
                sb2.delete(0, sb2.length());
            }
            if (h() == 1) {
                for (int i10 = 1; i10 < this.f92273a.size(); i10++) {
                    StringBuilder sb3 = this.f92278f;
                    sb3.append("#");
                    sb3.append(this.f92273a.get(i10).f92254b);
                    StringBuilder sb4 = this.f92278f;
                    sb4.append("|");
                    sb4.append(this.f92273a.get(i10).f92255c);
                    StringBuilder sb5 = this.f92278f;
                    sb5.append("|");
                    sb5.append(this.f92273a.get(i10).f92256d);
                }
            }
            for (int i11 = 1; i11 < this.f92284l.size(); i11++) {
                fc fcVar = this.f92284l.get(i11);
                int i12 = fcVar.f92264l;
                if (i12 == 1 || i12 == 3 || i12 == 4 || i12 == 5) {
                    StringBuilder sb6 = this.f92278f;
                    sb6.append("#");
                    sb6.append(fcVar.f92264l);
                    StringBuilder sb7 = this.f92278f;
                    sb7.append("|");
                    sb7.append(fcVar.f92253a);
                    StringBuilder sb8 = this.f92278f;
                    sb8.append("|");
                    sb8.append(fcVar.f92254b);
                    StringBuilder sb9 = this.f92278f;
                    sb9.append("|");
                    sb9.append(fcVar.f92255c);
                    StringBuilder sb10 = this.f92278f;
                    sb10.append("|");
                    sb10.append(fcVar.a());
                } else if (i12 == 2) {
                    StringBuilder sb11 = this.f92278f;
                    sb11.append("#");
                    sb11.append(fcVar.f92264l);
                    StringBuilder sb12 = this.f92278f;
                    sb12.append("|");
                    sb12.append(fcVar.f92253a);
                    StringBuilder sb13 = this.f92278f;
                    sb13.append("|");
                    sb13.append(fcVar.f92260h);
                    StringBuilder sb14 = this.f92278f;
                    sb14.append("|");
                    sb14.append(fcVar.f92261i);
                    StringBuilder sb15 = this.f92278f;
                    sb15.append("|");
                    sb15.append(fcVar.f92262j);
                }
            }
            if (this.f92278f.length() > 0) {
                this.f92278f.deleteCharAt(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f92278f.toString();
    }

    public final boolean n() {
        try {
            TelephonyManager telephonyManager = this.f92274b;
            if (telephonyManager != null) {
                if (!TextUtils.isEmpty(telephonyManager.getSimOperator())) {
                    return true;
                }
                if (!TextUtils.isEmpty(this.f92274b.getSimCountryIso())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            int iA = gd.a(gd.c(this.f92280h));
            return iA == 0 || iA == 4 || iA == 2 || iA == 5 || iA == 3;
        } catch (Throwable unused2) {
            return false;
        }
    }

    private static fc a(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15) {
        fc fcVar = new fc(i10, z10);
        fcVar.f92253a = i11;
        fcVar.f92254b = i12;
        fcVar.f92255c = i13;
        fcVar.f92256d = i14;
        fcVar.f92263k = i15;
        return fcVar;
    }

    static /* synthetic */ boolean d(fd fdVar) {
        fdVar.f92290r = true;
        return true;
    }

    public final void b() {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                String str = this.f92280h.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 ? "hasFineLocPerm" : "hasNoFineLocPerm";
                String str2 = this.f92280h.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                boolean z10 = true;
                boolean z11 = (TextUtils.isEmpty(this.f92292t) || this.f92292t.equals(str)) ? false : true;
                if (TextUtils.isEmpty(this.f92291s) || this.f92291s.equals(str2)) {
                    z10 = z11;
                }
                if (z10) {
                    fx.b();
                    p();
                }
            }
        } catch (Throwable unused) {
            fx.b();
        }
    }

    public final synchronized ArrayList<fc> c() {
        ArrayList<fc> arrayList;
        arrayList = new ArrayList<>();
        ArrayList<fc> arrayList2 = this.f92273a;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                fc fcVar = arrayList2.get(i10);
                i10++;
                arrayList.add(fcVar.clone());
            }
        }
        return arrayList;
    }

    public final synchronized fc e() {
        if (this.f92277e) {
            return null;
        }
        ArrayList<fc> arrayList = this.f92273a;
        if (arrayList.size() <= 0) {
            return null;
        }
        return arrayList.get(0).clone();
    }

    private fc a(CellInfoCdma cellInfoCdma, boolean z10) {
        int i10;
        if (cellInfoCdma != null && cellInfoCdma.getCellIdentity() != null) {
            CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
            if (cellIdentity.getSystemId() > 0 && cellIdentity.getNetworkId() >= 0 && cellIdentity.getBasestationId() >= 0) {
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                String[] strArrA = gd.a(this.f92274b);
                int i11 = 0;
                try {
                    i10 = Integer.parseInt(strArrA[0]);
                    try {
                        i11 = Integer.parseInt(strArrA[1]);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    i10 = 0;
                }
                fc fcVarA = a(2, z10, i10, i11, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
                fcVarA.f92260h = cellIdentity2.getSystemId();
                fcVarA.f92261i = cellIdentity2.getNetworkId();
                fcVarA.f92262j = cellIdentity2.getBasestationId();
                fcVarA.f92258f = cellIdentity2.getLatitude();
                fcVarA.f92259g = cellIdentity2.getLongitude();
                fcVarA.f92271s = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                return fcVarA;
            }
        }
        return null;
    }

    public final void b(boolean z10) {
        this.f92293u = z10;
        if (this.f92294v) {
            return;
        }
        if (z10 && !this.f92295w) {
            p();
        } else {
            if (z10 || !this.f92295w) {
                return;
            }
            u();
        }
    }

    public final void c(boolean z10) {
        this.f92294v = z10;
    }

    @SuppressLint({"NewApi"})
    private static fc a(CellInfoGsm cellInfoGsm, boolean z10) {
        if (cellInfoGsm == null || cellInfoGsm.getCellIdentity() == null) {
            return null;
        }
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        fc fcVarA = a(1, z10, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
        fcVarA.f92267o = cellInfoGsm.getCellIdentity().getBsic();
        fcVarA.f92268p = cellInfoGsm.getCellIdentity().getArfcn();
        fcVarA.f92269q = cellInfoGsm.getCellSignalStrength().getTimingAdvance();
        fcVarA.f92271s = cellInfoGsm.getCellSignalStrength().getDbm();
        return fcVarA;
    }

    @SuppressLint({"NewApi"})
    private void b(boolean z10, boolean z11) {
        if (!this.f92277e && this.f92274b != null && Build.VERSION.SDK_INT >= 29 && this.f92280h.getApplicationInfo().targetSdkVersion >= 29) {
            if (this.f92289q == null) {
                this.f92289q = new a();
            }
            try {
                a0.a(this.f92274b, ct.a().b(), this.f92289q);
            } catch (Throwable th) {
                fv.a(th, "Cgi", "refreshCgi");
            }
            if (z11 || z10) {
                for (int i10 = 0; !this.f92290r && i10 < 20; i10++) {
                    try {
                        Thread.sleep(5L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        this.f92282j = false;
        TelephonyManager telephonyManager = this.f92274b;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.f92283k = networkOperator;
            if (!TextUtils.isEmpty(networkOperator)) {
                this.f92282j = true;
            }
        }
        this.f92286n = gd.b();
    }

    private static fc a(CellInfoLte cellInfoLte, boolean z10) {
        if (cellInfoLte == null || cellInfoLte.getCellIdentity() == null) {
            return null;
        }
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        fc fcVarA = a(3, z10, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        fcVarA.f92267o = cellIdentity.getPci();
        fcVarA.f92268p = cellIdentity.getEarfcn();
        fcVarA.f92269q = cellInfoLte.getCellSignalStrength().getTimingAdvance();
        fcVarA.f92271s = cellInfoLte.getCellSignalStrength().getDbm();
        return fcVarA;
    }

    private static fc a(CellInfoNr cellInfoNr, boolean z10) {
        int i10;
        if (cellInfoNr == null || cellInfoNr.getCellIdentity() == null) {
            return null;
        }
        CellIdentityNr cellIdentityNrA = k0.a(cellInfoNr.getCellIdentity());
        int tac = cellIdentityNrA.getTac();
        int i11 = 0;
        if (tac == Integer.MAX_VALUE && "HUAWEI".equals(Build.MANUFACTURER)) {
            try {
                tac = fz.b(cellIdentityNrA, "getHwTac", new Object[0]);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        long nci = cellIdentityNrA.getNci();
        try {
            i10 = Integer.parseInt(cellIdentityNrA.getMccString());
            try {
                i11 = Integer.parseInt(cellIdentityNrA.getMncString());
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
            i10 = 0;
        }
        fc fcVarA = a(5, z10, i10, i11, cellIdentityNrA.getTac(), 0, c0.a(b0.a(cellInfoNr.getCellSignalStrength())));
        fcVarA.f92257e = nci;
        if (tac > 16777215) {
            fcVarA.f92255c = 65535;
        } else if (tac > 65535) {
            fcVarA.f92255c = 65535;
            fcVarA.f92269q = tac;
        } else {
            fcVarA.f92255c = tac;
        }
        fcVarA.f92267o = cellIdentityNrA.getPci();
        fcVarA.f92268p = cellIdentityNrA.getNrarfcn();
        fcVarA.f92271s = cellInfoNr.getCellSignalStrength().getDbm();
        return fcVarA;
    }

    private static fc a(CellInfoWcdma cellInfoWcdma, boolean z10) {
        if (cellInfoWcdma == null || cellInfoWcdma.getCellIdentity() == null) {
            return null;
        }
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        fc fcVarA = a(4, z10, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        fcVarA.f92267o = cellIdentity.getPsc();
        fcVarA.f92268p = cellInfoWcdma.getCellIdentity().getUarfcn();
        fcVarA.f92271s = cellInfoWcdma.getCellSignalStrength().getDbm();
        return fcVarA;
    }

    public final List<eb> a() {
        Object obj;
        ArrayList arrayList = new ArrayList();
        List<CellInfo> listS = s();
        if (listS != null) {
            for (CellInfo cellInfo : listS) {
                if (cellInfo instanceof CellInfoCdma) {
                    CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                    CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
                    ec ecVar = new ec(cellInfo.isRegistered(), true);
                    ecVar.f92052m = cellIdentity.getLatitude();
                    ecVar.f92053n = cellIdentity.getLongitude();
                    ecVar.f92049j = cellIdentity.getSystemId();
                    ecVar.f92050k = cellIdentity.getNetworkId();
                    ecVar.f92051l = cellIdentity.getBasestationId();
                    ecVar.f92043d = cellInfoCdma.getCellSignalStrength().getAsuLevel();
                    ecVar.f92042c = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                    obj = ecVar;
                } else if (cellInfo instanceof CellInfoGsm) {
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                    CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                    ed edVar = new ed(cellInfo.isRegistered(), true);
                    edVar.f92040a = String.valueOf(cellIdentity2.getMcc());
                    edVar.f92041b = String.valueOf(cellIdentity2.getMnc());
                    edVar.f92054j = cellIdentity2.getLac();
                    edVar.f92055k = cellIdentity2.getCid();
                    edVar.f92042c = cellInfoGsm.getCellSignalStrength().getDbm();
                    edVar.f92043d = cellInfoGsm.getCellSignalStrength().getAsuLevel();
                    edVar.f92057m = cellIdentity2.getArfcn();
                    edVar.f92058n = cellIdentity2.getBsic();
                    obj = edVar;
                } else if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                    ee eeVar = new ee(cellInfo.isRegistered());
                    eeVar.f92040a = String.valueOf(cellIdentity3.getMcc());
                    eeVar.f92041b = String.valueOf(cellIdentity3.getMnc());
                    eeVar.f92062l = cellIdentity3.getPci();
                    eeVar.f92043d = cellInfoLte.getCellSignalStrength().getAsuLevel();
                    eeVar.f92061k = cellIdentity3.getCi();
                    eeVar.f92060j = cellIdentity3.getTac();
                    eeVar.f92064n = cellInfoLte.getCellSignalStrength().getTimingAdvance();
                    eeVar.f92042c = cellInfoLte.getCellSignalStrength().getDbm();
                    eeVar.f92063m = cellIdentity3.getEarfcn();
                    arrayList.add(eeVar);
                } else if (cellInfo instanceof CellInfoWcdma) {
                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                    CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                    ef efVar = new ef(cellInfo.isRegistered(), true);
                    efVar.f92040a = String.valueOf(cellIdentity4.getMcc());
                    efVar.f92041b = String.valueOf(cellIdentity4.getMnc());
                    efVar.f92065j = cellIdentity4.getLac();
                    efVar.f92066k = cellIdentity4.getCid();
                    efVar.f92067l = cellIdentity4.getPsc();
                    efVar.f92043d = cellInfoWcdma.getCellSignalStrength().getAsuLevel();
                    efVar.f92042c = cellInfoWcdma.getCellSignalStrength().getDbm();
                    efVar.f92068m = cellIdentity4.getUarfcn();
                    obj = efVar;
                }
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(CellLocation cellLocation) {
        try {
            String[] strArrA = gd.a(this.f92274b);
            this.f92273a.clear();
            if (cellLocation instanceof GsmCellLocation) {
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                fc fcVar = new fc(1, true);
                fcVar.f92253a = gd.e(strArrA[0]);
                fcVar.f92254b = gd.e(strArrA[1]);
                fcVar.f92255c = gsmCellLocation.getLac();
                fcVar.f92256d = gsmCellLocation.getCid();
                SignalStrength signalStrength = this.f92276d;
                if (signalStrength != null) {
                    int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                    fcVar.f92271s = gsmSignalStrength == 99 ? Integer.MAX_VALUE : b(gsmSignalStrength);
                }
                fcVar.f92270r = false;
                this.f92285m.a(fcVar);
                this.f92273a.add(fcVar);
                return;
            }
            if (cellLocation instanceof CdmaCellLocation) {
                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                fc fcVar2 = new fc(2, true);
                fcVar2.f92253a = Integer.parseInt(strArrA[0]);
                fcVar2.f92254b = Integer.parseInt(strArrA[1]);
                fcVar2.f92258f = cdmaCellLocation.getBaseStationLatitude();
                fcVar2.f92259g = cdmaCellLocation.getBaseStationLongitude();
                fcVar2.f92260h = cdmaCellLocation.getSystemId();
                fcVar2.f92261i = cdmaCellLocation.getNetworkId();
                fcVar2.f92262j = cdmaCellLocation.getBaseStationId();
                SignalStrength signalStrength2 = this.f92276d;
                if (signalStrength2 != null) {
                    fcVar2.f92271s = signalStrength2.getCdmaDbm();
                }
                fcVar2.f92270r = false;
                this.f92285m.a(fcVar2);
                this.f92273a.add(fcVar2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(eu euVar) {
        this.f92296x = euVar;
    }

    final synchronized void a(List<CellInfo> list) {
        try {
            ArrayList<fc> arrayList = this.f92284l;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (list != null && list.size() > 0) {
                for (int i10 = 0; i10 < list.size(); i10++) {
                    CellInfo cellInfo = list.get(i10);
                    if (cellInfo != null) {
                        boolean zIsRegistered = cellInfo.isRegistered();
                        fc fcVarA = cellInfo instanceof CellInfoCdma ? a((CellInfoCdma) cellInfo, zIsRegistered) : cellInfo instanceof CellInfoGsm ? a((CellInfoGsm) cellInfo, zIsRegistered) : cellInfo instanceof CellInfoWcdma ? a((CellInfoWcdma) cellInfo, zIsRegistered) : cellInfo instanceof CellInfoLte ? a((CellInfoLte) cellInfo, zIsRegistered) : (Build.VERSION.SDK_INT < 29 || !d0.a(cellInfo)) ? null : a(e0.a(cellInfo), zIsRegistered);
                        if (fcVarA != null) {
                            this.f92285m.a(fcVarA);
                            fcVarA.f92265m = (short) Math.min(okhttp3.internal.ws.g.f115525t, this.f92285m.e(fcVarA));
                            fcVarA.f92270r = true;
                            this.f92284l.add(fcVarA);
                        }
                    }
                }
                this.f92281i = false;
                ArrayList<fc> arrayList2 = this.f92284l;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    this.f92281i = true;
                }
            }
        } finally {
        }
    }

    public final void a(boolean z10) {
        this.f92285m.a(z10);
        this.f92286n = 0L;
        synchronized (this.f92288p) {
            this.f92287o = true;
        }
        u();
        this.f92276d = null;
        this.f92274b = null;
    }

    public final void a(boolean z10, boolean z11) {
        try {
            this.f92277e = gd.a(this.f92280h);
            if (t()) {
                b(z10, z11);
                a(v());
                a(w());
            }
            if (this.f92277e) {
                j();
            }
        } catch (SecurityException e10) {
            this.f92279g = e10.getMessage();
        } catch (Throwable th) {
            fv.a(th, "CgiManager", "refresh");
        }
    }

    public static boolean a(int i10) {
        return i10 > 0 && i10 <= 15;
    }
}