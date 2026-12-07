package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.d3;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.r1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: EnumValue.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends k1<p0, b> implements q0 {
    private static final p0 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int NUMBER_FIELD_NUMBER = 2;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile f3<p0> PARSER;
    private int number_;
    private String name_ = "";
    private r1.l<d3> options_ = j3.e();

    /* JADX INFO: compiled from: EnumValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86975a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86975a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86975a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86975a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86975a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86975a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86975a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86975a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: EnumValue.java */
    public static final class b extends k1.b<p0, b> implements q0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(u value) {
            g9();
            ((p0) this.f86865b).Ca(value);
            return this;
        }

        public b B9(int value) {
            g9();
            p0.V9((p0) this.f86865b, value);
            return this;
        }

        public b C9(int index, d3.b builderForValue) {
            g9();
            ((p0) this.f86865b).Ea(index, (d3) builderForValue.build());
            return this;
        }

        public b D9(int index, d3 value) {
            g9();
            ((p0) this.f86865b).Ea(index, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0
        public u b() {
            return ((p0) this.f86865b).b();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0
        public List<d3> e() {
            return Collections.unmodifiableList(((p0) this.f86865b).e());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0
        public d3 f(int index) {
            return ((p0) this.f86865b).f(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0
        public int g() {
            return ((p0) this.f86865b).g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0
        public String getName() {
            return ((p0) this.f86865b).getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0
        public int getNumber() {
            return ((p0) this.f86865b).getNumber();
        }

        public b q9(Iterable<? extends d3> values) {
            g9();
            ((p0) this.f86865b).ba(values);
            return this;
        }

        public b r9(int index, d3.b builderForValue) {
            g9();
            ((p0) this.f86865b).ca(index, (d3) builderForValue.build());
            return this;
        }

        public b s9(int index, d3 value) {
            g9();
            ((p0) this.f86865b).ca(index, value);
            return this;
        }

        public b t9(d3.b builderForValue) {
            g9();
            ((p0) this.f86865b).da((d3) builderForValue.build());
            return this;
        }

        public b u9(d3 value) {
            g9();
            ((p0) this.f86865b).da(value);
            return this;
        }

        public b v9() {
            g9();
            ((p0) this.f86865b).ea();
            return this;
        }

        public b w9() {
            g9();
            p0.W9((p0) this.f86865b);
            return this;
        }

        public b x9() {
            g9();
            ((p0) this.f86865b).ga();
            return this;
        }

        public b y9(int index) {
            g9();
            ((p0) this.f86865b).Aa(index);
            return this;
        }

        public b z9(String value) {
            g9();
            ((p0) this.f86865b).Ba(value);
            return this;
        }

        private b() {
            super(p0.DEFAULT_INSTANCE);
        }
    }

    static {
        p0 p0Var = new p0();
        DEFAULT_INSTANCE = p0Var;
        k1.M9(p0.class, p0Var);
    }

    private p0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Aa(int index) {
        ha();
        this.options_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ba(String value) {
        value.getClass();
        this.name_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ca(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.name_ = value.z0(r1.f86999b);
    }

    private void Da(int value) {
        this.number_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ea(int index, d3 value) {
        value.getClass();
        ha();
        this.options_.set(index, value);
    }

    static void V9(p0 p0Var, int i10) {
        p0Var.number_ = i10;
    }

    static void W9(p0 p0Var) {
        p0Var.number_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ba(Iterable<? extends d3> values) {
        ha();
        a.AbstractC0915a.L8(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ca(int index, d3 value) {
        value.getClass();
        ha();
        this.options_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void da(d3 value) {
        value.getClass();
        ha();
        this.options_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ea() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    private void fa() {
        this.number_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ga() {
        this.options_ = j3.e();
    }

    private void ha() {
        r1.l<d3> lVar = this.options_;
        if (lVar.b0()) {
            return;
        }
        this.options_ = k1.o9(lVar);
    }

    public static p0 ia() {
        return DEFAULT_INSTANCE;
    }

    public static b la() {
        return (b) DEFAULT_INSTANCE.K8();
    }

    public static b ma(p0 prototype) {
        return (b) DEFAULT_INSTANCE.L8(prototype);
    }

    public static p0 na(InputStream input) throws IOException {
        return (p0) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static p0 oa(InputStream input, u0 extensionRegistry) throws IOException {
        return (p0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static p0 pa(u data) throws InvalidProtocolBufferException {
        return (p0) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static p0 qa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (p0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static p0 ra(z input) throws IOException {
        return (p0) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static p0 sa(z input, u0 extensionRegistry) throws IOException {
        return (p0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static p0 ta(InputStream input) throws IOException {
        return (p0) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static p0 ua(InputStream input, u0 extensionRegistry) throws IOException {
        return (p0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static p0 va(ByteBuffer data) throws InvalidProtocolBufferException {
        return (p0) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static p0 wa(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (p0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static p0 xa(byte[] data) throws InvalidProtocolBufferException {
        return (p0) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static p0 ya(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (p0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<p0> za() {
        return DEFAULT_INSTANCE.p2();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86975a[method.ordinal()]) {
            case 1:
                return new p0();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003\u001b", new Object[]{"name_", "number_", "options_", d3.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<p0> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (p0.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public u b() {
        return u.z(this.name_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public List<d3> e() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public d3 f(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public int g() {
        return this.options_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public String getName() {
        return this.name_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q0
    public int getNumber() {
        return this.number_;
    }

    public e3 ja(int index) {
        return this.options_.get(index);
    }

    public List<? extends e3> ka() {
        return this.options_;
    }
}