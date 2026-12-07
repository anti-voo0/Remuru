package kotlin.uuid;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Comparator;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.comparisons.ComparisonsKt;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Uuid.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "2.0")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u00016B\u0019\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ^\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t26\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00028\u00000\nH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u000e\u0010\u000fJ^\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t26\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00028\u00000\nH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0019\u001a\u00020\u00182\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010\u001dJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b$\u0010\"J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u0018\u0010*\u001a\u00020)2\u0006\u0010%\u001a\u00020\u0000H\u0097\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-R \u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b2\u00103\u001a\u0004\b0\u00101R \u0010\u0006\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b*\u0010/\u0012\u0004\b5\u00103\u001a\u0004\b4\u00101\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00067"}, d2 = {"Lkotlin/uuid/Uuid;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "mostSignificantBits", "leastSignificantBits", "<init>", "(JJ)V", "T", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "action", "k", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/ULong;", "m", "", "n", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "input", "", "g", "(Ljava/io/ObjectInputStream;)V", "", "toString", "()Ljava/lang/String;", "i", "j", "", "h", "()[B", "Lkotlin/UByteArray;", "l", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "b", "(Lkotlin/uuid/Uuid;)I", "hashCode", "()I", "a", "J", "e", "()J", "f", "()V", "c", "d", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalUuidApi
public final class Uuid implements Comparable<Uuid>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final Companion f108917c = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private static final Uuid f108918d = new Uuid(0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f108919e = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f108920f = 128;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f108921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f108922b;

    /* JADX INFO: compiled from: Uuid.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\tJ\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u0016J\r\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u001dj\b\u0012\u0004\u0012\u00020\u0007`\u001e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001f\u0010 R\u0017\u0010#\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001cR\u0014\u0010'\u001a\u00020&8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020&8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010(¨\u0006*"}, d2 = {"Lkotlin/uuid/Uuid$Companion;", "", "<init>", "()V", "", "mostSignificantBits", "leastSignificantBits", "Lkotlin/uuid/Uuid;", "b", "(JJ)Lkotlin/uuid/Uuid;", "Lkotlin/ULong;", "d", "", "byteArray", "a", "([B)Lkotlin/uuid/Uuid;", "Lkotlin/UByteArray;", "ubyteArray", "c", "", "uuidString", "h", "(Ljava/lang/String;)Lkotlin/uuid/Uuid;", "hexDashString", "j", "hexString", "i", "k", "()Lkotlin/uuid/Uuid;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "e", "()Ljava/util/Comparator;", "f", "LEXICAL_ORDER", "NIL", "Lkotlin/uuid/Uuid;", "g", "", "SIZE_BYTES", "I", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Deprecated(message = "Use naturalOrder<Uuid>() instead", replaceWith = @ReplaceWith(expression = "naturalOrder<Uuid>()", imports = {"kotlin.comparisons.naturalOrder"}))
        @DeprecatedSinceKotlin(warningSince = "2.1")
        public static /* synthetic */ void f() {
        }

        @l
        public final Uuid a(@l byte[] byteArray) {
            Intrinsics.p(byteArray, "byteArray");
            if (byteArray.length == 16) {
                return b(c.s(byteArray, 0), c.s(byteArray, 8));
            }
            throw new IllegalArgumentException(("Expected exactly 16 bytes, but was " + c.v(byteArray, 32) + " of size " + byteArray.length).toString());
        }

        @l
        public final Uuid b(long j10, long j11) {
            return (j10 == 0 && j11 == 0) ? Uuid.f108918d : new Uuid(j10, j11, null);
        }

        @SinceKotlin(version = "2.1")
        @l
        @ExperimentalUnsignedTypes
        public final Uuid c(@l byte[] bArr) {
            Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-ubyteArray$0");
            return a(bArr);
        }

        @l
        public final Uuid d(long j10, long j11) {
            return b(j10, j11);
        }

        @l
        public final Comparator<Uuid> e() {
            return ComparisonsKt.q();
        }

        @l
        public final Uuid g() {
            return Uuid.f108918d;
        }

        @l
        public final Uuid h(@l String uuidString) {
            Intrinsics.p(uuidString, "uuidString");
            int length = uuidString.length();
            if (length == 32) {
                return c.x(uuidString);
            }
            if (length == 36) {
                return c.y(uuidString);
            }
            throw new IllegalArgumentException("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"" + c.u(uuidString, 64) + "\" of length " + uuidString.length());
        }

        @l
        public final Uuid i(@l String hexString) {
            Intrinsics.p(hexString, "hexString");
            if (hexString.length() == 32) {
                return c.x(hexString);
            }
            throw new IllegalArgumentException(("Expected a 32-char hexadecimal string, but was \"" + c.u(hexString, 64) + "\" of length " + hexString.length()).toString());
        }

        @SinceKotlin(version = "2.1")
        @l
        public final Uuid j(@l String hexDashString) {
            Intrinsics.p(hexDashString, "hexDashString");
            if (hexDashString.length() == 36) {
                return c.y(hexDashString);
            }
            throw new IllegalArgumentException(("Expected a 36-char string in the standard hex-and-dash UUID format, but was \"" + c.u(hexDashString, 64) + "\" of length " + hexDashString.length()).toString());
        }

        @l
        public final Uuid k() {
            return b.h();
        }

        private Companion() {
        }
    }

    public /* synthetic */ Uuid(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    @PublishedApi
    public static /* synthetic */ void d() {
    }

    @PublishedApi
    public static /* synthetic */ void f() {
    }

    private final void g(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    @InlineOnly
    private final <T> T k(Function2<? super Long, ? super Long, ? extends T> action) {
        Intrinsics.p(action, "action");
        return (T) action.invoke(Long.valueOf(this.f108921a), Long.valueOf(this.f108922b));
    }

    @InlineOnly
    private final <T> T m(Function2<? super ULong, ? super ULong, ? extends T> action) {
        Intrinsics.p(action, "action");
        long j10 = this.f108921a;
        ULong.h(j10);
        return (T) action.invoke(ULong.b(j10), ULong.b(this.f108922b));
    }

    private final Object n() {
        return b.i(this);
    }

    @Override // java.lang.Comparable
    @SinceKotlin(version = "2.1")
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(@l Uuid other) {
        Intrinsics.p(other, "other");
        long j10 = this.f108921a;
        if (j10 != other.f108921a) {
            ULong.h(j10);
            return Long.compareUnsigned(j10, other.f108921a);
        }
        long j11 = this.f108922b;
        ULong.h(j11);
        return Long.compareUnsigned(j11, other.f108922b);
    }

    public final long c() {
        return this.f108922b;
    }

    public final long e() {
        return this.f108921a;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Uuid)) {
            return false;
        }
        Uuid uuid = (Uuid) obj;
        return this.f108921a == uuid.f108921a && this.f108922b == uuid.f108922b;
    }

    @l
    public final byte[] h() {
        byte[] bArr = new byte[16];
        c.t(bArr, 0, this.f108921a);
        c.t(bArr, 8, this.f108922b);
        return bArr;
    }

    public int hashCode() {
        return Long.hashCode(this.f108921a ^ this.f108922b);
    }

    @SinceKotlin(version = "2.1")
    @l
    public final String i() {
        byte[] bArr = new byte[36];
        c.r(this.f108921a, bArr, 0, 0, 4);
        bArr[8] = 45;
        c.r(this.f108921a, bArr, 9, 4, 6);
        bArr[13] = 45;
        c.r(this.f108921a, bArr, 14, 6, 8);
        bArr[18] = 45;
        c.r(this.f108922b, bArr, 19, 0, 2);
        bArr[23] = 45;
        c.r(this.f108922b, bArr, 24, 2, 8);
        return StringsKt.U1(bArr);
    }

    @l
    public final String j() {
        byte[] bArr = new byte[32];
        c.r(this.f108921a, bArr, 0, 0, 8);
        c.r(this.f108922b, bArr, 16, 0, 8);
        return StringsKt.U1(bArr);
    }

    @SinceKotlin(version = "2.1")
    @l
    @ExperimentalUnsignedTypes
    public final byte[] l() {
        return h();
    }

    @l
    public String toString() {
        return i();
    }

    private Uuid(long j10, long j11) {
        this.f108921a = j10;
        this.f108922b = j11;
    }
}