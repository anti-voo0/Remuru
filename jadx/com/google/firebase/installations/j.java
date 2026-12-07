package com.google.firebase.installations;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.remote.d;
import com.google.firebase.installations.remote.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: classes5.dex */
public class j implements k {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f89451p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f89452q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f89453r = 30;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.g f89459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.installations.remote.c f89460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.installations.local.c f89461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f89462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.components.t<com.google.firebase.installations.local.b> f89463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f89464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f89465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f89466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f89467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @b0("this")
    private String f89468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @b0("FirebaseInstallations.this")
    private Set<s6.a> f89469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @b0("lock")
    private final List<s> f89470l;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f89455t = "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f89456u = "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f89457v = "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f89458w = "Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request.";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f89449n = "generatefid.lock";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f89450o = "CHIME_ANDROID_SDK";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f89448m = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final ThreadFactory f89454s = new a();

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f89471a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        @SuppressLint({"ThreadPoolCreation"})
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f89471a.getAndIncrement())));
        }
    }

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    class b implements s6.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s6.a f89472a;

        b(s6.a aVar) {
            this.f89472a = aVar;
        }

        @Override // s6.b
        public void a() {
            synchronized (j.this) {
                j.this.f89469k.remove(this.f89472a);
            }
        }
    }

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f89474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f89475b;

        static {
            int[] iArr = new int[f.b.values().length];
            f89475b = iArr;
            try {
                iArr[f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f89475b[f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f89475b[f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f89474a = iArr2;
            try {
                iArr2[d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f89474a[d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    j(final com.google.firebase.g gVar, @o0 r6.b<com.google.firebase.heartbeatinfo.j> bVar, @o0 ExecutorService executorService, @o0 Executor executor) {
        this(executorService, executor, gVar, new com.google.firebase.installations.remote.c(gVar.n(), bVar), new com.google.firebase.installations.local.c(gVar), t.c(), new com.google.firebase.components.t(new r6.b() { // from class: com.google.firebase.installations.e
            @Override // r6.b
            public final Object get() {
                return j.h(gVar);
            }
        }), new r());
    }

    /* JADX WARN: Finally extract failed */
    private void A(com.google.firebase.installations.local.d dVar) {
        synchronized (f89448m) {
            try {
                d dVarA = d.a(this.f89459a.n(), "generatefid.lock");
                try {
                    this.f89461c.c(dVar);
                    if (dVarA != null) {
                        dVarA.b();
                    }
                } catch (Throwable th) {
                    if (dVarA != null) {
                        dVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void B() {
        Preconditions.checkNotEmpty(r(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(z(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(q(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(t.h(r()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(t.g(q()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String C(com.google.firebase.installations.local.d dVar) {
        if ((!this.f89459a.r().equals("CHIME_ANDROID_SDK") && !this.f89459a.B()) || !dVar.m()) {
            return this.f89464f.a();
        }
        String strF = t().f();
        return TextUtils.isEmpty(strF) ? this.f89464f.a() : strF;
    }

    private com.google.firebase.installations.local.d D(com.google.firebase.installations.local.d dVar) throws FirebaseInstallationsException {
        com.google.firebase.installations.remote.d dVarD = this.f89460b.d(q(), dVar.d(), z(), r(), (dVar.d() == null || dVar.d().length() != 11) ? null : t().i());
        int i10 = c.f89474a[dVarD.e().ordinal()];
        if (i10 == 1) {
            return dVar.s(dVarD.c(), dVarD.d(), this.f89462d.b(), dVarD.b().c(), dVarD.b().d());
        }
        if (i10 == 2) {
            return dVar.q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
    }

    private void E(Exception exc) {
        synchronized (this.f89465g) {
            try {
                Iterator<s> it = this.f89470l.iterator();
                while (it.hasNext()) {
                    if (it.next().a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void F(com.google.firebase.installations.local.d dVar) {
        synchronized (this.f89465g) {
            try {
                Iterator<s> it = this.f89470l.iterator();
                while (it.hasNext()) {
                    if (it.next().b(dVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void G(String str) {
        this.f89468j = str;
    }

    private synchronized void H(com.google.firebase.installations.local.d dVar, com.google.firebase.installations.local.d dVar2) {
        if (this.f89469k.size() != 0 && !TextUtils.equals(dVar.d(), dVar2.d())) {
            Iterator<s6.a> it = this.f89469k.iterator();
            while (it.hasNext()) {
                it.next().a(dVar2.d());
            }
        }
    }

    public static /* synthetic */ Void d(j jVar) throws FirebaseInstallationsException {
        jVar.m();
        return null;
    }

    public static /* synthetic */ com.google.firebase.installations.local.b h(com.google.firebase.g gVar) {
        return new com.google.firebase.installations.local.b(gVar);
    }

    private Task<o> j() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        l(new m(this.f89462d, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    private Task<String> k() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        l(new n(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    private void l(s sVar) {
        synchronized (this.f89465g) {
            this.f89470l.add(sVar);
        }
    }

    private Void m() throws FirebaseInstallationsException {
        G(null);
        com.google.firebase.installations.local.d dVarW = w();
        if (dVarW.k()) {
            this.f89460b.e(q(), dVarW.d(), z(), dVarW.f());
        }
        A(dVarW.r());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(boolean z10) {
        com.google.firebase.installations.local.d dVarD;
        com.google.firebase.installations.local.d dVarW = w();
        try {
            if (dVarW.i() || dVarW.l()) {
                dVarD = D(dVarW);
            } else {
                if (!z10 && !this.f89462d.f(dVarW)) {
                    return;
                }
                dVarD = p(dVarW);
            }
            A(dVarD);
            H(dVarW, dVarD);
            if (dVarD.k()) {
                G(dVarD.d());
            }
            if (dVarD.i()) {
                E(new FirebaseInstallationsException(FirebaseInstallationsException.a.BAD_CONFIG));
            } else if (dVarD.j()) {
                E(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                F(dVarD);
            }
        } catch (FirebaseInstallationsException e10) {
            E(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(final boolean z10) {
        com.google.firebase.installations.local.d dVarY = y();
        if (z10) {
            dVarY = dVarY.p();
        }
        F(dVarY);
        this.f89467i.execute(new Runnable() { // from class: com.google.firebase.installations.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f89442a.n(z10);
            }
        });
    }

    private com.google.firebase.installations.local.d p(@o0 com.google.firebase.installations.local.d dVar) throws FirebaseInstallationsException {
        com.google.firebase.installations.remote.f fVarF = this.f89460b.f(q(), dVar.d(), z(), dVar.f());
        int i10 = c.f89475b[fVarF.b().ordinal()];
        if (i10 == 1) {
            return dVar.o(fVarF.c(), fVarF.d(), this.f89462d.b());
        }
        if (i10 == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i10 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
        }
        G(null);
        return dVar.r();
    }

    private synchronized String s() {
        return this.f89468j;
    }

    private com.google.firebase.installations.local.b t() {
        return this.f89463e.get();
    }

    @o0
    public static j u() {
        return v(com.google.firebase.g.p());
    }

    @o0
    public static j v(@o0 com.google.firebase.g gVar) {
        Preconditions.checkArgument(gVar != null, "Null is not a valid value of FirebaseApp.");
        return (j) gVar.l(k.class);
    }

    /* JADX WARN: Finally extract failed */
    private com.google.firebase.installations.local.d w() {
        com.google.firebase.installations.local.d dVarE;
        synchronized (f89448m) {
            try {
                d dVarA = d.a(this.f89459a.n(), "generatefid.lock");
                try {
                    dVarE = this.f89461c.e();
                    if (dVarA != null) {
                        dVarA.b();
                    }
                } catch (Throwable th) {
                    if (dVarA != null) {
                        dVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarE;
    }

    /* JADX WARN: Finally extract failed */
    private com.google.firebase.installations.local.d y() {
        com.google.firebase.installations.local.d dVarE;
        synchronized (f89448m) {
            try {
                d dVarA = d.a(this.f89459a.n(), "generatefid.lock");
                try {
                    dVarE = this.f89461c.e();
                    if (dVarE.j()) {
                        dVarE = this.f89461c.c(dVarE.t(C(dVarE)));
                    }
                    if (dVarA != null) {
                        dVarA.b();
                    }
                } catch (Throwable th) {
                    if (dVarA != null) {
                        dVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarE;
    }

    @Override // com.google.firebase.installations.k
    @o0
    public Task<Void> a() {
        return Tasks.call(this.f89466h, new Callable() { // from class: com.google.firebase.installations.h
            @Override // java.util.concurrent.Callable
            public final Object call() throws FirebaseInstallationsException {
                j.d(this.f89445a);
                return null;
            }
        });
    }

    @Override // com.google.firebase.installations.k
    @o0
    public Task<o> b(final boolean z10) {
        B();
        Task<o> taskJ = j();
        this.f89466h.execute(new Runnable() { // from class: com.google.firebase.installations.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f89446a.o(z10);
            }
        });
        return taskJ;
    }

    @Override // com.google.firebase.installations.k
    @o0
    public synchronized s6.b c(@o0 s6.a aVar) {
        this.f89469k.add(aVar);
        return new b(aVar);
    }

    @Override // com.google.firebase.installations.k
    @o0
    public Task<String> getId() {
        B();
        String strS = s();
        if (strS != null) {
            return Tasks.forResult(strS);
        }
        Task<String> taskK = k();
        this.f89466h.execute(new Runnable() { // from class: com.google.firebase.installations.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f89444a.o(false);
            }
        });
        return taskK;
    }

    @q0
    String q() {
        return this.f89459a.s().i();
    }

    @m1
    String r() {
        return this.f89459a.s().j();
    }

    @m1
    String x() {
        return this.f89459a.r();
    }

    @q0
    String z() {
        return this.f89459a.s().n();
    }

    @SuppressLint({"ThreadPoolCreation"})
    j(ExecutorService executorService, Executor executor, com.google.firebase.g gVar, com.google.firebase.installations.remote.c cVar, com.google.firebase.installations.local.c cVar2, t tVar, com.google.firebase.components.t<com.google.firebase.installations.local.b> tVar2, r rVar) {
        this.f89465g = new Object();
        this.f89469k = new HashSet();
        this.f89470l = new ArrayList();
        this.f89459a = gVar;
        this.f89460b = cVar;
        this.f89461c = cVar2;
        this.f89462d = tVar;
        this.f89463e = tVar2;
        this.f89464f = rVar;
        this.f89466h = executorService;
        this.f89467i = executor;
    }
}