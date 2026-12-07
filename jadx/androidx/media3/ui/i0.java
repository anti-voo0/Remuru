package androidx.media3.ui;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.session.MediaSession;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.y;
import androidx.media3.common.m1;
import androidx.media3.common.util.r1;
import androidx.media3.ui.u0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: PlayerNotificationManager.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class i0 {
    public static final String P = "androidx.media3.ui.notification.play";
    public static final String Q = "androidx.media3.ui.notification.pause";
    public static final String R = "androidx.media3.ui.notification.prev";
    public static final String S = "androidx.media3.ui.notification.next";
    public static final String T = "androidx.media3.ui.notification.ffwd";
    public static final String U = "androidx.media3.ui.notification.rewind";
    public static final String V = "androidx.media3.ui.notification.stop";
    public static final String W = "INSTANCE_ID";
    private static final String X = "androidx.media3.ui.notification.dismiss";
    private static final int Y = 1;
    private static final int Z = 2;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static int f58159a0;
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private int G;
    private boolean H;
    private int I;
    private int J;

    @androidx.annotation.v
    private int K;
    private int L;
    private int M;
    private boolean N;

    @androidx.annotation.q0
    private String O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f58160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f58161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f58162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f58163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private final h f58164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final d f58165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f58166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.core.app.d0 f58167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final IntentFilter f58168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m1.g f58169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g f58170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, y.b> f58171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<String, y.b> f58172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final PendingIntent f58173n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f58174o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private y.n f58175p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private List<y.b> f58176q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.q0
    private m1 f58177r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f58178s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f58179t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.q0
    private MediaSession.Token f58180u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f58181v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f58182w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f58183x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f58184y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f58185z;

    /* JADX INFO: compiled from: PlayerNotificationManager.java */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f58186a;

        public void a(Bitmap bitmap) {
            if (bitmap != null) {
                i0.this.s(bitmap, this.f58186a);
            }
        }

        private b(int i10) {
            this.f58186a = i10;
        }
    }

    /* JADX INFO: compiled from: PlayerNotificationManager.java */
    public interface d {
        Map<String, y.b> a(Context context, int i10);

        void b(m1 m1Var, String str, Intent intent);

        List<String> c(m1 m1Var);
    }

    /* JADX INFO: compiled from: PlayerNotificationManager.java */
    public interface e {
        @androidx.annotation.q0
        Bitmap a(m1 m1Var, b bVar);

        @androidx.annotation.q0
        default CharSequence b(m1 m1Var) {
            return null;
        }

        @androidx.annotation.q0
        CharSequence c(m1 m1Var);

        CharSequence d(m1 m1Var);

        @androidx.annotation.q0
        PendingIntent e(m1 m1Var);
    }

    /* JADX INFO: compiled from: PlayerNotificationManager.java */
    private static final class f extends y.AbstractC0335y {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f58206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        private final MediaSession.Token f58207f;

        public f(@androidx.annotation.q0 MediaSession.Token token, int[] iArr) {
            this.f58207f = token;
            this.f58206e = iArr;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        public void b(androidx.core.app.u uVar) {
            Notification.MediaStyle mediaStyle = new Notification.MediaStyle();
            mediaStyle.setShowActionsInCompactView(this.f58206e);
            MediaSession.Token token = this.f58207f;
            if (token != null) {
                mediaStyle.setMediaSession(token);
            }
            uVar.a().setStyle(mediaStyle);
        }
    }

    /* JADX INFO: compiled from: PlayerNotificationManager.java */
    private class g extends BroadcastReceiver {
        private g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            m1 m1Var = i0.this.f58177r;
            if (m1Var != null && i0.this.f58178s && intent.getIntExtra("INSTANCE_ID", i0.this.f58174o) == i0.this.f58174o) {
                String action = intent.getAction();
                if ("androidx.media3.ui.notification.play".equals(action)) {
                    r1.b1(m1Var);
                    return;
                }
                if ("androidx.media3.ui.notification.pause".equals(action)) {
                    r1.a1(m1Var);
                    return;
                }
                if ("androidx.media3.ui.notification.prev".equals(action)) {
                    if (m1Var.b0(7)) {
                        m1Var.x1();
                        return;
                    }
                    return;
                }
                if ("androidx.media3.ui.notification.rewind".equals(action)) {
                    if (m1Var.b0(11)) {
                        m1Var.D2();
                        return;
                    }
                    return;
                }
                if ("androidx.media3.ui.notification.ffwd".equals(action)) {
                    if (m1Var.b0(12)) {
                        m1Var.X0();
                        return;
                    }
                    return;
                }
                if ("androidx.media3.ui.notification.next".equals(action)) {
                    if (m1Var.b0(9)) {
                        m1Var.Q1();
                        return;
                    }
                    return;
                }
                if ("androidx.media3.ui.notification.stop".equals(action)) {
                    if (m1Var.b0(3)) {
                        m1Var.stop();
                    }
                    if (m1Var.b0(20)) {
                        m1Var.f1();
                        return;
                    }
                    return;
                }
                if ("androidx.media3.ui.notification.dismiss".equals(action)) {
                    i0.this.Q(true);
                } else {
                    if (action == null || i0.this.f58165f == null || !i0.this.f58172m.containsKey(action)) {
                        return;
                    }
                    i0.this.f58165f.b(m1Var, action, intent);
                }
            }
        }
    }

    /* JADX INFO: compiled from: PlayerNotificationManager.java */
    public interface h {
        default void a(int i10, Notification notification, boolean z10) {
        }

        default void b(int i10, boolean z10) {
        }
    }

    /* JADX INFO: compiled from: PlayerNotificationManager.java */
    private class i implements m1.g {
        private i() {
        }

        @Override // androidx.media3.common.m1.g
        public void M(m1 m1Var, m1.f fVar) {
            if (fVar.c(4, 5, 7, 0, 12, 11, 8, 9, 14)) {
                i0.this.r();
            }
        }
    }

    /* JADX INFO: compiled from: PlayerNotificationManager.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    /* JADX INFO: compiled from: PlayerNotificationManager.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface k {
    }

    protected i0(Context context, String str, int i10, e eVar, @androidx.annotation.q0 h hVar, @androidx.annotation.q0 d dVar, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, @androidx.annotation.q0 String str2) {
        Context applicationContext = context.getApplicationContext();
        this.f58160a = applicationContext;
        this.f58161b = str;
        this.f58162c = i10;
        this.f58163d = eVar;
        this.f58164e = hVar;
        this.f58165f = dVar;
        this.K = i11;
        this.O = str2;
        int i19 = f58159a0;
        f58159a0 = i19 + 1;
        this.f58174o = i19;
        this.f58166g = r1.I(Looper.getMainLooper(), new Handler.Callback() { // from class: androidx.media3.ui.h0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f58157a.p(message);
            }
        });
        this.f58167h = androidx.core.app.d0.q(applicationContext);
        this.f58169j = new i();
        this.f58170k = new g();
        this.f58168i = new IntentFilter();
        this.f58181v = true;
        this.f58182w = true;
        this.D = true;
        this.E = true;
        this.f58185z = true;
        this.A = true;
        this.H = true;
        this.N = true;
        this.J = 0;
        this.I = 0;
        this.M = -1;
        this.G = 1;
        this.L = 1;
        Map<String, y.b> mapL = l(applicationContext, i19, i12, i13, i14, i15, i16, i17, i18);
        this.f58171l = mapL;
        Iterator<String> it = mapL.keySet().iterator();
        while (it.hasNext()) {
            this.f58168i.addAction(it.next());
        }
        Map<String, y.b> mapA = dVar != null ? dVar.a(applicationContext, this.f58174o) : Collections.EMPTY_MAP;
        this.f58172m = mapA;
        Iterator<String> it2 = mapA.keySet().iterator();
        while (it2.hasNext()) {
            this.f58168i.addAction(it2.next());
        }
        this.f58173n = j("androidx.media3.ui.notification.dismiss", applicationContext, this.f58174o);
        this.f58168i.addAction("androidx.media3.ui.notification.dismiss");
    }

    @SuppressLint({"MissingPermission"})
    private void P(m1 m1Var, @androidx.annotation.q0 Bitmap bitmap) {
        boolean zO = o(m1Var);
        y.n nVarK = k(m1Var, this.f58175p, zO, bitmap);
        this.f58175p = nVarK;
        if (nVarK == null) {
            Q(false);
            return;
        }
        this.f58167h.G(null, this.f58162c, nVarK.h());
        if (!this.f58178s) {
            r1.g2(this.f58160a, this.f58170k, this.f58168i);
        }
        if (this.f58164e != null && !zO) {
            boolean z10 = this.f58178s;
        }
        this.f58178s = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(boolean z10) {
        if (this.f58178s) {
            this.f58178s = false;
            this.f58166g.removeMessages(1);
            this.f58167h.d(null, this.f58162c);
            this.f58160a.unregisterReceiver(this.f58170k);
        }
    }

    private static PendingIntent j(String str, Context context, int i10) {
        Intent intent = new Intent(str).setPackage(context.getPackageName());
        intent.putExtra("INSTANCE_ID", i10);
        return PendingIntent.getBroadcast(context, i10, intent, 201326592);
    }

    private static Map<String, y.b> l(Context context, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        HashMap map = new HashMap();
        map.put("androidx.media3.ui.notification.play", new y.b(i11, context.getString(u0.k.f58432l), j("androidx.media3.ui.notification.play", context, i10)));
        map.put("androidx.media3.ui.notification.pause", new y.b(i12, context.getString(u0.k.f58431k), j("androidx.media3.ui.notification.pause", context, i10)));
        map.put("androidx.media3.ui.notification.stop", new y.b(i13, context.getString(u0.k.f58444x), j("androidx.media3.ui.notification.stop", context, i10)));
        map.put("androidx.media3.ui.notification.rewind", new y.b(i14, context.getString(u0.k.f58438r), j("androidx.media3.ui.notification.rewind", context, i10)));
        map.put("androidx.media3.ui.notification.ffwd", new y.b(i15, context.getString(u0.k.f58424d), j("androidx.media3.ui.notification.ffwd", context, i10)));
        map.put("androidx.media3.ui.notification.prev", new y.b(i16, context.getString(u0.k.f58434n), j("androidx.media3.ui.notification.prev", context, i10)));
        map.put("androidx.media3.ui.notification.next", new y.b(i17, context.getString(u0.k.f58428h), j("androidx.media3.ui.notification.next", context, i10)));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            m1 m1Var = this.f58177r;
            if (m1Var != null) {
                P(m1Var, null);
            }
        } else {
            if (i10 != 2) {
                return false;
            }
            m1 m1Var2 = this.f58177r;
            if (m1Var2 != null && this.f58178s && this.f58179t == message.arg1) {
                P(m1Var2, (Bitmap) message.obj);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (this.f58166g.hasMessages(1)) {
            return;
        }
        this.f58166g.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(Bitmap bitmap, int i10) {
        this.f58166g.obtainMessage(2, i10, -1, bitmap).sendToTarget();
    }

    private static void x(y.n nVar, @androidx.annotation.q0 Bitmap bitmap) {
        nVar.b0(bitmap);
    }

    public final void A(int i10) {
        if (this.M == i10) {
            return;
        }
        if (i10 != -2 && i10 != -1 && i10 != 0 && i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException();
        }
        this.M = i10;
        q();
    }

    public void B(boolean z10) {
        if (this.E != z10) {
            this.E = z10;
            q();
        }
    }

    public final void C(@androidx.annotation.v int i10) {
        if (this.K != i10) {
            this.K = i10;
            q();
        }
    }

    public final void D(boolean z10) {
        if (this.N != z10) {
            this.N = z10;
            q();
        }
    }

    public final void E(boolean z10) {
        if (this.A != z10) {
            this.A = z10;
            q();
        }
    }

    public final void F(boolean z10) {
        if (this.C != z10) {
            this.C = z10;
            if (z10) {
                this.f58184y = false;
            }
            q();
        }
    }

    public final void G(boolean z10) {
        if (this.f58182w != z10) {
            this.f58182w = z10;
            q();
        }
    }

    public final void H(boolean z10) {
        if (this.f58184y != z10) {
            this.f58184y = z10;
            if (z10) {
                this.C = false;
            }
            q();
        }
    }

    public final void I(boolean z10) {
        if (this.D != z10) {
            this.D = z10;
            q();
        }
    }

    public final void J(boolean z10) {
        if (this.f58181v != z10) {
            this.f58181v = z10;
            q();
        }
    }

    public final void K(boolean z10) {
        if (this.f58183x != z10) {
            this.f58183x = z10;
            if (z10) {
                this.B = false;
            }
            q();
        }
    }

    public final void L(boolean z10) {
        if (this.f58185z != z10) {
            this.f58185z = z10;
            q();
        }
    }

    public final void M(boolean z10) {
        if (this.B != z10) {
            this.B = z10;
            if (z10) {
                this.f58183x = false;
            }
            q();
        }
    }

    public final void N(boolean z10) {
        if (this.F == z10) {
            return;
        }
        this.F = z10;
        q();
    }

    public final void O(int i10) {
        if (this.L == i10) {
            return;
        }
        if (i10 != -1 && i10 != 0 && i10 != 1) {
            throw new IllegalStateException();
        }
        this.L = i10;
        q();
    }

    @androidx.annotation.q0
    protected y.n k(m1 m1Var, @androidx.annotation.q0 y.n nVar, boolean z10, @androidx.annotation.q0 Bitmap bitmap) {
        if (m1Var.getPlaybackState() == 1 && m1Var.b0(17) && m1Var.N1().z()) {
            this.f58176q = null;
            return null;
        }
        List<String> listN = n(m1Var);
        ArrayList arrayList = (ArrayList) listN;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            String str = (String) arrayList.get(i10);
            y.b bVar = this.f58171l.containsKey(str) ? this.f58171l.get(str) : this.f58172m.get(str);
            if (bVar != null) {
                arrayList2.add(bVar);
            }
        }
        if (nVar == null || !arrayList2.equals(this.f58176q)) {
            nVar = new y.n(this.f58160a, this.f58161b);
            this.f58176q = arrayList2;
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                nVar.b((y.b) arrayList2.get(i11));
            }
        }
        nVar.z0(new f(this.f58180u, m(listN, m1Var)));
        nVar.T(this.f58173n);
        nVar.D(this.G).i0(z10).I(this.J).J(this.H).t0(this.K).G0(this.L).k0(this.M).S(this.I);
        if (this.N && m1Var.b0(16) && m1Var.l() && !m1Var.w() && !m1Var.K1() && m1Var.d().f48274a == 1.0f) {
            nVar.H0(System.currentTimeMillis() - m1Var.h2()).r0(true).E0(true);
        } else {
            nVar.r0(false).E0(false);
        }
        nVar.O(this.f58163d.d(m1Var));
        nVar.N(this.f58163d.c(m1Var));
        this.f58163d.getClass();
        nVar.A0(null);
        if (bitmap == null) {
            e eVar = this.f58163d;
            int i12 = this.f58179t + 1;
            this.f58179t = i12;
            bitmap = eVar.a(m1Var, new b(i12));
        }
        nVar.b0(bitmap);
        nVar.M(this.f58163d.e(m1Var));
        String str2 = this.O;
        if (str2 != null) {
            nVar.Y(str2);
        }
        nVar.j0(true);
        return nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected int[] m(List<String> list, m1 m1Var) {
        int i10;
        int iIndexOf = list.indexOf("androidx.media3.ui.notification.pause");
        int iIndexOf2 = list.indexOf("androidx.media3.ui.notification.play");
        int iIndexOf3 = this.f58183x ? list.indexOf("androidx.media3.ui.notification.prev") : this.B ? list.indexOf("androidx.media3.ui.notification.rewind") : -1;
        int iIndexOf4 = this.f58184y ? list.indexOf("androidx.media3.ui.notification.next") : this.C ? list.indexOf("androidx.media3.ui.notification.ffwd") : -1;
        int[] iArr = new int[3];
        int i11 = 0;
        if (iIndexOf3 != -1) {
            iArr[0] = iIndexOf3;
            i11 = 1;
        }
        boolean zW2 = r1.w2(m1Var, this.E);
        if (iIndexOf == -1 || zW2) {
            if (iIndexOf2 != -1 && zW2) {
                i10 = i11 + 1;
                iArr[i11] = iIndexOf2;
            }
            if (iIndexOf4 != -1) {
                iArr[i11] = iIndexOf4;
                i11++;
            }
            return Arrays.copyOf(iArr, i11);
        }
        i10 = i11 + 1;
        iArr[i11] = iIndexOf;
        i11 = i10;
        if (iIndexOf4 != -1) {
        }
        return Arrays.copyOf(iArr, i11);
    }

    protected List<String> n(m1 m1Var) {
        boolean zB0 = m1Var.b0(7);
        boolean zB02 = m1Var.b0(11);
        boolean zB03 = m1Var.b0(12);
        boolean zB04 = m1Var.b0(9);
        ArrayList arrayList = new ArrayList();
        if (this.f58181v && zB0) {
            arrayList.add("androidx.media3.ui.notification.prev");
        }
        if (this.f58185z && zB02) {
            arrayList.add("androidx.media3.ui.notification.rewind");
        }
        if (this.D) {
            if (r1.w2(m1Var, this.E)) {
                arrayList.add("androidx.media3.ui.notification.play");
            } else {
                arrayList.add("androidx.media3.ui.notification.pause");
            }
        }
        if (this.A && zB03) {
            arrayList.add("androidx.media3.ui.notification.ffwd");
        }
        if (this.f58182w && zB04) {
            arrayList.add("androidx.media3.ui.notification.next");
        }
        d dVar = this.f58165f;
        if (dVar != null) {
            arrayList.addAll(dVar.c(m1Var));
        }
        if (this.F) {
            arrayList.add("androidx.media3.ui.notification.stop");
        }
        return arrayList;
    }

    protected boolean o(m1 m1Var) {
        int playbackState = m1Var.getPlaybackState();
        return (playbackState == 2 || playbackState == 3) && m1Var.p0();
    }

    public final void q() {
        if (this.f58178s) {
            r();
        }
    }

    public final void t(int i10) {
        if (this.G == i10) {
            return;
        }
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException();
        }
        this.G = i10;
        q();
    }

    public final void u(int i10) {
        if (this.J != i10) {
            this.J = i10;
            q();
        }
    }

    public final void v(boolean z10) {
        if (this.H != z10) {
            this.H = z10;
            q();
        }
    }

    public final void w(int i10) {
        if (this.I != i10) {
            this.I = i10;
            q();
        }
    }

    public final void y(MediaSession.Token token) {
        if (Objects.equals(this.f58180u, token)) {
            return;
        }
        this.f58180u = token;
        q();
    }

    public final void z(@androidx.annotation.q0 m1 m1Var) {
        boolean z10 = true;
        com.google.common.base.j0.g0(Looper.myLooper() == Looper.getMainLooper());
        if (m1Var != null && m1Var.O1() != Looper.getMainLooper()) {
            z10 = false;
        }
        com.google.common.base.j0.d(z10);
        m1 m1Var2 = this.f58177r;
        if (m1Var2 == m1Var) {
            return;
        }
        if (m1Var2 != null) {
            m1Var2.H1(this.f58169j);
            if (m1Var == null) {
                Q(false);
            }
        }
        this.f58177r = m1Var;
        if (m1Var != null) {
            m1Var.L1(this.f58169j);
            r();
        }
    }

    /* JADX INFO: compiled from: PlayerNotificationManager.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Context f58188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f58189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final String f58190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        protected h f58191d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        protected d f58192e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected e f58193f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected int f58194g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected int f58195h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected int f58196i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected int f58197j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected int f58198k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        protected int f58199l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        protected int f58200m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        protected int f58201n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected int f58202o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected int f58203p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        protected int f58204q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @androidx.annotation.q0
        protected String f58205r;

        @Deprecated
        public c(Context context, int i10, String str, e eVar) {
            this(context, i10, str);
            this.f58193f = eVar;
        }

        public i0 a() {
            int i10 = this.f58194g;
            if (i10 != 0) {
                androidx.media3.common.util.p0.a(this.f58188a, this.f58190c, i10, this.f58195h, this.f58196i);
            }
            return new i0(this.f58188a, this.f58190c, this.f58189b, this.f58193f, this.f58191d, this.f58192e, this.f58197j, this.f58199l, this.f58200m, this.f58201n, this.f58198k, this.f58202o, this.f58203p, this.f58204q, this.f58205r);
        }

        public c b(int i10) {
            this.f58195h = i10;
            return this;
        }

        public c c(int i10) {
            this.f58196i = i10;
            return this;
        }

        public c d(int i10) {
            this.f58194g = i10;
            return this;
        }

        public c e(d dVar) {
            this.f58192e = dVar;
            return this;
        }

        public c f(int i10) {
            this.f58202o = i10;
            return this;
        }

        public c g(String str) {
            this.f58205r = str;
            return this;
        }

        public c h(e eVar) {
            this.f58193f = eVar;
            return this;
        }

        public c i(int i10) {
            this.f58204q = i10;
            return this;
        }

        public c j(h hVar) {
            this.f58191d = hVar;
            return this;
        }

        public c k(int i10) {
            this.f58200m = i10;
            return this;
        }

        public c l(int i10) {
            this.f58199l = i10;
            return this;
        }

        public c m(int i10) {
            this.f58203p = i10;
            return this;
        }

        public c n(int i10) {
            this.f58198k = i10;
            return this;
        }

        public c o(int i10) {
            this.f58197j = i10;
            return this;
        }

        public c p(int i10) {
            this.f58201n = i10;
            return this;
        }

        public c(Context context, @androidx.annotation.g0(from = 1) int i10, String str) {
            com.google.common.base.j0.d(i10 > 0);
            this.f58188a = context;
            this.f58189b = i10;
            this.f58190c = str;
            this.f58196i = 2;
            this.f58193f = new androidx.media3.ui.d(null);
            this.f58197j = u0.e.f58317c0;
            this.f58199l = u0.e.Z;
            this.f58200m = u0.e.Y;
            this.f58201n = u0.e.f58319d0;
            this.f58198k = u0.e.f58315b0;
            this.f58202o = u0.e.W;
            this.f58203p = u0.e.f58313a0;
            this.f58204q = u0.e.X;
        }
    }
}