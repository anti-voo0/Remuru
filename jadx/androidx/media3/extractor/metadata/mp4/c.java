package androidx.media3.extractor.metadata.mp4;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: SlowMotionData.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a> f55700a;

    /* JADX INFO: compiled from: SlowMotionData.java */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Comparator<a> f55701d = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f55702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f55703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55704c;

        public a(long j10, long j11, int i10) {
            j0.d(j10 < j11);
            this.f55702a = j10;
            this.f55703b = j11;
            this.f55704c = i10;
        }

        public boolean equals(@q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f55702a == aVar.f55702a && this.f55703b == aVar.f55703b && this.f55704c == aVar.f55704c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f55702a), Long.valueOf(this.f55703b), Integer.valueOf(this.f55704c));
        }

        public String toString() {
            return r1.V("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f55702a), Long.valueOf(this.f55703b), Integer.valueOf(this.f55704c));
        }
    }

    public c(List<a> list) {
        this.f55700a = list;
        j0.d(!d(list));
    }

    private static boolean d(List<a> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j10 = list.get(0).f55703b;
        for (int i10 = 1; i10 < list.size(); i10++) {
            if (list.get(i10).f55702a < j10) {
                return true;
            }
            j10 = list.get(i10).f55703b;
        }
        return false;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f55700a.equals(((c) obj).f55700a);
    }

    public int hashCode() {
        return this.f55700a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f55700a;
    }
}