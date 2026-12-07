package kotlin.io.encoding;

import androidx.camera.camera2.internal.i1;
import androidx.compose.foundation.text.input.j;
import androidx.datastore.preferences.protobuf.n2;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.collections.AbstractList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import okio.h1;
import qd.l;

/* JADX INFO: compiled from: Base64.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "2.2")
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u001e\b\u0017\u0018\u0000 =2\u00020\u0001:\u0002NOB)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0007H\u0007¢\u0006\u0004\b#\u0010$J)\u0010%\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b%\u0010&J;\u0010'\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b'\u0010\u0014J)\u0010)\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b)\u0010*J?\u0010.\u001a\u00028\u0000\"\f\b\u0000\u0010-*\u00060+j\u0002`,2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b.\u0010/J)\u00100\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b0\u0010&J;\u00101\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b1\u0010\u0014J)\u00103\u001a\u00020\r2\u0006\u0010\u000e\u001a\u0002022\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b3\u00104J;\u00105\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u0002022\u0006\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b5\u00106J'\u00107\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b7\u0010&J7\u00108\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b8\u0010\u0014J\u0017\u0010:\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0000¢\u0006\u0004\b:\u0010;J'\u0010<\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b<\u0010\u001dJ'\u0010=\u001a\u00020\r2\u0006\u0010\u000e\u001a\u0002022\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b=\u00104J\u0017\u0010>\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b>\u0010?J'\u0010@\u001a\u00020\u00192\u0006\u00109\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b@\u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010B\u001a\u0004\bE\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bG\u0010HR\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010M\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010C¨\u0006P"}, d2 = {"Lkotlin/io/encoding/Base64;", "", "", "isUrlSafe", "isMimeScheme", "", "mimeLineLength", "Lkotlin/io/encoding/Base64$PaddingOption;", "paddingOption", "<init>", "(ZZILkotlin/io/encoding/Base64$PaddingOption;)V", "J", "()Z", "", "source", "destination", "destinationOffset", "startIndex", "endIndex", "n", "([B[BIII)I", "padIndex", "byteStart", "G", "([BIII)I", "", "h", "(I)V", "K", "([BII)I", "destinationSize", "capacityNeeded", "g", "(III)V", "option", "L", "(Lkotlin/io/encoding/Base64$PaddingOption;)Lkotlin/io/encoding/Base64;", "B", "([BII)[B", "v", "", "t", "([BII)Ljava/lang/String;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "z", "([BLjava/lang/Appendable;II)Ljava/lang/Appendable;", "k", "p", "", "j", "(Ljava/lang/CharSequence;II)[B", "o", "(Ljava/lang/CharSequence;[BIII)I", "D", "x", "sourceSize", "y", "(I)I", "s", "f", "e", "([B)Ljava/lang/String;", "i", "a", "Z", "I", "b", "H", "c", "E", "()I", "d", "Lkotlin/io/encoding/Base64$PaddingOption;", "F", "()Lkotlin/io/encoding/Base64$PaddingOption;", "mimeGroupsPerLine", "PaddingOption", "Default", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@WasExperimental(markerClass = {ExperimentalEncodingApi.class})
public class Base64 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f108126g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f108127h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f108128i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f108129j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte f108130k = 61;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f108131l = 76;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f108132m = 64;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @l
    private static final Base64 f108134o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @l
    private static final Base64 f108135p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @l
    private static final Base64 f108136q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f108137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f108138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f108139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final PaddingOption f108140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f108141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    public static final Default f108125f = new Default(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @l
    private static final byte[] f108133n = {13, 10};

    /* JADX INFO: compiled from: Base64.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00178\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013¨\u0006\u001c"}, d2 = {"Lkotlin/io/encoding/Base64$Default;", "Lkotlin/io/encoding/Base64;", "<init>", "()V", "", "mimeLineSeparatorSymbols", "[B", "N", "()[B", "UrlSafe", "Lkotlin/io/encoding/Base64;", "P", "()Lkotlin/io/encoding/Base64;", "Mime", "M", "Pem", "O", "", "bitsPerByte", "I", "bitsPerSymbol", "bytesPerGroup", "symbolsPerGroup", "", "padSymbol", "B", "lineLengthMime", "lineLengthPem", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Default extends Base64 {
        public /* synthetic */ Default(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @l
        public final Base64 M() {
            return Base64.f108135p;
        }

        @l
        public final byte[] N() {
            return Base64.f108133n;
        }

        @l
        public final Base64 O() {
            return Base64.f108136q;
        }

        @l
        public final Base64 P() {
            return Base64.f108134o;
        }

        private Default() {
            super(false, false, -1, PaddingOption.PRESENT, null);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Base64.kt */
    @SinceKotlin(version = "2.0")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlin/io/encoding/Base64$PaddingOption;", "", "<init>", "(Ljava/lang/String;I)V", "PRESENT", "ABSENT", "PRESENT_OPTIONAL", "ABSENT_OPTIONAL", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PaddingOption {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PaddingOption[] $VALUES;
        public static final PaddingOption PRESENT = new PaddingOption("PRESENT", 0);
        public static final PaddingOption ABSENT = new PaddingOption("ABSENT", 1);
        public static final PaddingOption PRESENT_OPTIONAL = new PaddingOption("PRESENT_OPTIONAL", 2);
        public static final PaddingOption ABSENT_OPTIONAL = new PaddingOption("ABSENT_OPTIONAL", 3);

        static {
            PaddingOption[] paddingOptionArrA = a();
            $VALUES = paddingOptionArrA;
            $ENTRIES = EnumEntriesKt.c(paddingOptionArrA);
        }

        private PaddingOption(String str, int i10) {
        }

        private static final /* synthetic */ PaddingOption[] a() {
            return new PaddingOption[]{PRESENT, ABSENT, PRESENT_OPTIONAL, ABSENT_OPTIONAL};
        }

        @l
        public static EnumEntries<PaddingOption> b() {
            return $ENTRIES;
        }

        public static PaddingOption valueOf(String str) {
            return (PaddingOption) Enum.valueOf(PaddingOption.class, str);
        }

        public static PaddingOption[] values() {
            return (PaddingOption[]) $VALUES.clone();
        }
    }

    static {
        PaddingOption paddingOption = PaddingOption.PRESENT;
        f108134o = new Base64(true, false, -1, paddingOption);
        f108135p = new Base64(false, true, f108131l, paddingOption);
        f108136q = new Base64(false, true, 64, paddingOption);
    }

    public /* synthetic */ Base64(boolean z10, boolean z11, int i10, PaddingOption paddingOption, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, i10, paddingOption);
    }

    public static /* synthetic */ Appendable A(Base64 base64, byte[] bArr, Appendable appendable, int i10, int i11, int i12, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeToAppendable");
        }
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = bArr.length;
        }
        base64.z(bArr, appendable, i10, i11);
        return appendable;
    }

    public static /* synthetic */ byte[] C(Base64 base64, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeToByteArray");
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return base64.B(bArr, i10, i11);
    }

    private final int G(byte[] bArr, int i10, int i11, int i12) {
        if (i12 == -8) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Redundant pad character at index ", i10));
        }
        if (i12 == -6) {
            h(i10);
            return i10 + 1;
        }
        if (i12 != -4) {
            if (i12 == -2) {
                return i10 + 1;
            }
            throw new IllegalStateException("Unreachable");
        }
        h(i10);
        int iK = K(bArr, i10 + 1, i11);
        if (iK == i11 || bArr[iK] != 61) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Missing one pad character at index ", iK));
        }
        return iK + 1;
    }

    private final boolean J() {
        PaddingOption paddingOption = this.f108140d;
        return paddingOption == PaddingOption.PRESENT || paddingOption == PaddingOption.PRESENT_OPTIONAL;
    }

    private final int K(byte[] bArr, int i10, int i11) {
        if (!this.f108138b) {
            return i10;
        }
        while (i10 < i11) {
            if (Base64Kt.f108143b[bArr[i10] & 255] != -1) {
                break;
            }
            i10++;
        }
        return i10;
    }

    private final void g(int i10, int i11, int i12) {
        if (i11 < 0 || i11 > i10) {
            throw new IndexOutOfBoundsException(j.a("destination offset: ", i11, ", destination size: ", i10));
        }
        int i13 = i11 + i12;
        if (i13 < 0 || i13 > i10) {
            StringBuilder sbA = i1.a("The destination array does not have enough capacity, destination offset: ", i11, ", destination size: ", i10, ", capacity needed: ");
            sbA.append(i12);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
    }

    private final void h(int i10) {
        if (this.f108140d == PaddingOption.ABSENT) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("The padding option is set to ABSENT, but the input has a pad character at index ", i10));
        }
    }

    public static /* synthetic */ byte[] l(Base64 base64, CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = charSequence.length();
        }
        return base64.j(charSequence, i10, i11);
    }

    public static /* synthetic */ byte[] m(Base64 base64, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return base64.k(bArr, i10, i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d7, code lost:
    
        if (r7 == (-2)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00da, code lost:
    
        if (r7 == (-8)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00dc, code lost:
    
        if (r4 != 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e2, code lost:
    
        if (r19.f108140d == kotlin.io.encoding.Base64.PaddingOption.PRESENT) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ec, code lost:
    
        throw new java.lang.IllegalArgumentException("The padding option is set to PRESENT, but the input is not properly padded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ed, code lost:
    
        if (r8 != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ef, code lost:
    
        r3 = K(r20, r6, r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f3, code lost:
    
        if (r3 < r24) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f7, code lost:
    
        return r9 - r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f8, code lost:
    
        r1 = r20[r3] & 255;
        r4 = new java.lang.StringBuilder("Symbol '");
        r4.append((char) r1);
        r4.append("'(");
        kotlin.text.CharsKt.a(8);
        r1 = java.lang.Integer.toString(r1, 8);
        kotlin.jvm.internal.Intrinsics.o(r1, "toString(...)");
        r4.append(r1);
        r4.append(") at index ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0129, code lost:
    
        throw new java.lang.IllegalArgumentException(android.support.v4.media.b.a(r4, r3 - 1, " is prohibited after the pad character"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0131, code lost:
    
        throw new java.lang.IllegalArgumentException("The pad bits must be zeros");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0139, code lost:
    
        throw new java.lang.IllegalArgumentException("The last unit of input does not have enough bits");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int n(byte[] bArr, byte[] bArr2, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int[] iArr = this.f108137a ? Base64Kt.f108145d : Base64Kt.f108143b;
        int i16 = -8;
        int i17 = i10;
        int iG = i11;
        int i18 = -8;
        int i19 = 0;
        while (true) {
            if (iG >= i12) {
                i13 = 0;
                break;
            }
            if (i18 != i16 || iG + 3 >= i12) {
                i14 = 1;
                i15 = 8;
            } else {
                i14 = 1;
                int i20 = iG + 4;
                i15 = 8;
                int i21 = (iArr[bArr[iG + 1] & 255] << 12) | (iArr[bArr[iG] & 255] << 18) | (iArr[bArr[iG + 2] & 255] << 6) | iArr[bArr[iG + 3] & 255];
                if (i21 >= 0) {
                    bArr2[i17] = (byte) (i21 >> 16);
                    int i22 = i17 + 2;
                    bArr2[i17 + 1] = (byte) (i21 >> 8);
                    i17 += 3;
                    bArr2[i22] = (byte) i21;
                    iG = i20;
                }
                i16 = -8;
            }
            int i23 = bArr[iG] & 255;
            int i24 = iArr[i23];
            if (i24 >= 0) {
                iG++;
                i19 = (i19 << 6) | i24;
                int i25 = i18 + 6;
                if (i25 >= 0) {
                    bArr2[i17] = (byte) (i19 >>> i25);
                    i19 &= (i14 << i25) - 1;
                    i18 -= 2;
                    i17++;
                } else {
                    i18 = i25;
                }
            } else {
                if (i24 == -2) {
                    iG = G(bArr, iG, i12, i18);
                    i13 = i14;
                    break;
                }
                if (!this.f108138b) {
                    StringBuilder sb2 = new StringBuilder("Invalid symbol '");
                    sb2.append((char) i23);
                    sb2.append("'(");
                    CharsKt.a(i15);
                    String string = Integer.toString(i23, i15);
                    Intrinsics.o(string, "toString(...)");
                    sb2.append(string);
                    sb2.append(") at index ");
                    sb2.append(iG);
                    throw new IllegalArgumentException(sb2.toString());
                }
                iG++;
            }
            i16 = -8;
        }
    }

    public static /* synthetic */ int q(Base64 base64, CharSequence charSequence, byte[] bArr, int i10, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeIntoByteArray");
        }
        if ((i13 & 4) != 0) {
            i10 = 0;
        }
        if ((i13 & 8) != 0) {
            i11 = 0;
        }
        if ((i13 & 16) != 0) {
            i12 = charSequence.length();
        }
        return base64.o(charSequence, bArr, i10, i11, i12);
    }

    public static /* synthetic */ int r(Base64 base64, byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeIntoByteArray");
        }
        if ((i13 & 4) != 0) {
            i10 = 0;
        }
        if ((i13 & 8) != 0) {
            i11 = 0;
        }
        if ((i13 & 16) != 0) {
            i12 = bArr.length;
        }
        return base64.p(bArr, bArr2, i10, i11, i12);
    }

    public static /* synthetic */ String u(Base64 base64, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encode");
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return base64.t(bArr, i10, i11);
    }

    public static /* synthetic */ int w(Base64 base64, byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeIntoByteArray");
        }
        if ((i13 & 4) != 0) {
            i10 = 0;
        }
        if ((i13 & 8) != 0) {
            i11 = 0;
        }
        if ((i13 & 16) != 0) {
            i12 = bArr.length;
        }
        return base64.v(bArr, bArr2, i10, i11, i12);
    }

    @l
    public final byte[] B(@l byte[] source, int i10, int i11) {
        Intrinsics.p(source, "source");
        return D(source, i10, i11);
    }

    @l
    public final byte[] D(@l byte[] source, int i10, int i11) {
        Intrinsics.p(source, "source");
        i(source.length, i10, i11);
        byte[] bArr = new byte[y(i11 - i10)];
        x(source, bArr, 0, i10, i11);
        return bArr;
    }

    public final int E() {
        return this.f108139c;
    }

    @l
    public final PaddingOption F() {
        return this.f108140d;
    }

    public final boolean H() {
        return this.f108138b;
    }

    public final boolean I() {
        return this.f108137a;
    }

    @SinceKotlin(version = "2.0")
    @l
    public final Base64 L(@l PaddingOption option) {
        Intrinsics.p(option, "option");
        return this.f108140d == option ? this : new Base64(this.f108137a, this.f108138b, this.f108139c, option);
    }

    @l
    public final String e(@l byte[] source) {
        Intrinsics.p(source, "source");
        StringBuilder sb2 = new StringBuilder(source.length);
        for (byte b10 : source) {
            sb2.append((char) b10);
        }
        return sb2.toString();
    }

    @l
    public final byte[] f(@l CharSequence source, int i10, int i11) {
        Intrinsics.p(source, "source");
        i(source.length(), i10, i11);
        byte[] bArr = new byte[i11 - i10];
        int i12 = 0;
        while (i10 < i11) {
            char cCharAt = source.charAt(i10);
            if (cCharAt <= 255) {
                bArr[i12] = (byte) cCharAt;
                i12++;
            } else {
                bArr[i12] = h1.f115764a;
                i12++;
            }
            i10++;
        }
        return bArr;
    }

    public final void i(int i10, int i11, int i12) {
        AbstractList.f107797a.a(i11, i12, i10);
    }

    @l
    public final byte[] j(@l CharSequence source, int i10, int i11) {
        byte[] bArrF;
        Intrinsics.p(source, "source");
        if (source instanceof String) {
            String str = (String) source;
            i(str.length(), i10, i11);
            String strSubstring = str.substring(i10, i11);
            Intrinsics.o(strSubstring, "substring(...)");
            bArrF = strSubstring.getBytes(Charsets.f108693g);
            Intrinsics.o(bArrF, "getBytes(...)");
        } else {
            bArrF = f(source, i10, i11);
        }
        return m(this, bArrF, 0, 0, 6, null);
    }

    @l
    public final byte[] k(@l byte[] source, int i10, int i11) {
        Intrinsics.p(source, "source");
        i(source.length, i10, i11);
        int iS = s(source, i10, i11);
        byte[] bArr = new byte[iS];
        if (n(source, bArr, 0, i10, i11) == iS) {
            return bArr;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int o(@l CharSequence source, @l byte[] destination, int i10, int i11, int i12) {
        byte[] bArrF;
        Intrinsics.p(source, "source");
        Intrinsics.p(destination, "destination");
        if (source instanceof String) {
            String str = (String) source;
            i(str.length(), i11, i12);
            String strSubstring = str.substring(i11, i12);
            Intrinsics.o(strSubstring, "substring(...)");
            bArrF = strSubstring.getBytes(Charsets.f108693g);
            Intrinsics.o(bArrF, "getBytes(...)");
        } else {
            bArrF = f(source, i11, i12);
        }
        return r(this, bArrF, destination, i10, 0, 0, 24, null);
    }

    public final int p(@l byte[] source, @l byte[] destination, int i10, int i11, int i12) {
        Intrinsics.p(source, "source");
        Intrinsics.p(destination, "destination");
        i(source.length, i11, i12);
        g(destination.length, i10, s(source, i11, i12));
        return n(source, destination, i10, i11, i12);
    }

    public final int s(@l byte[] source, int i10, int i11) {
        Intrinsics.p(source, "source");
        int i12 = i11 - i10;
        if (i12 == 0) {
            return 0;
        }
        if (i12 == 1) {
            throw new IllegalArgumentException(j.a("Input should have at least 2 symbols for Base64 decoding, startIndex: ", i10, ", endIndex: ", i11));
        }
        if (this.f108138b) {
            while (true) {
                if (i10 >= i11) {
                    break;
                }
                int i13 = Base64Kt.f108143b[source[i10] & 255];
                if (i13 < 0) {
                    if (i13 == -2) {
                        i12 -= i11 - i10;
                        break;
                    }
                    i12--;
                }
                i10++;
            }
        } else if (source[i11 - 1] == 61) {
            i12 = source[i11 + (-2)] == 61 ? i12 - 2 : i12 - 1;
        }
        return (int) ((((long) i12) * ((long) 6)) / ((long) 8));
    }

    @l
    public final String t(@l byte[] source, int i10, int i11) {
        Intrinsics.p(source, "source");
        return new String(D(source, i10, i11), Charsets.f108693g);
    }

    public final int v(@l byte[] source, @l byte[] destination, int i10, int i11, int i12) {
        Intrinsics.p(source, "source");
        Intrinsics.p(destination, "destination");
        return x(source, destination, i10, i11, i12);
    }

    public final int x(@l byte[] source, @l byte[] destination, int i10, int i11, int i12) {
        int i13 = i11;
        Intrinsics.p(source, "source");
        Intrinsics.p(destination, "destination");
        i(source.length, i13, i12);
        g(destination.length, i10, y(i12 - i13));
        byte[] bArr = this.f108137a ? Base64Kt.f108144c : Base64Kt.f108142a;
        int i14 = this.f108138b ? this.f108141e : Integer.MAX_VALUE;
        int i15 = i10;
        while (i13 + 2 < i12) {
            int iMin = Math.min((i12 - i13) / 3, i14);
            for (int i16 = 0; i16 < iMin; i16++) {
                int i17 = source[i13] & 255;
                int i18 = i13 + 2;
                int i19 = source[i13 + 1] & 255;
                i13 += 3;
                int i20 = (i19 << 8) | (i17 << 16) | (source[i18] & 255);
                destination[i15] = bArr[i20 >>> 18];
                destination[i15 + 1] = bArr[(i20 >>> 12) & 63];
                int i21 = i15 + 3;
                destination[i15 + 2] = bArr[(i20 >>> 6) & 63];
                i15 += 4;
                destination[i21] = bArr[i20 & 63];
            }
            if (iMin == i14 && i13 != i12) {
                int i22 = i15 + 1;
                byte[] bArr2 = f108133n;
                destination[i15] = bArr2[0];
                i15 += 2;
                destination[i22] = bArr2[1];
            }
        }
        int i23 = i12 - i13;
        if (i23 == 1) {
            int i24 = i13 + 1;
            int i25 = (source[i13] & 255) << 4;
            destination[i15] = bArr[i25 >>> 6];
            int i26 = i15 + 2;
            destination[i15 + 1] = bArr[i25 & 63];
            if (J()) {
                int i27 = i15 + 3;
                destination[i26] = f108130k;
                i15 += 4;
                destination[i27] = f108130k;
                i13 = i24;
            } else {
                i13 = i24;
                i15 = i26;
            }
        } else if (i23 == 2) {
            int i28 = i13 + 1;
            int i29 = source[i13] & 255;
            i13 += 2;
            int i30 = ((source[i28] & 255) << 2) | (i29 << 10);
            destination[i15] = bArr[i30 >>> 12];
            destination[i15 + 1] = bArr[(i30 >>> 6) & 63];
            int i31 = i15 + 3;
            destination[i15 + 2] = bArr[i30 & 63];
            if (J()) {
                i15 += 4;
                destination[i31] = f108130k;
            } else {
                i15 = i31;
            }
        }
        if (i13 == i12) {
            return i15 - i10;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int y(int i10) {
        int i11 = i10 / 3;
        int i12 = i10 % 3;
        int iA = i11 * 4;
        if (i12 != 0) {
            iA += J() ? 4 : i12 + 1;
        }
        if (iA < 0) {
            throw new IllegalArgumentException("Input is too big");
        }
        if (this.f108138b) {
            iA = n2.a(iA - 1, this.f108139c, 2, iA);
        }
        if (iA >= 0) {
            return iA;
        }
        throw new IllegalArgumentException("Input is too big");
    }

    @l
    public final <A extends Appendable> A z(@l byte[] source, @l A destination, int i10, int i11) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(destination, "destination");
        destination.append(new String(D(source, i10, i11), Charsets.f108693g));
        return destination;
    }

    private Base64(boolean z10, boolean z11, int i10, PaddingOption paddingOption) {
        this.f108137a = z10;
        this.f108138b = z11;
        this.f108139c = i10;
        this.f108140d = paddingOption;
        if (z10 && z11) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f108141e = i10 / 4;
    }
}