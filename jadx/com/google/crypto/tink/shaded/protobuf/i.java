package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.d3;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.s3;
import com.google.crypto.tink.shaded.protobuf.t2;
import com.google.crypto.tink.shaded.protobuf.v2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Api.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends k1<i, b> implements j {
    private static final i DEFAULT_INSTANCE;
    public static final int METHODS_FIELD_NUMBER = 2;
    public static final int MIXINS_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile f3<i> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    public static final int VERSION_FIELD_NUMBER = 4;
    private int bitField0_;
    private s3 sourceContext_;
    private int syntax_;
    private String name_ = "";
    private r1.l<t2> methods_ = j3.e();
    private r1.l<d3> options_ = j3.e();
    private String version_ = "";
    private r1.l<v2> mixins_ = j3.e();

    /* JADX INFO: compiled from: Api.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86850a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86850a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86850a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86850a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86850a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86850a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86850a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86850a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Api.java */
    public static final class b extends k1.b<i, b> implements j {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public s3 A() {
            return ((i) this.f86865b).A();
        }

        public b A9(v2 value) {
            g9();
            ((i) this.f86865b).Aa(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public List<v2> B1() {
            return Collections.unmodifiableList(((i) this.f86865b).B1());
        }

        public b B9(int index, d3.b builderForValue) {
            g9();
            ((i) this.f86865b).Ba(index, (d3) builderForValue.build());
            return this;
        }

        public b C9(int index, d3 value) {
            g9();
            ((i) this.f86865b).Ba(index, value);
            return this;
        }

        public b D9(d3.b builderForValue) {
            g9();
            ((i) this.f86865b).Ca((d3) builderForValue.build());
            return this;
        }

        public b E9(d3 value) {
            g9();
            ((i) this.f86865b).Ca(value);
            return this;
        }

        public b F9() {
            g9();
            ((i) this.f86865b).Da();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public t2 G0(int index) {
            return ((i) this.f86865b).G0(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public List<t2> G1() {
            return Collections.unmodifiableList(((i) this.f86865b).G1());
        }

        public b G9() {
            g9();
            ((i) this.f86865b).Ea();
            return this;
        }

        public b H9() {
            g9();
            ((i) this.f86865b).Fa();
            return this;
        }

        public b I9() {
            g9();
            ((i) this.f86865b).Ga();
            return this;
        }

        public b J9() {
            g9();
            ((i) this.f86865b).Ha();
            return this;
        }

        public b K9() {
            g9();
            i.na((i) this.f86865b);
            return this;
        }

        public b L9() {
            g9();
            ((i) this.f86865b).Ja();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public int M0() {
            return ((i) this.f86865b).M0();
        }

        public b M9(s3 value) {
            g9();
            ((i) this.f86865b).Ua(value);
            return this;
        }

        public b N9(int index) {
            g9();
            ((i) this.f86865b).kb(index);
            return this;
        }

        public b O9(int index) {
            g9();
            ((i) this.f86865b).lb(index);
            return this;
        }

        public b P9(int index) {
            g9();
            ((i) this.f86865b).mb(index);
            return this;
        }

        public b Q9(int index, t2.b builderForValue) {
            g9();
            ((i) this.f86865b).nb(index, builderForValue.build());
            return this;
        }

        public b R9(int index, t2 value) {
            g9();
            ((i) this.f86865b).nb(index, value);
            return this;
        }

        public b S9(int index, v2.b builderForValue) {
            g9();
            ((i) this.f86865b).ob(index, builderForValue.build());
            return this;
        }

        public b T9(int index, v2 value) {
            g9();
            ((i) this.f86865b).ob(index, value);
            return this;
        }

        public b U9(String value) {
            g9();
            ((i) this.f86865b).pb(value);
            return this;
        }

        public b V9(u value) {
            g9();
            ((i) this.f86865b).qb(value);
            return this;
        }

        public b W9(int index, d3.b builderForValue) {
            g9();
            ((i) this.f86865b).rb(index, (d3) builderForValue.build());
            return this;
        }

        public b X9(int index, d3 value) {
            g9();
            ((i) this.f86865b).rb(index, value);
            return this;
        }

        public b Y9(s3.b builderForValue) {
            g9();
            ((i) this.f86865b).sb(builderForValue.build());
            return this;
        }

        public b Z9(s3 value) {
            g9();
            ((i) this.f86865b).sb(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public u a1() {
            return ((i) this.f86865b).a1();
        }

        public b aa(b4 value) {
            g9();
            ((i) this.f86865b).tb(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public u b() {
            return ((i) this.f86865b).b();
        }

        public b ba(int value) {
            g9();
            i.ka((i) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public int c1() {
            return ((i) this.f86865b).c1();
        }

        public b ca(String value) {
            g9();
            ((i) this.f86865b).vb(value);
            return this;
        }

        public b da(u value) {
            g9();
            ((i) this.f86865b).wb(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public List<d3> e() {
            return Collections.unmodifiableList(((i) this.f86865b).e());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public d3 f(int index) {
            return ((i) this.f86865b).f(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public int g() {
            return ((i) this.f86865b).g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public String getName() {
            return ((i) this.f86865b).getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public String getVersion() {
            return ((i) this.f86865b).getVersion();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public b4 i() {
            return ((i) this.f86865b).i();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public v2 o2(int index) {
            return ((i) this.f86865b).o2(index);
        }

        public b q9(Iterable<? extends t2> values) {
            g9();
            ((i) this.f86865b).ua(values);
            return this;
        }

        public b r9(Iterable<? extends v2> values) {
            g9();
            ((i) this.f86865b).va(values);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public int s() {
            return ((i) this.f86865b).s();
        }

        public b s9(Iterable<? extends d3> values) {
            g9();
            ((i) this.f86865b).wa(values);
            return this;
        }

        public b t9(int index, t2.b builderForValue) {
            g9();
            ((i) this.f86865b).xa(index, builderForValue.build());
            return this;
        }

        public b u9(int index, t2 value) {
            g9();
            ((i) this.f86865b).xa(index, value);
            return this;
        }

        public b v9(t2.b builderForValue) {
            g9();
            ((i) this.f86865b).ya(builderForValue.build());
            return this;
        }

        public b w9(t2 value) {
            g9();
            ((i) this.f86865b).ya(value);
            return this;
        }

        public b x9(int index, v2.b builderForValue) {
            g9();
            ((i) this.f86865b).za(index, builderForValue.build());
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.j
        public boolean y() {
            return ((i) this.f86865b).y();
        }

        public b y9(int index, v2 value) {
            g9();
            ((i) this.f86865b).za(index, value);
            return this;
        }

        public b z9(v2.b builderForValue) {
            g9();
            ((i) this.f86865b).Aa(builderForValue.build());
            return this;
        }

        private b() {
            super(i.DEFAULT_INSTANCE);
        }
    }

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        k1.M9(i.class, iVar);
    }

    private i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Aa(v2 value) {
        value.getClass();
        La();
        this.mixins_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ba(int index, d3 value) {
        value.getClass();
        Ma();
        this.options_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ca(d3 value) {
        value.getClass();
        Ma();
        this.options_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Da() {
        this.methods_ = j3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ea() {
        this.mixins_ = j3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fa() {
        this.name_ = DEFAULT_INSTANCE.name_;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void Ja() {
        this.version_ = DEFAULT_INSTANCE.version_;
    }

    private void Ka() {
        r1.l<t2> lVar = this.methods_;
        if (lVar.b0()) {
            return;
        }
        this.methods_ = k1.o9(lVar);
    }

    private void La() {
        r1.l<v2> lVar = this.mixins_;
        if (lVar.b0()) {
            return;
        }
        this.mixins_ = k1.o9(lVar);
    }

    private void Ma() {
        r1.l<d3> lVar = this.options_;
        if (lVar.b0()) {
            return;
        }
        this.options_ = k1.o9(lVar);
    }

    public static i Na() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ua(s3 value) {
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

    public static b Va() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b Wa(i prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static i Xa(InputStream input) throws IOException {
        return (i) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static i Ya(InputStream input, u0 extensionRegistry) throws IOException {
        return (i) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static i Za(u data) throws InvalidProtocolBufferException {
        return (i) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static i ab(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (i) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static i bb(z input) throws IOException {
        return (i) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static i cb(z input, u0 extensionRegistry) throws IOException {
        return (i) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static i db(InputStream input) throws IOException {
        return (i) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static i eb(InputStream input, u0 extensionRegistry) throws IOException {
        return (i) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static i fb(ByteBuffer data) throws InvalidProtocolBufferException {
        return (i) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static i gb(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (i) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static i hb(byte[] data) throws InvalidProtocolBufferException {
        return (i) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static i ib(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (i) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<i> jb() {
        return DEFAULT_INSTANCE.p2();
    }

    static void ka(i iVar, int i10) {
        iVar.syntax_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kb(int index) {
        Ka();
        this.methods_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lb(int index) {
        La();
        this.mixins_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mb(int index) {
        Ma();
        this.options_.remove(index);
    }

    static void na(i iVar) {
        iVar.syntax_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nb(int index, t2 value) {
        value.getClass();
        Ka();
        this.methods_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ob(int index, v2 value) {
        value.getClass();
        La();
        this.mixins_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pb(String value) {
        value.getClass();
        this.name_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qb(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.name_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rb(int index, d3 value) {
        value.getClass();
        Ma();
        this.options_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sb(s3 value) {
        value.getClass();
        this.sourceContext_ = value;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tb(b4 value) {
        this.syntax_ = value.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ua(Iterable<? extends t2> values) {
        Ka();
        a.AbstractC0915a.L8(values, this.methods_);
    }

    private void ub(int value) {
        this.syntax_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void va(Iterable<? extends v2> values) {
        La();
        a.AbstractC0915a.L8(values, this.mixins_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vb(String value) {
        value.getClass();
        this.version_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wa(Iterable<? extends d3> values) {
        Ma();
        a.AbstractC0915a.L8(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wb(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.version_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xa(int index, t2 value) {
        value.getClass();
        Ka();
        this.methods_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ya(t2 value) {
        value.getClass();
        Ka();
        this.methods_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void za(int index, v2 value) {
        value.getClass();
        La();
        this.mixins_.add(index, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public s3 A() {
        s3 s3Var = this.sourceContext_;
        return s3Var == null ? s3.U9() : s3Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public List<v2> B1() {
        return this.mixins_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public t2 G0(int index) {
        return this.methods_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public List<t2> G1() {
        return this.methods_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public int M0() {
        return this.mixins_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86850a[method.ordinal()]) {
            case 1:
                return new i();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004Ȉ\u0005ဉ\u0000\u0006\u001b\u0007\f", new Object[]{"bitField0_", "name_", "methods_", t2.class, "options_", d3.class, "version_", "sourceContext_", "mixins_", v2.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<i> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (i.class) {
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

    public u2 Oa(int index) {
        return this.methods_.get(index);
    }

    public List<? extends u2> Pa() {
        return this.methods_;
    }

    public w2 Qa(int index) {
        return this.mixins_.get(index);
    }

    public List<? extends w2> Ra() {
        return this.mixins_;
    }

    public e3 Sa(int index) {
        return this.options_.get(index);
    }

    public List<? extends e3> Ta() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public u a1() {
        return u.z(this.version_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public u b() {
        return u.z(this.name_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public int c1() {
        return this.methods_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public List<d3> e() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public d3 f(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public int g() {
        return this.options_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public String getName() {
        return this.name_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public String getVersion() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public b4 i() {
        b4 b4VarA = b4.a(this.syntax_);
        return b4VarA == null ? b4.UNRECOGNIZED : b4VarA;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public v2 o2(int index) {
        return this.mixins_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public int s() {
        return this.syntax_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j
    public boolean y() {
        return (this.bitField0_ & 1) != 0;
    }
}