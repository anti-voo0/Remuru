package androidx.core.app;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.w0;

/* JADX INFO: compiled from: BundleCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class n {
    private n() {
    }

    @w0(expression = "bundle.getBinder(key)")
    @Deprecated
    public static IBinder a(Bundle bundle, String str) {
        return bundle.getBinder(str);
    }

    @w0(expression = "bundle.putBinder(key, binder)")
    @Deprecated
    public static void b(Bundle bundle, String str, IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}