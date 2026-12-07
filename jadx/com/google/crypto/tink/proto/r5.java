package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.o2;
import com.google.crypto.tink.shaded.protobuf.r1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: KeysetInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r5 extends com.google.crypto.tink.shaded.protobuf.k1<r5, b> implements s5 {
    private static final r5 DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.f3<r5> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private r1.l<c> keyInfo_ = com.google.crypto.tink.shaded.protobuf.k1.U8();
    private int primaryKeyId_;

    /* JADX INFO: compiled from: KeysetInfo.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86654a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86654a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86654a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86654a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86654a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86654a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86654a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86654a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: KeysetInfo.java */
    public static final class b extends k1.b<r5, b> implements s5 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(int value) {
            g9();
            r5.Q9((r5) this.f86865b, value);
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

        @Override // com.google.crypto.tink.proto.s5
        public List<c> H7() {
            return Collections.unmodifiableList(((r5) this.f86865b).H7());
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

        @Override // com.google.crypto.tink.proto.s5
        public int P3() {
            return ((r5) this.f86865b).P3();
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

        @Override // com.google.crypto.tink.proto.s5
        public int h2() {
            return ((r5) this.f86865b).h2();
        }

        @Override // com.google.crypto.tink.proto.s5
        public c h7(int index) {
            return ((r5) this.f86865b).h7(index);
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

        public b q9(Iterable<? extends c> values) {
            g9();
            ((r5) this.f86865b).Y9(values);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            r7(input, extensionRegistry);
            return this;
        }

        public b r9(int index, c.a builderForValue) {
            g9();
            ((r5) this.f86865b).Z9(index, builderForValue.build());
            return this;
        }

        public b s9(int index, c value) {
            g9();
            ((r5) this.f86865b).Z9(index, value);
            return this;
        }

        public b t9(c.a builderForValue) {
            g9();
            ((r5) this.f86865b).aa(builderForValue.build());
            return this;
        }

        public b u9(c value) {
            g9();
            ((r5) this.f86865b).aa(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a v5(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            v5(data, extensionRegistry);
            return this;
        }

        public b v9() {
            g9();
            ((r5) this.f86865b).ba();
            return this;
        }

        public b w9() {
            g9();
            r5.R9((r5) this.f86865b);
            return this;
        }

        public b x9(int index) {
            g9();
            ((r5) this.f86865b).wa(index);
            return this;
        }

        public b y9(int index, c.a builderForValue) {
            g9();
            ((r5) this.f86865b).xa(index, builderForValue.build());
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a z8(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            z8(input, extensionRegistry);
            return this;
        }

        public b z9(int index, c value) {
            g9();
            ((r5) this.f86865b).xa(index, value);
            return this;
        }

        private b() {
            super(r5.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ Object mo4clone() throws CloneNotSupportedException {
            return clone();
        }
    }

    /* JADX INFO: compiled from: KeysetInfo.java */
    public static final class c extends com.google.crypto.tink.shaded.protobuf.k1<c, a> implements d {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile com.google.crypto.tink.shaded.protobuf.f3<c> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int TYPE_URL_FIELD_NUMBER = 1;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;
        private String typeUrl_ = "";

        /* JADX INFO: compiled from: KeysetInfo.java */
        public static final class a extends k1.b<c, a> implements d {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((c) this.f86865b).Ba(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a E0(InputStream input) throws IOException {
                E0(input);
                return this;
            }

            @Override // com.google.crypto.tink.proto.r5.d
            public int E1() {
                return ((c) this.f86865b).E1();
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

            @Override // com.google.crypto.tink.proto.r5.d
            public int O1() {
                return ((c) this.f86865b).O1();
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

            @Override // com.google.crypto.tink.proto.r5.d
            public e6 e0() {
                return ((c) this.f86865b).e0();
            }

            @Override // com.google.crypto.tink.proto.r5.d
            public l5 getStatus() {
                return ((c) this.f86865b).getStatus();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
                return k2(input, offset, length);
            }

            @Override // com.google.crypto.tink.proto.r5.d
            public com.google.crypto.tink.shaded.protobuf.u q() {
                return ((c) this.f86865b).q();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a q3(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                q3(data);
                return this;
            }

            public a q9() {
                g9();
                c.Z9((c) this.f86865b);
                return this;
            }

            @Override // com.google.crypto.tink.proto.r5.d
            public String r() {
                return ((c) this.f86865b).r();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                r7(input, extensionRegistry);
                return this;
            }

            public a r9() {
                g9();
                c.S9((c) this.f86865b);
                return this;
            }

            public a s9() {
                g9();
                c.X9((c) this.f86865b);
                return this;
            }

            public a t9() {
                g9();
                ((c) this.f86865b).ea();
                return this;
            }

            @Override // com.google.crypto.tink.proto.r5.d
            public int u0() {
                return ((c) this.f86865b).u0();
            }

            public a u9(int value) {
                g9();
                c.Y9((c) this.f86865b, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a v5(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                v5(data, extensionRegistry);
                return this;
            }

            public a v9(e6 value) {
                g9();
                ((c) this.f86865b).wa(value);
                return this;
            }

            public a w9(int value) {
                g9();
                c.aa((c) this.f86865b, value);
                return this;
            }

            public a x9(l5 value) {
                g9();
                ((c) this.f86865b).ya(value);
                return this;
            }

            public a y9(int value) {
                g9();
                c.V9((c) this.f86865b, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
            public /* bridge */ /* synthetic */ o2.a z8(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                z8(input, extensionRegistry);
                return this;
            }

            public a z9(String value) {
                g9();
                ((c) this.f86865b).Aa(value);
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
        public void Aa(String value) {
            value.getClass();
            this.typeUrl_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ba(com.google.crypto.tink.shaded.protobuf.u value) {
            com.google.crypto.tink.shaded.protobuf.a.F(value);
            this.typeUrl_ = value.B0();
        }

        static void S9(c cVar) {
            cVar.outputPrefixType_ = 0;
        }

        static void V9(c cVar, int i10) {
            cVar.status_ = i10;
        }

        static void X9(c cVar) {
            cVar.status_ = 0;
        }

        static void Y9(c cVar, int i10) {
            cVar.keyId_ = i10;
        }

        static void Z9(c cVar) {
            cVar.keyId_ = 0;
        }

        static void aa(c cVar, int i10) {
            cVar.outputPrefixType_ = i10;
        }

        private void ba() {
            this.keyId_ = 0;
        }

        private void ca() {
            this.outputPrefixType_ = 0;
        }

        private void da() {
            this.status_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ea() {
            this.typeUrl_ = DEFAULT_INSTANCE.typeUrl_;
        }

        public static c fa() {
            return DEFAULT_INSTANCE;
        }

        public static a ga() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a ha(c prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static c ia(InputStream input) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.u9(DEFAULT_INSTANCE, input);
        }

        public static c ja(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c ka(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.w9(DEFAULT_INSTANCE, data);
        }

        public static c la(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static c ma(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.y9(DEFAULT_INSTANCE, input);
        }

        public static c na(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c oa(InputStream input) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.A9(DEFAULT_INSTANCE, input);
        }

        public static c pa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c qa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.C9(DEFAULT_INSTANCE, data);
        }

        public static c ra(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static c sa(byte[] data) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.E9(DEFAULT_INSTANCE, data);
        }

        public static c ta(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (c) com.google.crypto.tink.shaded.protobuf.k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.f3<c> ua() {
            return DEFAULT_INSTANCE.p2();
        }

        private void va(int value) {
            this.keyId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wa(e6 value) {
            this.outputPrefixType_ = value.getNumber();
        }

        private void xa(int value) {
            this.outputPrefixType_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ya(l5 value) {
            this.status_ = value.getNumber();
        }

        private void za(int value) {
            this.status_ = value;
        }

        @Override // com.google.crypto.tink.proto.r5.d
        public int E1() {
            return this.keyId_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
        public /* bridge */ /* synthetic */ o2.a N1() {
            return N1();
        }

        @Override // com.google.crypto.tink.proto.r5.d
        public int O1() {
            return this.status_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            com.google.crypto.tink.shaded.protobuf.f3 cVar;
            a aVar = null;
            switch (a.f86654a[method.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.crypto.tink.shaded.protobuf.k1.q9(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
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

        @Override // com.google.crypto.tink.proto.r5.d
        public e6 e0() {
            e6 e6VarA = e6.a(this.outputPrefixType_);
            return e6VarA == null ? e6.UNRECOGNIZED : e6VarA;
        }

        @Override // com.google.crypto.tink.proto.r5.d
        public l5 getStatus() {
            l5 l5VarA = l5.a(this.status_);
            return l5VarA == null ? l5.UNRECOGNIZED : l5VarA;
        }

        @Override // com.google.crypto.tink.proto.r5.d
        public com.google.crypto.tink.shaded.protobuf.u q() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.typeUrl_);
        }

        @Override // com.google.crypto.tink.proto.r5.d
        public String r() {
            return this.typeUrl_;
        }

        @Override // com.google.crypto.tink.proto.r5.d
        public int u0() {
            return this.outputPrefixType_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
        public /* bridge */ /* synthetic */ o2.a u1() {
            return u1();
        }
    }

    /* JADX INFO: compiled from: KeysetInfo.java */
    public interface d extends com.google.crypto.tink.shaded.protobuf.p2 {
        int E1();

        int O1();

        e6 e0();

        l5 getStatus();

        com.google.crypto.tink.shaded.protobuf.u q();

        String r();

        int u0();
    }

    static {
        r5 r5Var = new r5();
        DEFAULT_INSTANCE = r5Var;
        com.google.crypto.tink.shaded.protobuf.k1.M9(r5.class, r5Var);
    }

    private r5() {
    }

    static void Q9(r5 r5Var, int i10) {
        r5Var.primaryKeyId_ = i10;
    }

    static void R9(r5 r5Var) {
        r5Var.primaryKeyId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y9(Iterable<? extends c> values) {
        da();
        com.google.crypto.tink.shaded.protobuf.a.z(values, this.keyInfo_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z9(int index, c value) {
        value.getClass();
        da();
        this.keyInfo_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aa(c value) {
        value.getClass();
        da();
        this.keyInfo_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ba() {
        this.keyInfo_ = com.google.crypto.tink.shaded.protobuf.k1.U8();
    }

    private void ca() {
        this.primaryKeyId_ = 0;
    }

    private void da() {
        r1.l<c> lVar = this.keyInfo_;
        if (lVar.b0()) {
            return;
        }
        this.keyInfo_ = com.google.crypto.tink.shaded.protobuf.k1.o9(lVar);
    }

    public static r5 ea() {
        return DEFAULT_INSTANCE;
    }

    public static b ha() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b ia(r5 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static r5 ja(InputStream input) throws IOException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.u9(DEFAULT_INSTANCE, input);
    }

    public static r5 ka(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static r5 la(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.w9(DEFAULT_INSTANCE, data);
    }

    public static r5 ma(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static r5 na(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.y9(DEFAULT_INSTANCE, input);
    }

    public static r5 oa(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static r5 pa(InputStream input) throws IOException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.A9(DEFAULT_INSTANCE, input);
    }

    public static r5 qa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static r5 ra(ByteBuffer data) throws InvalidProtocolBufferException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.C9(DEFAULT_INSTANCE, data);
    }

    public static r5 sa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static r5 ta(byte[] data) throws InvalidProtocolBufferException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.E9(DEFAULT_INSTANCE, data);
    }

    public static r5 ua(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (r5) com.google.crypto.tink.shaded.protobuf.k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.f3<r5> va() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wa(int index) {
        da();
        this.keyInfo_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xa(int index, c value) {
        value.getClass();
        da();
        this.keyInfo_.set(index, value);
    }

    private void ya(int value) {
        this.primaryKeyId_ = value;
    }

    @Override // com.google.crypto.tink.proto.s5
    public List<c> H7() {
        return this.keyInfo_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a N1() {
        return N1();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        com.google.crypto.tink.shaded.protobuf.f3 cVar;
        a aVar = null;
        switch (a.f86654a[method.ordinal()]) {
            case 1:
                return new r5();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.k1.q9(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.f3<r5> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (r5.class) {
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

    @Override // com.google.crypto.tink.proto.s5
    public int P3() {
        return this.keyInfo_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.p2
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
        return U0();
    }

    public d fa(int index) {
        return this.keyInfo_.get(index);
    }

    public List<? extends d> ga() {
        return this.keyInfo_;
    }

    @Override // com.google.crypto.tink.proto.s5
    public int h2() {
        return this.primaryKeyId_;
    }

    @Override // com.google.crypto.tink.proto.s5
    public c h7(int index) {
        return this.keyInfo_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a u1() {
        return u1();
    }
}