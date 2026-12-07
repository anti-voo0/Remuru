package androidx.core.content;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.m1;
import androidx.core.app.unusedapprestrictions.a;
import androidx.core.app.unusedapprestrictions.b;

/* JADX INFO: compiled from: UnusedAppRestrictionsBackportServiceConnection.java */
/* JADX INFO: loaded from: classes2.dex */
class l0 implements ServiceConnection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.concurrent.futures.g<Integer> f42736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f42737c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m1
    androidx.core.app.unusedapprestrictions.b f42735a = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f42738d = false;

    /* JADX INFO: compiled from: UnusedAppRestrictionsBackportServiceConnection.java */
    class a extends a.b {
        a() {
        }

        @Override // androidx.core.app.unusedapprestrictions.a
        public void u(boolean z10, boolean z11) throws RemoteException {
            if (!z10) {
                l0.this.f42736b.p(0);
            } else if (z11) {
                l0.this.f42736b.p(3);
            } else {
                l0.this.f42736b.p(2);
            }
        }
    }

    l0(Context context) {
        this.f42737c = context;
    }

    private androidx.core.app.unusedapprestrictions.a c() {
        return new a();
    }

    public void a(androidx.concurrent.futures.g<Integer> gVar) {
        if (this.f42738d) {
            throw new IllegalStateException("Each UnusedAppRestrictionsBackportServiceConnection can only be bound once.");
        }
        this.f42738d = true;
        this.f42736b = gVar;
        this.f42737c.bindService(new Intent("android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService").setPackage(g0.b(this.f42737c.getPackageManager())), this, 1);
    }

    public void b() {
        if (!this.f42738d) {
            throw new IllegalStateException("bindService must be called before unbind");
        }
        this.f42738d = false;
        this.f42737c.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        androidx.core.app.unusedapprestrictions.b bVarF = b.AbstractBinderC0331b.F(iBinder);
        this.f42735a = bVarF;
        try {
            bVarF.x(new a());
        } catch (RemoteException unused) {
            this.f42736b.p(0);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f42735a = null;
    }
}