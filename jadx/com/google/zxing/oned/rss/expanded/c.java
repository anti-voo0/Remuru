package com.google.zxing.oned.rss.expanded;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ExpandedRow.java */
/* JADX INFO: loaded from: classes5.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b> f90934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f90936c;

    c(List<b> list, int i10, boolean z10) {
        this.f90934a = new ArrayList(list);
        this.f90935b = i10;
        this.f90936c = z10;
    }

    List<b> a() {
        return this.f90934a;
    }

    int b() {
        return this.f90935b;
    }

    boolean c(List<b> list) {
        return this.f90934a.equals(list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f90934a.equals(cVar.f90934a) && this.f90936c == cVar.f90936c;
    }

    public int hashCode() {
        return this.f90934a.hashCode() ^ Boolean.valueOf(this.f90936c).hashCode();
    }

    public String toString() {
        return androidx.camera.camera2.internal.d.a(new StringBuilder("{ "), this.f90934a, " }");
    }
}