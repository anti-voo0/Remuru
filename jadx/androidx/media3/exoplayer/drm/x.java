package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.os.PersistableBundle;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.analytics.j4;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: ExoMediaDrm.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @h1
    public static final int f51784a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @h1
    public static final int f51785b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @h1
    public static final int f51786c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @h1
    public static final int f51787d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @h1
    public static final int f51788e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @h1
    public static final int f51789f = 3;

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f51790a;

        public a(x xVar) {
            this.f51790a = xVar;
        }

        @Override // androidx.media3.exoplayer.drm.x.g
        public x a(UUID uuid) {
            this.f51790a.a();
            return this.f51790a;
        }
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f51791d = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f51792e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f51793f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f51794g = 2;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f51795h = 3;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f51796i = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f51797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f51798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f51799c;

        /* JADX INFO: compiled from: ExoMediaDrm.java */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public b(byte[] bArr, String str) {
            this(bArr, str, Integer.MIN_VALUE);
        }

        public byte[] a() {
            return this.f51797a;
        }

        public String b() {
            return this.f51798b;
        }

        public int c() {
            return this.f51799c;
        }

        public b(byte[] bArr, String str, int i10) {
            this.f51797a = bArr;
            this.f51798b = str;
            this.f51799c = i10;
        }
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f51800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f51801b;

        public c(int i10, byte[] bArr) {
            this.f51800a = i10;
            this.f51801b = bArr;
        }

        public byte[] a() {
            return this.f51801b;
        }

        public int b() {
            return this.f51800a;
        }
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface d {
        void a(x xVar, @androidx.annotation.q0 byte[] bArr, int i10, int i11, @androidx.annotation.q0 byte[] bArr2);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface e {
        void a(x xVar, byte[] bArr, long j10);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface f {
        void a(x xVar, byte[] bArr, List<c> list, boolean z10);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface g {
        x a(UUID uuid);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f51802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f51803b;

        public h(byte[] bArr, String str) {
            this.f51802a = bArr;
            this.f51803b = str;
        }

        public byte[] a() {
            return this.f51802a;
        }

        public String b() {
            return this.f51803b;
        }
    }

    void a();

    Map<String, String> b(byte[] bArr);

    h c();

    default List<byte[]> d() {
        throw new UnsupportedOperationException();
    }

    byte[] e() throws MediaDrmException;

    void f(byte[] bArr, byte[] bArr2);

    void g(String str, String str2);

    @androidx.annotation.q0
    PersistableBundle getMetrics();

    default void h(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    void i(String str, byte[] bArr);

    String j(String str);

    @androidx.annotation.q0
    byte[] k(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    default void l(byte[] bArr, j4 j4Var) {
    }

    void m(@androidx.annotation.q0 e eVar);

    void n(byte[] bArr) throws DeniedByServerException;

    int o();

    androidx.media3.decoder.b p(byte[] bArr) throws MediaCryptoException;

    void q(@androidx.annotation.q0 f fVar);

    boolean r(byte[] bArr, String str);

    void release();

    void s(byte[] bArr);

    byte[] t(String str);

    void u(@androidx.annotation.q0 d dVar);

    b v(byte[] bArr, @androidx.annotation.q0 List<DrmInitData.SchemeData> list, int i10, @androidx.annotation.q0 HashMap<String, String> map) throws NotProvisionedException;
}