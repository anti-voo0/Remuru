package androidx.media3.common.audio;

import androidx.annotation.q0;
import androidx.collection.j0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@h1
public interface AudioProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f47603a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class UnhandledAudioFormatException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f47604a;

        public UnhandledAudioFormatException(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public UnhandledAudioFormatException(String str, a aVar) {
            super(str + " " + aVar);
            this.f47604a = aVar;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f47605e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f47606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f47607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f47608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f47609d;

        public a(m0 m0Var) {
            this(m0Var.I, m0Var.H, m0Var.J);
        }

        public boolean equals(@q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f47606a == aVar.f47606a && this.f47607b == aVar.f47607b && this.f47608c == aVar.f47608c;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f47606a), Integer.valueOf(this.f47607b), Integer.valueOf(this.f47608c));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("AudioFormat[sampleRate=");
            sb2.append(this.f47606a);
            sb2.append(", channelCount=");
            sb2.append(this.f47607b);
            sb2.append(", encoding=");
            return j0.a(sb2, this.f47608c, ']');
        }

        public a(int i10, int i11, int i12) {
            this.f47606a = i10;
            this.f47607b = i11;
            this.f47608c = i12;
            this.f47609d = r1.p1(i12) ? r1.j0(i12) * i11 : -1;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f47610b = new b(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f47611a;

        public b(@androidx.annotation.g0(from = 0) long j10) {
            com.google.common.base.j0.d(j10 >= 0);
            this.f47611a = j10;
        }
    }

    boolean b();

    void c(ByteBuffer byteBuffer);

    void d();

    ByteBuffer e();

    default void f(b bVar) {
        flush();
    }

    @Deprecated
    default void flush() {
        throw new IllegalStateException("AudioProcessor must implement at least one #flush() overload.");
    }

    a g(a aVar) throws UnhandledAudioFormatException;

    default long h(long j10) {
        return j10;
    }

    boolean isActive();

    void reset();
}