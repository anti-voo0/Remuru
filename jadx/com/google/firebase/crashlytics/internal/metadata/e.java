package com.google.firebase.crashlytics.internal.metadata;

import androidx.annotation.q0;
import java.io.File;

/* JADX INFO: compiled from: LogFileManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88688c = "userlog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f88689d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f88690e = 65536;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.g f88691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f88692b;

    /* JADX INFO: compiled from: LogFileManager.java */
    private static final class b implements c {
        private b() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.c
        public byte[] a() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.c
        public void b() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.c
        public void c(long j10, String str) {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.c
        public void d() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.c
        public String e() {
            return null;
        }

        b(a aVar) {
        }
    }

    public e(com.google.firebase.crashlytics.internal.persistence.g gVar) {
        this.f88691a = gVar;
        this.f88692b = f88689d;
    }

    private File d(String str) {
        return this.f88691a.r(str, "userlog");
    }

    public void a() {
        this.f88692b.b();
    }

    public byte[] b() {
        return this.f88692b.a();
    }

    @q0
    public String c() {
        return this.f88692b.e();
    }

    public final void e(String str) {
        this.f88692b.d();
        this.f88692b = f88689d;
        if (str == null) {
            return;
        }
        f(d(str), 65536);
    }

    void f(File file, int i10) {
        this.f88692b = new h(file, i10);
    }

    public void g(long j10, String str) {
        this.f88692b.c(j10, str);
    }

    public e(com.google.firebase.crashlytics.internal.persistence.g gVar, String str) {
        this(gVar);
        e(str);
    }
}