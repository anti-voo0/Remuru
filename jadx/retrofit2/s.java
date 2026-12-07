package retrofit2;

import java.util.Objects;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.g0;
import retrofit2.m;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes8.dex */
public final class s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0 f118475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.h
    private final T f118476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.h
    private final g0 f118477c;

    private s(f0 f0Var, @tb.h T t10, @tb.h g0 g0Var) {
        this.f118475a = f0Var;
        this.f118476b = t10;
        this.f118477c = g0Var;
    }

    public static <T> s<T> c(int i10, g0 g0Var) {
        Objects.requireNonNull(g0Var, "body == null");
        if (i10 < 400) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("code < 400: ", i10));
        }
        f0.a aVar = new f0.a();
        aVar.b(new m.c(g0Var.h(), g0Var.g()));
        aVar.g(i10);
        aVar.y("Response.error()");
        aVar.B(c0.HTTP_1_1);
        aVar.E(new d0.a().B("http://localhost/").b());
        return d(g0Var, aVar.c());
    }

    public static <T> s<T> d(g0 g0Var, f0 f0Var) {
        Objects.requireNonNull(g0Var, "body == null");
        Objects.requireNonNull(f0Var, "rawResponse == null");
        if (f0Var.z3()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new s<>(f0Var, null, g0Var);
    }

    public static <T> s<T> j(int i10, @tb.h T t10) {
        if (i10 < 200 || i10 >= 300) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("code < 200 or >= 300: ", i10));
        }
        f0.a aVar = new f0.a();
        aVar.g(i10);
        aVar.y("Response.success()");
        aVar.B(c0.HTTP_1_1);
        aVar.E(new d0.a().B("http://localhost/").b());
        return m(t10, aVar.c());
    }

    public static <T> s<T> k(@tb.h T t10) {
        f0.a aVar = new f0.a();
        aVar.g(200);
        aVar.y("OK");
        aVar.B(c0.HTTP_1_1);
        aVar.E(new d0.a().B("http://localhost/").b());
        return m(t10, aVar.c());
    }

    public static <T> s<T> l(@tb.h T t10, okhttp3.u uVar) {
        Objects.requireNonNull(uVar, "headers == null");
        f0.a aVar = new f0.a();
        aVar.g(200);
        aVar.y("OK");
        aVar.B(c0.HTTP_1_1);
        aVar.w(uVar);
        aVar.E(new d0.a().B("http://localhost/").b());
        return m(t10, aVar.c());
    }

    public static <T> s<T> m(@tb.h T t10, f0 f0Var) {
        Objects.requireNonNull(f0Var, "rawResponse == null");
        if (f0Var.z3()) {
            return new s<>(f0Var, t10, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    @tb.h
    public T a() {
        return this.f118476b;
    }

    public int b() {
        return this.f118475a.y();
    }

    @tb.h
    public g0 e() {
        return this.f118477c;
    }

    public okhttp3.u f() {
        return this.f118475a.L();
    }

    public boolean g() {
        return this.f118475a.z3();
    }

    public String h() {
        return this.f118475a.P();
    }

    public f0 i() {
        return this.f118475a;
    }

    public String toString() {
        return this.f118475a.toString();
    }
}