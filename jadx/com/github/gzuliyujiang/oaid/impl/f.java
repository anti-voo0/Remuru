package com.github.gzuliyujiang.oaid.impl;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.github.gzuliyujiang.oaid.OAIDException;
import com.github.gzuliyujiang.oaid.impl.m;
import repeackage.com.google.android.gms.ads.identifier.internal.a;

/* JADX INFO: compiled from: GmsImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class f implements com.github.gzuliyujiang.oaid.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77178a;

    /* JADX INFO: compiled from: GmsImpl.java */
    class a implements m.a {
        a() {
        }

        @Override // com.github.gzuliyujiang.oaid.impl.m.a
        public String a(IBinder service) throws OAIDException, RemoteException {
            repeackage.com.google.android.gms.ads.identifier.internal.a aVarF = a.b.F(service);
            if (aVarF.a(true)) {
                com.github.gzuliyujiang.oaid.g.b("User has disabled advertising identifier");
            }
            return aVarF.getId();
        }
    }

    public f(Context context) {
        this.f77178a = context;
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public boolean a() {
        Context context = this.f77178a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.android.vending", 0) != null;
        } catch (Exception e10) {
            com.github.gzuliyujiang.oaid.g.b(e10);
            return false;
        }
    }

    @Override // com.github.gzuliyujiang.oaid.f
    public void b(final com.github.gzuliyujiang.oaid.e getter) {
        if (this.f77178a == null || getter == null) {
            return;
        }
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        m.a(this.f77178a, intent, getter, new a());
    }
}