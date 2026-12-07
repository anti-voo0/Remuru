package androidx.camera.core.impl;

import androidx.camera.core.impl.e3;

/* JADX INFO: compiled from: AutoValue_StateObservable_ErrorWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class n extends e3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f4589a;

    n(Throwable th) {
        if (th == null) {
            throw new NullPointerException("Null error");
        }
        this.f4589a = th;
    }

    @Override // androidx.camera.core.impl.e3.a
    @androidx.annotation.o0
    public Throwable a() {
        return this.f4589a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e3.a) {
            return this.f4589a.equals(((e3.a) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f4589a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f4589a + "}";
    }
}