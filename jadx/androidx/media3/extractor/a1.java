package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackOutput.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f55096a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f55097b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f55098c = 2;

    /* JADX INFO: compiled from: TrackOutput.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f55099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f55100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55101c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f55102d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f55099a = i10;
            this.f55100b = bArr;
            this.f55101c = i11;
            this.f55102d = i12;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f55099a == aVar.f55099a && this.f55101c == aVar.f55101c && this.f55102d == aVar.f55102d && Arrays.equals(this.f55100b, aVar.f55100b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((Arrays.hashCode(this.f55100b) + (this.f55099a * 31)) * 31) + this.f55101c) * 31) + this.f55102d;
        }
    }

    /* JADX INFO: compiled from: TrackOutput.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    void a(androidx.media3.common.util.s0 s0Var, int i10, int i11);

    default void b(androidx.media3.common.util.s0 s0Var, int i10) {
        a(s0Var, i10, 0);
    }

    default void c(long j10) {
    }

    int d(androidx.media3.common.b0 b0Var, int i10, boolean z10, int i11) throws IOException;

    void e(androidx.media3.common.m0 m0Var);

    default int f(androidx.media3.common.b0 b0Var, int i10, boolean z10) throws IOException {
        return d(b0Var, i10, z10, 0);
    }

    void g(long j10, int i10, int i11, int i12, @androidx.annotation.q0 a aVar);
}