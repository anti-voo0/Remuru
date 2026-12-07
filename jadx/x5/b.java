package x5;

import com.google.crypto.tink.w1;
import java.math.BigInteger;
import java.security.MessageDigest;
import y5.j;

/* JADX INFO: compiled from: SecretBigInteger.java */
/* JADX INFO: loaded from: classes5.dex */
@j
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BigInteger f119658a;

    private b(BigInteger value) {
        this.f119658a = value;
    }

    public static b b(BigInteger value, w1 access) {
        if (access != null) {
            return new b(value);
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    public boolean a(b other) {
        return MessageDigest.isEqual(this.f119658a.toByteArray(), other.f119658a.toByteArray());
    }

    public BigInteger c(w1 access) {
        if (access != null) {
            return this.f119658a;
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}