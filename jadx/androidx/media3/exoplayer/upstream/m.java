package androidx.media3.exoplayer.upstream;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.source.c0;
import androidx.media3.exoplayer.source.g0;
import com.google.common.base.j0;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f54415a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f54416b = 2;

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f54418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f54419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f54420d;

        public a(int i10, int i11, int i12, int i13) {
            this.f54417a = i10;
            this.f54418b = i11;
            this.f54419c = i12;
            this.f54420d = i13;
        }

        public boolean a(int i10) {
            return i10 == 1 ? this.f54417a - this.f54418b > 1 : this.f54419c - this.f54420d > 1;
        }
    }

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f54422b;

        public b(int i10, long j10) {
            j0.d(j10 >= 0);
            this.f54421a = i10;
            this.f54422b = j10;
        }
    }

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c0 f54423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g0 f54424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f54425c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f54426d;

        public d(c0 c0Var, g0 g0Var, IOException iOException, int i10) {
            this.f54423a = c0Var;
            this.f54424b = g0Var;
            this.f54425c = iOException;
            this.f54426d = i10;
        }
    }

    default void a(long j10) {
    }

    @q0
    b b(a aVar, d dVar);

    long c(d dVar);

    int d(int i10);
}