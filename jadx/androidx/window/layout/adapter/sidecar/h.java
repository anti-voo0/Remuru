package androidx.window.layout.adapter.sidecar;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.window.core.q;
import androidx.window.layout.adapter.sidecar.a;
import androidx.window.layout.adapter.sidecar.h;
import androidx.window.layout.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SidecarWindowBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 *2\u00020\u0001:\u0003\u0019*\u001bB\u0013\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u0005R&\u0010'\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Landroidx/window/layout/adapter/sidecar/h;", "Lh4/a;", "Landroidx/window/layout/adapter/sidecar/a;", "windowExtension", "<init>", "(Landroidx/window/layout/adapter/sidecar/a;)V", "Landroid/app/Activity;", "activity", "", "n", "(Landroid/app/Activity;)Z", "", "j", "(Landroid/app/Activity;)V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "Landroidx/window/layout/v;", "callback", "f", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "e", "(Landroidx/core/util/e;)V", "b", "(Landroid/content/Context;)Landroidx/window/layout/v;", "a", "Landroidx/window/layout/adapter/sidecar/a;", "k", "()Landroidx/window/layout/adapter/sidecar/a;", "o", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/window/layout/adapter/sidecar/h$c;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "l", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "m", "()V", "windowLayoutChangeCallbacks", "", "Landroidx/window/layout/m;", "c", "()Ljava/util/List;", "supportedPostures", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSidecarWindowBackend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidecarWindowBackend.kt\nandroidx/window/layout/adapter/sidecar/SidecarWindowBackend\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,253:1\n295#2,2:254\n1755#2,3:257\n1755#2,3:260\n1#3:256\n*S KotlinDebug\n*F\n+ 1 SidecarWindowBackend.kt\nandroidx/window/layout/adapter/sidecar/SidecarWindowBackend\n*L\n89#1:254,2\n100#1:257,3\n144#1:260,3\n*E\n"})
public final class h implements h4.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f64767d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private static volatile h f64768e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    @b0("globalLock")
    @m1
    private androidx.window.layout.adapter.sidecar.a f64771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final CopyOnWriteArrayList<c> f64772b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private static final String f64770g = "WindowServer";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final a f64766c = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private static final ReentrantLock f64769f = new ReentrantLock();

    /* JADX INFO: compiled from: SidecarWindowBackend.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0003R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/window/layout/adapter/sidecar/h$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/layout/adapter/sidecar/h;", "a", "(Landroid/content/Context;)Landroidx/window/layout/adapter/sidecar/h;", "Landroidx/window/layout/adapter/sidecar/a;", "b", "(Landroid/content/Context;)Landroidx/window/layout/adapter/sidecar/a;", "Landroidx/window/core/q;", "sidecarVersion", "", "c", "(Landroidx/window/core/q;)Z", "", "d", "DEBUG", "Z", "globalInstance", "Landroidx/window/layout/adapter/sidecar/h;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Ljava/util/concurrent/locks/ReentrantLock;", "", "TAG", "Ljava/lang/String;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final h a(@l Context context) {
            Intrinsics.p(context, "context");
            if (h.f64768e == null) {
                ReentrantLock reentrantLock = h.f64769f;
                reentrantLock.lock();
                try {
                    if (h.f64768e == null) {
                        h.f64768e = new h(h.f64766c.b(context));
                    }
                    Unit unit = Unit.f107790a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            h hVar = h.f64768e;
            Intrinsics.m(hVar);
            return hVar;
        }

        @m
        public final androidx.window.layout.adapter.sidecar.a b(@l Context context) {
            Intrinsics.p(context, "context");
            try {
                if (c(SidecarCompat.f64748f.c())) {
                    SidecarCompat sidecarCompat = new SidecarCompat(context);
                    if (sidecarCompat.a()) {
                        return sidecarCompat;
                    }
                    return null;
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        @m1
        public final boolean c(@m q qVar) {
            if (qVar == null) {
                return false;
            }
            q.f64317f.getClass();
            return qVar.compareTo(q.d()) >= 0;
        }

        @m1
        public final void d() {
            h.f64768e = null;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SidecarWindowBackend.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0081\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/window/layout/adapter/sidecar/h$b;", "Landroidx/window/layout/adapter/sidecar/a$a;", "<init>", "(Landroidx/window/layout/adapter/sidecar/h;)V", "Landroid/app/Activity;", "activity", "Landroidx/window/layout/v;", "newLayout", "", "a", "(Landroid/app/Activity;Landroidx/window/layout/v;)V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @m1
    public final class b implements a.InterfaceC0636a {
        public b() {
        }

        @Override // androidx.window.layout.adapter.sidecar.a.InterfaceC0636a
        public void a(@l Activity activity, @l v newLayout) {
            Intrinsics.p(activity, "activity");
            Intrinsics.p(newLayout, "newLayout");
            Iterator<c> it = h.this.l().iterator();
            Intrinsics.o(it, "iterator(...)");
            while (it.hasNext()) {
                c next = it.next();
                if (Intrinsics.g(next.d(), activity)) {
                    next.b(newLayout);
                }
            }
        }
    }

    /* JADX INFO: compiled from: SidecarWindowBackend.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u000e¨\u0006\u001d"}, d2 = {"Landroidx/window/layout/adapter/sidecar/h$c;", "", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "Landroidx/window/layout/v;", "callback", "<init>", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "newLayoutInfo", "", "b", "(Landroidx/window/layout/v;)V", "a", "Landroid/app/Activity;", "d", "()Landroid/app/Activity;", "Ljava/util/concurrent/Executor;", "c", "Landroidx/core/util/e;", "e", "()Landroidx/core/util/e;", "Landroidx/window/layout/v;", "f", "()Landroidx/window/layout/v;", "g", "lastInfo", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final Activity f64774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final Executor f64775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        private final androidx.core.util.e<v> f64776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @m
        private v f64777d;

        public c(@l Activity activity, @l Executor executor, @l androidx.core.util.e<v> callback) {
            Intrinsics.p(activity, "activity");
            Intrinsics.p(executor, "executor");
            Intrinsics.p(callback, "callback");
            this.f64774a = activity;
            this.f64775b = executor;
            this.f64776c = callback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(c cVar, v vVar) {
            cVar.f64776c.accept(vVar);
        }

        public final void b(@l final v newLayoutInfo) {
            Intrinsics.p(newLayoutInfo, "newLayoutInfo");
            this.f64777d = newLayoutInfo;
            this.f64775b.execute(new Runnable() { // from class: androidx.window.layout.adapter.sidecar.i
                @Override // java.lang.Runnable
                public final void run() {
                    h.c.c(this.f64778a, newLayoutInfo);
                }
            });
        }

        @l
        public final Activity d() {
            return this.f64774a;
        }

        @l
        public final androidx.core.util.e<v> e() {
            return this.f64776c;
        }

        @m
        public final v f() {
            return this.f64777d;
        }

        public final void g(@m v vVar) {
            this.f64777d = vVar;
        }
    }

    @m1
    public h(@m androidx.window.layout.adapter.sidecar.a aVar) {
        this.f64771a = aVar;
        androidx.window.layout.adapter.sidecar.a aVar2 = this.f64771a;
        if (aVar2 != null) {
            aVar2.b(new b());
        }
    }

    @b0("globalLock")
    private final void j(Activity activity) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f64772b;
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.g(((c) it.next()).d(), activity)) {
                    return;
                }
            }
        }
        androidx.window.layout.adapter.sidecar.a aVar = this.f64771a;
        if (aVar != null) {
            aVar.d(activity);
        }
    }

    @m1
    public static /* synthetic */ void m() {
    }

    private final boolean n(Activity activity) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f64772b;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.g(((c) it.next()).d(), activity)) {
                return true;
            }
        }
        return false;
    }

    @Override // h4.a
    @l
    public v b(@l Context context) {
        Intrinsics.p(context, "context");
        throw new UnsupportedOperationException("Must be called from extensions.");
    }

    @Override // h4.a
    @l
    public List<androidx.window.layout.m> c() {
        throw new UnsupportedOperationException("Must be called from extensions.");
    }

    @Override // h4.a
    public void e(@l androidx.core.util.e<v> callback) {
        Intrinsics.p(callback, "callback");
        synchronized (f64769f) {
            try {
                if (this.f64771a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<c> it = this.f64772b.iterator();
                Intrinsics.o(it, "iterator(...)");
                while (it.hasNext()) {
                    c next = it.next();
                    if (next.e() == callback) {
                        arrayList.add(next);
                    }
                }
                this.f64772b.removeAll(arrayList);
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    j(((c) obj).d());
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h4.a
    public void f(@l Context context, @l Executor executor, @l androidx.core.util.e<v> callback) {
        Object next;
        Intrinsics.p(context, "context");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(callback, "callback");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            callback.accept(new v(EmptyList.f107855a));
            return;
        }
        ReentrantLock reentrantLock = f64769f;
        reentrantLock.lock();
        try {
            androidx.window.layout.adapter.sidecar.a aVar = this.f64771a;
            if (aVar == null) {
                callback.accept(new v(EmptyList.f107855a));
                return;
            }
            boolean zN = n(activity);
            c cVar = new c(activity, executor, callback);
            this.f64772b.add(cVar);
            if (zN) {
                Iterator<T> it = this.f64772b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (activity.equals(((c) next).d())) {
                            break;
                        }
                    }
                }
                c cVar2 = (c) next;
                v vVarF = cVar2 != null ? cVar2.f() : null;
                if (vVarF != null) {
                    cVar.b(vVarF);
                }
            } else {
                aVar.c(activity);
            }
            Unit unit = Unit.f107790a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @m
    public final androidx.window.layout.adapter.sidecar.a k() {
        return this.f64771a;
    }

    @l
    public final CopyOnWriteArrayList<c> l() {
        return this.f64772b;
    }

    public final void o(@m androidx.window.layout.adapter.sidecar.a aVar) {
        this.f64771a = aVar;
    }
}