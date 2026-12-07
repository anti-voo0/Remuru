package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.d3;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.p0;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.s3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Enum.java */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends k1<n0, b> implements o0 {
    private static final n0 DEFAULT_INSTANCE;
    public static final int EDITION_FIELD_NUMBER = 6;
    public static final int ENUMVALUE_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile f3<n0> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 5;
    private int bitField0_;
    private s3 sourceContext_;
    private int syntax_;
    private String name_ = "";
    private r1.l<p0> enumvalue_ = j3.e();
    private r1.l<d3> options_ = j3.e();
    private String edition_ = "";

    /* JADX INFO: compiled from: Enum.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86943a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86943a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86943a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86943a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86943a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86943a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86943a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86943a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Enum.java */
    public static final class b extends k1.b<n0, b> implements o0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public s3 A() {
            return ((n0) this.f86865b).A();
        }

        public b A9() {
            g9();
            ((n0) this.f86865b).ua();
            return this;
        }

        public b B9() {
            g9();
            ((n0) this.f86865b).va();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public String C() {
            return ((n0) this.f86865b).C();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public p0 C1(int index) {
            return ((n0) this.f86865b).C1(index);
        }

        public b C9() {
            g9();
            ((n0) this.f86865b).wa();
            return this;
        }

        public b D9() {
            g9();
            ((n0) this.f86865b).xa();
            return this;
        }

        public b E9() {
            g9();
            ((n0) this.f86865b).ya();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public List<p0> F0() {
            return Collections.unmodifiableList(((n0) this.f86865b).F0());
        }

        public b F9() {
            g9();
            n0.da((n0) this.f86865b);
            return this;
        }

        public b G9(s3 value) {
            g9();
            ((n0) this.f86865b).Ha(value);
            return this;
        }

        public b H9(int index) {
            g9();
            ((n0) this.f86865b).Xa(index);
            return this;
        }

        public b I9(int index) {
            g9();
            ((n0) this.f86865b).Ya(index);
            return this;
        }

        public b J9(String value) {
            g9();
            ((n0) this.f86865b).Za(value);
            return this;
        }

        public b K9(u value) {
            g9();
            ((n0) this.f86865b).ab(value);
            return this;
        }

        public b L9(int index, p0.b builderForValue) {
            g9();
            ((n0) this.f86865b).bb(index, (p0) builderForValue.build());
            return this;
        }

        public b M9(int index, p0 value) {
            g9();
            ((n0) this.f86865b).bb(index, value);
            return this;
        }

        public b N9(String value) {
            g9();
            ((n0) this.f86865b).cb(value);
            return this;
        }

        public b O9(u value) {
            g9();
            ((n0) this.f86865b).db(value);
            return this;
        }

        public b P9(int index, d3.b builderForValue) {
            g9();
            ((n0) this.f86865b).eb(index, (d3) builderForValue.build());
            return this;
        }

        public b Q9(int index, d3 value) {
            g9();
            ((n0) this.f86865b).eb(index, value);
            return this;
        }

        public b R9(s3.b builderForValue) {
            g9();
            ((n0) this.f86865b).fb((s3) builderForValue.build());
            return this;
        }

        public b S9(s3 value) {
            g9();
            ((n0) this.f86865b).fb(value);
            return this;
        }

        public b T9(b4 value) {
            g9();
            ((n0) this.f86865b).gb(value);
            return this;
        }

        public b U9(int value) {
            g9();
            n0.aa((n0) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public u a2() {
            return ((n0) this.f86865b).a2();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public u b() {
            return ((n0) this.f86865b).b();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public List<d3> e() {
            return Collections.unmodifiableList(((n0) this.f86865b).e());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public d3 f(int index) {
            return ((n0) this.f86865b).f(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public int g() {
            return ((n0) this.f86865b).g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public String getName() {
            return ((n0) this.f86865b).getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public b4 i() {
            return ((n0) this.f86865b).i();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public int k1() {
            return ((n0) this.f86865b).k1();
        }

        public b q9(Iterable<? extends p0> values) {
            g9();
            ((n0) this.f86865b).oa(values);
            return this;
        }

        public b r9(Iterable<? extends d3> values) {
            g9();
            ((n0) this.f86865b).pa(values);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public int s() {
            return ((n0) this.f86865b).s();
        }

        public b s9(int index, p0.b builderForValue) {
            g9();
            ((n0) this.f86865b).qa(index, (p0) builderForValue.build());
            return this;
        }

        public b t9(int index, p0 value) {
            g9();
            ((n0) this.f86865b).qa(index, value);
            return this;
        }

        public b u9(p0.b builderForValue) {
            g9();
            ((n0) this.f86865b).ra((p0) builderForValue.build());
            return this;
        }

        public b v9(p0 value) {
            g9();
            ((n0) this.f86865b).ra(value);
            return this;
        }

        public b w9(int index, d3.b builderForValue) {
            g9();
            ((n0) this.f86865b).sa(index, (d3) builderForValue.build());
            return this;
        }

        public b x9(int index, d3 value) {
            g9();
            ((n0) this.f86865b).sa(index, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public boolean y() {
            return ((n0) this.f86865b).y();
        }

        public b y9(d3.b builderForValue) {
            g9();
            ((n0) this.f86865b).ta((d3) builderForValue.build());
            return this;
        }

        public b z9(d3 value) {
            g9();
            ((n0) this.f86865b).ta(value);
            return this;
        }

        private b() {
            super(n0.DEFAULT_INSTANCE);
        }
    }

    static {
        n0 n0Var = new n0();
        DEFAULT_INSTANCE = n0Var;
        k1.M9(n0.class, n0Var);
    }

    private n0() {
    }

    private void Aa() {
        r1.l<p0> lVar = this.enumvalue_;
        if (lVar.b0()) {
            return;
        }
        this.enumvalue_ = k1.o9(lVar);
    }

    private void Ba() {
        r1.l<d3> lVar = this.options_;
        if (lVar.b0()) {
            return;
        }
        this.options_ = k1.o9(lVar);
    }

    public static n0 Ca() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ha(s3 value) {
        value.getClass();
        s3 s3Var = this.sourceContext_;
        if (s3Var == null || s3Var == s3.U9()) {
            this.sourceContext_ = value;
        } else {
            s3.b bVarW9 = s3.W9(this.sourceContext_);
            bVarW9.l9(value);
            this.sourceContext_ = (s3) bVarW9.J1();
        }
        this.bitField0_ |= 1;
    }

    public static b Ia() {
        return (b) DEFAULT_INSTANCE.K8();
    }

    public static b Ja(n0 prototype) {
        return (b) DEFAULT_INSTANCE.L8(prototype);
    }

    public static n0 Ka(InputStream input) throws IOException {
        return (n0) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static n0 La(InputStream input, u0 extensionRegistry) throws IOException {
        return (n0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static n0 Ma(u data) throws InvalidProtocolBufferException {
        return (n0) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static n0 Na(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (n0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static n0 Oa(z input) throws IOException {
        return (n0) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static n0 Pa(z input, u0 extensionRegistry) throws IOException {
        return (n0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static n0 Qa(InputStream input) throws IOException {
        return (n0) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static n0 Ra(InputStream input, u0 extensionRegistry) throws IOException {
        return (n0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static n0 Sa(ByteBuffer data) throws InvalidProtocolBufferException {
        return (n0) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static n0 Ta(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (n0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static n0 Ua(byte[] data) throws InvalidProtocolBufferException {
        return (n0) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static n0 Va(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (n0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<n0> Wa() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Xa(int index) {
        Aa();
        this.enumvalue_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ya(int index) {
        Ba();
        this.options_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Za(String value) {
        value.getClass();
        this.edition_ = value;
    }

    static void aa(n0 n0Var, int i10) {
        n0Var.syntax_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ab(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.edition_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bb(int index, p0 value) {
        value.getClass();
        Aa();
        this.enumvalue_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cb(String value) {
        value.getClass();
        this.name_ = value;
    }

    static void da(n0 n0Var) {
        n0Var.syntax_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void db(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.name_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb(int index, d3 value) {
        value.getClass();
        Ba();
        this.options_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fb(s3 value) {
        value.getClass();
        this.sourceContext_ = value;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(b4 value) {
        this.syntax_ = value.getNumber();
    }

    private void hb(int value) {
        this.syntax_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oa(Iterable<? extends p0> values) {
        Aa();
        a.AbstractC0915a.L8(values, this.enumvalue_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pa(Iterable<? extends d3> values) {
        Ba();
        a.AbstractC0915a.L8(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qa(int index, p0 value) {
        value.getClass();
        Aa();
        this.enumvalue_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ra(p0 value) {
        value.getClass();
        Aa();
        this.enumvalue_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sa(int index, d3 value) {
        value.getClass();
        Ba();
        this.options_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ta(d3 value) {
        value.getClass();
        Ba();
        this.options_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ua() {
        this.edition_ = DEFAULT_INSTANCE.edition_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void va() {
        this.enumvalue_ = j3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wa() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xa() {
        this.options_ = j3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ya() {
        this.sourceContext_ = null;
        this.bitField0_ &= -2;
    }

    private void za() {
        this.syntax_ = 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public s3 A() {
        s3 s3Var = this.sourceContext_;
        return s3Var == null ? s3.U9() : s3Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public String C() {
        return this.edition_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public p0 C1(int index) {
        return this.enumvalue_.get(index);
    }

    public q0 Da(int index) {
        return this.enumvalue_.get(index);
    }

    public List<? extends q0> Ea() {
        return this.enumvalue_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public List<p0> F0() {
        return this.enumvalue_;
    }

    public e3 Fa(int index) {
        return this.options_.get(index);
    }

    public List<? extends e3> Ga() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86943a[method.ordinal()]) {
            case 1:
                return new n0();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004ဉ\u0000\u0005\f\u0006Ȉ", new Object[]{"bitField0_", "name_", "enumvalue_", p0.class, "options_", d3.class, "sourceContext_", "syntax_", "edition_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<n0> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (n0.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public u a2() {
        return u.z(this.edition_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public u b() {
        return u.z(this.name_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public List<d3> e() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public d3 f(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public int g() {
        return this.options_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public String getName() {
        return this.name_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public b4 i() {
        b4 b4VarA = b4.a(this.syntax_);
        return b4VarA == null ? b4.UNRECOGNIZED : b4VarA;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public int k1() {
        return this.enumvalue_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public int s() {
        return this.syntax_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public boolean y() {
        return (this.bitField0_ & 1) != 0;
    }
}