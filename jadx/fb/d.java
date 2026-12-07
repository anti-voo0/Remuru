package fb;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.sand.oaid.tool.OAIDException;

/* JADX INFO: loaded from: classes7.dex */
public class d implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f96733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final eb.a f96734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final eb.c f96735c;

    private d(Context context, eb.a aVar, eb.c cVar) {
        if (context instanceof Application) {
            this.f96733a = context;
        } else {
            this.f96733a = context.getApplicationContext();
        }
        this.f96734b = aVar;
        this.f96735c = cVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.oaid.tool.OAIDException */
    private void a(Intent intent) throws OAIDException {
        try {
            if (!this.f96733a.bindService(intent, this, 1)) {
                throw new OAIDException("Service binding failed");
            }
            b.b("Service has been bound: " + intent);
        } catch (Exception e10) {
            this.f96734b.b(e10);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.oaid.tool.OAIDException */
    public static void b(Context context, Intent intent, eb.a aVar, eb.c cVar) throws OAIDException {
        new d(context, aVar, cVar).a(intent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.oaid.tool.OAIDException */
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws OAIDException {
        String strB;
        String strA;
        String strC;
        b.b("Service has been connected: " + componentName.getClassName());
        try {
            strC = this.f96735c.c(iBinder);
        } catch (Exception e10) {
            b.b(e10);
            this.f96734b.b(e10);
        }
        if (!e.a(strC)) {
            throw new OAIDException("OAID acquire failed");
        }
        b.b("OAID acquire success: " + strC);
        this.f96734b.a(strC);
        try {
            strA = this.f96735c.a(iBinder);
        } catch (Exception e11) {
            b.b(e11);
            this.f96734b.d(e11);
        }
        if (strA == null || strA.length() == 0) {
            throw new OAIDException("VAID acquire failed");
        }
        b.b("VAID acquire success: ".concat(strA));
        this.f96734b.e(strA);
        try {
            strB = this.f96735c.b(iBinder);
        } catch (Exception e12) {
            b.b(e12);
            this.f96734b.f(e12);
        }
        if (strB == null || strB.length() == 0) {
            throw new OAIDException("AAID acquire failed");
        }
        b.b("AAID acquire success: ".concat(strB));
        this.f96734b.c(strB);
        try {
            this.f96733a.unbindService(this);
            b.b("Service has been unbound: " + componentName.getClassName());
        } catch (Exception e13) {
            b.b(e13);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        b.b("Service has been disconnected: " + componentName.getClassName());
    }
}