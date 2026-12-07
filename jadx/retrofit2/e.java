package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.c;

/* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
/* JADX INFO: loaded from: classes8.dex */
@IgnoreJRERequirement
final class e extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c.a f118311a = new e();

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    private static final class a<R> implements c<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f118312a;

        /* JADX INFO: renamed from: retrofit2.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
        class C1308a extends CompletableFuture<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ retrofit2.b f118313a;

            C1308a(retrofit2.b bVar) {
                this.f118313a = bVar;
            }

            @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                if (z10) {
                    this.f118313a.cancel();
                }
                return super.cancel(z10);
            }
        }

        /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
        class b implements d<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CompletableFuture f118315a;

            b(CompletableFuture completableFuture) {
                this.f118315a = completableFuture;
            }

            @Override // retrofit2.d
            public void a(retrofit2.b<R> bVar, Throwable th) {
                this.f118315a.completeExceptionally(th);
            }

            @Override // retrofit2.d
            public void b(retrofit2.b<R> bVar, s<R> sVar) {
                if (sVar.g()) {
                    this.f118315a.complete(sVar.a());
                } else {
                    this.f118315a.completeExceptionally(new HttpException(sVar));
                }
            }
        }

        a(Type type) {
            this.f118312a = type;
        }

        @Override // retrofit2.c
        public Type a() {
            return this.f118312a;
        }

        @Override // retrofit2.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<R> b(retrofit2.b<R> bVar) {
            C1308a c1308a = new C1308a(bVar);
            bVar.V2(new b(c1308a));
            return c1308a;
        }
    }

    /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
    @IgnoreJRERequirement
    private static final class b<R> implements c<R, CompletableFuture<s<R>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f118317a;

        /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
        class a extends CompletableFuture<s<R>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ retrofit2.b f118318a;

            a(retrofit2.b bVar) {
                this.f118318a = bVar;
            }

            @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                if (z10) {
                    this.f118318a.cancel();
                }
                return super.cancel(z10);
            }
        }

        /* JADX INFO: renamed from: retrofit2.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompletableFutureCallAdapterFactory.java */
        class C1309b implements d<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CompletableFuture f118320a;

            C1309b(CompletableFuture completableFuture) {
                this.f118320a = completableFuture;
            }

            @Override // retrofit2.d
            public void a(retrofit2.b<R> bVar, Throwable th) {
                this.f118320a.completeExceptionally(th);
            }

            @Override // retrofit2.d
            public void b(retrofit2.b<R> bVar, s<R> sVar) {
                this.f118320a.complete(sVar);
            }
        }

        b(Type type) {
            this.f118317a = type;
        }

        @Override // retrofit2.c
        public Type a() {
            return this.f118317a;
        }

        @Override // retrofit2.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<s<R>> b(retrofit2.b<R> bVar) {
            a aVar = new a(bVar);
            bVar.V2(new C1309b(aVar));
            return aVar;
        }
    }

    e() {
    }

    @Override // retrofit2.c.a
    @tb.h
    public c<?, ?> a(Type type, Annotation[] annotationArr, t tVar) {
        if (x.h(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeG = x.g(0, (ParameterizedType) type);
        if (x.h(typeG) != s.class) {
            return new a(typeG);
        }
        if (typeG instanceof ParameterizedType) {
            return new b(x.g(0, (ParameterizedType) typeG));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}