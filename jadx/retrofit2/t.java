package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.b0;
import okhttp3.e;
import okhttp3.e0;
import okhttp3.g0;
import retrofit2.a;
import retrofit2.c;
import retrofit2.f;

/* JADX INFO: compiled from: Retrofit.java */
/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Method, u<?>> f118478a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final e.a f118479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final okhttp3.v f118480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List<f.a> f118481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<c.a> f118482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @tb.h
    final Executor f118483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f118484g;

    /* JADX INFO: compiled from: Retrofit.java */
    class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f118485a = p.g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object[] f118486b = new Object[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class f118487c;

        a(Class cls) {
            this.f118487c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        @tb.h
        public Object invoke(Object obj, Method method, @tb.h Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (this.f118485a.i(method)) {
                return this.f118485a.h(method, this.f118487c, obj, objArr);
            }
            u<?> uVarH = t.this.h(method);
            if (objArr == null) {
                objArr = this.f118486b;
            }
            return uVarH.a(objArr);
        }
    }

    t(e.a aVar, okhttp3.v vVar, List<f.a> list, List<c.a> list2, @tb.h Executor executor, boolean z10) {
        this.f118479b = aVar;
        this.f118480c = vVar;
        this.f118481d = list;
        this.f118482e = list2;
        this.f118483f = executor;
        this.f118484g = z10;
    }

    private void p(Class<?> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class<?> cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls2.getName());
                if (cls2 != cls) {
                    sb2.append(" which is an interface of ");
                    sb2.append(cls.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.f118484g) {
            p pVarG = p.g();
            for (Method method : cls.getDeclaredMethods()) {
                if (!pVarG.i(method) && !Modifier.isStatic(method.getModifiers())) {
                    h(method);
                }
            }
        }
    }

    public okhttp3.v a() {
        return this.f118480c;
    }

    public c<?, ?> b(Type type, Annotation[] annotationArr) {
        return j(null, type, annotationArr);
    }

    public List<c.a> c() {
        return this.f118482e;
    }

    public e.a d() {
        return this.f118479b;
    }

    @tb.h
    public Executor e() {
        return this.f118483f;
    }

    public List<f.a> f() {
        return this.f118481d;
    }

    public <T> T g(Class<T> cls) {
        p(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    u<?> h(Method method) {
        u<?> uVarB;
        u<?> uVar = this.f118478a.get(method);
        if (uVar != null) {
            return uVar;
        }
        synchronized (this.f118478a) {
            try {
                uVarB = this.f118478a.get(method);
                if (uVarB == null) {
                    uVarB = u.b(this, method);
                    this.f118478a.put(method, uVarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVarB;
    }

    public b i() {
        return new b(this);
    }

    public c<?, ?> j(@tb.h c.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f118482e.indexOf(aVar) + 1;
        int size = this.f118482e.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            c<?, ?> cVarA = this.f118482e.get(i10).a(type, annotationArr, this);
            if (cVarA != null) {
                return cVarA;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f118482e.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f118482e.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f118482e.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, e0> k(@tb.h f.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f118481d.indexOf(aVar) + 1;
        int size = this.f118481d.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            f<T, e0> fVar = (f<T, e0>) this.f118481d.get(i10).c(type, annotationArr, annotationArr2, this);
            if (fVar != null) {
                return fVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f118481d.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f118481d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f118481d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<g0, T> l(@tb.h f.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f118481d.indexOf(aVar) + 1;
        int size = this.f118481d.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            f<g0, T> fVar = (f<g0, T>) this.f118481d.get(i10).d(type, annotationArr, this);
            if (fVar != null) {
                return fVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f118481d.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f118481d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f118481d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, e0> m(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return k(null, type, annotationArr, annotationArr2);
    }

    public <T> f<g0, T> n(Type type, Annotation[] annotationArr) {
        return l(null, type, annotationArr);
    }

    public <T> f<T, String> o(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f118481d.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f118481d.get(i10).getClass();
        }
        return a.d.f118301a;
    }

    /* JADX INFO: compiled from: Retrofit.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f118489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private e.a f118490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private okhttp3.v f118491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<f.a> f118492d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<c.a> f118493e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.h
        private Executor f118494f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f118495g;

        b(p pVar) {
            this.f118492d = new ArrayList();
            this.f118493e = new ArrayList();
            this.f118489a = pVar;
        }

        public b a(c.a aVar) {
            List<c.a> list = this.f118493e;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public b b(f.a aVar) {
            List<f.a> list = this.f118492d;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public b c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            e(okhttp3.v.f115630k.h(str));
            return this;
        }

        public b d(URL url) {
            Objects.requireNonNull(url, "baseUrl == null");
            e(okhttp3.v.f115630k.h(url.toString()));
            return this;
        }

        public b e(okhttp3.v vVar) {
            Objects.requireNonNull(vVar, "baseUrl == null");
            if ("".equals(vVar.L().get(r0.size() - 1))) {
                this.f118491c = vVar;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + vVar);
        }

        public t f() {
            if (this.f118491c == null) {
                throw new IllegalStateException("Base URL required.");
            }
            e.a b0Var = this.f118490b;
            if (b0Var == null) {
                b0Var = new b0();
            }
            e.a aVar = b0Var;
            Executor executorC = this.f118494f;
            if (executorC == null) {
                executorC = this.f118489a.c();
            }
            Executor executor = executorC;
            ArrayList arrayList = new ArrayList(this.f118493e);
            arrayList.addAll(this.f118489a.a(executor));
            ArrayList arrayList2 = new ArrayList(this.f118492d.size() + 1 + this.f118489a.e());
            arrayList2.add(new retrofit2.a());
            arrayList2.addAll(this.f118492d);
            arrayList2.addAll(this.f118489a.d());
            return new t(aVar, this.f118491c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, this.f118495g);
        }

        public List<c.a> g() {
            return this.f118493e;
        }

        public b h(e.a aVar) {
            Objects.requireNonNull(aVar, "factory == null");
            this.f118490b = aVar;
            return this;
        }

        public b i(Executor executor) {
            Objects.requireNonNull(executor, "executor == null");
            this.f118494f = executor;
            return this;
        }

        public b j(b0 b0Var) {
            Objects.requireNonNull(b0Var, "client == null");
            this.f118490b = b0Var;
            return this;
        }

        public List<f.a> k() {
            return this.f118492d;
        }

        public b l(boolean z10) {
            this.f118495g = z10;
            return this;
        }

        public b() {
            this(p.g());
        }

        b(t tVar) {
            this.f118492d = new ArrayList();
            this.f118493e = new ArrayList();
            p pVarG = p.g();
            this.f118489a = pVarG;
            this.f118490b = tVar.f118479b;
            this.f118491c = tVar.f118480c;
            int size = tVar.f118481d.size() - pVarG.e();
            for (int i10 = 1; i10 < size; i10++) {
                this.f118492d.add(tVar.f118481d.get(i10));
            }
            int size2 = tVar.f118482e.size() - this.f118489a.b();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f118493e.add(tVar.f118482e.get(i11));
            }
            this.f118494f = tVar.f118483f;
            this.f118495g = tVar.f118484g;
        }
    }
}