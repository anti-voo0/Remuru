package com.google.common.hash;

import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: LittleEndianByteArray.java */
/* JADX INFO: loaded from: classes4.dex */
@k
final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f84142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ boolean f84143b = false;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LittleEndianByteArray.java */
    private static abstract class b implements c {
        private static final /* synthetic */ b[] $VALUES;
        public static final b INSTANCE;

        /* JADX INFO: compiled from: LittleEndianByteArray.java */
        enum a extends b {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.hash.y.c
            public long a(byte[] source, int offset) {
                return com.google.common.primitives.n.k(source[offset + 7], source[offset + 6], source[offset + 5], source[offset + 4], source[offset + 3], source[offset + 2], source[offset + 1], source[offset]);
            }

            @Override // com.google.common.hash.y.c
            public void b(byte[] sink, int offset, long value) {
                long j10 = 255;
                for (int i10 = 0; i10 < 8; i10++) {
                    sink[offset + i10] = (byte) ((value & j10) >> (i10 * 8));
                    j10 <<= 8;
                }
            }
        }

        static {
            a aVar = new a("INSTANCE", 0);
            INSTANCE = aVar;
            $VALUES = new b[]{aVar};
        }

        private b(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ b[] c() {
            return new b[]{INSTANCE};
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        b(String str, int i10, a aVar) {
        }
    }

    /* JADX INFO: compiled from: LittleEndianByteArray.java */
    private interface c {
        long a(byte[] array, int offset);

        void b(byte[] array, int offset, long value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LittleEndianByteArray.java */
    static abstract class d implements c {
        private static final int BYTE_ARRAY_BASE_OFFSET;
        private static final Unsafe theUnsafe;
        public static final d UNSAFE_LITTLE_ENDIAN = new a("UNSAFE_LITTLE_ENDIAN", 0);
        public static final d UNSAFE_BIG_ENDIAN = new b("UNSAFE_BIG_ENDIAN", 1);
        private static final /* synthetic */ d[] $VALUES = d();

        /* JADX INFO: compiled from: LittleEndianByteArray.java */
        enum a extends d {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.hash.y.c
            public long a(byte[] array, int offset) {
                return d.theUnsafe.getLong(array, ((long) offset) + ((long) d.BYTE_ARRAY_BASE_OFFSET));
            }

            @Override // com.google.common.hash.y.c
            public void b(byte[] array, int offset, long value) {
                d.theUnsafe.putLong(array, ((long) offset) + ((long) d.BYTE_ARRAY_BASE_OFFSET), value);
            }
        }

        /* JADX INFO: compiled from: LittleEndianByteArray.java */
        enum b extends d {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.hash.y.c
            public long a(byte[] array, int offset) {
                return Long.reverseBytes(d.theUnsafe.getLong(array, ((long) offset) + ((long) d.BYTE_ARRAY_BASE_OFFSET)));
            }

            @Override // com.google.common.hash.y.c
            public void b(byte[] array, int offset, long value) {
                d.theUnsafe.putLong(array, ((long) offset) + ((long) d.BYTE_ARRAY_BASE_OFFSET), Long.reverseBytes(value));
            }
        }

        static {
            Unsafe unsafeG = g();
            theUnsafe = unsafeG;
            BYTE_ARRAY_BASE_OFFSET = unsafeG.arrayBaseOffset(byte[].class);
            if (unsafeG.arrayIndexScale(byte[].class) != 1) {
                throw new AssertionError();
            }
        }

        private d(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ d[] d() {
            return new d[]{UNSAFE_LITTLE_ENDIAN, UNSAFE_BIG_ENDIAN};
        }

        private static Unsafe g() {
            try {
                try {
                    return Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                return (Unsafe) AccessController.doPrivileged(new z());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Unsafe h() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }

        public static d valueOf(String name) {
            return (d) Enum.valueOf(d.class, name);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        d(String str, int i10, a aVar) {
        }
    }

    static {
        c cVar = b.INSTANCE;
        try {
            if ("amd64".equals(System.getProperty("os.arch"))) {
                cVar = ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) ? d.UNSAFE_LITTLE_ENDIAN : d.UNSAFE_BIG_ENDIAN;
            }
        } catch (Throwable unused) {
        }
        f84142a = cVar;
    }

    private y() {
    }

    static int a(byte[] source, int offset) {
        return ((source[offset + 3] & 255) << 24) | (source[offset] & 255) | ((source[offset + 1] & 255) << 8) | ((source[offset + 2] & 255) << 16);
    }

    static long b(byte[] input, int offset) {
        return f84142a.a(input, offset);
    }

    static long c(byte[] input, int offset, int length) {
        int iMin = Math.min(length, 8);
        long j10 = 0;
        for (int i10 = 0; i10 < iMin; i10++) {
            j10 |= (((long) input[offset + i10]) & 255) << (i10 * 8);
        }
        return j10;
    }

    static void d(byte[] sink, int offset, long value) {
        f84142a.b(sink, offset, value);
    }

    static boolean e() {
        return f84142a instanceof d;
    }
}