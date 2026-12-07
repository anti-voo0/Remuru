package com.google.android.datatransport.runtime.time;

/* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.a
@com.google.android.datatransport.runtime.dagger.internal.f({"com.google.android.datatransport.runtime.time.Monotonic"})
@com.google.android.datatransport.runtime.dagger.internal.g
public final class f implements com.google.android.datatransport.runtime.dagger.internal.c<com.google.android.datatransport.runtime.time.a> {

    /* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f77774a = new f();

        private a() {
        }
    }

    public static f a() {
        return a.f77774a;
    }

    public static com.google.android.datatransport.runtime.time.a c() {
        return new g();
    }

    public com.google.android.datatransport.runtime.time.a b() {
        return new g();
    }

    @Override // wb.c, sb.c
    public Object get() {
        return new g();
    }
}