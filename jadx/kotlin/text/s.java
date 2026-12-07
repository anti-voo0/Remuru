package kotlin.text;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.internal.InlineOnly;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: StringsJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0010\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0019\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a$\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0081\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a$\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0081\b¢\u0006\u0004\b\b\u0010\t\u001a$\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0081\b¢\u0006\u0004\b\n\u0010\u0006\u001a$\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0081\b¢\u0006\u0004\b\u000b\u0010\t\u001a'\u0010\u000f\u001a\u00020\r*\u0004\u0018\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u0014\u001a+\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u0018\u001a\u0014\u0010\u001b\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0014\u0010\u001d\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u0014\u0010\u001e\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001e\u0010\u001c\u001a\u0014\u0010\u001f\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001f\u0010\u001c\u001a\u0013\u0010!\u001a\u00020\u0000*\u00020 H\u0007¢\u0006\u0004\b!\u0010\"\u001a'\u0010%\u001a\u00020\u0000*\u00020 2\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u0003H\u0007¢\u0006\u0004\b%\u0010&\u001a'\u0010'\u001a\u00020 *\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u0003H\u0007¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010*\u001a\u00020\u0000*\u00020)H\u0007¢\u0006\u0004\b*\u0010+\u001a1\u0010-\u001a\u00020\u0000*\u00020)2\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020\rH\u0007¢\u0006\u0004\b-\u0010.\u001a\u0013\u0010/\u001a\u00020)*\u00020\u0000H\u0007¢\u0006\u0004\b/\u00100\u001a1\u00101\u001a\u00020)*\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020\rH\u0007¢\u0006\u0004\b1\u00102\u001a\u0014\u00103\u001a\u00020 *\u00020\u0000H\u0087\b¢\u0006\u0004\b3\u00104\u001a:\u00107\u001a\u00020 *\u00020\u00002\u0006\u00105\u001a\u00020 2\b\b\u0002\u00106\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\b7\u00108\u001a,\u0010<\u001a\u00020\u0000*\u00020\u00002\u0016\u0010;\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010:09\"\u0004\u0018\u00010:H\u0087\b¢\u0006\u0004\b<\u0010=\u001a4\u0010@\u001a\u00020\u0000*\u00020>2\u0006\u0010?\u001a\u00020\u00002\u0016\u0010;\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010:09\"\u0004\u0018\u00010:H\u0087\b¢\u0006\u0004\b@\u0010A\u001a6\u0010D\u001a\u00020\u0000*\u00020\u00002\b\u0010C\u001a\u0004\u0018\u00010B2\u0016\u0010;\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010:09\"\u0004\u0018\u00010:H\u0087\b¢\u0006\u0004\bD\u0010E\u001a>\u0010F\u001a\u00020\u0000*\u00020>2\b\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010?\u001a\u00020\u00002\u0016\u0010;\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010:09\"\u0004\u0018\u00010:H\u0087\b¢\u0006\u0004\bF\u0010G\u001a)\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00000L*\u00020H2\u0006\u0010J\u001a\u00020I2\b\b\u0002\u0010K\u001a\u00020\u0003¢\u0006\u0004\bM\u0010N\u001a\u001c\u0010O\u001a\u00020\u0000*\u00020\u00002\u0006\u0010#\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\bO\u0010P\u001a$\u0010Q\u001a\u00020\u0000*\u00020\u00002\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\bQ\u0010R\u001a#\u0010T\u001a\u00020\r*\u00020\u00002\u0006\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bT\u0010\u0010\u001a+\u0010U\u001a\u00020\r*\u00020\u00002\u0006\u0010S\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bU\u0010V\u001a#\u0010X\u001a\u00020\r*\u00020\u00002\u0006\u0010W\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bX\u0010\u0010\u001a0\u0010^\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020)2\u0006\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u00032\u0006\u0010]\u001a\u00020\\H\u0087\b¢\u0006\u0004\b^\u0010_\u001a \u0010`\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020)2\u0006\u0010]\u001a\u00020\\H\u0087\b¢\u0006\u0004\b`\u0010a\u001a(\u0010b\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020)2\u0006\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\bb\u0010c\u001a\u0018\u0010d\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020)H\u0087\b¢\u0006\u0004\bd\u0010+\u001a\u0018\u0010f\u001a\u00020\u00002\u0006\u0010e\u001a\u00020 H\u0087\b¢\u0006\u0004\bf\u0010\"\u001a(\u0010g\u001a\u00020\u00002\u0006\u0010e\u001a\u00020 2\u0006\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\bg\u0010&\u001a(\u0010j\u001a\u00020\u00002\u0006\u0010i\u001a\u00020h2\u0006\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\bj\u0010k\u001a\u0018\u0010n\u001a\u00020\u00002\u0006\u0010m\u001a\u00020lH\u0087\b¢\u0006\u0004\bn\u0010o\u001a\u0018\u0010r\u001a\u00020\u00002\u0006\u0010q\u001a\u00020pH\u0087\b¢\u0006\u0004\br\u0010s\u001a\u001c\u0010u\u001a\u00020\u0003*\u00020\u00002\u0006\u0010t\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\bu\u0010v\u001a\u001c\u0010w\u001a\u00020\u0003*\u00020\u00002\u0006\u0010t\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\bw\u0010v\u001a$\u0010y\u001a\u00020\u0003*\u00020\u00002\u0006\u0010x\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\by\u0010z\u001a#\u0010{\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b{\u0010|\u001a\u001c\u0010~\u001a\u00020\r*\u00020\u00002\u0006\u0010}\u001a\u00020HH\u0087\b¢\u0006\u0004\b~\u0010\u007f\u001a\u001f\u0010\u0080\u0001\u001a\u00020\r*\u00020\u00002\u0006\u0010q\u001a\u00020lH\u0087\b¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a#\u0010\u0082\u0001\u001a\u00020\r*\u0004\u0018\u00010H2\b\u0010\f\u001a\u0004\u0018\u00010HH\u0087\u0004¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a*\u0010\u0084\u0001\u001a\u00020\r*\u0004\u0018\u00010H2\b\u0010\f\u001a\u0004\u0018\u00010H2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0016\u0010\u0086\u0001\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0005\b\u0086\u0001\u0010\u001c\u001a'\u0010\u0088\u0001\u001a\u00020\u0003*\u00020\u00002\u0006\u0010t\u001a\u00020\u00032\u0007\u0010\u0087\u0001\u001a\u00020\u0003H\u0087\b¢\u0006\u0005\b\u0088\u0001\u0010z\u001a@\u0010\u008b\u0001\u001a\u00020\r*\u00020H2\u0007\u0010\u0089\u0001\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020H2\u0007\u0010\u008a\u0001\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a@\u0010\u008d\u0001\u001a\u00020\r*\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00002\u0007\u0010\u008a\u0001\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u001f\u0010\u008f\u0001\u001a\u00020\u0000*\u00020\u00002\u0006\u0010C\u001a\u00020BH\u0087\b¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u001f\u0010\u0091\u0001\u001a\u00020\u0000*\u00020\u00002\u0006\u0010C\u001a\u00020BH\u0087\b¢\u0006\u0006\b\u0091\u0001\u0010\u0090\u0001\u001a\u001f\u0010\u0092\u0001\u001a\u00020\u0000*\u00020\u00002\u0006\u0010C\u001a\u00020BH\u0087\b¢\u0006\u0006\b\u0092\u0001\u0010\u0090\u0001\u001a\u001f\u0010\u0093\u0001\u001a\u00020\u0000*\u00020\u00002\u0006\u0010C\u001a\u00020BH\u0087\b¢\u0006\u0006\b\u0093\u0001\u0010\u0090\u0001\u001a!\u0010\u0094\u0001\u001a\u00020)*\u00020\u00002\b\b\u0002\u0010]\u001a\u00020\\H\u0087\b¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\"\u0010\u0097\u0001\u001a\u00020I*\u00020\u00002\t\b\u0002\u0010\u0096\u0001\u001a\u00020\u0003H\u0087\b¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0015\u0010\u0099\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0005\b\u0099\u0001\u0010\u001c\u001a\u001e\u0010\u009a\u0001\u001a\u00020\u0000*\u00020\u00002\u0006\u0010C\u001a\u00020BH\u0007¢\u0006\u0006\b\u009a\u0001\u0010\u0090\u0001\u001a\u0015\u0010\u009b\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0005\b\u009b\u0001\u0010\u001c\u001a\u001e\u0010\u009c\u0001\u001a\u00020\u0000*\u00020\u00002\u0006\u0010C\u001a\u00020BH\u0007¢\u0006\u0006\b\u009c\u0001\u0010\u0090\u0001\u001a\u001d\u0010\u009e\u0001\u001a\u00020\u0000*\u00020H2\u0007\u0010\u009d\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001\"*\u0010¤\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u00000 \u0001j\t\u0012\u0004\u0012\u00020\u0000`¡\u0001*\u00020>8F¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001¨\u0006¥\u0001"}, d2 = {"", "", "ch", "", "fromIndex", "m2", "(Ljava/lang/String;CI)I", "str", "n2", "(Ljava/lang/String;Ljava/lang/String;I)I", "o2", "p2", "other", "", "ignoreCase", "c2", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "oldChar", "newChar", "w2", "(Ljava/lang/String;CCZ)Ljava/lang/String;", "oldValue", "newValue", "x2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "A2", "B2", "X2", "(Ljava/lang/String;)Ljava/lang/String;", "Z2", "T2", "k2", "", "L1", "([C)Ljava/lang/String;", "startIndex", "endIndex", "M1", "([CII)Ljava/lang/String;", "P2", "(Ljava/lang/String;II)[C", "", "U1", "([B)Ljava/lang/String;", "throwOnInvalidSequence", "V1", "([BIIZ)Ljava/lang/String;", "X1", "(Ljava/lang/String;)[B", "Y1", "(Ljava/lang/String;IIZ)[B", "O2", "(Ljava/lang/String;)[C", "destination", "destinationOffset", "Q2", "(Ljava/lang/String;[CIII)[C", "", "", "args", "f2", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Lkotlin/String$Companion;", "format", "g2", "(Lkotlin/jvm/internal/StringCompanionObject;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Ljava/util/Locale;", "locale", "e2", "(Ljava/lang/String;Ljava/util/Locale;[Ljava/lang/Object;)Ljava/lang/String;", "h2", "(Lkotlin/jvm/internal/StringCompanionObject;Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "", "Ljava/util/regex/Pattern;", "regex", "limit", "", "E2", "(Ljava/lang/CharSequence;Ljava/util/regex/Pattern;I)Ljava/util/List;", "K2", "(Ljava/lang/String;I)Ljava/lang/String;", "L2", "(Ljava/lang/String;II)Ljava/lang/String;", "prefix", "H2", "G2", "(Ljava/lang/String;Ljava/lang/String;IZ)Z", "suffix", "a2", "bytes", "offset", "length", "Ljava/nio/charset/Charset;", "charset", "z1", "([BIILjava/nio/charset/Charset;)Ljava/lang/String;", "A1", "([BLjava/nio/charset/Charset;)Ljava/lang/String;", "y1", "([BII)Ljava/lang/String;", "x1", "chars", "B1", "C1", "", "codePoints", "D1", "([III)Ljava/lang/String;", "Ljava/lang/StringBuffer;", "stringBuffer", "v1", "(Ljava/lang/StringBuffer;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "stringBuilder", "w1", "(Ljava/lang/StringBuilder;)Ljava/lang/String;", "index", "G1", "(Ljava/lang/String;I)I", "H1", "beginIndex", "I1", "(Ljava/lang/String;II)I", "J1", "(Ljava/lang/String;Ljava/lang/String;Z)I", "charSequence", "Q1", "(Ljava/lang/String;Ljava/lang/CharSequence;)Z", "R1", "(Ljava/lang/String;Ljava/lang/StringBuffer;)Z", "O1", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z", "P1", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "j2", "codePointOffset", "q2", "thisOffset", "otherOffset", "r2", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "s2", "(Ljava/lang/String;ILjava/lang/String;IIZ)Z", "U2", "(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "l2", "Y2", "a3", "M2", "(Ljava/lang/String;Ljava/nio/charset/Charset;)[B", "flags", "V2", "(Ljava/lang/String;I)Ljava/util/regex/Pattern;", "E1", "F1", "S1", "T1", "n", "v2", "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "i2", "(Lkotlin/jvm/internal/StringCompanionObject;)Ljava/util/Comparator;", "CASE_INSENSITIVE_ORDER", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
@SourceDebugExtension({"SMAP\nStringsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringsJVM.kt\nkotlin/text/StringsKt__StringsJVMKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,885:1\n1179#2,2:886\n1#3:888\n*S KotlinDebug\n*F\n+ 1 StringsJVM.kt\nkotlin/text/StringsKt__StringsJVMKt\n*L\n73#1:886,2\n*E\n"})
public class s extends r {
    @InlineOnly
    private static final String A1(byte[] bytes, Charset charset) {
        Intrinsics.p(bytes, "bytes");
        Intrinsics.p(charset, "charset");
        return new String(bytes, charset);
    }

    @qd.l
    public static final String A2(@qd.l String str, char c10, char c11, boolean z10) {
        Intrinsics.p(str, "<this>");
        int iI3 = StringsKt__StringsKt.I3(str, c10, 0, z10, 2, null);
        return iI3 < 0 ? str : StringsKt__StringsKt.d5(str, iI3, iI3 + 1, String.valueOf(c11)).toString();
    }

    @InlineOnly
    private static final String B1(char[] chars) {
        Intrinsics.p(chars, "chars");
        return new String(chars);
    }

    @qd.l
    public static final String B2(@qd.l String str, @qd.l String oldValue, @qd.l String newValue, boolean z10) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(oldValue, "oldValue");
        Intrinsics.p(newValue, "newValue");
        int iJ3 = StringsKt__StringsKt.J3(str, oldValue, 0, z10, 2, null);
        return iJ3 < 0 ? str : StringsKt__StringsKt.d5(str, iJ3, oldValue.length() + iJ3, newValue).toString();
    }

    @InlineOnly
    private static final String C1(char[] chars, int i10, int i11) {
        Intrinsics.p(chars, "chars");
        return new String(chars, i10, i11);
    }

    public static /* synthetic */ String C2(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return A2(str, c10, c11, z10);
    }

    @InlineOnly
    private static final String D1(int[] codePoints, int i10, int i11) {
        Intrinsics.p(codePoints, "codePoints");
        return new String(codePoints, i10, i11);
    }

    public static /* synthetic */ String D2(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return B2(str, str2, str3, z10);
    }

    @Deprecated(message = "Use replaceFirstChar instead.", replaceWith = @ReplaceWith(expression = "replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }", imports = {"java.util.Locale"}))
    @qd.l
    @DeprecatedSinceKotlin(warningSince = "1.5")
    public static final String E1(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        Locale locale = Locale.getDefault();
        Intrinsics.o(locale, "getDefault(...)");
        return F1(str, locale);
    }

    @qd.l
    public static final List<String> E2(@qd.l CharSequence charSequence, @qd.l Pattern regex, int i10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(regex, "regex");
        StringsKt__StringsKt.h5(i10);
        if (i10 == 0) {
            i10 = -1;
        }
        String[] strArrSplit = regex.split(charSequence, i10);
        Intrinsics.o(strArrSplit, "split(...)");
        return ArraysKt.t(strArrSplit);
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    @Deprecated(message = "Use replaceFirstChar instead.", replaceWith = @ReplaceWith(expression = "replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }", imports = {}))
    @LowPriorityInOverloadResolution
    @DeprecatedSinceKotlin(warningSince = "1.5")
    public static final String F1(@qd.l String str, @qd.l Locale locale) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(locale, "locale");
        if (str.length() <= 0) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLowerCase(cCharAt)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char titleCase = Character.toTitleCase(cCharAt);
        if (titleCase != Character.toUpperCase(cCharAt)) {
            sb2.append(titleCase);
        } else {
            String strSubstring = str.substring(0, 1);
            Intrinsics.o(strSubstring, "substring(...)");
            String upperCase = strSubstring.toUpperCase(locale);
            Intrinsics.o(upperCase, "toUpperCase(...)");
            sb2.append(upperCase);
        }
        String strSubstring2 = str.substring(1);
        Intrinsics.o(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        return sb2.toString();
    }

    public static /* synthetic */ List F2(CharSequence charSequence, Pattern pattern, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return E2(charSequence, pattern, i10);
    }

    @InlineOnly
    private static final int G1(String str, int i10) {
        Intrinsics.p(str, "<this>");
        return str.codePointAt(i10);
    }

    public static boolean G2(@qd.l String str, @qd.l String prefix, int i10, boolean z10) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(prefix, "prefix");
        return !z10 ? str.startsWith(prefix, i10) : s2(str, i10, prefix, 0, prefix.length(), z10);
    }

    @InlineOnly
    private static final int H1(String str, int i10) {
        Intrinsics.p(str, "<this>");
        return str.codePointBefore(i10);
    }

    public static boolean H2(@qd.l String str, @qd.l String prefix, boolean z10) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(prefix, "prefix");
        return !z10 ? str.startsWith(prefix) : s2(str, 0, prefix, 0, prefix.length(), z10);
    }

    @InlineOnly
    private static final int I1(String str, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        return str.codePointCount(i10, i11);
    }

    public static /* synthetic */ boolean I2(String str, String str2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return G2(str, str2, i10, z10);
    }

    public static int J1(@qd.l String str, @qd.l String other, boolean z10) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(other, "other");
        return z10 ? str.compareToIgnoreCase(other) : str.compareTo(other);
    }

    public static /* synthetic */ boolean J2(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return H2(str, str2, z10);
    }

    public static /* synthetic */ int K1(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return J1(str, str2, z10);
    }

    @InlineOnly
    private static final String K2(String str, int i10) {
        Intrinsics.p(str, "<this>");
        String strSubstring = str.substring(i10);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static String L1(@qd.l char[] cArr) {
        Intrinsics.p(cArr, "<this>");
        return new String(cArr);
    }

    @InlineOnly
    private static final String L2(String str, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        String strSubstring = str.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static String M1(@qd.l char[] cArr, int i10, int i11) {
        Intrinsics.p(cArr, "<this>");
        AbstractList.f107797a.a(i10, i11, cArr.length);
        return new String(cArr, i10, i11 - i10);
    }

    @InlineOnly
    private static final byte[] M2(String str, Charset charset) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        Intrinsics.o(bytes, "getBytes(...)");
        return bytes;
    }

    public static /* synthetic */ String N1(char[] cArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = cArr.length;
        }
        return M1(cArr, i10, i11);
    }

    static /* synthetic */ byte[] N2(String str, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = Charsets.f108688b;
        }
        Intrinsics.p(str, "<this>");
        Intrinsics.p(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        Intrinsics.o(bytes, "getBytes(...)");
        return bytes;
    }

    @SinceKotlin(version = "1.5")
    public static boolean O1(@qd.m CharSequence charSequence, @qd.m CharSequence charSequence2) {
        return (!(charSequence instanceof String) || charSequence2 == null) ? StringsKt__StringsKt.p3(charSequence, charSequence2) : ((String) charSequence).contentEquals(charSequence2);
    }

    @InlineOnly
    private static final char[] O2(String str) {
        Intrinsics.p(str, "<this>");
        char[] charArray = str.toCharArray();
        Intrinsics.o(charArray, "toCharArray(...)");
        return charArray;
    }

    @SinceKotlin(version = "1.5")
    public static final boolean P1(@qd.m CharSequence charSequence, @qd.m CharSequence charSequence2, boolean z10) {
        return z10 ? StringsKt__StringsKt.o3(charSequence, charSequence2) : O1(charSequence, charSequence2);
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static final char[] P2(@qd.l String str, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        AbstractList.f107797a.a(i10, i11, str.length());
        char[] cArr = new char[i11 - i10];
        str.getChars(i10, i11, cArr, 0);
        return cArr;
    }

    @InlineOnly
    private static final boolean Q1(String str, CharSequence charSequence) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(charSequence, "charSequence");
        return str.contentEquals(charSequence);
    }

    @InlineOnly
    private static final char[] Q2(String str, char[] destination, int i10, int i11, int i12) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(destination, "destination");
        str.getChars(i11, i12, destination, i10);
        return destination;
    }

    @InlineOnly
    private static final boolean R1(String str, StringBuffer stringBuilder) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(stringBuilder, "stringBuilder");
        return str.contentEquals(stringBuilder);
    }

    public static /* synthetic */ char[] R2(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return P2(str, i10, i11);
    }

    @Deprecated(message = "Use replaceFirstChar instead.", replaceWith = @ReplaceWith(expression = "replaceFirstChar { it.lowercase(Locale.getDefault()) }", imports = {"java.util.Locale"}))
    @qd.l
    @DeprecatedSinceKotlin(warningSince = "1.5")
    public static final String S1(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        if (str.length() <= 0 || Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        String strSubstring = str.substring(0, 1);
        Intrinsics.o(strSubstring, "substring(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.o(locale, "getDefault(...)");
        String lowerCase = strSubstring.toLowerCase(locale);
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        String strSubstring2 = str.substring(1);
        Intrinsics.o(strSubstring2, "substring(...)");
        return lowerCase.concat(strSubstring2);
    }

    static /* synthetic */ char[] S2(String str, char[] destination, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = str.length();
        }
        Intrinsics.p(str, "<this>");
        Intrinsics.p(destination, "destination");
        str.getChars(i11, i12, destination, i10);
        return destination;
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    @Deprecated(message = "Use replaceFirstChar instead.", replaceWith = @ReplaceWith(expression = "replaceFirstChar { it.lowercase(locale) }", imports = {}))
    @LowPriorityInOverloadResolution
    @DeprecatedSinceKotlin(warningSince = "1.5")
    public static final String T1(@qd.l String str, @qd.l Locale locale) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(locale, "locale");
        if (str.length() <= 0 || Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        String strSubstring = str.substring(0, 1);
        Intrinsics.o(strSubstring, "substring(...)");
        String lowerCase = strSubstring.toLowerCase(locale);
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        String strSubstring2 = str.substring(1);
        Intrinsics.o(strSubstring2, "substring(...)");
        return lowerCase.concat(strSubstring2);
    }

    @Deprecated(message = "Use lowercase() instead.", replaceWith = @ReplaceWith(expression = "lowercase(Locale.getDefault())", imports = {"java.util.Locale"}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.5")
    @InlineOnly
    private static final String T2(String str) {
        Intrinsics.p(str, "<this>");
        String lowerCase = str.toLowerCase();
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static String U1(@qd.l byte[] bArr) {
        Intrinsics.p(bArr, "<this>");
        return new String(bArr, Charsets.f108688b);
    }

    @Deprecated(message = "Use lowercase() instead.", replaceWith = @ReplaceWith(expression = "lowercase(locale)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.5")
    @InlineOnly
    private static final String U2(String str, Locale locale) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(locale, "locale");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static final String V1(@qd.l byte[] bArr, int i10, int i11, boolean z10) {
        Intrinsics.p(bArr, "<this>");
        AbstractList.f107797a.a(i10, i11, bArr.length);
        if (!z10) {
            return new String(bArr, i10, i11 - i10, Charsets.f108688b);
        }
        CharsetDecoder charsetDecoderNewDecoder = Charsets.f108688b.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i10, i11 - i10)).toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @InlineOnly
    private static final Pattern V2(String str, int i10) {
        Intrinsics.p(str, "<this>");
        Pattern patternCompile = Pattern.compile(str, i10);
        Intrinsics.o(patternCompile, "compile(...)");
        return patternCompile;
    }

    public static /* synthetic */ String W1(byte[] bArr, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return V1(bArr, i10, i11, z10);
    }

    static /* synthetic */ Pattern W2(String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        Intrinsics.p(str, "<this>");
        Pattern patternCompile = Pattern.compile(str, i10);
        Intrinsics.o(patternCompile, "compile(...)");
        return patternCompile;
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static byte[] X1(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.f108688b);
        Intrinsics.o(bytes, "getBytes(...)");
        return bytes;
    }

    @Deprecated(message = "Use uppercase() instead.", replaceWith = @ReplaceWith(expression = "uppercase(Locale.getDefault())", imports = {"java.util.Locale"}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.5")
    @InlineOnly
    private static final String X2(String str) {
        Intrinsics.p(str, "<this>");
        String upperCase = str.toUpperCase();
        Intrinsics.o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static final byte[] Y1(@qd.l String str, int i10, int i11, boolean z10) throws CharacterCodingException {
        Intrinsics.p(str, "<this>");
        AbstractList.f107797a.a(i10, i11, str.length());
        if (!z10) {
            String strSubstring = str.substring(i10, i11);
            Intrinsics.o(strSubstring, "substring(...)");
            byte[] bytes = strSubstring.getBytes(Charsets.f108688b);
            Intrinsics.o(bytes, "getBytes(...)");
            return bytes;
        }
        CharsetEncoder charsetEncoderNewEncoder = Charsets.f108688b.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, i10, i11));
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            int iRemaining = byteBufferEncode.remaining();
            byte[] bArrArray = byteBufferEncode.array();
            Intrinsics.m(bArrArray);
            if (iRemaining == bArrArray.length) {
                byte[] bArrArray2 = byteBufferEncode.array();
                Intrinsics.m(bArrArray2);
                return bArrArray2;
            }
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    @Deprecated(message = "Use uppercase() instead.", replaceWith = @ReplaceWith(expression = "uppercase(locale)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.5")
    @InlineOnly
    private static final String Y2(String str, Locale locale) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(locale, "locale");
        String upperCase = str.toUpperCase(locale);
        Intrinsics.o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static /* synthetic */ byte[] Z1(String str, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return Y1(str, i10, i11, z10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final String Z2(String str) {
        Intrinsics.p(str, "<this>");
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static boolean a2(@qd.l String str, @qd.l String suffix, boolean z10) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(suffix, "suffix");
        return !z10 ? str.endsWith(suffix) : s2(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final String a3(String str, Locale locale) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(locale, "locale");
        String upperCase = str.toUpperCase(locale);
        Intrinsics.o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static /* synthetic */ boolean b2(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return a2(str, str2, z10);
    }

    public static boolean c2(@qd.m String str, @qd.m String str2, boolean z10) {
        return str == null ? str2 == null : !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean d2(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c2(str, str2, z10);
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final String e2(String str, Locale locale, Object... args) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(args, "args");
        return String.format(locale, str, Arrays.copyOf(args, args.length));
    }

    @InlineOnly
    private static final String f2(String str, Object... args) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(args, "args");
        return String.format(str, Arrays.copyOf(args, args.length));
    }

    @InlineOnly
    private static final String g2(StringCompanionObject stringCompanionObject, String format, Object... args) {
        Intrinsics.p(stringCompanionObject, "<this>");
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return String.format(format, Arrays.copyOf(args, args.length));
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final String h2(StringCompanionObject stringCompanionObject, Locale locale, String format, Object... args) {
        Intrinsics.p(stringCompanionObject, "<this>");
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return String.format(locale, format, Arrays.copyOf(args, args.length));
    }

    @qd.l
    public static Comparator<String> i2(@qd.l StringCompanionObject stringCompanionObject) {
        Intrinsics.p(stringCompanionObject, "<this>");
        Comparator<String> CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.o(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }

    @InlineOnly
    private static final String j2(String str) {
        Intrinsics.p(str, "<this>");
        String strIntern = str.intern();
        Intrinsics.o(strIntern, "intern(...)");
        return strIntern;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final String k2(String str) {
        Intrinsics.p(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final String l2(String str, Locale locale) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(locale, "locale");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InlineOnly
    private static final int m2(String str, char c10, int i10) {
        Intrinsics.p(str, "<this>");
        return str.indexOf(c10, i10);
    }

    @InlineOnly
    private static final int n2(String str, String str2, int i10) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(str2, "str");
        return str.indexOf(str2, i10);
    }

    @InlineOnly
    private static final int o2(String str, char c10, int i10) {
        Intrinsics.p(str, "<this>");
        return str.lastIndexOf(c10, i10);
    }

    @InlineOnly
    private static final int p2(String str, String str2, int i10) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(str2, "str");
        return str.lastIndexOf(str2, i10);
    }

    @InlineOnly
    private static final int q2(String str, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        return str.offsetByCodePoints(i10, i11);
    }

    public static final boolean r2(@qd.l CharSequence charSequence, int i10, @qd.l CharSequence other, int i11, int i12, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(other, "other");
        return ((charSequence instanceof String) && (other instanceof String)) ? s2((String) charSequence, i10, (String) other, i11, i12, z10) : StringsKt__StringsKt.v4(charSequence, i10, other, i11, i12, z10);
    }

    public static boolean s2(@qd.l String str, int i10, @qd.l String other, int i11, int i12, boolean z10) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(other, "other");
        return !z10 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z10, i10, other, i11, i12);
    }

    public static /* synthetic */ boolean t2(CharSequence charSequence, int i10, CharSequence charSequence2, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z10 = false;
        }
        return r2(charSequence, i10, charSequence2, i11, i12, z10);
    }

    public static /* synthetic */ boolean u2(String str, int i10, String str2, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z10 = false;
        }
        return s2(str, i10, str2, i11, i12, z10);
    }

    @InlineOnly
    private static final String v1(StringBuffer stringBuffer) {
        Intrinsics.p(stringBuffer, "stringBuffer");
        return new String(stringBuffer);
    }

    @qd.l
    public static String v2(@qd.l CharSequence charSequence, int i10) {
        Intrinsics.p(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.compose.animation.core.z.a("Count 'n' must be non-negative, but was ", i10, org.apache.commons.io.j.f116242a).toString());
        }
        if (i10 == 0) {
            return "";
        }
        int i11 = 1;
        if (i10 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                cArr[i12] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() * i10);
        if (1 <= i10) {
            while (true) {
                sb2.append(charSequence);
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        String string = sb2.toString();
        Intrinsics.m(string);
        return string;
    }

    @InlineOnly
    private static final String w1(StringBuilder stringBuilder) {
        Intrinsics.p(stringBuilder, "stringBuilder");
        return new String(stringBuilder);
    }

    @qd.l
    public static final String w2(@qd.l String str, char c10, char c11, boolean z10) {
        Intrinsics.p(str, "<this>");
        if (!z10) {
            String strReplace = str.replace(c10, c11);
            Intrinsics.o(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (c.J(cCharAt, c10, z10)) {
                cCharAt = c11;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    @InlineOnly
    private static final String x1(byte[] bytes) {
        Intrinsics.p(bytes, "bytes");
        return new String(bytes, Charsets.f108688b);
    }

    @qd.l
    public static final String x2(@qd.l String str, @qd.l String oldValue, @qd.l String newValue, boolean z10) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(oldValue, "oldValue");
        Intrinsics.p(newValue, "newValue");
        int i10 = 0;
        int iF3 = StringsKt__StringsKt.F3(str, oldValue, 0, z10);
        if (iF3 < 0) {
            return str;
        }
        int length = oldValue.length();
        int i11 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i10, iF3);
            sb2.append(newValue);
            i10 = iF3 + length;
            if (iF3 >= str.length()) {
                break;
            }
            iF3 = StringsKt__StringsKt.F3(str, oldValue, iF3 + i11, z10);
        } while (iF3 > 0);
        sb2.append((CharSequence) str, i10, str.length());
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @InlineOnly
    private static final String y1(byte[] bytes, int i10, int i11) {
        Intrinsics.p(bytes, "bytes");
        return new String(bytes, i10, i11, Charsets.f108688b);
    }

    public static /* synthetic */ String y2(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return w2(str, c10, c11, z10);
    }

    @InlineOnly
    private static final String z1(byte[] bytes, int i10, int i11, Charset charset) {
        Intrinsics.p(bytes, "bytes");
        Intrinsics.p(charset, "charset");
        return new String(bytes, i10, i11, charset);
    }

    public static /* synthetic */ String z2(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return x2(str, str2, str3, z10);
    }
}