package androidx.camera.core;

/* JADX INFO: compiled from: CameraState.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f5771a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f5772b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5773c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5774d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5775e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5776f = 6;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5777g = 7;

    /* JADX INFO: compiled from: CameraState.java */
    public enum a {
        RECOVERABLE,
        CRITICAL
    }

    /* JADX INFO: compiled from: CameraState.java */
    @r5.c
    public static abstract class b {
        @androidx.annotation.o0
        public static b a(int i10) {
            return new g(i10, null);
        }

        @androidx.annotation.o0
        public static b b(int i10, @androidx.annotation.q0 Throwable th) {
            return new g(i10, th);
        }

        @androidx.annotation.q0
        public abstract Throwable c();

        public abstract int d();

        @androidx.annotation.o0
        public a e() {
            int iD = d();
            return (iD == 2 || iD == 1 || iD == 3) ? a.RECOVERABLE : a.CRITICAL;
        }
    }

    /* JADX INFO: compiled from: CameraState.java */
    public enum c {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    @androidx.annotation.o0
    public static y a(@androidx.annotation.o0 c cVar) {
        return new f(cVar, null);
    }

    @androidx.annotation.o0
    public static y b(@androidx.annotation.o0 c cVar, @androidx.annotation.q0 b bVar) {
        return new f(cVar, bVar);
    }

    @androidx.annotation.q0
    public abstract b c();

    @androidx.annotation.o0
    public abstract c d();
}