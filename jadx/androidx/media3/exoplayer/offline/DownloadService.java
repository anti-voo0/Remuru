package androidx.media3.exoplayer.offline;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.g1;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.p0;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.offline.n;
import androidx.media3.exoplayer.scheduler.Requirements;
import com.google.common.base.j0;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class DownloadService extends Service {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f52498y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final long f52499z = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final c f52500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final String f52501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @g1
    private final int f52502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @g1
    private final int f52503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f52504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f52506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f52507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f52508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f52509j;
    private static final String A = "DownloadService";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f52484k = "androidx.media3.exoplayer.downloadService.action.INIT";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f52485l = "androidx.media3.exoplayer.downloadService.action.RESTART";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f52486m = "androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f52487n = "androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f52488o = "androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f52489p = "androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f52490q = "androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f52491r = "androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f52492s = "androidx.media3.exoplayer.downloadService.action.SET_REQUIREMENTS";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f52493t = "download_request";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f52494u = "content_id";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f52495v = "stop_reason";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f52496w = "requirements";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f52497x = "foreground";
    private static final HashMap<Class<? extends DownloadService>, b> B = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements n.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f52510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n f52511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f52512c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private final androidx.media3.exoplayer.scheduler.d f52513d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Class<? extends DownloadService> f52514e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        private DownloadService f52515f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Requirements f52516g;

        @xc.m({"scheduler"})
        private void k() {
            Requirements requirements = new Requirements(0);
            if (n(requirements)) {
                this.f52513d.cancel();
                this.f52516g = requirements;
            }
        }

        private void m() {
            if (this.f52512c) {
                try {
                    r1.C2(this.f52510a, DownloadService.t(this.f52510a, this.f52514e, "androidx.media3.exoplayer.downloadService.action.RESTART"));
                    return;
                } catch (IllegalStateException unused) {
                    androidx.media3.common.util.c0.n("DownloadService", "Failed to restart (foreground launch restriction)");
                    return;
                }
            }
            try {
                this.f52510a.startService(DownloadService.t(this.f52510a, this.f52514e, "androidx.media3.exoplayer.downloadService.action.INIT"));
            } catch (IllegalStateException unused2) {
                androidx.media3.common.util.c0.n("DownloadService", "Failed to restart (process is idle)");
            }
        }

        private boolean n(Requirements requirements) {
            return !Objects.equals(this.f52516g, requirements);
        }

        private boolean o() {
            DownloadService downloadService = this.f52515f;
            return downloadService == null || DownloadService.g(downloadService);
        }

        @Override // androidx.media3.exoplayer.offline.n.d
        public void a(n nVar, boolean z10) {
            if (z10 || nVar.i() || !o()) {
                return;
            }
            List<androidx.media3.exoplayer.offline.c> listG = nVar.g();
            for (int i10 = 0; i10 < listG.size(); i10++) {
                if (listG.get(i10).f52603b == 0) {
                    m();
                    return;
                }
            }
        }

        @Override // androidx.media3.exoplayer.offline.n.d
        public void b(n nVar, androidx.media3.exoplayer.offline.c cVar) {
            DownloadService downloadService = this.f52515f;
            if (downloadService != null) {
                downloadService.A();
            }
        }

        @Override // androidx.media3.exoplayer.offline.n.d
        public void d(n nVar, Requirements requirements, int i10) {
            p();
        }

        @Override // androidx.media3.exoplayer.offline.n.d
        public void e(n nVar, androidx.media3.exoplayer.offline.c cVar, @q0 Exception exc) {
            DownloadService downloadService = this.f52515f;
            if (downloadService != null) {
                downloadService.z(cVar);
            }
            if (o() && DownloadService.y(cVar.f52603b)) {
                androidx.media3.common.util.c0.n("DownloadService", "DownloadService wasn't running. Restarting.");
                m();
            }
        }

        @Override // androidx.media3.exoplayer.offline.n.d
        public final void f(n nVar) {
            DownloadService downloadService = this.f52515f;
            if (downloadService != null) {
                downloadService.C();
            }
        }

        @Override // androidx.media3.exoplayer.offline.n.d
        public void g(n nVar) {
            DownloadService downloadService = this.f52515f;
            if (downloadService != null) {
                downloadService.B(nVar.g());
            }
        }

        public void j(final DownloadService downloadService) {
            j0.g0(this.f52515f == null);
            this.f52515f = downloadService;
            if (this.f52511b.p()) {
                r1.L().postAtFrontOfQueue(new Runnable() { // from class: androidx.media3.exoplayer.offline.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        downloadService.B(this.f52677a.f52511b.g());
                    }
                });
            }
        }

        public void l(DownloadService downloadService) {
            j0.g0(this.f52515f == downloadService);
            this.f52515f = null;
        }

        public boolean p() {
            boolean zQ = this.f52511b.q();
            if (this.f52513d == null) {
                return !zQ;
            }
            if (!zQ) {
                k();
                return true;
            }
            Requirements requirementsM = this.f52511b.m();
            if (!this.f52513d.b(requirementsM).equals(requirementsM)) {
                k();
                return false;
            }
            if (!n(requirementsM)) {
                return true;
            }
            if (this.f52513d.a(requirementsM, this.f52510a.getPackageName(), "androidx.media3.exoplayer.downloadService.action.RESTART")) {
                this.f52516g = requirementsM;
                return true;
            }
            androidx.media3.common.util.c0.n("DownloadService", "Failed to schedule restart");
            k();
            return false;
        }

        private b(Context context, n nVar, boolean z10, @q0 androidx.media3.exoplayer.scheduler.d dVar, Class<? extends DownloadService> cls) {
            this.f52510a = context;
            this.f52511b = nVar;
            this.f52512c = z10;
            this.f52513d = dVar;
            this.f52514e = cls;
            nVar.e(this);
            p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f52517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f52518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f52519c = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f52520d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f52521e;

        public c(int i10, long j10) {
            this.f52517a = i10;
            this.f52518b = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"InlinedApi"})
        public void f() {
            b bVar = DownloadService.this.f52504e;
            bVar.getClass();
            n nVar = bVar.f52511b;
            Notification notificationS = DownloadService.this.s(nVar.g(), nVar.l());
            if (this.f52521e) {
                ((NotificationManager) DownloadService.this.getSystemService("notification")).notify(this.f52517a, notificationS);
            } else {
                r1.s2(DownloadService.this, this.f52517a, notificationS, 1, "dataSync");
                this.f52521e = true;
            }
            if (this.f52520d) {
                this.f52519c.removeCallbacksAndMessages(null);
                this.f52519c.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.offline.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f52679a.f();
                    }
                }, this.f52518b);
            }
        }

        public void b() {
            if (this.f52521e) {
                f();
            }
        }

        public void c() {
            if (this.f52521e) {
                return;
            }
            f();
        }

        public void d() {
            this.f52520d = true;
            f();
        }

        public void e() {
            this.f52520d = false;
            this.f52519c.removeCallbacksAndMessages(null);
        }
    }

    protected DownloadService(int i10) {
        this(i10, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        c cVar = this.f52500a;
        if (cVar != null) {
            cVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(List<androidx.media3.exoplayer.offline.c> list) {
        if (this.f52500a != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (y(list.get(i10).f52603b)) {
                    this.f52500a.d();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        c cVar = this.f52500a;
        if (cVar != null) {
            cVar.e();
        }
        b bVar = this.f52504e;
        bVar.getClass();
        if (bVar.p()) {
            if (Build.VERSION.SDK_INT >= 28 || !this.f52507h) {
                this.f52508i |= stopSelfResult(this.f52505f);
            } else {
                stopSelf();
                this.f52508i = true;
            }
        }
    }

    public static void D(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i10, boolean z10) {
        N(context, i(context, cls, downloadRequest, i10, z10), z10);
    }

    public static void E(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z10) {
        N(context, i(context, cls, downloadRequest, 0, z10), z10);
    }

    public static void F(Context context, Class<? extends DownloadService> cls, boolean z10) {
        N(context, u(context, cls, "androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS", z10), z10);
    }

    public static void G(Context context, Class<? extends DownloadService> cls, boolean z10) {
        N(context, u(context, cls, "androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS", z10), z10);
    }

    public static void H(Context context, Class<? extends DownloadService> cls, String str, boolean z10) {
        N(context, m(context, cls, str, z10), z10);
    }

    public static void I(Context context, Class<? extends DownloadService> cls, boolean z10) {
        N(context, u(context, cls, "androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS", z10), z10);
    }

    public static void J(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z10) {
        N(context, o(context, cls, requirements, z10), z10);
    }

    public static void K(Context context, Class<? extends DownloadService> cls, @q0 String str, int i10, boolean z10) {
        N(context, p(context, cls, str, i10, z10), z10);
    }

    public static void L(Context context, Class<? extends DownloadService> cls) {
        context.startService(t(context, cls, "androidx.media3.exoplayer.downloadService.action.INIT"));
    }

    public static void M(Context context, Class<? extends DownloadService> cls) {
        r1.C2(context, u(context, cls, "androidx.media3.exoplayer.downloadService.action.INIT", true));
    }

    private static void N(Context context, Intent intent, boolean z10) {
        if (z10) {
            r1.C2(context, intent);
        } else {
            context.startService(intent);
        }
    }

    static boolean g(DownloadService downloadService) {
        return downloadService.f52508i;
    }

    public static Intent i(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i10, boolean z10) {
        return u(context, cls, "androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD", z10).putExtra("download_request", downloadRequest).putExtra("stop_reason", i10);
    }

    public static Intent j(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z10) {
        return i(context, cls, downloadRequest, 0, z10);
    }

    public static Intent k(Context context, Class<? extends DownloadService> cls, boolean z10) {
        return u(context, cls, "androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS", z10);
    }

    public static Intent l(Context context, Class<? extends DownloadService> cls, boolean z10) {
        return u(context, cls, "androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS", z10);
    }

    public static Intent m(Context context, Class<? extends DownloadService> cls, String str, boolean z10) {
        return u(context, cls, "androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD", z10).putExtra("content_id", str);
    }

    public static Intent n(Context context, Class<? extends DownloadService> cls, boolean z10) {
        return u(context, cls, "androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS", z10);
    }

    public static Intent o(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z10) {
        return u(context, cls, "androidx.media3.exoplayer.downloadService.action.SET_REQUIREMENTS", z10).putExtra("requirements", requirements);
    }

    public static Intent p(Context context, Class<? extends DownloadService> cls, @q0 String str, int i10, boolean z10) {
        return u(context, cls, "androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON", z10).putExtra("content_id", str).putExtra("stop_reason", i10);
    }

    public static void q() {
        B.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Intent t(Context context, Class<? extends DownloadService> cls, String str) {
        return new Intent(context, cls).setAction(str);
    }

    private static Intent u(Context context, Class<? extends DownloadService> cls, String str, boolean z10) {
        return t(context, cls, str).putExtra("foreground", z10);
    }

    private boolean x() {
        return this.f52508i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean y(int i10) {
        return i10 == 2 || i10 == 5 || i10 == 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(androidx.media3.exoplayer.offline.c cVar) {
        if (this.f52500a != null) {
            if (y(cVar.f52603b)) {
                this.f52500a.d();
            } else {
                this.f52500a.b();
            }
        }
    }

    @Override // android.app.Service
    @q0
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f52501b;
        if (str != null) {
            p0.a(this, str, this.f52502c, this.f52503d, 2);
        }
        Class<?> cls = getClass();
        HashMap<Class<? extends DownloadService>, b> map = B;
        b bVar = map.get(cls);
        if (bVar == null) {
            boolean z10 = this.f52500a != null;
            androidx.media3.exoplayer.scheduler.d dVarV = (z10 && (Build.VERSION.SDK_INT < 31)) ? v() : null;
            n nVarR = r();
            nVarR.C();
            b bVar2 = new b(getApplicationContext(), nVarR, z10, dVarV, cls);
            map.put((Class<? extends DownloadService>) cls, bVar2);
            bVar = bVar2;
        }
        this.f52504e = bVar;
        bVar.j(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f52509j = true;
        b bVar = this.f52504e;
        bVar.getClass();
        bVar.l(this);
        c cVar = this.f52500a;
        if (cVar != null) {
            cVar.e();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@q0 Intent intent, int i10, int i11) {
        String action;
        String stringExtra;
        n nVar;
        c cVar;
        this.f52505f = i11;
        this.f52507h = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra("content_id");
            this.f52506g |= intent.getBooleanExtra("foreground", false) || "androidx.media3.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = "androidx.media3.exoplayer.downloadService.action.INIT";
        }
        b bVar = this.f52504e;
        bVar.getClass();
        nVar = bVar.f52511b;
        switch (action) {
            case "androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON":
                intent.getClass();
                if (!intent.hasExtra("stop_reason")) {
                    androidx.media3.common.util.c0.d("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    nVar.H(stringExtra, intent.getIntExtra("stop_reason", 0));
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    nVar.A(stringExtra);
                    break;
                } else {
                    androidx.media3.common.util.c0.d("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.RESTART":
            case "androidx.media3.exoplayer.downloadService.action.INIT":
                break;
            case "androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                nVar.C();
                break;
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                nVar.z();
                break;
            case "androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD":
                intent.getClass();
                DownloadRequest downloadRequest = (DownloadRequest) intent.getParcelableExtra("download_request");
                if (downloadRequest != null) {
                    nVar.d(downloadRequest, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    androidx.media3.common.util.c0.d("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.SET_REQUIREMENTS":
                intent.getClass();
                Requirements requirements = (Requirements) intent.getParcelableExtra("requirements");
                if (requirements != null) {
                    nVar.G(requirements);
                    break;
                } else {
                    androidx.media3.common.util.c0.d("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                nVar.x();
                break;
            default:
                androidx.media3.common.util.c0.d("DownloadService", "Ignored unrecognized action: ".concat(action));
                break;
        }
        if (this.f52506g && (cVar = this.f52500a) != null) {
            cVar.c();
        }
        this.f52508i = false;
        if (nVar.o()) {
            C();
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.f52507h = true;
    }

    public void onTimeout(int i10, int i11) {
        androidx.media3.common.util.c0.n("DownloadService", "onTimeout() called by system. Calling stopSelf() to terminate gracefully.");
        stopSelf();
    }

    protected abstract n r();

    protected abstract Notification s(List<androidx.media3.exoplayer.offline.c> list, int i10);

    @q0
    protected abstract androidx.media3.exoplayer.scheduler.d v();

    protected final void w() {
        c cVar = this.f52500a;
        if (cVar == null || this.f52509j) {
            return;
        }
        cVar.b();
    }

    protected DownloadService(int i10, long j10) {
        this(i10, j10, null, 0, 0);
    }

    protected DownloadService(int i10, long j10, @q0 String str, @g1 int i11, @g1 int i12) {
        if (i10 == 0) {
            this.f52500a = null;
            this.f52501b = null;
            this.f52502c = 0;
            this.f52503d = 0;
            return;
        }
        this.f52500a = new c(i10, j10);
        this.f52501b = str;
        this.f52502c = i11;
        this.f52503d = i12;
    }
}