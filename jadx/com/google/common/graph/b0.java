package com.google.common.graph;

import com.google.common.collect.k6;
import com.google.common.collect.mb;
import com.google.common.collect.o7;
import com.google.common.graph.b0;
import com.google.common.graph.f0;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: DirectedGraphConnections.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class b0<N, V> implements o0<N, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f83816e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<N, Object> f83817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.a
    private final List<f<N>> f83818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83820d;

    /* JADX INFO: compiled from: DirectedGraphConnections.java */
    class a extends AbstractSet<N> {

        /* JADX INFO: renamed from: com.google.common.graph.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DirectedGraphConnections.java */
        class C0887a extends com.google.common.collect.c<N> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83822c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Set f83823d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ a f83824e;

            C0887a(final a this$1, final Iterator val$nodeConnections, final Set val$seenNodes) {
                this.f83822c = val$nodeConnections;
                this.f83823d = val$seenNodes;
                this.f83824e = this$1;
            }

            @Override // com.google.common.collect.c
            @tb.a
            protected N a() {
                while (this.f83822c.hasNext()) {
                    f fVar = (f) this.f83822c.next();
                    if (this.f83823d.add(fVar.f83839a)) {
                        return fVar.f83839a;
                    }
                }
                b();
                return null;
            }
        }

        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public mb<N> iterator() {
            return new C0887a(this, b0.this.f83818b.iterator(), new HashSet());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object obj) {
            return b0.this.f83817a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return b0.this.f83817a.size();
        }
    }

    /* JADX INFO: compiled from: DirectedGraphConnections.java */
    class b extends AbstractSet<N> {

        /* JADX INFO: compiled from: DirectedGraphConnections.java */
        class a extends com.google.common.collect.c<N> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83826c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ b f83827d;

            a(final b this$1, final Iterator val$entries) {
                this.f83826c = val$entries;
                this.f83827d = this$1;
            }

            @Override // com.google.common.collect.c
            @tb.a
            protected N a() {
                while (this.f83826c.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f83826c.next();
                    if (b0.s(entry.getValue())) {
                        return (N) entry.getKey();
                    }
                }
                b();
                return null;
            }
        }

        /* JADX INFO: renamed from: com.google.common.graph.b0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DirectedGraphConnections.java */
        class C0888b extends com.google.common.collect.c<N> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83828c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ b f83829d;

            C0888b(final b this$1, final Iterator val$nodeConnections) {
                this.f83828c = val$nodeConnections;
                this.f83829d = this$1;
            }

            @Override // com.google.common.collect.c
            @tb.a
            protected N a() {
                while (this.f83828c.hasNext()) {
                    f fVar = (f) this.f83828c.next();
                    if (fVar instanceof f.a) {
                        return fVar.f83839a;
                    }
                }
                b();
                return null;
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public mb<N> iterator() {
            return b0.this.f83818b == null ? new a(this, b0.this.f83817a.entrySet().iterator()) : new C0888b(this, b0.this.f83818b.iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object obj) {
            return b0.s(b0.this.f83817a.get(obj));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return b0.this.f83819c;
        }
    }

    /* JADX INFO: compiled from: DirectedGraphConnections.java */
    class c extends AbstractSet<N> {

        /* JADX INFO: compiled from: DirectedGraphConnections.java */
        class a extends com.google.common.collect.c<N> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83831c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ c f83832d;

            a(final c this$1, final Iterator val$entries) {
                this.f83831c = val$entries;
                this.f83832d = this$1;
            }

            @Override // com.google.common.collect.c
            @tb.a
            protected N a() {
                while (this.f83831c.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f83831c.next();
                    if (b0.t(entry.getValue())) {
                        return (N) entry.getKey();
                    }
                }
                b();
                return null;
            }
        }

        /* JADX INFO: compiled from: DirectedGraphConnections.java */
        class b extends com.google.common.collect.c<N> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83833c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ c f83834d;

            b(final c this$1, final Iterator val$nodeConnections) {
                this.f83833c = val$nodeConnections;
                this.f83834d = this$1;
            }

            @Override // com.google.common.collect.c
            @tb.a
            protected N a() {
                while (this.f83833c.hasNext()) {
                    f fVar = (f) this.f83833c.next();
                    if (fVar instanceof f.b) {
                        return fVar.f83839a;
                    }
                }
                b();
                return null;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public mb<N> iterator() {
            return b0.this.f83818b == null ? new a(this, b0.this.f83817a.entrySet().iterator()) : new b(this, b0.this.f83818b.iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object obj) {
            return b0.t(b0.this.f83817a.get(obj));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return b0.this.f83820d;
        }
    }

    /* JADX INFO: compiled from: DirectedGraphConnections.java */
    class d extends com.google.common.collect.c<h0<N>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f83835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f83836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b0 f83837e;

        d(final b0 this$0, final Iterator val$resultWithDoubleSelfLoop, final AtomicBoolean val$alreadySeenSelfLoop) {
            this.f83835c = val$resultWithDoubleSelfLoop;
            this.f83836d = val$alreadySeenSelfLoop;
            this.f83837e = this$0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.c
        @tb.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public h0<N> a() {
            while (this.f83835c.hasNext()) {
                h0<N> h0Var = (h0) this.f83835c.next();
                if (!h0Var.f().equals(h0Var.i()) || !this.f83836d.getAndSet(true)) {
                    return h0Var;
                }
            }
            b();
            return null;
        }
    }

    /* JADX INFO: compiled from: DirectedGraphConnections.java */
    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f83838a;

        static {
            int[] iArr = new int[f0.a.values().length];
            f83838a = iArr;
            try {
                iArr[f0.a.UNORDERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f83838a[f0.a.STABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DirectedGraphConnections.java */
    static abstract class f<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final N f83839a;

        /* JADX INFO: compiled from: DirectedGraphConnections.java */
        static final class a<N> extends f<N> {
            a(N node) {
                super(node);
            }

            public boolean equals(@tb.a Object that) {
                if (that instanceof a) {
                    return this.f83839a.equals(((a) that).f83839a);
                }
                return false;
            }

            public int hashCode() {
                return this.f83839a.hashCode() + a.class.hashCode();
            }
        }

        /* JADX INFO: compiled from: DirectedGraphConnections.java */
        static final class b<N> extends f<N> {
            b(N node) {
                super(node);
            }

            public boolean equals(@tb.a Object that) {
                if (that instanceof b) {
                    return this.f83839a.equals(((b) that).f83839a);
                }
                return false;
            }

            public int hashCode() {
                return this.f83839a.hashCode() + b.class.hashCode();
            }
        }

        f(N node) {
            node.getClass();
            this.f83839a = node;
        }
    }

    /* JADX INFO: compiled from: DirectedGraphConnections.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f83840a;

        g(Object successorValue) {
            this.f83840a = successorValue;
        }
    }

    private b0(Map<N, Object> adjacentNodeValues, @tb.a List<f<N>> orderedNodeConnections, int predecessorCount, int successorCount) {
        adjacentNodeValues.getClass();
        this.f83817a = adjacentNodeValues;
        this.f83818b = orderedNodeConnections;
        q0.d(predecessorCount);
        this.f83819c = predecessorCount;
        q0.d(successorCount);
        this.f83820d = successorCount;
        com.google.common.base.j0.g0(predecessorCount <= adjacentNodeValues.size() && successorCount <= adjacentNodeValues.size());
    }

    public static /* synthetic */ h0 k(Object obj, f fVar) {
        return fVar instanceof f.b ? h0.m(obj, fVar.f83839a) : h0.m(fVar.f83839a, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean s(@tb.a Object value) {
        return value == f83816e || (value instanceof g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(@tb.a Object value) {
        return (value == f83816e || value == null) ? false : true;
    }

    static <N, V> b0<N, V> u(f0<N> incidentEdgeOrder) {
        ArrayList arrayList;
        int i10 = e.f83838a[incidentEdgeOrder.h().ordinal()];
        if (i10 == 1) {
            arrayList = null;
        } else {
            if (i10 != 2) {
                throw new AssertionError(incidentEdgeOrder.h());
            }
            arrayList = new ArrayList();
        }
        return new b0<>(new HashMap(4, 1.0f), arrayList, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <N, V> b0<N, V> v(N thisNode, Iterable<h0<N>> incidentEdges, com.google.common.base.t<N, V> successorNodeToValueFn) {
        thisNode.getClass();
        successorNodeToValueFn.getClass();
        HashMap map = new HashMap();
        k6.a aVarS = k6.s();
        int i10 = 0;
        int i11 = 0;
        for (h0<N> h0Var : incidentEdges) {
            if (h0Var.f().equals(thisNode) && h0Var.i().equals(thisNode)) {
                map.put(thisNode, new g(successorNodeToValueFn.apply(thisNode)));
                aVarS.j(new f.a(thisNode));
                aVarS.j(new f.b(thisNode));
                i10++;
            } else if (h0Var.i().equals(thisNode)) {
                N nF = h0Var.f();
                Object objPut = map.put(nF, f83816e);
                if (objPut != null) {
                    map.put(nF, new g(objPut));
                }
                aVarS.j(new f.a(nF));
                i10++;
            } else {
                com.google.common.base.j0.d(h0Var.f().equals(thisNode));
                N nI = h0Var.i();
                Object objApply = successorNodeToValueFn.apply(nI);
                Object objPut2 = map.put(nI, objApply);
                if (objPut2 != null) {
                    com.google.common.base.j0.d(objPut2 == f83816e);
                    map.put(nI, new g(objApply));
                }
                aVarS.j(new f.b(nI));
            }
            i11++;
        }
        return new b0<>(map, aVarS.l(), i10, i11);
    }

    @Override // com.google.common.graph.o0
    public Set<N> a() {
        return this.f83818b == null ? Collections.unmodifiableSet(this.f83817a.keySet()) : new a();
    }

    @Override // com.google.common.graph.o0
    public Set<N> b() {
        return new c();
    }

    @Override // com.google.common.graph.o0
    public Set<N> c() {
        return new b();
    }

    @Override // com.google.common.graph.o0
    public void d(N node, V unused) {
        Map<N, Object> map = this.f83817a;
        Object obj = f83816e;
        Object objPut = map.put(node, obj);
        if (objPut != null) {
            if (objPut instanceof g) {
                this.f83817a.put(node, objPut);
                return;
            } else if (objPut == obj) {
                return;
            } else {
                this.f83817a.put(node, new g(objPut));
            }
        }
        int i10 = this.f83819c + 1;
        this.f83819c = i10;
        q0.f(i10);
        List<f<N>> list = this.f83818b;
        if (list != null) {
            list.add(new f.a(node));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.o0
    @tb.a
    public V e(N n10) {
        n10.getClass();
        V v10 = (V) this.f83817a.get(n10);
        if (v10 == f83816e) {
            return null;
        }
        return v10 instanceof g ? (V) ((g) v10).f83840a : v10;
    }

    @Override // com.google.common.graph.o0
    @tb.a
    public V f(Object obj) {
        Object obj2;
        obj.getClass();
        Object obj3 = (V) this.f83817a.get(obj);
        if (obj3 == null || obj3 == (obj2 = f83816e)) {
            obj3 = (V) null;
        } else if (obj3 instanceof g) {
            this.f83817a.put(obj, obj2);
            obj3 = (V) ((g) obj3).f83840a;
        } else {
            this.f83817a.remove(obj);
        }
        if (obj3 != null) {
            int i10 = this.f83820d - 1;
            this.f83820d = i10;
            q0.d(i10);
            List<f<N>> list = this.f83818b;
            if (list != null) {
                list.remove(new f.b(obj));
            }
        }
        if (obj3 == null) {
            return null;
        }
        return (V) obj3;
    }

    @Override // com.google.common.graph.o0
    public void g(N node) {
        node.getClass();
        Object obj = this.f83817a.get(node);
        if (obj == f83816e) {
            this.f83817a.remove(node);
        } else if (!(obj instanceof g)) {
            return;
        } else {
            this.f83817a.put(node, ((g) obj).f83840a);
        }
        int i10 = this.f83819c - 1;
        this.f83819c = i10;
        q0.d(i10);
        List<f<N>> list = this.f83818b;
        if (list != null) {
            list.remove(new f.a(node));
        }
    }

    @Override // com.google.common.graph.o0
    public Iterator<h0<N>> h(final N thisNode) {
        thisNode.getClass();
        List<f<N>> list = this.f83818b;
        return new d(this, list == null ? o7.i(o7.b0(new b().iterator(), new com.google.common.base.t() { // from class: com.google.common.graph.y
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return h0.m(obj, thisNode);
            }
        }), o7.b0(new c().iterator(), new com.google.common.base.t() { // from class: com.google.common.graph.z
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return h0.m(thisNode, obj);
            }
        })) : o7.b0(list.iterator(), new com.google.common.base.t() { // from class: com.google.common.graph.a0
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return b0.k(thisNode, (b0.f) obj);
            }
        }), new AtomicBoolean(false));
    }

    @Override // com.google.common.graph.o0
    @tb.a
    public V i(N n10, V v10) {
        Object obj = (V) this.f83817a.put(n10, v10);
        if (obj == null) {
            obj = (V) null;
        } else if (obj instanceof g) {
            this.f83817a.put(n10, new g(v10));
            obj = (V) ((g) obj).f83840a;
        } else if (obj == f83816e) {
            this.f83817a.put(n10, new g(v10));
            obj = (V) null;
        }
        if (obj == null) {
            int i10 = this.f83820d + 1;
            this.f83820d = i10;
            q0.f(i10);
            List<f<N>> list = this.f83818b;
            if (list != null) {
                list.add(new f.b(n10));
            }
        }
        if (obj == null) {
            return null;
        }
        return (V) obj;
    }
}