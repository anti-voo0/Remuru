package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public interface AudioOutputProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f50721a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f50722b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f50723c = 0;

    public static final class ConfigurationException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConfigurationException(String str) {
            super(str);
            str.getClass();
        }
    }

    public static final class InitializationException extends Exception {
        public InitializationException() {
        }

        public InitializationException(Throwable th) {
            super(th);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.m0 f50724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.common.h f50725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public final AudioDeviceInfo f50726c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f50727d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f50728e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f50729f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f50730g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f50731h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f50732i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f50733j;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.media3.common.m0 f50734a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private androidx.media3.common.h f50735b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @androidx.annotation.q0
            private AudioDeviceInfo f50736c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f50737d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f50738e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f50739f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f50740g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private int f50741h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f50742i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private int f50743j;

            public b k() {
                return new b(this);
            }

            @y5.a
            public a l(androidx.media3.common.h hVar) {
                this.f50735b = hVar;
                return this;
            }

            @y5.a
            public a m(int i10) {
                this.f50740g = i10;
                return this;
            }

            @y5.a
            public a n(boolean z10) {
                this.f50737d = z10;
                return this;
            }

            @y5.a
            public a o(boolean z10) {
                this.f50739f = z10;
                return this;
            }

            @y5.a
            public a p(boolean z10) {
                this.f50738e = z10;
                return this;
            }

            @y5.a
            public a q(boolean z10) {
                this.f50742i = z10;
                return this;
            }

            @y5.a
            public a r(int i10) {
                this.f50743j = i10;
                return this;
            }

            @y5.a
            public a s(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
                this.f50736c = audioDeviceInfo;
                return this;
            }

            @y5.a
            public a t(int i10) {
                this.f50741h = i10;
                return this;
            }

            public a(androidx.media3.common.m0 m0Var) {
                this.f50734a = m0Var;
                this.f50735b = androidx.media3.common.h.f48100i;
                this.f50740g = 0;
                this.f50741h = -1;
                this.f50743j = -1;
            }

            private a(b bVar) {
                this.f50734a = bVar.f50724a;
                this.f50735b = bVar.f50725b;
                this.f50736c = bVar.f50726c;
                this.f50737d = bVar.f50727d;
                this.f50738e = bVar.f50728e;
                this.f50739f = bVar.f50729f;
                this.f50740g = bVar.f50730g;
                this.f50741h = bVar.f50731h;
                this.f50742i = bVar.f50732i;
                this.f50743j = bVar.f50733j;
            }
        }

        public a a() {
            return new a();
        }

        private b(a aVar) {
            this.f50724a = aVar.f50734a;
            this.f50725b = aVar.f50735b;
            this.f50726c = aVar.f50736c;
            this.f50727d = aVar.f50737d;
            this.f50728e = aVar.f50738e;
            this.f50729f = aVar.f50739f;
            this.f50730g = aVar.f50740g;
            this.f50731h = aVar.f50741h;
            this.f50732i = aVar.f50742i;
            this.f50733j = aVar.f50743j;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f50744e = new a().e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f50745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f50746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f50747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f50748d;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f50749a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f50750b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f50751c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f50752d;

            public c e() {
                if (this.f50749a || !(this.f50750b || this.f50751c)) {
                    return new c(this);
                }
                throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            }

            @y5.a
            public a f(int i10) {
                this.f50752d = i10;
                return this;
            }

            @y5.a
            public a g(boolean z10) {
                this.f50749a = z10;
                return this;
            }

            @y5.a
            public a h(boolean z10) {
                this.f50750b = z10;
                return this;
            }

            @y5.a
            public a i(boolean z10) {
                this.f50751c = z10;
                return this;
            }

            public a() {
                this.f50752d = 0;
            }

            private a(c cVar) {
                this.f50749a = cVar.f50745a;
                this.f50750b = cVar.f50746b;
                this.f50751c = cVar.f50747c;
                this.f50752d = cVar.f50748d;
            }
        }

        public a a() {
            return new a();
        }

        private c(a aVar) {
            this.f50745a = aVar.f50749a;
            this.f50746b = aVar.f50750b;
            this.f50747c = aVar.f50751c;
            this.f50748d = aVar.f50752d;
        }
    }

    public interface d {
        void a();
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f50753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f50754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f50755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f50756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f50757e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f50758f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final androidx.media3.common.h f50759g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f50760h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f50761i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f50762j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f50763k;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f50764a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f50765b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f50766c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f50767d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f50768e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f50769f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private androidx.media3.common.h f50770g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private int f50771h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f50772i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f50773j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f50774k;

            public e l() {
                return new e(this);
            }

            @y5.a
            public a m(androidx.media3.common.h hVar) {
                this.f50770g = hVar;
                return this;
            }

            @y5.a
            public a n(int i10) {
                this.f50771h = i10;
                return this;
            }

            @y5.a
            public a o(int i10) {
                this.f50769f = i10;
                return this;
            }

            @y5.a
            public a p(int i10) {
                this.f50766c = i10;
                return this;
            }

            @y5.a
            public a q(int i10) {
                this.f50764a = i10;
                return this;
            }

            @y5.a
            public a r(boolean z10) {
                this.f50768e = z10;
                return this;
            }

            @y5.a
            public a s(boolean z10) {
                this.f50767d = z10;
                return this;
            }

            @y5.a
            public a t(int i10) {
                this.f50765b = i10;
                return this;
            }

            @y5.a
            public a u(boolean z10) {
                this.f50774k = z10;
                return this;
            }

            @y5.a
            public a v(boolean z10) {
                this.f50773j = z10;
                return this;
            }

            @y5.a
            public a w(int i10) {
                this.f50772i = i10;
                return this;
            }

            public a() {
                this.f50770g = androidx.media3.common.h.f48100i;
                this.f50771h = 0;
                this.f50772i = -1;
            }

            private a(e eVar) {
                this.f50764a = eVar.f50753a;
                this.f50765b = eVar.f50754b;
                this.f50766c = eVar.f50755c;
                this.f50767d = eVar.f50756d;
                this.f50768e = eVar.f50757e;
                this.f50769f = eVar.f50758f;
                this.f50770g = eVar.f50759g;
                this.f50771h = eVar.f50760h;
                this.f50772i = eVar.f50761i;
                this.f50773j = eVar.f50762j;
                this.f50774k = eVar.f50763k;
            }
        }

        public a a() {
            return new a();
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f50753a == eVar.f50753a && this.f50754b == eVar.f50754b && this.f50755c == eVar.f50755c && this.f50756d == eVar.f50756d && this.f50757e == eVar.f50757e && this.f50758f == eVar.f50758f && this.f50760h == eVar.f50760h && this.f50761i == eVar.f50761i && this.f50762j == eVar.f50762j && this.f50763k == eVar.f50763k && this.f50759g.equals(eVar.f50759g)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f50753a), Integer.valueOf(this.f50754b), Integer.valueOf(this.f50755c), Boolean.valueOf(this.f50756d), Boolean.valueOf(this.f50757e), Integer.valueOf(this.f50758f), this.f50759g, Integer.valueOf(this.f50760h), Integer.valueOf(this.f50761i), Boolean.valueOf(this.f50763k), Boolean.valueOf(this.f50762j));
        }

        private e(a aVar) {
            this.f50753a = aVar.f50764a;
            this.f50754b = aVar.f50765b;
            this.f50755c = aVar.f50766c;
            this.f50756d = aVar.f50767d;
            this.f50757e = aVar.f50768e;
            this.f50758f = aVar.f50769f;
            this.f50759g = aVar.f50770g;
            this.f50760h = aVar.f50771h;
            this.f50761i = aVar.f50772i;
            this.f50762j = aVar.f50773j;
            this.f50763k = aVar.f50774k;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    @androidx.media3.common.util.h1
    default void h(androidx.media3.common.util.k kVar) {
    }

    c i(b bVar);

    void j(d dVar);

    AudioOutput k(e eVar) throws InitializationException;

    e l(b bVar) throws ConfigurationException;

    void m(d dVar);

    void release();
}