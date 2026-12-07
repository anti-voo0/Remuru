package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FcmExecutors.java */
/* JADX INFO: loaded from: classes5.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f89973a = "Firebase-Messaging-Network-Io";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f89974b = "Firebase-Messaging-Task";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f89975c = "Firebase-Messaging-File";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f89976d = "Firebase-Messaging-Intent-Handle";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f89977e = "Firebase-Messaging-Topics-Io";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f89978f = "Firebase-Messaging-Init";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f89979g = "Firebase-Messaging-File-Io";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f89980h = "Firebase-Messaging-Rpc-Task";

    private n() {
    }

    @SuppressLint({"ThreadPoolCreation"})
    private static Executor a(String str) {
        return new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory(str));
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ExecutorService b() {
        return Executors.newSingleThreadExecutor(new NamedThreadFactory("Firebase-Messaging-File"));
    }

    static Executor c() {
        return a("Firebase-Messaging-File-Io");
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ScheduledExecutorService d() {
        return new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("Firebase-Messaging-Init"));
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ExecutorService e() {
        return com.google.firebase.messaging.threads.b.a().d(new NamedThreadFactory("Firebase-Messaging-Intent-Handle"), com.google.firebase.messaging.threads.c.HIGH_SPEED);
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ExecutorService f() {
        return Executors.newSingleThreadExecutor(new NamedThreadFactory("Firebase-Messaging-Network-Io"));
    }

    static Executor g() {
        return a("Firebase-Messaging-Rpc-Task");
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ExecutorService h() {
        return Executors.newSingleThreadExecutor(new NamedThreadFactory("Firebase-Messaging-Task"));
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ScheduledExecutorService i() {
        return new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("Firebase-Messaging-Topics-Io"));
    }
}