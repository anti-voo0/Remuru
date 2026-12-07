package okio.internal;

import androidx.camera.camera2.internal.o3;
import androidx.camera.camera2.internal.y4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.x0;
import okio.z0;

/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001ad\u0010\u0014\u001a\u00020\u0012*\u00020\u00072K\u0010\u0013\u001aG\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aq\u0010\u0018\u001a\u00020\u0012*\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00012K\u0010\u0013\u001aG\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bH\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a$\u0010\u001b\u001a\u00020\u001a*\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001c\u0010\u001e\u001a\u00020\u001d*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0014\u0010 \u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b \u0010!\u001a\u0014\u0010\"\u001a\u00020\f*\u00020\u0007H\u0080\b¢\u0006\u0004\b\"\u0010#\u001a,\u0010&\u001a\u00020\u0012*\u00020\u00072\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b&\u0010'\u001a4\u0010+\u001a\u00020**\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b+\u0010,\u001a4\u0010-\u001a\u00020**\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b-\u0010.\u001a4\u00101\u001a\u00020\u0012*\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b1\u00102\u001a\u001e\u00104\u001a\u00020**\u00020\u00072\b\u0010(\u001a\u0004\u0018\u000103H\u0080\b¢\u0006\u0004\b4\u00105\u001a\u0014\u00106\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b6\u0010!\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00067"}, d2 = {"", "", "value", "fromIndex", "toIndex", "a", "([IIII)I", "Lokio/z0;", "pos", "n", "(Lokio/z0;I)I", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "data", "offset", "byteCount", "", "action", "m", "(Lokio/z0;Lkotlin/jvm/functions/Function3;)V", "beginIndex", "endIndex", "l", "(Lokio/z0;IILkotlin/jvm/functions/Function3;)V", "Lokio/o;", "i", "(Lokio/z0;II)Lokio/o;", "", "f", "(Lokio/z0;I)B", "d", "(Lokio/z0;)I", "j", "(Lokio/z0;)[B", "Lokio/l;", "buffer", "k", "(Lokio/z0;Lokio/l;II)V", "other", "otherOffset", "", "g", "(Lokio/z0;ILokio/o;II)Z", "h", "(Lokio/z0;I[BII)Z", "target", "targetOffset", "b", "(Lokio/z0;I[BII)V", "", "c", "(Lokio/z0;Ljava/lang/Object;)Z", "e", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-SegmentedByteString")
@SourceDebugExtension({"SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n63#1,12:252\n85#1,14:264\n85#1,14:278\n85#1,14:292\n85#1,14:306\n63#1,12:320\n1#2:251\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n*L\n147#1:252,12\n160#1:264,14\n182#1:278,14\n202#1:292,14\n219#1:306,14\n239#1:320,12\n*E\n"})
public final class h {
    public static final int a(@qd.l int[] iArr, int i10, int i11, int i12) {
        Intrinsics.p(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    public static final void b(@qd.l z0 z0Var, int i10, @qd.l byte[] target, int i11, int i12) {
        Intrinsics.p(z0Var, "<this>");
        Intrinsics.p(target, "target");
        long j10 = i12;
        okio.i.e(z0Var.s(), i10, j10);
        okio.i.e(target.length, i11, j10);
        int i13 = i12 + i10;
        int iN = n(z0Var, i10);
        while (i10 < i13) {
            int i14 = iN == 0 ? 0 : z0Var.x0()[iN - 1];
            int i15 = z0Var.x0()[iN] - i14;
            int i16 = z0Var.x0()[z0Var.y0().length + iN];
            int iMin = Math.min(i13, i15 + i14) - i10;
            int i17 = (i10 - i14) + i16;
            ArraysKt.v0(z0Var.y0()[iN], target, i11, i17, i17 + iMin);
            i11 += iMin;
            i10 += iMin;
            iN++;
        }
    }

    public static final boolean c(@qd.l z0 z0Var, @qd.m Object obj) {
        Intrinsics.p(z0Var, "<this>");
        if (obj == z0Var) {
            return true;
        }
        if (obj instanceof okio.o) {
            okio.o oVar = (okio.o) obj;
            if (oVar.s() == z0Var.s() && z0Var.R(0, oVar, 0, z0Var.s())) {
                return true;
            }
        }
        return false;
    }

    public static final int d(@qd.l z0 z0Var) {
        Intrinsics.p(z0Var, "<this>");
        return z0Var.x0()[z0Var.y0().length - 1];
    }

    public static final int e(@qd.l z0 z0Var) {
        Intrinsics.p(z0Var, "<this>");
        int iR = z0Var.r();
        if (iR != 0) {
            return iR;
        }
        int length = z0Var.y0().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = z0Var.x0()[length + i10];
            int i14 = z0Var.x0()[i10];
            byte[] bArr = z0Var.y0()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        z0Var.V(i11);
        return i11;
    }

    public static final byte f(@qd.l z0 z0Var, int i10) {
        Intrinsics.p(z0Var, "<this>");
        okio.i.e(z0Var.x0()[z0Var.y0().length - 1], i10, 1L);
        int iN = n(z0Var, i10);
        return z0Var.y0()[iN][(i10 - (iN == 0 ? 0 : z0Var.x0()[iN - 1])) + z0Var.x0()[z0Var.y0().length + iN]];
    }

    public static final boolean g(@qd.l z0 z0Var, int i10, @qd.l okio.o other, int i11, int i12) {
        Intrinsics.p(z0Var, "<this>");
        Intrinsics.p(other, "other");
        if (i10 >= 0 && i10 <= z0Var.s() - i12) {
            int i13 = i12 + i10;
            int iN = n(z0Var, i10);
            while (i10 < i13) {
                int i14 = iN == 0 ? 0 : z0Var.x0()[iN - 1];
                int i15 = z0Var.x0()[iN] - i14;
                int i16 = z0Var.x0()[z0Var.y0().length + iN];
                int iMin = Math.min(i13, i15 + i14) - i10;
                if (other.S(i11, z0Var.y0()[iN], (i10 - i14) + i16, iMin)) {
                    i11 += iMin;
                    i10 += iMin;
                    iN++;
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean h(@qd.l z0 z0Var, int i10, @qd.l byte[] other, int i11, int i12) {
        Intrinsics.p(z0Var, "<this>");
        Intrinsics.p(other, "other");
        if (i10 < 0 || i10 > z0Var.s() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iN = n(z0Var, i10);
        while (i10 < i13) {
            int i14 = iN == 0 ? 0 : z0Var.x0()[iN - 1];
            int i15 = z0Var.x0()[iN] - i14;
            int i16 = z0Var.x0()[z0Var.y0().length + iN];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!okio.i.d(z0Var.y0()[iN], (i10 - i14) + i16, other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iN++;
        }
        return true;
    }

    @qd.l
    public static final okio.o i(@qd.l z0 z0Var, int i10, int i11) {
        Intrinsics.p(z0Var, "<this>");
        int iL = okio.i.l(z0Var, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException(y4.a("beginIndex=", i10, " < 0").toString());
        }
        if (iL > z0Var.s()) {
            StringBuilder sbA = o3.a("endIndex=", iL, " > length(");
            sbA.append(z0Var.s());
            sbA.append(')');
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        int i12 = iL - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("endIndex=", iL, " < beginIndex=", i10).toString());
        }
        if (i10 == 0 && iL == z0Var.s()) {
            return z0Var;
        }
        if (i10 == iL) {
            return okio.o.f115906f;
        }
        int iN = n(z0Var, i10);
        int iN2 = n(z0Var, iL - 1);
        byte[][] bArr = (byte[][]) ArraysKt.l1(z0Var.y0(), iN, iN2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iN <= iN2) {
            int i13 = iN;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(z0Var.x0()[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = z0Var.x0()[z0Var.y0().length + i13];
                if (i13 == iN2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iN != 0 ? z0Var.x0()[iN - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i10 - i16) + iArr[length];
        return new z0(bArr, iArr);
    }

    @qd.l
    public static final byte[] j(@qd.l z0 z0Var) {
        Intrinsics.p(z0Var, "<this>");
        byte[] bArr = new byte[z0Var.s()];
        int length = z0Var.y0().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = z0Var.x0()[length + i10];
            int i14 = z0Var.x0()[i10];
            int i15 = i14 - i11;
            ArraysKt.v0(z0Var.y0()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    public static final void k(@qd.l z0 z0Var, @qd.l okio.l buffer, int i10, int i11) {
        Intrinsics.p(z0Var, "<this>");
        Intrinsics.p(buffer, "buffer");
        int i12 = i10 + i11;
        int iN = n(z0Var, i10);
        while (i10 < i12) {
            int i13 = iN == 0 ? 0 : z0Var.x0()[iN - 1];
            int i14 = z0Var.x0()[iN] - i13;
            int i15 = z0Var.x0()[z0Var.y0().length + iN];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = (i10 - i13) + i15;
            x0 x0Var = new x0(z0Var.y0()[iN], i16, i16 + iMin, true, false);
            x0 x0Var2 = buffer.f115892a;
            if (x0Var2 == null) {
                x0Var.f115993g = x0Var;
                x0Var.f115992f = x0Var;
                buffer.f115892a = x0Var;
            } else {
                Intrinsics.m(x0Var2);
                x0 x0Var3 = x0Var2.f115993g;
                Intrinsics.m(x0Var3);
                x0Var3.c(x0Var);
            }
            i10 += iMin;
            iN++;
        }
        buffer.a0(buffer.size() + ((long) i11));
    }

    private static final void l(z0 z0Var, int i10, int i11, Function3<? super byte[], ? super Integer, ? super Integer, Unit> function3) {
        int iN = n(z0Var, i10);
        while (i10 < i11) {
            int i12 = iN == 0 ? 0 : z0Var.x0()[iN - 1];
            int i13 = z0Var.x0()[iN] - i12;
            int i14 = z0Var.x0()[z0Var.y0().length + iN];
            int iMin = Math.min(i11, i13 + i12) - i10;
            function3.r(z0Var.y0()[iN], Integer.valueOf((i10 - i12) + i14), Integer.valueOf(iMin));
            i10 += iMin;
            iN++;
        }
    }

    public static final void m(@qd.l z0 z0Var, @qd.l Function3<? super byte[], ? super Integer, ? super Integer, Unit> action) {
        Intrinsics.p(z0Var, "<this>");
        Intrinsics.p(action, "action");
        int length = z0Var.y0().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = z0Var.x0()[length + i10];
            int i13 = z0Var.x0()[i10];
            action.r(z0Var.y0()[i10], Integer.valueOf(i12), Integer.valueOf(i13 - i11));
            i10++;
            i11 = i13;
        }
    }

    public static final int n(@qd.l z0 z0Var, int i10) {
        Intrinsics.p(z0Var, "<this>");
        int iA = a(z0Var.x0(), i10 + 1, 0, z0Var.y0().length);
        return iA >= 0 ? iA : ~iA;
    }
}