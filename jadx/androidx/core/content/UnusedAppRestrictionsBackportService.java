package androidx.core.content;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.core.app.unusedapprestrictions.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42679b = "android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b.AbstractBinderC0331b f42680a = new a();

    class a extends b.AbstractBinderC0331b {
        a() {
        }

        @Override // androidx.core.app.unusedapprestrictions.b
        public void x(androidx.core.app.unusedapprestrictions.a aVar) throws RemoteException {
            if (aVar == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.a(new k0(aVar));
        }
    }

    protected abstract void a(k0 k0Var);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f42680a;
    }
}