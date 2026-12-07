package androidx.media3.extractor.text;

import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: SubtitleParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface q {

    /* JADX INFO: compiled from: SubtitleParser.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f56755a = new C0474a();

        /* JADX INFO: renamed from: androidx.media3.extractor.text.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubtitleParser.java */
        class C0474a implements a {
            C0474a() {
            }

            @Override // androidx.media3.extractor.text.q.a
            public boolean a(m0 m0Var) {
                return false;
            }

            @Override // androidx.media3.extractor.text.q.a
            public int b(m0 m0Var) {
                return 1;
            }

            @Override // androidx.media3.extractor.text.q.a
            public q c(m0 m0Var) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }
        }

        boolean a(m0 m0Var);

        int b(m0 m0Var);

        q c(m0 m0Var);
    }

    /* JADX INFO: compiled from: SubtitleParser.java */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f56756c = new b(-9223372036854775807L, false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f56757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f56758b;

        private b(long j10, boolean z10) {
            this.f56757a = j10;
            this.f56758b = z10;
        }

        public static b b() {
            return f56756c;
        }

        public static b c(long j10) {
            return new b(j10, true);
        }

        public static b d(long j10) {
            return new b(j10, false);
        }
    }

    void a(byte[] bArr, int i10, int i11, b bVar, androidx.media3.common.util.r<d> rVar);

    int b();

    default void c(byte[] bArr, b bVar, androidx.media3.common.util.r<d> rVar) {
        a(bArr, 0, bArr.length, bVar, rVar);
    }

    default j d(byte[] bArr, int i10, int i11) {
        final k6.a aVarS = k6.s();
        a(bArr, i10, i11, b.f56756c, new androidx.media3.common.util.r() { // from class: androidx.media3.extractor.text.p
            @Override // androidx.media3.common.util.r
            public final void accept(Object obj) {
                aVarS.j((d) obj);
            }
        });
        return new f(aVarS.e());
    }

    default void reset() {
    }
}