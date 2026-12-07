package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.o2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: JwtRsaSsaPkcs1PublicKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class z4 extends com.google.crypto.tink.shaded.protobuf.k1<z4, b> implements a5 {
    public static final int ALGORITHM_FIELD_NUMBER = 2;
    public static final int CUSTOM_KID_FIELD_NUMBER = 5;
    private static final z4 DEFAULT_INSTANCE;
    public static final int E_FIELD_NUMBER = 4;
    public static final int N_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.f3<z4> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int algorithm_;
    private int bitField0_;
    private c customKid_;
    private com.google.crypto.tink.shaded.protobuf.u e_;
    private com.google.crypto.tink.shaded.protobuf.u n_;
    private int version_;

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1PublicKey.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86686a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86686a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86686a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86686a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86686a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86686a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86686a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86686a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1PublicKey.java */
    public static final class b extends k1.b<z4, b> implements a5 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(com.google.crypto.tink.shaded.protobuf.u value) {
            g9();
            ((z4) this.f86865b).Ba(value);
            return this;
        }

        public b B9(com.google.crypto.tink.shaded.protobuf.u value) {
            g9();
            ((z4) this.f86865b).Ca(value);
            return this;
        }

        public b C9(int value) {
            g9();
            z4.Y9((z4) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a E0(InputStream input) throws IOException {
            E0(input);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public o2.a F4(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            I4(data, 0, data.length, extensionRegistry);
            return this;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.a$a, com.google.crypto.tink.shaded.protobuf.o2$a] */
        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a F5(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return F5(input);
        }

        @Override // com.google.crypto.tink.proto.a5
        public com.google.crypto.tink.shaded.protobuf.u H() {
            return ((z4) this.f86865b).H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a I4(byte[] input, int offset, int length, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            I4(input, offset, length, extensionRegistry);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 J1() {
            return J1();
        }

        @Override // com.google.crypto.tink.proto.a5
        public c K() {
            return ((z4) this.f86865b).K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: N8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a mo4clone() {
            return clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        protected a.AbstractC0915a P8(com.google.crypto.tink.shaded.protobuf.a message) {
            l9((com.google.crypto.tink.shaded.protobuf.k1) message);
            return this;
        }

        @Override // com.google.crypto.tink.proto.a5
        public boolean Q() {
            return ((z4) this.f86865b).Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: T8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            r7(input, extensionRegistry);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.p2
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
            return U0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public o2.a W0(byte[] data) throws InvalidProtocolBufferException {
            return k2(data, 0, data.length);
        }

        @Override // com.google.crypto.tink.proto.a5
        public com.google.crypto.tink.shaded.protobuf.u Y() {
            return ((z4) this.f86865b).Y();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: Y8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
            return k2(input, offset, length);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.a$a, com.google.crypto.tink.shaded.protobuf.o2$a] */
        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a Z7(com.google.crypto.tink.shaded.protobuf.o2 other) {
            return Z7(other);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: Z8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a I4(byte[] input, int offset, int length, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            I4(input, offset, length, extensionRegistry);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 build() {
            return build();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a clear() {
            e9();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ o2.a mo4clone() {
            return clone();
        }

        @Override // com.google.crypto.tink.proto.a5
        public u4 getAlgorithm() {
            return ((z4) this.f86865b).getAlgorithm();
        }

        @Override // com.google.crypto.tink.proto.a5
        public int getVersion() {
            return ((z4) this.f86865b).getVersion();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
            return k2(input, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a q3(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            q3(data);
            return this;
        }

        public b q9() {
            g9();
            z4.P9((z4) this.f86865b);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            r7(input, extensionRegistry);
            return this;
        }

        public b r9() {
            g9();
            ((z4) this.f86865b).da();
            return this;
        }

        public b s9() {
            g9();
            ((z4) this.f86865b).ea();
            return this;
        }

        public b t9() {
            g9();
            ((z4) this.f86865b).fa();
            return this;
        }

        @Override // com.google.crypto.tink.proto.a5
        public int u() {
            return ((z4) this.f86865b).u();
        }

        public b u9() {
            g9();
            z4.Z9((z4) this.f86865b);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a v5(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            v5(data, extensionRegistry);
            return this;
        }

        public b v9(c value) {
            g9();
            ((z4) this.f86865b).ia(value);
            return this;
        }

        public b w9(u4 value) {
            g9();
            ((z4) this.f86865b).ya(value);
            return this;
        }

        public b x9(int value) {
            g9();
            z4.aa((z4) this.f86865b, value);
            return this;
        }

        public b y9(c.a builderForValue) {
            g9();
            ((z4) this.f86865b).Aa(builderForValue.build());
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a z8(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            z8(input, extensionRegistry);
            return this;
        }

        public b z9(c value) {
            g9();
            ((z4) this.f86865b).Aa(value);
            return this;
        }

        private b() {
            super(z4.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ Object mo4clone() throws CloneNotSupportedException {
            return clone();
        }
    }

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1PublicKey.java */
    public static final class c extends com.google.crypto.tink.shaded.protobuf.k1<c, a> implements d {
        private static final c DEFAULT_INSTANCE;
        private static volatile com.google.crypto.tink.shaded.protobuf.f3<c> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 1;
        private String value_ = "";

        /* JADX INFO: compiled from: JwtRsaSsaPkcs1PublicKey.java */
        public static final class a extends k1.b<c, a> implements d {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a E0(InputStream input) throws IOException {
                E0(input);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public o2.a F4(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                I4(data, 0, data.length, extensionRegistry);
                return this;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.a$a, com.google.crypto.tink.shaded.protobuf.o2$a] */
            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a F5(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return F5(input);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a I4(byte[] input, int offset, int length, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                I4(input, offset, length, extensionRegistry);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 J1() {
                return J1();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
            /* JADX INFO: renamed from: N8 */
            public /* bridge */ /* synthetic */ a.AbstractC0915a mo4clone() {
                return clone();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
            protected a.AbstractC0915a P8(com.google.crypto.tink.shaded.protobuf.a message) {
                l9((com.google.crypto.tink.shaded.protobuf.k1) message);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
            /* JADX INFO: renamed from: T8 */
            public /* bridge */ /* synthetic */ a.AbstractC0915a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                r7(input, extensionRegistry);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.p2
            public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
                return U0();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public o2.a W0(byte[] data) throws InvalidProtocolBufferException {
                return k2(data, 0, data.length);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
            /* JADX INFO: renamed from: Y8 */
            public /* bridge */ /* synthetic */ a.AbstractC0915a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
                return k2(input, offset, length);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.a$a, com.google.crypto.tink.shaded.protobuf.o2$a] */
            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a Z7(com.google.crypto.tink.shaded.protobuf.o2 other) {
                return Z7(other);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
            /* JADX INFO: renamed from: Z8 */
            public /* bridge */ /* synthetic */ a.AbstractC0915a I4(byte[] input, int offset, int length, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                I4(input, offset, length, extensionRegistry);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 build() {
                return build();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a clear() {
                e9();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ o2.a mo4clone() {
                return clone();
            }

            @Override // com.google.crypto.tink.proto.z4.d
            public String getValue() {
                return ((c) this.f86865b).getValue();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
                return k2(input, offset, length);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a q3(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                q3(data);
                return this;
            }

            public a q9() {
                g9();
                ((c) this.f86865b).T9();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                r7(input, extensionRegistry);
                return this;
            }

            public a r9(String value) {
                g9();
                ((c) this.f86865b).ka(value);
                return this;
            }

            public a s9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((c) this.f86865b).la(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a v5(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                v5(data, extensionRegistry);
                return this;
            }

            @Override // com.google.crypto.tink.proto.z4.d
            public com.google.crypto.tink.shaded.protobuf.u x() {
                return ((c) this.f86865b).x();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a z8(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                z8(input, extensionRegistry);
                return this;
            }

            private a() {
                super(c.DEFAULT_INSTANCE);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ Object mo4clone() throws CloneNotSupportedException {
                return clone();
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            com.google.crypto.tink.shaded.protobuf.k1.M9(c.class, cVar);
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void T9() {
            this.value_ = DEFAULT_INSTANCE.value_;
        }

        public static c U9() {
            return DEFAULT_INSTANCE;
        }

        public static a V9() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a W9(c prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static c X9(InputStream input) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.u9(DEFAULT_INSTANCE, input);
        }

        public static c Y9(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c Z9(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.w9(DEFAULT_INSTANCE, data);
        }

        public static c aa(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static c ba(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.y9(DEFAULT_INSTANCE, input);
        }

        public static c ca(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c da(InputStream input) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.A9(DEFAULT_INSTANCE, input);
        }

        public static c ea(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c fa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.C9(DEFAULT_INSTANCE, data);
        }

        public static c ga(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static c ha(byte[] data) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.E9(DEFAULT_INSTANCE, data);
        }

        public static c ia(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.f3<c> ja() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ka(String value) {
            value.getClass();
            this.value_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void la(com.google.crypto.tink.shaded.protobuf.u value) {
            com.google.crypto.tink.shaded.protobuf.a.F(value);
            this.value_ = value.B0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
        public /* bridge */ /* synthetic */ o2.a N1() {
            return N1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            com.google.crypto.tink.shaded.protobuf.f3 cVar;
            a aVar = null;
            switch (a.f86686a[method.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.crypto.tink.shaded.protobuf.k1.q9(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    com.google.crypto.tink.shaded.protobuf.f3<c> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (c.class) {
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

        @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.p2
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
            return U0();
        }

        @Override // com.google.crypto.tink.proto.z4.d
        public String getValue() {
            return this.value_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
        public /* bridge */ /* synthetic */ o2.a u1() {
            return u1();
        }

        @Override // com.google.crypto.tink.proto.z4.d
        public com.google.crypto.tink.shaded.protobuf.u x() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.value_);
        }
    }

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1PublicKey.java */
    public interface d extends com.google.crypto.tink.shaded.protobuf.p2 {
        String getValue();

        com.google.crypto.tink.shaded.protobuf.u x();
    }

    static {
        z4 z4Var = new z4();
        DEFAULT_INSTANCE = z4Var;
        com.google.crypto.tink.shaded.protobuf.k1.M9(z4.class, z4Var);
    }

    private z4() {
        com.google.crypto.tink.shaded.protobuf.u uVar = com.google.crypto.tink.shaded.protobuf.u.f87125f;
        this.n_ = uVar;
        this.e_ = uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Aa(c value) {
        value.getClass();
        this.customKid_ = value;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ba(com.google.crypto.tink.shaded.protobuf.u value) {
        value.getClass();
        this.e_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ca(com.google.crypto.tink.shaded.protobuf.u value) {
        value.getClass();
        this.n_ = value;
    }

    private void Da(int value) {
        this.version_ = value;
    }

    static void P9(z4 z4Var) {
        z4Var.algorithm_ = 0;
    }

    static void Y9(z4 z4Var, int i10) {
        z4Var.version_ = i10;
    }

    static void Z9(z4 z4Var) {
        z4Var.version_ = 0;
    }

    static void aa(z4 z4Var, int i10) {
        z4Var.algorithm_ = i10;
    }

    private void ca() {
        this.algorithm_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void da() {
        this.customKid_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ea() {
        this.e_ = DEFAULT_INSTANCE.e_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fa() {
        this.n_ = DEFAULT_INSTANCE.n_;
    }

    private void ga() {
        this.version_ = 0;
    }

    public static z4 ha() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ia(c value) {
        value.getClass();
        c cVar = this.customKid_;
        if (cVar == null || cVar == c.U9()) {
            this.customKid_ = value;
        } else {
            c.a aVarW9 = c.W9(this.customKid_);
            aVarW9.l9(value);
            this.customKid_ = aVarW9.J1();
        }
        this.bitField0_ |= 1;
    }

    public static b ja() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b ka(z4 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static z4 la(InputStream input) throws IOException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.u9(DEFAULT_INSTANCE, input);
    }

    public static z4 ma(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static z4 na(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.w9(DEFAULT_INSTANCE, data);
    }

    public static z4 oa(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static z4 pa(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.y9(DEFAULT_INSTANCE, input);
    }

    public static z4 qa(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static z4 ra(InputStream input) throws IOException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.A9(DEFAULT_INSTANCE, input);
    }

    public static z4 sa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static z4 ta(ByteBuffer data) throws InvalidProtocolBufferException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.C9(DEFAULT_INSTANCE, data);
    }

    public static z4 ua(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static z4 va(byte[] data) throws InvalidProtocolBufferException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.E9(DEFAULT_INSTANCE, data);
    }

    public static z4 wa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (z4) com.google.crypto.tink.shaded.protobuf.k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.f3<z4> xa() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ya(u4 value) {
        this.algorithm_ = value.getNumber();
    }

    private void za(int value) {
        this.algorithm_ = value;
    }

    @Override // com.google.crypto.tink.proto.a5
    public com.google.crypto.tink.shaded.protobuf.u H() {
        return this.e_;
    }

    @Override // com.google.crypto.tink.proto.a5
    public c K() {
        c cVar = this.customKid_;
        return cVar == null ? c.U9() : cVar;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a N1() {
        return N1();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        com.google.crypto.tink.shaded.protobuf.f3 cVar;
        a aVar = null;
        switch (a.f86686a[method.ordinal()]) {
            case 1:
                return new z4();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.k1.q9(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u000b\u0002\f\u0003\n\u0004\n\u0005ဉ\u0000", new Object[]{"bitField0_", "version_", "algorithm_", "n_", "e_", "customKid_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.f3<z4> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (z4.class) {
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

    @Override // com.google.crypto.tink.proto.a5
    public boolean Q() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.p2
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
        return U0();
    }

    @Override // com.google.crypto.tink.proto.a5
    public com.google.crypto.tink.shaded.protobuf.u Y() {
        return this.n_;
    }

    @Override // com.google.crypto.tink.proto.a5
    public u4 getAlgorithm() {
        u4 u4VarA = u4.a(this.algorithm_);
        return u4VarA == null ? u4.UNRECOGNIZED : u4VarA;
    }

    @Override // com.google.crypto.tink.proto.a5
    public int getVersion() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.proto.a5
    public int u() {
        return this.algorithm_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a u1() {
        return u1();
    }
}