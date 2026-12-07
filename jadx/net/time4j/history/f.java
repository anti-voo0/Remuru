package net.time4j.history;

import androidx.datastore.preferences.protobuf.m2;
import net.time4j.engine.b0;
import net.time4j.l0;

/* JADX INFO: compiled from: CutOverEvent.java */
/* JADX INFO: loaded from: classes7.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f113926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c f113927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final h f113928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final h f113929d;

    f(long j10, c cVar, c cVar2) {
        this.f113926a = j10;
        this.f113927b = cVar2;
        if (j10 != Long.MIN_VALUE) {
            this.f113928c = cVar2.a(j10);
            this.f113929d = cVar.a(j10 - 1);
        } else {
            h hVar = new h(j.BC, 1000000000, 1, 1);
            this.f113928c = hVar;
            this.f113929d = hVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f113926a == fVar.f113926a && this.f113927b == fVar.f113927b && this.f113929d.equals(fVar.f113929d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f113926a;
        return (int) (j10 ^ (j10 >>> 32));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        m2.a(f.class, sb2, "[start=");
        sb2.append(this.f113926a);
        sb2.append(" (");
        sb2.append(l0.C1(this.f113926a, b0.MODIFIED_JULIAN_DATE));
        sb2.append("),algorithm=");
        sb2.append(this.f113927b);
        sb2.append(",date-before-cutover=");
        sb2.append(this.f113929d);
        sb2.append(",date-at-cutover=");
        sb2.append(this.f113928c);
        sb2.append(']');
        return sb2.toString();
    }
}