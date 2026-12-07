package kotlin.io.encoding;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Base64JVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u001a,\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0081\b¢\u0006\u0004\b\u0007\u0010\b\u001a,\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0081\b¢\u0006\u0004\b\n\u0010\u000b\u001a<\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0081\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a,\u0010\u0010\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0081\b¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlin/io/encoding/Base64;", "", "source", "", "startIndex", "endIndex", "", "a", "(Lkotlin/io/encoding/Base64;Ljava/lang/CharSequence;II)[B", "", "d", "(Lkotlin/io/encoding/Base64;[BII)Ljava/lang/String;", "destination", "destinationOffset", "b", "(Lkotlin/io/encoding/Base64;[B[BIII)I", "c", "(Lkotlin/io/encoding/Base64;[BII)[B", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class Base64JVMKt {
    @SinceKotlin(version = "1.8")
    @InlineOnly
    private static final byte[] a(Base64 base64, CharSequence source, int i10, int i11) {
        Intrinsics.p(base64, "<this>");
        Intrinsics.p(source, "source");
        if (!(source instanceof String)) {
            return base64.f(source, i10, i11);
        }
        String str = (String) source;
        base64.i(str.length(), i10, i11);
        String strSubstring = str.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(Charsets.f108693g);
        Intrinsics.o(bytes, "getBytes(...)");
        return bytes;
    }

    @SinceKotlin(version = "1.8")
    @InlineOnly
    private static final int b(Base64 base64, byte[] source, byte[] destination, int i10, int i11, int i12) {
        Intrinsics.p(base64, "<this>");
        Intrinsics.p(source, "source");
        Intrinsics.p(destination, "destination");
        return base64.x(source, destination, i10, i11, i12);
    }

    @SinceKotlin(version = "1.8")
    @InlineOnly
    private static final byte[] c(Base64 base64, byte[] source, int i10, int i11) {
        Intrinsics.p(base64, "<this>");
        Intrinsics.p(source, "source");
        return base64.D(source, i10, i11);
    }

    @SinceKotlin(version = "1.8")
    @InlineOnly
    private static final String d(Base64 base64, byte[] source, int i10, int i11) {
        Intrinsics.p(base64, "<this>");
        Intrinsics.p(source, "source");
        return new String(base64.D(source, i10, i11), Charsets.f108693g);
    }
}