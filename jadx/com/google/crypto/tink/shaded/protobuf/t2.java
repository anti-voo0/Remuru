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

/* JADX INFO: compiled from: Method.java */
/* JADX INFO: loaded from: classes5.dex */
public final class t2 extends k1<t2, b> implements u2 {
    private static final t2 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 6;
    private static volatile f3<t2> PARSER = null;
    public static final int REQUEST_STREAMING_FIELD_NUMBER = 3;
    public static final int REQUEST_TYPE_URL_FIELD_NUMBER = 2;
    public static final int RESPONSE_STREAMING_FIELD_NUMBER = 5;
    public static final int RESPONSE_TYPE_URL_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    private boolean requestStreaming_;
    private boolean responseStreaming_;
    private int syntax_;
    private String name_ = "";
    private String requestTypeUrl_ = "";
    private String responseTypeUrl_ = "";
    private r1.l<d3> options_ = j3.e();

    /* JADX INFO: compiled from: Method.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87114a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f87114a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87114a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87114a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87114a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87114a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87114a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87114a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Method.java */
    public static final class b extends k1.b<t2, b> implements u2 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9() {
            g9();
            ((t2) this.f86865b).ua();
            return this;
        }

        public b B9() {
            g9();
            t2.ea((t2) this.f86865b);
            return this;
        }

        public b C9(int index) {
            g9();
            ((t2) this.f86865b).Pa(index);
            return this;
        }

        public b D9(String value) {
            g9();
            ((t2) this.f86865b).Qa(value);
            return this;
        }

        public b E9(u value) {
            g9();
            ((t2) this.f86865b).Ra(value);
            return this;
        }

        public b F9(int index, d3.b builderForValue) {
            g9();
            ((t2) this.f86865b).Sa(index, (d3) builderForValue.build());
            return this;
        }

