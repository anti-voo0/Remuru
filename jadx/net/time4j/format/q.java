package net.time4j.format;

import androidx.datastore.preferences.protobuf.m2;

/* JADX INFO: compiled from: PredefinedKey.java */
/* JADX INFO: loaded from: classes7.dex */
final class q<A> implements net.time4j.engine.c<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f113848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<A> f113849b;

    private q(String str, Class<A> cls) {
        if (str == null) {
            throw new NullPointerException("Missing name of attribute key.");
        }
        if (cls == null) {
            throw new NullPointerException("Missing type of attribute.");
        }
        this.f113848a = str;
        this.f113849b = cls;
    }

    static <A> q<A> a(String str, Class<A> cls) {
        return new q<>(str, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f113848a.equals(qVar.f113848a) && this.f113849b.equals(qVar.f113849b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f113848a.hashCode();
    }

    @Override // net.time4j.engine.c
    public String name() {
        return this.f113848a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        m2.a(this.f113849b, sb2, "@");
        sb2.append(this.f113848a);
        return sb2.toString();
    }

    @Override // net.time4j.engine.c
    public Class<A> type() {
        return this.f113849b;
    }
}