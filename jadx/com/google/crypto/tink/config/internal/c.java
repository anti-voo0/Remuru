package com.google.crypto.tink.config.internal;

import com.google.crypto.tink.internal.s0;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: compiled from: TinkFipsUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f85575a = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f85576b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TinkFipsUtil.java */
    public static abstract class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b ALGORITHM_NOT_FIPS;
        public static final b ALGORITHM_REQUIRES_BORINGCRYPTO;

        /* JADX INFO: compiled from: TinkFipsUtil.java */
        enum a extends b {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.crypto.tink.config.internal.c.b
            public boolean a() {
                return !c.e();
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.c$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TinkFipsUtil.java */
        enum C0905b extends b {
            C0905b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.crypto.tink.config.internal.c.b
            public boolean a() {
                return !c.e() || c.b();
            }
        }

        static {
            a aVar = new a("ALGORITHM_NOT_FIPS", 0);
            ALGORITHM_NOT_FIPS = aVar;
            C0905b c0905b = new C0905b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            ALGORITHM_REQUIRES_BORINGCRYPTO = c0905b;
            $VALUES = new b[]{aVar, c0905b};
        }

        private b(String $enum$name, int $enum$ordinal) {
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public abstract boolean a();

        b(String str, int i10, a aVar) {
        }
    }

    private c() {
    }

    static Boolean a() {
        try {
            return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            f85575a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }

    public static boolean b() {
        return a().booleanValue();
    }

    public static void c() throws GeneralSecurityException {
        if (!a().booleanValue()) {
            throw new GeneralSecurityException("Conscrypt is not available or does not support checking for FIPS build.");
        }
        s0.g();
        f85576b.set(true);
    }

    public static void d() {
        f85576b.set(false);
    }

    public static boolean e() {
        return f85576b.get();
    }
}