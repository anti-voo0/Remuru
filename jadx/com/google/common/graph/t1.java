package com.google.common.graph;

import com.google.common.collect.mb;
import com.google.common.collect.y6;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Traverser.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
@com.google.common.annotations.a
@y5.f("Call forGraph or forTree, passing a lambda or a Graph with the desired edges (built with GraphBuilder)")
public abstract class t1<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s1<N> f83952a;

    /* JADX INFO: compiled from: Traverser.java */
    class a extends t1<N> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f83953b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(s1 successorFunction, final s1 val$graph) {
            super(successorFunction, null);
            this.f83953b = val$graph;
        }

        @Override // com.google.common.graph.t1
        g<N> i() {
            return g.b(this.f83953b);
        }
    }

    /* JADX INFO: compiled from: Traverser.java */
    class b extends t1<N> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f83954b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(s1 successorFunction, final s1 val$tree) {
            super(successorFunction, null);
            this.f83954b = val$tree;
        }

        @Override // com.google.common.graph.t1
        g<N> i() {
            return new g.b(this.f83954b);
        }
    }

    /* JADX INFO: compiled from: Traverser.java */
    class c implements Iterable<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y6 f83955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t1 f83956b;

        c(final t1 this$0, final y6 val$validated) {
            this.f83955a = val$validated;
            this.f83956b = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator<N> iterator() {
            return this.f83956b.i().a(this.f83955a.iterator());
        }
    }

    /* JADX INFO: compiled from: Traverser.java */
    class d implements Iterable<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y6 f83957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t1 f83958b;

        d(final t1 this$0, final y6 val$validated) {
            this.f83957a = val$validated;
            this.f83958b = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator<N> iterator() {
            return this.f83958b.i().e(this.f83957a.iterator());
        }
    }

    /* JADX INFO: compiled from: Traverser.java */
    class e implements Iterable<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y6 f83959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t1 f83960b;

        e(final t1 this$0, final y6 val$validated) {
            this.f83959a = val$validated;
            this.f83960b = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator<N> iterator() {
            return this.f83960b.i().d(this.f83959a.iterator());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Traverser.java */
    private static abstract class f {
        public static final f FRONT = new a("FRONT", 0);
        public static final f BACK = new b("BACK", 1);
        private static final /* synthetic */ f[] $VALUES = a();

        /* JADX INFO: compiled from: Traverser.java */
        enum a extends f {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.graph.t1.f
            <T> void b(Deque<T> deque, T value) {
                deque.addFirst(value);
            }
        }

        /* JADX INFO: compiled from: Traverser.java */
        enum b extends f {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.graph.t1.f
            <T> void b(Deque<T> deque, T value) {
                deque.addLast(value);
            }
        }

        private f(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ f[] a() {
            return new f[]{FRONT, BACK};
        }

        public static f valueOf(String name) {
            return (f) Enum.valueOf(f.class, name);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }

        abstract <T> void b(Deque<T> deque, T value);

        f(String str, int i10, a aVar) {
        }
    }

    /* JADX INFO: compiled from: Traverser.java */
    private static abstract class g<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final s1<N> f83961a;

        /* JADX INFO: compiled from: Traverser.java */
        class a extends g<N> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Set f83962b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(s1 successorFunction, final Set val$visited) {
                super(successorFunction);
                this.f83962b = val$visited;
            }

            @Override // com.google.common.graph.t1.g
            @tb.a
            N g(Deque<Iterator<? extends N>> horizon) {
                Iterator<? extends N> first = horizon.getFirst();
                while (first.hasNext()) {
                    N next = first.next();
                    Objects.requireNonNull(next);
                    if (this.f83962b.add(next)) {
                        return next;
                    }
                }
                horizon.removeFirst();
                return null;
            }
        }

        /* JADX INFO: compiled from: Traverser.java */
        class b extends g<N> {
            b(s1 successorFunction) {
                super(successorFunction);
            }

            @Override // com.google.common.graph.t1.g
            @tb.a
            N g(Deque<Iterator<? extends N>> horizon) {
                Iterator<? extends N> first = horizon.getFirst();
                if (!first.hasNext()) {
                    horizon.removeFirst();
                    return null;
                }
                N next = first.next();
                next.getClass();
                return next;
            }
        }

        /* JADX INFO: compiled from: Traverser.java */
        class c extends com.google.common.collect.c<N> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Deque f83963c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ f f83964d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ g f83965e;

            c(final g this$0, final Deque val$horizon, final f val$order) {
                this.f83963c = val$horizon;
                this.f83964d = val$order;
                this.f83965e = this$0;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.google.common.collect.c
            @tb.a
            protected N a() {
                do {
                    N n10 = (N) this.f83965e.g(this.f83963c);
                    if (n10 != null) {
                        Iterator<? extends N> it = this.f83965e.f83961a.a(n10).iterator();
                        if (it.hasNext()) {
                            this.f83964d.b(this.f83963c, it);
                        }
                        return n10;
                    }
                } while (!this.f83963c.isEmpty());
                b();
                return null;
            }
        }

        /* JADX INFO: compiled from: Traverser.java */
        class d extends com.google.common.collect.c<N> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Deque f83966c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Deque f83967d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ g f83968e;

            d(final g this$0, final Deque val$horizon, final Deque val$ancestorStack) {
                this.f83966c = val$horizon;
                this.f83967d = val$ancestorStack;
                this.f83968e = this$0;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.google.common.collect.c
            @tb.a
            protected N a() {
                while (true) {
                    N n10 = (N) this.f83968e.g(this.f83966c);
                    if (n10 == null) {
                        if (!this.f83967d.isEmpty()) {
                            return (N) this.f83967d.pop();
                        }
                        b();
                        return null;
                    }
                    Iterator<? extends N> it = this.f83968e.f83961a.a(n10).iterator();
                    if (!it.hasNext()) {
                        return n10;
                    }
                    this.f83966c.addFirst(it);
                    this.f83967d.push(n10);
                }
            }
        }

        g(s1<N> successorFunction) {
            this.f83961a = successorFunction;
        }

        static <N> g<N> b(s1<N> graph) {
            return new a(graph, new HashSet());
        }

        static <N> g<N> c(s1<N> tree) {
            return new b(tree);
        }

        private Iterator<N> f(Iterator<? extends N> startNodes, f order) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(startNodes);
            return new c(this, arrayDeque, order);
        }

        final Iterator<N> a(Iterator<? extends N> startNodes) {
            return f(startNodes, f.BACK);
        }

        final Iterator<N> d(Iterator<? extends N> startNodes) {
            ArrayDeque arrayDeque = new ArrayDeque();
            ArrayDeque arrayDeque2 = new ArrayDeque();
            arrayDeque2.add(startNodes);
            return new d(this, arrayDeque2, arrayDeque);
        }

        final Iterator<N> e(Iterator<? extends N> startNodes) {
            return f(startNodes, f.FRONT);
        }

        @tb.a
        abstract N g(Deque<Iterator<? extends N>> horizon);
    }

    /* synthetic */ t1(s1 s1Var, a aVar) {
        this(s1Var);
    }

    public static <N> t1<N> g(s1<N> graph) {
        return new a(graph, graph);
    }

    public static <N> t1<N> h(s1<N> tree) {
        if (tree instanceof x) {
            com.google.common.base.j0.e(((x) tree).c(), "Undirected graphs can never be trees.");
        }
        if (tree instanceof i1) {
            com.google.common.base.j0.e(((i1) tree).c(), "Undirected networks can never be trees.");
        }
        return new b(tree, tree);
    }

    private y6<N> j(Iterable<? extends N> iterable) {
        y6<N> y6VarZ = y6.z(iterable);
        mb it = y6VarZ.iterator();
        while (it.hasNext()) {
            this.f83952a.a((N) it.next());
        }
        return y6VarZ;
    }

    public final Iterable<N> a(Iterable<? extends N> startNodes) {
        return new c(this, j(startNodes));
    }

    public final Iterable<N> b(N startNode) {
        return a(y6.M(startNode));
    }

    public final Iterable<N> c(Iterable<? extends N> startNodes) {
        return new e(this, j(startNodes));
    }

    public final Iterable<N> d(N startNode) {
        return c(y6.M(startNode));
    }

    public final Iterable<N> e(Iterable<? extends N> startNodes) {
        return new d(this, j(startNodes));
    }

    public final Iterable<N> f(N startNode) {
        return e(y6.M(startNode));
    }

    abstract g<N> i();

    private t1(s1<N> successorFunction) {
        successorFunction.getClass();
        this.f83952a = successorFunction;
    }
}