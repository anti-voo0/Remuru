package x5;

import com.google.crypto.tink.internal.s0;
import com.google.crypto.tink.w1;
import java.security.MessageDigest;
import y5.j;

/* JADX INFO: compiled from: SecretBytes.java */
/* JADX INFO: loaded from: classes5.dex */
@j
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f119659a;

    private c(a bytes) {
        this.f119659a = bytes;
    }

    public static c a(byte[] value, w1 access) {
        if (access != null) {
            return new c(a.a(value));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    public static c c(int length) {
        return new c(a.a(s0.d(length)));
    }

    public boolean b(c other) {
        return MessageDigest.isEqual(this.f119659a.d(), other.f119659a.d());
    }

    public int d() {
        return this.f119659a.c();
    }

    public byte[] e(w1 access) {
        if (access != null) {
            return this.f119659a.d();
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}