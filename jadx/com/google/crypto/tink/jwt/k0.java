package com.google.crypto.tink.jwt;

/* JADX INFO: compiled from: JwtNames.java */
/* JADX INFO: loaded from: classes5.dex */
final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f86162a = "iss";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f86163b = "sub";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f86164c = "aud";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f86165d = "exp";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f86166e = "nbf";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f86167f = "iat";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f86168g = "jti";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f86169h = "alg";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f86170i = "kid";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f86171j = "typ";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f86172k = "crit";

    private k0() {
    }

    static boolean a(String name) {
        return name.equals("iss") || name.equals("sub") || name.equals("aud") || name.equals("exp") || name.equals("nbf") || name.equals("iat") || name.equals("jti");
    }

    static void b(String name) {
        if (a(name)) {
            throw new IllegalArgumentException(String.format("claim '%s' is invalid because it's a registered name; use the corresponding setter method.", name));
        }
    }
}