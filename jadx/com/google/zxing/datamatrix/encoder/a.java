package com.google.zxing.datamatrix.encoder;

/* JADX INFO: compiled from: ASCIIEncoder.java */
/* JADX INFO: loaded from: classes5.dex */
final class a implements g {
    a() {
    }

    private static char c(char c10, char c11) {
        if (j.g(c10) && j.g(c11)) {
            return (char) ((c11 - '0') + ((c10 - '0') * 10) + 130);
        }
        throw new IllegalArgumentException("not digits: " + c10 + c11);
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public int a() {
        return 0;
    }

    @Override // com.google.zxing.datamatrix.encoder.g
    public void b(h hVar) {
        if (j.a(hVar.e(), hVar.f90712f) >= 2) {
            hVar.s(c(hVar.e().charAt(hVar.f90712f), hVar.e().charAt(hVar.f90712f + 1)));
            hVar.f90712f += 2;
            return;
        }
        char cD = hVar.d();
        int iO = j.o(hVar.e(), hVar.f90712f, 0);
        if (iO == 0) {
            if (!j.h(cD)) {
                hVar.s((char) (cD + 1));
                hVar.f90712f++;
                return;
            } else {
                hVar.s((char) 235);
                hVar.s((char) (cD - 127));
                hVar.f90712f++;
                return;
            }
        }
        if (iO == 1) {
            hVar.s((char) 230);
            hVar.p(1);
            return;
        }
        if (iO == 2) {
            hVar.s((char) 239);
            hVar.p(2);
            return;
        }
        if (iO == 3) {
            hVar.s((char) 238);
            hVar.p(3);
        } else if (iO == 4) {
            hVar.s((char) 240);
            hVar.p(4);
        } else {
            if (iO != 5) {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(iO)));
            }
            hVar.s((char) 231);
            hVar.p(5);
        }
    }
}