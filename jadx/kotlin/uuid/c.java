package kotlin.uuid;

import androidx.camera.camera2.internal.o3;
import com.google.common.primitives.t;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.HexExtensionsKt;
import okio.h1;
import qd.l;

/* JADX INFO: compiled from: Uuid.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u000f\u001a\u00020\u000e*\u00020\u00072\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0015\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u001b\u0010\u0019\u001a\u001b\u0010\u001d\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010 \u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"", "randomBytes", "Lkotlin/uuid/Uuid;", "w", "([B)Lkotlin/uuid/Uuid;", "", "index", "", "s", "([BI)J", "dst", "dstOffset", "startIndex", "endIndex", "", "r", "(J[BIII)V", "", "q", "(Ljava/lang/String;I)V", "value", "t", "([BIJ)V", "hexDashString", "y", "(Ljava/lang/String;)Lkotlin/uuid/Uuid;", "hexString", "x", "maxLength", "u", "(Ljava/lang/String;I)Ljava/lang/String;", "maxSize", "v", "([BI)Ljava/lang/String;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/uuid/UuidKt")
@SourceDebugExtension({"SMAP\nUuid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Uuid.kt\nkotlin/uuid/UuidKt__UuidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,648:1\n1#2:649\n*E\n"})
class c extends b {
    public static final void q(@l String str, int i10) {
        Intrinsics.p(str, "<this>");
        if (str.charAt(i10) == '-') {
            return;
        }
        StringBuilder sbA = o3.a("Expected '-' (hyphen) at index ", i10, ", but was '");
        sbA.append(str.charAt(i10));
        sbA.append('\'');
        throw new IllegalArgumentException(sbA.toString().toString());
    }

    @ExperimentalUuidApi
    public static final void r(long j10, @l byte[] dst, int i10, int i11, int i12) {
        Intrinsics.p(dst, "dst");
        int i13 = 7 - i11;
        int i14 = 8 - i12;
        if (i14 > i13) {
            return;
        }
        while (true) {
            int i15 = HexExtensionsKt.m()[(int) ((j10 >> (i13 << 3)) & 255)];
            int i16 = i10 + 1;
            dst[i10] = (byte) (i15 >> 8);
            i10 += 2;
            dst[i16] = (byte) i15;
            if (i13 == i14) {
                return;
            } else {
                i13--;
            }
        }
    }

    public static final long s(@l byte[] bArr, int i10) {
        Intrinsics.p(bArr, "<this>");
        return (((long) bArr[i10 + 7]) & 255) | ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
    }

    public static final void t(@l byte[] bArr, int i10, long j10) {
        Intrinsics.p(bArr, "<this>");
        int i11 = 7;
        while (-1 < i11) {
            bArr[i10] = (byte) (j10 >> (i11 << 3));
            i11--;
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String u(String str, int i10) {
        if (str.length() <= i10) {
            return str;
        }
        String strSubstring = str.substring(0, i10);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring.concat("...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String v(byte[] bArr, int i10) {
        return ArraysKt.xh(bArr, null, "[", "]", i10, null, null, 49, null);
    }

    @l
    @ExperimentalUuidApi
    public static final Uuid w(@l byte[] randomBytes) {
        Intrinsics.p(randomBytes, "randomBytes");
        byte b10 = (byte) (randomBytes[6] & com.google.common.base.c.f81826q);
        randomBytes[6] = b10;
        randomBytes[6] = (byte) (b10 | t.f84657a);
        byte b11 = (byte) (randomBytes[8] & h1.f115764a);
        randomBytes[8] = b11;
        randomBytes[8] = (byte) (b11 | 128);
        return Uuid.f108917c.a(randomBytes);
    }

    @l
    @ExperimentalUuidApi
    public static final Uuid x(@l String hexString) {
        Intrinsics.p(hexString, "hexString");
        return Uuid.f108917c.b(HexExtensionsKt.G(hexString, 0, 16, null, 4, null), HexExtensionsKt.G(hexString, 16, 32, null, 4, null));
    }

    @l
    @ExperimentalUuidApi
    public static final Uuid y(@l String hexDashString) {
        Intrinsics.p(hexDashString, "hexDashString");
        long jG = HexExtensionsKt.G(hexDashString, 0, 8, null, 4, null);
        q(hexDashString, 8);
        long jG2 = HexExtensionsKt.G(hexDashString, 9, 13, null, 4, null);
        q(hexDashString, 13);
        long jG3 = HexExtensionsKt.G(hexDashString, 14, 18, null, 4, null);
        q(hexDashString, 18);
        long jG4 = HexExtensionsKt.G(hexDashString, 19, 23, null, 4, null);
        q(hexDashString, 23);
        return Uuid.f108917c.b((jG2 << 16) | (jG << 32) | jG3, (jG4 << 48) | HexExtensionsKt.G(hexDashString, 24, 36, null, 4, null));
    }
}