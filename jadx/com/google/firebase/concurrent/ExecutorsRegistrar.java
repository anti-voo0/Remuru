package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.c;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.firebase.components.t<ScheduledExecutorService> f88291a = new com.google.firebase.components.t<>((r6.b) new q());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final com.google.firebase.components.t<ScheduledExecutorService> f88292b = new com.google.firebase.components.t<>((r6.b) new r());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final com.google.firebase.components.t<ScheduledExecutorService> f88293c = new com.google.firebase.components.t<>((r6.b) new s());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final com.google.firebase.components.t<ScheduledExecutorService> f88294d = new com.google.firebase.components.t<>((r6.b) new t());

    public static /* synthetic */ ScheduledExecutorService a(com.google.firebase.components.d dVar) {
        return (ScheduledExecutorService) f88292b.get();
    }

    public static ScheduledExecutorService c() {
        return m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new b("Firebase Lite", 0, l())));
    }

    public static /* synthetic */ ScheduledExecutorService e(com.google.firebase.components.d dVar) {
        return (ScheduledExecutorService) f88293c.get();
    }

    public static ScheduledExecutorService f() {
        return m(Executors.newFixedThreadPool(4, new b("Firebase Background", 10, i())));
    }

    public static /* synthetic */ ScheduledExecutorService g(com.google.firebase.components.d dVar) {
        return (ScheduledExecutorService) f88291a.get();
    }

    private static StrictMode.ThreadPolicy i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        builderDetectNetwork.detectUnbufferedIo();
        return builderDetectNetwork.penaltyLog().build();
    }

    private static ThreadFactory j(String str, int i10) {
        return new b(str, i10, null);
    }

    private static ThreadFactory k(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        return new b(str, i10, threadPolicy);
    }

    private static StrictMode.ThreadPolicy l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ScheduledExecutorService m(ExecutorService executorService) {
        return new o(executorService, (ScheduledExecutorService) f88294d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<com.google.firebase.components.c<?>> getComponents() {
        c.b bVarG = com.google.firebase.components.c.g(new com.google.firebase.components.a0(e6.a.class, ScheduledExecutorService.class), new com.google.firebase.components.a0(e6.a.class, ExecutorService.class), new com.google.firebase.components.a0(e6.a.class, Executor.class));
        bVarG.f(new u());
        com.google.firebase.components.c cVarD = bVarG.d();
        c.b bVarG2 = com.google.firebase.components.c.g(new com.google.firebase.components.a0(e6.b.class, ScheduledExecutorService.class), new com.google.firebase.components.a0(e6.b.class, ExecutorService.class), new com.google.firebase.components.a0(e6.b.class, Executor.class));
        bVarG2.f(new v());
        com.google.firebase.components.c cVarD2 = bVarG2.d();
        c.b bVarG3 = com.google.firebase.components.c.g(new com.google.firebase.components.a0(e6.c.class, ScheduledExecutorService.class), new com.google.firebase.components.a0(e6.c.class, ExecutorService.class), new com.google.firebase.components.a0(e6.c.class, Executor.class));
        bVarG3.f(new w());
        com.google.firebase.components.c cVarD3 = bVarG3.d();
        c.b bVarF = com.google.firebase.components.c.f(new com.google.firebase.components.a0(e6.d.class, Executor.class));
        bVarF.f(new x());
        return Arrays.asList(cVarD, cVarD2, cVarD3, bVarF.d());
    }
}