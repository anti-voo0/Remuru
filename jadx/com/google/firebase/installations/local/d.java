package com.google.firebase.installations.local;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.installations.local.a;
import com.google.firebase.installations.local.c;
import r5.c;

/* JADX INFO: compiled from: PersistedInstallationEntry.java */
/* JADX INFO: loaded from: classes5.dex */
@r5.c
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    public static d f89510a = a().a();

    /* JADX INFO: compiled from: PersistedInstallationEntry.java */
    @c.a
    public static abstract class a {
        @o0
        public abstract d a();

        @o0
        public abstract a b(@q0 String str);

        @o0
        public abstract a c(long j10);

        @o0
        public abstract a d(@o0 String str);

        @o0
        public abstract a e(@q0 String str);

        @o0
        public abstract a f(@q0 String str);

        @o0
        public abstract a g(@o0 c.a aVar);

        @o0
        public abstract a h(long j10);
    }

    @o0
    public static a a() {
        a.b bVar = new a.b();
        bVar.h(0L);
        bVar.g(c.a.ATTEMPT_MIGRATION);
        bVar.c(0L);
        return bVar;
    }

    @q0
    public abstract String b();

    public abstract long c();

    @q0
    public abstract String d();

    @q0
    public abstract String e();

    @q0
    public abstract String f();

    @o0
    public abstract c.a g();

    public abstract long h();

    public boolean i() {
        return g() == c.a.REGISTER_ERROR;
    }

    public boolean j() {
        return g() == c.a.NOT_GENERATED || g() == c.a.ATTEMPT_MIGRATION;
    }

    public boolean k() {
        return g() == c.a.REGISTERED;
    }

    public boolean l() {
        return g() == c.a.UNREGISTERED;
    }

    public boolean m() {
        return g() == c.a.ATTEMPT_MIGRATION;
    }

    @o0
    public abstract a n();

    @o0
    public d o(@o0 String str, long j10, long j11) {
        a aVarN = n();
        aVarN.b(str);
        aVarN.c(j10);
        aVarN.h(j11);
        return aVarN.a();
    }

    @o0
    public d p() {
        a aVarN = n();
        aVarN.b(null);
        return aVarN.a();
    }

    @o0
    public d q(@o0 String str) {
        a aVarN = n();
        aVarN.e(str);
        aVarN.g(c.a.REGISTER_ERROR);
        return aVarN.a();
    }

    @o0
    public d r() {
        a aVarN = n();
        aVarN.g(c.a.NOT_GENERATED);
        return aVarN.a();
    }

    @o0
    public d s(@o0 String str, @o0 String str2, long j10, @q0 String str3, long j11) {
        a aVarN = n();
        aVarN.d(str);
        aVarN.g(c.a.REGISTERED);
        aVarN.b(str3);
        aVarN.f(str2);
        aVarN.c(j11);
        aVarN.h(j10);
        return aVarN.a();
    }

    @o0
    public d t(@o0 String str) {
        a aVarN = n();
        aVarN.d(str);
        aVarN.g(c.a.UNREGISTERED);
        return aVarN.a();
    }
}