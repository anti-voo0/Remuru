package androidx.work;

import androidx.annotation.c1;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public abstract class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d0 f64970b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f64972d = 23;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f64973e = 20;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f64971c = "WM-";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f64969a = new Object();

    /* JADX INFO: compiled from: Logger.java */
    public static class a extends d0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f64974f;

        public a(int loggingLevel) {
            this.f64974f = loggingLevel;
        }

        @Override // androidx.work.d0
        public void a(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message) {
        }

        @Override // androidx.work.d0
        public void b(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message, @androidx.annotation.o0 Throwable throwable) {
        }

        @Override // androidx.work.d0
        public void c(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message) {
        }

        @Override // androidx.work.d0
        public void d(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message, @androidx.annotation.o0 Throwable throwable) {
        }

        @Override // androidx.work.d0
        public void f(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message) {
        }

        @Override // androidx.work.d0
        public void g(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message, @androidx.annotation.o0 Throwable throwable) {
        }

        @Override // androidx.work.d0
        public void j(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message) {
        }

        @Override // androidx.work.d0
        public void k(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message, @androidx.annotation.o0 Throwable throwable) {
        }

        @Override // androidx.work.d0
        public void l(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message) {
        }

        @Override // androidx.work.d0
        public void m(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message, @androidx.annotation.o0 Throwable throwable) {
        }
    }

    public d0(int loggingLevel) {
    }

    @androidx.annotation.o0
    public static d0 e() {
        d0 d0Var;
        synchronized (f64969a) {
            try {
                if (f64970b == null) {
                    f64970b = new a(3);
                }
                d0Var = f64970b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return d0Var;
    }

    public static void h(@androidx.annotation.o0 d0 logger) {
        synchronized (f64969a) {
            try {
                if (f64970b == null) {
                    f64970b = logger;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.o0
    public static String i(@androidx.annotation.o0 String tag) {
        int length = tag.length();
        StringBuilder sbA = androidx.fragment.app.a.a(23, "WM-");
        int i10 = f64973e;
        if (length >= i10) {
            sbA.append(tag.substring(0, i10));
        } else {
            sbA.append(tag);
        }
        return sbA.toString();
    }

    public abstract void a(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message);

    public abstract void b(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message, @androidx.annotation.o0 Throwable throwable);

    public abstract void c(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message);

    public abstract void d(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message, @androidx.annotation.o0 Throwable throwable);

    public abstract void f(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message);

    public abstract void g(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message, @androidx.annotation.o0 Throwable throwable);

    public abstract void j(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message);

    public abstract void k(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message, @androidx.annotation.o0 Throwable throwable);

    public abstract void l(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message);

    public abstract void m(@androidx.annotation.o0 String tag, @androidx.annotation.o0 String message, @androidx.annotation.o0 Throwable throwable);
}