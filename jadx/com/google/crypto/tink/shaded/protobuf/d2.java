package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.u4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ListValue.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d2 extends k1<d2, b> implements e2 {
    private static final d2 DEFAULT_INSTANCE;
    private static volatile f3<d2> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private r1.l<u4> values_ = j3.e();

    /* JADX INFO: compiled from: ListValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86803a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86803a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86803a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86803a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86803a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86803a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86803a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86803a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: ListValue.java */
    public static final class b extends k1.b<d2, b> implements e2 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e2
        public int R0() {
            return ((d2) this.f86865b).R0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e2
        public List<u4> g2() {
            return Collections.unmodifiableList(((d2) this.f86865b).g2());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e2
        public u4 n2(int index) {
            return ((d2) this.f86865b).n2(index);
        }

        public b q9(Iterable<? extends u4> values) {
            g9();
            ((d2) this.f86865b).W9(values);
            return this;
        }

        public b r9(int index, u4.b builderForValue) {
            g9();
            ((d2) this.f86865b).X9(index, builderForValue.build());
            return this;
        }

        public b s9(int index, u4 value) {
            g9();
            ((d2) this.f86865b).X9(index, value);
            return this;
        }

        public b t9(u4.b builderForValue) {
            g9();
            ((d2) this.f86865b).Y9(builderForValue.build());
            return this;
        }

        public b u9(u4 value) {
            g9();
            ((d2) this.f86865b).Y9(value);
            return this;
        }

        public b v9() {
            g9();
            ((d2) this.f86865b).Z9();
            return this;
        }

        public b w9(int index) {
            g9();
            ((d2) this.f86865b).ta(index);
            return this;
        }

        public b x9(int index, u4.b builderForValue) {
            g9();
            ((d2) this.f86865b).ua(index, builderForValue.build());
            return this;
        }

        public b y9(int index, u4 value) {
            g9();
            ((d2) this.f86865b).ua(index, value);
            return this;
        }

        private b() {
            super(d2.DEFAULT_INSTANCE);
        }
    }

    static {
        d2 d2Var = new d2();
        DEFAULT_INSTANCE = d2Var;
        k1.M9(d2.class, d2Var);
    }

    private d2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W9(Iterable<? extends u4> values) {
        aa();
        a.AbstractC0915a.L8(values, this.values_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X9(int index, u4 value) {
        value.getClass();
        aa();
        this.values_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y9(u4 value) {
        value.getClass();
        aa();
        this.values_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z9() {
        this.values_ = j3.e();
    }

    private void aa() {
        r1.l<u4> lVar = this.values_;
        if (lVar.b0()) {
            return;
        }
        this.values_ = k1.o9(lVar);
    }

    public static d2 ba() {
        return DEFAULT_INSTANCE;
    }

    public static b ea() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b fa(d2 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static d2 ga(InputStream input) throws IOException {
        return (d2) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static d2 ha(InputStream input, u0 extensionRegistry) throws IOException {
        return (d2) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static d2 ia(u data) throws InvalidProtocolBufferException {
        return (d2) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static d2 ja(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (d2) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static d2 ka(z input) throws IOException {
        return (d2) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static d2 la(z input, u0 extensionRegistry) throws IOException {
        return (d2) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static d2 ma(InputStream input) throws IOException {
        return (d2) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static d2 na(InputStream input, u0 extensionRegistry) throws IOException {
        return (d2) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static d2 oa(ByteBuffer data) throws InvalidProtocolBufferException {
        return (d2) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static d2 pa(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (d2) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static d2 qa(byte[] data) throws InvalidProtocolBufferException {
        return (d2) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static d2 ra(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (d2) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<d2> sa() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ta(int index) {
        aa();
        this.values_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ua(int index, u4 value) {
        value.getClass();
        aa();
        this.values_.set(index, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86803a[method.ordinal()]) {
            case 1:
                return new d2();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", u4.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<d2> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (d2.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.e2
    public int R0() {
        return this.values_.size();
    }

    public v4 ca(int index) {
        return this.values_.get(index);
    }

    public List<? extends v4> da() {
        return this.values_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e2
    public List<u4> g2() {
        return this.values_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e2
    public u4 n2(int index) {
        return this.values_.get(index);
    }
}