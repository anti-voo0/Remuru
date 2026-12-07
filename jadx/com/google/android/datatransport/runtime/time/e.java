package com.google.android.datatransport.runtime.time;

/* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.a
@com.google.android.datatransport.runtime.dagger.internal.f({"com.google.android.datatransport.runtime.time.WallTime"})
@com.google.android.datatransport.runtime.dagger.internal.g
public final class e implements com.google.android.datatransport.runtime.dagger.internal.c<com.google.android.datatransport.runtime.time.a> {

    /* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final e f77773a = new e();

        private a() {
        }
    }

    public static e a() {
        return a.f77773a;
    }

    public static com.google.android.datatransport.runtime.time.a b() {
        return new i();
    }

    public com.google.android.datatransport.runtime.time.a c() {
        return new i();
    }

    @Override // wb.c, sb.c
    public Object get() {
        return new i();
    }
}