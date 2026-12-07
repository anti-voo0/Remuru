package com.loc;

/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes5.dex */
public class ep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f92118a = true;

    /* JADX INFO: compiled from: Base64.java */
    static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f92119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f92120b;

        a() {
        }
    }

    /* JADX INFO: compiled from: Base64.java */
    static class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int[] f92121c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int[] f92122d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f92123e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f92124f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int[] f92125g;

        public b(byte[] bArr) {
            this.f92119a = bArr;
            this.f92125g = f92121c;
            this.f92123e = 0;
            this.f92124f = 0;
        }

        public final boolean a(byte[] bArr, int i10) {
            int i11 = this.f92123e;
            if (i11 == 6) {
                return false;
            }
            int i12 = this.f92124f;
            byte[] bArr2 = this.f92119a;
            int[] iArr = this.f92125g;
            int i13 = 0;
            int i14 = 0;
            while (i13 < i10) {
                if (i11 == 0) {
                    while (true) {
                        int i15 = i13 + 4;
                        if (i15 > i10 || (i12 = (iArr[bArr[i13] & 255] << 18) | (iArr[bArr[i13 + 1] & 255] << 12) | (iArr[bArr[i13 + 2] & 255] << 6) | iArr[bArr[i13 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i14 + 2] = (byte) i12;
                        bArr2[i14 + 1] = (byte) (i12 >> 8);
                        bArr2[i14] = (byte) (i12 >> 16);
                        i14 += 3;
                        i13 = i15;
                    }
                    if (i13 >= i10) {
                        break;
                    }
                }
                int i16 = i13 + 1;
                int i17 = iArr[bArr[i13] & 255];
                if (i11 != 0) {
                    if (i11 == 1) {
                        if (i17 < 0) {
                            if (i17 != -1) {
                                this.f92123e = 6;
                                return false;
                            }
                        }
                        i12 = (i12 << 6) | i17;
                    } else if (i11 == 2) {
                        if (i17 < 0) {
                            if (i17 == -2) {
                                bArr2[i14] = (byte) (i12 >> 4);
                                i14++;
                                i11 = 4;
                            } else if (i17 != -1) {
                                this.f92123e = 6;
                                return false;
                            }
                        }
                        i12 = (i12 << 6) | i17;
                    } else if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5 && i17 != -1) {
                                this.f92123e = 6;
                                return false;
                            }
                        } else if (i17 != -2) {
                            if (i17 != -1) {
                                this.f92123e = 6;
                                return false;
                            }
                        }
                    } else if (i17 >= 0) {
                        i12 = (i12 << 6) | i17;
                        bArr2[i14 + 2] = (byte) i12;
                        bArr2[i14 + 1] = (byte) (i12 >> 8);
                        bArr2[i14] = (byte) (i12 >> 16);
                        i14 += 3;
                        i11 = 0;
                    } else if (i17 == -2) {
                        bArr2[i14 + 1] = (byte) (i12 >> 2);
                        bArr2[i14] = (byte) (i12 >> 10);
                        i14 += 2;
                        i11 = 5;
                    } else if (i17 != -1) {
                        this.f92123e = 6;
                        return false;
                    }
                    i11++;
                } else if (i17 >= 0) {
                    i11++;
                    i12 = i17;
                } else if (i17 != -1) {
                    this.f92123e = 6;
                    return false;
                }
                i13 = i16;
            }
            if (i11 == 1) {
                this.f92123e = 6;
                return false;
            }
            if (i11 == 2) {
                bArr2[i14] = (byte) (i12 >> 4);
                i14++;
            } else if (i11 == 3) {
                int i18 = i14 + 1;
                bArr2[i14] = (byte) (i12 >> 10);
                i14 += 2;
                bArr2[i18] = (byte) (i12 >> 2);
            } else if (i11 == 4) {
                this.f92123e = 6;
                return false;
            }
            this.f92123e = i11;
            this.f92120b = i14;
            return true;
        }
    }

    private ep() {
    }

    public static byte[] a(byte[] bArr) {
        return a(bArr, bArr.length);
    }

    private static byte[] a(byte[] bArr, int i10) {
        b bVar = new b(new byte[(i10 * 3) / 4]);
        if (!bVar.a(bArr, i10)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i11 = bVar.f92120b;
        byte[] bArr2 = bVar.f92119a;
        if (i11 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i11];
        System.arraycopy(bArr2, 0, bArr3, 0, i11);
        return bArr3;
    }
}