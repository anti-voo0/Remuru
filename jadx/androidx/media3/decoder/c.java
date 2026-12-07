package androidx.media3.decoder;

import android.media.MediaCodec;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: CryptoInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    public byte[] f50221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public byte[] f50222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f50223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    public int[] f50224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public int[] f50225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f50226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f50227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f50228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f50229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private final b f50230j;

    /* JADX INFO: compiled from: CryptoInfo.java */
    @x0(24)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f50231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f50232b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i10, int i11) {
            this.f50232b.set(i10, i11);
            this.f50231a.setPattern(this.f50232b);
        }

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f50231a = cryptoInfo;
            this.f50232b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f50229i = cryptoInfo;
        this.f50230j = new b(cryptoInfo);
    }

    public MediaCodec.CryptoInfo a() {
        return this.f50229i;
    }

    public void b(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f50224d == null) {
            int[] iArr = new int[1];
            this.f50224d = iArr;
            this.f50229i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f50224d;
        iArr2[0] = iArr2[0] + i10;
    }

    public void c(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f50226f = i10;
        this.f50224d = iArr;
        this.f50225e = iArr2;
        this.f50222b = bArr;
        this.f50221a = bArr2;
        this.f50223c = i11;
        this.f50227g = i12;
        this.f50228h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f50229i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        b bVar = this.f50230j;
        bVar.getClass();
        bVar.b(i12, i13);
    }
}