package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Service.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
@y5.f("Create an AbstractIdleService")
public interface j2 {

    /* JADX INFO: compiled from: Service.java */
    public static abstract class a {
        public void a(b from, Throwable failure) {
        }

        public void b() {
        }

        public void c() {
        }

        public void d(b from) {
        }

        public void e(b from) {
        }
    }

    /* JADX INFO: compiled from: Service.java */
    public enum b {
        NEW,
        STARTING,
        RUNNING,
        STOPPING,
        TERMINATED,
        FAILED
    }

    void a(a listener, Executor executor);

    void b(long timeout, TimeUnit unit) throws TimeoutException;

    void c(long timeout, TimeUnit unit) throws TimeoutException;

    void d();

    Throwable e();

    void f();

    @y5.a
    j2 g();

    @y5.a
    j2 h();

    boolean isRunning();

    b state();
}