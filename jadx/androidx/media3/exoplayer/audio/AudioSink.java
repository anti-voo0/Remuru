package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.exoplayer.analytics.j4;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface AudioSink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f50775a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f50776b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f50777c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f50778d = Long.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f50779e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f50780f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f50781g = 2;

    public static final class UnexpectedDiscontinuityException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f50786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f50787b;

        /* JADX WARN: Illegal instructions before constructor call */
        public UnexpectedDiscontinuityException(long j10, long j11) {
            StringBuilder sbA = androidx.compose.runtime.snapshots.p0.a("Unexpected audio track timestamp discontinuity: expected ", j11, ", got ");
            sbA.append(j10);
            super(sbA.toString());
            this.f50786a = j10;
            this.f50787b = j11;
        }
    }

    public static final class WriteException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f50788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f50789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.common.m0 f50790c;

        public WriteException(int i10, androidx.media3.common.m0 m0Var, boolean z10) {
            super(android.support.v4.media.a.a("AudioTrack write failed: ", i10));
            this.f50789b = z10;
            this.f50788a = i10;
            this.f50790c = m0Var;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f50791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f50792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f50793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f50794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f50795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f50796f;

        public a(int i10, int i11, int i12, boolean z10, boolean z11, int i13) {
            this.f50791a = i10;
            this.f50792b = i11;
            this.f50793c = i12;
            this.f50794d = z10;
            this.f50795e = z11;
            this.f50796f = i13;
        }
    }

    public interface b {
        default void a(long j10) {
        }

        default void b(int i10) {
        }

        default void c(a aVar) {
        }

        default void d(a aVar) {
        }

        void e(boolean z10);

        default void f(Exception exc) {
        }

        default void g() {
        }

        void h(int i10, long j10, long j11);

        default void i() {
        }

        default void j() {
        }

        void k();

        default void l() {
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    default void A(AudioOutputProvider audioOutputProvider) {
        throw new UnsupportedOperationException("AudioSink doesn't support setAudioOutputProvider");
    }

    boolean B(ByteBuffer byteBuffer, long j10, int i10) throws WriteException, InitializationException;

    void C() throws WriteException;

    long D(boolean z10);

    default void E(long j10) {
    }

    void F();

    boolean a(androidx.media3.common.m0 m0Var);

    boolean b();

    void c(androidx.media3.common.l1 l1Var);

    androidx.media3.common.l1 d();

    default void e(@androidx.annotation.q0 j4 j4Var) {
    }

    @androidx.annotation.q0
    androidx.media3.common.h f();

    void flush();

    void g(float f10);

    default void h(androidx.media3.common.util.k kVar) {
    }

    default void i(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
    }

    default void j(int i10) {
    }

    @androidx.annotation.x0(29)
    default void k(int i10, int i11) {
    }

    void l(androidx.media3.common.h hVar);

    boolean m();

    void n(androidx.media3.common.m mVar);

    void o(int i10);

    long p();

    void pause();

    void play();

    void q(b bVar);

    @androidx.annotation.x0(29)
    default void r(int i10) {
    }

    default void release() {
    }

    void reset();

    void s();

    void t(boolean z10);

    void u(androidx.media3.common.m0 m0Var, int i10, @androidx.annotation.q0 int[] iArr) throws ConfigurationException;

    void v();

    @androidx.annotation.q0
    default e w() {
        return null;
    }

    int x(androidx.media3.common.m0 m0Var);

    default q y(androidx.media3.common.m0 m0Var) {
        return q.f51124d;
    }

    boolean z();

    public static final class ConfigurationException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.m0 f50782a;

        public ConfigurationException(Throwable th, androidx.media3.common.m0 m0Var) {
            super(th);
            this.f50782a = m0Var;
        }

        public ConfigurationException(String str, androidx.media3.common.m0 m0Var) {
            super(str);
            this.f50782a = m0Var;
        }
    }

    public static final class InitializationException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f50783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f50784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.common.m0 f50785c;

        public InitializationException(String str, int i10, androidx.media3.common.m0 m0Var, boolean z10, @androidx.annotation.q0 Throwable th) {
            super(str, th);
            this.f50783a = i10;
            this.f50784b = z10;
            this.f50785c = m0Var;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public InitializationException(int i10, int i11, int i12, int i13, int i14, androidx.media3.common.m0 m0Var, boolean z10, @androidx.annotation.q0 Exception exc) {
            StringBuilder sbA = androidx.camera.camera2.internal.i1.a("AudioTrack init failed ", i10, " Config(", i11, ", ");
            androidx.compose.ui.spatial.d.a(sbA, i12, ", ", i13, ", ");
            sbA.append(i14);
            sbA.append(") ");
            sbA.append(m0Var);
            sbA.append(z10 ? " (recoverable)" : "");
            this(sbA.toString(), i10, m0Var, z10, exc);
        }
    }
}