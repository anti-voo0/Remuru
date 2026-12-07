package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: AdiuStorageModel.java */
/* JADX INFO: loaded from: classes5.dex */
public final class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f91533a = y.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static aj f91534f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f91535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f91536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f91537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f91538e;

    /* JADX INFO: compiled from: AdiuStorageModel.java */
    private static final class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<aj> f91542a;

        a(Looper looper, aj ajVar) {
            super(looper);
            this.f91542a = new WeakReference<>(ajVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            aj ajVar = this.f91542a.get();
            if (ajVar == null || message == null || (obj = message.obj) == null) {
                return;
            }
            ajVar.a((String) obj, message.what);
        }

        a(aj ajVar) {
            this.f91542a = new WeakReference<>(ajVar);
        }
    }

    private aj(Context context) {
        this.f91537d = context.getApplicationContext();
        this.f91538e = Looper.myLooper() == null ? new a(Looper.getMainLooper(), this) : new a(this);
    }

    public static aj a(Context context) {
        if (f91534f == null) {
            synchronized (aj.class) {
                try {
                    if (f91534f == null) {
                        f91534f = new aj(context);
                    }
                } finally {
                }
            }
        }
        return f91534f;
    }

    public final void b(String str) {
        List<String> list = this.f91535b;
        if (list != null) {
            list.clear();
            this.f91535b.add(str);
        }
        a(str, 273);
    }

    public final void a(String str) {
        this.f91536c = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(final String str, final int i10) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread() { // from class: com.loc.aj.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    String strB = ap.b(str);
                    if (TextUtils.isEmpty(strB)) {
                        return;
                    }
                    if ((i10 & 1) > 0) {
                        try {
                            if (Settings.System.canWrite(aj.this.f91537d)) {
                                Settings.System.putString(aj.this.f91537d.getContentResolver(), aj.this.f91536c, strB);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if ((i10 & 16) > 0) {
                        al.a(aj.this.f91537d, aj.this.f91536c, strB);
                    }
                    if ((i10 & 256) > 0) {
                        SharedPreferences.Editor editorEdit = aj.this.f91537d.getSharedPreferences(aj.f91533a, 0).edit();
                        editorEdit.putString(aj.this.f91536c, strB);
                        editorEdit.apply();
                    }
                }
            }.start();
            return;
        }
        String strB = ap.b(str);
        if (!TextUtils.isEmpty(strB)) {
            if ((i10 & 1) > 0) {
                try {
                    Settings.System.putString(this.f91537d.getContentResolver(), this.f91536c, strB);
                } catch (Exception unused) {
                }
            }
            if ((i10 & 16) > 0) {
                al.a(this.f91537d, this.f91536c, strB);
            }
            if ((i10 & 256) > 0) {
                SharedPreferences.Editor editorEdit = this.f91537d.getSharedPreferences(f91533a, 0).edit();
                editorEdit.putString(this.f91536c, strB);
                editorEdit.apply();
            }
        }
    }
}