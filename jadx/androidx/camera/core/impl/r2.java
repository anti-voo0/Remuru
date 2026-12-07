package androidx.camera.core.impl;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: QuirkSettings.java */
/* JADX INFO: loaded from: classes.dex */
public class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Class<? extends q2>> f4646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Class<? extends q2>> f4647c;

    /* JADX INFO: compiled from: QuirkSettings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f4648a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<Class<? extends q2>> f4649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<Class<? extends q2>> f4650c;

        @androidx.annotation.o0
        public r2 a() {
            return new r2(this.f4648a, this.f4649b, this.f4650c);
        }

        @androidx.annotation.o0
        public b b(@androidx.annotation.o0 Set<Class<? extends q2>> set) {
            this.f4650c = new HashSet(set);
            return this;
        }

        @androidx.annotation.o0
        public b c(@androidx.annotation.o0 Set<Class<? extends q2>> set) {
            this.f4649b = new HashSet(set);
            return this;
        }

        @androidx.annotation.o0
        public b d(boolean z10) {
            this.f4648a = z10;
            return this;
        }
    }

    @androidx.annotation.o0
    public static r2 e() {
        b bVar = new b();
        bVar.d(false);
        return bVar.a();
    }

    @androidx.annotation.o0
    public static r2 f() {
        b bVar = new b();
        bVar.d(true);
        return bVar.a();
    }

    @androidx.annotation.o0
    public static r2 g(@androidx.annotation.o0 Set<Class<? extends q2>> set) {
        b bVar = new b();
        bVar.b(set);
        return bVar.a();
    }

    @androidx.annotation.o0
    public static r2 h(@androidx.annotation.o0 Set<Class<? extends q2>> set) {
        b bVar = new b();
        bVar.c(set);
        return bVar.a();
    }

    @androidx.annotation.o0
    public Set<Class<? extends q2>> a() {
        return Collections.unmodifiableSet(this.f4647c);
    }

    @androidx.annotation.o0
    public Set<Class<? extends q2>> b() {
        return Collections.unmodifiableSet(this.f4646b);
    }

    public boolean c() {
        return this.f4645a;
    }

    public boolean d(@androidx.annotation.o0 Class<? extends q2> cls, boolean z10) {
        if (this.f4646b.contains(cls)) {
            return true;
        }
        return !this.f4647c.contains(cls) && this.f4645a && z10;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (!(obj instanceof r2)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        r2 r2Var = (r2) obj;
        return this.f4645a == r2Var.f4645a && Objects.equals(this.f4646b, r2Var.f4646b) && Objects.equals(this.f4647c, r2Var.f4647c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f4645a), this.f4646b, this.f4647c);
    }

    @androidx.annotation.o0
    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f4645a + ", forceEnabledQuirks=" + this.f4646b + ", forceDisabledQuirks=" + this.f4647c + '}';
    }

    private r2(boolean z10, @androidx.annotation.q0 Set<Class<? extends q2>> set, @androidx.annotation.q0 Set<Class<? extends q2>> set2) {
        this.f4645a = z10;
        this.f4646b = set == null ? Collections.EMPTY_SET : new HashSet<>(set);
        this.f4647c = set2 == null ? Collections.EMPTY_SET : new HashSet<>(set2);
    }
}