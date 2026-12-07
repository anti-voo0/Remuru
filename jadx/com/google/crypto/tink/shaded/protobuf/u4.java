package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.d2;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.x3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Value.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u4 extends k1<u4, b> implements v4 {
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    private static final u4 DEFAULT_INSTANCE;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    private static volatile f3<u4> PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    private int kindCase_ = 0;
    private Object kind_;

    /* JADX INFO: compiled from: Value.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87162a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f87162a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87162a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87162a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87162a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87162a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87162a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87162a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Value.java */
    public static final class b extends k1.b<u4, b> implements v4 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(d2.b builderForValue) {
            g9();
            ((u4) this.f86865b).Ha(builderForValue.build());
            return this;
        }

        public b B9(d2 value) {
            g9();
            ((u4) this.f86865b).Ha(value);
            return this;
        }

        public b C9(b3 value) {
            g9();
            ((u4) this.f86865b).Ia(value);
            return this;
        }

        public b D9(int value) {
            g9();
            ((u4) this.f86865b).Ja(value);
            return this;
        }

        public b E9(double value) {
            g9();
            ((u4) this.f86865b).Ka(value);
            return this;
        }

        public b F9(String value) {
            g9();
            ((u4) this.f86865b).La(value);
            return this;
        }

        public b G9(u value) {
            g9();
            ((u4) this.f86865b).Ma(value);
            return this;
        }

        public b H9(x3.b builderForValue) {
            g9();
            ((u4) this.f86865b).Na(builderForValue.build());
            return this;
        }

        public b I9(x3 value) {
            g9();
            ((u4) this.f86865b).Na(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public boolean O0() {
            return ((u4) this.f86865b).O0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public u P1() {
            return ((u4) this.f86865b).P1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public d2 Q0() {
            return ((u4) this.f86865b).Q0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public x3 Q1() {
            return ((u4) this.f86865b).Q1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public c R1() {
            return ((u4) this.f86865b).R1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public boolean T6() {
            return ((u4) this.f86865b).T6();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public double c2() {
            return ((u4) this.f86865b).c2();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public boolean c8() {
            return ((u4) this.f86865b).c8();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public boolean e1() {
            return ((u4) this.f86865b).e1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public int i1() {
            return ((u4) this.f86865b).i1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public b3 j1() {
            return ((u4) this.f86865b).j1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public boolean j2() {
            return ((u4) this.f86865b).j2();
        }

        public b q9() {
            g9();
            ((u4) this.f86865b).ha();
            return this;
        }

        public b r9() {
            g9();
            ((u4) this.f86865b).ia();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public String s0() {
            return ((u4) this.f86865b).s0();
        }

        public b s9() {
            g9();
            ((u4) this.f86865b).ja();
            return this;
        }

        public b t9() {
            g9();
            ((u4) this.f86865b).ka();
            return this;
        }

        public b u9() {
            g9();
            ((u4) this.f86865b).la();
            return this;
        }

        public b v9() {
            g9();
            ((u4) this.f86865b).ma();
            return this;
        }

        public b w9() {
            g9();
            ((u4) this.f86865b).na();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public boolean x4() {
            return ((u4) this.f86865b).x4();
        }

        public b x9(d2 value) {
            g9();
            ((u4) this.f86865b).pa(value);
            return this;
        }

        public b y9(x3 value) {
            g9();
            ((u4) this.f86865b).qa(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.v4
        public boolean z0() {
            return ((u4) this.f86865b).z0();
        }

        public b z9(boolean value) {
            g9();
            ((u4) this.f86865b).Ga(value);
            return this;
        }

        private b() {
            super(u4.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Value.java */
    public enum c {
        NULL_VALUE(1),
        NUMBER_VALUE(2),
        STRING_VALUE(3),
        BOOL_VALUE(4),
        STRUCT_VALUE(5),
        LIST_VALUE(6),
        KIND_NOT_SET(0);

        private final int value;

        c(int value) {
            this.value = value;
        }

        public static c a(int value) {
            switch (value) {
                case 0:
                    return KIND_NOT_SET;
                case 1:
                    return NULL_VALUE;
                case 2:
                    return NUMBER_VALUE;
                case 3:
                    return STRING_VALUE;
                case 4:
                    return BOOL_VALUE;
                case 5:
                    return STRUCT_VALUE;
                case 6:
                    return LIST_VALUE;
                default:
                    return null;
            }
        }

        @Deprecated
        public static c b(int value) {
            return a(value);
        }

        public int getNumber() {
            return this.value;
        }
    }

    static {
        u4 u4Var = new u4();
        DEFAULT_INSTANCE = u4Var;
        k1.M9(u4.class, u4Var);
    }

    private u4() {
    }

    public static u4 Aa(InputStream input, u0 extensionRegistry) throws IOException {
        return (u4) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u4 Ba(ByteBuffer data) throws InvalidProtocolBufferException {
        return (u4) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static u4 Ca(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (u4) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u4 Da(byte[] data) throws InvalidProtocolBufferException {
        return (u4) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static u4 Ea(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (u4) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<u4> Fa() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ga(boolean value) {
        this.kindCase_ = 4;
        this.kind_ = Boolean.valueOf(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ha(d2 value) {
        value.getClass();
        this.kind_ = value;
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ia(b3 value) {
        this.kind_ = Integer.valueOf(value.getNumber());
        this.kindCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ja(int value) {
        this.kindCase_ = 1;
        this.kind_ = Integer.valueOf(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ka(double value) {
        this.kindCase_ = 2;
        this.kind_ = Double.valueOf(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void La(String value) {
        value.getClass();
        this.kindCase_ = 3;
        this.kind_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ma(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.kind_ = value.z0(r1.f86999b);
        this.kindCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Na(x3 value) {
        value.getClass();
        this.kind_ = value;
        this.kindCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ha() {
        if (this.kindCase_ == 4) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ia() {
        this.kindCase_ = 0;
        this.kind_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ja() {
        if (this.kindCase_ == 6) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ka() {
        if (this.kindCase_ == 1) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void la() {
        if (this.kindCase_ == 2) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ma() {
        if (this.kindCase_ == 3) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void na() {
        if (this.kindCase_ == 5) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    public static u4 oa() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pa(d2 value) {
        value.getClass();
        if (this.kindCase_ != 6 || this.kind_ == d2.ba()) {
            this.kind_ = value;
        } else {
            d2.b bVarFa = d2.fa((d2) this.kind_);
            bVarFa.l9(value);
            this.kind_ = bVarFa.J1();
        }
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qa(x3 value) {
        value.getClass();
        if (this.kindCase_ != 5 || this.kind_ == x3.R9()) {
            this.kind_ = value;
        } else {
            x3.b bVarW9 = x3.W9((x3) this.kind_);
            bVarW9.l9(value);
            this.kind_ = bVarW9.J1();
        }
        this.kindCase_ = 5;
    }

    public static b ra() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b sa(u4 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static u4 ta(InputStream input) throws IOException {
        return (u4) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static u4 ua(InputStream input, u0 extensionRegistry) throws IOException {
        return (u4) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u4 va(u data) throws InvalidProtocolBufferException {
        return (u4) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static u4 wa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (u4) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static u4 xa(z input) throws IOException {
        return (u4) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static u4 ya(z input, u0 extensionRegistry) throws IOException {
        return (u4) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static u4 za(InputStream input) throws IOException {
        return (u4) k1.A9(DEFAULT_INSTANCE, input);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public boolean O0() {
        return this.kindCase_ == 5;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f87162a[method.ordinal()]) {
            case 1:
                return new u4();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"kind_", "kindCase_", x3.class, d2.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<u4> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (u4.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public u P1() {
        return u.z(this.kindCase_ == 3 ? (String) this.kind_ : "");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public d2 Q0() {
        return this.kindCase_ == 6 ? (d2) this.kind_ : d2.ba();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public x3 Q1() {
        return this.kindCase_ == 5 ? (x3) this.kind_ : x3.R9();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public c R1() {
        return c.a(this.kindCase_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public boolean T6() {
        return this.kindCase_ == 1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public double c2() {
        if (this.kindCase_ == 2) {
            return ((Double) this.kind_).doubleValue();
        }
        return 0.0d;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public boolean c8() {
        return this.kindCase_ == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public boolean e1() {
        return this.kindCase_ == 6;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public int i1() {
        if (this.kindCase_ == 1) {
            return ((Integer) this.kind_).intValue();
        }
        return 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public b3 j1() {
        if (this.kindCase_ != 1) {
            return b3.NULL_VALUE;
        }
        b3 b3VarA = b3.a(((Integer) this.kind_).intValue());
        return b3VarA == null ? b3.UNRECOGNIZED : b3VarA;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public boolean j2() {
        if (this.kindCase_ == 4) {
            return ((Boolean) this.kind_).booleanValue();
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public String s0() {
        return this.kindCase_ == 3 ? (String) this.kind_ : "";
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public boolean x4() {
        return this.kindCase_ == 4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v4
    public boolean z0() {
        return this.kindCase_ == 3;
    }
}