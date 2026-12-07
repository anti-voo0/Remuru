package kotlin.text;

import androidx.camera.camera2.internal.o3;
import androidx.collection.n3;
import java.util.Arrays;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.WasExperimental;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.HexFormat;

/* JADX INFO: compiled from: HexExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0005\n\u0002\b\u0014\n\u0002\u0010\n\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010\u0001\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0011\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010\u001a3\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010\u001a3\u0010\u0013\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0010\u001aC\u0010\u001a\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001c\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010\"\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#\u001aG\u0010'\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,\u001a\u001d\u0010-\u001a\u00020\u0000*\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b-\u0010.\u001a1\u0010/\u001a\u00020\u0000*\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b/\u00100\u001a-\u00101\u001a\u0004\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b1\u00102\u001a-\u00103\u001a\u0004\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b3\u00102\u001a-\u00104\u001a\u0004\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b4\u00102\u001a+\u00105\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b5\u00102\u001a\u001b\u00107\u001a\u000206*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00108\u001aG\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0000¢\u0006\u0004\b:\u0010(\u001a'\u0010>\u001a\u00020)2\u0006\u0010;\u001a\u00020)2\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010?\u001a'\u0010A\u001a\u00020)2\u0006\u0010@\u001a\u00020)2\u0006\u0010;\u001a\u00020)2\u0006\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u0010B\u001a#\u0010C\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010D\u001a\u001d\u0010E\u001a\u00020\u0003*\u0002062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\bE\u0010F\u001a\u001d\u0010G\u001a\u000206*\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\bG\u0010H\u001a1\u0010I\u001a\u000206*\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\bI\u0010J\u001a\u001d\u0010L\u001a\u00020\u0003*\u00020K2\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\bL\u0010M\u001a\u001d\u0010N\u001a\u00020K*\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\bN\u0010O\u001a1\u0010P\u001a\u00020K*\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\bP\u0010Q\u001a\u001d\u0010R\u001a\u00020\u0003*\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\bR\u0010S\u001a\u001d\u0010T\u001a\u00020\u0006*\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\bT\u0010U\u001a1\u0010V\u001a\u00020\u0006*\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\bV\u0010W\u001a\u001d\u0010X\u001a\u00020\u0003*\u00020)2\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\bX\u0010Y\u001a\u001d\u0010Z\u001a\u00020)*\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\bZ\u0010[\u001a1\u0010\\\u001a\u00020)*\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\\\u0010]\u001a+\u0010b\u001a\u00020\u0003*\u00020)2\u0006\u0010_\u001a\u00020^2\u0006\u0010`\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u0006H\u0002¢\u0006\u0004\bb\u0010c\u001a#\u0010d\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\bd\u0010e\u001a3\u0010g\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bg\u0010h\u001a3\u0010i\u001a\u00020)*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bi\u0010j\u001aC\u0010p\u001a\u00020o*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u00032\u0006\u0010l\u001a\u00020\u00032\u0006\u0010n\u001a\u00020m2\u0006\u0010f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bp\u0010q\u001a+\u0010r\u001a\u00020o*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\u0006H\u0002¢\u0006\u0004\br\u0010s\u001a#\u0010t\u001a\u00020o*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\bt\u0010u\u001a#\u0010v\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\bv\u0010D\u001a#\u0010w\u001a\u00020)*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\bw\u0010x\u001a<\u0010{\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010y\u001a\u00020\u00032\u0006\u0010n\u001a\u00020m2\u0006\u0010z\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b{\u0010|\u001a\u001c\u0010}\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b}\u0010~\u001a\u001d\u0010\u007f\u001a\u00020)*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0006H\u0082\b¢\u0006\u0005\b\u007f\u0010\u0080\u0001\u001a8\u0010\u0083\u0001\u001a\u00020o*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0007\u0010\u0081\u0001\u001a\u00020\u00032\u0007\u0010\u0082\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a6\u0010\u0085\u0001\u001a\u00020o*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010y\u001a\u00020\u00032\u0006\u0010z\u001a\u00020\u0003H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a6\u0010\u0087\u0001\u001a\u00020o*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u00032\u0006\u0010l\u001a\u00020\u0003H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0086\u0001\u001a\u001f\u0010\u0089\u0001\u001a\u00030\u0088\u0001*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0016\u0010\u008c\u0001\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0007\n\u0005\b>\u0010\u008b\u0001\"\u0016\u0010\u008d\u0001\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0007\n\u0005\b{\u0010\u008b\u0001\"\u001e\u0010\u0091\u0001\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b+\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0016\u0010\u0092\u0001\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010\u008e\u0001\"\u0016\u0010\u0093\u0001\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\br\u0010\u008e\u0001\"\u0017\u0010\u0096\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bp\u0010\u0095\u0001¨\u0006\u0097\u0001"}, d2 = {"", "Lkotlin/text/HexFormat;", "format", "", "c0", "([BLkotlin/text/HexFormat;)Ljava/lang/String;", "", "startIndex", "endIndex", "b0", "([BIILkotlin/text/HexFormat;)Ljava/lang/String;", "Lkotlin/text/HexFormat$BytesHexFormat;", "bytesFormat", "", "byteToDigits", "k0", "([BIILkotlin/text/HexFormat$BytesHexFormat;[I)Ljava/lang/String;", "m0", "l0", "n0", "index", "bytePrefix", "byteSuffix", "", "destination", "destinationOffset", "i", "([BILjava/lang/String;Ljava/lang/String;[I[CI)I", "j", "([BI[I[CI)I", "numberOfBytes", "byteSeparatorLength", "bytePrefixLength", "byteSuffixLength", "k", "(IIII)I", "bytesPerLine", "bytesPerGroup", "groupSeparatorLength", "l", "(IIIIIII)I", "", "formatLength", "c", "(J)I", "s", "(Ljava/lang/String;Lkotlin/text/HexFormat;)[B", "r", "(Ljava/lang/String;IILkotlin/text/HexFormat;)[B", "v", "(Ljava/lang/String;IILkotlin/text/HexFormat$BytesHexFormat;)[B", "x", "w", "y", "", "O", "(Ljava/lang/String;I)B", "stringLength", "R", "charsPerElement", "elementsPerSet", "elementSeparatorLength", "a", "(JII)J", "charsPerSet", "o0", "(JJI)J", "d", "(Ljava/lang/String;II)I", "X", "(BLkotlin/text/HexFormat;)Ljava/lang/String;", "o", "(Ljava/lang/String;Lkotlin/text/HexFormat;)B", "n", "(Ljava/lang/String;IILkotlin/text/HexFormat;)B", "", "a0", "(SLkotlin/text/HexFormat;)Ljava/lang/String;", "K", "(Ljava/lang/String;Lkotlin/text/HexFormat;)S", "J", "(Ljava/lang/String;IILkotlin/text/HexFormat;)S", "Y", "(ILkotlin/text/HexFormat;)Ljava/lang/String;", "A", "(Ljava/lang/String;Lkotlin/text/HexFormat;)I", "z", "(Ljava/lang/String;IILkotlin/text/HexFormat;)I", "Z", "(JLkotlin/text/HexFormat;)Ljava/lang/String;", "F", "(Ljava/lang/String;Lkotlin/text/HexFormat;)J", "E", "(Ljava/lang/String;IILkotlin/text/HexFormat;)J", "Lkotlin/text/HexFormat$NumberHexFormat;", "numberFormat", "digits", "bits", "j0", "(JLkotlin/text/HexFormat$NumberHexFormat;Ljava/lang/String;I)Ljava/lang/String;", "W", "(Ljava/lang/String;[CI)I", "typeHexLength", "D", "(Ljava/lang/String;IILkotlin/text/HexFormat;I)I", "I", "(Ljava/lang/String;IILkotlin/text/HexFormat;I)J", "prefix", "suffix", "", "ignoreCase", "", "f", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ZI)V", "e", "(Ljava/lang/String;III)V", "g", "(Ljava/lang/String;II)V", "P", "Q", "(Ljava/lang/String;II)J", "part", "partName", "b", "(Ljava/lang/String;IILjava/lang/String;ZLjava/lang/String;)I", "h", "(Ljava/lang/String;I)I", "N", "(Ljava/lang/String;I)J", "specifier", "expected", "T", "(Ljava/lang/String;IILjava/lang/String;I)V", "V", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "U", "", "S", "(Ljava/lang/String;I)Ljava/lang/Void;", "Ljava/lang/String;", "LOWER_CASE_HEX_DIGITS", "UPPER_CASE_HEX_DIGITS", "[I", "m", "()[I", "BYTE_TO_LOWER_CASE_HEX_DIGITS", "BYTE_TO_UPPER_CASE_HEX_DIGITS", "HEX_DIGITS_TO_DECIMAL", "", "[J", "HEX_DIGITS_TO_LONG_DECIMAL", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHexExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,1237:1\n1186#1,7:1239\n1186#1,7:1246\n1186#1,7:1253\n1186#1,7:1260\n1186#1,7:1267\n1186#1,7:1274\n1186#1,7:1281\n1186#1,7:1288\n1197#1,5:1295\n1197#1,5:1300\n1186#1,7:1305\n1186#1,7:1312\n1197#1,5:1319\n1206#1,5:1324\n1#2:1238\n1188#3,3:1329\n1188#3,3:1332\n1188#3,3:1335\n1188#3,3:1338\n*S KotlinDebug\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n*L\n450#1:1239,7\n482#1:1246,7\n486#1:1253,7\n489#1:1260,7\n529#1:1267,7\n532#1:1274,7\n537#1:1281,7\n542#1:1288,7\n549#1:1295,5\n550#1:1300,5\n1141#1:1305,7\n1143#1:1312,7\n1171#1:1319,5\n1179#1:1324,5\n42#1:1329,3\n43#1:1332,3\n54#1:1335,3\n55#1:1338,3\n*E\n"})
public final class HexExtensionsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f108707a = "0123456789abcdef";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f108708b = "0123456789ABCDEF";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final int[] f108709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final int[] f108710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final int[] f108711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final long[] f108712f;

    static {
        int[] iArr = new int[256];
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            iArr[i11] = "0123456789abcdef".charAt(i11 & 15) | ("0123456789abcdef".charAt(i11 >> 4) << '\b');
        }
        f108709c = iArr;
        int[] iArr2 = new int[256];
        for (int i12 = 0; i12 < 256; i12++) {
            iArr2[i12] = "0123456789ABCDEF".charAt(i12 & 15) | ("0123456789ABCDEF".charAt(i12 >> 4) << '\b');
        }
        f108710d = iArr2;
        int[] iArr3 = new int[256];
        for (int i13 = 0; i13 < 256; i13++) {
            iArr3[i13] = -1;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i14)] = i15;
            i14++;
            i15++;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i16)] = i17;
            i16++;
            i17++;
        }
        f108711e = iArr3;
        long[] jArr = new long[256];
        for (int i18 = 0; i18 < 256; i18++) {
            jArr[i18] = -1;
        }
        int i19 = 0;
        int i20 = 0;
        while (i19 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i19)] = i20;
            i19++;
            i20++;
        }
        int i21 = 0;
        while (i10 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i10)] = i21;
            i10++;
            i21++;
        }
        f108712f = jArr;
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final int A(@qd.l String str, @qd.l HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        return z(str, 0, str.length(), format);
    }

    public static int B(String str, int i10, int i11, HexFormat hexFormat, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return z(str, i10, i11, hexFormat);
    }

    public static int C(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return A(str, hexFormat);
    }

    private static final int D(String str, int i10, int i11, HexFormat hexFormat, int i12) {
        AbstractList.f107797a.a(i10, i11, str.length());
        HexFormat.NumberHexFormat numberHexFormatD = hexFormat.d();
        if (numberHexFormatD.i()) {
            e(str, i10, i11, i12);
            return P(str, i10, i11);
        }
        String strF = numberHexFormatD.f();
        String strH = numberHexFormatD.h();
        f(str, i10, i11, strF, strH, numberHexFormatD.c(), i12);
        return P(str, strF.length() + i10, i11 - strH.length());
    }

    public static final long E(@qd.l String str, int i10, int i11, @qd.l HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        return I(str, i10, i11, format, 16);
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final long F(@qd.l String str, @qd.l HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        return E(str, 0, str.length(), format);
    }

    public static long G(String str, int i10, int i11, HexFormat hexFormat, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return E(str, i10, i11, hexFormat);
    }

    public static long H(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return F(str, hexFormat);
    }

    private static final long I(String str, int i10, int i11, HexFormat hexFormat, int i12) {
        AbstractList.f107797a.a(i10, i11, str.length());
        HexFormat.NumberHexFormat numberHexFormatD = hexFormat.d();
        if (numberHexFormatD.i()) {
            e(str, i10, i11, i12);
            return Q(str, i10, i11);
        }
        String strF = numberHexFormatD.f();
        String strH = numberHexFormatD.h();
        f(str, i10, i11, strF, strH, numberHexFormatD.c(), i12);
        return Q(str, strF.length() + i10, i11 - strH.length());
    }

    private static final short J(String str, int i10, int i11, HexFormat hexFormat) {
        return (short) D(str, i10, i11, hexFormat, 4);
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final short K(@qd.l String str, @qd.l HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        return (short) D(str, 0, str.length(), format, 4);
    }

    static short L(String str, int i10, int i11, HexFormat hexFormat, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return (short) D(str, i10, i11, hexFormat, 4);
    }

    public static short M(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return K(str, hexFormat);
    }

    private static final long N(String str, int i10) {
        char cCharAt = str.charAt(i10);
        if ((cCharAt >>> '\b') == 0) {
            long j10 = f108712f[cCharAt];
            if (j10 >= 0) {
                return j10;
            }
        }
        S(str, i10);
        throw null;
    }

    private static final byte O(String str, int i10) {
        int[] iArr;
        int i11;
        int i12;
        char cCharAt = str.charAt(i10);
        if ((cCharAt >>> '\b') != 0 || (i11 = (iArr = f108711e)[cCharAt]) < 0) {
            S(str, i10);
            throw null;
        }
        int i13 = i10 + 1;
        char cCharAt2 = str.charAt(i13);
        if ((cCharAt2 >>> '\b') == 0 && (i12 = iArr[cCharAt2]) >= 0) {
            return (byte) ((i11 << 4) | i12);
        }
        S(str, i13);
        throw null;
    }

    private static final int P(String str, int i10, int i11) {
        int i12;
        int i13 = 0;
        while (i10 < i11) {
            int i14 = i13 << 4;
            char cCharAt = str.charAt(i10);
            if ((cCharAt >>> '\b') != 0 || (i12 = f108711e[cCharAt]) < 0) {
                S(str, i10);
                throw null;
            }
            i13 = i14 | i12;
            i10++;
        }
        return i13;
    }

    private static final long Q(String str, int i10, int i11) {
        long j10 = 0;
        while (i10 < i11) {
            long j11 = j10 << 4;
            char cCharAt = str.charAt(i10);
            if ((cCharAt >>> '\b') == 0) {
                long j12 = f108712f[cCharAt];
                if (j12 >= 0) {
                    j10 = j11 | j12;
                    i10++;
                }
            }
            S(str, i10);
            throw null;
        }
        return j10;
    }

    public static final int R(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        long jA;
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j10 = ((long) i15) + 2 + ((long) i16);
        long jA2 = a(j10, i12, i14);
        if (i11 <= i12) {
            jA = a(j10, i11, i14);
        } else {
            jA = a(jA2, i11 / i12, i13);
            int i17 = i11 % i12;
            if (i17 != 0) {
                jA = jA + ((long) i13) + a(j10, i17, i14);
            }
        }
        long j11 = i10;
        long jO0 = o0(j11, jA, 1);
        long j12 = j11 - ((jA + 1) * jO0);
        long jO02 = o0(j12, jA2, i13);
        long j13 = j12 - ((jA2 + ((long) i13)) * jO02);
        long jO03 = o0(j13, j10, i14);
        return (int) ((jO02 * ((long) i12)) + (jO0 * ((long) i11)) + jO03 + ((long) (j13 - ((j10 + ((long) i14)) * jO03) > 0 ? 1 : 0)));
    }

    private static final Void S(String str, int i10) {
        StringBuilder sbA = o3.a("Expected a hexadecimal digit at index ", i10, ", but was ");
        sbA.append(str.charAt(i10));
        throw new NumberFormatException(sbA.toString());
    }

    private static final void T(String str, int i10, int i11, String str2, int i12) {
        Intrinsics.n(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str2 + ' ' + i12 + " hexadecimal digits at index " + i10 + ", but was \"" + strSubstring + "\" of length " + (i11 - i10));
    }

    private static final void U(String str, int i10, int i11, String str2, String str3) {
        Intrinsics.n(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("Expected a hexadecimal number with prefix \"", str2, "\" and suffix \"", str3, "\", but was ");
        sbA.append(strSubstring);
        throw new NumberFormatException(sbA.toString());
    }

    private static final void V(String str, int i10, int i11, String str2, String str3) {
        int length = str2.length() + i10;
        if (length <= i11) {
            i11 = length;
        }
        Intrinsics.n(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("Expected ", str3, " \"", str2, "\" at index ");
        sbA.append(i10);
        sbA.append(", but was ");
        sbA.append(strSubstring);
        throw new NumberFormatException(sbA.toString());
    }

    private static final int W(String str, char[] cArr, int i10) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                str.getChars(0, str.length(), cArr, i10);
            } else {
                cArr[i10] = str.charAt(0);
            }
        }
        return str.length() + i10;
    }

    @SinceKotlin(version = "2.2")
    @qd.l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String X(byte b10, @qd.l HexFormat format) {
        Intrinsics.p(format, "format");
        String str = format.e() ? "0123456789ABCDEF" : "0123456789abcdef";
        HexFormat.NumberHexFormat numberHexFormatD = format.d();
        if (!numberHexFormatD.j()) {
            return j0(b10, numberHexFormatD, str, 8);
        }
        char[] cArr = {str.charAt((b10 >> 4) & 15), str.charAt(b10 & com.google.common.base.c.f81826q)};
        if (!numberHexFormatD.g()) {
            return s.L1(cArr);
        }
        int iNumberOfLeadingZeros = (Integer.numberOfLeadingZeros(b10 & 255) - 24) >> 2;
        return s.N1(cArr, iNumberOfLeadingZeros <= 1 ? iNumberOfLeadingZeros : 1, 0, 2, null);
    }

    @SinceKotlin(version = "2.2")
    @qd.l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String Y(int i10, @qd.l HexFormat format) {
        Intrinsics.p(format, "format");
        String str = format.e() ? "0123456789ABCDEF" : "0123456789abcdef";
        HexFormat.NumberHexFormat numberHexFormatD = format.d();
        if (!numberHexFormatD.j()) {
            return j0(i10, numberHexFormatD, str, 32);
        }
        char[] cArr = {str.charAt((i10 >> 28) & 15), str.charAt((i10 >> 24) & 15), str.charAt((i10 >> 20) & 15), str.charAt((i10 >> 16) & 15), str.charAt((i10 >> 12) & 15), str.charAt((i10 >> 8) & 15), str.charAt((i10 >> 4) & 15), str.charAt(i10 & 15)};
        if (!numberHexFormatD.g()) {
            return s.L1(cArr);
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i10) >> 2;
        return s.N1(cArr, iNumberOfLeadingZeros <= 7 ? iNumberOfLeadingZeros : 7, 0, 2, null);
    }

    @SinceKotlin(version = "2.2")
    @qd.l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String Z(long j10, @qd.l HexFormat format) {
        Intrinsics.p(format, "format");
        String str = format.e() ? "0123456789ABCDEF" : "0123456789abcdef";
        HexFormat.NumberHexFormat numberHexFormatD = format.d();
        if (!numberHexFormatD.j()) {
            return j0(j10, numberHexFormatD, str, 64);
        }
        char[] cArr = {str.charAt((int) ((j10 >> 60) & 15)), str.charAt((int) ((j10 >> 56) & 15)), str.charAt((int) ((j10 >> 52) & 15)), str.charAt((int) ((j10 >> 48) & 15)), str.charAt((int) ((j10 >> 44) & 15)), str.charAt((int) ((j10 >> 40) & 15)), str.charAt((int) ((j10 >> 36) & 15)), str.charAt((int) ((j10 >> 32) & 15)), str.charAt((int) ((j10 >> 28) & 15)), str.charAt((int) ((j10 >> 24) & 15)), str.charAt((int) ((j10 >> 20) & 15)), str.charAt((int) ((j10 >> 16) & 15)), str.charAt((int) ((j10 >> 12) & 15)), str.charAt((int) ((j10 >> 8) & 15)), str.charAt((int) ((j10 >> 4) & 15)), str.charAt((int) (j10 & 15))};
        if (!numberHexFormatD.g()) {
            return s.L1(cArr);
        }
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j10) >> 2;
        return s.N1(cArr, iNumberOfLeadingZeros > 15 ? 15 : iNumberOfLeadingZeros, 0, 2, null);
    }

    private static final long a(long j10, int i10, int i11) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j11 = i10;
        return ((j11 - 1) * ((long) i11)) + (j10 * j11);
    }

    @SinceKotlin(version = "2.2")
    @qd.l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String a0(short s10, @qd.l HexFormat format) {
        Intrinsics.p(format, "format");
        String str = format.e() ? "0123456789ABCDEF" : "0123456789abcdef";
        HexFormat.NumberHexFormat numberHexFormatD = format.d();
        if (!numberHexFormatD.j()) {
            return j0(s10, numberHexFormatD, str, 16);
        }
        char[] cArr = {str.charAt((s10 >> 12) & 15), str.charAt((s10 >> 8) & 15), str.charAt((s10 >> 4) & 15), str.charAt(s10 & 15)};
        if (!numberHexFormatD.g()) {
            return s.L1(cArr);
        }
        int iNumberOfLeadingZeros = (Integer.numberOfLeadingZeros(s10 & 65535) - 16) >> 2;
        return s.N1(cArr, iNumberOfLeadingZeros <= 3 ? iNumberOfLeadingZeros : 3, 0, 2, null);
    }

    private static final int b(String str, int i10, int i11, String str2, boolean z10, String str3) {
        if (str2.length() == 0) {
            return i10;
        }
        int length = str2.length();
        for (int i12 = 0; i12 < length; i12++) {
            if (!c.J(str2.charAt(i12), str.charAt(i10 + i12), z10)) {
                V(str, i10, i11, str2, str3);
                throw null;
            }
        }
        return str2.length() + i10;
    }

    @SinceKotlin(version = "2.2")
    @qd.l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String b0(@qd.l byte[] bArr, int i10, int i11, @qd.l HexFormat format) {
        Intrinsics.p(bArr, "<this>");
        Intrinsics.p(format, "format");
        AbstractList.f107797a.a(i10, i11, bArr.length);
        if (i10 == i11) {
            return "";
        }
        int[] iArr = format.e() ? f108710d : f108709c;
        HexFormat.BytesHexFormat bytesHexFormatC = format.c();
        return bytesHexFormatC.j() ? k0(bArr, i10, i11, bytesHexFormatC, iArr) : n0(bArr, i10, i11, bytesHexFormatC, iArr);
    }

    private static final int c(long j10) {
        if (0 <= j10 && j10 <= n3.f6103c) {
            return (int) j10;
        }
        StringBuilder sb2 = new StringBuilder("The resulting string length is too big: ");
        ULong.h(j10);
        sb2.append((Object) UnsignedKt.t(j10, 10));
        throw new IllegalArgumentException(sb2.toString());
    }

    @SinceKotlin(version = "2.2")
    @qd.l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String c0(@qd.l byte[] bArr, @qd.l HexFormat format) {
        Intrinsics.p(bArr, "<this>");
        Intrinsics.p(format, "format");
        return b0(bArr, 0, bArr.length, format);
    }

    private static final int d(String str, int i10, int i11) {
        if (str.charAt(i10) == '\r') {
            int i12 = i10 + 1;
            return (i12 >= i11 || str.charAt(i12) != '\n') ? i12 : i10 + 2;
        }
        if (str.charAt(i10) == '\n') {
            return i10 + 1;
        }
        StringBuilder sbA = o3.a("Expected a new line at index ", i10, ", but was ");
        sbA.append(str.charAt(i10));
        throw new NumberFormatException(sbA.toString());
    }

    public static String d0(byte b10, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return X(b10, hexFormat);
    }

    private static final void e(String str, int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if (i13 < 1) {
            T(str, i10, i11, "at least", 1);
            throw null;
        }
        if (i13 > i12) {
            g(str, i10, (i13 + i10) - i12);
        }
    }

    public static String e0(int i10, HexFormat hexFormat, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return Y(i10, hexFormat);
    }

    private static final void f(String str, int i10, int i11, String str2, String str3, boolean z10, int i12) {
        if ((i11 - i10) - str2.length() <= str3.length()) {
            U(str, i10, i11, str2, str3);
            throw null;
        }
        if (str2.length() != 0) {
            int length = str2.length();
            for (int i13 = 0; i13 < length; i13++) {
                if (!c.J(str2.charAt(i13), str.charAt(i10 + i13), z10)) {
                    V(str, i10, i11, str2, "prefix");
                    throw null;
                }
            }
            i10 += str2.length();
        }
        int length2 = i11 - str3.length();
        if (str3.length() != 0) {
            int length3 = str3.length();
            for (int i14 = 0; i14 < length3; i14++) {
                if (!c.J(str3.charAt(i14), str.charAt(length2 + i14), z10)) {
                    V(str, length2, i11, str3, "suffix");
                    throw null;
                }
            }
        }
        e(str, i10, length2, i12);
    }

    public static String f0(long j10, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return Z(j10, hexFormat);
    }

    private static final void g(String str, int i10, int i11) {
        while (i10 < i11) {
            if (str.charAt(i10) != '0') {
                StringBuilder sbA = o3.a("Expected the hexadecimal digit '0' at index ", i10, ", but was '");
                sbA.append(str.charAt(i10));
                sbA.append("'.\nThe result won't fit the type being parsed.");
                throw new NumberFormatException(sbA.toString());
            }
            i10++;
        }
    }

    public static String g0(short s10, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return a0(s10, hexFormat);
    }

    private static final int h(String str, int i10) {
        int i11;
        char cCharAt = str.charAt(i10);
        if ((cCharAt >>> '\b') == 0 && (i11 = f108711e[cCharAt]) >= 0) {
            return i11;
        }
        S(str, i10);
        throw null;
    }

    public static String h0(byte[] bArr, int i10, int i11, HexFormat hexFormat, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        if ((i12 & 4) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return b0(bArr, i10, i11, hexFormat);
    }

    private static final int i(byte[] bArr, int i10, String str, String str2, int[] iArr, char[] cArr, int i11) {
        return W(str2, cArr, j(bArr, i10, iArr, cArr, W(str, cArr, i11)));
    }

    public static String i0(byte[] bArr, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return c0(bArr, hexFormat);
    }

    private static final int j(byte[] bArr, int i10, int[] iArr, char[] cArr, int i11) {
        int i12 = iArr[bArr[i10] & 255];
        cArr[i11] = (char) (i12 >> 8);
        cArr[i11 + 1] = (char) (i12 & 255);
        return i11 + 2;
    }

    private static final String j0(long j10, HexFormat.NumberHexFormat numberHexFormat, String str, int i10) {
        if ((i10 & 3) != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i11 = i10 >> 2;
        int iD = numberHexFormat.d();
        int i12 = iD - i11;
        if (i12 < 0) {
            i12 = 0;
        }
        String strF = numberHexFormat.f();
        String strH = numberHexFormat.h();
        boolean zG = numberHexFormat.g();
        int iC = c(((long) strF.length()) + ((long) i12) + ((long) i11) + ((long) strH.length()));
        char[] cArr = new char[iC];
        int iW = W(strF, cArr, 0);
        if (i12 > 0) {
            int i13 = i12 + iW;
            ArraysKt.H1(cArr, str.charAt(0), iW, i13);
            iW = i13;
        }
        int i14 = i10;
        for (int i15 = 0; i15 < i11; i15++) {
            i14 -= 4;
            int i16 = (int) ((j10 >> i14) & 15);
            zG = zG && i16 == 0 && (i14 >> 2) >= iD;
            if (!zG) {
                cArr[iW] = str.charAt(i16);
                iW++;
            }
        }
        int iW2 = W(strH, cArr, iW);
        return iW2 == iC ? s.L1(cArr) : s.N1(cArr, 0, iW2, 1, null);
    }

    private static final int k(int i10, int i11, int i12, int i13) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j10 = i11;
        return c((((long) i10) * (((((long) i12) + 2) + ((long) i13)) + j10)) - j10);
    }

    private static final String k0(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        return bytesHexFormat.k() ? m0(bArr, i10, i11, bytesHexFormat, iArr) : l0(bArr, i10, i11, bytesHexFormat, iArr);
    }

    public static final int l(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i17 = i10 - 1;
        int i18 = i17 / i11;
        int i19 = (i11 - 1) / i12;
        int i20 = i10 % i11;
        if (i20 != 0) {
            i11 = i20;
        }
        int i21 = (i19 * i18) + ((i11 - 1) / i12);
        return c(((((long) i15) + 2 + ((long) i16)) * ((long) i10)) + (((long) ((i17 - i18) - i21)) * ((long) i14)) + (((long) i21) * ((long) i13)) + ((long) i18));
    }

    private static final String l0(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        String strC = bytesHexFormat.c();
        String strE = bytesHexFormat.e();
        String strD = bytesHexFormat.d();
        char[] cArr = new char[k(i11 - i10, strD.length(), strC.length(), strE.length())];
        int iW = W(strE, cArr, j(bArr, i10, iArr, cArr, W(strC, cArr, 0)));
        while (true) {
            i10++;
            if (i10 >= i11) {
                return s.L1(cArr);
            }
            iW = W(strE, cArr, j(bArr, i10, iArr, cArr, W(strC, cArr, W(strD, cArr, iW))));
        }
    }

    @qd.l
    public static final int[] m() {
        return f108709c;
    }

    private static final String m0(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        int length = bytesHexFormat.d().length();
        if (length > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 - i10;
        int iJ = 0;
        if (length == 0) {
            char[] cArr = new char[c(((long) i12) * 2)];
            while (i10 < i11) {
                iJ = j(bArr, i10, iArr, cArr, iJ);
                i10++;
            }
            return s.L1(cArr);
        }
        char[] cArr2 = new char[c((((long) i12) * 3) - 1)];
        char cCharAt = bytesHexFormat.d().charAt(0);
        int iJ2 = j(bArr, i10, iArr, cArr2, 0);
        for (int i13 = i10 + 1; i13 < i11; i13++) {
            cArr2[iJ2] = cCharAt;
            iJ2 = j(bArr, i13, iArr, cArr2, iJ2 + 1);
        }
        return s.L1(cArr2);
    }

    private static final byte n(String str, int i10, int i11, HexFormat hexFormat) {
        return (byte) D(str, i10, i11, hexFormat, 2);
    }

    private static final String n0(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        int iG = bytesHexFormat.g();
        int iF = bytesHexFormat.f();
        String strC = bytesHexFormat.c();
        String strE = bytesHexFormat.e();
        String strD = bytesHexFormat.d();
        String strH = bytesHexFormat.h();
        int iL = l(i11 - i10, iG, iF, strH.length(), strD.length(), strC.length(), strE.length());
        char[] cArr = new char[iL];
        int iW = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 < i11) {
            if (i12 == iG) {
                cArr[iW] = '\n';
                i13 = 0;
                iW++;
                i12 = 0;
            } else if (i13 == iF) {
                iW = W(strH, cArr, iW);
                i13 = 0;
            }
            if (i13 != 0) {
                iW = W(strD, cArr, iW);
            }
            iW = W(strE, cArr, j(bArr, i10, iArr, cArr, W(strC, cArr, iW)));
            i13++;
            i12++;
            i10++;
        }
        if (iW == iL) {
            return s.L1(cArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    @SinceKotlin(version = "2.2")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final byte o(@qd.l String str, @qd.l HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        return (byte) D(str, 0, str.length(), format, 2);
    }

    private static final long o0(long j10, long j11, int i10) {
        if (j10 <= 0 || j11 <= 0) {
            return 0L;
        }
        long j12 = i10;
        return (j10 + j12) / (j11 + j12);
    }

    static byte p(String str, int i10, int i11, HexFormat hexFormat, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return (byte) D(str, i10, i11, hexFormat, 2);
    }

    public static byte q(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return o(str, hexFormat);
    }

    private static final byte[] r(String str, int i10, int i11, HexFormat hexFormat) {
        byte[] bArrV;
        AbstractList.f107797a.a(i10, i11, str.length());
        if (i10 == i11) {
            return new byte[0];
        }
        HexFormat.BytesHexFormat bytesHexFormatC = hexFormat.c();
        return (!bytesHexFormatC.j() || (bArrV = v(str, i10, i11, bytesHexFormatC)) == null) ? y(str, i10, i11, bytesHexFormatC) : bArrV;
    }

    @SinceKotlin(version = "2.2")
    @qd.l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final byte[] s(@qd.l String str, @qd.l HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        return r(str, 0, str.length(), format);
    }

    static byte[] t(String str, int i10, int i11, HexFormat hexFormat, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return r(str, i10, i11, hexFormat);
    }

    public static byte[] u(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            HexFormat.f108713d.getClass();
            hexFormat = HexFormat.f108714e;
        }
        return s(str, hexFormat);
    }

    private static final byte[] v(String str, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat) {
        return bytesHexFormat.k() ? x(str, i10, i11, bytesHexFormat) : w(str, i10, i11, bytesHexFormat);
    }

    private static final byte[] w(String str, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat) {
        String strC = bytesHexFormat.c();
        String strE = bytesHexFormat.e();
        String strD = bytesHexFormat.d();
        long length = strD.length();
        long length2 = ((long) strC.length()) + 2 + ((long) strE.length()) + length;
        long j10 = i11 - i10;
        int i12 = (int) ((j10 + length) / length2);
        if ((((long) i12) * length2) - length != j10) {
            return null;
        }
        boolean zI = bytesHexFormat.i();
        byte[] bArr = new byte[i12];
        if (strC.length() != 0) {
            int length3 = strC.length();
            for (int i13 = 0; i13 < length3; i13++) {
                if (!c.J(strC.charAt(i13), str.charAt(i10 + i13), zI)) {
                    V(str, i10, i11, strC, "byte prefix");
                    throw null;
                }
            }
            i10 += strC.length();
        }
        String strA = androidx.camera.core.impl.utils.i.a(strE, strD, strC);
        int i14 = i12 - 1;
        for (int i15 = 0; i15 < i14; i15++) {
            bArr[i15] = O(str, i10);
            i10 += 2;
            if (strA.length() != 0) {
                int length4 = strA.length();
                for (int i16 = 0; i16 < length4; i16++) {
                    if (!c.J(strA.charAt(i16), str.charAt(i10 + i16), zI)) {
                        V(str, i10, i11, strA, "byte suffix + byte separator + byte prefix");
                        throw null;
                    }
                }
                i10 = strA.length() + i10;
            }
        }
        bArr[i14] = O(str, i10);
        int i17 = i10 + 2;
        if (strE.length() == 0) {
            return bArr;
        }
        int length5 = strE.length();
        for (int i18 = 0; i18 < length5; i18++) {
            if (!c.J(strE.charAt(i18), str.charAt(i17 + i18), zI)) {
                V(str, i17, i11, strE, "byte suffix");
                throw null;
            }
        }
        return bArr;
    }

    private static final byte[] x(String str, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat) {
        int length = bytesHexFormat.d().length();
        if (length > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 - i10;
        int i13 = 2;
        if (length == 0) {
            if ((i12 & 1) != 0) {
                return null;
            }
            int i14 = i12 >> 1;
            byte[] bArr = new byte[i14];
            int i15 = 0;
            for (int i16 = 0; i16 < i14; i16++) {
                bArr[i16] = O(str, i15);
                i15 += 2;
            }
            return bArr;
        }
        if (i12 % 3 != 2) {
            return null;
        }
        int i17 = (i12 / 3) + 1;
        byte[] bArr2 = new byte[i17];
        char cCharAt = bytesHexFormat.d().charAt(0);
        bArr2[0] = O(str, 0);
        for (int i18 = 1; i18 < i17; i18++) {
            if (str.charAt(i13) != cCharAt) {
                String strD = bytesHexFormat.d();
                boolean zI = bytesHexFormat.i();
                if (strD.length() == 0) {
                    continue;
                } else {
                    int length2 = strD.length();
                    for (int i19 = 0; i19 < length2; i19++) {
                        if (!c.J(strD.charAt(i19), str.charAt(i13 + i19), zI)) {
                            V(str, i13, i11, strD, "byte separator");
                            throw null;
                        }
                    }
                    strD.length();
                }
            }
            bArr2[i18] = O(str, i13 + 1);
            i13 += 3;
        }
        return bArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0143 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final byte[] y(String str, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat) {
        int i12;
        int i13;
        int i14;
        int iG = bytesHexFormat.g();
        int iF = bytesHexFormat.f();
        String strC = bytesHexFormat.c();
        String strE = bytesHexFormat.e();
        String strD = bytesHexFormat.d();
        String strH = bytesHexFormat.h();
        boolean zI = bytesHexFormat.i();
        int iR = R(i11 - i10, iG, iF, strH.length(), strD.length(), strC.length(), strE.length());
        byte[] bArr = new byte[iR];
        int length = i10;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (length < i11) {
            if (i16 == iG) {
                length = d(str, length, i11);
                i12 = iG;
                i13 = iF;
                i16 = 0;
            } else if (i17 != iF) {
                i12 = iG;
                i13 = iF;
                if (i17 != 0 && strD.length() != 0) {
                    int length2 = strD.length();
                    int i18 = 0;
                    while (i18 < length2) {
                        int i19 = length2;
                        if (!c.J(strD.charAt(i18), str.charAt(length + i18), zI)) {
                            V(str, length, i11, strD, "byte separator");
                            throw null;
                        }
                        i18++;
                        length2 = i19;
                    }
                    length += strD.length();
                }
                i16++;
                i17++;
                if (strC.length() != 0) {
                    int length3 = strC.length();
                    int i20 = 0;
                    while (i20 < length3) {
                        int i21 = length3;
                        if (!c.J(strC.charAt(i20), str.charAt(length + i20), zI)) {
                            V(str, length, i11, strC, "byte prefix");
                            throw null;
                        }
                        i20++;
                        length3 = i21;
                    }
                    length += strC.length();
                }
                if (i11 - 2 >= length) {
                    T(str, length, i11, "exactly", 2);
                    throw null;
                }
                int i22 = i15 + 1;
                bArr[i15] = O(str, length);
                length += 2;
                if (strE.length() == 0) {
                    i14 = i22;
                } else {
                    int length4 = strE.length();
                    int i23 = 0;
                    while (i23 < length4) {
                        int i24 = i22;
                        if (!c.J(strE.charAt(i23), str.charAt(length + i23), zI)) {
                            V(str, length, i11, strE, "byte suffix");
                            throw null;
                        }
                        i23++;
                        i22 = i24;
                    }
                    i14 = i22;
                    length = strE.length() + length;
                }
                i15 = i14;
                iG = i12;
                iF = i13;
            } else if (strH.length() == 0) {
                i12 = iG;
                i13 = iF;
            } else {
                int length5 = strH.length();
                int i25 = 0;
                while (i25 < length5) {
                    int i26 = iG;
                    int i27 = iF;
                    if (!c.J(strH.charAt(i25), str.charAt(length + i25), zI)) {
                        V(str, length, i11, strH, "group separator");
                        throw null;
                    }
                    i25++;
                    iG = i26;
                    iF = i27;
                }
                i12 = iG;
                i13 = iF;
                length += strH.length();
            }
            i17 = 0;
            i16++;
            i17++;
            if (strC.length() != 0) {
            }
            if (i11 - 2 >= length) {
            }
        }
        if (i15 == iR) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i15);
        Intrinsics.o(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public static final int z(@qd.l String str, int i10, int i11, @qd.l HexFormat format) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(format, "format");
        return D(str, i10, i11, format, 8);
    }
}