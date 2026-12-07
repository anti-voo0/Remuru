package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: HeaderAddStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class n2 extends r2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f71309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p1 f71311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object[] f71312f;

    public n2(Context context, r2 r2Var, p1 p1Var, String str, Object... objArr) {
        super(r2Var);
        this.f71309c = context;
        this.f71310d = str;
        this.f71311e = p1Var;
        this.f71312f = objArr;
    }

    private String d() {
        try {
            return String.format(u0.u(this.f71310d), this.f71312f);
        } catch (Throwable th) {
            th.printStackTrace();
            i1.o(th, "ofm", "gpj");
            return "";
        }
    }

    @Override // com.amap.api.col.s.r2
    protected final byte[] b(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        String strG = u0.g(bArr);
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        return u0.p("{\"pinfo\":\"" + u0.g(this.f71311e.b(u0.p(d()))) + "\",\"els\":[" + strG + "]}");
    }
}