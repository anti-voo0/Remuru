package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.annotation.c1;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private UUID f64876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private g f64877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private Set<String> f64878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    private a f64879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f64880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    private Executor f64881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    private CoroutineContext f64882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    private androidx.work.impl.utils.taskexecutor.b f64883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    private e1 f64884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    private r0 f64885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.o0
    private r f64886k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f64887l;

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.o0
        public List<String> f64888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.o0
        public List<Uri> f64889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        @androidx.annotation.x0(28)
        public Network f64890c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.f64888a = list;
            this.f64889b = list;
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public WorkerParameters(@androidx.annotation.o0 UUID id2, @androidx.annotation.o0 g inputData, @androidx.annotation.o0 Collection<String> tags, @androidx.annotation.o0 a runtimeExtras, @androidx.annotation.g0(from = 0) int runAttemptCount, @androidx.annotation.g0(from = 0) int generation, @androidx.annotation.o0 Executor backgroundExecutor, @androidx.annotation.o0 CoroutineContext workerContext, @androidx.annotation.o0 androidx.work.impl.utils.taskexecutor.b workTaskExecutor, @androidx.annotation.o0 e1 workerFactory, @androidx.annotation.o0 r0 progressUpdater, @androidx.annotation.o0 r foregroundUpdater) {
        this.f64876a = id2;
        this.f64877b = inputData;
        this.f64878c = new HashSet(tags);
        this.f64879d = runtimeExtras;
        this.f64880e = runAttemptCount;
        this.f64887l = generation;
        this.f64881f = backgroundExecutor;
        this.f64882g = workerContext;
        this.f64883h = workTaskExecutor;
        this.f64884i = workerFactory;
        this.f64885j = progressUpdater;
        this.f64886k = foregroundUpdater;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public Executor a() {
        return this.f64881f;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public r b() {
        return this.f64886k;
    }

    @androidx.annotation.g0(from = 0)
    public int c() {
        return this.f64887l;
    }

    @androidx.annotation.o0
    public UUID d() {
        return this.f64876a;
    }

    @androidx.annotation.o0
    public g e() {
        return this.f64877b;
    }

    @androidx.annotation.q0
    @androidx.annotation.x0(28)
    public Network f() {
        return this.f64879d.f64890c;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public r0 g() {
        return this.f64885j;
    }

    @androidx.annotation.g0(from = 0)
    public int h() {
        return this.f64880e;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public a i() {
        return this.f64879d;
    }

    @androidx.annotation.o0
    public Set<String> j() {
        return this.f64878c;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.work.impl.utils.taskexecutor.b k() {
        return this.f64883h;
    }

    @androidx.annotation.o0
    @androidx.annotation.x0(24)
    public List<String> l() {
        return this.f64879d.f64888a;
    }

    @androidx.annotation.o0
    @androidx.annotation.x0(24)
    public List<Uri> m() {
        return this.f64879d.f64889b;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public CoroutineContext n() {
        return this.f64882g;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public e1 o() {
        return this.f64884i;
    }
}