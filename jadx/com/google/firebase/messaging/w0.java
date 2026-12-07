package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: compiled from: ProxyNotificationPreferences.java */
/* JADX INFO: loaded from: classes5.dex */
final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f90066a = "com.google.firebase.messaging";

    private w0() {
    }

    private static SharedPreferences b(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    @androidx.annotation.n1
    static boolean c(Context context) {
        return b(context).getBoolean("proxy_notification_initialized", false);
    }

    @androidx.annotation.n1
    static boolean d(SharedPreferences sharedPreferences, boolean z10) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z10;
    }

    @androidx.annotation.n1
    static void e(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = b(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z10);
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @androidx.annotation.n1
    public static void f(final Context context, i0 i0Var, final boolean z10) {
        if (PlatformVersion.isAtLeastQ() && !d(b(context), z10)) {
            i0Var.k(z10).addOnSuccessListener(new androidx.media3.exoplayer.dash.offline.b(), new OnSuccessListener() { // from class: com.google.firebase.messaging.v0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    w0.g(context, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @androidx.annotation.n1
    public static void g(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = b(context).edit();
        editorEdit.putBoolean("proxy_retention", z10);
        editorEdit.apply();
    }
}