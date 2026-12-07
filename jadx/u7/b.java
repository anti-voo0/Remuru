package u7;

import androidx.camera.camera2.internal.i1;
import androidx.compose.ui.graphics.colorspace.l0;
import androidx.compose.ui.spatial.d;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: NtpPacket.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0080\b\u0018\u00002\u00020\u0001:\u0003\u001e\u0012\u001dBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0088\u0001\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010,\u001a\u0004\b.\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010,\u001a\u0004\b/\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010,\u001a\u0004\b0\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b1\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010,\u001a\u0004\b2\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u00103\u001a\u0004\b4\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u00103\u001a\u0004\b5\u0010\u001aR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\b6\u0010\u001aR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u00103\u001a\u0004\b7\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001b\u00103\u001a\u0004\b8\u0010\u001aR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u00103\u001a\u0004\b9\u0010\u001a¨\u0006:"}, d2 = {"Lu7/b;", "", "", "warningLeapSecond", "protocolVersion", "protocolMode", "stratum", "maximumPollIntervalPowerOfTwo", "precisionPowerOfTwo", "", "rootDelaySeconds", "rootDispersionSeconds", "referenceTimeSecondsSince1900", "originateTimeSecondsSince1900", "receiveTimeSecondsSince1900", "transmitTimeSecondsSince1900", "<init>", "(BBBBBBDDDDDD)V", "a", "()B", "e", "f", "g", "h", "i", "j", "()D", "k", "l", "b", "c", "d", "m", "(BBBBBBDDDDDD)Lu7/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "B", "z", "s", "r", "x", "o", "q", "D", "v", "w", "u", "p", "t", "y", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f118921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f118922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte f118923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte f118924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte f118925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte f118926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f118927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final double f118928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final double f118929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final double f118930j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final double f118931k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final double f118932l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: NtpPacket.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0005\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lu7/b$a;", "", "", "value", "<init>", "(Ljava/lang/String;IB)V", "B", "c", "()B", "Reserved", "SymmetricActive", "SymmetricPassive", "Client", "Server", "Broadcast", "ReservedNtp", "ReservedPrivate", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final byte value;
        public static final a Reserved = new a("Reserved", 0, (byte) 0);
        public static final a SymmetricActive = new a("SymmetricActive", 1, (byte) 1);
        public static final a SymmetricPassive = new a("SymmetricPassive", 2, (byte) 2);
        public static final a Client = new a("Client", 3, (byte) 3);
        public static final a Server = new a("Server", 4, (byte) 4);
        public static final a Broadcast = new a("Broadcast", 5, (byte) 5);
        public static final a ReservedNtp = new a("ReservedNtp", 6, (byte) 6);
        public static final a ReservedPrivate = new a("ReservedPrivate", 7, (byte) 7);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10, byte b10) {
            this.value = b10;
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{Reserved, SymmetricActive, SymmetricPassive, Client, Server, Broadcast, ReservedNtp, ReservedPrivate};
        }

        @l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final byte c() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: u7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NtpPacket.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0005\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lu7/b$b;", "", "", "valueFrom", "valueTill", "<init>", "(Ljava/lang/String;IBB)V", "B", "c", "()B", "d", "KissOfDeath", "PrimaryReference", "SecondaryReference", "Reserved", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnumC1318b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC1318b[] $VALUES;
        private final byte valueFrom;
        private final byte valueTill;
        public static final EnumC1318b KissOfDeath = new EnumC1318b("KissOfDeath", 0, (byte) 0, (byte) 0);
        public static final EnumC1318b PrimaryReference = new EnumC1318b("PrimaryReference", 1, (byte) 1, (byte) 1);
        public static final EnumC1318b SecondaryReference = new EnumC1318b("SecondaryReference", 2, (byte) 2, com.google.common.base.c.C);
        public static final EnumC1318b Reserved = new EnumC1318b("Reserved", 3, com.google.common.base.c.f81827r, (byte) 127);

        static {
            EnumC1318b[] enumC1318bArrA = a();
            $VALUES = enumC1318bArrA;
            $ENTRIES = EnumEntriesKt.c(enumC1318bArrA);
        }

        private EnumC1318b(String str, int i10, byte b10, byte b11) {
            this.valueFrom = b10;
            this.valueTill = b11;
        }

        private static final /* synthetic */ EnumC1318b[] a() {
            return new EnumC1318b[]{KissOfDeath, PrimaryReference, SecondaryReference, Reserved};
        }

        @l
        public static EnumEntries<EnumC1318b> b() {
            return $ENTRIES;
        }

        public static EnumC1318b valueOf(String str) {
            return (EnumC1318b) Enum.valueOf(EnumC1318b.class, str);
        }

        public static EnumC1318b[] values() {
            return (EnumC1318b[]) $VALUES.clone();
        }

        public final byte c() {
            return this.valueFrom;
        }

        public final byte d() {
            return this.valueTill;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: NtpPacket.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0005\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lu7/b$c;", "", "", "value", "<init>", "(Ljava/lang/String;IB)V", "B", "c", "()B", "NoWarning", "WarningLastMinuteHas61Seconds", "WarningLastMinuteHas59Seconds", "AlertClockUnsynchronized", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        private final byte value;
        public static final c NoWarning = new c("NoWarning", 0, (byte) 0);
        public static final c WarningLastMinuteHas61Seconds = new c("WarningLastMinuteHas61Seconds", 1, (byte) 1);
        public static final c WarningLastMinuteHas59Seconds = new c("WarningLastMinuteHas59Seconds", 2, (byte) 2);
        public static final c AlertClockUnsynchronized = new c("AlertClockUnsynchronized", 3, (byte) 3);

        static {
            c[] cVarArrA = a();
            $VALUES = cVarArrA;
            $ENTRIES = EnumEntriesKt.c(cVarArrA);
        }

        private c(String str, int i10, byte b10) {
            this.value = b10;
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{NoWarning, WarningLastMinuteHas61Seconds, WarningLastMinuteHas59Seconds, AlertClockUnsynchronized};
        }

        @l
        public static EnumEntries<c> b() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        public final byte c() {
            return this.value;
        }
    }

    public b(byte b10, byte b11, byte b12, byte b13, byte b14, byte b15, double d10, double d11, double d12, double d13, double d14, double d15) {
        this.f118921a = b10;
        this.f118922b = b11;
        this.f118923c = b12;
        this.f118924d = b13;
        this.f118925e = b14;
        this.f118926f = b15;
        this.f118927g = d10;
        this.f118928h = d11;
        this.f118929i = d12;
        this.f118930j = d13;
        this.f118931k = d14;
        this.f118932l = d15;
    }

    public static b n(b bVar, byte b10, byte b11, byte b12, byte b13, byte b14, byte b15, double d10, double d11, double d12, double d13, double d14, double d15, int i10, Object obj) {
        byte b16 = (i10 & 1) != 0 ? bVar.f118921a : b10;
        byte b17 = (i10 & 2) != 0 ? bVar.f118922b : b11;
        byte b18 = (i10 & 4) != 0 ? bVar.f118923c : b12;
        byte b19 = (i10 & 8) != 0 ? bVar.f118924d : b13;
        byte b20 = (i10 & 16) != 0 ? bVar.f118925e : b14;
        byte b21 = (i10 & 32) != 0 ? bVar.f118926f : b15;
        double d16 = (i10 & 64) != 0 ? bVar.f118927g : d10;
        double d17 = (i10 & 128) != 0 ? bVar.f118928h : d11;
        double d18 = (i10 & 256) != 0 ? bVar.f118929i : d12;
        double d19 = (i10 & 512) != 0 ? bVar.f118930j : d13;
        byte b22 = b16;
        byte b23 = b17;
        double d20 = (i10 & 1024) != 0 ? bVar.f118931k : d14;
        double d21 = (i10 & 2048) != 0 ? bVar.f118932l : d15;
        bVar.getClass();
        return new b(b22, b23, b18, b19, b20, b21, d16, d17, d18, d19, d20, d21);
    }

    public final byte a() {
        return this.f118921a;
    }

    public final double b() {
        return this.f118930j;
    }

    public final double c() {
        return this.f118931k;
    }

    public final double d() {
        return this.f118932l;
    }

    public final byte e() {
        return this.f118922b;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f118921a == bVar.f118921a && this.f118922b == bVar.f118922b && this.f118923c == bVar.f118923c && this.f118924d == bVar.f118924d && this.f118925e == bVar.f118925e && this.f118926f == bVar.f118926f && Double.compare(this.f118927g, bVar.f118927g) == 0 && Double.compare(this.f118928h, bVar.f118928h) == 0 && Double.compare(this.f118929i, bVar.f118929i) == 0 && Double.compare(this.f118930j, bVar.f118930j) == 0 && Double.compare(this.f118931k, bVar.f118931k) == 0 && Double.compare(this.f118932l, bVar.f118932l) == 0;
    }

    public final byte f() {
        return this.f118923c;
    }

    public final byte g() {
        return this.f118924d;
    }

    public final byte h() {
        return this.f118925e;
    }

    public int hashCode() {
        return Double.hashCode(this.f118932l) + l0.a(this.f118931k, l0.a(this.f118930j, l0.a(this.f118929i, l0.a(this.f118928h, l0.a(this.f118927g, (Byte.hashCode(this.f118926f) + ((Byte.hashCode(this.f118925e) + ((Byte.hashCode(this.f118924d) + ((Byte.hashCode(this.f118923c) + ((Byte.hashCode(this.f118922b) + (Byte.hashCode(this.f118921a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31), 31), 31);
    }

    public final byte i() {
        return this.f118926f;
    }

    public final double j() {
        return this.f118927g;
    }

    public final double k() {
        return this.f118928h;
    }

    public final double l() {
        return this.f118929i;
    }

    @l
    public final b m(byte b10, byte b11, byte b12, byte b13, byte b14, byte b15, double d10, double d11, double d12, double d13, double d14, double d15) {
        return new b(b10, b11, b12, b13, b14, b15, d10, d11, d12, d13, d14, d15);
    }

    public final byte o() {
        return this.f118925e;
    }

    public final double p() {
        return this.f118930j;
    }

    public final byte q() {
        return this.f118926f;
    }

    public final byte r() {
        return this.f118923c;
    }

    public final byte s() {
        return this.f118922b;
    }

    public final double t() {
        return this.f118931k;
    }

    @l
    public String toString() {
        byte b10 = this.f118921a;
        byte b11 = this.f118922b;
        byte b12 = this.f118923c;
        byte b13 = this.f118924d;
        byte b14 = this.f118925e;
        byte b15 = this.f118926f;
        double d10 = this.f118927g;
        double d11 = this.f118928h;
        double d12 = this.f118929i;
        double d13 = this.f118930j;
        double d14 = this.f118931k;
        double d15 = this.f118932l;
        StringBuilder sbA = i1.a("NtpPacket(warningLeapSecond=", b10, ", protocolVersion=", b11, ", protocolMode=");
        d.a(sbA, b12, ", stratum=", b13, ", maximumPollIntervalPowerOfTwo=");
        d.a(sbA, b14, ", precisionPowerOfTwo=", b15, ", rootDelaySeconds=");
        sbA.append(d10);
        sbA.append(", rootDispersionSeconds=");
        sbA.append(d11);
        sbA.append(", referenceTimeSecondsSince1900=");
        sbA.append(d12);
        sbA.append(", originateTimeSecondsSince1900=");
        sbA.append(d13);
        sbA.append(", receiveTimeSecondsSince1900=");
        sbA.append(d14);
        sbA.append(", transmitTimeSecondsSince1900=");
        sbA.append(d15);
        sbA.append(")");
        return sbA.toString();
    }

    public final double u() {
        return this.f118929i;
    }

    public final double v() {
        return this.f118927g;
    }

    public final double w() {
        return this.f118928h;
    }

    public final byte x() {
        return this.f118924d;
    }

    public final double y() {
        return this.f118932l;
    }

    public final byte z() {
        return this.f118921a;
    }
}