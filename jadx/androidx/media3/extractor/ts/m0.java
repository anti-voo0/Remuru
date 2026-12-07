package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.c1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TsPayloadReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f57423a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f57424b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f57425c = 4;

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f57426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f57428c;

        public a(String str, int i10, byte[] bArr) {
            this.f57426a = str;
            this.f57427b = i10;
            this.f57428c = bArr;
        }
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f57429f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f57430g = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f57431h = 2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f57432i = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f57434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f57435c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<a> f57436d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f57437e;

        /* JADX INFO: compiled from: TsPayloadReader.java */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public b(int i10, @androidx.annotation.q0 String str, int i11, @androidx.annotation.q0 List<a> list, byte[] bArr) {
            this.f57433a = i10;
            this.f57434b = str;
            this.f57435c = i11;
            this.f57436d = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.f57437e = bArr;
        }

        public int a() {
            int i10 = this.f57435c;
            if (i10 != 2) {
                return i10 != 3 ? 0 : 512;
            }
            return 2048;
        }
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public interface c {
        @androidx.annotation.q0
        m0 a(int i10, b bVar);

        SparseArray<m0> b();
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f57438f = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f57439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f57440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f57441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f57442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f57443e;

        public e(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        private void d() {
            if (this.f57442d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i10 = this.f57442d;
            this.f57442d = i10 == Integer.MIN_VALUE ? this.f57440b : i10 + this.f57441c;
            this.f57443e = this.f57439a + this.f57442d;
        }

        public String b() {
            d();
            return this.f57443e;
        }

        public int c() {
            d();
            return this.f57442d;
        }

        public e(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + "/";
            } else {
                str = "";
            }
            this.f57439a = str;
            this.f57440b = i11;
            this.f57441c = i12;
            this.f57442d = Integer.MIN_VALUE;
            this.f57443e = "";
        }
    }

    void a(s0 s0Var, int i10) throws ParserException;

    void b();

    void c(c1 c1Var, androidx.media3.extractor.u uVar, e eVar);
}