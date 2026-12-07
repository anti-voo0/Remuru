package com.google.crypto.tink;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.l5;
import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.proto.r5;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes5.dex */
final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f85572a = Charset.forName("UTF-8");

    private b2() {
    }

    public static r5.c a(q5.c key) {
        r5.c.a aVarGa = r5.c.ga();
        aVarGa.z9(key.w7().r());
        aVarGa.x9(key.getStatus());
        aVarGa.v9(key.e0());
        aVarGa.u9(key.E1());
        return aVarGa.build();
    }

    public static r5 b(q5 keyset) {
        r5.b bVarHa = r5.ha();
        bVarHa.A9(keyset.h2());
        Iterator<q5.c> it = keyset.b7().iterator();
        while (it.hasNext()) {
            bVarHa.u9(a(it.next()));
        }
        return bVarHa.build();
    }

    public static byte[] c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static void d(q5.c key) throws GeneralSecurityException {
        if (!key.s2()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(key.E1())));
        }
        if (key.e0() == e6.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(key.E1())));
        }
        if (key.getStatus() == l5.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(key.E1())));
        }
    }

    public static void e(q5 keyset) throws GeneralSecurityException {
        int iH2 = keyset.h2();
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = true;
        for (q5.c cVar : keyset.b7()) {
            if (cVar.getStatus() == l5.ENABLED) {
                d(cVar);
                if (cVar.E1() == iH2) {
                    if (z10) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z10 = true;
                }
                if (cVar.w7().h6() != j5.c.ASYMMETRIC_PUBLIC) {
                    z11 = false;
                }
                i10++;
            }
        }
        if (i10 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z10 && !z11) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}