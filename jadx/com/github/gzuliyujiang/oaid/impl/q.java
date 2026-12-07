package com.github.gzuliyujiang.oaid.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import com.github.gzuliyujiang.oaid.OAIDException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: XiaomiImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class q implements com.github.gzuliyujiang.oaid.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f77200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f77201c;

    @SuppressLint({"PrivateApi"})
    public q(Context context) {
        this.f77199a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f77200b = cls;
            this.f77201c = cls.newInstance();
        } catch (Exception e10) {
            com.github.gzuliyujiang.oaid.g.b(e10);
        }
    }

    private String c() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return (String) this.f77200b.getMethod("getOAID", Context.class).invoke(this.f77201c, this.f77199a);
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public boolean a() {
        return this.f77201c != null;
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public void b(final com.github.gzuliyujiang.oaid.e getter) {
        if (this.f77199a == null || getter == null) {
            return;
        }
        if (this.f77200b == null || this.f77201c == null) {
            getter.b(new OAIDException("Xiaomi IdProvider not exists"));
            return;
        }
        try {
            String strC = c();
            if (strC == null || strC.length() == 0) {
                throw new OAIDException("OAID query failed");
            }
            com.github.gzuliyujiang.oaid.g.b("OAID query success: ".concat(strC));
            getter.a(strC);
        } catch (Exception e10) {
            com.github.gzuliyujiang.oaid.g.b(e10);
            getter.b(e10);
        }
    }
}