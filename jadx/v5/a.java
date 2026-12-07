package v5;

import com.google.crypto.tink.daead.i;
import com.google.crypto.tink.hybrid.v;
import com.google.crypto.tink.prf.a0;
import com.google.crypto.tink.proto.m6;
import com.google.crypto.tink.signature.i1;
import com.google.crypto.tink.streamingaead.d0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: TinkConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final m6 f119244a = m6.fa();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final m6 f119245b = m6.fa();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final m6 f119246c = m6.fa();

    static {
        try {
            b();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    private a() {
    }

    @Deprecated
    public static void a() throws GeneralSecurityException {
        b();
    }

    public static void b() throws GeneralSecurityException {
        i.c();
        v.c();
        a0.a();
        i1.c();
        d0.c();
    }
}