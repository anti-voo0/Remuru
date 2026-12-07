package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.d0;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.w4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: JavaFeaturesProto.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f87158a = 1001;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k1.h<d0.o, b> f87159b = k1.t9(d0.o.wa(), b.W9(), b.W9(), null, 1001, w4.b.MESSAGE, b.class);

    /* JADX INFO: compiled from: JavaFeaturesProto.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87160a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f87160a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87160a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87160a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87160a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87160a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87160a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87160a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: JavaFeaturesProto.java */
    public static final class b extends k1<b, a> implements c {
        private static final b DEFAULT_INSTANCE;
        public static final int LEGACY_CLOSED_ENUM_FIELD_NUMBER = 1;
        private static volatile f3<b> PARSER = null;
        public static final int UTF8_VALIDATION_FIELD_NUMBER = 2;
        private int bitField0_;
        private boolean legacyClosedEnum_;
        private int utf8Validation_;

        /* JADX INFO: compiled from: JavaFeaturesProto.java */
        public static final class a extends k1.b<b, a> implements c {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.u1.c
            public boolean W5() {
                return ((b) this.f86865b).W5();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.u1.c
            public EnumC0926b Y0() {
                return ((b) this.f86865b).Y0();
            }

            public a q9() {
                g9();
                ((b) this.f86865b).U9();
                return this;
            }

            public a r9() {
                g9();
                ((b) this.f86865b).V9();
                return this;
            }

            public a s9(boolean value) {
                g9();
                ((b) this.f86865b).ma(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.u1.c
            public boolean t8() {
                return ((b) this.f86865b).t8();
            }

            public a t9(EnumC0926b value) {
                g9();
                ((b) this.f86865b).na(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.u1.c
            public boolean x1() {
                return ((b) this.f86865b).x1();
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JavaFeaturesProto.java */
        public enum EnumC0926b implements r1.c {
            UTF8_VALIDATION_UNKNOWN(0),
            DEFAULT(1),
            VERIFY(2);

            public static final int DEFAULT_VALUE = 1;
            public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
            public static final int VERIFY_VALUE = 2;
            private static final r1.d<EnumC0926b> internalValueMap = new a();
            private final int value;

            /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u1$b$b$a */
            /* JADX INFO: compiled from: JavaFeaturesProto.java */
            class a implements r1.d<EnumC0926b> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public EnumC0926b a(int number) {
                    return EnumC0926b.a(number);
                }
            }

            /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u1$b$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: JavaFeaturesProto.java */
            private static final class C0927b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f87161a = new C0927b();

                private C0927b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return EnumC0926b.a(number) != null;
                }
            }

            EnumC0926b(int value) {
                this.value = value;
            }

            public static EnumC0926b a(int value) {
                if (value == 0) {
                    return UTF8_VALIDATION_UNKNOWN;
                }
                if (value == 1) {
                    return DEFAULT;
                }
                if (value != 2) {
                    return null;
                }
                return VERIFY;
            }

            public static r1.d<EnumC0926b> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return C0927b.f87161a;
            }

            @Deprecated
            public static EnumC0926b d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            k1.M9(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void U9() {
            this.bitField0_ &= -2;
            this.legacyClosedEnum_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void V9() {
            this.bitField0_ &= -3;
            this.utf8Validation_ = 0;
        }

        public static b W9() {
            return DEFAULT_INSTANCE;
        }

        public static a X9() {
            return (a) DEFAULT_INSTANCE.K8();
        }

        public static a Y9(b prototype) {
            return (a) DEFAULT_INSTANCE.L8(prototype);
        }

        public static b Z9(InputStream input) throws IOException {
            return (b) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static b aa(InputStream input, u0 extensionRegistry) throws IOException {
            return (b) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static b ba(u data) throws InvalidProtocolBufferException {
            return (b) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static b ca(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (b) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static b da(z input) throws IOException {
            return (b) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static b ea(z input, u0 extensionRegistry) throws IOException {
            return (b) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static b fa(InputStream input) throws IOException {
            return (b) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static b ga(InputStream input, u0 extensionRegistry) throws IOException {
            return (b) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static b ha(ByteBuffer data) throws InvalidProtocolBufferException {
            return (b) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static b ia(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (b) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static b ja(byte[] data) throws InvalidProtocolBufferException {
            return (b) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static b ka(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (b) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<b> la() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ma(boolean value) {
            this.bitField0_ |= 1;
            this.legacyClosedEnum_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void na(EnumC0926b value) {
            this.utf8Validation_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f87160a[method.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001", new Object[]{"bitField0_", "legacyClosedEnum_", "utf8Validation_", EnumC0926b.C0927b.f87161a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<b> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (b.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new k1.c(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return cVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u1.c
        public boolean W5() {
            return this.legacyClosedEnum_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u1.c
        public EnumC0926b Y0() {
            EnumC0926b enumC0926bA = EnumC0926b.a(this.utf8Validation_);
            return enumC0926bA == null ? EnumC0926b.UTF8_VALIDATION_UNKNOWN : enumC0926bA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u1.c
        public boolean t8() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u1.c
        public boolean x1() {
            return (this.bitField0_ & 2) != 0;
        }
    }

    /* JADX INFO: compiled from: JavaFeaturesProto.java */
    public interface c extends p2 {
        boolean W5();

        b.EnumC0926b Y0();

        boolean t8();

        boolean x1();
    }

    private u1() {
    }

    public static void a(u0 registry) {
        registry.b(f87159b);
    }
}