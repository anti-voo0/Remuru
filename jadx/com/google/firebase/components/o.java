package com.google.firebase.components;

import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.compose.animation.core.a2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: classes5.dex */
public class o implements d, k6.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final r6.b<Set<Object>> f88254i = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<c<?>, r6.b<?>> f88255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<a0<?>, r6.b<?>> f88256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<a0<?>, u<?>> f88257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<r6.b<ComponentRegistrar>> f88258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<String> f88259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s f88260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference<Boolean> f88261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i f88262h;

    /* JADX INFO: compiled from: ComponentRuntime.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f88263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<r6.b<ComponentRegistrar>> f88264b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<c<?>> f88265c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i f88266d = i.f88246a;

        b(Executor executor) {
            this.f88263a = executor;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        @y5.a
        public b b(c<?> cVar) {
            this.f88265c.add(cVar);
            return this;
        }

        @y5.a
        public b c(ComponentRegistrar componentRegistrar) {
            this.f88264b.add(new j(componentRegistrar));
            return this;
        }

        @y5.a
        public b d(Collection<r6.b<ComponentRegistrar>> collection) {
            this.f88264b.addAll(collection);
            return this;
        }

        public o e() {
            return new o(this.f88263a, this.f88264b, this.f88265c, this.f88266d);
        }

        @y5.a
        public b f(i iVar) {
            this.f88266d = iVar;
            return this;
        }
    }

    public static /* synthetic */ Object k(o oVar, c cVar) {
        oVar.getClass();
        return cVar.k().a(new c0(cVar, oVar));
    }

    public static /* synthetic */ ComponentRegistrar m(ComponentRegistrar componentRegistrar) {
        return componentRegistrar;
    }

    public static b o(Executor executor) {
        return new b(executor);
    }

    private void p(List<c<?>> list) {
        int i10;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<r6.b<ComponentRegistrar>> it = this.f88258d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f88262h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException unused) {
                    it.remove();
                }
            }
            Iterator<c<?>> it2 = list.iterator();
            while (true) {
                i10 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                Object[] array = it2.next().m().toArray();
                int length = array.length;
                while (true) {
                    if (i10 < length) {
                        Object obj = array[i10];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f88259e.contains(obj.toString())) {
                                it2.remove();
                                break;
                            }
                            this.f88259e.add(obj.toString());
                        }
                        i10++;
                    }
                }
            }
            if (this.f88255a.isEmpty()) {
                p.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f88255a.keySet());
                arrayList2.addAll(list);
                p.a(arrayList2);
            }
            for (final c<?> cVar : list) {
                this.f88255a.put(cVar, new t(new r6.b() { // from class: com.google.firebase.components.l
                    @Override // r6.b
                    public final Object get() {
                        return o.k(this.f88248a, cVar);
                    }
                }));
            }
            arrayList.addAll(x(list));
            arrayList.addAll(y());
            w();
        }
        int size = arrayList.size();
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            ((Runnable) obj2).run();
        }
        v();
    }

    private void q(Map<c<?>, r6.b<?>> map, boolean z10) {
        for (Map.Entry<c<?>, r6.b<?>> entry : map.entrySet()) {
            c<?> key = entry.getKey();
            r6.b<?> value = entry.getValue();
            if (key.s() || (key.t() && z10)) {
                value.get();
            }
        }
        this.f88260f.f();
    }

    private static <T> List<T> u(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void v() {
        Boolean bool = this.f88261g.get();
        if (bool != null) {
            q(this.f88255a, bool.booleanValue());
        }
    }

    private void w() {
        for (c<?> cVar : this.f88255a.keySet()) {
            for (q qVar : cVar.j()) {
                if (qVar.h() && !this.f88257c.containsKey(qVar.d())) {
                    this.f88257c.put(qVar.d(), new u<>(Collections.EMPTY_SET));
                } else if (this.f88256b.containsKey(qVar.d())) {
                    continue;
                } else {
                    if (qVar.g()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", cVar, qVar.d()));
                    }
                    if (!qVar.h()) {
                        this.f88256b.put(qVar.d(), y.e());
                    }
                }
            }
        }
    }

    private List<Runnable> x(List<c<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (c<?> cVar : list) {
            if (cVar.v()) {
                final r6.b<?> bVar = this.f88255a.get(cVar);
                for (a0<?> a0Var : cVar.m()) {
                    if (this.f88256b.containsKey(a0Var)) {
                        final y yVar = (y) this.f88256b.get(a0Var);
                        arrayList.add(new Runnable() { // from class: com.google.firebase.components.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                yVar.i(bVar);
                            }
                        });
                    } else {
                        this.f88256b.put(a0Var, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> y() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<c<?>, r6.b<?>> entry : this.f88255a.entrySet()) {
            c<?> key = entry.getKey();
            if (!key.v()) {
                r6.b<?> value = entry.getValue();
                for (a0 a0Var : key.m()) {
                    if (!map.containsKey(a0Var)) {
                        map.put(a0Var, new HashSet());
                    }
                    ((Set) map.get(a0Var)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f88257c.containsKey(entry2.getKey())) {
                final u<?> uVar = this.f88257c.get(entry2.getKey());
                for (final r6.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: com.google.firebase.components.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            uVar.a(bVar);
                        }
                    });
                }
            } else {
                this.f88257c.put((a0) entry2.getKey(), u.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    private static Iterable<r6.b<ComponentRegistrar>> z(Iterable<ComponentRegistrar> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<ComponentRegistrar> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(new j(it.next()));
        }
        return arrayList;
    }

    @Override // k6.a
    public void a() {
        synchronized (this) {
            try {
                if (this.f88258d.isEmpty()) {
                    return;
                }
                p(new ArrayList());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.firebase.components.d
    public <T> r6.a<T> e(a0<T> a0Var) {
        r6.b<T> bVarF = f(a0Var);
        return bVarF == null ? y.e() : bVarF instanceof y ? (y) bVarF : y.h(bVarF);
    }

    @Override // com.google.firebase.components.d
    public synchronized <T> r6.b<T> f(a0<T> a0Var) {
        z.c(a0Var, "Null interface requested.");
        return (r6.b) this.f88256b.get(a0Var);
    }

    @Override // com.google.firebase.components.d
    public synchronized <T> r6.b<Set<T>> h(a0<T> a0Var) {
        u<?> uVar = this.f88257c.get(a0Var);
        if (uVar != null) {
            return uVar;
        }
        return (r6.b<Set<T>>) f88254i;
    }

    @m1
    Collection<c<?>> r() {
        return this.f88255a.keySet();
    }

    @c1({c1.a.TESTS})
    @m1
    public void s() {
        Iterator<r6.b<?>> it = this.f88255a.values().iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    public void t(boolean z10) {
        HashMap map;
        if (a2.a(this.f88261g, null, Boolean.valueOf(z10))) {
            synchronized (this) {
                map = new HashMap(this.f88255a);
            }
            q(map, z10);
        }
    }

    @Deprecated
    public o(Executor executor, Iterable<ComponentRegistrar> iterable, c<?>... cVarArr) {
        this(executor, z(iterable), Arrays.asList(cVarArr), i.f88246a);
    }

    private o(Executor executor, Iterable<r6.b<ComponentRegistrar>> iterable, Collection<c<?>> collection, i iVar) {
        this.f88255a = new HashMap();
        this.f88256b = new HashMap();
        this.f88257c = new HashMap();
        this.f88259e = new HashSet();
        this.f88261g = new AtomicReference<>();
        s sVar = new s(executor);
        this.f88260f = sVar;
        this.f88262h = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.y(sVar, s.class, o6.d.class, o6.c.class));
        arrayList.add(c.y(this, k6.a.class, new Class[0]));
        for (c<?> cVar : collection) {
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        this.f88258d = u(iterable);
        p(arrayList);
    }
}