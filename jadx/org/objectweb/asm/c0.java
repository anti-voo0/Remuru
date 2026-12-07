package org.objectweb.asm;

/* JADX INFO: compiled from: TypePath.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f117338c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f117339d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f117340e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f117341f = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f117342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f117343b;

    c0(byte[] bArr, int i10) {
        this.f117342a = bArr;
        this.f117343b = i10;
    }

    public static c0 a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        int length = str.length();
        d dVar = new d(length);
        dVar.g(0);
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt == '[') {
                dVar.c(0, 0);
            } else if (cCharAt == '.') {
                dVar.c(1, 0);
            } else if (cCharAt == '*') {
                dVar.c(2, 0);
            } else {
                if (cCharAt < '0' || cCharAt > '9') {
                    throw new IllegalArgumentException();
                }
                int i12 = cCharAt - '0';
                while (i11 < length) {
                    int i13 = i11 + 1;
                    char cCharAt2 = str.charAt(i11);
                    if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                        i12 = ((i12 * 10) + cCharAt2) - 48;
                        i11 = i13;
                    } else {
                        if (cCharAt2 != ';') {
                            throw new IllegalArgumentException();
                        }
                        i11 = i13;
                        dVar.c(3, i12);
                    }
                }
                dVar.c(3, i12);
            }
            i10 = i11;
        }
        byte[] bArr = dVar.f117344a;
        bArr[0] = (byte) (dVar.f117345b / 2);
        return new c0(bArr, 0);
    }

    static void e(c0 c0Var, d dVar) {
        if (c0Var == null) {
            dVar.g(0);
            return;
        }
        byte[] bArr = c0Var.f117342a;
        int i10 = c0Var.f117343b;
        dVar.h(bArr, i10, (bArr[i10] * 2) + 1);
    }

    public int b() {
        return this.f117342a[this.f117343b];
    }

    public int c(int i10) {
        return this.f117342a[androidx.compose.runtime.composer.gapbuffer.b.a(i10, 2, this.f117343b, 1)];
    }

    public int d(int i10) {
        return this.f117342a[androidx.compose.runtime.composer.gapbuffer.b.a(i10, 2, this.f117343b, 2)];
    }

    public String toString() {
        int iB = b();
        StringBuilder sb2 = new StringBuilder(iB * 2);
        for (int i10 = 0; i10 < iB; i10++) {
            int iC = c(i10);
            if (iC == 0) {
                sb2.append('[');
            } else if (iC == 1) {
                sb2.append('.');
            } else if (iC == 2) {
                sb2.append('*');
            } else {
                if (iC != 3) {
                    throw new AssertionError();
                }
                sb2.append(d(i10));
                sb2.append(';');
            }
        }
        return sb2.toString();
    }
}