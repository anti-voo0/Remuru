package androidx.recyclerview.widget;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.recyclerview.widget.k;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: AsyncDifferConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final Executor f61546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Executor f61547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final k.f<T> f61548c;

    /* JADX INFO: compiled from: AsyncDifferConfig.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Object f61549d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Executor f61550e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private Executor f61551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Executor f61552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final k.f<T> f61553c;

        public a(@o0 k.f<T> fVar) {
            this.f61553c = fVar;
        }

        @o0
        public c<T> a() {
            if (this.f61552b == null) {
                synchronized (f61549d) {
                    try {
                        if (f61550e == null) {
                            f61550e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f61552b = f61550e;
            }
            return new c<>(this.f61551a, this.f61552b, this.f61553c);
        }

        @o0
        public a<T> b(@q0 Executor executor) {
            this.f61552b = executor;
            return this;
        }

        @c1({c1.a.LIBRARY})
        @o0
        public a<T> c(@q0 Executor executor) {
            this.f61551a = executor;
            return this;
        }
    }

    c(@q0 Executor executor, @o0 Executor executor2, @o0 k.f<T> fVar) {
        this.f61546a = executor;
        this.f61547b = executor2;
        this.f61548c = fVar;
    }

    @o0
    public Executor a() {
        return this.f61547b;
    }

    @o0
    public k.f<T> b() {
        return this.f61548c;
    }

    @q0
    @c1({c1.a.LIBRARY})
    public Executor c() {
        return this.f61546a;
    }
}