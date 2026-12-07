package com.google.zxing.datamatrix.encoder;

import org.objectweb.asm.w;

/* JADX INFO: compiled from: Base256Encoder.java */
/* JADX INFO: loaded from: classes5.dex */
final class b implements g {
    b() {
    }

    private static char c(char c10, int i10) {
        int i11 = ((i10 * w.J2) % 255) + 1 + c10;
        return i11 <= 255 ? (char) i11 : (char) (i11 - 256);
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public int a() {
        return 5;
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public void b(h hVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            if (!hVar.j()) {
                break;
            }
            sb2.append(hVar.d());
            hVar.f90712f++;
            if (j.o(hVar.e(), hVar.f90712f, 5) != 5) {
                hVar.p(0);
                break;
            }
        }
        int length = sb2.length() - 1;
        int iA = hVar.a() + length + 1;
        hVar.r(iA);
        boolean z10 = hVar.h().b() - iA > 0;
        if (hVar.j() || z10) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
                }
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length2 = sb2.length();
        for (int i10 = 0; i10 < length2; i10++) {
            hVar.s(c(sb2.charAt(i10), hVar.a() + 1));
        }
    }
}