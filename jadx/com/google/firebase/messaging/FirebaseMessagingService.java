package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.Rpc;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseMessagingService extends EnhancedIntentService {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f89648m = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Rpc f89650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f89644i = "com.google.android.c2dm.intent.RECEIVE";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f89645j = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f89646k = "com.google.firebase.messaging.NEW_TOKEN";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f89647l = "token";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Queue<String> f89649n = new ArrayDeque(10);

    private boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Queue<String> queue = f89649n;
        if (queue.contains(str)) {
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        }
        if (queue.size() >= 10) {
            queue.remove();
        }
        queue.add(str);
        return false;
    }

    private void k(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.remove("androidx.content.wakelockid");
        if (p0.v(extras)) {
            p0 p0Var = new p0(extras);
            ExecutorService executorServiceF = n.f();
            try {
                if (new f(this, p0Var, executorServiceF).a()) {
                    return;
                }
                executorServiceF.shutdown();
                if (m0.E(intent)) {
                    m0.A("_nf", intent.getExtras());
                }
            } finally {
                executorServiceF.shutdown();
            }
        }
        p(new RemoteMessage(extras));
    }

    private String l(Intent intent) {
        String stringExtra = intent.getStringExtra("google.message_id");
        return stringExtra == null ? intent.getStringExtra("message_id") : stringExtra;
    }

    private Rpc m(Context context) {
        if (this.f89650h == null) {
            this.f89650h = new Rpc(context.getApplicationContext());
        }
        return this.f89650h;
    }

    private void n(Intent intent) {
        if (!j(intent.getStringExtra("google.message_id"))) {
            t(intent);
        }
        m(this).messageHandled(new CloudMessage(intent));
    }

    private void t(Intent intent) {
        String stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = "gcm";
        }
        switch (stringExtra) {
            case "deleted_messages":
                o();
                break;
            case "gcm":
                m0.y(intent);
                k(intent);
                break;
            case "send_error":
                s(l(intent), new SendException(intent.getStringExtra("error")));
                break;
            case "send_event":
                q(intent.getStringExtra("google.message_id"));
                break;
        }
    }

    @androidx.annotation.m1
    static void u() {
        f89649n.clear();
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    protected Intent e(Intent intent) {
        return b1.b().c();
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    public void f(Intent intent) {
        String action = intent.getAction();
        if ("com.google.android.c2dm.intent.RECEIVE".equals(action) || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(action)) {
            n(intent);
        } else if ("com.google.firebase.messaging.NEW_TOKEN".equals(action)) {
            r(intent.getStringExtra("token"));
        } else {
            intent.getAction();
        }
    }

    @androidx.annotation.n1
    public void o() {
    }

    @androidx.annotation.n1
    public void p(@androidx.annotation.o0 RemoteMessage remoteMessage) {
    }

    @androidx.annotation.n1
    public void q(@androidx.annotation.o0 String str) {
    }

    @androidx.annotation.n1
    public void r(@androidx.annotation.o0 String str) {
    }

    @androidx.annotation.n1
    public void s(@androidx.annotation.o0 String str, @androidx.annotation.o0 Exception exc) {
    }

    @androidx.annotation.m1
    void v(Rpc rpc) {
        this.f89650h = rpc;
    }
}