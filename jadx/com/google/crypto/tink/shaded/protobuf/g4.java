package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.d3;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.s3;
import com.google.crypto.tink.shaded.protobuf.y0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Type.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g4 extends k1<g4, b> implements h4 {
    private static final g4 DEFAULT_INSTANCE;
    public static final int EDITION_FIELD_NUMBER = 7;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    private static volatile f3<g4> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private int bitField0_;
    private s3 sourceContext_;
    private int syntax_;
    private String name_ = "";
    private r1.l<y0> fields_ = j3.e();
    private r1.l<String> oneofs_ = j3.e();
    private r1.l<d3> options_ = j3.e();
    private String edition_ = "";

    /* JADX INFO: compiled from: Type.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86837a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86837a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86837a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86837a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86837a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86837a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86837a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86837a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Type.java */
    public static final class b extends k1.b<g4, b> implements h4 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public s3 A() {
            return ((g4) this.f86865b).A();
        }

        public b A9(int index, d3 value) {
            g9();
            ((g4) this.f86865b).Aa(index, value);
            return this;
        }

        public b B9(d3.b builderForValue) {
            g9();
            ((g4) this.f86865b).Ba((d3) builderForValue.build());
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public String C() {
            return ((g4) this.f86865b).C();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public List<y0> C0() {
            return Collections.unmodifiableList(((g4) this.f86865b).C0());
        }

        public b C9(d3 value) {
            g9();
            ((g4) this.f86865b).Ba(value);
            return this;
        }

        public b D9() {
            g9();
            ((g4) this.f86865b).Ca();
            return this;
        }

        public b E9() {
            g9();
            ((g4) this.f86865b).Da();
            return this;
        }

        public b F9() {
            g9();
            ((g4) this.f86865b).Ea();
            return this;
        }

        public b G9() {
            g9();
            ((g4) this.f86865b).Fa();
            return this;
        }

        public b H9() {
            g9();
            ((g4) this.f86865b).Ga();
            return this;
        }

        public b I9() {
            g9();
            ((g4) this.f86865b).Ha();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public int J() {
            return ((g4) this.f86865b).J();
        }

        public b J9() {
            g9();
            g4.ia((g4) this.f86865b);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public u K1(int index) {
            return ((g4) this.f86865b).K1(index);
        }

        public b K9(s3 value) {
            g9();
            ((g4) this.f86865b).Ra(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public int L0() {
            return ((g4) this.f86865b).L0();
        }

        public b L9(int index) {
            g9();
            ((g4) this.f86865b).hb(index);
            return this;
        }

        public b M9(int index) {
            g9();
            ((g4) this.f86865b).ib(index);
            return this;
        }

        public b N9(String value) {
            g9();
            ((g4) this.f86865b).jb(value);
            return this;
        }

        public b O9(u value) {
            g9();
            ((g4) this.f86865b).kb(value);
            return this;
        }

        public b P9(int index, y0.b builderForValue) {
            g9();
            ((g4) this.f86865b).lb(index, builderForValue.build());
            return this;
        }

        public b Q9(int index, y0 value) {
            g9();
            ((g4) this.f86865b).lb(index, value);
            return this;
        }

        public b R9(String value) {
            g9();
            ((g4) this.f86865b).mb(value);
            return this;
        }

        public b S9(u value) {
            g9();
            ((g4) this.f86865b).nb(value);
            return this;
        }

        public b T9(int index, String value) {
            g9();
            ((g4) this.f86865b).ob(index, value);
            return this;
        }

        public b U9(int index, d3.b builderForValue) {
            g9();
            ((g4) this.f86865b).pb(index, (d3) builderForValue.build());
            return this;
        }

        public b V9(int index, d3 value) {
            g9();
            ((g4) this.f86865b).pb(index, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public y0 W1(int index) {
            return ((g4) this.f86865b).W1(index);
        }

        public b W9(s3.b builderForValue) {
            g9();
            ((g4) this.f86865b).qb(builderForValue.build());
            return this;
        }

        public b X9(s3 value) {
            g9();
            ((g4) this.f86865b).qb(value);
            return this;
        }

        public b Y9(b4 value) {
            g9();
            ((g4) this.f86865b).rb(value);
            return this;
        }

        public b Z9(int value) {
            g9();
            g4.ga((g4) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public u a2() {
            return ((g4) this.f86865b).a2();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public u b() {
            return ((g4) this.f86865b).b();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public String b2(int index) {
            return ((g4) this.f86865b).b2(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public List<d3> e() {
            return Collections.unmodifiableList(((g4) this.f86865b).e());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public d3 f(int index) {
            return ((g4) this.f86865b).f(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public int g() {
            return ((g4) this.f86865b).g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public String getName() {
            return ((g4) this.f86865b).getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public b4 i() {
            return ((g4) this.f86865b).i();
        }

        public b q9(Iterable<? extends y0> values) {
            g9();
            ((g4) this.f86865b).ta(values);
            return this;
        }

        public b r9(Iterable<String> values) {
            g9();
            ((g4) this.f86865b).ua(values);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public int s() {
            return ((g4) this.f86865b).s();
        }

        public b s9(Iterable<? extends d3> values) {
            g9();
            ((g4) this.f86865b).va(values);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public List<String> t1() {
            return Collections.unmodifiableList(((g4) this.f86865b).t1());
        }

        public b t9(int index, y0.b builderForValue) {
            g9();
            ((g4) this.f86865b).wa(index, builderForValue.build());
            return this;
        }

        public b u9(int index, y0 value) {
            g9();
            ((g4) this.f86865b).wa(index, value);
            return this;
        }

        public b v9(y0.b builderForValue) {
            g9();
            ((g4) this.f86865b).xa(builderForValue.build());
            return this;
        }

        public b w9(y0 value) {
            g9();
            ((g4) this.f86865b).xa(value);
            return this;
        }

        public b x9(String value) {
            g9();
            ((g4) this.f86865b).ya(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h4
        public boolean y() {
            return ((g4) this.f86865b).y();
        }

        public b y9(u value) {
            g9();
            ((g4) this.f86865b).za(value);
            return this;
        }

        public b z9(int index, d3.b builderForValue) {
            g9();
            ((g4) this.f86865b).Aa(index, (d3) builderForValue.build());
            return this;
        }

        private b() {
            super(g4.DEFAULT_INSTANCE);
        }
    }

    static {
        g4 g4Var = new g4();
        DEFAULT_INSTANCE = g4Var;
        k1.M9(g4.class, g4Var);
    }

    private g4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Aa(int index, d3 value) {
        value.getClass();
        La();
        this.options_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ba(d3 value) {
        value.getClass();
        La();
        this.options_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ca() {
        this.edition_ = DEFAULT_INSTANCE.edition_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Da() {
        this.fields_ = j3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ea() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fa() {
        this.oneofs_ = j3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ga() {
        this.options_ = j3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ha() {
        this.sourceContext_ = null;
        this.bitField0_ &= -2;
    }

    private void Ia() {
        this.syntax_ = 0;
    }

    private void Ja() {
        r1.l<y0> lVar = this.fields_;
        if (lVar.b0()) {
            return;
        }
        this.fields_ = k1.o9(lVar);
    }

    private void Ka() {
        r1.l<String> lVar = this.oneofs_;
        if (lVar.b0()) {
            return;
        }
        this.oneofs_ = k1.o9(lVar);
    }

    private void La() {
        r1.l<d3> lVar = this.options_;
        if (lVar.b0()) {
            return;
        }
        this.options_ = k1.o9(lVar);
    }

    public static g4 Ma() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ra(s3 value) {
        value.getClass();
        s3 s3Var = this.sourceContext_;
        if (s3Var == null || s3Var == s3.U9()) {
            this.sourceContext_ = value;
        } else {
            s3.b bVarW9 = s3.W9(this.sourceContext_);
            bVarW9.l9(value);
            this.sourceContext_ = bVarW9.J1();
        }
        this.bitField0_ |= 1;
    }

    public static b Sa() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b Ta(g4 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static g4 Ua(InputStream input) throws IOException {
        return (g4) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static g4 Va(InputStream input, u0 extensionRegistry) throws IOException {
        return (g4) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static g4 Wa(u data) throws InvalidProtocolBufferException {
        return (g4) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static g4 Xa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (g4) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static g4 Ya(z input) throws IOException {
        return (g4) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static g4 Za(z input, u0 extensionRegistry) throws IOException {
        return (g4) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static g4 ab(InputStream input) throws IOException {
        return (g4) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static g4 bb(InputStream input, u0 extensionRegistry) throws IOException {
        return (g4) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static g4 cb(ByteBuffer data) throws InvalidProtocolBufferException {
        return (g4) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static g4 db(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (g4) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static g4 eb(byte[] data) throws InvalidProtocolBufferException {
        return (g4) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static g4 fb(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (g4) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    static void ga(g4 g4Var, int i10) {
        g4Var.syntax_ = i10;
    }

    public static f3<g4> gb() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hb(int index) {
        Ja();
        this.fields_.remove(index);
    }

    static void ia(g4 g4Var) {
        g4Var.syntax_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ib(int index) {
        La();
        this.options_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jb(String value) {
        value.getClass();
        this.edition_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kb(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.edition_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lb(int index, y0 value) {
        value.getClass();
        Ja();
        this.fields_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mb(String value) {
        value.getClass();
        this.name_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nb(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.name_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ob(int index, String value) {
        value.getClass();
        Ka();
        this.oneofs_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pb(int index, d3 value) {
        value.getClass();
        La();
        this.options_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qb(s3 value) {
        value.getClass();
        this.sourceContext_ = value;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rb(b4 value) {
        this.syntax_ = value.getNumber();
    }

    private void sb(int value) {
        this.syntax_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ta(Iterable<? extends y0> values) {
        Ja();
        a.AbstractC0915a.L8(values, this.fields_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ua(Iterable<String> values) {
        Ka();
        a.AbstractC0915a.L8(values, this.oneofs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void va(Iterable<? extends d3> values) {
        La();
        a.AbstractC0915a.L8(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wa(int index, y0 value) {
        value.getClass();
        Ja();
        this.fields_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xa(y0 value) {
        value.getClass();
        Ja();
        this.fields_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ya(String value) {
        value.getClass();
        Ka();
        this.oneofs_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void za(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        Ka();
        this.oneofs_.add(value.z0(r1.f86999b));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public s3 A() {
        s3 s3Var = this.sourceContext_;
        return s3Var == null ? s3.U9() : s3Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public String C() {
        return this.edition_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public List<y0> C0() {
        return this.fields_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public int J() {
        return this.fields_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public u K1(int index) {
        return u.z(this.oneofs_.get(index));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public int L0() {
        return this.oneofs_.size();
    }

    public d1 Na(int index) {
        return this.fields_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86837a[method.ordinal()]) {
            case 1:
                return new g4();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003Ț\u0004\u001b\u0005ဉ\u0000\u0006\f\u0007Ȉ", new Object[]{"bitField0_", "name_", "fields_", y0.class, "oneofs_", "options_", d3.class, "sourceContext_", "syntax_", "edition_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<g4> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (g4.class) {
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

    public List<? extends d1> Oa() {
        return this.fields_;
    }

    public e3 Pa(int index) {
        return this.options_.get(index);
    }

    public List<? extends e3> Qa() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public y0 W1(int index) {
        return this.fields_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public u a2() {
        return u.z(this.edition_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public u b() {
        return u.z(this.name_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public String b2(int index) {
        return this.oneofs_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public List<d3> e() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public d3 f(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public int g() {
        return this.options_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public String getName() {
        return this.name_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public b4 i() {
        b4 b4VarA = b4.a(this.syntax_);
        return b4VarA == null ? b4.UNRECOGNIZED : b4VarA;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public int s() {
        return this.syntax_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public List<String> t1() {
        return this.oneofs_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h4
    public boolean y() {
        return (this.bitField0_ & 1) != 0;
    }
}