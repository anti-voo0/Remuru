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

/* JADX INFO: compiled from: Field.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends k1<y0, b> implements d1 {
    public static final int CARDINALITY_FIELD_NUMBER = 2;
    private static final y0 DEFAULT_INSTANCE;
    public static final int DEFAULT_VALUE_FIELD_NUMBER = 11;
    public static final int JSON_NAME_FIELD_NUMBER = 10;
    public static final int KIND_FIELD_NUMBER = 1;
    public static final int NAME_FIELD_NUMBER = 4;
    public static final int NUMBER_FIELD_NUMBER = 3;
    public static final int ONEOF_INDEX_FIELD_NUMBER = 7;
    public static final int OPTIONS_FIELD_NUMBER = 9;
    public static final int PACKED_FIELD_NUMBER = 8;
    private static volatile f3<y0> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 6;
    private int cardinality_;
    private int kind_;
    private int number_;
    private int oneofIndex_;
    private boolean packed_;
    private String name_ = "";
    private String typeUrl_ = "";
    private r1.l<d3> options_ = j3.e();
    private String jsonName_ = "";
    private String defaultValue_ = "";

    /* JADX INFO: compiled from: Field.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87200a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f87200a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87200a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87200a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87200a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87200a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87200a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87200a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Field.java */
    public static final class b extends k1.b<y0, b> implements d1 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9() {
            g9();
            y0.sa((y0) this.f86865b);
            return this;
        }

        public b B9() {
            g9();
            y0.X9((y0) this.f86865b);
            return this;
        }

        public b C9() {
            g9();
            ((y0) this.f86865b).Ea();
            return this;
        }

        public b D9() {
            g9();
            y0.Z9((y0) this.f86865b);
            return this;
        }

        public b E9() {
            g9();
            ((y0) this.f86865b).Ga();
            return this;
        }

        public b F9(int index) {
            g9();
            ((y0) this.f86865b).ab(index);
            return this;
        }

        public b G9(c value) {
            g9();
            ((y0) this.f86865b).bb(value);
            return this;
        }

        public b H9(int value) {
            g9();
            y0.oa((y0) this.f86865b, value);
            return this;
        }

        public b I9(String value) {
            g9();
            ((y0) this.f86865b).db(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public int J0() {
            return ((y0) this.f86865b).J0();
        }

        public b J9(u value) {
            g9();
            ((y0) this.f86865b).eb(value);
            return this;
        }

        public b K9(String value) {
            g9();
            ((y0) this.f86865b).fb(value);
            return this;
        }

        public b L9(u value) {
            g9();
            ((y0) this.f86865b).gb(value);
            return this;
        }

        public b M9(d value) {
            g9();
            ((y0) this.f86865b).hb(value);
            return this;
        }

        public b N9(int value) {
            g9();
            y0.Q9((y0) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public String O() {
            return ((y0) this.f86865b).O();
        }

        public b O9(String value) {
            g9();
            ((y0) this.f86865b).jb(value);
            return this;
        }

        public b P9(u value) {
            g9();
            ((y0) this.f86865b).kb(value);
            return this;
        }

        public b Q9(int value) {
            g9();
            y0.ra((y0) this.f86865b, value);
            return this;
        }

        public b R9(int value) {
            g9();
            y0.W9((y0) this.f86865b, value);
            return this;
        }

        public b S9(int index, d3.b builderForValue) {
            g9();
            ((y0) this.f86865b).nb(index, (d3) builderForValue.build());
            return this;
        }

        public b T9(int index, d3 value) {
            g9();
            ((y0) this.f86865b).nb(index, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public d U() {
            return ((y0) this.f86865b).U();
        }

        public b U9(boolean value) {
            g9();
            y0.Y9((y0) this.f86865b, value);
            return this;
        }

        public b V9(String value) {
            g9();
            ((y0) this.f86865b).pb(value);
            return this;
        }

        public b W9(u value) {
            g9();
            ((y0) this.f86865b).qb(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public u b() {
            return ((y0) this.f86865b).b();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public u c0() {
            return ((y0) this.f86865b).c0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public int d0() {
            return ((y0) this.f86865b).d0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public List<d3> e() {
            return Collections.unmodifiableList(((y0) this.f86865b).e());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public d3 f(int index) {
            return ((y0) this.f86865b).f(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public int g() {
            return ((y0) this.f86865b).g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public String getName() {
            return ((y0) this.f86865b).getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public int getNumber() {
            return ((y0) this.f86865b).getNumber();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public int i2() {
            return ((y0) this.f86865b).i2();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public boolean k0() {
            return ((y0) this.f86865b).k0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public u q() {
            return ((y0) this.f86865b).q();
        }

        public b q9(Iterable<? extends d3> values) {
            g9();
            ((y0) this.f86865b).ua(values);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public String r() {
            return ((y0) this.f86865b).r();
        }

        public b r9(int index, d3.b builderForValue) {
            g9();
            ((y0) this.f86865b).va(index, (d3) builderForValue.build());
            return this;
        }

        public b s9(int index, d3 value) {
            g9();
            ((y0) this.f86865b).va(index, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public String t0() {
            return ((y0) this.f86865b).t0();
        }

        public b t9(d3.b builderForValue) {
            g9();
            ((y0) this.f86865b).wa((d3) builderForValue.build());
            return this;
        }

        public b u9(d3 value) {
            g9();
            ((y0) this.f86865b).wa(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public u v0() {
            return ((y0) this.f86865b).v0();
        }

        public b v9() {
            g9();
            y0.qa((y0) this.f86865b);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d1
        public c w1() {
            return ((y0) this.f86865b).w1();
        }

        public b w9() {
            g9();
            ((y0) this.f86865b).ya();
            return this;
        }

        public b x9() {
            g9();
            ((y0) this.f86865b).za();
            return this;
        }

        public b y9() {
            g9();
            y0.ma((y0) this.f86865b);
            return this;
        }

        public b z9() {
            g9();
            ((y0) this.f86865b).Ba();
            return this;
        }

        private b() {
            super(y0.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Field.java */
    public enum c implements r1.c {
        CARDINALITY_UNKNOWN(0),
        CARDINALITY_OPTIONAL(1),
        CARDINALITY_REQUIRED(2),
        CARDINALITY_REPEATED(3),
        UNRECOGNIZED(-1);

        public static final int CARDINALITY_OPTIONAL_VALUE = 1;
        public static final int CARDINALITY_REPEATED_VALUE = 3;
        public static final int CARDINALITY_REQUIRED_VALUE = 2;
        public static final int CARDINALITY_UNKNOWN_VALUE = 0;
        private static final r1.d<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: Field.java */
        class a implements r1.d<c> {
            a() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c a(int number) {
                return c.a(number);
            }
        }

        /* JADX INFO: compiled from: Field.java */
        private static final class b implements r1.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final r1.e f87201a = new b();

            private b() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.e
            public boolean a(int number) {
                return c.a(number) != null;
            }
        }

        c(int value) {
            this.value = value;
        }

        public static c a(int value) {
            if (value == 0) {
                return CARDINALITY_UNKNOWN;
            }
            if (value == 1) {
                return CARDINALITY_OPTIONAL;
            }
            if (value == 2) {
                return CARDINALITY_REQUIRED;
            }
            if (value != 3) {
                return null;
            }
            return CARDINALITY_REPEATED;
        }

        public static r1.d<c> b() {
            return internalValueMap;
        }

        public static r1.e c() {
            return b.f87201a;
        }

        @Deprecated
        public static c d(int value) {
            return a(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    /* JADX INFO: compiled from: Field.java */
    public enum d implements r1.c {
        TYPE_UNKNOWN(0),
        TYPE_DOUBLE(1),
        TYPE_FLOAT(2),
        TYPE_INT64(3),
        TYPE_UINT64(4),
        TYPE_INT32(5),
        TYPE_FIXED64(6),
        TYPE_FIXED32(7),
        TYPE_BOOL(8),
        TYPE_STRING(9),
        TYPE_GROUP(10),
        TYPE_MESSAGE(11),
        TYPE_BYTES(12),
        TYPE_UINT32(13),
        TYPE_ENUM(14),
        TYPE_SFIXED32(15),
        TYPE_SFIXED64(16),
        TYPE_SINT32(17),
        TYPE_SINT64(18),
        UNRECOGNIZED(-1);

        public static final int TYPE_BOOL_VALUE = 8;
        public static final int TYPE_BYTES_VALUE = 12;
        public static final int TYPE_DOUBLE_VALUE = 1;
        public static final int TYPE_ENUM_VALUE = 14;
        public static final int TYPE_FIXED32_VALUE = 7;
        public static final int TYPE_FIXED64_VALUE = 6;
        public static final int TYPE_FLOAT_VALUE = 2;
        public static final int TYPE_GROUP_VALUE = 10;
        public static final int TYPE_INT32_VALUE = 5;
        public static final int TYPE_INT64_VALUE = 3;
        public static final int TYPE_MESSAGE_VALUE = 11;
        public static final int TYPE_SFIXED32_VALUE = 15;
        public static final int TYPE_SFIXED64_VALUE = 16;
        public static final int TYPE_SINT32_VALUE = 17;
        public static final int TYPE_SINT64_VALUE = 18;
        public static final int TYPE_STRING_VALUE = 9;
        public static final int TYPE_UINT32_VALUE = 13;
        public static final int TYPE_UINT64_VALUE = 4;
        public static final int TYPE_UNKNOWN_VALUE = 0;
        private static final r1.d<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: Field.java */
        class a implements r1.d<d> {
            a() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d a(int number) {
                return d.a(number);
            }
        }

        /* JADX INFO: compiled from: Field.java */
        private static final class b implements r1.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final r1.e f87202a = new b();

            private b() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.e
            public boolean a(int number) {
                return d.a(number) != null;
            }
        }

        d(int value) {
            this.value = value;
        }

        public static d a(int value) {
            switch (value) {
                case 0:
                    return TYPE_UNKNOWN;
                case 1:
                    return TYPE_DOUBLE;
                case 2:
                    return TYPE_FLOAT;
                case 3:
                    return TYPE_INT64;
                case 4:
                    return TYPE_UINT64;
                case 5:
                    return TYPE_INT32;
                case 6:
                    return TYPE_FIXED64;
                case 7:
                    return TYPE_FIXED32;
                case 8:
                    return TYPE_BOOL;
                case 9:
                    return TYPE_STRING;
                case 10:
                    return TYPE_GROUP;
                case 11:
                    return TYPE_MESSAGE;
                case 12:
                    return TYPE_BYTES;
                case 13:
                    return TYPE_UINT32;
                case 14:
                    return TYPE_ENUM;
                case 15:
                    return TYPE_SFIXED32;
                case 16:
                    return TYPE_SFIXED64;
                case 17:
                    return TYPE_SINT32;
                case 18:
                    return TYPE_SINT64;
                default:
                    return null;
            }
        }

        public static r1.d<d> b() {
            return internalValueMap;
        }

        public static r1.e c() {
            return b.f87202a;
        }

        @Deprecated
        public static d d(int value) {
            return a(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    static {
        y0 y0Var = new y0();
        DEFAULT_INSTANCE = y0Var;
        k1.M9(y0.class, y0Var);
    }

    private y0() {
    }

    private void Aa() {
        this.kind_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ba() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    private void Ca() {
        this.number_ = 0;
    }

    private void Da() {
        this.oneofIndex_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ea() {
        this.options_ = j3.e();
    }

    private void Fa() {
        this.packed_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ga() {
        this.typeUrl_ = DEFAULT_INSTANCE.typeUrl_;
    }

    private void Ha() {
        r1.l<d3> lVar = this.options_;
        if (lVar.b0()) {
            return;
        }
        this.options_ = k1.o9(lVar);
    }

    public static y0 Ia() {
        return DEFAULT_INSTANCE;
    }

    public static b La() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b Ma(y0 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static y0 Na(InputStream input) throws IOException {
        return (y0) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static y0 Oa(InputStream input, u0 extensionRegistry) throws IOException {
        return (y0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static y0 Pa(u data) throws InvalidProtocolBufferException {
        return (y0) k1.w9(DEFAULT_INSTANCE, data);
    }

    static void Q9(y0 y0Var, int i10) {
        y0Var.kind_ = i10;
    }

    public static y0 Qa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (y0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static y0 Ra(z input) throws IOException {
        return (y0) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static y0 Sa(z input, u0 extensionRegistry) throws IOException {
        return (y0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static y0 Ta(InputStream input) throws IOException {
        return (y0) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static y0 Ua(InputStream input, u0 extensionRegistry) throws IOException {
        return (y0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static y0 Va(ByteBuffer data) throws InvalidProtocolBufferException {
        return (y0) k1.C9(DEFAULT_INSTANCE, data);
    }

    static void W9(y0 y0Var, int i10) {
        y0Var.oneofIndex_ = i10;
    }

    public static y0 Wa(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (y0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    static void X9(y0 y0Var) {
        y0Var.oneofIndex_ = 0;
    }

    public static y0 Xa(byte[] data) throws InvalidProtocolBufferException {
        return (y0) k1.E9(DEFAULT_INSTANCE, data);
    }

    static void Y9(y0 y0Var, boolean z10) {
        y0Var.packed_ = z10;
    }

    public static y0 Ya(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (y0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    static void Z9(y0 y0Var) {
        y0Var.packed_ = false;
    }

    public static f3<y0> Za() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ab(int index) {
        Ha();
        this.options_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bb(c value) {
        this.cardinality_ = value.getNumber();
    }

    private void cb(int value) {
        this.cardinality_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void db(String value) {
        value.getClass();
        this.defaultValue_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.defaultValue_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fb(String value) {
        value.getClass();
        this.jsonName_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.jsonName_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hb(d value) {
        this.kind_ = value.getNumber();
    }

    private void ib(int value) {
        this.kind_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jb(String value) {
        value.getClass();
        this.name_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kb(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.name_ = value.z0(r1.f86999b);
    }

    private void lb(int value) {
        this.number_ = value;
    }

    static void ma(y0 y0Var) {
        y0Var.kind_ = 0;
    }

    private void mb(int value) {
        this.oneofIndex_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nb(int index, d3 value) {
        value.getClass();
        Ha();
        this.options_.set(index, value);
    }

    static void oa(y0 y0Var, int i10) {
        y0Var.cardinality_ = i10;
    }

    private void ob(boolean value) {
        this.packed_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pb(String value) {
        value.getClass();
        this.typeUrl_ = value;
    }

    static void qa(y0 y0Var) {
        y0Var.cardinality_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qb(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.typeUrl_ = value.z0(r1.f86999b);
    }

    static void ra(y0 y0Var, int i10) {
        y0Var.number_ = i10;
    }

    static void sa(y0 y0Var) {
        y0Var.number_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ua(Iterable<? extends d3> values) {
        Ha();
        a.AbstractC0915a.L8(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void va(int index, d3 value) {
        value.getClass();
        Ha();
        this.options_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wa(d3 value) {
        value.getClass();
        Ha();
        this.options_.add(value);
    }

    private void xa() {
        this.cardinality_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ya() {
        this.defaultValue_ = DEFAULT_INSTANCE.defaultValue_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void za() {
        this.jsonName_ = DEFAULT_INSTANCE.jsonName_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int J0() {
        return this.cardinality_;
    }

    public e3 Ja(int index) {
        return this.options_.get(index);
    }

    public List<? extends e3> Ka() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public String O() {
        return this.defaultValue_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f87200a[method.ordinal()]) {
            case 1:
                return new y0();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\u000b\n\u0000\u0001\u0000\u0001\f\u0002\f\u0003\u0004\u0004Ȉ\u0006Ȉ\u0007\u0004\b\u0007\t\u001b\nȈ\u000bȈ", new Object[]{"kind_", "cardinality_", "number_", "name_", "typeUrl_", "oneofIndex_", "packed_", "options_", d3.class, "jsonName_", "defaultValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<y0> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (y0.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public d U() {
        d dVarA = d.a(this.kind_);
        return dVarA == null ? d.UNRECOGNIZED : dVarA;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public u b() {
        return u.z(this.name_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public u c0() {
        return u.z(this.defaultValue_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int d0() {
        return this.oneofIndex_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public List<d3> e() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public d3 f(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int g() {
        return this.options_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public String getName() {
        return this.name_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int getNumber() {
        return this.number_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int i2() {
        return this.kind_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public boolean k0() {
        return this.packed_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public u q() {
        return u.z(this.typeUrl_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public String r() {
        return this.typeUrl_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public String t0() {
        return this.jsonName_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public u v0() {
        return u.z(this.jsonName_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public c w1() {
        c cVarA = c.a(this.cardinality_);
        return cVarA == null ? c.UNRECOGNIZED : cVarA;
    }
}