package com.google.zxing.oned.rss.expanded;

import java.util.Objects;

/* JADX INFO: compiled from: ExpandedPair.java */
/* JADX INFO: loaded from: classes5.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.zxing.oned.rss.b f90931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.zxing.oned.rss.b f90932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.zxing.oned.rss.c f90933c;

    b(com.google.zxing.oned.rss.b bVar, com.google.zxing.oned.rss.b bVar2, com.google.zxing.oned.rss.c cVar) {
        this.f90931a = bVar;
        this.f90932b = bVar2;
        this.f90933c = cVar;
    }

    com.google.zxing.oned.rss.c a() {
        return this.f90933c;
    }

    com.google.zxing.oned.rss.b b() {
        return this.f90931a;
    }

    com.google.zxing.oned.rss.b c() {
        return this.f90932b;
    }

    boolean d() {
        return this.f90932b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(this.f90931a, bVar.f90931a) && Objects.equals(this.f90932b, bVar.f90932b) && Objects.equals(this.f90933c, bVar.f90933c);
    }

    public int hashCode() {
        return (Objects.hashCode(this.f90931a) ^ Objects.hashCode(this.f90932b)) ^ Objects.hashCode(this.f90933c);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ ");
        sb2.append(this.f90931a);
        sb2.append(" , ");
        sb2.append(this.f90932b);
        sb2.append(" : ");
        com.google.zxing.oned.rss.c cVar = this.f90933c;
        return androidx.camera.core.impl.d.a(sb2, cVar == null ? "null" : Integer.valueOf(cVar.c()), " ]");
    }
}