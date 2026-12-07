package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Store.java */
/* JADX INFO: loaded from: classes5.dex */
class e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f89848b = "|T|";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f89849c = "*";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f89850d = "com.google.android.gms.appid";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f89851e = "com.google.android.gms.appid-no-backup";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SharedPreferences f89852a;

    /* JADX INFO: compiled from: Store.java */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f89853d = "token";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f89854e = "appVersion";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f89855f = "timestamp";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f89856g = TimeUnit.DAYS.toMillis(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f89857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f89858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f89859c;

        private a(String str, String str2, long j10) {
            this.f89857a = str;
            this.f89858b = str2;
            this.f89859c = j10;
        }

        static String a(String str, String str2, long j10) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j10);
                return jSONObject.toString();
            } catch (JSONException e10) {
                e10.toString();
                return null;
            }
        }

        static a c(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new a(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new a(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
            } catch (JSONException e10) {
                e10.toString();
                return null;
            }
        }

        boolean b(String str) {
            return System.currentTimeMillis() > this.f89859c + f89856g || !str.equals(this.f89858b);
        }
    }

    public e1(Context context) {
        this.f89852a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        a(context, "com.google.android.gms.appid-no-backup");
    }

    private void a(Context context, String str) {
        File file = new File(androidx.core.content.e.getNoBackupFilesDir(context), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || f()) {
                return;
            }
            c();
        } catch (IOException e10) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                e10.getMessage();
            }
        }
    }

    private String b(String str, String str2) {
        return str + "|T|" + str2 + "|*";
    }

    public synchronized void c() {
        this.f89852a.edit().clear().commit();
    }

    public synchronized void d(String str, String str2) {
        String strB = b(str, str2);
        SharedPreferences.Editor editorEdit = this.f89852a.edit();
        editorEdit.remove(strB);
        editorEdit.commit();
    }

    public synchronized a e(String str, String str2) {
        return a.c(this.f89852a.getString(b(str, str2), null));
    }

    public synchronized boolean f() {
        return this.f89852a.getAll().isEmpty();
    }

    public synchronized void g(String str, String str2, String str3, String str4) {
        String strA = a.a(str3, str4, System.currentTimeMillis());
        if (strA == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f89852a.edit();
        editorEdit.putString(b(str, str2), strA);
        editorEdit.commit();
    }
}