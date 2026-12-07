package androidx.work;

import androidx.annotation.c1;
import com.google.common.util.concurrent.t1;

/* JADX INFO: compiled from: Operation.java */
/* JADX INFO: loaded from: classes3.dex */
public interface j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final b.c f65914a = new b.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final b.C0666b f65915b = new b.C0666b();

    /* JADX INFO: compiled from: Operation.java */
    public static abstract class b {

        /* JADX INFO: compiled from: Operation.java */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f65916a;

            public a(@androidx.annotation.o0 Throwable exception) {
                this.f65916a = exception;
            }

            @androidx.annotation.o0
            public Throwable a() {
                return this.f65916a;
            }

            @androidx.annotation.o0
            public String toString() {
                return "FAILURE (" + this.f65916a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: androidx.work.j0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Operation.java */
        public static final class C0666b extends b {
            private C0666b() {
            }

            @androidx.annotation.o0
            public String toString() {
                return "IN_PROGRESS";
            }

            C0666b(a aVar) {
            }
        }

        /* JADX INFO: compiled from: Operation.java */
        public static final class c extends b {
            private c() {
            }

            @androidx.annotation.o0
            public String toString() {
                return "SUCCESS";
            }

            c(a aVar) {
            }
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        b() {
        }
    }

    @androidx.annotation.o0
    t1<b.c> a();

    @androidx.annotation.o0
    androidx.lifecycle.v0<b> getState();
}