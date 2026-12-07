package com.google.zxing.aztec.encoder;

import kotlin.text.Typography;

/* JADX INFO: compiled from: BinaryShiftToken.java */
/* JADX INFO: loaded from: classes5.dex */
final class b extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f90466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f90467d;

    b(g gVar, int i10, int i11) {
        super(gVar);
        this.f90466c = (short) i10;
        this.f90467d = (short) i11;
    }

    @Override // com.google.zxing.aztec.encoder.g
    public void c(com.google.zxing.common.a aVar, byte[] bArr) {
        int i10 = 0;
        while (true) {
            short s10 = this.f90467d;
            if (i10 >= s10) {
                return;
            }
            if (i10 == 0 || (i10 == 31 && s10 <= 62)) {
                aVar.c(31, 5);
                short s11 = this.f90467d;
                if (s11 > 62) {
                    aVar.c(s11 - 31, 16);
                } else if (i10 == 0) {
                    aVar.c(Math.min((int) s11, 31), 5);
                } else {
                    aVar.c(s11 - 31, 5);
                }
            }
            aVar.c(bArr[this.f90466c + i10], 8);
            i10++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append((int) this.f90466c);
        sb2.append("::");
        sb2.append((this.f90466c + this.f90467d) - 1);
        sb2.append(Typography.f108791f);
        return sb2.toString();
    }
}