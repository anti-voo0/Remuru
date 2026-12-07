package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;

/* JADX INFO: compiled from: WavUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f55359a = 1380533830;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f55360b = 1463899717;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f55361c = 1718449184;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f55362d = 1684108385;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f55363e = 1380333108;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f55364f = 1685272116;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f55365g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f55366h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f55367i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f55368j = 7;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f55369k = 17;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f55370l = 65534;

    private f1() {
    }

    public static int a(int i10, int i11) {
        if (i10 != 1) {
            if (i10 == 3) {
                return i11 == 32 ? 4 : 0;
            }
            if (i10 != 65534) {
                return 0;
            }
        }
        return r1.H0(i11);
    }

    public static int b(int i10) {
        if (i10 == 2 || i10 == 3) {
            return 1;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 21 || i10 == 22) {
            return 1;
        }
        throw new IllegalArgumentException();
    }
}