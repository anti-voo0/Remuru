package kotlin.text;

import kotlin.ExperimentalStdlibApi;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.WasExperimental;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UHexExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a2\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\t\u0010\n\u001a\u001e\u0010\u000b\u001a\u00020\u0000*\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u001e\u0010\u000e\u001a\u00020\u0003*\u00020\r2\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001e\u0010\u0010\u001a\u00020\r*\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001e\u0010\u0013\u001a\u00020\u0003*\u00020\u00122\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001e\u0010\u0015\u001a\u00020\u0012*\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001e\u0010\u0018\u001a\u00020\u0003*\u00020\u00172\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001e\u0010\u001a\u001a\u00020\u0017*\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001e\u0010\u001d\u001a\u00020\u0003*\u00020\u001c2\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001e\u0010\u001f\u001a\u00020\u001c*\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lkotlin/UByteArray;", "Lkotlin/text/HexFormat;", "format", "", "u", "([BLkotlin/text/HexFormat;)Ljava/lang/String;", "", "startIndex", "endIndex", "q", "([BIILkotlin/text/HexFormat;)Ljava/lang/String;", "c", "(Ljava/lang/String;Lkotlin/text/HexFormat;)[B", "Lkotlin/UByte;", "o", "(BLkotlin/text/HexFormat;)Ljava/lang/String;", "a", "(Ljava/lang/String;Lkotlin/text/HexFormat;)B", "Lkotlin/UShort;", "s", "(SLkotlin/text/HexFormat;)Ljava/lang/String;", "i", "(Ljava/lang/String;Lkotlin/text/HexFormat;)S", "Lkotlin/UInt;", "k", "(ILkotlin/text/HexFormat;)Ljava/lang/String;", "e", "(Ljava/lang/String;Lkotlin/text/HexFormat;)I", "Lkotlin/ULong;", "m", "(JLkotlin/text/HexFormat;)Ljava/lang/String;", "g", "(Ljava/lang/String;Lkotlin/text/HexFormat;)J", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UHexExtensionsKt {
    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final byte a(String str, HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        byte bO = HexExtensionsKt.o(str, format);
        UByte.h(bO);
        return bO;
    }

    static byte b(String str, HexFormat format, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        byte bO = HexExtensionsKt.o(str, format);
        UByte.h(bO);
        return bO;
    }

    @SinceKotlin(version = "2.2")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final byte[] c(String str, HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        return HexExtensionsKt.s(str, format);
    }

    static byte[] d(String str, HexFormat format, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        return HexExtensionsKt.s(str, format);
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final int e(String str, HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        int iA = HexExtensionsKt.A(str, format);
        UInt.h(iA);
        return iA;
    }

    static int f(String str, HexFormat format, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        int iA = HexExtensionsKt.A(str, format);
        UInt.h(iA);
        return iA;
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final long g(String str, HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        long jF = HexExtensionsKt.F(str, format);
        ULong.h(jF);
        return jF;
    }

    static long h(String str, HexFormat format, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        long jF = HexExtensionsKt.F(str, format);
        ULong.h(jF);
        return jF;
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final short i(String str, HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        short sK = HexExtensionsKt.K(str, format);
        UShort.h(sK);
        return sK;
    }

    static short j(String str, HexFormat format, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        short sK = HexExtensionsKt.K(str, format);
        UShort.h(sK);
        return sK;
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final String k(int i10, HexFormat format) {
        Intrinsics.p(format, "format");
        return HexExtensionsKt.Y(i10, format);
    }

    static String l(int i10, HexFormat format, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(format, "format");
        return HexExtensionsKt.Y(i10, format);
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final String m(long j10, HexFormat format) {
        Intrinsics.p(format, "format");
        return HexExtensionsKt.Z(j10, format);
    }

    static String n(long j10, HexFormat format, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(format, "format");
        return HexExtensionsKt.Z(j10, format);
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final String o(byte b10, HexFormat format) {
        Intrinsics.p(format, "format");
        return HexExtensionsKt.X(b10, format);
    }

    static String p(byte b10, HexFormat format, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(format, "format");
        return HexExtensionsKt.X(b10, format);
    }

    @SinceKotlin(version = "2.2")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final String q(byte[] bArr, int i10, int i11, HexFormat format) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$toHexString$0");
        Intrinsics.p(format, "format");
        return HexExtensionsKt.b0(bArr, i10, i11, format);
    }

    static String r(byte[] bArr, int i10, int i11, HexFormat format, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        if ((i12 & 4) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$toHexString$0");
        Intrinsics.p(format, "format");
        return HexExtensionsKt.b0(bArr, i10, i11, format);
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final String s(short s10, HexFormat format) {
        Intrinsics.p(format, "format");
        return HexExtensionsKt.a0(s10, format);
    }

    static String t(short s10, HexFormat format, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(format, "format");
        return HexExtensionsKt.a0(s10, format);
    }

    @SinceKotlin(version = "2.2")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final String u(byte[] bArr, HexFormat format) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$toHexString$0");
        Intrinsics.p(format, "format");
        return HexExtensionsKt.c0(bArr, format);
    }

    static String v(byte[] bArr, HexFormat format, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            format = HexFormat.a();
        }
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$toHexString$0");
        Intrinsics.p(format, "format");
        return HexExtensionsKt.c0(bArr, format);
    }
}