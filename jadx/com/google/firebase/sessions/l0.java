package com.google.firebase.sessions;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Messenger;
import android.os.Process;
import android.util.Log;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionLifecycleServiceBinder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/google/firebase/sessions/l0;", "Lcom/google/firebase/sessions/k0;", "Lcom/google/firebase/g;", "firebaseApp", "<init>", "(Lcom/google/firebase/g;)V", "Landroid/content/Context;", "appContext", "Landroid/content/ServiceConnection;", "serviceConnection", "", "b", "(Landroid/content/Context;Landroid/content/ServiceConnection;)Ljava/lang/Object;", "Landroid/os/Messenger;", "callback", "", "a", "(Landroid/os/Messenger;Landroid/content/ServiceConnection;)V", "Lcom/google/firebase/g;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class l0 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final com.google.firebase.g f90328a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @Deprecated
    public static final String f90327c = "LifecycleServiceBinder";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final a f90326b = new a();

    /* JADX INFO: compiled from: SessionLifecycleServiceBinder.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/sessions/l0$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public l0(@qd.l com.google.firebase.g firebaseApp) {
        Intrinsics.p(firebaseApp, "firebaseApp");
        this.f90328a = firebaseApp;
    }

    private final Object b(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
            return Unit.f107790a;
        } catch (IllegalArgumentException e10) {
            return Integer.valueOf(Log.w("LifecycleServiceBinder", "Session lifecycle service binding failed.", e10));
        }
    }

    @Override // com.google.firebase.sessions.k0
    public void a(@qd.l Messenger callback, @qd.l ServiceConnection serviceConnection) {
        boolean zBindService;
        Intrinsics.p(callback, "callback");
        Intrinsics.p(serviceConnection, "serviceConnection");
        Context appContext = this.f90328a.n().getApplicationContext();
        Intent intent = new Intent(appContext, (Class<?>) SessionLifecycleService.class);
        intent.setAction(String.valueOf(Process.myPid()));
        intent.putExtra("ClientCallbackMessenger", callback);
        try {
            zBindService = appContext.bindService(intent, serviceConnection, 65);
        } catch (SecurityException unused) {
            zBindService = false;
        }
        if (zBindService) {
            return;
        }
        Intrinsics.o(appContext, "appContext");
        b(appContext, serviceConnection);
    }
}