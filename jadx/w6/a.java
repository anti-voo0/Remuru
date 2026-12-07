package w6;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.m1;
import androidx.core.content.e;
import o6.c;

/* JADX INFO: compiled from: DataCollectionConfigStorage.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f119423e = "com.google.firebase.common.prefs:";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m1
    public static final String f119424f = "firebase_data_collection_default_enabled";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f119425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f119426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f119427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f119428d;

    public a(Context context, String str, c cVar) {
        Context contextCreateDeviceProtectedStorageContext = e.createDeviceProtectedStorageContext(context);
        this.f119425a = contextCreateDeviceProtectedStorageContext;
        this.f119426b = contextCreateDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f119427c = cVar;
        this.f119428d = c();
    }

    private static Context a(Context context) {
        return e.createDeviceProtectedStorageContext(context);
    }

    private boolean c() {
        return this.f119426b.contains("firebase_data_collection_default_enabled") ? this.f119426b.getBoolean("firebase_data_collection_default_enabled", true) : d();
    }

    private boolean d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f119425a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f119425a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    private synchronized void f(boolean z10) {
        if (this.f119428d != z10) {
            this.f119428d = z10;
            this.f119427c.a(new o6.a<>(com.google.firebase.c.class, new com.google.firebase.c(z10)));
        }
    }

    public synchronized boolean b() {
        return this.f119428d;
    }

    public synchronized void e(Boolean bool) {
        try {
            if (bool == null) {
                this.f119426b.edit().remove("firebase_data_collection_default_enabled").apply();
                f(d());
            } else {
                boolean zEquals = Boolean.TRUE.equals(bool);
                this.f119426b.edit().putBoolean("firebase_data_collection_default_enabled", zEquals).apply();
                f(zEquals);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}