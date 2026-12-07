package com.github.gzuliyujiang.oaid.impl;

import android.app.KeyguardManager;
import android.content.Context;
import com.github.gzuliyujiang.oaid.OAIDException;
import java.util.Objects;

/* JADX INFO: compiled from: CooseaImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements com.github.gzuliyujiang.oaid.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KeyguardManager f77175b;

    public c(Context context) {
        this.f77174a = context;
        this.f77175b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public boolean a() {
        KeyguardManager keyguardManager;
        if (this.f77174a == null || (keyguardManager = this.f77175b) == null) {
            return false;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("isSupported", null).invoke(this.f77175b, null);
            Objects.requireNonNull(objInvoke);
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e10) {
            com.github.gzuliyujiang.oaid.g.b(e10);
            return false;
        }
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public void b(final com.github.gzuliyujiang.oaid.e getter) {
        if (this.f77174a == null || getter == null) {
            return;
        }
        KeyguardManager keyguardManager = this.f77175b;
        if (keyguardManager == null) {
            getter.b(new OAIDException("KeyguardManager not found"));
            return;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", null).invoke(this.f77175b, null);
            if (objInvoke == null) {
                throw new OAIDException("OAID obtain failed");
            }
            String string = objInvoke.toString();
            com.github.gzuliyujiang.oaid.g.b("OAID obtain success: " + string);
            getter.a(string);
        } catch (Exception e10) {
            com.github.gzuliyujiang.oaid.g.b(e10);
        }
    }
}