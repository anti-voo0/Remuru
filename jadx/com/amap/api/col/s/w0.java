package com.amap.api.col.s;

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
/* JADX INFO: loaded from: classes3.dex */
public final class w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f71510e = u0.u("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static w0 f71511f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f71512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f71514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f71515d;

    /* JADX INFO: compiled from: AdiuStorageModel.java */
    final class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f71516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f71517b;

        a(String str, int i10) {
            this.f71516a = str;
            this.f71517b = i10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            String strH = d1.h(this.f71516a);
            if (TextUtils.isEmpty(strH)) {
                return;
            }
            if ((this.f71517b & 1) > 0) {
                try {
                    Settings.System.putString(w0.this.f71514c.getContentResolver(), w0.this.f71513b, strH);
                } catch (Exception unused) {
                }
            }
            if ((this.f71517b & 16) > 0) {
                y0.b(w0.this.f71514c, w0.this.f71513b, strH);
            }
            if ((this.f71517b & 256) > 0) {
                SharedPreferences.Editor editorEdit = w0.this.f71514c.getSharedPreferences(w0.f71510e, 0).edit();
                editorEdit.putString(w0.this.f71513b, strH);
                editorEdit.apply();
            }
        }
    }

    private w0(Context context) {
        this.f71514c = context.getApplicationContext();
        if (Looper.myLooper() == null) {
            this.f71515d = new b(Looper.getMainLooper(), this);
        } else {
            this.f71515d = new b(this);
        }
    }

    public static w0 b(Context context) {
        if (f71511f == null) {
            synchronized (w0.class) {
                try {
                    if (f71511f == null) {
                        f71511f = new w0(context);
                    }
                } finally {
                }
            }
        }
        return f71511f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void e(String str, int i10) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new a(str, i10).start();
            return;
        }
        String strH = d1.h(str);
        if (!TextUtils.isEmpty(strH)) {
            if ((i10 & 1) > 0) {
                try {
                    Settings.System.putString(this.f71514c.getContentResolver(), this.f71513b, strH);
                } catch (Exception unused) {
                }
            }
            if ((i10 & 16) > 0) {
                y0.b(this.f71514c, this.f71513b, strH);
            }
            if ((i10 & 256) > 0) {
                SharedPreferences.Editor editorEdit = this.f71514c.getSharedPreferences(f71510e, 0).edit();
                editorEdit.putString(this.f71513b, strH);
                editorEdit.apply();
            }
        }
    }

    public final void d(String str) {
        this.f71513b = str;
    }

    public final void g(String str) {
        List<String> list = this.f71512a;
        if (list != null) {
            list.clear();
            this.f71512a.add(str);
        }
        e(str, 273);
    }

    /* JADX INFO: compiled from: AdiuStorageModel.java */
    private static final class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<w0> f71519a;

        b(w0 w0Var) {
            this.f71519a = new WeakReference<>(w0Var);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            w0 w0Var = this.f71519a.get();
            if (w0Var == null || message == null || (obj = message.obj) == null) {
                return;
            }
            w0Var.e((String) obj, message.what);
        }

        b(Looper looper, w0 w0Var) {
            super(looper);
            this.f71519a = new WeakReference<>(w0Var);
        }
    }
}