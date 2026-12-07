package com.amap.api.col.s;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: UpdateDataStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    r2 f71397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f71398b = null;

    r2() {
    }

    public final byte[] a() throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        r2 r2Var = this;
        while (true) {
            byte[] bArrB = r2Var.b(r2Var.f71398b);
            r2Var = r2Var.f71397a;
            if (r2Var == null) {
                return bArrB;
            }
            r2Var.f71398b = bArrB;
        }
    }

    protected abstract byte[] b(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException;

    public void c(byte[] bArr) {
    }

    r2(r2 r2Var) {
        this.f71397a = r2Var;
    }
}