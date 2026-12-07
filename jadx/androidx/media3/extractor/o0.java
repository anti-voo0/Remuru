package androidx.media3.extractor;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: MpegAudioUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f56338a = 4096;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f56339b = 40000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f56340c = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f56341d = {44100, 48000, 32000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f56342e = {32000, 64000, 96000, 128000, 160000, p.f56451f, 224000, androidx.media3.extractor.a.f55077i, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f56343f = {32000, 48000, 56000, 64000, b.f55195a, 96000, 112000, 128000, 144000, 160000, 176000, p.f56451f, 224000, androidx.media3.extractor.a.f55077i};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f56344g = {32000, 48000, 56000, 64000, b.f55195a, 96000, 112000, 128000, 160000, p.f56451f, 224000, androidx.media3.extractor.a.f55077i, 320000, 384000};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f56345h = {32000, 40000, 48000, 56000, 64000, b.f55195a, 96000, 112000, 128000, 160000, p.f56451f, 224000, androidx.media3.extractor.a.f55077i, 320000};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f56346i = {8000, androidx.media3.extractor.a.f55075g, 24000, 32000, 40000, 48000, 56000, 64000, b.f55195a, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f56347j = 384;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f56348k = 1152;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f56349l = 1152;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f56350m = 576;

    /* JADX INFO: compiled from: MpegAudioUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public String f56352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f56353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f56354d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f56355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f56356f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f56357g;

        public a() {
        }

        public boolean a(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!o0.l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f56351a = i11;
            this.f56352b = o0.f56340c[3 - i12];
            int i15 = o0.f56341d[i14];
            this.f56354d = i15;
            if (i11 == 2) {
                this.f56354d = i15 / 2;
            } else if (i11 == 0) {
                this.f56354d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            this.f56357g = o0.k(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? o0.f56342e[i13 - 1] : o0.f56343f[i13 - 1];
                this.f56356f = i17;
                this.f56353c = (((i17 * 12) / this.f56354d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i18 = i12 == 2 ? o0.f56344g[i13 - 1] : o0.f56345h[i13 - 1];
                    this.f56356f = i18;
                    this.f56353c = ((i18 * 144) / this.f56354d) + i16;
                } else {
                    int i19 = o0.f56346i[i13 - 1];
                    this.f56356f = i19;
                    this.f56353c = (((i12 == 1 ? 72 : 144) * i19) / this.f56354d) + i16;
                }
            }
            this.f56355e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        public a(a aVar) {
            this.f56351a = aVar.f56351a;
            this.f56352b = aVar.f56352b;
            this.f56353c = aVar.f56353c;
            this.f56354d = aVar.f56354d;
            this.f56355e = aVar.f56355e;
            this.f56356f = aVar.f56356f;
            this.f56357g = aVar.f56357g;
        }
    }

    private o0() {
    }

    public static int j(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (!l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i15 = f56341d[i14];
        if (i11 == 2) {
            i15 /= 2;
        } else if (i11 == 0) {
            i15 /= 4;
        }
        int i16 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f56342e[i13 - 1] : f56343f[i13 - 1]) * 12) / i15) + i16) * 4;
        }
        int i17 = i11 == 3 ? i12 == 2 ? f56344g[i13 - 1] : f56345h[i13 - 1] : f56346i[i13 - 1];
        if (i11 == 3) {
            return androidx.datastore.preferences.protobuf.r.a(i17, 144, i15, i16);
        }
        return androidx.datastore.preferences.protobuf.r.a(i12 == 1 ? 72 : 144, i17, i15, i16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int i10, int i11) {
        if (i11 == 1) {
            if (i10 == 3) {
                return 1152;
            }
            return f56350m;
        }
        if (i11 == 2) {
            return 1152;
        }
        if (i11 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    public static int m(int i10) {
        int i11;
        int i12;
        if (!l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return k(i11, i12);
    }
}