package com.qiniu.auth;

import com.qiniu.utils.QiniuException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONObjectRet.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f94451a;

    public d() {
    }

    @Override // com.qiniu.auth.a
    public void e(byte[] bArr) {
        if (bArr == null) {
            f(new JSONObject());
            return;
        }
        try {
            f(new JSONObject(new String(bArr)));
        } catch (JSONException e10) {
            e10.printStackTrace();
            b(new QiniuException(-3, new String(bArr), e10));
        }
    }

    public abstract void f(JSONObject jSONObject);

    public d(int i10) {
        this.f94451a = i10;
    }
}