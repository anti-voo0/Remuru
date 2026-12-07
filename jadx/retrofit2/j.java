package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.coroutines.Continuation;
import okhttp3.e;
import okhttp3.f0;
import okhttp3.g0;
import retrofit2.x;

/* JADX INFO: compiled from: HttpServiceMethod.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class j<ResponseT, ReturnT> extends u<ReturnT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f118336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a f118337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f<g0, ResponseT> f118338c;

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class a<ResponseT, ReturnT> extends j<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.c<ResponseT, ReturnT> f118339d;

        a(r rVar, e.a aVar, f<g0, ResponseT> fVar, retrofit2.c<ResponseT, ReturnT> cVar) {
            super(rVar, aVar, fVar);
            this.f118339d = cVar;
        }

        @Override // retrofit2.j
        protected ReturnT c(retrofit2.b<ResponseT> bVar, Object[] objArr) {
            return (ReturnT) this.f118339d.b(bVar);
        }
    }

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class b<ResponseT> extends j<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.c<ResponseT, retrofit2.b<ResponseT>> f118340d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f118341e;

        b(r rVar, e.a aVar, f<g0, ResponseT> fVar, retrofit2.c<ResponseT, retrofit2.b<ResponseT>> cVar, boolean z10) {
            super(rVar, aVar, fVar);
            this.f118340d = cVar;
            this.f118341e = z10;
        }

        @Override // retrofit2.j
        protected Object c(retrofit2.b<ResponseT> bVar, Object[] objArr) {
            retrofit2.b bVar2 = (retrofit2.b) this.f118340d.b(bVar);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return this.f118341e ? l.b(bVar2, continuation) : l.a(bVar2, continuation);
            } catch (Exception e10) {
                return l.e(e10, continuation);
            }
        }
    }

    /* JADX INFO: compiled from: HttpServiceMethod.java */
    static final class c<ResponseT> extends j<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.c<ResponseT, retrofit2.b<ResponseT>> f118342d;

        c(r rVar, e.a aVar, f<g0, ResponseT> fVar, retrofit2.c<ResponseT, retrofit2.b<ResponseT>> cVar) {
            super(rVar, aVar, fVar);
            this.f118342d = cVar;
        }

        @Override // retrofit2.j
        protected Object c(retrofit2.b<ResponseT> bVar, Object[] objArr) {
            retrofit2.b bVar2 = (retrofit2.b) this.f118342d.b(bVar);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return l.c(bVar2, continuation);
            } catch (Exception e10) {
                return l.e(e10, continuation);
            }
        }
    }

    j(r rVar, e.a aVar, f<g0, ResponseT> fVar) {
        this.f118336a = rVar;
        this.f118337b = aVar;
        this.f118338c = fVar;
    }

    private static <ResponseT, ReturnT> retrofit2.c<ResponseT, ReturnT> d(t tVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (retrofit2.c<ResponseT, ReturnT>) tVar.j(null, type, annotationArr);
        } catch (RuntimeException e10) {
            throw x.n(method, e10, "Unable to create call adapter for %s", type);
        }
    }

    private static <ResponseT> f<g0, ResponseT> e(t tVar, Method method, Type type) {
        try {
            return tVar.l(null, type, method.getAnnotations());
        } catch (RuntimeException e10) {
            throw x.n(method, e10, "Unable to create converter for %s", type);
        }
    }

    static <ResponseT, ReturnT> j<ResponseT, ReturnT> f(t tVar, Method method, r rVar) {
        Type genericReturnType;
        boolean z10;
        boolean z11 = rVar.f118448k;
        Annotation[] annotations = method.getAnnotations();
        if (z11) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeF = x.f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (x.h(typeF) == s.class && (typeF instanceof ParameterizedType)) {
                typeF = x.g(0, (ParameterizedType) typeF);
                z10 = true;
            } else {
                z10 = false;
            }
            genericReturnType = new x.b(null, retrofit2.b.class, typeF);
            annotations = w.a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z10 = false;
        }
        retrofit2.c cVarD = d(tVar, method, genericReturnType, annotations);
        Type typeA = cVarD.a();
        if (typeA == f0.class) {
            throw x.n(method, null, "'" + x.h(typeA).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeA == s.class) {
            throw x.n(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (rVar.f118440c.equals("HEAD") && !Void.class.equals(typeA)) {
            throw x.n(method, null, "HEAD method must use Void as response type.", new Object[0]);
        }
        f fVarE = e(tVar, method, typeA);
        e.a aVar = tVar.f118479b;
        return !z11 ? new a(rVar, aVar, fVarE, cVarD) : z10 ? new c(rVar, aVar, fVarE, cVarD) : new b(rVar, aVar, fVarE, cVarD, false);
    }

    @Override // retrofit2.u
    @tb.h
    final ReturnT a(Object[] objArr) {
        return c(new m(this.f118336a, objArr, this.f118337b, this.f118338c), objArr);
    }

    @tb.h
    protected abstract ReturnT c(retrofit2.b<ResponseT> bVar, Object[] objArr);
}