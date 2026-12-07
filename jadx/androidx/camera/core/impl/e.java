package androidx.camera.core.impl;

import androidx.camera.core.impl.w0;

/* JADX INFO: compiled from: AutoValue_Config_Option.java */
/* JADX INFO: loaded from: classes.dex */
final class e<T> extends w0.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f4478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f4479c;

    e(String str, Class<T> cls, @androidx.annotation.q0 Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f4477a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f4478b = cls;
        this.f4479c = obj;
    }

    @Override // androidx.camera.core.impl.w0.a
    @androidx.annotation.o0
    public String c() {
        return this.f4477a;
    }

    @Override // androidx.camera.core.impl.w0.a
    @androidx.annotation.q0
    public Object d() {
        return this.f4479c;
    }

    @Override // androidx.camera.core.impl.w0.a
    @androidx.annotation.o0
    public Class<T> e() {
        return this.f4478b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w0.a)) {
            return false;
        }
        w0.a aVar = (w0.a) obj;
        if (!this.f4477a.equals(aVar.c()) || !this.f4478b.equals(aVar.e())) {
            return false;
        }
        Object obj2 = this.f4479c;
        return obj2 == null ? aVar.d() == null : obj2.equals(aVar.d());
    }

    public int hashCode() {
        int iHashCode = (((this.f4477a.hashCode() ^ 1000003) * 1000003) ^ this.f4478b.hashCode()) * 1000003;
        Object obj = this.f4479c;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Option{id=");
        sb2.append(this.f4477a);
        sb2.append(", valueClass=");
        sb2.append(this.f4478b);
        sb2.append(", token=");
        return d.a(sb2, this.f4479c, "}");
    }
}