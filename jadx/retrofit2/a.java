package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import okhttp3.e0;
import okhttp3.g0;
import retrofit2.f;

/* JADX INFO: compiled from: BuiltInConverters.java */
/* JADX INFO: loaded from: classes8.dex */
final class a extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f118297a = true;

    /* JADX INFO: renamed from: retrofit2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class C1307a implements retrofit2.f<g0, g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C1307a f118298a = new C1307a();

        C1307a() {
        }

        @Override // retrofit2.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g0 a(g0 g0Var) throws IOException {
            try {
                return x.a(g0Var);
            } finally {
                g0Var.close();
            }
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class b implements retrofit2.f<e0, e0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f118299a = new b();

        b() {
        }

        @Override // retrofit2.f
        public e0 a(e0 e0Var) throws IOException {
            return e0Var;
        }

        public e0 b(e0 e0Var) {
            return e0Var;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class c implements retrofit2.f<g0, g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f118300a = new c();

        c() {
        }

        @Override // retrofit2.f
        public g0 a(g0 g0Var) throws IOException {
            return g0Var;
        }

        public g0 b(g0 g0Var) {
            return g0Var;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class d implements retrofit2.f<Object, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f118301a = new d();

        d() {
        }

        @Override // retrofit2.f
        public String a(Object obj) throws IOException {
            return obj.toString();
        }

        public String b(Object obj) {
            return obj.toString();
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class e implements retrofit2.f<g0, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f118302a = new e();

        e() {
        }

        @Override // retrofit2.f
        public Unit a(g0 g0Var) throws IOException {
            g0Var.close();
            return Unit.f107790a;
        }

        public Unit b(g0 g0Var) {
            g0Var.close();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BuiltInConverters.java */
    static final class f implements retrofit2.f<g0, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f118303a = new f();

        f() {
        }

        @Override // retrofit2.f
        public Void a(g0 g0Var) throws IOException {
            g0Var.close();
            return null;
        }

        public Void b(g0 g0Var) {
            g0Var.close();
            return null;
        }
    }

    a() {
    }

    @Override // retrofit2.f.a
    @tb.h
    public retrofit2.f<?, e0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, t tVar) {
        if (e0.class.isAssignableFrom(x.h(type))) {
            return b.f118299a;
        }
        return null;
    }

    @Override // retrofit2.f.a
    @tb.h
    public retrofit2.f<g0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
        if (type == g0.class) {
            return x.l(annotationArr, vd.w.class) ? c.f118300a : C1307a.f118298a;
        }
        if (type == Void.class) {
            return f.f118303a;
        }
        if (!this.f118297a || type != Unit.class) {
            return null;
        }
        try {
            return e.f118302a;
        } catch (NoClassDefFoundError unused) {
            this.f118297a = false;
            return null;
        }
    }
}