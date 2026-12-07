package retrofit2;

import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class HttpException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f118294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f118295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient s<?> f118296c;

    public HttpException(s<?> sVar) {
        super(b(sVar));
        this.f118294a = sVar.b();
        this.f118295b = sVar.h();
        this.f118296c = sVar;
    }

    private static String b(s<?> sVar) {
        Objects.requireNonNull(sVar, "response == null");
        return "HTTP " + sVar.b() + " " + sVar.h();
    }

    public int a() {
        return this.f118294a;
    }

    public String c() {
        return this.f118295b;
    }

    @tb.h
    public s<?> d() {
        return this.f118296c;
    }
}