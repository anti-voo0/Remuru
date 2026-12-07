package androidx.core.net;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.b1;
import androidx.annotation.c1;
import androidx.annotation.w0;
import androidx.annotation.x0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: ConnectivityManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f43194a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f43195b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f43196c = 3;

    /* JADX INFO: renamed from: androidx.core.net.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConnectivityManagerCompat.java */
    @x0(24)
    static class C0346a {
        private C0346a() {
        }

        static int a(ConnectivityManager connectivityManager) {
            return connectivityManager.getRestrictBackgroundStatus();
        }
    }

    /* JADX INFO: compiled from: ConnectivityManagerCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private a() {
    }

    @SuppressLint({"ReferencesDeprecated"})
    @b1("android.permission.ACCESS_NETWORK_STATE")
    public static NetworkInfo a(ConnectivityManager connectivityManager, Intent intent) {
        NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
        if (networkInfo != null) {
            return connectivityManager.getNetworkInfo(networkInfo.getType());
        }
        return null;
    }

    public static int b(ConnectivityManager connectivityManager) {
        return connectivityManager.getRestrictBackgroundStatus();
    }

    @w0(expression = "cm.isActiveNetworkMetered()")
    @b1("android.permission.ACCESS_NETWORK_STATE")
    @Deprecated
    public static boolean c(ConnectivityManager connectivityManager) {
        return connectivityManager.isActiveNetworkMetered();
    }
}