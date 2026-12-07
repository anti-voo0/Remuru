package androidx.media3.extractor.flv;

import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.flv.TagPayloadReader;
import java.util.Collections;

/* JADX INFO: compiled from: AudioTagPayloadReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class a extends TagPayloadReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f55408e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f55409f = 7;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f55410g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f55411h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f55412i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f55413j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f55414k = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f55417d;

    public a(a1 a1Var) {
        super(a1Var);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(s0 s0Var) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f55415b) {
            s0Var.l0(1);
        } else {
            int iU = s0Var.U();
            int i10 = (iU >> 4) & 15;
            this.f55417d = i10;
            if (i10 == 2) {
                int i11 = f55414k[(iU >> 2) & 3];
                m0.b bVar = new m0.b();
                bVar.X("video/x-flv");
                bVar.A0("audio/mpeg");
                bVar.U(1);
                bVar.B0(i11);
                this.f55407a.e(bVar.Q());
                this.f55416c = true;
            } else if (i10 == 7 || i10 == 8) {
                String str = i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                m0.b bVar2 = new m0.b();
                bVar2.X("video/x-flv");
                bVar2.A0(str);
                bVar2.U(1);
                bVar2.B0(8000);
                this.f55407a.e(bVar2.Q());
                this.f55416c = true;
            } else if (i10 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f55417d);
            }
            this.f55415b = true;
        }
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(s0 s0Var, long j10) throws ParserException {
        if (this.f55417d == 2) {
            int iA = s0Var.a();
            this.f55407a.b(s0Var, iA);
            this.f55407a.g(j10, 1, iA, 0, null);
            return true;
        }
        int iU = s0Var.U();
        if (iU != 0 || this.f55416c) {
            if (this.f55417d == 10 && iU != 1) {
                return false;
            }
            int iA2 = s0Var.a();
            this.f55407a.b(s0Var, iA2);
            this.f55407a.g(j10, 1, iA2, 0, null);
            return true;
        }
        int iA3 = s0Var.a();
        byte[] bArr = new byte[iA3];
        s0Var.w(bArr, 0, iA3);
        a.c cVarF = androidx.media3.extractor.a.f(bArr);
        m0.b bVar = new m0.b();
        bVar.X("video/x-flv");
        bVar.A0("audio/mp4a-latm");
        bVar.V(cVarF.f55093c);
        bVar.U(cVarF.f55092b);
        bVar.B0(cVarF.f55091a);
        bVar.l0(Collections.singletonList(bArr));
        this.f55407a.e(bVar.Q());
        this.f55416c = true;
        return false;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    public void d() {
    }
}