        public b G9(int index, d3 value) {
            g9();
            ((t2) this.f86865b).Sa(index, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public boolean H0() {
            return ((t2) this.f86865b).H0();
        }

        public b H9(boolean value) {
            g9();
            t2.ja((t2) this.f86865b, value);
            return this;
        }

        public b I9(String value) {
            g9();
            ((t2) this.f86865b).Ua(value);
            return this;
        }

        public b J9(u value) {
            g9();
            ((t2) this.f86865b).Va(value);
            return this;
        }

        public b K9(boolean value) {
            g9();
            t2.T9((t2) this.f86865b, value);
            return this;
        }

        public b L9(String value) {
            g9();
            ((t2) this.f86865b).Xa(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public String M1() {
            return ((t2) this.f86865b).M1();
        }

        public b M9(u value) {
            g9();
            ((t2) this.f86865b).Ya(value);
            return this;
        }

        public b N9(b4 value) {
            g9();
            ((t2) this.f86865b).Za(value);
            return this;
        }

        public b O9(int value) {
            g9();
            t2.ca((t2) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public String S1() {
            return ((t2) this.f86865b).S1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public u b() {
            return ((t2) this.f86865b).b();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public List<d3> e() {
            return Collections.unmodifiableList(((t2) this.f86865b).e());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public d3 f(int index) {
            return ((t2) this.f86865b).f(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public int g() {
            return ((t2) this.f86865b).g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public String getName() {
            return ((t2) this.f86865b).getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public b4 i() {
            return ((t2) this.f86865b).i();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public boolean n1() {
            return ((t2) this.f86865b).n1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public u q1() {
            return ((t2) this.f86865b).q1();
        }

        public b q9(Iterable<? extends d3> values) {
            g9();
            ((t2) this.f86865b).ma(values);
            return this;
        }

        public b r9(int index, d3.b builderForValue) {
            g9();
            ((t2) this.f86865b).na(index, (d3) builderForValue.build());
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public int s() {
            return ((t2) this.f86865b).s();
        }

        public b s9(int index, d3 value) {
            g9();
            ((t2) this.f86865b).na(index, value);
            return this;
        }

        public b t9(d3.b builderForValue) {
            g9();
            ((t2) this.f86865b).oa((d3) builderForValue.build());
            return this;
        }

        public b u9(d3 value) {
            g9();
            ((t2) this.f86865b).oa(value);
            return this;
        }

        public b v9() {
            g9();
            ((t2) this.f86865b).pa();
            return this;
        }

        public b w9() {
            g9();
            ((t2) this.f86865b).qa();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u2
        public u x0() {
            return ((t2) this.f86865b).x0();
        }

        public b x9() {
            g9();
            t2.ka((t2) this.f86865b);
            return this;
        }

        public b y9() {
            g9();
            ((t2) this.f86865b).sa();
            return this;
        }

        public b z9() {
            g9();
            t2.U9((t2) this.f86865b);
            return this;
        }

        private b() {
            super(t2.DEFAULT_INSTANCE);
        }
    }

    static {
        t2 t2Var = new t2();
        DEFAULT_INSTANCE = t2Var;
        k1.M9(t2.class, t2Var);
    }

    private t2() {
    }

    public static b Aa() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b Ba(t2 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static t2 Ca(InputStream input) throws IOException {
        return (t2) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static t2 Da(InputStream input, u0 extensionRegistry) throws IOException {
        return (t2) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static t2 Ea(u data) throws InvalidProtocolBufferException {
        return (t2) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static t2 Fa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (t2) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static t2 Ga(z input) throws IOException {
        return (t2) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static t2 Ha(z input, u0 extensionRegistry) throws IOException {
        return (t2) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static t2 Ia(InputStream input) throws IOException {
        return (t2) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static t2 Ja(InputStream input, u0 extensionRegistry) throws IOException {
        return (t2) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static t2 Ka(ByteBuffer data) throws InvalidProtocolBufferException {
        return (t2) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static t2 La(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (t2) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static t2 Ma(byte[] data) throws InvalidProtocolBufferException {
        return (t2) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static t2 Na(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (t2) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<t2> Oa() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Pa(int index) {
        wa();
        this.options_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Qa(String value) {
        value.getClass();
        this.name_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ra(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.name_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sa(int index, d3 value) {
        value.getClass();
        wa();
        this.options_.set(index, value);
    }

    static void T9(t2 t2Var, boolean z10) {
        t2Var.responseStreaming_ = z10;
    }

    private void Ta(boolean value) {
        this.requestStreaming_ = value;
    }

    static void U9(t2 t2Var) {
        t2Var.responseStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ua(String value) {
        value.getClass();
        this.requestTypeUrl_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Va(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.requestTypeUrl_ = value.z0(r1.f86999b);
    }

    private void Wa(boolean value) {
        this.responseStreaming_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Xa(String value) {
        value.getClass();
        this.responseTypeUrl_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ya(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.responseTypeUrl_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Za(b4 value) {
        this.syntax_ = value.getNumber();
    }

    private void ab(int value) {
        this.syntax_ = value;
    }

    static void ca(t2 t2Var, int i10) {
        t2Var.syntax_ = i10;
    }

    static void ea(t2 t2Var) {
        t2Var.syntax_ = 0;
    }

    static void ja(t2 t2Var, boolean z10) {
        t2Var.requestStreaming_ = z10;
    }

    static void ka(t2 t2Var) {
        t2Var.requestStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ma(Iterable<? extends d3> values) {
        wa();
        a.AbstractC0915a.L8(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void na(int index, d3 value) {
        value.getClass();
        wa();
        this.options_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oa(d3 value) {
        value.getClass();
        wa();
        this.options_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pa() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qa() {
        this.options_ = j3.e();
    }

    private void ra() {
        this.requestStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sa() {
        this.requestTypeUrl_ = DEFAULT_INSTANCE.requestTypeUrl_;
    }

    private void ta() {
        this.responseStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ua() {
        this.responseTypeUrl_ = DEFAULT_INSTANCE.responseTypeUrl_;
    }

    private void va() {
        this.syntax_ = 0;
    }

    private void wa() {
        r1.l<d3> lVar = this.options_;
        if (lVar.b0()) {
            return;
        }
        this.options_ = k1.o9(lVar);
    }

    public static t2 xa() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public boolean H0() {
        return this.requestStreaming_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public String M1() {
        return this.requestTypeUrl_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f87114a[method.ordinal()]) {
            case 1:
                return new t2();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004Ȉ\u0005\u0007\u0006\u001b\u0007\f", new Object[]{"name_", "requestTypeUrl_", "requestStreaming_", "responseTypeUrl_", "responseStreaming_", "options_", d3.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<t2> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (t2.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public String S1() {
        return this.responseTypeUrl_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public u b() {
        return u.z(this.name_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public List<d3> e() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public d3 f(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public int g() {
        return this.options_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public String getName() {
        return this.name_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public b4 i() {
        b4 b4VarA = b4.a(this.syntax_);
        return b4VarA == null ? b4.UNRECOGNIZED : b4VarA;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public boolean n1() {
        return this.responseStreaming_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public u q1() {
        return u.z(this.responseTypeUrl_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public int s() {
        return this.syntax_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.u2
    public u x0() {
        return u.z(this.requestTypeUrl_);
    }

    public e3 ya(int index) {
        return this.options_.get(index);
    }

    public List<? extends e3> za() {
        return this.options_;
    }
}