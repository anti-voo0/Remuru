package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.d0;
import retrofit2.c;
import retrofit2.g;

/* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
/* JADX INFO: loaded from: classes8.dex */
final class g extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @tb.h
    private final Executor f118322a;

    /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
    class a implements c<Object, retrofit2.b<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f118323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f118324b;

        a(Type type, Executor executor) {
            this.f118323a = type;
            this.f118324b = executor;
        }

        @Override // retrofit2.c
        public Type a() {
            return this.f118323a;
        }

        @Override // retrofit2.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public retrofit2.b<Object> b(retrofit2.b<Object> bVar) {
            Executor executor = this.f118324b;
            return executor == null ? bVar : new b(executor, bVar);
        }
    }

    /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
    static final class b<T> implements retrofit2.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Executor f118326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final retrofit2.b<T> f118327b;

        /* JADX INFO: compiled from: DefaultCallAdapterFactory.java */
        class a implements d<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f118328a;

            a(d dVar) {
                this.f118328a = dVar;
            }

            public static /* synthetic */ void d(a aVar, d dVar, s sVar) {
                if (b.this.f118327b.g1()) {
                    dVar.a(b.this, new IOException("Canceled"));
                } else {
                    dVar.b(b.this, sVar);
                }
            }

            @Override // retrofit2.d
            public void a(retrofit2.b<T> bVar, final Throwable th) {
                Executor executor = b.this.f118326a;
                final d dVar = this.f118328a;
                executor.execute(new Runnable() { // from class: retrofit2.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.a(g.b.this, th);
                    }
                });
            }

            @Override // retrofit2.d
            public void b(retrofit2.b<T> bVar, final s<T> sVar) {
                Executor executor = b.this.f118326a;
                final d dVar = this.f118328a;
                executor.execute(new Runnable() { // from class: retrofit2.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.b.a.d(this.f118330a, dVar, sVar);
                    }
                });
            }
        }

        b(Executor executor, retrofit2.b<T> bVar) {
            this.f118326a = executor;
            this.f118327b = bVar;
        }

        @Override // retrofit2.b
        public s<T> F() throws IOException {
            return this.f118327b.F();
        }

        @Override // retrofit2.b
        public void V2(d<T> dVar) {
            Objects.requireNonNull(dVar, "callback == null");
            this.f118327b.V2(new a(dVar));
        }

        @Override // retrofit2.b
        public void cancel() {
            this.f118327b.cancel();
        }

        @Override // retrofit2.b
        public boolean g1() {
            return this.f118327b.g1();
        }

        @Override // retrofit2.b
        public boolean y1() {
            return this.f118327b.y1();
        }

        @Override // retrofit2.b
        public d0 z() {
            return this.f118327b.z();
        }

        @Override // retrofit2.b
        public retrofit2.b<T> clone() {
            return new b(this.f118326a, this.f118327b.clone());
        }
    }

    g(@tb.h Executor executor) {
        this.f118322a = executor;
    }

    @Override // retrofit2.c.a
    @tb.h
    public c<?, ?> a(Type type, Annotation[] annotationArr, t tVar) {
        if (x.h(type) != retrofit2.b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(x.g(0, (ParameterizedType) type), x.l(annotationArr, v.class) ? null : this.f118322a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}