package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: TopicsSubscriber.java */
/* JADX INFO: loaded from: classes5.dex */
class j1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f89928k = 30;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f89929l = 30;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f89931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0 f89932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i0 f89933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f89934d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f89936f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h1 f89938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f89926i = "INTERNAL_SERVER_ERROR";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f89927j = "SERVICE_NOT_AVAILABLE";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f89930m = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("pendingOperations")
    private final Map<String, ArrayDeque<TaskCompletionSource<Void>>> f89935e = new androidx.collection.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private boolean f89937g = false;

    private j1(FirebaseMessaging firebaseMessaging, o0 o0Var, h1 h1Var, i0 i0Var, Context context, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService) {
        this.f89934d = firebaseMessaging;
        this.f89932b = o0Var;
        this.f89938h = h1Var;
        this.f89933c = i0Var;
        this.f89931a = context;
        this.f89936f = scheduledExecutorService;
    }

    public static /* synthetic */ j1 a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, o0 o0Var, i0 i0Var) {
        return new j1(firebaseMessaging, o0Var, h1.d(context, scheduledExecutorService), i0Var, context, scheduledExecutorService);
    }

    private void b(g1 g1Var, TaskCompletionSource<Void> taskCompletionSource) {
        ArrayDeque<TaskCompletionSource<Void>> arrayDeque;
        synchronized (this.f89935e) {
            try {
                String strE = g1Var.e();
                if (this.f89935e.containsKey(strE)) {
                    arrayDeque = this.f89935e.get(strE);
                } else {
                    ArrayDeque<TaskCompletionSource<Void>> arrayDeque2 = new ArrayDeque<>();
                    this.f89935e.put(strE, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(taskCompletionSource);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.n1
    private static <T> void c(Task<T> task) throws IOException {
        try {
            Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e10) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e10);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e11);
            }
            throw ((RuntimeException) cause);
        }
    }

    @androidx.annotation.n1
    private void d(String str) throws IOException {
        c(this.f89933c.m(this.f89934d.r(), str));
    }

    @androidx.annotation.n1
    private void e(String str) throws IOException {
        c(this.f89933c.n(this.f89934d.r(), str));
    }

    @androidx.annotation.m1
    static Task<j1> f(final FirebaseMessaging firebaseMessaging, final o0 o0Var, final i0 i0Var, final Context context, @androidx.annotation.o0 final ScheduledExecutorService scheduledExecutorService) {
        return Tasks.call(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.i1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j1.a(context, scheduledExecutorService, firebaseMessaging, o0Var, i0Var);
            }
        });
    }

    static boolean i() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    private void k(g1 g1Var) {
        synchronized (this.f89935e) {
            try {
                String strE = g1Var.e();
                if (this.f89935e.containsKey(strE)) {
                    ArrayDeque<TaskCompletionSource<Void>> arrayDeque = this.f89935e.get(strE);
                    TaskCompletionSource<Void> taskCompletionSourcePoll = arrayDeque.poll();
                    if (taskCompletionSourcePoll != null) {
                        taskCompletionSourcePoll.setResult(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f89935e.remove(strE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void p() {
        if (j()) {
            return;
        }
        t(0L);
    }

    @androidx.annotation.m1
    h1 g() {
        return this.f89938h;
    }

    boolean h() {
        return this.f89938h.e() != null;
    }

    synchronized boolean j() {
        return this.f89937g;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    @androidx.annotation.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean l(g1 g1Var) throws IOException {
        byte b10;
        try {
            String strB = g1Var.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                b10 = (iHashCode == 85 && strB.equals("U")) ? (byte) 1 : (byte) -1;
            } else if (strB.equals("S")) {
                b10 = 0;
            }
            if (b10 == 0) {
                d(g1Var.c());
                i();
            } else if (b10 != 1) {
                i();
            } else {
                e(g1Var.c());
                i();
            }
            return true;
        } catch (IOException e10) {
            if ("SERVICE_NOT_AVAILABLE".equals(e10.getMessage()) || "INTERNAL_SERVER_ERROR".equals(e10.getMessage()) || "TOO_MANY_SUBSCRIBERS".equals(e10.getMessage())) {
                e10.getMessage();
                return false;
            }
            if (e10.getMessage() == null) {
                return false;
            }
            throw e10;
        }
    }

    void m(Runnable runnable, long j10) {
        this.f89936f.schedule(runnable, j10, TimeUnit.SECONDS);
    }

    @androidx.annotation.m1
    Task<Void> n(g1 g1Var) {
        this.f89938h.a(g1Var);
        TaskCompletionSource<Void> taskCompletionSource = new TaskCompletionSource<>();
        b(g1Var, taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    synchronized void o(boolean z10) {
        this.f89937g = z10;
    }

    void q() {
        if (h()) {
            p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> r(String str) {
        Task<Void> taskN = n(g1.f(str));
        q();
        return taskN;
    }

    @androidx.annotation.n1
    boolean s() throws IOException {
        while (true) {
            synchronized (this) {
                try {
                    g1 g1VarE = this.f89938h.e();
                    if (g1VarE == null) {
                        i();
                        return true;
                    }
                    if (!l(g1VarE)) {
                        return false;
                    }
                    this.f89938h.i(g1VarE);
                    k(g1VarE);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void t(long j10) {
        m(new k1(this, this.f89931a, this.f89932b, Math.min(Math.max(30L, 2 * j10), f89930m)), j10);
        o(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> u(String str) {
        Task<Void> taskN = n(g1.g(str));
        q();
        return taskN;
    }
}