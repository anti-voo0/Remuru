package kotlin.collections;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UArraySorting.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001b\u0010\t\u001a'\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001c\u0010\u000e\u001a'\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001d\u0010\u0013\u001a'\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001e\u0010\u0018¨\u0006\u001f"}, d2 = {"Lkotlin/UByteArray;", "array", "", "left", "right", "b", "([BII)I", "", "f", "([BII)V", "Lkotlin/UShortArray;", "c", "([SII)I", "g", "([SII)V", "Lkotlin/UIntArray;", "d", "([III)I", "h", "([III)V", "Lkotlin/ULongArray;", "a", "([JII)I", "e", "([JII)V", "fromIndex", "toIndex", "j", "k", "l", "i", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UArraySortingKt {
    @ExperimentalUnsignedTypes
    private static final int a(long[] jArr, int i10, int i11) {
        long j10 = jArr[(i10 + i11) / 2];
        ULong.h(j10);
        while (i10 <= i11) {
            while (true) {
                long j11 = jArr[i10];
                ULong.h(j11);
                if (Long.compareUnsigned(j11, j10) >= 0) {
                    break;
                }
                i10++;
            }
            while (true) {
                long j12 = jArr[i11];
                ULong.h(j12);
                if (Long.compareUnsigned(j12, j10) <= 0) {
                    break;
                }
                i11--;
            }
            if (i10 <= i11) {
                long j13 = jArr[i10];
                ULong.h(j13);
                long j14 = jArr[i11];
                ULong.h(j14);
                jArr[i10] = j14;
                jArr[i11] = j13;
                i10++;
                i11--;
            }
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    private static final int b(byte[] bArr, int i10, int i11) {
        int i12;
        byte b10 = bArr[(i10 + i11) / 2];
        UByte.h(b10);
        while (i10 <= i11) {
            while (true) {
                byte b11 = bArr[i10];
                UByte.h(b11);
                i12 = b10 & 255;
                if (Intrinsics.t(b11 & 255, i12) >= 0) {
                    break;
                }
                i10++;
            }
            while (true) {
                byte b12 = bArr[i11];
                UByte.h(b12);
                if (Intrinsics.t(b12 & 255, i12) <= 0) {
                    break;
                }
                i11--;
            }
            if (i10 <= i11) {
                byte b13 = bArr[i10];
                UByte.h(b13);
                byte b14 = bArr[i11];
                UByte.h(b14);
                bArr[i10] = b14;
                bArr[i11] = b13;
                i10++;
                i11--;
            }
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    private static final int c(short[] sArr, int i10, int i11) {
        int i12;
        short s10 = sArr[(i10 + i11) / 2];
        UShort.h(s10);
        while (i10 <= i11) {
            while (true) {
                short s11 = sArr[i10];
                UShort.h(s11);
                i12 = s10 & 65535;
                if (Intrinsics.t(s11 & 65535, i12) >= 0) {
                    break;
                }
                i10++;
            }
            while (true) {
                short s12 = sArr[i11];
                UShort.h(s12);
                if (Intrinsics.t(s12 & 65535, i12) <= 0) {
                    break;
                }
                i11--;
            }
            if (i10 <= i11) {
                short s13 = sArr[i10];
                UShort.h(s13);
                short s14 = sArr[i11];
                UShort.h(s14);
                sArr[i10] = s14;
                sArr[i11] = s13;
                i10++;
                i11--;
            }
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    private static final int d(int[] iArr, int i10, int i11) {
        int i12 = iArr[(i10 + i11) / 2];
        UInt.h(i12);
        while (i10 <= i11) {
            while (true) {
                int i13 = iArr[i10];
                UInt.h(i13);
                if (Integer.compareUnsigned(i13, i12) >= 0) {
                    break;
                }
                i10++;
            }
            while (true) {
                int i14 = iArr[i11];
                UInt.h(i14);
                if (Integer.compareUnsigned(i14, i12) <= 0) {
                    break;
                }
                i11--;
            }
            if (i10 <= i11) {
                int i15 = iArr[i10];
                UInt.h(i15);
                int i16 = iArr[i11];
                UInt.h(i16);
                iArr[i10] = i16;
                iArr[i11] = i15;
                i10++;
                i11--;
            }
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    private static final void e(long[] jArr, int i10, int i11) {
        int iA = a(jArr, i10, i11);
        int i12 = iA - 1;
        if (i10 < i12) {
            e(jArr, i10, i12);
        }
        if (iA < i11) {
            e(jArr, iA, i11);
        }
    }

    @ExperimentalUnsignedTypes
    private static final void f(byte[] bArr, int i10, int i11) {
        int iB = b(bArr, i10, i11);
        int i12 = iB - 1;
        if (i10 < i12) {
            f(bArr, i10, i12);
        }
        if (iB < i11) {
            f(bArr, iB, i11);
        }
    }

    @ExperimentalUnsignedTypes
    private static final void g(short[] sArr, int i10, int i11) {
        int iC = c(sArr, i10, i11);
        int i12 = iC - 1;
        if (i10 < i12) {
            g(sArr, i10, i12);
        }
        if (iC < i11) {
            g(sArr, iC, i11);
        }
    }

    @ExperimentalUnsignedTypes
    private static final void h(int[] iArr, int i10, int i11) {
        int iD = d(iArr, i10, i11);
        int i12 = iD - 1;
        if (i10 < i12) {
            h(iArr, i10, i12);
        }
        if (iD < i11) {
            h(iArr, iD, i11);
        }
    }

    @ExperimentalUnsignedTypes
    public static final void i(@qd.l long[] jArr, int i10, int i11) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-array$0");
        e(jArr, i10, i11 - 1);
    }

    @ExperimentalUnsignedTypes
    public static final void j(@qd.l byte[] bArr, int i10, int i11) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-array$0");
        f(bArr, i10, i11 - 1);
    }

    @ExperimentalUnsignedTypes
    public static final void k(@qd.l short[] sArr, int i10, int i11) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-array$0");
        g(sArr, i10, i11 - 1);
    }

    @ExperimentalUnsignedTypes
    public static final void l(@qd.l int[] iArr, int i10, int i11) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-array$0");
        h(iArr, i10, i11 - 1);
    }
}