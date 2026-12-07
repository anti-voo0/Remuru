package net.time4j.engine;

import androidx.camera.camera2.internal.q2;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Chronology.java */
/* JADX INFO: loaded from: classes7.dex */
public class x<T> implements u<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<b> f113506f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ReferenceQueue<x<?>> f113507g = new ReferenceQueue<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<T> f113508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u<T> f113509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<q<?>, a0<T, ?>> f113510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<s> f113511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<q<?>, e0<T>> f113512e;

    /* JADX INFO: compiled from: Chronology.java */
    public static class a<T extends r<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<T> f113513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f113514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final u<T> f113515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Map<q<?>, a0<T, ?>> f113516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final List<s> f113517e;

        a(Class<T> cls, u<T> uVar) {
            if (uVar == null) {
                throw new NullPointerException("Missing chronological merger.");
            }
            this.f113513a = cls;
            this.f113514b = cls.getName().startsWith("net.time4j.");
            this.f113515c = uVar;
            this.f113516d = new HashMap();
            this.f113517e = new ArrayList();
        }

        private void d(q<?> qVar) {
            if (this.f113514b) {
                return;
            }
            if (qVar == null) {
                throw new NullPointerException("Static initialization problem: Check if given element statically refer to any chronology causing premature class loading.");
            }
            String strName = qVar.name();
            for (q<?> qVar2 : this.f113516d.keySet()) {
                if (qVar2.equals(qVar) || qVar2.name().equals(strName)) {
                    throw new IllegalArgumentException(q2.a("Element duplicate found: ", strName));
                }
            }
        }

        public static <T extends r<T>> a<T> e(Class<T> cls, u<T> uVar) {
            if (m0.class.isAssignableFrom(cls)) {
                throw new UnsupportedOperationException("This builder cannot construct a chronology with a time axis, use TimeAxis.Builder instead.");
            }
            return new a<>(cls, uVar);
        }

        public <V> a<T> a(q<V> qVar, a0<T, V> a0Var) {
            d(qVar);
            this.f113516d.put(qVar, a0Var);
            return this;
        }

        public a<T> b(s sVar) {
            if (sVar == null) {
                throw new NullPointerException("Missing chronological extension.");
            }
            if (!this.f113517e.contains(sVar)) {
                this.f113517e.add(sVar);
            }
            return this;
        }

        public x<T> c() {
            x<T> xVar = new x<>(this.f113513a, this.f113515c, this.f113516d, this.f113517e);
            x.a0(xVar);
            return xVar;
        }
    }

    /* JADX INFO: compiled from: Chronology.java */
    private static class b extends WeakReference<x<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f113518a;

        b(x<?> xVar, ReferenceQueue<x<?>> referenceQueue) {
            super(xVar, referenceQueue);
            this.f113518a = ((x) xVar).f113508a.getName();
        }
    }

    x(Class<T> cls) {
        if (cls == null) {
            throw new NullPointerException("Missing chronological type.");
        }
        this.f113508a = cls;
        this.f113509b = null;
        Map<q<?>, e0<T>> map = Collections.EMPTY_MAP;
        this.f113510c = map;
        this.f113511d = Collections.EMPTY_LIST;
        this.f113512e = map;
    }

    private a0<T, ?> H(q<?> qVar, boolean z10) {
        if (!(qVar instanceof e) || !r.class.isAssignableFrom(D())) {
            return null;
        }
        e eVar = (e) e.class.cast(qVar);
        String strD = z10 ? eVar.D(this) : null;
        if (strD == null) {
            return eVar.y(this);
        }
        throw new RuleNotFoundException(strD);
    }

    public static <T> x<T> W(Class<T> cls) {
        x<T> xVar;
        try {
            Class.forName(cls.getName(), true, cls.getClassLoader());
            Iterator<b> it = f113506f.iterator();
            boolean z10 = false;
            while (true) {
                if (!it.hasNext()) {
                    xVar = null;
                    break;
                }
                xVar = (x) it.next().get();
                if (xVar == null) {
                    z10 = true;
                } else if (xVar.D() == cls) {
                    break;
                }
            }
            if (z10) {
                Z();
            }
            return xVar;
        } catch (ClassNotFoundException e10) {
            throw new IllegalStateException(e10);
        }
    }

    private static void Z() {
        while (true) {
            b bVar = (b) f113507g.poll();
            if (bVar == null) {
                return;
            }
            Iterator<b> it = f113506f.iterator();
            while (true) {
                if (it.hasNext()) {
                    b next = it.next();
                    if (next.f113518a.equals(bVar.f113518a)) {
                        f113506f.remove(next);
                        break;
                    }
                }
            }
        }
    }

    static void a0(x<?> xVar) {
        f113506f.add(new b(xVar, f113507g));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T v(Object obj) {
        return obj;
    }

    public l<T> A(String str) {
        throw new ChronoException(q2.a("Calendar variant is not available: ", str));
    }

    public final l<T> C(q0 q0Var) {
        return A(q0Var.t());
    }

    public Class<T> D() {
        return this.f113508a;
    }

    public List<s> K() {
        return this.f113511d;
    }

    e0<T> L(q<Integer> qVar) {
        return this.f113512e.get(qVar);
    }

    public Set<q<?>> N() {
        return this.f113510c.keySet();
    }

    <V> a0<T, V> P(q<V> qVar) {
        if (qVar == null) {
            throw new NullPointerException("Missing chronological element.");
        }
        a0<T, ?> a0Var = this.f113510c.get(qVar);
        if (a0Var != null) {
            return a0Var;
        }
        a0<T, ?> a0VarH = H(qVar, true);
        if (a0VarH != null) {
            return a0VarH;
        }
        throw new RuleNotFoundException((x<?>) this, (q<?>) qVar);
    }

    public boolean Q() {
        return this instanceof k;
    }

    public boolean R(q<?> qVar) {
        return qVar != null && this.f113510c.containsKey(qVar);
    }

    public boolean V(q<?> qVar) {
        if (qVar == null) {
            return false;
        }
        return R(qVar) || H(qVar, false) != null;
    }

    @Override // net.time4j.engine.u
    public x<?> a() {
        return this.f113509b.a();
    }

    @Override // net.time4j.engine.u
    public T d(r<?> rVar, d dVar, boolean z10, boolean z11) {
        return this.f113509b.d(rVar, dVar, z10, z11);
    }

    @Override // net.time4j.engine.u
    public int g() {
        return this.f113509b.g();
    }

    @Override // net.time4j.engine.u
    public p h(T t10, d dVar) {
        return this.f113509b.h(t10, dVar);
    }

    @Override // net.time4j.engine.u
    public T k(net.time4j.base.e<?> eVar, d dVar) {
        if (dVar != null) {
            return this.f113509b.k(eVar, dVar);
        }
        throw new NullPointerException("Missing attributes.");
    }

    @Override // net.time4j.engine.u
    public g0 p() {
        return this.f113509b.p();
    }

    @Override // net.time4j.engine.u
    public String r(z zVar, Locale locale) {
        return this.f113509b.r(zVar, locale);
    }

    public l<T> y() {
        throw new ChronoException("Calendar system is not available.");
    }

    x(Class<T> cls, u<T> uVar, Map<q<?>, a0<T, ?>> map, List<s> list) {
        if (cls == null) {
            throw new NullPointerException("Missing chronological type.");
        }
        if (uVar != null) {
            this.f113508a = cls;
            this.f113509b = uVar;
            Map<q<?>, a0<T, ?>> mapUnmodifiableMap = Collections.unmodifiableMap(map);
            this.f113510c = mapUnmodifiableMap;
            this.f113511d = Collections.unmodifiableList(list);
            HashMap map2 = new HashMap();
            for (q<?> qVar : mapUnmodifiableMap.keySet()) {
                if (qVar.getType() == Integer.class) {
                    a0<T, ?> a0Var = this.f113510c.get(qVar);
                    if (a0Var instanceof e0) {
                        map2.put(qVar, (e0) a0Var);
                    }
                }
            }
            this.f113512e = Collections.unmodifiableMap(map2);
            return;
        }
        throw new NullPointerException("Missing chronological merger.");
    }
}