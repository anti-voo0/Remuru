package com.google.firebase;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Trace;
import android.text.TextUtils;
import androidx.annotation.b0;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.animation.core.a2;
import androidx.core.os.t0;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.o;
import com.google.firebase.components.t;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.n0;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FirebaseApp.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f89386k = "FirebaseApp";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    public static final String f89387l = "[DEFAULT]";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f89388m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @b0("LOCK")
    static final Map<String, g> f89389n = new androidx.collection.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f89390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f89392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.components.o f89393d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t<w6.a> f89396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r6.b<com.google.firebase.heartbeatinfo.g> f89397h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f89394e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f89395f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<a> f89398i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<h> f89399j = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: FirebaseApp.java */
    @KeepForSdk
    public interface a {
        @KeepForSdk
        void onBackgroundStateChanged(boolean z10);
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(14)
    private static class b implements BackgroundDetector.BackgroundStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicReference<b> f89400a = new AtomicReference<>();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f89400a.get() == null) {
                    b bVar = new b();
                    if (a2.a(f89400a, null, bVar)) {
                        BackgroundDetector.initialize(application);
                        BackgroundDetector.getInstance().addListener(bVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z10) {
            synchronized (g.f89388m) {
                try {
                    ArrayList arrayList = new ArrayList(g.f89389n.values());
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        g gVar = (g) obj;
                        if (gVar.f89394e.get()) {
                            gVar.D(z10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(24)
    private static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static AtomicReference<c> f89401b = new AtomicReference<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f89402a;

        public c(Context context) {
            this.f89402a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f89401b.get() == null) {
                c cVar = new c(context);
                if (a2.a(f89401b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f89402a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (g.f89388m) {
                try {
                    Iterator<g> it = g.f89389n.values().iterator();
                    while (it.hasNext()) {
                        it.next().v();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected g(final Context context, String str, p pVar) {
        this.f89390a = (Context) Preconditions.checkNotNull(context);
        this.f89391b = Preconditions.checkNotEmpty(str);
        this.f89392c = (p) Preconditions.checkNotNull(pVar);
        r rVarB = FirebaseInitProvider.b();
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        List<r6.b<ComponentRegistrar>> listC = com.google.firebase.components.f.d(context, ComponentDiscoveryService.class).c();
        Trace.endSection();
        Trace.beginSection("Runtime");
        o.b bVarO = com.google.firebase.components.o.o(n0.INSTANCE);
        bVarO.d(listC);
        bVarO.c(new FirebaseCommonRegistrar());
        bVarO.c(new ExecutorsRegistrar());
        bVarO.b(com.google.firebase.components.c.y(context, Context.class, new Class[0]));
        bVarO.b(com.google.firebase.components.c.y(this, g.class, new Class[0]));
        bVarO.b(com.google.firebase.components.c.y(pVar, p.class, new Class[0]));
        bVarO.f(new d7.b());
        if (t0.a(context) && FirebaseInitProvider.c()) {
            bVarO.b(com.google.firebase.components.c.y(rVarB, r.class, new Class[0]));
        }
        com.google.firebase.components.o oVarE = bVarO.e();
        this.f89393d = oVarE;
        Trace.endSection();
        this.f89396g = new t<>(new r6.b() { // from class: com.google.firebase.e
            @Override // r6.b
            public final Object get() {
                return g.b(this.f89332a, context);
            }
        });
        this.f89397h = oVarE.d(com.google.firebase.heartbeatinfo.g.class);
        g(new a() { // from class: com.google.firebase.f
            @Override // com.google.firebase.g.a
            public final void onBackgroundStateChanged(boolean z10) {
                g.a(this.f89385a, z10);
            }
        });
        Trace.endSection();
    }

    private static String C(@o0 String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(boolean z10) {
        Iterator<a> it = this.f89398i.iterator();
        while (it.hasNext()) {
            it.next().onBackgroundStateChanged(z10);
        }
    }

    private void E() {
        Iterator<h> it = this.f89399j.iterator();
        while (it.hasNext()) {
            it.next().a(this.f89391b, this.f89392c);
        }
    }

    public static /* synthetic */ void a(g gVar, boolean z10) {
        if (z10) {
            gVar.getClass();
        } else {
            gVar.f89397h.get().h();
        }
    }

    public static /* synthetic */ w6.a b(g gVar, Context context) {
        return new w6.a(context, gVar.t(), (o6.c) gVar.f89393d.get(o6.c.class));
    }

    private void i() {
        Preconditions.checkState(!this.f89395f.get(), "FirebaseApp was deleted");
    }

    @m1
    public static void j() {
        synchronized (f89388m) {
            f89389n.clear();
        }
    }

    private static List<String> m() {
        ArrayList arrayList = new ArrayList();
        synchronized (f89388m) {
            try {
                Iterator<g> it = f89389n.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().r());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    @o0
    public static List<g> o(@o0 Context context) {
        ArrayList arrayList;
        synchronized (f89388m) {
            arrayList = new ArrayList(f89389n.values());
        }
        return arrayList;
    }

    @o0
    public static g p() {
        g gVar;
        synchronized (f89388m) {
            try {
                gVar = f89389n.get("[DEFAULT]");
                if (gVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                gVar.f89397h.get().h();
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    @o0
    public static g q(@o0 String str) {
        g gVar;
        String str2;
        synchronized (f89388m) {
            try {
                gVar = f89389n.get(str.trim());
                if (gVar == null) {
                    List<String> listM = m();
                    if (((ArrayList) listM).isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", listM);
                    }
                    throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
                }
                gVar.f89397h.get().h();
            } finally {
            }
        }
        return gVar;
    }

    @KeepForSdk
    public static String u(String str, p pVar) {
        return Base64Utils.encodeUrlSafeNoPadding(str.getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(pVar.j().getBytes(Charset.defaultCharset()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (!t0.a(this.f89390a)) {
            r();
            c.b(this.f89390a);
        } else {
            r();
            this.f89393d.t(B());
            this.f89397h.get().h();
        }
    }

    @q0
    public static g x(@o0 Context context) {
        synchronized (f89388m) {
            try {
                if (f89389n.containsKey("[DEFAULT]")) {
                    return p();
                }
                p pVarH = p.h(context);
                if (pVarH == null) {
                    return null;
                }
                return z(context, pVarH, "[DEFAULT]");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @o0
    public static g y(@o0 Context context, @o0 p pVar) {
        return z(context, pVar, "[DEFAULT]");
    }

    @o0
    public static g z(@o0 Context context, @o0 p pVar, @o0 String str) {
        g gVar;
        b.b(context);
        String strTrim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f89388m) {
            Map<String, g> map = f89389n;
            Preconditions.checkState(!map.containsKey(strTrim), "FirebaseApp name " + strTrim + " already exists!");
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            gVar = new g(context, strTrim, pVar);
            map.put(strTrim, gVar);
        }
        gVar.v();
        return gVar;
    }

    @KeepForSdk
    public boolean A() {
        i();
        return this.f89396g.get().b();
    }

    @KeepForSdk
    @m1
    public boolean B() {
        return "[DEFAULT]".equals(r());
    }

    @KeepForSdk
    public void F(a aVar) {
        i();
        this.f89398i.remove(aVar);
    }

    @KeepForSdk
    public void G(@o0 h hVar) {
        i();
        Preconditions.checkNotNull(hVar);
        this.f89399j.remove(hVar);
    }

    public void H(boolean z10) {
        i();
        if (this.f89394e.compareAndSet(!z10, z10)) {
            boolean zIsInBackground = BackgroundDetector.getInstance().isInBackground();
            if (z10 && zIsInBackground) {
                D(true);
            } else {
                if (z10 || !zIsInBackground) {
                    return;
                }
                D(false);
            }
        }
    }

    @KeepForSdk
    public void I(Boolean bool) {
        i();
        this.f89396g.get().e(bool);
    }

    @KeepForSdk
    @Deprecated
    public void J(boolean z10) {
        I(Boolean.valueOf(z10));
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f89391b.equals(((g) obj).r());
        }
        return false;
    }

    @KeepForSdk
    public void g(a aVar) {
        i();
        if (this.f89394e.get() && BackgroundDetector.getInstance().isInBackground()) {
            aVar.onBackgroundStateChanged(true);
        }
        this.f89398i.add(aVar);
    }

    @KeepForSdk
    public void h(@o0 h hVar) {
        i();
        Preconditions.checkNotNull(hVar);
        this.f89399j.add(hVar);
    }

    public int hashCode() {
        return this.f89391b.hashCode();
    }

    public void k() {
        if (this.f89395f.compareAndSet(false, true)) {
            synchronized (f89388m) {
                f89389n.remove(this.f89391b);
            }
            E();
        }
    }

    @KeepForSdk
    public <T> T l(Class<T> cls) {
        i();
        return (T) this.f89393d.get(cls);
    }

    @o0
    public Context n() {
        i();
        return this.f89390a;
    }

    @o0
    public String r() {
        i();
        return this.f89391b;
    }

    @o0
    public p s() {
        i();
        return this.f89392c;
    }

    @KeepForSdk
    public String t() {
        return Base64Utils.encodeUrlSafeNoPadding(r().getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(s().j().getBytes(Charset.defaultCharset()));
    }

    public String toString() {
        return Objects.toStringHelper(this).add("name", this.f89391b).add("options", this.f89392c).toString();
    }

    @c1({c1.a.TESTS})
    @m1
    void w() {
        this.f89393d.s();
    }
}