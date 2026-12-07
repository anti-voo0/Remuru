package org.objectweb.asm.signature;

/* JADX INFO: compiled from: SignatureReader.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f117576a;

    public a(String str) {
        this.f117576a = str;
    }

    private static int c(String str, int i10, b bVar) {
        int i11;
        char cCharAt;
        int iC = i10 + 1;
        char cCharAt2 = str.charAt(i10);
        if (cCharAt2 != 'F') {
            if (cCharAt2 == 'L') {
                boolean z10 = false;
                boolean z11 = false;
                while (true) {
                    int i12 = iC;
                    while (true) {
                        i11 = iC + 1;
                        cCharAt = str.charAt(iC);
                        if (cCharAt == '.' || cCharAt == ';') {
                            break;
                        }
                        if (cCharAt == '<') {
                            String strSubstring = str.substring(i12, iC);
                            if (z11) {
                                bVar.h(strSubstring);
                            } else {
                                bVar.d(strSubstring);
                            }
                            iC = i11;
                            while (true) {
                                char cCharAt3 = str.charAt(iC);
                                if (cCharAt3 == '>') {
                                    break;
                                }
                                if (cCharAt3 != '*') {
                                    iC = (cCharAt3 == '+' || cCharAt3 == '-') ? c(str, iC + 1, bVar.n(cCharAt3)) : c(str, iC, bVar.n(b.f117579d));
                                } else {
                                    iC++;
                                    bVar.o();
                                }
                            }
                            z10 = true;
                        } else {
                            iC = i11;
                        }
                    }
                    if (!z10) {
                        String strSubstring2 = str.substring(i12, iC);
                        if (z11) {
                            bVar.h(strSubstring2);
                        } else {
                            bVar.d(strSubstring2);
                        }
                    }
                    if (cCharAt == ';') {
                        bVar.e();
                        return i11;
                    }
                    z10 = false;
                    z11 = true;
                    iC = i11;
                }
            } else if (cCharAt2 != 'V' && cCharAt2 != 'I' && cCharAt2 != 'J' && cCharAt2 != 'S') {
                if (cCharAt2 == 'T') {
                    int iIndexOf = str.indexOf(59, iC);
                    bVar.p(str.substring(iC, iIndexOf));
                    return iIndexOf + 1;
                }
                if (cCharAt2 != 'Z') {
                    if (cCharAt2 == '[') {
                        return c(str, iC, bVar.a());
                    }
                    switch (cCharAt2) {
                        case 'B':
                        case 'C':
                        case 'D':
                            break;
                        default:
                            throw new IllegalArgumentException();
                    }
                }
            }
        }
        bVar.b(cCharAt2);
        return iC;
    }

    public void a(b bVar) {
        char cCharAt;
        String str = this.f117576a;
        int length = str.length();
        int i10 = 0;
        if (str.charAt(0) == '<') {
            i10 = 2;
            do {
                int iIndexOf = str.indexOf(58, i10);
                bVar.g(str.substring(i10 - 1, iIndexOf));
                int iC = iIndexOf + 1;
                char cCharAt2 = str.charAt(iC);
                if (cCharAt2 == 'L' || cCharAt2 == '[' || cCharAt2 == 'T') {
                    iC = c(str, iC, bVar.c());
                }
                while (true) {
                    i10 = iC + 1;
                    cCharAt = str.charAt(iC);
                    if (cCharAt != ':') {
                        break;
                    } else {
                        iC = c(str, i10, bVar.j());
                    }
                }
            } while (cCharAt != '>');
        }
        if (str.charAt(i10) != '(') {
            int iC2 = c(str, i10, bVar.m());
            while (iC2 < length) {
                iC2 = c(str, iC2, bVar.i());
            }
        } else {
            int iC3 = i10 + 1;
            while (str.charAt(iC3) != ')') {
                iC3 = c(str, iC3, bVar.k());
            }
            int iC4 = c(str, iC3 + 1, bVar.l());
            while (iC4 < length) {
                iC4 = c(str, iC4 + 1, bVar.f());
            }
        }
    }

    public void b(b bVar) {
        c(this.f117576a, 0, bVar);
    }
}