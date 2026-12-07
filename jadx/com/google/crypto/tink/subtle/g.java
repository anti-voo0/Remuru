package com.google.crypto.tink.subtle;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import kotlin.io.encoding.Base64;

/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f87829a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f87830b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f87831c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f87832d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f87833e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f87834f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f87835g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ boolean f87836h = false;

    /* JADX INFO: compiled from: Base64.java */
    static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f87837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f87838b;

        a() {
        }

        public abstract int a(int len);

        public abstract boolean b(byte[] input, int offset, int len, boolean finish);
    }

    /* JADX INFO: compiled from: Base64.java */
    static class b extends a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int[] f87839f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int[] f87840g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f87841h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f87842i = -2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f87843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f87844d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f87845e;

        public b(int flags, byte[] output) {
            this.f87837a = output;
            this.f87845e = (flags & 8) == 0 ? f87839f : f87840g;
            this.f87843c = 0;
            this.f87844d = 0;
        }

        @Override // com.google.crypto.tink.subtle.g.a
        public int a(int len) {
            return androidx.datastore.preferences.protobuf.r.a(len, 3, 4, 10);
        }

        @Override // com.google.crypto.tink.subtle.g.a
        public boolean b(byte[] input, int offset, int len, boolean finish) {
            int i10 = this.f87843c;
            if (i10 == 6) {
                return false;
            }
            int i11 = len + offset;
            int i12 = this.f87844d;
            byte[] bArr = this.f87837a;
            int[] iArr = this.f87845e;
            int i13 = 0;
            int i14 = i12;
            int i15 = i10;
            int i16 = offset;
            while (i16 < i11) {
                if (i15 == 0) {
                    while (true) {
                        int i17 = i16 + 4;
                        if (i17 > i11 || (i14 = (iArr[input[i16] & 255] << 18) | (iArr[input[i16 + 1] & 255] << 12) | (iArr[input[i16 + 2] & 255] << 6) | iArr[input[i16 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr[i13 + 2] = (byte) i14;
                        bArr[i13 + 1] = (byte) (i14 >> 8);
                        bArr[i13] = (byte) (i14 >> 16);
                        i13 += 3;
                        i16 = i17;
                    }
                    if (i16 >= i11) {
                        break;
                    }
                }
                int i18 = i16 + 1;
                int i19 = iArr[input[i16] & 255];
                if (i15 != 0) {
                    if (i15 == 1) {
                        if (i19 < 0) {
                            if (i19 != -1) {
                                this.f87843c = 6;
                                return false;
                            }
                        }
                        i19 |= i14 << 6;
                    } else if (i15 == 2) {
                        if (i19 < 0) {
                            if (i19 == -2) {
                                bArr[i13] = (byte) (i14 >> 4);
                                i13++;
                                i15 = 4;
                            } else if (i19 != -1) {
                                this.f87843c = 6;
                                return false;
                            }
                        }
                        i19 |= i14 << 6;
                    } else if (i15 != 3) {
                        if (i15 != 4) {
                            if (i15 == 5 && i19 != -1) {
                                this.f87843c = 6;
                                return false;
                            }
                        } else if (i19 == -2) {
                            i15++;
                        } else if (i19 != -1) {
                            this.f87843c = 6;
                            return false;
                        }
                    } else if (i19 >= 0) {
                        int i20 = i19 | (i14 << 6);
                        bArr[i13 + 2] = (byte) i20;
                        bArr[i13 + 1] = (byte) (i20 >> 8);
                        bArr[i13] = (byte) (i20 >> 16);
                        i13 += 3;
                        i14 = i20;
                        i15 = 0;
                    } else if (i19 == -2) {
                        bArr[i13 + 1] = (byte) (i14 >> 2);
                        bArr[i13] = (byte) (i14 >> 10);
                        i13 += 2;
                        i15 = 5;
                    } else if (i19 != -1) {
                        this.f87843c = 6;
                        return false;
                    }
                    i15++;
                    i14 = i19;
                } else if (i19 >= 0) {
                    i15++;
                    i14 = i19;
                } else if (i19 != -1) {
                    this.f87843c = 6;
                    return false;
                }
                i16 = i18;
            }
            if (!finish) {
                this.f87843c = i15;
                this.f87844d = i14;
                this.f87838b = i13;
                return true;
            }
            if (i15 == 1) {
                this.f87843c = 6;
                return false;
            }
            if (i15 == 2) {
                bArr[i13] = (byte) (i14 >> 4);
                i13++;
            } else if (i15 == 3) {
                int i21 = i13 + 1;
                bArr[i13] = (byte) (i14 >> 10);
                i13 += 2;
                bArr[i21] = (byte) (i14 >> 2);
            } else if (i15 == 4) {
                this.f87843c = 6;
                return false;
            }
            this.f87843c = i15;
            this.f87838b = i13;
            return true;
        }
    }

    /* JADX INFO: compiled from: Base64.java */
    static class c extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f87846j = 19;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final byte[] f87847k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final byte[] f87848l = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final /* synthetic */ boolean f87849m = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f87850c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f87851d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f87852e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f87853f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f87854g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f87855h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final byte[] f87856i;

        public c(int flags, byte[] output) {
            this.f87837a = output;
            this.f87853f = (flags & 1) == 0;
            boolean z10 = (flags & 2) == 0;
            this.f87854g = z10;
            this.f87855h = (flags & 4) != 0;
            this.f87856i = (flags & 8) == 0 ? f87847k : f87848l;
            this.f87850c = new byte[2];
            this.f87851d = 0;
            this.f87852e = z10 ? 19 : -1;
        }

        @Override // com.google.crypto.tink.subtle.g.a
        public int a(int len) {
            return androidx.datastore.preferences.protobuf.r.a(len, 8, 5, 10);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
        @Override // com.google.crypto.tink.subtle.g.a
        @y5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean b(byte[] input, int offset, int len, boolean finish) {
            int i10;
            int i11;
            int i12;
            int i13;
            byte b10;
            byte b11;
            byte b12;
            int i14;
            int i15;
            byte[] bArr = this.f87856i;
            byte[] bArr2 = this.f87837a;
            int i16 = this.f87852e;
            int i17 = len + offset;
            int i18 = this.f87851d;
            char c10 = 2;
            int i19 = 0;
            if (i18 != 1) {
                if (i18 == 2 && (i15 = offset + 1) <= i17) {
                    byte[] bArr3 = this.f87850c;
                    i11 = ((bArr3[1] & 255) << 8) | ((bArr3[0] & 255) << 16) | (input[offset] & 255);
                    this.f87851d = 0;
                    i10 = i15;
                } else {
                    i10 = offset;
                    i11 = -1;
                }
            } else if (offset + 2 <= i17) {
                i10 = offset + 2;
                i11 = (input[offset + 1] & 255) | ((this.f87850c[0] & 255) << 16) | ((input[offset] & 255) << 8);
                this.f87851d = 0;
            }
            if (i11 != -1) {
                bArr2[0] = bArr[(i11 >> 18) & 63];
                bArr2[1] = bArr[(i11 >> 12) & 63];
                bArr2[2] = bArr[(i11 >> 6) & 63];
                bArr2[3] = bArr[i11 & 63];
                i16--;
                if (i16 == 0) {
                    if (this.f87855h) {
                        bArr2[4] = 13;
                        i14 = 5;
                    } else {
                        i14 = 4;
                    }
                    i12 = i14 + 1;
                    bArr2[i14] = 10;
                    i16 = 19;
                } else {
                    i12 = 4;
                }
            } else {
                i12 = 0;
            }
            while (true) {
                int i20 = i10 + 3;
                if (i20 > i17) {
                    break;
                }
                char c11 = c10;
                int i21 = ((input[i10 + 1] & 255) << 8) | ((input[i10] & 255) << 16) | (input[i10 + 2] & 255);
                bArr2[i12] = bArr[(i21 >> 18) & 63];
                bArr2[i12 + 1] = bArr[(i21 >> 12) & 63];
                bArr2[i12 + 2] = bArr[(i21 >> 6) & 63];
                bArr2[i12 + 3] = bArr[i21 & 63];
                int i22 = i12 + 4;
                i16--;
                if (i16 == 0) {
                    if (this.f87855h) {
                        bArr2[i22] = 13;
                        i22 = i12 + 5;
                    }
                    i12 = i22 + 1;
                    bArr2[i22] = 10;
                    c10 = c11;
                    i16 = 19;
                    i10 = i20;
                } else {
                    i12 = i22;
                    i10 = i20;
                    c10 = c11;
                }
            }
            if (finish) {
                int i23 = this.f87851d;
                if (i10 - i23 == i17 - 1) {
                    if (i23 > 0) {
                        b12 = this.f87850c[0];
                        i19 = 1;
                    } else {
                        b12 = input[i10];
                    }
                    int i24 = (b12 & 255) << 4;
                    this.f87851d = i23 - i19;
                    bArr2[i12] = bArr[(i24 >> 6) & 63];
                    int i25 = i12 + 2;
                    bArr2[i12 + 1] = bArr[i24 & 63];
                    if (this.f87853f) {
                        bArr2[i25] = Base64.f108130k;
                        i25 = i12 + 4;
                        bArr2[i12 + 3] = Base64.f108130k;
                    }
                    if (this.f87854g) {
                        if (this.f87855h) {
                            bArr2[i25] = 13;
                            i25++;
                        }
                        i13 = i25 + 1;
                        bArr2[i25] = 10;
                        i12 = i13;
                    } else {
                        i12 = i25;
                    }
                } else if (i10 - i23 == i17 - 2) {
                    if (i23 > 1) {
                        b10 = this.f87850c[0];
                        i19 = 1;
                    } else {
                        byte b13 = input[i10];
                        i10++;
                        b10 = b13;
                    }
                    int i26 = (b10 & 255) << 10;
                    if (i23 > 0) {
                        b11 = this.f87850c[i19];
                        i19++;
                    } else {
                        b11 = input[i10];
                    }
                    int i27 = i26 | ((b11 & 255) << 2);
                    this.f87851d = i23 - i19;
                    bArr2[i12] = bArr[(i27 >> 12) & 63];
                    bArr2[i12 + 1] = bArr[(i27 >> 6) & 63];
                    int i28 = i12 + 3;
                    bArr2[i12 + 2] = bArr[i27 & 63];
                    if (this.f87853f) {
                        bArr2[i28] = Base64.f108130k;
                        i28 = i12 + 4;
                    }
                    if (this.f87854g) {
                        if (this.f87855h) {
                            bArr2[i28] = 13;
                            i28++;
                        }
                        i13 = i28 + 1;
                        bArr2[i28] = 10;
                        i12 = i13;
                    } else {
                        i12 = i28;
                    }
                } else if (this.f87854g && i12 > 0 && i16 != 19) {
                    if (this.f87855h) {
                        bArr2[i12] = 13;
                        i12++;
                    }
                    i13 = i12 + 1;
                    bArr2[i12] = 10;
                    i12 = i13;
                }
            } else if (i10 == i17 - 1) {
                byte[] bArr4 = this.f87850c;
                int i29 = this.f87851d;
                this.f87851d = i29 + 1;
                bArr4[i29] = input[i10];
            } else if (i10 == i17 - 2) {
                byte[] bArr5 = this.f87850c;
                int i30 = this.f87851d;
                int i31 = i30 + 1;
                this.f87851d = i31;
                bArr5[i30] = input[i10];
                this.f87851d = i30 + 2;
                bArr5[i31] = input[i10 + 1];
            }
            this.f87838b = i12;
            this.f87852e = i16;
            return true;
        }
    }

    private g() {
    }

    public static byte[] a(String input) {
        return b(input, 2);
    }

    public static byte[] b(String str, int flags) {
        byte[] bytes = str.getBytes(f87829a);
        return d(bytes, 0, bytes.length, flags);
    }

    public static byte[] c(byte[] input, int flags) {
        return d(input, 0, input.length, flags);
    }

    public static byte[] d(byte[] input, int offset, int len, int flags) {
        b bVar = new b(flags, new byte[(len * 3) / 4]);
        if (!bVar.b(input, offset, len, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i10 = bVar.f87838b;
        byte[] bArr = bVar.f87837a;
        if (i10 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    public static String e(final byte[] input) {
        return h(input, 2);
    }

    public static byte[] f(byte[] input, int flags) {
        return g(input, 0, input.length, flags);
    }

    public static byte[] g(byte[] input, int offset, int len, int flags) {
        c cVar = new c(flags, null);
        int iA = (len / 3) * 4;
        if (!cVar.f87853f) {
            int i10 = len % 3;
            if (i10 == 1) {
                iA += 2;
            } else if (i10 == 2) {
                iA += 3;
            }
        } else if (len % 3 > 0) {
            iA += 4;
        }
        if (cVar.f87854g && len > 0) {
            iA += androidx.appcompat.widget.a.a(len, 1, 57, 1) * (cVar.f87855h ? 2 : 1);
        }
        cVar.f87837a = new byte[iA];
        cVar.b(input, offset, len, true);
        return cVar.f87837a;
    }

    public static String h(byte[] input, int flags) {
        try {
            return new String(g(input, 0, input.length, flags), "US-ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    public static String i(byte[] input, int offset, int len, int flags) {
        try {
            return new String(g(input, offset, len, flags), "US-ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    public static byte[] j(String input) {
        return b(input, 11);
    }

    public static String k(final byte[] input) {
        return h(input, 11);
    }
}