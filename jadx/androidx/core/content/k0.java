package androidx.core.content;

import android.os.RemoteException;
import androidx.annotation.c1;

/* JADX INFO: compiled from: UnusedAppRestrictionsBackportCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.core.app.unusedapprestrictions.a f42700a;

    @c1({c1.a.LIBRARY})
    public k0(androidx.core.app.unusedapprestrictions.a aVar) {
        this.f42700a = aVar;
    }

    public void a(boolean z10, boolean z11) throws RemoteException {
        this.f42700a.u(z10, z11);
    }
}