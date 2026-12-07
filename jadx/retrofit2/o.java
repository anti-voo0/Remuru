package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import okhttp3.e0;
import okhttp3.y;

/* JADX INFO: compiled from: ParameterHandler.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class o<T> {

    /* JADX INFO: compiled from: ParameterHandler.java */
    class a extends o<Iterable<T>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, @tb.h Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                o.this.a(qVar, it.next());
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    class b extends o<Object> {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.o
        void a(retrofit2.q qVar, @tb.h Object obj) throws IOException {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i10 = 0; i10 < length; i10++) {
                o.this.a(qVar, Array.get(obj, i10));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class c<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f118376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f118377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.f<T, e0> f118378c;

        c(Method method, int i10, retrofit2.f<T, e0> fVar) {
            this.f118376a = method;
            this.f118377b = i10;
            this.f118378c = fVar;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, @tb.h T t10) {
            if (t10 == null) {
                throw x.o(this.f118376a, this.f118377b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                qVar.l((e0) this.f118378c.a(t10));
            } catch (IOException e10) {
                throw x.p(this.f118376a, e10, this.f118377b, "Unable to convert " + t10 + " to RequestBody", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class d<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f118379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final retrofit2.f<T, String> f118380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f118381c;

        d(String str, retrofit2.f<T, String> fVar, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f118379a = str;
            this.f118380b = fVar;
            this.f118381c = z10;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, @tb.h T t10) throws IOException {
            String str;
            if (t10 == null || (str = (String) this.f118380b.a(t10)) == null) {
                return;
            }
            qVar.a(this.f118379a, str, this.f118381c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class e<T> extends o<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f118382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f118383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.f<T, String> f118384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f118385d;

        e(Method method, int i10, retrofit2.f<T, String> fVar, boolean z10) {
            this.f118382a = method;
            this.f118383b = i10;
            this.f118384c = fVar;
            this.f118385d = z10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, @tb.h Map<String, T> map) throws IOException {
            if (map == null) {
                throw x.o(this.f118382a, this.f118383b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw x.o(this.f118382a, this.f118383b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw x.o(this.f118382a, this.f118383b, android.support.v4.media.d.a("Field map contained null value for key '", key, "'."), new Object[0]);
                }
                String str = (String) this.f118384c.a(value);
                if (str == null) {
                    throw x.o(this.f118382a, this.f118383b, "Field map value '" + value + "' converted to null by " + this.f118384c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                qVar.a(key, str, this.f118385d);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class f<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f118386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final retrofit2.f<T, String> f118387b;

        f(String str, retrofit2.f<T, String> fVar) {
            Objects.requireNonNull(str, "name == null");
            this.f118386a = str;
            this.f118387b = fVar;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, @tb.h T t10) throws IOException {
            String str;
            if (t10 == null || (str = (String) this.f118387b.a(t10)) == null) {
                return;
            }
            qVar.b(this.f118386a, str);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class g<T> extends o<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f118388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f118389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.f<T, String> f118390c;

        g(Method method, int i10, retrofit2.f<T, String> fVar) {
            this.f118388a = method;
            this.f118389b = i10;
            this.f118390c = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, @tb.h Map<String, T> map) throws IOException {
            if (map == null) {
                throw x.o(this.f118388a, this.f118389b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw x.o(this.f118388a, this.f118389b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw x.o(this.f118388a, this.f118389b, android.support.v4.media.d.a("Header map contained null value for key '", key, "'."), new Object[0]);
                }
                qVar.b(key, (String) this.f118390c.a(value));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class h extends o<okhttp3.u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f118391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f118392b;

        h(Method method, int i10) {
            this.f118391a = method;
            this.f118392b = i10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, @tb.h okhttp3.u uVar) {
            if (uVar == null) {
                throw x.o(this.f118391a, this.f118392b, "Headers parameter must not be null.", new Object[0]);
            }
            qVar.c(uVar);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class i<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f118393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f118394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final okhttp3.u f118395c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.f<T, e0> f118396d;

        i(Method method, int i10, okhttp3.u uVar, retrofit2.f<T, e0> fVar) {
            this.f118393a = method;
            this.f118394b = i10;
            this.f118395c = uVar;
            this.f118396d = fVar;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, @tb.h T t10) {
            if (t10 == null) {
                return;
            }
            try {
                qVar.d(this.f118395c, (e0) this.f118396d.a(t10));
            } catch (IOException e10) {
                throw x.o(this.f118393a, this.f118394b, "Unable to convert " + t10 + " to RequestBody", e10);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class j<T> extends o<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f118397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f118398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.f<T, e0> f118399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f118400d;

        j(Method method, int i10, retrofit2.f<T, e0> fVar, String str) {
            this.f118397a = method;
            this.f118398b = i10;
            this.f118399c = fVar;
            this.f118400d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, @tb.h Map<String, T> map) throws IOException {
            if (map == null) {
                throw x.o(this.f118397a, this.f118398b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw x.o(this.f118397a, this.f118398b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw x.o(this.f118397a, this.f118398b, android.support.v4.media.d.a("Part map contained null value for key '", key, "'."), new Object[0]);
                }
                qVar.d(okhttp3.u.f115627b.j("Content-Disposition", android.support.v4.media.d.a("form-data; name=\"", key, "\""), "Content-Transfer-Encoding", this.f118400d), (e0) this.f118399c.a(value));
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class k<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f118401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f118402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f118403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final retrofit2.f<T, String> f118404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f118405e;

        k(Method method, int i10, String str, retrofit2.f<T, String> fVar, boolean z10) {
            this.f118401a = method;
            this.f118402b = i10;
            Objects.requireNonNull(str, "name == null");
            this.f118403c = str;
            this.f118404d = fVar;
            this.f118405e = z10;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, @tb.h T t10) throws IOException {
            if (t10 == null) {
                throw x.o(this.f118401a, this.f118402b, android.support.v4.media.c.a(new StringBuilder("Path parameter \""), this.f118403c, "\" value must not be null."), new Object[0]);
            }
            qVar.f(this.f118403c, (String) this.f118404d.a(t10), this.f118405e);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class l<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f118406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final retrofit2.f<T, String> f118407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f118408c;

        l(String str, retrofit2.f<T, String> fVar, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f118406a = str;
            this.f118407b = fVar;
            this.f118408c = z10;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, @tb.h T t10) throws IOException {
            String str;
            if (t10 == null || (str = (String) this.f118407b.a(t10)) == null) {
                return;
            }
            qVar.g(this.f118406a, str, this.f118408c);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class m<T> extends o<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f118409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f118410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final retrofit2.f<T, String> f118411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f118412d;

        m(Method method, int i10, retrofit2.f<T, String> fVar, boolean z10) {
            this.f118409a = method;
            this.f118410b = i10;
            this.f118411c = fVar;
            this.f118412d = z10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, @tb.h Map<String, T> map) throws IOException {
            if (map == null) {
                throw x.o(this.f118409a, this.f118410b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw x.o(this.f118409a, this.f118410b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw x.o(this.f118409a, this.f118410b, android.support.v4.media.d.a("Query map contained null value for key '", key, "'."), new Object[0]);
                }
                String str = (String) this.f118411c.a(value);
                if (str == null) {
                    throw x.o(this.f118409a, this.f118410b, "Query map value '" + value + "' converted to null by " + this.f118411c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                qVar.g(key, str, this.f118412d);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class n<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final retrofit2.f<T, String> f118413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f118414b;

        n(retrofit2.f<T, String> fVar, boolean z10) {
            this.f118413a = fVar;
            this.f118414b = z10;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, @tb.h T t10) throws IOException {
            if (t10 == null) {
                return;
            }
            qVar.g((String) this.f118413a.a(t10), null, this.f118414b);
        }
    }

    /* JADX INFO: renamed from: retrofit2.o$o, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class C1310o extends o<y.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C1310o f118415a = new C1310o();

        private C1310o() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.o
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(retrofit2.q qVar, @tb.h y.c cVar) {
            if (cVar != null) {
                qVar.e(cVar);
            }
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class p extends o<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f118416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f118417b;

        p(Method method, int i10) {
            this.f118416a = method;
            this.f118417b = i10;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, @tb.h Object obj) {
            if (obj == null) {
                throw x.o(this.f118416a, this.f118417b, "@Url parameter is null.", new Object[0]);
            }
            qVar.m(obj);
        }
    }

    /* JADX INFO: compiled from: ParameterHandler.java */
    static final class q<T> extends o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<T> f118418a;

        q(Class<T> cls) {
            this.f118418a = cls;
        }

        @Override // retrofit2.o
        void a(retrofit2.q qVar, @tb.h T t10) {
            qVar.h(this.f118418a, t10);
        }
    }

    o() {
    }

    abstract void a(retrofit2.q qVar, @tb.h T t10) throws IOException;

    final o<Object> b() {
        return new b();
    }

    final o<Iterable<T>> c() {
        return new a();
    }
}