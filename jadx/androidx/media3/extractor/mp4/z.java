package androidx.media3.extractor.mp4;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.extractor.a1;
import com.google.common.base.j0;

/* JADX INFO: compiled from: TrackEncryptionBox.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f56304f = "TrackEncryptionBox";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f56305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final String f56306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a1.a f56307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f56308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public final byte[] f56309e;

    public z(boolean z10, @q0 String str, int i10, byte[] bArr, int i11, int i12, @q0 byte[] bArr2) {
        j0.d((bArr2 == null) ^ (i10 == 0));
        this.f56305a = z10;
        this.f56306b = str;
        this.f56308d = i10;
        this.f56309e = bArr2;
        this.f56307c = new a1.a(a(str), bArr, i11, i12);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int a(@q0 String str) {
        if (str == null) {
            return 1;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b10 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b10 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b10 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b10 = 3;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 1:
                return 2;
            default:
                androidx.media3.common.util.c0.n("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}