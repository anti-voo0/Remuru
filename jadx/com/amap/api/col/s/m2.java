package com.amap.api.col.s;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: EncryptRsaDataStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m2 extends r2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p1 f71280c;

    public m2() {
        this.f71280c = new r1();
    }

    @Override // com.amap.api.col.s.r2
    protected final byte[] b(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        return this.f71280c.b(bArr);
    }

    public m2(r2 r2Var) {
        super(r2Var);
        this.f71280c = new r1();
    }
}