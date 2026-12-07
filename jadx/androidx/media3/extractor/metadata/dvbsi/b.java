package androidx.media3.extractor.metadata.dvbsi;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.extractor.metadata.d;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: compiled from: AppInfoTableDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f55578a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f55579b = 21;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f55580c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f55581d = 116;

    @q0
    private static g1 c(r0 r0Var) {
        r0Var.s(12);
        int iD = (r0Var.d() + r0Var.h(12)) - 4;
        r0Var.s(44);
        r0Var.t(r0Var.h(12));
        r0Var.s(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM = null;
            if (r0Var.d() >= iD) {
                break;
            }
            r0Var.s(48);
            int iH = r0Var.h(8);
            r0Var.s(4);
            int iD2 = r0Var.d() + r0Var.h(12);
            String strM2 = null;
            while (r0Var.d() < iD2) {
                int iH2 = r0Var.h(8);
                int iH3 = r0Var.h(8);
                int iD3 = r0Var.d() + iH3;
                if (iH2 == 2) {
                    int iH4 = r0Var.h(16);
                    r0Var.s(8);
                    if (iH4 == 3) {
                        while (r0Var.d() < iD3) {
                            strM = r0Var.m(r0Var.h(8), StandardCharsets.US_ASCII);
                            int iH5 = r0Var.h(8);
                            for (int i10 = 0; i10 < iH5; i10++) {
                                r0Var.t(r0Var.h(8));
                            }
                        }
                    }
                } else if (iH2 == 21) {
                    strM2 = r0Var.m(iH3, StandardCharsets.US_ASCII);
                }
                r0Var.q(iD3 * 8);
            }
            r0Var.q(iD2 * 8);
            if (strM != null && strM2 != null) {
                arrayList.add(new a(iH, strM.concat(strM2)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new g1(arrayList);
    }

    @Override // androidx.media3.extractor.metadata.d
    @q0
    protected g1 b(androidx.media3.extractor.metadata.b bVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return c(new r0(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}