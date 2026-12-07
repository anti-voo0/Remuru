package net.time4j.tz;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: ZonalTransition.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q implements Comparable<q>, Serializable {
    private static final long serialVersionUID = 4594838367057225304L;
    private final int dst;
    private final long posix;
    private final int previous;
    private final int total;

    public q(long j10, int i10, int i11, int i12) {
        this.posix = j10;
        this.previous = i10;
        this.total = i11;
        this.dst = i12;
        b(i10);
        b(i11);
        a(i12);
    }

    private static void a(int i10) {
        if (i10 != Integer.MAX_VALUE) {
            b(i10);
        }
    }

    private static void b(int i10) {
        if (i10 < -64800 || i10 > 64800) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Offset out of range: ", i10));
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        try {
            b(this.previous);
            b(this.total);
            a(this.dst);
        } catch (IllegalArgumentException e10) {
            throw new InvalidObjectException(e10.getMessage());
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(q qVar) {
        long jD = this.posix - qVar.posix;
        if (jD == 0) {
            jD = this.previous - qVar.previous;
            if (jD == 0) {
                jD = this.total - qVar.total;
                if (jD == 0) {
                    jD = d() - qVar.d();
                    if (jD == 0) {
                        return 0;
                    }
                }
            }
        }
        return jD < 0 ? -1 : 1;
    }

    public int d() {
        int i10 = this.dst;
        if (i10 == Integer.MAX_VALUE) {
            return 0;
        }
        return i10;
    }

    public long e() {
        return this.posix;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.posix == qVar.posix && this.previous == qVar.previous && this.total == qVar.total && d() == qVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        return this.previous;
    }

    public int g() {
        return this.total - this.previous;
    }

    public int h() {
        return this.total - d();
    }

    public int hashCode() {
        long j10 = this.posix;
        return (int) (j10 ^ (j10 >>> 32));
    }

    public int i() {
        return this.total;
    }

    public boolean j() {
        return this.total > this.previous;
    }

    public boolean k() {
        return this.total < this.previous;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "[POSIX=");
        sbA.append(this.posix);
        sbA.append(", previous-offset=");
        sbA.append(this.previous);
        sbA.append(", total-offset=");
        sbA.append(this.total);
        sbA.append(", dst-offset=");
        sbA.append(d());
        sbA.append(']');
        return sbA.toString();
    }
}