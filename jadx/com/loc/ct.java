package com.loc;

import com.loc.cs;
import java.lang.Thread;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ThreadPool.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ct extends cv {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Thread.UncaughtExceptionHandler f91914c = new Thread.UncaughtExceptionHandler() { // from class: com.loc.ct.1
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            aw.b(th, "TPool", "ThreadPool");
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ct f91915d = new ct(new cs.a().a(f91914c).a("amap-global-threadPool").a());

    private ct(cs csVar) {
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(csVar.a(), csVar.b(), csVar.d(), TimeUnit.SECONDS, csVar.c(), csVar);
            this.f91917a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            aw.b(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }

    public static ct a() {
        return f91915d;
    }
}