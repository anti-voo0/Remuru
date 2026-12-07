package net.time4j.format.expert;

import androidx.camera.camera2.internal.i1;
import androidx.camera.camera2.internal.o3;
import androidx.datastore.preferences.protobuf.m2;

/* JADX INFO: compiled from: ElementPosition.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.q<?> f113668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f113669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f113670c;

    public h(net.time4j.engine.q<?> qVar, int i10, int i11) {
        if (qVar == null) {
            throw new NullPointerException("Missing chronological element.");
        }
        if (i10 < 0) {
            StringBuilder sbA = o3.a("Negative start index: ", i10, " (");
            sbA.append(qVar.name());
            sbA.append(")");
            throw new IllegalArgumentException(sbA.toString());
        }
        if (i11 > i10) {
            this.f113668a = qVar;
            this.f113669b = i10;
            this.f113670c = i11;
        } else {
            StringBuilder sbA2 = i1.a("End index ", i11, " must be greater than start index ", i10, " (");
            sbA2.append(qVar.name());
            sbA2.append(")");
            throw new IllegalArgumentException(sbA2.toString());
        }
    }

    public net.time4j.engine.q<?> a() {
        return this.f113668a;
    }

    public int b() {
        return this.f113670c;
    }

    public int c() {
        return this.f113669b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f113668a.equals(hVar.f113668a) && this.f113669b == hVar.f113669b && this.f113670c == hVar.f113670c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f113669b | (this.f113670c << 16)) * 37) + this.f113668a.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(80);
        m2.a(h.class, sb2, "[element=");
        sb2.append(this.f113668a.name());
        sb2.append(",start-index=");
        sb2.append(this.f113669b);
        sb2.append(",end-index=");
        return androidx.collection.j0.a(sb2, this.f113670c, ']');
    }
}