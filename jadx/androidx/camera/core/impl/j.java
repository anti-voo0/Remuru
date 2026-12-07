package androidx.camera.core.impl;

/* JADX INFO: compiled from: AutoValue_Identifier.java */
/* JADX INFO: loaded from: classes.dex */
final class j extends o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4541a;

    j(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.f4541a = obj;
    }

    @Override // androidx.camera.core.impl.o1
    @androidx.annotation.o0
    public Object b() {
        return this.f4541a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o1) {
            return this.f4541a.equals(((o1) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f4541a.hashCode() ^ 1000003;
    }

    public String toString() {
        return d.a(new StringBuilder("Identifier{value="), this.f4541a, "}");
    }
}