package org.greenrobot.eventbus;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static volatile c f116423t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, CopyOnWriteArrayList<p>> f116426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Object, List<Class<?>>> f116427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, Object> f116428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<d> f116429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f116430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f116431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final org.greenrobot.eventbus.b f116432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final org.greenrobot.eventbus.a f116433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o f116434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ExecutorService f116435j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f116436k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f116437l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f116438m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f116439n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f116440o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f116441p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f116442q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f116443r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static String f116422s = "EventBus";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final org.greenrobot.eventbus.d f116424u = new org.greenrobot.eventbus.d();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Map<Class<?>, List<Class<?>>> f116425v = new HashMap();

    /* JADX INFO: compiled from: EventBus.java */
    class a extends ThreadLocal<d> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d initialValue() {
            return new d();
        }
    }

    /* JADX INFO: compiled from: EventBus.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f116445a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f116445a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f116445a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f116445a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f116445a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f116445a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eventbus.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventBus.java */
    interface InterfaceC1275c {
        void a(List<m> list);
    }

    /* JADX INFO: compiled from: EventBus.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Object> f116446a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f116447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f116448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        p f116449d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f116450e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f116451f;

        d() {
        }
    }

    public c() {
        this(f116424u);
    }

    private void B(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList = this.f116426a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i10 = 0;
            while (i10 < size) {
                p pVar = copyOnWriteArrayList.get(i10);
                if (pVar.f116515a == obj) {
                    pVar.f116517c = false;
                    copyOnWriteArrayList.remove(i10);
                    i10--;
                    size--;
                }
                i10++;
            }
        }
    }

    static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static org.greenrobot.eventbus.d b() {
        return new org.greenrobot.eventbus.d();
    }

    private void d(p pVar, Object obj) {
        if (obj != null) {
            u(pVar, obj, n());
        }
    }

    public static void e() {
        o.a();
        f116425v.clear();
    }

    public static c f() {
        c cVar;
        c cVar2 = f116423t;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (c.class) {
            try {
                cVar = f116423t;
                if (cVar == null) {
                    cVar = new c();
                    f116423t = cVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    private void j(p pVar, Object obj, Throwable th) {
        if (!(obj instanceof m)) {
            if (this.f116436k) {
                throw new EventBusException("Invoking subscriber failed", th);
            }
            if (this.f116437l) {
                this.f116443r.b(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + pVar.f116515a.getClass(), th);
            }
            if (this.f116439n) {
                q(new m(this, th, obj, pVar.f116515a));
                return;
            }
            return;
        }
        if (this.f116437l) {
            f fVar = this.f116443r;
            Level level = Level.SEVERE;
            fVar.b(level, "SubscriberExceptionEvent subscriber " + pVar.f116515a.getClass() + " threw an exception", th);
            m mVar = (m) obj;
            this.f116443r.b(level, "Initial event " + mVar.f116481c + " caused exception in " + mVar.f116482d, mVar.f116480b);
        }
    }

    private boolean n() {
        g gVar = this.f116430e;
        return gVar == null || gVar.a();
    }

    private static List<Class<?>> p(Class<?> cls) {
        List<Class<?>> list;
        Map<Class<?>, List<Class<?>>> map = f116425v;
        synchronized (map) {
            try {
                List<Class<?>> list2 = map.get(cls);
                list = list2;
                if (list2 == null) {
                    ArrayList arrayList = new ArrayList();
                    for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        a(arrayList, superclass.getInterfaces());
                    }
                    f116425v.put(cls, arrayList);
                    list = arrayList;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return list;
    }

    private void r(Object obj, d dVar) throws Error {
        boolean zS;
        Class<?> cls = obj.getClass();
        if (this.f116441p) {
            List<Class<?>> listP = p(cls);
            int size = listP.size();
            zS = false;
            for (int i10 = 0; i10 < size; i10++) {
                zS |= s(obj, dVar, listP.get(i10));
            }
        } else {
            zS = s(obj, dVar, cls);
        }
        if (zS) {
            return;
        }
        if (this.f116438m) {
            this.f116443r.a(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f116440o || cls == h.class || cls == m.class) {
            return;
        }
        q(new h(this, obj));
    }

    private boolean s(Object obj, d dVar, Class<?> cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f116426a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (p pVar : copyOnWriteArrayList) {
            dVar.f116450e = obj;
            dVar.f116449d = pVar;
            try {
                u(pVar, obj, dVar.f116448c);
                if (dVar.f116451f) {
                    return true;
                }
            } finally {
                dVar.f116450e = null;
                dVar.f116449d = null;
                dVar.f116451f = false;
            }
        }
        return true;
    }

    private void u(p pVar, Object obj, boolean z10) {
        int i10 = b.f116445a[pVar.f116516b.f116493b.ordinal()];
        if (i10 == 1) {
            m(pVar, obj);
            return;
        }
        if (i10 == 2) {
            if (z10) {
                m(pVar, obj);
                return;
            } else {
                this.f116431f.a(pVar, obj);
                return;
            }
        }
        if (i10 == 3) {
            k kVar = this.f116431f;
            if (kVar != null) {
                kVar.a(pVar, obj);
                return;
            } else {
                m(pVar, obj);
                return;
            }
        }
        if (i10 == 4) {
            if (z10) {
                this.f116432g.a(pVar, obj);
                return;
            } else {
                m(pVar, obj);
                return;
            }
        }
        if (i10 == 5) {
            this.f116433h.a(pVar, obj);
        } else {
            throw new IllegalStateException("Unknown thread mode: " + pVar.f116516b.f116493b);
        }
    }

    private void z(Object obj, n nVar) {
        Class<?> cls = nVar.f116494c;
        p pVar = new p(obj, nVar);
        CopyOnWriteArrayList<p> copyOnWriteArrayList = this.f116426a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f116426a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(pVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i10 = 0; i10 <= size; i10++) {
            if (i10 == size || nVar.f116495d > copyOnWriteArrayList.get(i10).f116516b.f116495d) {
                copyOnWriteArrayList.add(i10, pVar);
                break;
            }
        }
        List<Class<?>> arrayList = this.f116427b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f116427b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (nVar.f116496e) {
            if (!this.f116441p) {
                d(pVar, this.f116428c.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.f116428c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    d(pVar, entry.getValue());
                }
            }
        }
    }

    public synchronized void A(Object obj) {
        try {
            List<Class<?>> list = this.f116427b.get(obj);
            if (list != null) {
                Iterator<Class<?>> it = list.iterator();
                while (it.hasNext()) {
                    B(obj, it.next());
                }
                this.f116427b.remove(obj);
            } else {
                this.f116443r.a(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void c(Object obj) {
        d dVar = this.f116429d.get();
        if (!dVar.f116447b) {
            throw new EventBusException("This method may only be called from inside event handling methods on the posting thread");
        }
        if (obj == null) {
            throw new EventBusException("Event may not be null");
        }
        if (dVar.f116450e != obj) {
            throw new EventBusException("Only the currently handled event may be aborted");
        }
        if (dVar.f116449d.f116516b.f116493b != ThreadMode.POSTING) {
            throw new EventBusException(" event handlers may only abort the incoming event");
        }
        dVar.f116451f = true;
    }

    ExecutorService g() {
        return this.f116435j;
    }

    public f h() {
        return this.f116443r;
    }

    public <T> T i(Class<T> cls) {
        T tCast;
        synchronized (this.f116428c) {
            tCast = cls.cast(this.f116428c.get(cls));
        }
        return tCast;
    }

    public boolean k(Class<?> cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList;
        List<Class<?>> listP = p(cls);
        int size = listP.size();
        for (int i10 = 0; i10 < size; i10++) {
            Class<?> cls2 = listP.get(i10);
            synchronized (this) {
                copyOnWriteArrayList = this.f116426a.get(cls2);
            }
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    void l(i iVar) {
        Object obj = iVar.f116474a;
        p pVar = iVar.f116475b;
        i.b(iVar);
        if (pVar.f116517c) {
            m(pVar, obj);
        }
    }

    void m(p pVar, Object obj) {
        try {
            pVar.f116516b.f116492a.invoke(pVar.f116515a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            j(pVar, obj, e11.getCause());
        }
    }

    public synchronized boolean o(Object obj) {
        return this.f116427b.containsKey(obj);
    }

    public void q(Object obj) {
        d dVar = this.f116429d.get();
        List<Object> list = dVar.f116446a;
        list.add(obj);
        if (dVar.f116447b) {
            return;
        }
        dVar.f116448c = n();
        dVar.f116447b = true;
        if (dVar.f116451f) {
            throw new EventBusException("Internal error. Abort state was not reset");
        }
        while (true) {
            try {
                if (list.isEmpty()) {
                    return;
                } else {
                    r(list.remove(0), dVar);
                }
            } finally {
                dVar.f116447b = false;
                dVar.f116448c = false;
            }
        }
    }

    public void t(Object obj) {
        synchronized (this.f116428c) {
            this.f116428c.put(obj.getClass(), obj);
        }
        q(obj);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("EventBus[indexCount=");
        sb2.append(this.f116442q);
        sb2.append(", eventInheritance=");
        return androidx.appcompat.app.h.a(sb2, this.f116441p, "]");
    }

    public void v(Object obj) {
        if (od.b.c() && !od.b.a()) {
            throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
        }
        List<n> listB = this.f116434i.b(obj.getClass());
        synchronized (this) {
            try {
                Iterator<n> it = listB.iterator();
                while (it.hasNext()) {
                    z(obj, it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w() {
        synchronized (this.f116428c) {
            this.f116428c.clear();
        }
    }

    public <T> T x(Class<T> cls) {
        T tCast;
        synchronized (this.f116428c) {
            tCast = cls.cast(this.f116428c.remove(cls));
        }
        return tCast;
    }

    public boolean y(Object obj) {
        synchronized (this.f116428c) {
            try {
                Class<?> cls = obj.getClass();
                if (!obj.equals(this.f116428c.get(cls))) {
                    return false;
                }
                this.f116428c.remove(cls);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    c(org.greenrobot.eventbus.d dVar) {
        this.f116429d = new a();
        this.f116443r = dVar.e();
        this.f116426a = new HashMap();
        this.f116427b = new HashMap();
        this.f116428c = new ConcurrentHashMap();
        g gVarF = dVar.f();
        this.f116430e = gVarF;
        this.f116431f = gVarF != null ? gVarF.b(this) : null;
        this.f116432g = new org.greenrobot.eventbus.b(this);
        this.f116433h = new org.greenrobot.eventbus.a(this);
        List<org.greenrobot.eventbus.meta.d> list = dVar.f116463k;
        this.f116442q = list != null ? list.size() : 0;
        this.f116434i = new o(dVar.f116463k, dVar.f116460h, dVar.f116459g);
        this.f116437l = dVar.f116453a;
        this.f116438m = dVar.f116454b;
        this.f116439n = dVar.f116455c;
        this.f116440o = dVar.f116456d;
        this.f116436k = dVar.f116457e;
        this.f116441p = dVar.f116458f;
        this.f116435j = dVar.f116461i;
    }
}