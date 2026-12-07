package org.objectweb.asm;

/* JADX INFO: loaded from: classes7.dex */
public final class MethodTooLargeException extends IndexOutOfBoundsException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f117280e = 6807380416709738314L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f117281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f117282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f117283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f117284d;

    /* JADX WARN: Illegal instructions before constructor call */
    public MethodTooLargeException(String str, String str2, String str3, int i10) {
        StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("Method too large: ", str, ".", str2, " ");
        sbA.append(str3);
        super(sbA.toString());
        this.f117281a = str;
        this.f117282b = str2;
        this.f117283c = str3;
        this.f117284d = i10;
    }

    public String a() {
        return this.f117281a;
    }

    public int b() {
        return this.f117284d;
    }

    public String c() {
        return this.f117283c;
    }

    public String d() {
        return this.f117282b;
    }
}