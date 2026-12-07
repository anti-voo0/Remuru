package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: WireFormat.java */
/* JADX INFO: loaded from: classes5.dex */
public final class w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f87170a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f87171b = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f87172c = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f87173d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f87174e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f87175f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f87176g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f87177h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f87178i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f87179j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f87180k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f87181l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f87182m = 7;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f87183n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f87184o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f87185p = 3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f87186q = 11;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f87187r = 12;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f87188s = 16;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f87189t = 26;

    /* JADX INFO: compiled from: WireFormat.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87190a;

        static {
            int[] iArr = new int[b.values().length];
            f87190a = iArr;
            try {
                iArr[b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87190a[b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87190a[b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87190a[b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87190a[b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87190a[b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87190a[b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f87190a[b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f87190a[b.BYTES.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f87190a[b.UINT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f87190a[b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f87190a[b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f87190a[b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f87190a[b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f87190a[b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f87190a[b.GROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f87190a[b.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f87190a[b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: WireFormat.java */
    public static class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b BOOL;
        public static final b BYTES;
        public static final b DOUBLE;
        public static final b ENUM;
        public static final b FIXED32;
        public static final b FIXED64;
        public static final b FLOAT;
        public static final b GROUP;
        public static final b INT32;
        public static final b INT64;
        public static final b MESSAGE;
        public static final b SFIXED32;
        public static final b SFIXED64;
        public static final b SINT32;
        public static final b SINT64;
        public static final b STRING;
        public static final b UINT32;
        public static final b UINT64;
        private final c javaType;
        private final int wireType;

        /* JADX INFO: compiled from: WireFormat.java */
        enum a extends b {
            a(String $enum$name, int $enum$ordinal, final c javaType, final int wireType) {
                super($enum$name, $enum$ordinal, javaType, wireType, null);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w4$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WireFormat.java */
        enum C0928b extends b {
            C0928b(String $enum$name, int $enum$ordinal, final c javaType, final int wireType) {
                super($enum$name, $enum$ordinal, javaType, wireType, null);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.w4.b
            public boolean c() {
                return false;
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        enum c extends b {
            c(String $enum$name, int $enum$ordinal, final c javaType, final int wireType) {
                super($enum$name, $enum$ordinal, javaType, wireType, null);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.w4.b
            public boolean c() {
                return false;
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        enum d extends b {
            d(String $enum$name, int $enum$ordinal, final c javaType, final int wireType) {
                super($enum$name, $enum$ordinal, javaType, wireType, null);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.w4.b
            public boolean c() {
                return false;
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            DOUBLE = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            FLOAT = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            INT64 = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            UINT64 = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            INT32 = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            FIXED64 = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            FIXED32 = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            BOOL = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2, null);
            STRING = aVar;
            c cVar3 = c.MESSAGE;
            C0928b c0928b = new C0928b("GROUP", 9, cVar3, 3, null);
            GROUP = c0928b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2, null);
            MESSAGE = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2, null);
            BYTES = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            UINT32 = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            ENUM = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            SFIXED32 = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            SFIXED64 = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            SINT32 = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            SINT64 = bVar14;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0928b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        /* synthetic */ b(String str, int i10, c cVar, int i11, a aVar) {
            this(str, i10, cVar, i11);
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public c a() {
            return this.javaType;
        }

        public int b() {
            return this.wireType;
        }

        public boolean c() {
            return !(this instanceof a);
        }

        private b(String $enum$name, int $enum$ordinal, final c javaType, final int wireType) {
            this.javaType = javaType;
            this.wireType = wireType;
        }
    }

    /* JADX INFO: compiled from: WireFormat.java */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(u.f87125f),
        ENUM(null),
        MESSAGE(null);

        private final Object defaultDefault;

        c(final Object defaultDefault) {
            this.defaultDefault = defaultDefault;
        }

        Object a() {
            return this.defaultDefault;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: WireFormat.java */
    static abstract class d {
        private static final /* synthetic */ d[] $VALUES;
        public static final d LAZY;
        public static final d LOOSE;
        public static final d STRICT;

        /* JADX INFO: compiled from: WireFormat.java */
        enum a extends d {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.w4.d
            Object a(z input) throws IOException {
                return input.X();
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        enum b extends d {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.w4.d
            Object a(z input) throws IOException {
                return input.Y();
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        enum c extends d {
            c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.w4.d
            Object a(z input) throws IOException {
                return input.y();
            }
        }

        static {
            a aVar = new a("LOOSE", 0);
            LOOSE = aVar;
            b bVar = new b("STRICT", 1);
            STRICT = bVar;
            c cVar = new c("LAZY", 2);
            LAZY = cVar;
            $VALUES = new d[]{aVar, bVar, cVar};
        }

        private d(String $enum$name, int $enum$ordinal) {
        }

        public static d valueOf(String name) {
            return (d) Enum.valueOf(d.class, name);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        abstract Object a(z input) throws IOException;

        d(String str, int i10, a aVar) {
        }
    }

    private w4() {
    }

    public static int a(final int tag) {
        return tag >>> 3;
    }

    public static int b(final int tag) {
        return tag & 7;
    }

    static int c(final int fieldNumber, final int wireType) {
        return (fieldNumber << 3) | wireType;
    }

    static Object d(z input, b type, d utf8Validation) throws IOException {
        switch (a.f87190a[type.ordinal()]) {
            case 1:
                return Double.valueOf(input.z());
            case 2:
                return Float.valueOf(input.D());
            case 3:
                return Long.valueOf(input.H());
            case 4:
                return Long.valueOf(input.b0());
            case 5:
                return Integer.valueOf(input.G());
            case 6:
                return Long.valueOf(input.C());
            case 7:
                return Integer.valueOf(input.B());
            case 8:
                return Boolean.valueOf(input.v());
            case 9:
                return input.y();
            case 10:
                return Integer.valueOf(input.a0());
            case 11:
                return Integer.valueOf(input.T());
            case 12:
                return Long.valueOf(input.U());
            case 13:
                return Integer.valueOf(input.V());
            case 14:
                return Long.valueOf(input.W());
            case 15:
                return utf8Validation.a(input);
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}