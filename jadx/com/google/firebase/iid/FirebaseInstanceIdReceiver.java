package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.n1;
import androidx.annotation.o0;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.m;
import com.google.firebase.messaging.m0;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes5.dex */
public final class FirebaseInstanceIdReceiver extends CloudMessagingReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f89425a = "FirebaseMessaging";

    private static Intent a(@o0 Context context, @o0 String str, @o0 Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // com.google.android.gms.cloudmessaging.CloudMessagingReceiver
    @n1
    protected int onMessageReceive(@o0 Context context, @o0 CloudMessage cloudMessage) {
        try {
            return ((Integer) Tasks.await(new m(context).i(cloudMessage.getIntent()))).intValue();
        } catch (InterruptedException | ExecutionException unused) {
            return 500;
        }
    }

    @Override // com.google.android.gms.cloudmessaging.CloudMessagingReceiver
    @n1
    protected void onNotificationDismissed(@o0 Context context, @o0 Bundle bundle) {
        Intent intentA = a(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (m0.E(intentA)) {
            m0.v(intentA);
        }
    }
}