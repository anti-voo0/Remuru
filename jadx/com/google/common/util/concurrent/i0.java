package com.google.common.util.concurrent;

import com.google.common.base.b0;
import com.google.common.collect.k6;
import com.google.common.collect.r4;
import com.google.common.collect.w7;
import com.google.common.util.concurrent.h1;
import java.io.Closeable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ClosingFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.d
@o0
@y5.f("Use ClosingFuture.from(Futures.immediate*Future)")
public final class i0<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final s1 f84893d = new s1(i0.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<w> f84894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f84895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u0<V> f84896c;

    /* JADX INFO: compiled from: ClosingFuture.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y f84897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0 f84898b;

        a(final i0 this$0, final y val$consumer) {
            this.f84897a = val$consumer;
            this.f84898b = this$0;
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.x(this.f84897a, this.f84898b);
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    class b implements Callable<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f84899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f84900b;

        b(final n val$callable, final m val$closeables) {
            this.f84899a = val$callable;
            this.f84900b = val$closeables;
        }

        @Override // java.util.concurrent.Callable
        @d2
        public V call() throws Exception {
            return (V) this.f84899a.a(this.f84900b.f84915a);
        }

        public String toString() {
            return this.f84899a.toString();
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    class c implements com.google.common.util.concurrent.w<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f84901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f84902b;

        c(final k val$callable, final m val$closeables) {
            this.f84901a = val$callable;
            this.f84902b = val$closeables;
        }

        @Override // com.google.common.util.concurrent.w
        public t1<V> call() throws Exception {
            m mVar = new m(null);
            try {
                i0<V> i0VarA = this.f84901a.a(mVar.f84915a);
                i0VarA.i(this.f84902b);
                return ((i0) i0VarA).f84896c;
            } finally {
                this.f84902b.b(mVar, m0.INSTANCE);
            }
        }

        public String toString() {
            return this.f84901a.toString();
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    class d implements e1<AutoCloseable> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f84904b;

        d(final Executor val$closingExecutor) {
            this.f84904b = val$closingExecutor;
        }

        @Override // com.google.common.util.concurrent.e1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@tb.a AutoCloseable result) {
            i0.this.f84895b.f84915a.a(result, this.f84904b);
        }

        @Override // com.google.common.util.concurrent.e1
        public void onFailure(Throwable t10) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [U] */
    /* JADX INFO: compiled from: ClosingFuture.java */
    class e<U> implements com.google.common.util.concurrent.x<V, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f84905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0 f84906b;

        e(final i0 this$0, final o val$function) {
            this.f84905a = val$function;
            this.f84906b = this$0;
        }

        @Override // com.google.common.util.concurrent.x
        public t1<U> apply(V input) throws Exception {
            return this.f84906b.f84895b.d(this.f84905a, input);
        }

        public String toString() {
            return this.f84905a.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [U] */
    /* JADX INFO: compiled from: ClosingFuture.java */
    class f<U> implements com.google.common.util.concurrent.x<V, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f84907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0 f84908b;

        f(final i0 this$0, final l val$function) {
            this.f84907a = val$function;
            this.f84908b = this$0;
        }

        @Override // com.google.common.util.concurrent.x
        public t1<U> apply(V input) throws Exception {
            return this.f84908b.f84895b.c(this.f84907a, input);
        }

        public String toString() {
            return this.f84907a.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [U] */
    /* JADX INFO: compiled from: ClosingFuture.java */
    class g<U> implements l<V, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.x f84909a;

        g(final com.google.common.util.concurrent.x val$function) {
            this.f84909a = val$function;
        }

        @Override // com.google.common.util.concurrent.i0.l
        public i0<U> a(u closer, V input) throws Exception {
            return i0.w(this.f84909a.apply(input));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [W, X] */
    /* JADX INFO: compiled from: ClosingFuture.java */
    class h<W, X> implements com.google.common.util.concurrent.x<X, W> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f84910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0 f84911b;

        h(final i0 this$0, final o val$fallback) {
            this.f84910a = val$fallback;
            this.f84911b = this$0;
        }

        /* JADX WARN: Incorrect types in method signature: (TX;)Lcom/google/common/util/concurrent/t1<TW;>; */
        @Override // com.google.common.util.concurrent.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t1 apply(Throwable exception) throws Exception {
            return this.f84911b.f84895b.d(this.f84910a, exception);
        }

        public String toString() {
            return this.f84910a.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [W, X] */
    /* JADX INFO: compiled from: ClosingFuture.java */
    class i<W, X> implements com.google.common.util.concurrent.x<X, W> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f84912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0 f84913b;

        i(final i0 this$0, final l val$fallback) {
            this.f84912a = val$fallback;
            this.f84913b = this$0;
        }

        /* JADX WARN: Incorrect types in method signature: (TX;)Lcom/google/common/util/concurrent/t1<TW;>; */
        @Override // com.google.common.util.concurrent.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t1 apply(Throwable exception) throws Exception {
            return this.f84913b.f84895b.c(this.f84912a, exception);
        }

        public String toString() {
            return this.f84912a.toString();
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i0 i0Var = i0.this;
            w wVar = w.WILL_CLOSE;
            w wVar2 = w.CLOSING;
            i0Var.o(wVar, wVar2);
            i0.this.p();
            i0.this.o(wVar2, w.CLOSED);
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public interface k<V> {
        i0<V> a(u closer) throws Exception;
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public interface l<T, U> {
        i0<U> a(u closer, @d2 T input) throws Exception;
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public interface n<V> {
        @d2
        V a(u closer) throws Exception;
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public interface o<T, U> {
        @d2
        U a(u closer, @d2 T input) throws Exception;
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    @y5.f("Use ClosingFuture.whenAllSucceed() or .whenAllComplete() instead.")
    public static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m f84918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f84919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final k6<i0<?>> f84920c;

        /* JADX INFO: compiled from: ClosingFuture.java */
        class a implements Callable<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f84921a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p f84922b;

            a(final p this$0, final d val$combiningCallable) {
                this.f84921a = val$combiningCallable;
                this.f84922b = this$0;
            }

            @Override // java.util.concurrent.Callable
            @d2
            public V call() throws Exception {
                return (V) new v(this.f84922b.f84920c, null).c(this.f84921a, this.f84922b.f84918a);
            }

            public String toString() {
                return this.f84921a.toString();
            }
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        class b implements com.google.common.util.concurrent.w<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f84923a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p f84924b;

            b(final p this$0, final c val$combiningCallable) {
                this.f84923a = val$combiningCallable;
                this.f84924b = this$0;
            }

            @Override // com.google.common.util.concurrent.w
            public t1<V> call() throws Exception {
                return new v(this.f84924b.f84920c, null).d(this.f84923a, this.f84924b.f84918a);
            }

            public String toString() {
                return this.f84923a.toString();
            }
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        public interface c<V> {
            i0<V> a(u closer, v peeker) throws Exception;
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        public interface d<V> {
            @d2
            V a(u closer, v peeker) throws Exception;
        }

        /* synthetic */ p(boolean z10, Iterable iterable, b bVar) {
            this(z10, iterable);
        }

        private h1.c<Object> e() {
            return this.f84919b ? h1.D(f()) : h1.B(f());
        }

        private k6<u0<?>> f() {
            return r4.E(this.f84920c).h0(new j0()).X();
        }

        public <V> i0<V> c(final d<V> combiningCallable, Executor executor) {
            i0<V> i0Var = new i0<>(e().a(new a(this, combiningCallable), executor), (b) null);
            ((i0) i0Var).f84895b.b(this.f84918a, m0.INSTANCE);
            return i0Var;
        }

        public <V> i0<V> d(final c<V> combiningCallable, Executor executor) {
            i0<V> i0Var = new i0<>(e().b(new b(this, combiningCallable), executor), (b) null);
            ((i0) i0Var).f84895b.b(this.f84918a, m0.INSTANCE);
            return i0Var;
        }

        private p(boolean allMustSucceed, Iterable<? extends i0<?>> inputs) {
            this.f84918a = new m(null);
            this.f84919b = allMustSucceed;
            this.f84920c = k6.x(inputs);
            Iterator<? extends i0<?>> it = inputs.iterator();
            while (it.hasNext()) {
                it.next().i(this.f84918a);
            }
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public static final class q<V1, V2> extends p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i0<V1> f84925d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final i0<V2> f84926e;

        /* JADX INFO: Add missing generic type declarations: [U] */
        /* JADX INFO: compiled from: ClosingFuture.java */
        class a<U> implements p.d<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f84927a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ q f84928b;

            a(final q this$0, final d val$function) {
                this.f84927a = val$function;
                this.f84928b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.util.concurrent.i0.p.d
            @d2
            public U a(u uVar, v vVar) throws Exception {
                return (U) this.f84927a.a(uVar, vVar.e(this.f84928b.f84925d), vVar.e(this.f84928b.f84926e));
            }

            public String toString() {
                return this.f84927a.toString();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [U] */
        /* JADX INFO: compiled from: ClosingFuture.java */
        class b<U> implements p.c<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f84929a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ q f84930b;

            b(final q this$0, final c val$function) {
                this.f84929a = val$function;
                this.f84930b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.util.concurrent.i0.p.c
            public i0<U> a(u closer, v peeker) throws Exception {
                return this.f84929a.a(closer, peeker.e(this.f84930b.f84925d), peeker.e(this.f84930b.f84926e));
            }

            public String toString() {
                return this.f84929a.toString();
            }
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        public interface c<V1, V2, U> {
            i0<U> a(u closer, @d2 V1 value1, @d2 V2 value2) throws Exception;
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        public interface d<V1, V2, U> {
            @d2
            U a(u closer, @d2 V1 value1, @d2 V2 value2) throws Exception;
        }

        /* synthetic */ q(i0 i0Var, i0 i0Var2, b bVar) {
            this(i0Var, i0Var2);
        }

        public <U> i0<U> i(d<V1, V2, U> dVar, Executor executor) {
            return c(new a(this, dVar), executor);
        }

        public <U> i0<U> j(c<V1, V2, U> cVar, Executor executor) {
            return d(new b(this, cVar), executor);
        }

        private q(i0<V1> future1, i0<V2> future2) {
            super(true, k6.M(future1, future2), null);
            this.f84925d = future1;
            this.f84926e = future2;
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public static final class r<V1, V2, V3> extends p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i0<V1> f84931d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final i0<V2> f84932e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final i0<V3> f84933f;

        /* JADX INFO: Add missing generic type declarations: [U] */
        /* JADX INFO: compiled from: ClosingFuture.java */
        class a<U> implements p.d<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f84934a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r f84935b;

            a(final r this$0, final d val$function) {
                this.f84934a = val$function;
                this.f84935b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.util.concurrent.i0.p.d
            @d2
            public U a(u uVar, v vVar) throws Exception {
                return (U) this.f84934a.a(uVar, vVar.e(this.f84935b.f84931d), vVar.e(this.f84935b.f84932e), vVar.e(this.f84935b.f84933f));
            }

            public String toString() {
                return this.f84934a.toString();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [U] */
        /* JADX INFO: compiled from: ClosingFuture.java */
        class b<U> implements p.c<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f84936a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r f84937b;

            b(final r this$0, final c val$function) {
                this.f84936a = val$function;
                this.f84937b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.util.concurrent.i0.p.c
            public i0<U> a(u closer, v peeker) throws Exception {
                return this.f84936a.a(closer, peeker.e(this.f84937b.f84931d), peeker.e(this.f84937b.f84932e), peeker.e(this.f84937b.f84933f));
            }

            public String toString() {
                return this.f84936a.toString();
            }
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        public interface c<V1, V2, V3, U> {
            i0<U> a(u closer, @d2 V1 value1, @d2 V2 value2, @d2 V3 value3) throws Exception;
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        public interface d<V1, V2, V3, U> {
            @d2
            U a(u closer, @d2 V1 value1, @d2 V2 value2, @d2 V3 value3) throws Exception;
        }

        /* synthetic */ r(i0 i0Var, i0 i0Var2, i0 i0Var3, b bVar) {
            this(i0Var, i0Var2, i0Var3);
        }

        public <U> i0<U> j(d<V1, V2, V3, U> dVar, Executor executor) {
            return c(new a(this, dVar), executor);
        }

        public <U> i0<U> k(c<V1, V2, V3, U> cVar, Executor executor) {
            return d(new b(this, cVar), executor);
        }

        private r(i0<V1> future1, i0<V2> future2, i0<V3> future3) {
            super(true, k6.O(future1, future2, future3), null);
            this.f84931d = future1;
            this.f84932e = future2;
            this.f84933f = future3;
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public static final class s<V1, V2, V3, V4> extends p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i0<V1> f84938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final i0<V2> f84939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final i0<V3> f84940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final i0<V4> f84941g;

        /* JADX INFO: Add missing generic type declarations: [U] */
        /* JADX INFO: compiled from: ClosingFuture.java */
        class a<U> implements p.d<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f84942a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s f84943b;

            a(final s this$0, final d val$function) {
                this.f84942a = val$function;
                this.f84943b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.util.concurrent.i0.p.d
            @d2
            public U a(u uVar, v vVar) throws Exception {
                return (U) this.f84942a.a(uVar, vVar.e(this.f84943b.f84938d), vVar.e(this.f84943b.f84939e), vVar.e(this.f84943b.f84940f), vVar.e(this.f84943b.f84941g));
            }

            public String toString() {
                return this.f84942a.toString();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [U] */
        /* JADX INFO: compiled from: ClosingFuture.java */
        class b<U> implements p.c<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f84944a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s f84945b;

            b(final s this$0, final c val$function) {
                this.f84944a = val$function;
                this.f84945b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.util.concurrent.i0.p.c
            public i0<U> a(u closer, v peeker) throws Exception {
                return this.f84944a.a(closer, peeker.e(this.f84945b.f84938d), peeker.e(this.f84945b.f84939e), peeker.e(this.f84945b.f84940f), peeker.e(this.f84945b.f84941g));
            }

            public String toString() {
                return this.f84944a.toString();
            }
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        public interface c<V1, V2, V3, V4, U> {
            i0<U> a(u closer, @d2 V1 value1, @d2 V2 value2, @d2 V3 value3, @d2 V4 value4) throws Exception;
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        public interface d<V1, V2, V3, V4, U> {
            @d2
            U a(u closer, @d2 V1 value1, @d2 V2 value2, @d2 V3 value3, @d2 V4 value4) throws Exception;
        }

        /* synthetic */ s(i0 i0Var, i0 i0Var2, i0 i0Var3, i0 i0Var4, b bVar) {
            this(i0Var, i0Var2, i0Var3, i0Var4);
        }

        public <U> i0<U> k(d<V1, V2, V3, V4, U> dVar, Executor executor) {
            return c(new a(this, dVar), executor);
        }

        public <U> i0<U> l(c<V1, V2, V3, V4, U> cVar, Executor executor) {
            return d(new b(this, cVar), executor);
        }

        private s(i0<V1> future1, i0<V2> future2, i0<V3> future3, i0<V4> future4) {
            super(true, k6.Q(future1, future2, future3, future4), null);
            this.f84938d = future1;
            this.f84939e = future2;
            this.f84940f = future3;
            this.f84941g = future4;
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public static final class t<V1, V2, V3, V4, V5> extends p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i0<V1> f84946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final i0<V2> f84947e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final i0<V3> f84948f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final i0<V4> f84949g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final i0<V5> f84950h;

        /* JADX INFO: Add missing generic type declarations: [U] */
        /* JADX INFO: compiled from: ClosingFuture.java */
        class a<U> implements p.d<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f84951a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ t f84952b;

            a(final t this$0, final d val$function) {
                this.f84951a = val$function;
                this.f84952b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.util.concurrent.i0.p.d
            @d2
            public U a(u uVar, v vVar) throws Exception {
                return (U) this.f84951a.a(uVar, vVar.e(this.f84952b.f84946d), vVar.e(this.f84952b.f84947e), vVar.e(this.f84952b.f84948f), vVar.e(this.f84952b.f84949g), vVar.e(this.f84952b.f84950h));
            }

            public String toString() {
                return this.f84951a.toString();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [U] */
        /* JADX INFO: compiled from: ClosingFuture.java */
        class b<U> implements p.c<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f84953a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ t f84954b;

            b(final t this$0, final c val$function) {
                this.f84953a = val$function;
                this.f84954b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.util.concurrent.i0.p.c
            public i0<U> a(u closer, v peeker) throws Exception {
                return this.f84953a.a(closer, peeker.e(this.f84954b.f84946d), peeker.e(this.f84954b.f84947e), peeker.e(this.f84954b.f84948f), peeker.e(this.f84954b.f84949g), peeker.e(this.f84954b.f84950h));
            }

            public String toString() {
                return this.f84953a.toString();
            }
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        public interface c<V1, V2, V3, V4, V5, U> {
            i0<U> a(u closer, @d2 V1 value1, @d2 V2 value2, @d2 V3 value3, @d2 V4 value4, @d2 V5 value5) throws Exception;
        }

        /* JADX INFO: compiled from: ClosingFuture.java */
        public interface d<V1, V2, V3, V4, V5, U> {
            @d2
            U a(u closer, @d2 V1 value1, @d2 V2 value2, @d2 V3 value3, @d2 V4 value4, @d2 V5 value5) throws Exception;
        }

        /* synthetic */ t(i0 i0Var, i0 i0Var2, i0 i0Var3, i0 i0Var4, i0 i0Var5, b bVar) {
            this(i0Var, i0Var2, i0Var3, i0Var4, i0Var5);
        }

        public <U> i0<U> l(d<V1, V2, V3, V4, V5, U> dVar, Executor executor) {
            return c(new a(this, dVar), executor);
        }

        public <U> i0<U> m(c<V1, V2, V3, V4, V5, U> cVar, Executor executor) {
            return d(new b(this, cVar), executor);
        }

        private t(i0<V1> future1, i0<V2> future2, i0<V3> future3, i0<V4> future4, i0<V5> future5) {
            super(true, k6.S(future1, future2, future3, future4, future5), null);
            this.f84946d = future1;
            this.f84947e = future2;
            this.f84948f = future3;
            this.f84949g = future4;
            this.f84950h = future5;
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public static final class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @f7.j
        private final m f84955a;

        u(m list) {
            this.f84955a = list;
        }

        @d2
        @y5.a
        public <C extends AutoCloseable> C a(@d2 C closeable, Executor closingExecutor) {
            closingExecutor.getClass();
            if (closeable != null) {
                this.f84955a.b(closeable, closingExecutor);
            }
            return closeable;
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public static final class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k6<i0<?>> f84956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f84957b;

        /* synthetic */ v(k6 k6Var, b bVar) {
            this(k6Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @d2
        public <V> V c(p.d<V> combiner, m closeables) throws Exception {
            this.f84957b = true;
            m mVar = new m(null);
            try {
                return combiner.a(mVar.f84915a, this);
            } finally {
                closeables.b(mVar, m0.INSTANCE);
                this.f84957b = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <V> u0<V> d(p.c<V> combiner, m closeables) throws Exception {
            this.f84957b = true;
            m mVar = new m(null);
            try {
                i0<V> i0VarA = combiner.a(mVar.f84915a, this);
                i0VarA.i(closeables);
                return ((i0) i0VarA).f84896c;
            } finally {
                closeables.b(mVar, m0.INSTANCE);
                this.f84957b = false;
            }
        }

        @d2
        public final <D> D e(i0<D> i0Var) throws ExecutionException {
            com.google.common.base.j0.g0(this.f84957b);
            com.google.common.base.j0.d(this.f84956a.contains(i0Var));
            return (D) h1.j(((i0) i0Var).f84896c);
        }

        private v(k6<i0<?>> futures) {
            futures.getClass();
            this.f84956a = futures;
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    enum w {
        OPEN,
        SUBSUMED,
        WILL_CLOSE,
        CLOSING,
        CLOSED,
        WILL_CREATE_VALUE_AND_CLOSER
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public static final class x<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i0<? extends V> f84958a;

        x(i0<? extends V> closingFuture) {
            closingFuture.getClass();
            this.f84958a = closingFuture;
        }

        public void a() {
            this.f84958a.p();
        }

        @d2
        public V b() throws ExecutionException {
            return (V) h1.j(((i0) this.f84958a).f84896c);
        }
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    public interface y<V> {
        void a(x<V> valueAndCloser);
    }

    /* synthetic */ i0(t1 t1Var, b bVar) {
        this(t1Var);
    }

    public static <V> i0<V> A(k<V> callable, Executor executor) {
        callable.getClass();
        m mVar = new m(null);
        b3 b3VarI = b3.i(new c(callable, mVar));
        executor.execute(b3VarI);
        return new i0<>(b3VarI, mVar);
    }

    public static p D(i0<?> future1, i0<?>... moreFutures) {
        return E(w7.c(future1, moreFutures));
    }

    public static p E(Iterable<? extends i0<?>> futures) {
        return new p(false, futures, null);
    }

    public static <V1, V2> q<V1, V2> F(i0<V1> future1, i0<V2> future2) {
        return new q<>(future1, future2, null);
    }

    public static <V1, V2, V3> r<V1, V2, V3> G(i0<V1> future1, i0<V2> future2, i0<V3> future3) {
        return new r<>(future1, future2, future3, null);
    }

    public static <V1, V2, V3, V4> s<V1, V2, V3, V4> H(i0<V1> future1, i0<V2> future2, i0<V3> future3, i0<V4> future4) {
        return new s<>(future1, future2, future3, future4, null);
    }

    public static <V1, V2, V3, V4, V5> t<V1, V2, V3, V4, V5> I(i0<V1> future1, i0<V2> future2, i0<V3> future3, i0<V4> future4, i0<V5> future5) {
        return new t<>(future1, future2, future3, future4, future5, null);
    }

    public static p J(i0<?> future1, i0<?> future2, i0<?> future3, i0<?> future4, i0<?> future5, i0<?> future6, i0<?>... moreFutures) {
        return K(r4.S(future1, future2, future3, future4, future5, future6).f(moreFutures));
    }

    public static p K(Iterable<? extends i0<?>> futures) {
        return new p(true, futures, null);
    }

    public static <V, U> l<V, U> M(final com.google.common.util.concurrent.x<V, U> function) {
        function.getClass();
        return new g(function);
    }

    public static /* synthetic */ void a(AutoCloseable autoCloseable) {
        try {
            androidx.activity.c1.a(autoCloseable);
        } catch (Exception e10) {
            f2.b(e10);
            f84893d.a().log(Level.WARNING, "thrown by close()", (Throwable) e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(m otherCloseables) {
        o(w.OPEN, w.SUBSUMED);
        otherCloseables.b(this.f84895b, m0.INSTANCE);
    }

    private <X extends Throwable, W extends V> i0<V> m(Class<X> cls, l<? super X, W> lVar, Executor executor) {
        lVar.getClass();
        i iVar = new i(this, lVar);
        u0<V> u0Var = this.f84896c;
        u0Var.getClass();
        return (i0<V>) s((u0) com.google.common.util.concurrent.a.j(u0Var, cls, iVar, executor));
    }

    private <X extends Throwable, W extends V> i0<V> n(Class<X> cls, o<? super X, W> oVar, Executor executor) {
        oVar.getClass();
        h hVar = new h(this, oVar);
        u0<V> u0Var = this.f84896c;
        u0Var.getClass();
        return (i0<V>) s((u0) com.google.common.util.concurrent.a.j(u0Var, cls, hVar, executor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(w oldState, w newState) {
        com.google.common.base.j0.B0(androidx.compose.animation.core.a2.a(this.f84894a, oldState, newState), "Expected state to be %s, but it was %s", oldState, newState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        f84893d.a().log(Level.FINER, "closing {0}", this);
        this.f84895b.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(@tb.a final AutoCloseable closeable, Executor executor) {
        if (closeable == null) {
            return;
        }
        try {
            executor.execute(new Runnable() { // from class: com.google.common.util.concurrent.h0
                @Override // java.lang.Runnable
                public final void run() {
                    i0.a(closeable);
                }
            });
        } catch (RejectedExecutionException e10) {
            s1 s1Var = f84893d;
            Logger loggerA = s1Var.a();
            Level level = Level.WARNING;
            if (loggerA.isLoggable(level)) {
                s1Var.a().log(level, String.format("while submitting close to %s; will close inline", executor), (Throwable) e10);
            }
            q(closeable, m0.INSTANCE);
        }
    }

    private boolean r(w oldState, w newState) {
        return androidx.compose.animation.core.a2.a(this.f84894a, oldState, newState);
    }

    private <U> i0<U> s(u0<U> future) {
        i0<U> i0Var = new i0<>(future);
        i(i0Var.f84895b);
        return i0Var;
    }

    @Deprecated
    public static <C extends AutoCloseable> i0<C> t(t1<C> future, final Executor closingExecutor) {
        closingExecutor.getClass();
        i0<C> i0Var = new i0<>(h1.s(future));
        h1.c(future, new d(closingExecutor), m0.INSTANCE);
        return i0Var;
    }

    public static <V> i0<V> w(t1<V> future) {
        return new i0<>(future);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <C, V extends C> void x(y<C> consumer, i0<V> closingFuture) {
        consumer.a(new x<>(closingFuture));
    }

    public static <V> i0<V> z(n<V> callable, Executor executor) {
        callable.getClass();
        m mVar = new m(null);
        b3 b3VarK = b3.k(new b(callable, mVar));
        executor.execute(b3VarK);
        return new i0<>(b3VarK, mVar);
    }

    public <U> i0<U> B(final o<? super V, U> function, Executor executor) {
        function.getClass();
        e eVar = new e(this, function);
        u0<V> u0Var = this.f84896c;
        u0Var.getClass();
        return s((u0) com.google.common.util.concurrent.r.j(u0Var, eVar, executor));
    }

    public <U> i0<U> C(final l<? super V, U> function, Executor executor) {
        function.getClass();
        f fVar = new f(this, function);
        u0<V> u0Var = this.f84896c;
        u0Var.getClass();
        return s((u0) com.google.common.util.concurrent.r.j(u0Var, fVar, executor));
    }

    @com.google.common.annotations.e
    CountDownLatch L() {
        return this.f84895b.e();
    }

    protected void finalize() {
        if (this.f84894a.get().equals(w.OPEN)) {
            f84893d.a().log(Level.SEVERE, "Uh oh! An open ClosingFuture has leaked and will close: {0}", this);
            u();
        }
    }

    @y5.a
    public boolean j(boolean mayInterruptIfRunning) {
        f84893d.a().log(Level.FINER, "cancelling {0}", this);
        boolean zCancel = this.f84896c.cancel(mayInterruptIfRunning);
        if (zCancel) {
            p();
        }
        return zCancel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <X extends Throwable> i0<V> k(Class<X> exceptionType, o<? super X, ? extends V> fallback, Executor executor) {
        return n(exceptionType, fallback, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <X extends Throwable> i0<V> l(Class<X> exceptionType, l<? super X, ? extends V> fallback, Executor executor) {
        return m(exceptionType, fallback, executor);
    }

    public String toString() {
        b0.b bVarC = com.google.common.base.b0.c(this);
        bVarC.f("state", this.f84894a.get());
        bVarC.s(this.f84896c);
        return bVarC.toString();
    }

    public u0<V> u() {
        if (androidx.compose.animation.core.a2.a(this.f84894a, w.OPEN, w.WILL_CLOSE)) {
            f84893d.a().log(Level.FINER, "will close {0}", this);
            this.f84896c.addListener(new j(), m0.INSTANCE);
        } else {
            int iOrdinal = this.f84894a.get().ordinal();
            if (iOrdinal == 0) {
                throw new AssertionError();
            }
            if (iOrdinal == 1) {
                throw new IllegalStateException("Cannot call finishToFuture() after deriving another step");
            }
            if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                throw new IllegalStateException("Cannot call finishToFuture() twice");
            }
            if (iOrdinal == 5) {
                throw new IllegalStateException("Cannot call finishToFuture() after calling finishToValueAndCloser()");
            }
        }
        return this.f84896c;
    }

    public void v(final y<? super V> consumer, Executor executor) {
        consumer.getClass();
        if (androidx.compose.animation.core.a2.a(this.f84894a, w.OPEN, w.WILL_CREATE_VALUE_AND_CLOSER)) {
            this.f84896c.addListener(new a(this, consumer), executor);
            return;
        }
        int iOrdinal = this.f84894a.get().ordinal();
        if (iOrdinal == 1) {
            throw new IllegalStateException("Cannot call finishToValueAndCloser() after deriving another step");
        }
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            throw new IllegalStateException("Cannot call finishToValueAndCloser() after calling finishToFuture()");
        }
        if (iOrdinal == 5) {
            throw new IllegalStateException("Cannot call finishToValueAndCloser() twice");
        }
        throw new AssertionError(this.f84894a);
    }

    public t1<?> y() {
        u0<V> u0Var = this.f84896c;
        com.google.common.base.t tVarB = com.google.common.base.v.b(null);
        m0 m0Var = m0.INSTANCE;
        u0Var.getClass();
        return h1.s((u0) com.google.common.util.concurrent.r.i(u0Var, tVarB, m0Var));
    }

    /* JADX INFO: compiled from: ClosingFuture.java */
    private static final class m extends IdentityHashMap<AutoCloseable, Executor> implements Closeable, AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u f84915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f84916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        private volatile CountDownLatch f84917c;

        private m() {
            this.f84915a = new u(this);
        }

        void b(@tb.a AutoCloseable closeable, Executor executor) {
            executor.getClass();
            if (closeable == null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f84916b) {
                        i0.q(closeable, executor);
                    } else {
                        put(closeable, executor);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        <V, U> u0<U> c(l<V, U> transformation, @d2 V input) throws Exception {
            m mVar = new m();
            try {
                i0<U> i0VarA = transformation.a(mVar.f84915a, input);
                i0VarA.i(mVar);
                return ((i0) i0VarA).f84896c;
            } finally {
                b(mVar, m0.INSTANCE);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f84916b) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f84916b) {
                        return;
                    }
                    this.f84916b = true;
                    for (Map.Entry<AutoCloseable, Executor> entry : entrySet()) {
                        i0.q(entry.getKey(), entry.getValue());
                    }
                    clear();
                    if (this.f84917c != null) {
                        this.f84917c.countDown();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        <V, U> t1<U> d(o<? super V, U> transformation, @d2 V input) throws Exception {
            m mVar = new m();
            try {
                return h1.o(transformation.a(mVar.f84915a, input));
            } finally {
                b(mVar, m0.INSTANCE);
            }
        }

        CountDownLatch e() {
            if (this.f84916b) {
                return new CountDownLatch(0);
            }
            synchronized (this) {
                try {
                    if (this.f84916b) {
                        return new CountDownLatch(0);
                    }
                    com.google.common.base.j0.g0(this.f84917c == null);
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    this.f84917c = countDownLatch;
                    return countDownLatch;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* synthetic */ m(b bVar) {
            this();
        }
    }

    private i0(t1<V> future) {
        this(future, new m(null));
    }

    private i0(t1<V> future, m closeables) {
        this.f84894a = new AtomicReference<>(w.OPEN);
        this.f84896c = u0.e(future);
        this.f84895b = closeables;
    }
}