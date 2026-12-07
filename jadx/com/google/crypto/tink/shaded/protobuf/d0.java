package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.r1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DescriptorProtos.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 {

    /* JADX INFO: compiled from: DescriptorProtos.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86785a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86785a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86785a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86785a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86785a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86785a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86785a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86785a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class a0 extends k1.e<a0, a> implements b0 {
        public static final int CC_ENABLE_ARENAS_FIELD_NUMBER = 31;
        public static final int CC_GENERIC_SERVICES_FIELD_NUMBER = 16;
        public static final int CSHARP_NAMESPACE_FIELD_NUMBER = 37;
        private static final a0 DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 23;
        public static final int FEATURES_FIELD_NUMBER = 50;
        public static final int GO_PACKAGE_FIELD_NUMBER = 11;
        public static final int JAVA_GENERATE_EQUALS_AND_HASH_FIELD_NUMBER = 20;
        public static final int JAVA_GENERIC_SERVICES_FIELD_NUMBER = 17;
        public static final int JAVA_MULTIPLE_FILES_FIELD_NUMBER = 10;
        public static final int JAVA_OUTER_CLASSNAME_FIELD_NUMBER = 8;
        public static final int JAVA_PACKAGE_FIELD_NUMBER = 1;
        public static final int JAVA_STRING_CHECK_UTF8_FIELD_NUMBER = 27;
        public static final int OBJC_CLASS_PREFIX_FIELD_NUMBER = 36;
        public static final int OPTIMIZE_FOR_FIELD_NUMBER = 9;
        private static volatile f3<a0> PARSER = null;
        public static final int PHP_CLASS_PREFIX_FIELD_NUMBER = 40;
        public static final int PHP_METADATA_NAMESPACE_FIELD_NUMBER = 44;
        public static final int PHP_NAMESPACE_FIELD_NUMBER = 41;
        public static final int PY_GENERIC_SERVICES_FIELD_NUMBER = 18;
        public static final int RUBY_PACKAGE_FIELD_NUMBER = 45;
        public static final int SWIFT_PREFIX_FIELD_NUMBER = 39;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean ccGenericServices_;
        private boolean deprecated_;
        private o features_;
        private boolean javaGenerateEqualsAndHash_;
        private boolean javaGenericServices_;
        private boolean javaMultipleFiles_;
        private boolean javaStringCheckUtf8_;
        private boolean pyGenericServices_;
        private byte memoizedIsInitialized = 2;
        private String javaPackage_ = "";
        private String javaOuterClassname_ = "";
        private int optimizeFor_ = 1;
        private String goPackage_ = "";
        private boolean ccEnableArenas_ = true;
        private String objcClassPrefix_ = "";
        private String csharpNamespace_ = "";
        private String swiftPrefix_ = "";
        private String phpClassPrefix_ = "";
        private String phpNamespace_ = "";
        private String phpMetadataNamespace_ = "";
        private String rubyPackage_ = "";
        private r1.l<u0> uninterpretedOption_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.d<a0, a> implements b0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, u0 value) {
                g9();
                ((a0) this.f86865b).kb(index, value);
                return this;
            }

            public a Aa(boolean value) {
                g9();
                ((a0) this.f86865b).Bc(value);
                return this;
            }

            public a B9(u0.a builderForValue) {
                g9();
                ((a0) this.f86865b).lb(builderForValue.build());
                return this;
            }

            public a Ba(String value) {
                g9();
                ((a0) this.f86865b).Cc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public String C6() {
                return ((a0) this.f86865b).C6();
            }

            public a C9(u0 value) {
                g9();
                ((a0) this.f86865b).lb(value);
                return this;
            }

            public a Ca(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((a0) this.f86865b).Dc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public String D7() {
                return ((a0) this.f86865b).D7();
            }

            public a D9() {
                g9();
                ((a0) this.f86865b).mb();
                return this;
            }

            public a Da(String value) {
                g9();
                ((a0) this.f86865b).Ec(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public com.google.crypto.tink.shaded.protobuf.u E7() {
                return ((a0) this.f86865b).E7();
            }

            public a E9() {
                g9();
                ((a0) this.f86865b).nb();
                return this;
            }

            public a Ea(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((a0) this.f86865b).Fc(value);
                return this;
            }

            public a F9() {
                g9();
                ((a0) this.f86865b).ob();
                return this;
            }

            public a Fa(int index, u0.a builderForValue) {
                g9();
                ((a0) this.f86865b).Gc(index, builderForValue.build());
                return this;
            }

            public a G9() {
                g9();
                ((a0) this.f86865b).pb();
                return this;
            }

            public a Ga(int index, u0 value) {
                g9();
                ((a0) this.f86865b).Gc(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            @Deprecated
            public boolean H8() {
                return ((a0) this.f86865b).H8();
            }

            public a H9() {
                g9();
                ((a0) this.f86865b).qb();
                return this;
            }

            public a I9() {
                g9();
                ((a0) this.f86865b).rb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean J4() {
                return ((a0) this.f86865b).J4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean J8() {
                return ((a0) this.f86865b).J8();
            }

            @Deprecated
            public a J9() {
                g9();
                ((a0) this.f86865b).sb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean K7() {
                return ((a0) this.f86865b).K7();
            }

            public a K9() {
                g9();
                ((a0) this.f86865b).tb();
                return this;
            }

            public a L9() {
                g9();
                ((a0) this.f86865b).ub();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean M4() {
                return ((a0) this.f86865b).M4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean M7() {
                return ((a0) this.f86865b).M7();
            }

            public a M9() {
                g9();
                ((a0) this.f86865b).vb();
                return this;
            }

            public a N9() {
                g9();
                ((a0) this.f86865b).wb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public com.google.crypto.tink.shaded.protobuf.u O4() {
                return ((a0) this.f86865b).O4();
            }

            public a O9() {
                g9();
                ((a0) this.f86865b).xb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean P2() {
                return ((a0) this.f86865b).P2();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean P7() {
                return ((a0) this.f86865b).P7();
            }

            public a P9() {
                g9();
                ((a0) this.f86865b).yb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public String Q5() {
                return ((a0) this.f86865b).Q5();
            }

            public a Q9() {
                g9();
                ((a0) this.f86865b).zb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean R4() {
                return ((a0) this.f86865b).R4();
            }

            public a R9() {
                g9();
                ((a0) this.f86865b).Ab();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean S4() {
                return ((a0) this.f86865b).S4();
            }

            public a S9() {
                g9();
                ((a0) this.f86865b).Bb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public String T2() {
                return ((a0) this.f86865b).T2();
            }

            public a T9() {
                g9();
                ((a0) this.f86865b).Cb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public String U4() {
                return ((a0) this.f86865b).U4();
            }

            public a U9() {
                g9();
                ((a0) this.f86865b).Db();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public com.google.crypto.tink.shaded.protobuf.u V4() {
                return ((a0) this.f86865b).V4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean V5() {
                return ((a0) this.f86865b).V5();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public String V7() {
                return ((a0) this.f86865b).V7();
            }

            public a V9() {
                g9();
                ((a0) this.f86865b).Eb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean W2() {
                return ((a0) this.f86865b).W2();
            }

            public a W9() {
                g9();
                ((a0) this.f86865b).Fb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean X7() {
                return ((a0) this.f86865b).X7();
            }

            public a X9() {
                g9();
                ((a0) this.f86865b).Gb();
                return this;
            }

            public a Y9(o value) {
                g9();
                ((a0) this.f86865b).Lb(value);
                return this;
            }

            public a Z9(int index) {
                g9();
                ((a0) this.f86865b).bc(index);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean a3() {
                return ((a0) this.f86865b).a3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public com.google.crypto.tink.shaded.protobuf.u a8() {
                return ((a0) this.f86865b).a8();
            }

            public a aa(boolean value) {
                g9();
                ((a0) this.f86865b).cc(value);
                return this;
            }

            public a ba(boolean value) {
                g9();
                ((a0) this.f86865b).dc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public String c6() {
                return ((a0) this.f86865b).c6();
            }

            public a ca(String value) {
                g9();
                ((a0) this.f86865b).ec(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean d7() {
                return ((a0) this.f86865b).d7();
            }

            public a da(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((a0) this.f86865b).fc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public com.google.crypto.tink.shaded.protobuf.u e6() {
                return ((a0) this.f86865b).e6();
            }

            public a ea(boolean value) {
                g9();
                ((a0) this.f86865b).gc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean f8() {
                return ((a0) this.f86865b).f8();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a fa(o.a builderForValue) {
                g9();
                ((a0) this.f86865b).hc((o) builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean g6() {
                return ((a0) this.f86865b).g6();
            }

            public a ga(o value) {
                g9();
                ((a0) this.f86865b).hc(value);
                return this;
            }

            public a ha(String value) {
                g9();
                ((a0) this.f86865b).ic(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean i3() {
                return ((a0) this.f86865b).i3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean i5() {
                return ((a0) this.f86865b).i5();
            }

            public a ia(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((a0) this.f86865b).jc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean j() {
                return ((a0) this.f86865b).j();
            }

            @Deprecated
            public a ja(boolean value) {
                g9();
                ((a0) this.f86865b).kc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public o k() {
                return ((a0) this.f86865b).k();
            }

            public a ka(boolean value) {
                g9();
                ((a0) this.f86865b).lc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public List<u0> l() {
                return Collections.unmodifiableList(((a0) this.f86865b).l());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public String l6() {
                return ((a0) this.f86865b).l6();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean l8() {
                return ((a0) this.f86865b).l8();
            }

            public a la(boolean value) {
                g9();
                ((a0) this.f86865b).mc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public com.google.crypto.tink.shaded.protobuf.u m3() {
                return ((a0) this.f86865b).m3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean m8() {
                return ((a0) this.f86865b).m8();
            }

            public a ma(String value) {
                g9();
                ((a0) this.f86865b).nc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public u0 n(int index) {
                return ((a0) this.f86865b).n(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean n3() {
                return ((a0) this.f86865b).n3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean n5() {
                return ((a0) this.f86865b).n5();
            }

            public a na(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((a0) this.f86865b).oc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public int o() {
                return ((a0) this.f86865b).o();
            }

            public a oa(String value) {
                g9();
                ((a0) this.f86865b).pc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public com.google.crypto.tink.shaded.protobuf.u p8() {
                return ((a0) this.f86865b).p8();
            }

            public a pa(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((a0) this.f86865b).qc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public b q2() {
                return ((a0) this.f86865b).q2();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            @Deprecated
            public boolean q8() {
                return ((a0) this.f86865b).q8();
            }

            public a qa(boolean value) {
                g9();
                ((a0) this.f86865b).rc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean r4() {
                return ((a0) this.f86865b).r4();
            }

            public a ra(String value) {
                g9();
                ((a0) this.f86865b).sc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public String s7() {
                return ((a0) this.f86865b).s7();
            }

            public a sa(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((a0) this.f86865b).tc(value);
                return this;
            }

            public a ta(b value) {
                g9();
                ((a0) this.f86865b).uc(value);
                return this;
            }

            public a ua(String value) {
                g9();
                ((a0) this.f86865b).vc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean v() {
                return ((a0) this.f86865b).v();
            }

            public a va(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((a0) this.f86865b).wc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public boolean w() {
                return ((a0) this.f86865b).w();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public com.google.crypto.tink.shaded.protobuf.u w2() {
                return ((a0) this.f86865b).w2();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public String w5() {
                return ((a0) this.f86865b).w5();
            }

            public a wa(String value) {
                g9();
                ((a0) this.f86865b).xc(value);
                return this;
            }

            public a xa(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((a0) this.f86865b).yc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public com.google.crypto.tink.shaded.protobuf.u y2() {
                return ((a0) this.f86865b).y2();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
            public com.google.crypto.tink.shaded.protobuf.u y3() {
                return ((a0) this.f86865b).y3();
            }

            public a y9(Iterable<? extends u0> values) {
                g9();
                ((a0) this.f86865b).jb(values);
                return this;
            }

            public a ya(String value) {
                g9();
                ((a0) this.f86865b).zc(value);
                return this;
            }

            public a z9(int index, u0.a builderForValue) {
                g9();
                ((a0) this.f86865b).kb(index, builderForValue.build());
                return this;
            }

            public a za(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((a0) this.f86865b).Ac(value);
                return this;
            }

            private a() {
                super(a0.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum b implements r1.c {
            SPEED(1),
            CODE_SIZE(2),
            LITE_RUNTIME(3);

            public static final int CODE_SIZE_VALUE = 2;
            public static final int LITE_RUNTIME_VALUE = 3;
            public static final int SPEED_VALUE = 1;
            private static final r1.d<b> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<b> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public b a(int number) {
                    return b.a(number);
                }
            }

            /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$a0$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class C0917b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86786a = new C0917b();

                private C0917b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return b.a(number) != null;
                }
            }

            b(int value) {
                this.value = value;
            }

            public static b a(int value) {
                if (value == 1) {
                    return SPEED;
                }
                if (value == 2) {
                    return CODE_SIZE;
                }
                if (value != 3) {
                    return null;
                }
                return LITE_RUNTIME;
            }

            public static r1.d<b> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return C0917b.f86786a;
            }

            @Deprecated
            public static b d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            a0 a0Var = new a0();
            DEFAULT_INSTANCE = a0Var;
            k1.M9(a0.class, a0Var);
        }

        private a0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ab() {
            this.bitField0_ &= -32769;
            this.phpClassPrefix_ = DEFAULT_INSTANCE.phpClassPrefix_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ac(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.phpNamespace_ = value.z0(r1.f86999b);
            this.bitField0_ |= 65536;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Bb() {
            this.bitField0_ &= -131073;
            this.phpMetadataNamespace_ = DEFAULT_INSTANCE.phpMetadataNamespace_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Bc(boolean value) {
            this.bitField0_ |= 512;
            this.pyGenericServices_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Cb() {
            this.bitField0_ &= -65537;
            this.phpNamespace_ = DEFAULT_INSTANCE.phpNamespace_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Cc(String value) {
            value.getClass();
            this.bitField0_ |= 262144;
            this.rubyPackage_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Db() {
            this.bitField0_ &= -513;
            this.pyGenericServices_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Dc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.rubyPackage_ = value.z0(r1.f86999b);
            this.bitField0_ |= 262144;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Eb() {
            this.bitField0_ &= -262145;
            this.rubyPackage_ = DEFAULT_INSTANCE.rubyPackage_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ec(String value) {
            value.getClass();
            this.bitField0_ |= 16384;
            this.swiftPrefix_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Fb() {
            this.bitField0_ &= -16385;
            this.swiftPrefix_ = DEFAULT_INSTANCE.swiftPrefix_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Fc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.swiftPrefix_ = value.z0(r1.f86999b);
            this.bitField0_ |= 16384;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Gb() {
            this.uninterpretedOption_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Gc(int index, u0 value) {
            value.getClass();
            Hb();
            this.uninterpretedOption_.set(index, value);
        }

        private void Hb() {
            r1.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.b0()) {
                return;
            }
            this.uninterpretedOption_ = k1.o9(lVar);
        }

        public static a0 Ib() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Lb(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.wa()) {
                this.features_ = value;
            } else {
                o.a aVarYa = o.ya(this.features_);
                aVarYa.l9(value);
                this.features_ = aVarYa.J1();
            }
            this.bitField0_ |= 524288;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Mb() {
            return (a) DEFAULT_INSTANCE.K8();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Nb(a0 prototype) {
            return (a) DEFAULT_INSTANCE.L8(prototype);
        }

        public static a0 Ob(InputStream input) throws IOException {
            return (a0) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static a0 Pb(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (a0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static a0 Qb(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (a0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static a0 Rb(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (a0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static a0 Sb(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (a0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static a0 Tb(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (a0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static a0 Ub(InputStream input) throws IOException {
            return (a0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static a0 Vb(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (a0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static a0 Wb(ByteBuffer data) throws InvalidProtocolBufferException {
            return (a0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static a0 Xb(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (a0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static a0 Yb(byte[] data) throws InvalidProtocolBufferException {
            return (a0) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static a0 Zb(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (a0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<a0> ac() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bc(int index) {
            Hb();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cc(boolean value) {
            this.bitField0_ |= 2048;
            this.ccEnableArenas_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void dc(boolean value) {
            this.bitField0_ |= 128;
            this.ccGenericServices_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ec(String value) {
            value.getClass();
            this.bitField0_ |= 8192;
            this.csharpNamespace_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.csharpNamespace_ = value.z0(r1.f86999b);
            this.bitField0_ |= 8192;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gc(boolean value) {
            this.bitField0_ |= 1024;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hc(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 524288;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ic(String value) {
            value.getClass();
            this.bitField0_ |= 64;
            this.goPackage_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void jb(Iterable<? extends u0> values) {
            Hb();
            a.AbstractC0915a.L8(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void jc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.goPackage_ = value.z0(r1.f86999b);
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void kb(int index, u0 value) {
            value.getClass();
            Hb();
            this.uninterpretedOption_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void kc(boolean value) {
            this.bitField0_ |= 8;
            this.javaGenerateEqualsAndHash_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lb(u0 value) {
            value.getClass();
            Hb();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lc(boolean value) {
            this.bitField0_ |= 256;
            this.javaGenericServices_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mb() {
            this.bitField0_ &= -2049;
            this.ccEnableArenas_ = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mc(boolean value) {
            this.bitField0_ |= 4;
            this.javaMultipleFiles_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void nb() {
            this.bitField0_ &= -129;
            this.ccGenericServices_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void nc(String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.javaOuterClassname_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ob() {
            this.bitField0_ &= -8193;
            this.csharpNamespace_ = DEFAULT_INSTANCE.csharpNamespace_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void oc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.javaOuterClassname_ = value.z0(r1.f86999b);
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pb() {
            this.bitField0_ &= -1025;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pc(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.javaPackage_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qb() {
            this.features_ = null;
            this.bitField0_ &= -524289;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.javaPackage_ = value.z0(r1.f86999b);
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void rb() {
            this.bitField0_ &= -65;
            this.goPackage_ = DEFAULT_INSTANCE.goPackage_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void rc(boolean value) {
            this.bitField0_ |= 16;
            this.javaStringCheckUtf8_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sb() {
            this.bitField0_ &= -9;
            this.javaGenerateEqualsAndHash_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sc(String value) {
            value.getClass();
            this.bitField0_ |= 4096;
            this.objcClassPrefix_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tb() {
            this.bitField0_ &= -257;
            this.javaGenericServices_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.objcClassPrefix_ = value.z0(r1.f86999b);
            this.bitField0_ |= 4096;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ub() {
            this.bitField0_ &= -5;
            this.javaMultipleFiles_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void uc(b value) {
            this.optimizeFor_ = value.getNumber();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void vb() {
            this.bitField0_ &= -3;
            this.javaOuterClassname_ = DEFAULT_INSTANCE.javaOuterClassname_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void vc(String value) {
            value.getClass();
            this.bitField0_ |= 32768;
            this.phpClassPrefix_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wb() {
            this.bitField0_ &= -2;
            this.javaPackage_ = DEFAULT_INSTANCE.javaPackage_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.phpClassPrefix_ = value.z0(r1.f86999b);
            this.bitField0_ |= 32768;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xb() {
            this.bitField0_ &= -17;
            this.javaStringCheckUtf8_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xc(String value) {
            value.getClass();
            this.bitField0_ |= 131072;
            this.phpMetadataNamespace_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void yb() {
            this.bitField0_ &= -4097;
            this.objcClassPrefix_ = DEFAULT_INSTANCE.objcClassPrefix_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void yc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.phpMetadataNamespace_ = value.z0(r1.f86999b);
            this.bitField0_ |= 131072;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void zb() {
            this.bitField0_ &= -33;
            this.optimizeFor_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void zc(String value) {
            value.getClass();
            this.bitField0_ |= 65536;
            this.phpNamespace_ = value;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public String C6() {
            return this.phpNamespace_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public String D7() {
            return this.javaOuterClassname_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public com.google.crypto.tink.shaded.protobuf.u E7() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.rubyPackage_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        @Deprecated
        public boolean H8() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean J4() {
            return this.javaMultipleFiles_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean J8() {
            return (this.bitField0_ & 128) != 0;
        }

        public v0 Jb(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean K7() {
            return (this.bitField0_ & 16384) != 0;
        }

        public List<? extends v0> Kb() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean M4() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean M7() {
            return (this.bitField0_ & 131072) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public com.google.crypto.tink.shaded.protobuf.u O4() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.phpMetadataNamespace_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new a0();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0015\u0000\u0001\u0001ϧ\u0015\u0000\u0001\u0002\u0001ဈ\u0000\bဈ\u0001\t᠌\u0005\nဇ\u0002\u000bဈ\u0006\u0010ဇ\u0007\u0011ဇ\b\u0012ဇ\t\u0014ဇ\u0003\u0017ဇ\n\u001bဇ\u0004\u001fဇ\u000b$ဈ\f%ဈ\r'ဈ\u000e(ဈ\u000f)ဈ\u0010,ဈ\u0011-ဈ\u00122ᐉ\u0013ϧЛ", new Object[]{"bitField0_", "javaPackage_", "javaOuterClassname_", "optimizeFor_", b.C0917b.f86786a, "javaMultipleFiles_", "goPackage_", "ccGenericServices_", "javaGenericServices_", "pyGenericServices_", "javaGenerateEqualsAndHash_", "deprecated_", "javaStringCheckUtf8_", "ccEnableArenas_", "objcClassPrefix_", "csharpNamespace_", "swiftPrefix_", "phpClassPrefix_", "phpNamespace_", "phpMetadataNamespace_", "rubyPackage_", "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<a0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (a0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean P2() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean P7() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public String Q5() {
            return this.swiftPrefix_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean R4() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean S4() {
            return (this.bitField0_ & 65536) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public String T2() {
            return this.phpMetadataNamespace_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public String U4() {
            return this.objcClassPrefix_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public com.google.crypto.tink.shaded.protobuf.u V4() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.phpNamespace_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean V5() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public String V7() {
            return this.phpClassPrefix_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean W2() {
            return this.ccEnableArenas_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean X7() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean a3() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public com.google.crypto.tink.shaded.protobuf.u a8() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.swiftPrefix_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public String c6() {
            return this.csharpNamespace_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean d7() {
            return (this.bitField0_ & 2048) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public com.google.crypto.tink.shaded.protobuf.u e6() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.javaPackage_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean f8() {
            return (this.bitField0_ & 262144) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean g6() {
            return (this.bitField0_ & 8192) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean i3() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean i5() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean j() {
            return (this.bitField0_ & 524288) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public o k() {
            o oVar = this.features_;
            return oVar == null ? o.wa() : oVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public List<u0> l() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public String l6() {
            return this.javaPackage_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean l8() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public com.google.crypto.tink.shaded.protobuf.u m3() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.javaOuterClassname_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean m8() {
            return this.ccGenericServices_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public u0 n(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean n3() {
            return this.javaStringCheckUtf8_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean n5() {
            return this.pyGenericServices_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public int o() {
            return this.uninterpretedOption_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public com.google.crypto.tink.shaded.protobuf.u p8() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.goPackage_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public b q2() {
            b bVarA = b.a(this.optimizeFor_);
            return bVarA == null ? b.SPEED : bVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        @Deprecated
        public boolean q8() {
            return this.javaGenerateEqualsAndHash_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean r4() {
            return this.javaGenericServices_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public String s7() {
            return this.goPackage_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean v() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public boolean w() {
            return this.deprecated_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public com.google.crypto.tink.shaded.protobuf.u w2() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.csharpNamespace_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public String w5() {
            return this.rubyPackage_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public com.google.crypto.tink.shaded.protobuf.u y2() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.objcClassPrefix_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.b0
        public com.google.crypto.tink.shaded.protobuf.u y3() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.phpClassPrefix_);
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class b extends k1<b, a> implements c {
        private static final b DEFAULT_INSTANCE;
        public static final int ENUM_TYPE_FIELD_NUMBER = 4;
        public static final int EXTENSION_FIELD_NUMBER = 6;
        public static final int EXTENSION_RANGE_FIELD_NUMBER = 5;
        public static final int FIELD_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NESTED_TYPE_FIELD_NUMBER = 3;
        public static final int ONEOF_DECL_FIELD_NUMBER = 8;
        public static final int OPTIONS_FIELD_NUMBER = 7;
        private static volatile f3<b> PARSER = null;
        public static final int RESERVED_NAME_FIELD_NUMBER = 10;
        public static final int RESERVED_RANGE_FIELD_NUMBER = 9;
        private int bitField0_;
        private e0 options_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private r1.l<s> field_ = j3.e();
        private r1.l<s> extension_ = j3.e();
        private r1.l<b> nestedType_ = j3.e();
        private r1.l<e> enumType_ = j3.e();
        private r1.l<C0918b> extensionRange_ = j3.e();
        private r1.l<k0> oneofDecl_ = j3.e();
        private r1.l<d> reservedRange_ = j3.e();
        private r1.l<String> reservedName_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<b, a> implements c {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(e.a builderForValue) {
                g9();
                ((b) this.f86865b).ab(builderForValue.build());
                return this;
            }

            public a Aa(int index, s.a builderForValue) {
                g9();
                ((b) this.f86865b).wc(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public com.google.crypto.tink.shaded.protobuf.u B0(int index) {
                return ((b) this.f86865b).B0(index);
            }

            public a B9(e value) {
                g9();
                ((b) this.f86865b).ab(value);
                return this;
            }

            public a Ba(int index, s value) {
                g9();
                ((b) this.f86865b).wc(index, value);
                return this;
            }

            public a C9(int index, s.a builderForValue) {
                g9();
                ((b) this.f86865b).bb(index, builderForValue.build());
                return this;
            }

            public a Ca(String value) {
                g9();
                ((b) this.f86865b).xc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public int D2() {
                return ((b) this.f86865b).D2();
            }

            public a D9(int index, s value) {
                g9();
                ((b) this.f86865b).bb(index, value);
                return this;
            }

            public a Da(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((b) this.f86865b).yc(value);
                return this;
            }

            public a E9(s.a builderForValue) {
                g9();
                ((b) this.f86865b).cb(builderForValue.build());
                return this;
            }

            public a Ea(int index, a builderForValue) {
                g9();
                ((b) this.f86865b).zc(index, builderForValue.build());
                return this;
            }

            public a F9(s value) {
                g9();
                ((b) this.f86865b).cb(value);
                return this;
            }

            public a Fa(int index, b value) {
                g9();
                ((b) this.f86865b).zc(index, value);
                return this;
            }

            public a G9(int index, C0918b.a builderForValue) {
                g9();
                ((b) this.f86865b).db(index, builderForValue.build());
                return this;
            }

            public a Ga(int index, k0.a builderForValue) {
                g9();
                ((b) this.f86865b).Ac(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public C0918b H4(int index) {
                return ((b) this.f86865b).H4(index);
            }

            public a H9(int index, C0918b value) {
                g9();
                ((b) this.f86865b).db(index, value);
                return this;
            }

            public a Ha(int index, k0 value) {
                g9();
                ((b) this.f86865b).Ac(index, value);
                return this;
            }

            public a I9(C0918b.a builderForValue) {
                g9();
                ((b) this.f86865b).eb(builderForValue.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a Ia(e0.a builderForValue) {
                g9();
                ((b) this.f86865b).Bc((e0) builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public List<C0918b> J2() {
                return Collections.unmodifiableList(((b) this.f86865b).J2());
            }

            public a J9(C0918b value) {
                g9();
                ((b) this.f86865b).eb(value);
                return this;
            }

            public a Ja(e0 value) {
                g9();
                ((b) this.f86865b).Bc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public int K0() {
                return ((b) this.f86865b).K0();
            }

            public a K9(int index, s.a builderForValue) {
                g9();
                ((b) this.f86865b).fb(index, builderForValue.build());
                return this;
            }

            public a Ka(int index, String value) {
                g9();
                ((b) this.f86865b).Cc(index, value);
                return this;
            }

            public a L9(int index, s value) {
                g9();
                ((b) this.f86865b).fb(index, value);
                return this;
            }

            public a La(int index, d.a builderForValue) {
                g9();
                ((b) this.f86865b).Dc(index, builderForValue.build());
                return this;
            }

            public a M9(s.a builderForValue) {
                g9();
                ((b) this.f86865b).gb(builderForValue.build());
                return this;
            }

            public a Ma(int index, d value) {
                g9();
                ((b) this.f86865b).Dc(index, value);
                return this;
            }

            public a N9(s value) {
                g9();
                ((b) this.f86865b).gb(value);
                return this;
            }

            public a O9(int index, a builderForValue) {
                g9();
                ((b) this.f86865b).hb(index, builderForValue.build());
                return this;
            }

            public a P9(int index, b value) {
                g9();
                ((b) this.f86865b).hb(index, value);
                return this;
            }

            public a Q9(a builderForValue) {
                g9();
                ((b) this.f86865b).ib(builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public int R2() {
                return ((b) this.f86865b).R2();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public int R6() {
                return ((b) this.f86865b).R6();
            }

            public a R9(b value) {
                g9();
                ((b) this.f86865b).ib(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public String S0(int index) {
                return ((b) this.f86865b).S0(index);
            }

            public a S9(int index, k0.a builderForValue) {
                g9();
                ((b) this.f86865b).jb(index, builderForValue.build());
                return this;
            }

            public a T9(int index, k0 value) {
                g9();
                ((b) this.f86865b).jb(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public b U6(int index) {
                return ((b) this.f86865b).U6(index);
            }

            public a U9(k0.a builderForValue) {
                g9();
                ((b) this.f86865b).kb(builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public List<String> V1() {
                return Collections.unmodifiableList(((b) this.f86865b).V1());
            }

            public a V9(k0 value) {
                g9();
                ((b) this.f86865b).kb(value);
                return this;
            }

            public a W9(String value) {
                g9();
                ((b) this.f86865b).lb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public List<k0> X5() {
                return Collections.unmodifiableList(((b) this.f86865b).X5());
            }

            public a X9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((b) this.f86865b).mb(value);
                return this;
            }

            public a Y9(int index, d.a builderForValue) {
                g9();
                ((b) this.f86865b).nb(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public List<s> Z0() {
                return Collections.unmodifiableList(((b) this.f86865b).Z0());
            }

            public a Z9(int index, d value) {
                g9();
                ((b) this.f86865b).nb(index, value);
                return this;
            }

            public a aa(d.a builderForValue) {
                g9();
                ((b) this.f86865b).ob(builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public com.google.crypto.tink.shaded.protobuf.u b() {
                return ((b) this.f86865b).b();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public int b1() {
                return ((b) this.f86865b).b1();
            }

            public a ba(d value) {
                g9();
                ((b) this.f86865b).ob(value);
                return this;
            }

            public a ca() {
                g9();
                ((b) this.f86865b).pb();
                return this;
            }

            public a da() {
                g9();
                ((b) this.f86865b).qb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public s e2(int index) {
                return ((b) this.f86865b).e2(index);
            }

            public a ea() {
                g9();
                ((b) this.f86865b).rb();
                return this;
            }

            public a fa() {
                g9();
                ((b) this.f86865b).sb();
                return this;
            }

            public a ga() {
                g9();
                ((b) this.f86865b).tb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public String getName() {
                return ((b) this.f86865b).getName();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public e0 getOptions() {
                return ((b) this.f86865b).getOptions();
            }

            public a ha() {
                g9();
                ((b) this.f86865b).ub();
                return this;
            }

            public a ia() {
                g9();
                ((b) this.f86865b).vb();
                return this;
            }

            public a ja() {
                g9();
                ((b) this.f86865b).wb();
                return this;
            }

            public a ka() {
                g9();
                ((b) this.f86865b).xb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public int l1() {
                return ((b) this.f86865b).l1();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public List<d> l2() {
                return Collections.unmodifiableList(((b) this.f86865b).l2());
            }

            public a la() {
                g9();
                ((b) this.f86865b).yb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public int m2() {
                return ((b) this.f86865b).m2();
            }

            public a ma(e0 value) {
                g9();
                ((b) this.f86865b).Wb(value);
                return this;
            }

            public a na(int index) {
                g9();
                ((b) this.f86865b).mc(index);
                return this;
            }

            public a oa(int index) {
                g9();
                ((b) this.f86865b).nc(index);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public boolean p() {
                return ((b) this.f86865b).p();
            }

            public a pa(int index) {
                g9();
                ((b) this.f86865b).oc(index);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public s q6(int index) {
                return ((b) this.f86865b).q6(index);
            }

            public a q9(Iterable<? extends e> values) {
                g9();
                ((b) this.f86865b).Ra(values);
                return this;
            }

            public a qa(int index) {
                g9();
                ((b) this.f86865b).pc(index);
                return this;
            }

            public a r9(Iterable<? extends s> values) {
                g9();
                ((b) this.f86865b).Sa(values);
                return this;
            }

            public a ra(int index) {
                g9();
                ((b) this.f86865b).qc(index);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public e s1(int index) {
                return ((b) this.f86865b).s1(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public k0 s8(int index) {
                return ((b) this.f86865b).s8(index);
            }

            public a s9(Iterable<? extends C0918b> values) {
                g9();
                ((b) this.f86865b).Ta(values);
                return this;
            }

            public a sa(int index) {
                g9();
                ((b) this.f86865b).rc(index);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public boolean t() {
                return ((b) this.f86865b).t();
            }

            public a t9(Iterable<? extends s> values) {
                g9();
                ((b) this.f86865b).Ua(values);
                return this;
            }

            public a ta(int index) {
                g9();
                ((b) this.f86865b).sc(index);
                return this;
            }

            public a u9(Iterable<? extends b> values) {
                g9();
                ((b) this.f86865b).Va(values);
                return this;
            }

            public a ua(int index, e.a builderForValue) {
                g9();
                ((b) this.f86865b).tc(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public d v1(int index) {
                return ((b) this.f86865b).v1(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public List<b> v7() {
                return Collections.unmodifiableList(((b) this.f86865b).v7());
            }

            public a v9(Iterable<? extends k0> values) {
                g9();
                ((b) this.f86865b).Wa(values);
                return this;
            }

            public a va(int index, e value) {
                g9();
                ((b) this.f86865b).tc(index, value);
                return this;
            }

            public a w9(Iterable<String> values) {
                g9();
                ((b) this.f86865b).Xa(values);
                return this;
            }

            public a wa(int index, s.a builderForValue) {
                g9();
                ((b) this.f86865b).uc(index, builderForValue.build());
                return this;
            }

            public a x9(Iterable<? extends d> values) {
                g9();
                ((b) this.f86865b).Ya(values);
                return this;
            }

            public a xa(int index, s value) {
                g9();
                ((b) this.f86865b).uc(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public List<e> y0() {
                return Collections.unmodifiableList(((b) this.f86865b).y0());
            }

            public a y9(int index, e.a builderForValue) {
                g9();
                ((b) this.f86865b).Za(index, builderForValue.build());
                return this;
            }

            public a ya(int index, C0918b.a builderForValue) {
                g9();
                ((b) this.f86865b).vc(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public List<s> z3() {
                return Collections.unmodifiableList(((b) this.f86865b).z3());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c
            public int z5() {
                return ((b) this.f86865b).z5();
            }

            public a z9(int index, e value) {
                g9();
                ((b) this.f86865b).Za(index, value);
                return this;
            }

            public a za(int index, C0918b value) {
                g9();
                ((b) this.f86865b).vc(index, value);
                return this;
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class C0918b extends k1<C0918b, a> implements c {
            private static final C0918b DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 2;
            public static final int OPTIONS_FIELD_NUMBER = 3;
            private static volatile f3<C0918b> PARSER = null;
            public static final int START_FIELD_NUMBER = 1;
            private int bitField0_;
            private int end_;
            private byte memoizedIsInitialized = 2;
            private m options_;
            private int start_;

            /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$b$b$a */
            /* JADX INFO: compiled from: DescriptorProtos.java */
            public static final class a extends k1.b<C0918b, a> implements c {
                /* synthetic */ a(a aVar) {
                    this();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
                public int B() {
                    return ((C0918b) this.f86865b).B();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
                public int E() {
                    return ((C0918b) this.f86865b).E();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
                public boolean P() {
                    return ((C0918b) this.f86865b).P();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
                public m getOptions() {
                    return ((C0918b) this.f86865b).getOptions();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
                public boolean h0() {
                    return ((C0918b) this.f86865b).h0();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
                public boolean p() {
                    return ((C0918b) this.f86865b).p();
                }

                public a q9() {
                    g9();
                    ((C0918b) this.f86865b).X9();
                    return this;
                }

                public a r9() {
                    g9();
                    ((C0918b) this.f86865b).Y9();
                    return this;
                }

                public a s9() {
                    g9();
                    ((C0918b) this.f86865b).Z9();
                    return this;
                }

                public a t9(m value) {
                    g9();
                    ((C0918b) this.f86865b).ba(value);
                    return this;
                }

                public a u9(int value) {
                    g9();
                    ((C0918b) this.f86865b).ra(value);
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public a v9(m.a builderForValue) {
                    g9();
                    ((C0918b) this.f86865b).sa((m) builderForValue.build());
                    return this;
                }

                public a w9(m value) {
                    g9();
                    ((C0918b) this.f86865b).sa(value);
                    return this;
                }

                public a x9(int value) {
                    g9();
                    ((C0918b) this.f86865b).ta(value);
                    return this;
                }

                private a() {
                    super(C0918b.DEFAULT_INSTANCE);
                }
            }

            static {
                C0918b c0918b = new C0918b();
                DEFAULT_INSTANCE = c0918b;
                k1.M9(C0918b.class, c0918b);
            }

            private C0918b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void X9() {
                this.bitField0_ &= -3;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Y9() {
                this.options_ = null;
                this.bitField0_ &= -5;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Z9() {
                this.bitField0_ &= -2;
                this.start_ = 0;
            }

            public static C0918b aa() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ba(m value) {
                value.getClass();
                m mVar = this.options_;
                if (mVar == null || mVar == m.Ja()) {
                    this.options_ = value;
                } else {
                    m.a aVarOa = m.Oa(this.options_);
                    aVarOa.l9(value);
                    this.options_ = aVarOa.J1();
                }
                this.bitField0_ |= 4;
            }

            public static a ca() {
                return DEFAULT_INSTANCE.K8();
            }

            public static a da(C0918b prototype) {
                return DEFAULT_INSTANCE.L8(prototype);
            }

            public static C0918b ea(InputStream input) throws IOException {
                return (C0918b) k1.u9(DEFAULT_INSTANCE, input);
            }

            public static C0918b fa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (C0918b) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static C0918b ga(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                return (C0918b) k1.w9(DEFAULT_INSTANCE, data);
            }

            public static C0918b ha(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (C0918b) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static C0918b ia(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return (C0918b) k1.y9(DEFAULT_INSTANCE, input);
            }

            public static C0918b ja(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (C0918b) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static C0918b ka(InputStream input) throws IOException {
                return (C0918b) k1.A9(DEFAULT_INSTANCE, input);
            }

            public static C0918b la(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (C0918b) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static C0918b ma(ByteBuffer data) throws InvalidProtocolBufferException {
                return (C0918b) k1.C9(DEFAULT_INSTANCE, data);
            }

            public static C0918b na(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (C0918b) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static C0918b oa(byte[] data) throws InvalidProtocolBufferException {
                return (C0918b) k1.E9(DEFAULT_INSTANCE, data);
            }

            public static C0918b pa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (C0918b) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f3<C0918b> qa() {
                return DEFAULT_INSTANCE.p2();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ra(int value) {
                this.bitField0_ |= 2;
                this.end_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void sa(m value) {
                value.getClass();
                this.options_ = value;
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ta(int value) {
                this.bitField0_ |= 1;
                this.start_ = value;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
            public int B() {
                return this.start_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
            public int E() {
                return this.end_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1
            protected final Object O8(k1.i method, Object arg0, Object arg1) {
                f3 cVar;
                a aVar = null;
                switch (a.f86785a[method.ordinal()]) {
                    case 1:
                        return new C0918b();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return new l3(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001င\u0000\u0002င\u0001\u0003ᐉ\u0002", new Object[]{"bitField0_", "start_", "end_", "options_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        f3<C0918b> f3Var = PARSER;
                        if (f3Var != null) {
                            return f3Var;
                        }
                        synchronized (C0918b.class) {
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
            public boolean P() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
            public m getOptions() {
                m mVar = this.options_;
                return mVar == null ? m.Ja() : mVar;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
            public boolean h0() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b.c
            public boolean p() {
                return (this.bitField0_ & 4) != 0;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public interface c extends p2 {
            int B();

            int E();

            boolean P();

            m getOptions();

            boolean h0();

            boolean p();
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class d extends k1<d, a> implements e {
            private static final d DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 2;
            private static volatile f3<d> PARSER = null;
            public static final int START_FIELD_NUMBER = 1;
            private int bitField0_;
            private int end_;
            private int start_;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            public static final class a extends k1.b<d, a> implements e {
                /* synthetic */ a(a aVar) {
                    this();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.b.e
                public int B() {
                    return ((d) this.f86865b).B();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.b.e
                public int E() {
                    return ((d) this.f86865b).E();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.b.e
                public boolean P() {
                    return ((d) this.f86865b).P();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.b.e
                public boolean h0() {
                    return ((d) this.f86865b).h0();
                }

                public a q9() {
                    g9();
                    ((d) this.f86865b).U9();
                    return this;
                }

                public a r9() {
                    g9();
                    ((d) this.f86865b).V9();
                    return this;
                }

                public a s9(int value) {
                    g9();
                    ((d) this.f86865b).ma(value);
                    return this;
                }

                public a t9(int value) {
                    g9();
                    ((d) this.f86865b).na(value);
                    return this;
                }

                private a() {
                    super(d.DEFAULT_INSTANCE);
                }
            }

            static {
                d dVar = new d();
                DEFAULT_INSTANCE = dVar;
                k1.M9(d.class, dVar);
            }

            private d() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void U9() {
                this.bitField0_ &= -3;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void V9() {
                this.bitField0_ &= -2;
                this.start_ = 0;
            }

            public static d W9() {
                return DEFAULT_INSTANCE;
            }

            public static a X9() {
                return DEFAULT_INSTANCE.K8();
            }

            public static a Y9(d prototype) {
                return DEFAULT_INSTANCE.L8(prototype);
            }

            public static d Z9(InputStream input) throws IOException {
                return (d) k1.u9(DEFAULT_INSTANCE, input);
            }

            public static d aa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (d) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static d ba(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                return (d) k1.w9(DEFAULT_INSTANCE, data);
            }

            public static d ca(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (d) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static d da(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return (d) k1.y9(DEFAULT_INSTANCE, input);
            }

            public static d ea(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (d) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static d fa(InputStream input) throws IOException {
                return (d) k1.A9(DEFAULT_INSTANCE, input);
            }

            public static d ga(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (d) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static d ha(ByteBuffer data) throws InvalidProtocolBufferException {
                return (d) k1.C9(DEFAULT_INSTANCE, data);
            }

            public static d ia(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (d) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static d ja(byte[] data) throws InvalidProtocolBufferException {
                return (d) k1.E9(DEFAULT_INSTANCE, data);
            }

            public static d ka(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (d) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f3<d> la() {
                return DEFAULT_INSTANCE.p2();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ma(int value) {
                this.bitField0_ |= 2;
                this.end_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void na(int value) {
                this.bitField0_ |= 1;
                this.start_ = value;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b.e
            public int B() {
                return this.start_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b.e
            public int E() {
                return this.end_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1
            protected final Object O8(k1.i method, Object arg0, Object arg1) {
                f3 cVar;
                a aVar = null;
                switch (a.f86785a[method.ordinal()]) {
                    case 1:
                        return new d();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return new l3(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"bitField0_", "start_", "end_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        f3<d> f3Var = PARSER;
                        if (f3Var != null) {
                            return f3Var;
                        }
                        synchronized (d.class) {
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

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b.e
            public boolean P() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.b.e
            public boolean h0() {
                return (this.bitField0_ & 1) != 0;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public interface e extends p2 {
            int B();

            int E();

            boolean P();

            boolean h0();
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            k1.M9(b.class, bVar);
        }

        private b() {
        }

        private void Ab() {
            r1.l<s> lVar = this.extension_;
            if (lVar.b0()) {
                return;
            }
            this.extension_ = k1.o9(lVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ac(int index, k0 value) {
            value.getClass();
            Eb();
            this.oneofDecl_.set(index, value);
        }

        private void Bb() {
            r1.l<C0918b> lVar = this.extensionRange_;
            if (lVar.b0()) {
                return;
            }
            this.extensionRange_ = k1.o9(lVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Bc(e0 value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 2;
        }

        private void Cb() {
            r1.l<s> lVar = this.field_;
            if (lVar.b0()) {
                return;
            }
            this.field_ = k1.o9(lVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Cc(int index, String value) {
            value.getClass();
            Fb();
            this.reservedName_.set(index, value);
        }

        private void Db() {
            r1.l<b> lVar = this.nestedType_;
            if (lVar.b0()) {
                return;
            }
            this.nestedType_ = k1.o9(lVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Dc(int index, d value) {
            value.getClass();
            Gb();
            this.reservedRange_.set(index, value);
        }

        private void Eb() {
            r1.l<k0> lVar = this.oneofDecl_;
            if (lVar.b0()) {
                return;
            }
            this.oneofDecl_ = k1.o9(lVar);
        }

        private void Fb() {
            r1.l<String> lVar = this.reservedName_;
            if (lVar.b0()) {
                return;
            }
            this.reservedName_ = k1.o9(lVar);
        }

        private void Gb() {
            r1.l<d> lVar = this.reservedRange_;
            if (lVar.b0()) {
                return;
            }
            this.reservedRange_ = k1.o9(lVar);
        }

        public static b Hb() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ra(Iterable<? extends e> values) {
            zb();
            a.AbstractC0915a.L8(values, this.enumType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Sa(Iterable<? extends s> values) {
            Ab();
            a.AbstractC0915a.L8(values, this.extension_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ta(Iterable<? extends C0918b> values) {
            Bb();
            a.AbstractC0915a.L8(values, this.extensionRange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ua(Iterable<? extends s> values) {
            Cb();
            a.AbstractC0915a.L8(values, this.field_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Va(Iterable<? extends b> values) {
            Db();
            a.AbstractC0915a.L8(values, this.nestedType_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Wa(Iterable<? extends k0> values) {
            Eb();
            a.AbstractC0915a.L8(values, this.oneofDecl_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Wb(e0 value) {
            value.getClass();
            e0 e0Var = this.options_;
            if (e0Var == null || e0Var == e0.Ia()) {
                this.options_ = value;
            } else {
                e0.a aVarNa = e0.Na(this.options_);
                aVarNa.l9(value);
                this.options_ = aVarNa.J1();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Xa(Iterable<String> values) {
            Fb();
            a.AbstractC0915a.L8(values, this.reservedName_);
        }

        public static a Xb() {
            return DEFAULT_INSTANCE.K8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ya(Iterable<? extends d> values) {
            Gb();
            a.AbstractC0915a.L8(values, this.reservedRange_);
        }

        public static a Yb(b prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Za(int index, e value) {
            value.getClass();
            zb();
            this.enumType_.add(index, value);
        }

        public static b Zb(InputStream input) throws IOException {
            return (b) k1.u9(DEFAULT_INSTANCE, input);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ab(e value) {
            value.getClass();
            zb();
            this.enumType_.add(value);
        }

        public static b ac(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (b) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bb(int index, s value) {
            value.getClass();
            Ab();
            this.extension_.add(index, value);
        }

        public static b bc(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (b) k1.w9(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cb(s value) {
            value.getClass();
            Ab();
            this.extension_.add(value);
        }

        public static b cc(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (b) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void db(int index, C0918b value) {
            value.getClass();
            Bb();
            this.extensionRange_.add(index, value);
        }

        public static b dc(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (b) k1.y9(DEFAULT_INSTANCE, input);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void eb(C0918b value) {
            value.getClass();
            Bb();
            this.extensionRange_.add(value);
        }

        public static b ec(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (b) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fb(int index, s value) {
            value.getClass();
            Cb();
            this.field_.add(index, value);
        }

        public static b fc(InputStream input) throws IOException {
            return (b) k1.A9(DEFAULT_INSTANCE, input);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb(s value) {
            value.getClass();
            Cb();
            this.field_.add(value);
        }

        public static b gc(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (b) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hb(int index, b value) {
            value.getClass();
            Db();
            this.nestedType_.add(index, value);
        }

        public static b hc(ByteBuffer data) throws InvalidProtocolBufferException {
            return (b) k1.C9(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ib(b value) {
            value.getClass();
            Db();
            this.nestedType_.add(value);
        }

        public static b ic(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (b) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void jb(int index, k0 value) {
            value.getClass();
            Eb();
            this.oneofDecl_.add(index, value);
        }

        public static b jc(byte[] data) throws InvalidProtocolBufferException {
            return (b) k1.E9(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void kb(k0 value) {
            value.getClass();
            Eb();
            this.oneofDecl_.add(value);
        }

        public static b kc(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (b) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lb(String value) {
            value.getClass();
            Fb();
            this.reservedName_.add(value);
        }

        public static f3<b> lc() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mb(com.google.crypto.tink.shaded.protobuf.u value) {
            Fb();
            r1.l<String> lVar = this.reservedName_;
            value.getClass();
            lVar.add(value.z0(r1.f86999b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mc(int index) {
            zb();
            this.enumType_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void nb(int index, d value) {
            value.getClass();
            Gb();
            this.reservedRange_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void nc(int index) {
            Ab();
            this.extension_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ob(d value) {
            value.getClass();
            Gb();
            this.reservedRange_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void oc(int index) {
            Bb();
            this.extensionRange_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pb() {
            this.enumType_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pc(int index) {
            Cb();
            this.field_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qb() {
            this.extension_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qc(int index) {
            Db();
            this.nestedType_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void rb() {
            this.extensionRange_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void rc(int index) {
            Eb();
            this.oneofDecl_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sb() {
            this.field_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sc(int index) {
            Gb();
            this.reservedRange_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tb() {
            this.bitField0_ &= -2;
            this.name_ = DEFAULT_INSTANCE.name_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tc(int index, e value) {
            value.getClass();
            zb();
            this.enumType_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ub() {
            this.nestedType_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void uc(int index, s value) {
            value.getClass();
            Ab();
            this.extension_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void vb() {
            this.oneofDecl_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void vc(int index, C0918b value) {
            value.getClass();
            Bb();
            this.extensionRange_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wb() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wc(int index, s value) {
            value.getClass();
            Cb();
            this.field_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xb() {
            this.reservedName_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xc(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void yb() {
            this.reservedRange_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void yc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.name_ = value.z0(r1.f86999b);
            this.bitField0_ |= 1;
        }

        private void zb() {
            r1.l<e> lVar = this.enumType_;
            if (lVar.b0()) {
                return;
            }
            this.enumType_ = k1.o9(lVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void zc(int index, b value) {
            value.getClass();
            Db();
            this.nestedType_.set(index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public com.google.crypto.tink.shaded.protobuf.u B0(int index) {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.reservedName_.get(index));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public int D2() {
            return this.oneofDecl_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public C0918b H4(int index) {
            return this.extensionRange_.get(index);
        }

        public f Ib(int index) {
            return this.enumType_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public List<C0918b> J2() {
            return this.extensionRange_;
        }

        public List<? extends f> Jb() {
            return this.enumType_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public int K0() {
            return this.extension_.size();
        }

        public t Kb(int index) {
            return this.extension_.get(index);
        }

        public List<? extends t> Lb() {
            return this.extension_;
        }

        public c Mb(int index) {
            return this.extensionRange_.get(index);
        }

        public List<? extends c> Nb() {
            return this.extensionRange_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\n\u0000\u0001\u0001\n\n\u0000\b\u0007\u0001ဈ\u0000\u0002Л\u0003Л\u0004Л\u0005Л\u0006Л\u0007ᐉ\u0001\bЛ\t\u001b\n\u001a", new Object[]{"bitField0_", "name_", "field_", s.class, "nestedType_", b.class, "enumType_", e.class, "extensionRange_", C0918b.class, "extension_", s.class, "options_", "oneofDecl_", k0.class, "reservedRange_", d.class, "reservedName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<b> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (b.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public t Ob(int index) {
            return this.field_.get(index);
        }

        public List<? extends t> Pb() {
            return this.field_;
        }

        public c Qb(int index) {
            return this.nestedType_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public int R2() {
            return this.field_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public int R6() {
            return this.nestedType_.size();
        }

        public List<? extends c> Rb() {
            return this.nestedType_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public String S0(int index) {
            return this.reservedName_.get(index);
        }

        public l0 Sb(int index) {
            return this.oneofDecl_.get(index);
        }

        public List<? extends l0> Tb() {
            return this.oneofDecl_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public b U6(int index) {
            return this.nestedType_.get(index);
        }

        public e Ub(int index) {
            return this.reservedRange_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public List<String> V1() {
            return this.reservedName_;
        }

        public List<? extends e> Vb() {
            return this.reservedRange_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public List<k0> X5() {
            return this.oneofDecl_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public List<s> Z0() {
            return this.extension_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public com.google.crypto.tink.shaded.protobuf.u b() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.name_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public int b1() {
            return this.reservedRange_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public s e2(int index) {
            return this.extension_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public String getName() {
            return this.name_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public e0 getOptions() {
            e0 e0Var = this.options_;
            return e0Var == null ? e0.Ia() : e0Var;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public int l1() {
            return this.enumType_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public List<d> l2() {
            return this.reservedRange_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public int m2() {
            return this.reservedName_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public boolean p() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public s q6(int index) {
            return this.field_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public e s1(int index) {
            return this.enumType_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public k0 s8(int index) {
            return this.oneofDecl_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public boolean t() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public d v1(int index) {
            return this.reservedRange_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public List<b> v7() {
            return this.nestedType_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public List<e> y0() {
            return this.enumType_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public List<s> z3() {
            return this.field_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.c
        public int z5() {
            return this.extensionRange_.size();
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface b0 extends k1.f<a0, a0.a> {
        String C6();

        String D7();

        com.google.crypto.tink.shaded.protobuf.u E7();

        @Deprecated
        boolean H8();

        boolean J4();

        boolean J8();

        boolean K7();

        boolean M4();

        boolean M7();

        com.google.crypto.tink.shaded.protobuf.u O4();

        boolean P2();

        boolean P7();

        String Q5();

        boolean R4();

        boolean S4();

        String T2();

        String U4();

        com.google.crypto.tink.shaded.protobuf.u V4();

        boolean V5();

        String V7();

        boolean W2();

        boolean X7();

        boolean a3();

        com.google.crypto.tink.shaded.protobuf.u a8();

        String c6();

        boolean d7();

        com.google.crypto.tink.shaded.protobuf.u e6();

        boolean f8();

        boolean g6();

        boolean i3();

        boolean i5();

        boolean j();

        o k();

        List<u0> l();

        String l6();

        boolean l8();

        com.google.crypto.tink.shaded.protobuf.u m3();

        boolean m8();

        u0 n(int index);

        boolean n3();

        boolean n5();

        int o();

        com.google.crypto.tink.shaded.protobuf.u p8();

        a0.b q2();

        @Deprecated
        boolean q8();

        boolean r4();

        String s7();

        boolean v();

        boolean w();

        com.google.crypto.tink.shaded.protobuf.u w2();

        String w5();

        com.google.crypto.tink.shaded.protobuf.u y2();

        com.google.crypto.tink.shaded.protobuf.u y3();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface c extends p2 {
        com.google.crypto.tink.shaded.protobuf.u B0(int index);

        int D2();

        b.C0918b H4(int index);

        List<b.C0918b> J2();

        int K0();

        int R2();

        int R6();

        String S0(int index);

        b U6(int index);

        List<String> V1();

        List<k0> X5();

        List<s> Z0();

        com.google.crypto.tink.shaded.protobuf.u b();

        int b1();

        s e2(int index);

        String getName();

        e0 getOptions();

        int l1();

        List<b.d> l2();

        int m2();

        boolean p();

        s q6(int index);

        e s1(int index);

        k0 s8(int index);

        boolean t();

        b.d v1(int index);

        List<b> v7();

        List<e> y0();

        List<s> z3();

        int z5();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class c0 extends k1<c0, c> implements InterfaceC0922d0 {
        public static final int ANNOTATION_FIELD_NUMBER = 1;
        private static final c0 DEFAULT_INSTANCE;
        private static volatile f3<c0> PARSER;
        private r1.l<a> annotation_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1<a, C0919a> implements b {
            public static final int BEGIN_FIELD_NUMBER = 3;
            private static final a DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 4;
            private static volatile f3<a> PARSER = null;
            public static final int PATH_FIELD_NUMBER = 1;
            public static final int SEMANTIC_FIELD_NUMBER = 5;
            public static final int SOURCE_FILE_FIELD_NUMBER = 2;
            private int begin_;
            private int bitField0_;
            private int end_;
            private int semantic_;
            private int pathMemoizedSerializedSize = -1;
            private r1.g path_ = q1.i();
            private String sourceFile_ = "";

            /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$c0$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DescriptorProtos.java */
            public static final class C0919a extends k1.b<a, C0919a> implements b {
                /* synthetic */ C0919a(a aVar) {
                    this();
                }

                public C0919a A9(b value) {
                    g9();
                    ((a) this.f86865b).Ea(value);
                    return this;
                }

                public C0919a B9(String value) {
                    g9();
                    ((a) this.f86865b).Fa(value);
                    return this;
                }

                public C0919a C9(com.google.crypto.tink.shaded.protobuf.u value) {
                    g9();
                    ((a) this.f86865b).Ga(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public int D0(int index) {
                    return ((a) this.f86865b).D0(index);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public int E() {
                    return ((a) this.f86865b).E();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public int H1() {
                    return ((a) this.f86865b).H1();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public b M2() {
                    return ((a) this.f86865b).M2();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public boolean P() {
                    return ((a) this.f86865b).P();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public List<Integer> P0() {
                    return Collections.unmodifiableList(((a) this.f86865b).P0());
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public boolean S2() {
                    return ((a) this.f86865b).S2();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public String S7() {
                    return ((a) this.f86865b).S7();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public boolean W7() {
                    return ((a) this.f86865b).W7();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public int d4() {
                    return ((a) this.f86865b).d4();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public com.google.crypto.tink.shaded.protobuf.u d8() {
                    return ((a) this.f86865b).d8();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
                public boolean g3() {
                    return ((a) this.f86865b).g3();
                }

                public C0919a q9(Iterable<? extends Integer> values) {
                    g9();
                    ((a) this.f86865b).da(values);
                    return this;
                }

                public C0919a r9(int value) {
                    g9();
                    ((a) this.f86865b).ea(value);
                    return this;
                }

                public C0919a s9() {
                    g9();
                    ((a) this.f86865b).fa();
                    return this;
                }

                public C0919a t9() {
                    g9();
                    ((a) this.f86865b).ga();
                    return this;
                }

                public C0919a u9() {
                    g9();
                    ((a) this.f86865b).ha();
                    return this;
                }

                public C0919a v9() {
                    g9();
                    ((a) this.f86865b).ia();
                    return this;
                }

                public C0919a w9() {
                    g9();
                    ((a) this.f86865b).ja();
                    return this;
                }

                public C0919a x9(int value) {
                    g9();
                    ((a) this.f86865b).Ba(value);
                    return this;
                }

                public C0919a y9(int value) {
                    g9();
                    ((a) this.f86865b).Ca(value);
                    return this;
                }

                public C0919a z9(int index, int value) {
                    g9();
                    ((a) this.f86865b).Da(index, value);
                    return this;
                }

                private C0919a() {
                    super(a.DEFAULT_INSTANCE);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            public enum b implements r1.c {
                NONE(0),
                SET(1),
                ALIAS(2);

                public static final int ALIAS_VALUE = 2;
                public static final int NONE_VALUE = 0;
                public static final int SET_VALUE = 1;
                private static final r1.d<b> internalValueMap = new C0920a();
                private final int value;

                /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$c0$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DescriptorProtos.java */
                class C0920a implements r1.d<b> {
                    C0920a() {
                    }

                    @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public b a(int number) {
                        return b.a(number);
                    }
                }

                /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$c0$a$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DescriptorProtos.java */
                private static final class C0921b implements r1.e {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final r1.e f86787a = new C0921b();

                    private C0921b() {
                    }

                    @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                    public boolean a(int number) {
                        return b.a(number) != null;
                    }
                }

                b(int value) {
                    this.value = value;
                }

                public static b a(int value) {
                    if (value == 0) {
                        return NONE;
                    }
                    if (value == 1) {
                        return SET;
                    }
                    if (value != 2) {
                        return null;
                    }
                    return ALIAS;
                }

                public static r1.d<b> b() {
                    return internalValueMap;
                }

                public static r1.e c() {
                    return C0921b.f86787a;
                }

                @Deprecated
                public static b d(int value) {
                    return a(value);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.c
                public final int getNumber() {
                    return this.value;
                }
            }

            static {
                a aVar = new a();
                DEFAULT_INSTANCE = aVar;
                k1.M9(a.class, aVar);
            }

            private a() {
            }

            public static f3<a> Aa() {
                return DEFAULT_INSTANCE.p2();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ba(int value) {
                this.bitField0_ |= 2;
                this.begin_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ca(int value) {
                this.bitField0_ |= 4;
                this.end_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Da(int index, int value) {
                ka();
                this.path_.p(index, value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ea(b value) {
                this.semantic_ = value.getNumber();
                this.bitField0_ |= 8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Fa(String value) {
                value.getClass();
                this.bitField0_ |= 1;
                this.sourceFile_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ga(com.google.crypto.tink.shaded.protobuf.u value) {
                value.getClass();
                this.sourceFile_ = value.z0(r1.f86999b);
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void da(Iterable<? extends Integer> values) {
                ka();
                a.AbstractC0915a.L8(values, this.path_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ea(int value) {
                ka();
                this.path_.d0(value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void fa() {
                this.bitField0_ &= -3;
                this.begin_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ga() {
                this.bitField0_ &= -5;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ha() {
                this.path_ = q1.i();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ia() {
                this.bitField0_ &= -9;
                this.semantic_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ja() {
                this.bitField0_ &= -2;
                this.sourceFile_ = DEFAULT_INSTANCE.sourceFile_;
            }

            private void ka() {
                r1.g gVar = this.path_;
                if (gVar.b0()) {
                    return;
                }
                this.path_ = k1.m9(gVar);
            }

            public static a la() {
                return DEFAULT_INSTANCE;
            }

            public static C0919a ma() {
                return DEFAULT_INSTANCE.K8();
            }

            public static C0919a na(a prototype) {
                return DEFAULT_INSTANCE.L8(prototype);
            }

            public static a oa(InputStream input) throws IOException {
                return (a) k1.u9(DEFAULT_INSTANCE, input);
            }

            public static a pa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (a) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static a qa(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                return (a) k1.w9(DEFAULT_INSTANCE, data);
            }

            public static a ra(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (a) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static a sa(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return (a) k1.y9(DEFAULT_INSTANCE, input);
            }

            public static a ta(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (a) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static a ua(InputStream input) throws IOException {
                return (a) k1.A9(DEFAULT_INSTANCE, input);
            }

            public static a va(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (a) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static a wa(ByteBuffer data) throws InvalidProtocolBufferException {
                return (a) k1.C9(DEFAULT_INSTANCE, data);
            }

            public static a xa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (a) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static a ya(byte[] data) throws InvalidProtocolBufferException {
                return (a) k1.E9(DEFAULT_INSTANCE, data);
            }

            public static a za(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (a) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public int D0(int index) {
                return this.path_.getInt(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public int E() {
                return this.end_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public int H1() {
                return this.path_.size();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public b M2() {
                b bVarA = b.a(this.semantic_);
                return bVarA == null ? b.NONE : bVarA;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1
            protected final Object O8(k1.i method, Object arg0, Object arg1) {
                f3 cVar;
                a aVar = null;
                switch (a.f86785a[method.ordinal()]) {
                    case 1:
                        return new a();
                    case 2:
                        return new C0919a(aVar);
                    case 3:
                        return new l3(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001'\u0002ဈ\u0000\u0003င\u0001\u0004င\u0002\u0005᠌\u0003", new Object[]{"bitField0_", "path_", "sourceFile_", "begin_", "end_", "semantic_", b.C0921b.f86787a});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        f3<a> f3Var = PARSER;
                        if (f3Var != null) {
                            return f3Var;
                        }
                        synchronized (a.class) {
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

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public boolean P() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public List<Integer> P0() {
                return this.path_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public boolean S2() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public String S7() {
                return this.sourceFile_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public boolean W7() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public int d4() {
                return this.begin_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public com.google.crypto.tink.shaded.protobuf.u d8() {
                return com.google.crypto.tink.shaded.protobuf.u.z(this.sourceFile_);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.c0.b
            public boolean g3() {
                return (this.bitField0_ & 8) != 0;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public interface b extends p2 {
            int D0(int index);

            int E();

            int H1();

            a.b M2();

            boolean P();

            List<Integer> P0();

            boolean S2();

            String S7();

            boolean W7();

            int d4();

            com.google.crypto.tink.shaded.protobuf.u d8();

            boolean g3();
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class c extends k1.b<c0, c> implements InterfaceC0922d0 {
            /* synthetic */ c(a aVar) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.InterfaceC0922d0
            public a L4(int index) {
                return ((c0) this.f86865b).L4(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.InterfaceC0922d0
            public int M5() {
                return ((c0) this.f86865b).M5();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.InterfaceC0922d0
            public List<a> l3() {
                return Collections.unmodifiableList(((c0) this.f86865b).l3());
            }

            public c q9(Iterable<? extends a> values) {
                g9();
                ((c0) this.f86865b).W9(values);
                return this;
            }

            public c r9(int index, a.C0919a builderForValue) {
                g9();
                ((c0) this.f86865b).X9(index, builderForValue.build());
                return this;
            }

            public c s9(int index, a value) {
                g9();
                ((c0) this.f86865b).X9(index, value);
                return this;
            }

            public c t9(a.C0919a builderForValue) {
                g9();
                ((c0) this.f86865b).Y9(builderForValue.build());
                return this;
            }

            public c u9(a value) {
                g9();
                ((c0) this.f86865b).Y9(value);
                return this;
            }

            public c v9() {
                g9();
                ((c0) this.f86865b).Z9();
                return this;
            }

            public c w9(int index) {
                g9();
                ((c0) this.f86865b).ta(index);
                return this;
            }

            public c x9(int index, a.C0919a builderForValue) {
                g9();
                ((c0) this.f86865b).ua(index, builderForValue.build());
                return this;
            }

            public c y9(int index, a value) {
                g9();
                ((c0) this.f86865b).ua(index, value);
                return this;
            }

            private c() {
                super(c0.DEFAULT_INSTANCE);
            }
        }

        static {
            c0 c0Var = new c0();
            DEFAULT_INSTANCE = c0Var;
            k1.M9(c0.class, c0Var);
        }

        private c0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void W9(Iterable<? extends a> values) {
            aa();
            a.AbstractC0915a.L8(values, this.annotation_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X9(int index, a value) {
            value.getClass();
            aa();
            this.annotation_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Y9(a value) {
            value.getClass();
            aa();
            this.annotation_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z9() {
            this.annotation_ = j3.e();
        }

        private void aa() {
            r1.l<a> lVar = this.annotation_;
            if (lVar.b0()) {
                return;
            }
            this.annotation_ = k1.o9(lVar);
        }

        public static c0 da() {
            return DEFAULT_INSTANCE;
        }

        public static c ea() {
            return DEFAULT_INSTANCE.K8();
        }

        public static c fa(c0 prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static c0 ga(InputStream input) throws IOException {
            return (c0) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static c0 ha(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (c0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c0 ia(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (c0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static c0 ja(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (c0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static c0 ka(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (c0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static c0 la(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (c0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c0 ma(InputStream input) throws IOException {
            return (c0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static c0 na(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (c0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static c0 oa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (c0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static c0 pa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (c0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static c0 qa(byte[] data) throws InvalidProtocolBufferException {
            return (c0) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static c0 ra(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (c0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<c0> sa() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta(int index) {
            aa();
            this.annotation_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua(int index, a value) {
            value.getClass();
            aa();
            this.annotation_.set(index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.InterfaceC0922d0
        public a L4(int index) {
            return this.annotation_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.InterfaceC0922d0
        public int M5() {
            return this.annotation_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new c0();
                case 2:
                    return new c(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"annotation_", a.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<c0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (c0.class) {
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

        public b ba(int index) {
            return this.annotation_.get(index);
        }

        public List<? extends b> ca() {
            return this.annotation_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.InterfaceC0922d0
        public List<a> l3() {
            return this.annotation_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public enum d implements r1.c {
        EDITION_UNKNOWN(0),
        EDITION_LEGACY(900),
        EDITION_PROTO2(EDITION_PROTO2_VALUE),
        EDITION_PROTO3(999),
        EDITION_2023(1000),
        EDITION_2024(1001),
        EDITION_1_TEST_ONLY(1),
        EDITION_2_TEST_ONLY(2),
        EDITION_99997_TEST_ONLY(EDITION_99997_TEST_ONLY_VALUE),
        EDITION_99998_TEST_ONLY(EDITION_99998_TEST_ONLY_VALUE),
        EDITION_99999_TEST_ONLY(EDITION_99999_TEST_ONLY_VALUE),
        EDITION_MAX(Integer.MAX_VALUE);

        public static final int EDITION_1_TEST_ONLY_VALUE = 1;
        public static final int EDITION_2023_VALUE = 1000;
        public static final int EDITION_2024_VALUE = 1001;
        public static final int EDITION_2_TEST_ONLY_VALUE = 2;
        public static final int EDITION_99997_TEST_ONLY_VALUE = 99997;
        public static final int EDITION_99998_TEST_ONLY_VALUE = 99998;
        public static final int EDITION_99999_TEST_ONLY_VALUE = 99999;
        public static final int EDITION_LEGACY_VALUE = 900;
        public static final int EDITION_MAX_VALUE = Integer.MAX_VALUE;
        public static final int EDITION_PROTO2_VALUE = 998;
        public static final int EDITION_PROTO3_VALUE = 999;
        public static final int EDITION_UNKNOWN_VALUE = 0;
        private static final r1.d<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: DescriptorProtos.java */
        class a implements r1.d<d> {
            a() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d a(int number) {
                return d.a(number);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        private static final class b implements r1.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final r1.e f86788a = new b();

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
            if (value == 0) {
                return EDITION_UNKNOWN;
            }
            if (value == 1) {
                return EDITION_1_TEST_ONLY;
            }
            if (value == 2) {
                return EDITION_2_TEST_ONLY;
            }
            if (value == 900) {
                return EDITION_LEGACY;
            }
            if (value == Integer.MAX_VALUE) {
                return EDITION_MAX;
            }
            switch (value) {
                case EDITION_PROTO2_VALUE:
                    return EDITION_PROTO2;
                case 999:
                    return EDITION_PROTO3;
                case 1000:
                    return EDITION_2023;
                case 1001:
                    return EDITION_2024;
                default:
                    switch (value) {
                        case EDITION_99997_TEST_ONLY_VALUE:
                            return EDITION_99997_TEST_ONLY;
                        case EDITION_99998_TEST_ONLY_VALUE:
                            return EDITION_99998_TEST_ONLY;
                        case EDITION_99999_TEST_ONLY_VALUE:
                            return EDITION_99999_TEST_ONLY;
                        default:
                            return null;
                    }
            }
        }

        public static r1.d<d> b() {
            return internalValueMap;
        }

        public static r1.e c() {
            return b.f86788a;
        }

        @Deprecated
        public static d d(int value) {
            return a(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.c
        public final int getNumber() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$d0, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface InterfaceC0922d0 extends p2 {
        c0.a L4(int index);

        int M5();

        List<c0.a> l3();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class e extends k1<e, a> implements f {
        private static final e DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile f3<e> PARSER = null;
        public static final int RESERVED_NAME_FIELD_NUMBER = 5;
        public static final int RESERVED_RANGE_FIELD_NUMBER = 4;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int bitField0_;
        private g options_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private r1.l<i> value_ = j3.e();
        private r1.l<b> reservedRange_ = j3.e();
        private r1.l<String> reservedName_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<e, a> implements f {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, i value) {
                g9();
                ((e) this.f86865b).ua(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public com.google.crypto.tink.shaded.protobuf.u B0(int index) {
                return ((e) this.f86865b).B0(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public i B3(int index) {
                return ((e) this.f86865b).B3(index);
            }

            public a B9(i.a builderForValue) {
                g9();
                ((e) this.f86865b).va(builderForValue.build());
                return this;
            }

            public a C9(i value) {
                g9();
                ((e) this.f86865b).va(value);
                return this;
            }

            public a D9() {
                g9();
                ((e) this.f86865b).wa();
                return this;
            }

            public a E9() {
                g9();
                ((e) this.f86865b).xa();
                return this;
            }

            public a F9() {
                g9();
                ((e) this.f86865b).ya();
                return this;
            }

            public a G9() {
                g9();
                ((e) this.f86865b).za();
                return this;
            }

            public a H9() {
                g9();
                ((e) this.f86865b).Aa();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public int I6() {
                return ((e) this.f86865b).I6();
            }

            public a I9(g value) {
                g9();
                ((e) this.f86865b).Ja(value);
                return this;
            }

            public a J9(int index) {
                g9();
                ((e) this.f86865b).Za(index);
                return this;
            }

            public a K9(int index) {
                g9();
                ((e) this.f86865b).ab(index);
                return this;
            }

            public a L9(String value) {
                g9();
                ((e) this.f86865b).bb(value);
                return this;
            }

            public a M9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((e) this.f86865b).cb(value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a N9(g.a builderForValue) {
                g9();
                ((e) this.f86865b).db((g) builderForValue.build());
                return this;
            }

            public a O9(g value) {
                g9();
                ((e) this.f86865b).db(value);
                return this;
            }

            public a P9(int index, String value) {
                g9();
                ((e) this.f86865b).eb(index, value);
                return this;
            }

            public a Q9(int index, b.a builderForValue) {
                g9();
                ((e) this.f86865b).fb(index, builderForValue.build());
                return this;
            }

            public a R9(int index, b value) {
                g9();
                ((e) this.f86865b).fb(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public String S0(int index) {
                return ((e) this.f86865b).S0(index);
            }

            public a S9(int index, i.a builderForValue) {
                g9();
                ((e) this.f86865b).gb(index, builderForValue.build());
                return this;
            }

            public a T9(int index, i value) {
                g9();
                ((e) this.f86865b).gb(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public List<String> V1() {
                return Collections.unmodifiableList(((e) this.f86865b).V1());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public com.google.crypto.tink.shaded.protobuf.u b() {
                return ((e) this.f86865b).b();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public int b1() {
                return ((e) this.f86865b).b1();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public String getName() {
                return ((e) this.f86865b).getName();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public g getOptions() {
                return ((e) this.f86865b).getOptions();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public List<i> k8() {
                return Collections.unmodifiableList(((e) this.f86865b).k8());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public List<b> l2() {
                return Collections.unmodifiableList(((e) this.f86865b).l2());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public int m2() {
                return ((e) this.f86865b).m2();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public boolean p() {
                return ((e) this.f86865b).p();
            }

            public a q9(Iterable<String> values) {
                g9();
                ((e) this.f86865b).na(values);
                return this;
            }

            public a r9(Iterable<? extends b> values) {
                g9();
                ((e) this.f86865b).oa(values);
                return this;
            }

            public a s9(Iterable<? extends i> values) {
                g9();
                ((e) this.f86865b).pa(values);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public boolean t() {
                return ((e) this.f86865b).t();
            }

            public a t9(String value) {
                g9();
                ((e) this.f86865b).qa(value);
                return this;
            }

            public a u9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((e) this.f86865b).ra(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f
            public b v1(int index) {
                return ((e) this.f86865b).v1(index);
            }

            public a v9(int index, b.a builderForValue) {
                g9();
                ((e) this.f86865b).sa(index, builderForValue.build());
                return this;
            }

            public a w9(int index, b value) {
                g9();
                ((e) this.f86865b).sa(index, value);
                return this;
            }

            public a x9(b.a builderForValue) {
                g9();
                ((e) this.f86865b).ta(builderForValue.build());
                return this;
            }

            public a y9(b value) {
                g9();
                ((e) this.f86865b).ta(value);
                return this;
            }

            public a z9(int index, i.a builderForValue) {
                g9();
                ((e) this.f86865b).ua(index, builderForValue.build());
                return this;
            }

            private a() {
                super(e.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class b extends k1<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int END_FIELD_NUMBER = 2;
            private static volatile f3<b> PARSER = null;
            public static final int START_FIELD_NUMBER = 1;
            private int bitField0_;
            private int end_;
            private int start_;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            public static final class a extends k1.b<b, a> implements c {
                /* synthetic */ a(a aVar) {
                    this();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.e.c
                public int B() {
                    return ((b) this.f86865b).B();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.e.c
                public int E() {
                    return ((b) this.f86865b).E();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.e.c
                public boolean P() {
                    return ((b) this.f86865b).P();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.e.c
                public boolean h0() {
                    return ((b) this.f86865b).h0();
                }

                public a q9() {
                    g9();
                    ((b) this.f86865b).U9();
                    return this;
                }

                public a r9() {
                    g9();
                    ((b) this.f86865b).V9();
                    return this;
                }

                public a s9(int value) {
                    g9();
                    ((b) this.f86865b).ma(value);
                    return this;
                }

                public a t9(int value) {
                    g9();
                    ((b) this.f86865b).na(value);
                    return this;
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
                }
            }

            static {
                b bVar = new b();
                DEFAULT_INSTANCE = bVar;
                k1.M9(b.class, bVar);
            }

            private b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void U9() {
                this.bitField0_ &= -3;
                this.end_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void V9() {
                this.bitField0_ &= -2;
                this.start_ = 0;
            }

            public static b W9() {
                return DEFAULT_INSTANCE;
            }

            public static a X9() {
                return DEFAULT_INSTANCE.K8();
            }

            public static a Y9(b prototype) {
                return DEFAULT_INSTANCE.L8(prototype);
            }

            public static b Z9(InputStream input) throws IOException {
                return (b) k1.u9(DEFAULT_INSTANCE, input);
            }

            public static b aa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b ba(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                return (b) k1.w9(DEFAULT_INSTANCE, data);
            }

            public static b ca(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static b da(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return (b) k1.y9(DEFAULT_INSTANCE, input);
            }

            public static b ea(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b fa(InputStream input) throws IOException {
                return (b) k1.A9(DEFAULT_INSTANCE, input);
            }

            public static b ga(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b ha(ByteBuffer data) throws InvalidProtocolBufferException {
                return (b) k1.C9(DEFAULT_INSTANCE, data);
            }

            public static b ia(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static b ja(byte[] data) throws InvalidProtocolBufferException {
                return (b) k1.E9(DEFAULT_INSTANCE, data);
            }

            public static b ka(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f3<b> la() {
                return DEFAULT_INSTANCE.p2();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ma(int value) {
                this.bitField0_ |= 2;
                this.end_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void na(int value) {
                this.bitField0_ |= 1;
                this.start_ = value;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.e.c
            public int B() {
                return this.start_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.e.c
            public int E() {
                return this.end_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1
            protected final Object O8(k1.i method, Object arg0, Object arg1) {
                f3 cVar;
                a aVar = null;
                switch (a.f86785a[method.ordinal()]) {
                    case 1:
                        return new b();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return new l3(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"bitField0_", "start_", "end_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        f3<b> f3Var = PARSER;
                        if (f3Var != null) {
                            return f3Var;
                        }
                        synchronized (b.class) {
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

            @Override // com.google.crypto.tink.shaded.protobuf.d0.e.c
            public boolean P() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.e.c
            public boolean h0() {
                return (this.bitField0_ & 1) != 0;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public interface c extends p2 {
            int B();

            int E();

            boolean P();

            boolean h0();
        }

        static {
            e eVar = new e();
            DEFAULT_INSTANCE = eVar;
            k1.M9(e.class, eVar);
        }

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Aa() {
            this.value_ = j3.e();
        }

        private void Ba() {
            r1.l<String> lVar = this.reservedName_;
            if (lVar.b0()) {
                return;
            }
            this.reservedName_ = k1.o9(lVar);
        }

        private void Ca() {
            r1.l<b> lVar = this.reservedRange_;
            if (lVar.b0()) {
                return;
            }
            this.reservedRange_ = k1.o9(lVar);
        }

        private void Da() {
            r1.l<i> lVar = this.value_;
            if (lVar.b0()) {
                return;
            }
            this.value_ = k1.o9(lVar);
        }

        public static e Ea() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ja(g value) {
            value.getClass();
            g gVar = this.options_;
            if (gVar == null || gVar == g.Ca()) {
                this.options_ = value;
            } else {
                g.a aVarHa = g.Ha(this.options_);
                aVarHa.l9(value);
                this.options_ = aVarHa.J1();
            }
            this.bitField0_ |= 2;
        }

        public static a Ka() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a La(e prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static e Ma(InputStream input) throws IOException {
            return (e) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static e Na(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (e) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static e Oa(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (e) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static e Pa(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (e) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static e Qa(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (e) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static e Ra(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (e) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static e Sa(InputStream input) throws IOException {
            return (e) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static e Ta(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (e) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static e Ua(ByteBuffer data) throws InvalidProtocolBufferException {
            return (e) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static e Va(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (e) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static e Wa(byte[] data) throws InvalidProtocolBufferException {
            return (e) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static e Xa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (e) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<e> Ya() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Za(int index) {
            Ca();
            this.reservedRange_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ab(int index) {
            Da();
            this.value_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bb(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cb(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.name_ = value.z0(r1.f86999b);
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void db(g value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void eb(int index, String value) {
            value.getClass();
            Ba();
            this.reservedName_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fb(int index, b value) {
            value.getClass();
            Ca();
            this.reservedRange_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb(int index, i value) {
            value.getClass();
            Da();
            this.value_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void na(Iterable<String> values) {
            Ba();
            a.AbstractC0915a.L8(values, this.reservedName_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void oa(Iterable<? extends b> values) {
            Ca();
            a.AbstractC0915a.L8(values, this.reservedRange_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pa(Iterable<? extends i> values) {
            Da();
            a.AbstractC0915a.L8(values, this.value_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qa(String value) {
            value.getClass();
            Ba();
            this.reservedName_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ra(com.google.crypto.tink.shaded.protobuf.u value) {
            Ba();
            r1.l<String> lVar = this.reservedName_;
            value.getClass();
            lVar.add(value.z0(r1.f86999b));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sa(int index, b value) {
            value.getClass();
            Ca();
            this.reservedRange_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta(b value) {
            value.getClass();
            Ca();
            this.reservedRange_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua(int index, i value) {
            value.getClass();
            Da();
            this.value_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void va(i value) {
            value.getClass();
            Da();
            this.value_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wa() {
            this.bitField0_ &= -2;
            this.name_ = DEFAULT_INSTANCE.name_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xa() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ya() {
            this.reservedName_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void za() {
            this.reservedRange_ = j3.e();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public com.google.crypto.tink.shaded.protobuf.u B0(int index) {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.reservedName_.get(index));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public i B3(int index) {
            return this.value_.get(index);
        }

        public c Fa(int index) {
            return this.reservedRange_.get(index);
        }

        public List<? extends c> Ga() {
            return this.reservedRange_;
        }

        public j Ha(int index) {
            return this.value_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public int I6() {
            return this.value_.size();
        }

        public List<? extends j> Ia() {
            return this.value_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0003\u0002\u0001ဈ\u0000\u0002Л\u0003ᐉ\u0001\u0004\u001b\u0005\u001a", new Object[]{"bitField0_", "name_", "value_", i.class, "options_", "reservedRange_", b.class, "reservedName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<e> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (e.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public String S0(int index) {
            return this.reservedName_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public List<String> V1() {
            return this.reservedName_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public com.google.crypto.tink.shaded.protobuf.u b() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.name_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public int b1() {
            return this.reservedRange_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public String getName() {
            return this.name_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public g getOptions() {
            g gVar = this.options_;
            return gVar == null ? g.Ca() : gVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public List<i> k8() {
            return this.value_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public List<b> l2() {
            return this.reservedRange_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public int m2() {
            return this.reservedName_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public boolean p() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public boolean t() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f
        public b v1(int index) {
            return this.reservedRange_.get(index);
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class e0 extends k1.e<e0, a> implements f0 {
        private static final e0 DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int DEPRECATED_LEGACY_JSON_FIELD_CONFLICTS_FIELD_NUMBER = 11;
        public static final int FEATURES_FIELD_NUMBER = 12;
        public static final int MAP_ENTRY_FIELD_NUMBER = 7;
        public static final int MESSAGE_SET_WIRE_FORMAT_FIELD_NUMBER = 1;
        public static final int NO_STANDARD_DESCRIPTOR_ACCESSOR_FIELD_NUMBER = 2;
        private static volatile f3<e0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean deprecatedLegacyJsonFieldConflicts_;
        private boolean deprecated_;
        private o features_;
        private boolean mapEntry_;
        private boolean messageSetWireFormat_;
        private boolean noStandardDescriptorAccessor_;
        private byte memoizedIsInitialized = 2;
        private r1.l<u0> uninterpretedOption_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.d<e0, a> implements f0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, u0 value) {
                g9();
                ((e0) this.f86865b).ya(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public boolean B5() {
                return ((e0) this.f86865b).B5();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public boolean B8() {
                return ((e0) this.f86865b).B8();
            }

            public a B9(u0.a builderForValue) {
                g9();
                ((e0) this.f86865b).za(builderForValue.build());
                return this;
            }

            public a C9(u0 value) {
                g9();
                ((e0) this.f86865b).za(value);
                return this;
            }

            public a D9() {
                g9();
                ((e0) this.f86865b).Aa();
                return this;
            }

            @Deprecated
            public a E9() {
                g9();
                ((e0) this.f86865b).Ba();
                return this;
            }

            public a F9() {
                g9();
                ((e0) this.f86865b).Ca();
                return this;
            }

            public a G9() {
                g9();
                ((e0) this.f86865b).Da();
                return this;
            }

            public a H9() {
                g9();
                ((e0) this.f86865b).Ea();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public boolean I8() {
                return ((e0) this.f86865b).I8();
            }

            public a I9() {
                g9();
                ((e0) this.f86865b).Fa();
                return this;
            }

            public a J9() {
                g9();
                ((e0) this.f86865b).Ga();
                return this;
            }

            public a K9(o value) {
                g9();
                ((e0) this.f86865b).La(value);
                return this;
            }

            public a L9(int index) {
                g9();
                ((e0) this.f86865b).bb(index);
                return this;
            }

            public a M9(boolean value) {
                g9();
                ((e0) this.f86865b).cb(value);
                return this;
            }

            @Deprecated
            public a N9(boolean value) {
                g9();
                ((e0) this.f86865b).db(value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a O9(o.a builderForValue) {
                g9();
                ((e0) this.f86865b).eb((o) builderForValue.build());
                return this;
            }

            public a P9(o value) {
                g9();
                ((e0) this.f86865b).eb(value);
                return this;
            }

            public a Q9(boolean value) {
                g9();
                ((e0) this.f86865b).fb(value);
                return this;
            }

            public a R9(boolean value) {
                g9();
                ((e0) this.f86865b).gb(value);
                return this;
            }

            public a S9(boolean value) {
                g9();
                ((e0) this.f86865b).hb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public boolean T5() {
                return ((e0) this.f86865b).T5();
            }

            public a T9(int index, u0.a builderForValue) {
                g9();
                ((e0) this.f86865b).ib(index, builderForValue.build());
                return this;
            }

            public a U9(int index, u0 value) {
                g9();
                ((e0) this.f86865b).ib(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            @Deprecated
            public boolean Z1() {
                return ((e0) this.f86865b).Z1();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            @Deprecated
            public boolean f1() {
                return ((e0) this.f86865b).f1();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public boolean h5() {
                return ((e0) this.f86865b).h5();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public boolean j() {
                return ((e0) this.f86865b).j();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public o k() {
                return ((e0) this.f86865b).k();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public List<u0> l() {
                return Collections.unmodifiableList(((e0) this.f86865b).l());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public u0 n(int index) {
                return ((e0) this.f86865b).n(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public int o() {
                return ((e0) this.f86865b).o();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public boolean p5() {
                return ((e0) this.f86865b).p5();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public boolean v() {
                return ((e0) this.f86865b).v();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
            public boolean w() {
                return ((e0) this.f86865b).w();
            }

            public a y9(Iterable<? extends u0> values) {
                g9();
                ((e0) this.f86865b).xa(values);
                return this;
            }

            public a z9(int index, u0.a builderForValue) {
                g9();
                ((e0) this.f86865b).ya(index, builderForValue.build());
                return this;
            }

            private a() {
                super(e0.DEFAULT_INSTANCE);
            }
        }

        static {
            e0 e0Var = new e0();
            DEFAULT_INSTANCE = e0Var;
            k1.M9(e0.class, e0Var);
        }

        private e0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Aa() {
            this.bitField0_ &= -5;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ba() {
            this.bitField0_ &= -17;
            this.deprecatedLegacyJsonFieldConflicts_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ca() {
            this.features_ = null;
            this.bitField0_ &= -33;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Da() {
            this.bitField0_ &= -9;
            this.mapEntry_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ea() {
            this.bitField0_ &= -2;
            this.messageSetWireFormat_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Fa() {
            this.bitField0_ &= -3;
            this.noStandardDescriptorAccessor_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ga() {
            this.uninterpretedOption_ = j3.e();
        }

        private void Ha() {
            r1.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.b0()) {
                return;
            }
            this.uninterpretedOption_ = k1.o9(lVar);
        }

        public static e0 Ia() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void La(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.wa()) {
                this.features_ = value;
            } else {
                o.a aVarYa = o.ya(this.features_);
                aVarYa.l9(value);
                this.features_ = aVarYa.J1();
            }
            this.bitField0_ |= 32;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Ma() {
            return (a) DEFAULT_INSTANCE.K8();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Na(e0 prototype) {
            return (a) DEFAULT_INSTANCE.L8(prototype);
        }

        public static e0 Oa(InputStream input) throws IOException {
            return (e0) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static e0 Pa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (e0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static e0 Qa(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (e0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static e0 Ra(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (e0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static e0 Sa(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (e0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static e0 Ta(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (e0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static e0 Ua(InputStream input) throws IOException {
            return (e0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static e0 Va(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (e0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static e0 Wa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (e0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static e0 Xa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (e0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static e0 Ya(byte[] data) throws InvalidProtocolBufferException {
            return (e0) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static e0 Za(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (e0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<e0> ab() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bb(int index) {
            Ha();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cb(boolean value) {
            this.bitField0_ |= 4;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void db(boolean value) {
            this.bitField0_ |= 16;
            this.deprecatedLegacyJsonFieldConflicts_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void eb(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fb(boolean value) {
            this.bitField0_ |= 8;
            this.mapEntry_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb(boolean value) {
            this.bitField0_ |= 1;
            this.messageSetWireFormat_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hb(boolean value) {
            this.bitField0_ |= 2;
            this.noStandardDescriptorAccessor_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ib(int index, u0 value) {
            value.getClass();
            Ha();
            this.uninterpretedOption_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xa(Iterable<? extends u0> values) {
            Ha();
            a.AbstractC0915a.L8(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ya(int index, u0 value) {
            value.getClass();
            Ha();
            this.uninterpretedOption_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void za(u0 value) {
            value.getClass();
            Ha();
            this.uninterpretedOption_.add(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public boolean B5() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public boolean B8() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public boolean I8() {
            return (this.bitField0_ & 1) != 0;
        }

        public v0 Ja(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> Ka() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new e0();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001ϧ\u0007\u0000\u0001\u0002\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0007ဇ\u0003\u000bဇ\u0004\fᐉ\u0005ϧЛ", new Object[]{"bitField0_", "messageSetWireFormat_", "noStandardDescriptorAccessor_", "deprecated_", "mapEntry_", "deprecatedLegacyJsonFieldConflicts_", "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<e0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (e0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public boolean T5() {
            return this.mapEntry_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        @Deprecated
        public boolean Z1() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        @Deprecated
        public boolean f1() {
            return this.deprecatedLegacyJsonFieldConflicts_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public boolean h5() {
            return this.messageSetWireFormat_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public boolean j() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public o k() {
            o oVar = this.features_;
            return oVar == null ? o.wa() : oVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public List<u0> l() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public u0 n(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public int o() {
            return this.uninterpretedOption_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public boolean p5() {
            return this.noStandardDescriptorAccessor_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public boolean v() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.f0
        public boolean w() {
            return this.deprecated_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface f extends p2 {
        com.google.crypto.tink.shaded.protobuf.u B0(int index);

        i B3(int index);

        int I6();

        String S0(int index);

        List<String> V1();

        com.google.crypto.tink.shaded.protobuf.u b();

        int b1();

        String getName();

        g getOptions();

        List<i> k8();

        List<e.b> l2();

        int m2();

        boolean p();

        boolean t();

        e.b v1(int index);
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface f0 extends k1.f<e0, e0.a> {
        boolean B5();

        boolean B8();

        boolean I8();

        boolean T5();

        @Deprecated
        boolean Z1();

        @Deprecated
        boolean f1();

        boolean h5();

        boolean j();

        o k();

        List<u0> l();

        u0 n(int index);

        int o();

        boolean p5();

        boolean v();

        boolean w();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class g extends k1.e<g, a> implements h {
        public static final int ALLOW_ALIAS_FIELD_NUMBER = 2;
        private static final g DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int DEPRECATED_LEGACY_JSON_FIELD_CONFLICTS_FIELD_NUMBER = 6;
        public static final int FEATURES_FIELD_NUMBER = 7;
        private static volatile f3<g> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private boolean allowAlias_;
        private int bitField0_;
        private boolean deprecatedLegacyJsonFieldConflicts_;
        private boolean deprecated_;
        private o features_;
        private byte memoizedIsInitialized = 2;
        private r1.l<u0> uninterpretedOption_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.d<g, a> implements h {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, u0 value) {
                g9();
                ((g) this.f86865b).ua(index, value);
                return this;
            }

            public a B9(u0.a builderForValue) {
                g9();
                ((g) this.f86865b).va(builderForValue.build());
                return this;
            }

            public a C9(u0 value) {
                g9();
                ((g) this.f86865b).va(value);
                return this;
            }

            public a D9() {
                g9();
                ((g) this.f86865b).wa();
                return this;
            }

            public a E9() {
                g9();
                ((g) this.f86865b).xa();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            public boolean F7() {
                return ((g) this.f86865b).F7();
            }

            @Deprecated
            public a F9() {
                g9();
                ((g) this.f86865b).ya();
                return this;
            }

            public a G9() {
                g9();
                ((g) this.f86865b).za();
                return this;
            }

            public a H9() {
                g9();
                ((g) this.f86865b).Aa();
                return this;
            }

            public a I9(o value) {
                g9();
                ((g) this.f86865b).Fa(value);
                return this;
            }

            public a J9(int index) {
                g9();
                ((g) this.f86865b).Va(index);
                return this;
            }

            public a K9(boolean value) {
                g9();
                ((g) this.f86865b).Wa(value);
                return this;
            }

            public a L9(boolean value) {
                g9();
                ((g) this.f86865b).Xa(value);
                return this;
            }

            @Deprecated
            public a M9(boolean value) {
                g9();
                ((g) this.f86865b).Ya(value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a N9(o.a builderForValue) {
                g9();
                ((g) this.f86865b).Za((o) builderForValue.build());
                return this;
            }

            public a O9(o value) {
                g9();
                ((g) this.f86865b).Za(value);
                return this;
            }

            public a P9(int index, u0.a builderForValue) {
                g9();
                ((g) this.f86865b).ab(index, builderForValue.build());
                return this;
            }

            public a Q9(int index, u0 value) {
                g9();
                ((g) this.f86865b).ab(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            @Deprecated
            public boolean Z1() {
                return ((g) this.f86865b).Z1();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            @Deprecated
            public boolean f1() {
                return ((g) this.f86865b).f1();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            public boolean j() {
                return ((g) this.f86865b).j();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            public o k() {
                return ((g) this.f86865b).k();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            public List<u0> l() {
                return Collections.unmodifiableList(((g) this.f86865b).l());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            public boolean m6() {
                return ((g) this.f86865b).m6();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            public u0 n(int index) {
                return ((g) this.f86865b).n(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            public int o() {
                return ((g) this.f86865b).o();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            public boolean v() {
                return ((g) this.f86865b).v();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h
            public boolean w() {
                return ((g) this.f86865b).w();
            }

            public a y9(Iterable<? extends u0> values) {
                g9();
                ((g) this.f86865b).ta(values);
                return this;
            }

            public a z9(int index, u0.a builderForValue) {
                g9();
                ((g) this.f86865b).ua(index, builderForValue.build());
                return this;
            }

            private a() {
                super(g.DEFAULT_INSTANCE);
            }
        }

        static {
            g gVar = new g();
            DEFAULT_INSTANCE = gVar;
            k1.M9(g.class, gVar);
        }

        private g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Aa() {
            this.uninterpretedOption_ = j3.e();
        }

        private void Ba() {
            r1.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.b0()) {
                return;
            }
            this.uninterpretedOption_ = k1.o9(lVar);
        }

        public static g Ca() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Fa(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.wa()) {
                this.features_ = value;
            } else {
                o.a aVarYa = o.ya(this.features_);
                aVarYa.l9(value);
                this.features_ = aVarYa.J1();
            }
            this.bitField0_ |= 8;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Ga() {
            return (a) DEFAULT_INSTANCE.K8();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Ha(g prototype) {
            return (a) DEFAULT_INSTANCE.L8(prototype);
        }

        public static g Ia(InputStream input) throws IOException {
            return (g) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static g Ja(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (g) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static g Ka(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (g) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static g La(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (g) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static g Ma(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (g) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static g Na(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (g) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static g Oa(InputStream input) throws IOException {
            return (g) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static g Pa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (g) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static g Qa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (g) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static g Ra(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (g) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static g Sa(byte[] data) throws InvalidProtocolBufferException {
            return (g) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static g Ta(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (g) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<g> Ua() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Va(int index) {
            Ba();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Wa(boolean value) {
            this.bitField0_ |= 1;
            this.allowAlias_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Xa(boolean value) {
            this.bitField0_ |= 2;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ya(boolean value) {
            this.bitField0_ |= 4;
            this.deprecatedLegacyJsonFieldConflicts_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Za(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ab(int index, u0 value) {
            value.getClass();
            Ba();
            this.uninterpretedOption_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta(Iterable<? extends u0> values) {
            Ba();
            a.AbstractC0915a.L8(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua(int index, u0 value) {
            value.getClass();
            Ba();
            this.uninterpretedOption_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void va(u0 value) {
            value.getClass();
            Ba();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wa() {
            this.bitField0_ &= -2;
            this.allowAlias_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xa() {
            this.bitField0_ &= -3;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ya() {
            this.bitField0_ &= -5;
            this.deprecatedLegacyJsonFieldConflicts_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void za() {
            this.features_ = null;
            this.bitField0_ &= -9;
        }

        public v0 Da(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> Ea() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        public boolean F7() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new g();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0002ϧ\u0005\u0000\u0001\u0002\u0002ဇ\u0000\u0003ဇ\u0001\u0006ဇ\u0002\u0007ᐉ\u0003ϧЛ", new Object[]{"bitField0_", "allowAlias_", "deprecated_", "deprecatedLegacyJsonFieldConflicts_", "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<g> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (g.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        @Deprecated
        public boolean Z1() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        @Deprecated
        public boolean f1() {
            return this.deprecatedLegacyJsonFieldConflicts_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        public boolean j() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        public o k() {
            o oVar = this.features_;
            return oVar == null ? o.wa() : oVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        public List<u0> l() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        public boolean m6() {
            return this.allowAlias_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        public u0 n(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        public int o() {
            return this.uninterpretedOption_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        public boolean v() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h
        public boolean w() {
            return this.deprecated_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class g0 extends k1<g0, a> implements h0 {
        public static final int CLIENT_STREAMING_FIELD_NUMBER = 5;
        private static final g0 DEFAULT_INSTANCE;
        public static final int INPUT_TYPE_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 4;
        public static final int OUTPUT_TYPE_FIELD_NUMBER = 3;
        private static volatile f3<g0> PARSER = null;
        public static final int SERVER_STREAMING_FIELD_NUMBER = 6;
        private int bitField0_;
        private boolean clientStreaming_;
        private i0 options_;
        private boolean serverStreaming_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private String inputType_ = "";
        private String outputType_ = "";

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<g0, a> implements h0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(String value) {
                g9();
                ((g0) this.f86865b).Ga(value);
                return this;
            }

            public a B9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((g0) this.f86865b).Ha(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public boolean C8() {
                return ((g0) this.f86865b).C8();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a C9(i0.a builderForValue) {
                g9();
                ((g0) this.f86865b).Ia((i0) builderForValue.build());
                return this;
            }

            public a D9(i0 value) {
                g9();
                ((g0) this.f86865b).Ia(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public com.google.crypto.tink.shaded.protobuf.u E8() {
                return ((g0) this.f86865b).E8();
            }

            public a E9(String value) {
                g9();
                ((g0) this.f86865b).Ja(value);
                return this;
            }

            public a F9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((g0) this.f86865b).Ka(value);
                return this;
            }

            public a G9(boolean value) {
                g9();
                ((g0) this.f86865b).La(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public com.google.crypto.tink.shaded.protobuf.u P6() {
                return ((g0) this.f86865b).P6();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public com.google.crypto.tink.shaded.protobuf.u b() {
                return ((g0) this.f86865b).b();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public boolean b8() {
                return ((g0) this.f86865b).b8();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public String getInputType() {
                return ((g0) this.f86865b).getInputType();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public String getName() {
                return ((g0) this.f86865b).getName();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public i0 getOptions() {
                return ((g0) this.f86865b).getOptions();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public boolean h4() {
                return ((g0) this.f86865b).h4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public boolean i8() {
                return ((g0) this.f86865b).i8();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public boolean j3() {
                return ((g0) this.f86865b).j3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public boolean p() {
                return ((g0) this.f86865b).p();
            }

            public a q9() {
                g9();
                ((g0) this.f86865b).ga();
                return this;
            }

            public a r9() {
                g9();
                ((g0) this.f86865b).ha();
                return this;
            }

            public a s9() {
                g9();
                ((g0) this.f86865b).ia();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public boolean t() {
                return ((g0) this.f86865b).t();
            }

            public a t9() {
                g9();
                ((g0) this.f86865b).ja();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public boolean u5() {
                return ((g0) this.f86865b).u5();
            }

            public a u9() {
                g9();
                ((g0) this.f86865b).ka();
                return this;
            }

            public a v9() {
                g9();
                ((g0) this.f86865b).la();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
            public String w3() {
                return ((g0) this.f86865b).w3();
            }

            public a w9(i0 value) {
                g9();
                ((g0) this.f86865b).na(value);
                return this;
            }

            public a x9(boolean value) {
                g9();
                ((g0) this.f86865b).Da(value);
                return this;
            }

            public a y9(String value) {
                g9();
                ((g0) this.f86865b).Ea(value);
                return this;
            }

            public a z9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((g0) this.f86865b).Fa(value);
                return this;
            }

            private a() {
                super(g0.DEFAULT_INSTANCE);
            }
        }

        static {
            g0 g0Var = new g0();
            DEFAULT_INSTANCE = g0Var;
            k1.M9(g0.class, g0Var);
        }

        private g0() {
        }

        public static g0 Aa(byte[] data) throws InvalidProtocolBufferException {
            return (g0) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static g0 Ba(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (g0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<g0> Ca() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Da(boolean value) {
            this.bitField0_ |= 16;
            this.clientStreaming_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ea(String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.inputType_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Fa(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.inputType_ = value.z0(r1.f86999b);
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ga(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ha(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.name_ = value.z0(r1.f86999b);
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ia(i0 value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ja(String value) {
            value.getClass();
            this.bitField0_ |= 4;
            this.outputType_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ka(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.outputType_ = value.z0(r1.f86999b);
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void La(boolean value) {
            this.bitField0_ |= 32;
            this.serverStreaming_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ga() {
            this.bitField0_ &= -17;
            this.clientStreaming_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ha() {
            this.bitField0_ &= -3;
            this.inputType_ = DEFAULT_INSTANCE.inputType_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ia() {
            this.bitField0_ &= -2;
            this.name_ = DEFAULT_INSTANCE.name_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ja() {
            this.options_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ka() {
            this.bitField0_ &= -5;
            this.outputType_ = DEFAULT_INSTANCE.outputType_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void la() {
            this.bitField0_ &= -33;
            this.serverStreaming_ = false;
        }

        public static g0 ma() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void na(i0 value) {
            value.getClass();
            i0 i0Var = this.options_;
            if (i0Var == null || i0Var == i0.za()) {
                this.options_ = value;
            } else {
                i0.a aVarEa = i0.Ea(this.options_);
                aVarEa.l9(value);
                this.options_ = aVarEa.J1();
            }
            this.bitField0_ |= 8;
        }

        public static a oa() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a pa(g0 prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static g0 qa(InputStream input) throws IOException {
            return (g0) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static g0 ra(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (g0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static g0 sa(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (g0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static g0 ta(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (g0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static g0 ua(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (g0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static g0 va(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (g0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static g0 wa(InputStream input) throws IOException {
            return (g0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static g0 xa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (g0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static g0 ya(ByteBuffer data) throws InvalidProtocolBufferException {
            return (g0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static g0 za(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (g0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public boolean C8() {
            return this.clientStreaming_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public com.google.crypto.tink.shaded.protobuf.u E8() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.inputType_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new g0();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ᐉ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"bitField0_", "name_", "inputType_", "outputType_", "options_", "clientStreaming_", "serverStreaming_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<g0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (g0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public com.google.crypto.tink.shaded.protobuf.u P6() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.outputType_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public com.google.crypto.tink.shaded.protobuf.u b() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.name_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public boolean b8() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public String getInputType() {
            return this.inputType_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public String getName() {
            return this.name_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public i0 getOptions() {
            i0 i0Var = this.options_;
            return i0Var == null ? i0.za() : i0Var;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public boolean h4() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public boolean i8() {
            return this.serverStreaming_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public boolean j3() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public boolean p() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public boolean t() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public boolean u5() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.h0
        public String w3() {
            return this.outputType_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface h extends k1.f<g, g.a> {
        boolean F7();

        @Deprecated
        boolean Z1();

        @Deprecated
        boolean f1();

        boolean j();

        o k();

        List<u0> l();

        boolean m6();

        u0 n(int index);

        int o();

        boolean v();

        boolean w();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface h0 extends p2 {
        boolean C8();

        com.google.crypto.tink.shaded.protobuf.u E8();

        com.google.crypto.tink.shaded.protobuf.u P6();

        com.google.crypto.tink.shaded.protobuf.u b();

        boolean b8();

        String getInputType();

        String getName();

        i0 getOptions();

        boolean h4();

        boolean i8();

        boolean j3();

        boolean p();

        boolean t();

        boolean u5();

        String w3();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class i extends k1<i, a> implements j {
        private static final i DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NUMBER_FIELD_NUMBER = 2;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile f3<i> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private int number_;
        private k options_;

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<i, a> implements j {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j
            public com.google.crypto.tink.shaded.protobuf.u b() {
                return ((i) this.f86865b).b();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j
            public String getName() {
                return ((i) this.f86865b).getName();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j
            public int getNumber() {
                return ((i) this.f86865b).getNumber();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j
            public k getOptions() {
                return ((i) this.f86865b).getOptions();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j
            public boolean n0() {
                return ((i) this.f86865b).n0();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j
            public boolean p() {
                return ((i) this.f86865b).p();
            }

            public a q9() {
                g9();
                ((i) this.f86865b).Y9();
                return this;
            }

            public a r9() {
                g9();
                ((i) this.f86865b).Z9();
                return this;
            }

            public a s9() {
                g9();
                ((i) this.f86865b).aa();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j
            public boolean t() {
                return ((i) this.f86865b).t();
            }

            public a t9(k value) {
                g9();
                ((i) this.f86865b).ca(value);
                return this;
            }

            public a u9(String value) {
                g9();
                ((i) this.f86865b).sa(value);
                return this;
            }

            public a v9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((i) this.f86865b).ta(value);
                return this;
            }

            public a w9(int value) {
                g9();
                ((i) this.f86865b).ua(value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a x9(k.a builderForValue) {
                g9();
                ((i) this.f86865b).va((k) builderForValue.build());
                return this;
            }

            public a y9(k value) {
                g9();
                ((i) this.f86865b).va(value);
                return this;
            }

            private a() {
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
        public void Y9() {
            this.bitField0_ &= -2;
            this.name_ = DEFAULT_INSTANCE.name_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z9() {
            this.bitField0_ &= -3;
            this.number_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void aa() {
            this.options_ = null;
            this.bitField0_ &= -5;
        }

        public static i ba() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ca(k value) {
            value.getClass();
            k kVar = this.options_;
            if (kVar == null || kVar == k.Da()) {
                this.options_ = value;
            } else {
                k.a aVarJa = k.Ja(this.options_);
                aVarJa.l9(value);
                this.options_ = aVarJa.J1();
            }
            this.bitField0_ |= 4;
        }

        public static a da() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a ea(i prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static i fa(InputStream input) throws IOException {
            return (i) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static i ga(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (i) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static i ha(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (i) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static i ia(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (i) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static i ja(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (i) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static i ka(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (i) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static i la(InputStream input) throws IOException {
            return (i) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static i ma(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (i) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static i na(ByteBuffer data) throws InvalidProtocolBufferException {
            return (i) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static i oa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (i) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static i pa(byte[] data) throws InvalidProtocolBufferException {
            return (i) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static i qa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (i) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<i> ra() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sa(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.name_ = value.z0(r1.f86999b);
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua(int value) {
            this.bitField0_ |= 2;
            this.number_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void va(k value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 4;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new i();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002င\u0001\u0003ᐉ\u0002", new Object[]{"bitField0_", "name_", "number_", "options_"});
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j
        public com.google.crypto.tink.shaded.protobuf.u b() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.name_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j
        public String getName() {
            return this.name_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j
        public int getNumber() {
            return this.number_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j
        public k getOptions() {
            k kVar = this.options_;
            return kVar == null ? k.Da() : kVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j
        public boolean n0() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j
        public boolean p() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j
        public boolean t() {
            return (this.bitField0_ & 1) != 0;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class i0 extends k1.e<i0, a> implements j0 {
        private static final i0 DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 33;
        public static final int FEATURES_FIELD_NUMBER = 35;
        public static final int IDEMPOTENCY_LEVEL_FIELD_NUMBER = 34;
        private static volatile f3<i0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean deprecated_;
        private o features_;
        private int idempotencyLevel_;
        private byte memoizedIsInitialized = 2;
        private r1.l<u0> uninterpretedOption_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.d<i0, a> implements j0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, u0 value) {
                g9();
                ((i0) this.f86865b).sa(index, value);
                return this;
            }

            public a B9(u0.a builderForValue) {
                g9();
                ((i0) this.f86865b).ta(builderForValue.build());
                return this;
            }

            public a C9(u0 value) {
                g9();
                ((i0) this.f86865b).ta(value);
                return this;
            }

            public a D9() {
                g9();
                ((i0) this.f86865b).ua();
                return this;
            }

            public a E9() {
                g9();
                ((i0) this.f86865b).va();
                return this;
            }

            public a F9() {
                g9();
                ((i0) this.f86865b).wa();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
            public b G5() {
                return ((i0) this.f86865b).G5();
            }

            public a G9() {
                g9();
                ((i0) this.f86865b).xa();
                return this;
            }

            public a H9(o value) {
                g9();
                ((i0) this.f86865b).Ca(value);
                return this;
            }

            public a I9(int index) {
                g9();
                ((i0) this.f86865b).Sa(index);
                return this;
            }

            public a J9(boolean value) {
                g9();
                ((i0) this.f86865b).Ta(value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a K9(o.a builderForValue) {
                g9();
                ((i0) this.f86865b).Ua((o) builderForValue.build());
                return this;
            }

            public a L9(o value) {
                g9();
                ((i0) this.f86865b).Ua(value);
                return this;
            }

            public a M9(b value) {
                g9();
                ((i0) this.f86865b).Va(value);
                return this;
            }

            public a N9(int index, u0.a builderForValue) {
                g9();
                ((i0) this.f86865b).Wa(index, builderForValue.build());
                return this;
            }

            public a O9(int index, u0 value) {
                g9();
                ((i0) this.f86865b).Wa(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
            public boolean f4() {
                return ((i0) this.f86865b).f4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
            public boolean j() {
                return ((i0) this.f86865b).j();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
            public o k() {
                return ((i0) this.f86865b).k();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
            public List<u0> l() {
                return Collections.unmodifiableList(((i0) this.f86865b).l());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
            public u0 n(int index) {
                return ((i0) this.f86865b).n(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
            public int o() {
                return ((i0) this.f86865b).o();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
            public boolean v() {
                return ((i0) this.f86865b).v();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
            public boolean w() {
                return ((i0) this.f86865b).w();
            }

            public a y9(Iterable<? extends u0> values) {
                g9();
                ((i0) this.f86865b).ra(values);
                return this;
            }

            public a z9(int index, u0.a builderForValue) {
                g9();
                ((i0) this.f86865b).sa(index, builderForValue.build());
                return this;
            }

            private a() {
                super(i0.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum b implements r1.c {
            IDEMPOTENCY_UNKNOWN(0),
            NO_SIDE_EFFECTS(1),
            IDEMPOTENT(2);

            public static final int IDEMPOTENCY_UNKNOWN_VALUE = 0;
            public static final int IDEMPOTENT_VALUE = 2;
            public static final int NO_SIDE_EFFECTS_VALUE = 1;
            private static final r1.d<b> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<b> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public b a(int number) {
                    return b.a(number);
                }
            }

            /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$i0$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class C0923b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86789a = new C0923b();

                private C0923b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return b.a(number) != null;
                }
            }

            b(int value) {
                this.value = value;
            }

            public static b a(int value) {
                if (value == 0) {
                    return IDEMPOTENCY_UNKNOWN;
                }
                if (value == 1) {
                    return NO_SIDE_EFFECTS;
                }
                if (value != 2) {
                    return null;
                }
                return IDEMPOTENT;
            }

            public static r1.d<b> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return C0923b.f86789a;
            }

            @Deprecated
            public static b d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            i0 i0Var = new i0();
            DEFAULT_INSTANCE = i0Var;
            k1.M9(i0.class, i0Var);
        }

        private i0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ca(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.wa()) {
                this.features_ = value;
            } else {
                o.a aVarYa = o.ya(this.features_);
                aVarYa.l9(value);
                this.features_ = aVarYa.J1();
            }
            this.bitField0_ |= 4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Da() {
            return (a) DEFAULT_INSTANCE.K8();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Ea(i0 prototype) {
            return (a) DEFAULT_INSTANCE.L8(prototype);
        }

        public static i0 Fa(InputStream input) throws IOException {
            return (i0) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static i0 Ga(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (i0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static i0 Ha(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (i0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static i0 Ia(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (i0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static i0 Ja(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (i0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static i0 Ka(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (i0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static i0 La(InputStream input) throws IOException {
            return (i0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static i0 Ma(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (i0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static i0 Na(ByteBuffer data) throws InvalidProtocolBufferException {
            return (i0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static i0 Oa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (i0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static i0 Pa(byte[] data) throws InvalidProtocolBufferException {
            return (i0) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static i0 Qa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (i0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<i0> Ra() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Sa(int index) {
            ya();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ta(boolean value) {
            this.bitField0_ |= 1;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ua(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Va(b value) {
            this.idempotencyLevel_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Wa(int index, u0 value) {
            value.getClass();
            ya();
            this.uninterpretedOption_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ra(Iterable<? extends u0> values) {
            ya();
            a.AbstractC0915a.L8(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sa(int index, u0 value) {
            value.getClass();
            ya();
            this.uninterpretedOption_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta(u0 value) {
            value.getClass();
            ya();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua() {
            this.bitField0_ &= -2;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void va() {
            this.features_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wa() {
            this.bitField0_ &= -3;
            this.idempotencyLevel_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xa() {
            this.uninterpretedOption_ = j3.e();
        }

        private void ya() {
            r1.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.b0()) {
                return;
            }
            this.uninterpretedOption_ = k1.o9(lVar);
        }

        public static i0 za() {
            return DEFAULT_INSTANCE;
        }

        public v0 Aa(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> Ba() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
        public b G5() {
            b bVarA = b.a(this.idempotencyLevel_);
            return bVarA == null ? b.IDEMPOTENCY_UNKNOWN : bVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new i0();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001!ϧ\u0004\u0000\u0001\u0002!ဇ\u0000\"᠌\u0001#ᐉ\u0002ϧЛ", new Object[]{"bitField0_", "deprecated_", "idempotencyLevel_", b.C0923b.f86789a, "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<i0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (i0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
        public boolean f4() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
        public boolean j() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
        public o k() {
            o oVar = this.features_;
            return oVar == null ? o.wa() : oVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
        public List<u0> l() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
        public u0 n(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
        public int o() {
            return this.uninterpretedOption_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
        public boolean v() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.j0
        public boolean w() {
            return this.deprecated_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface j extends p2 {
        com.google.crypto.tink.shaded.protobuf.u b();

        String getName();

        int getNumber();

        k getOptions();

        boolean n0();

        boolean p();

        boolean t();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface j0 extends k1.f<i0, i0.a> {
        i0.b G5();

        boolean f4();

        boolean j();

        o k();

        List<u0> l();

        u0 n(int index);

        int o();

        boolean v();

        boolean w();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class k extends k1.e<k, a> implements l {
        public static final int DEBUG_REDACT_FIELD_NUMBER = 3;
        private static final k DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 1;
        public static final int FEATURES_FIELD_NUMBER = 2;
        public static final int FEATURE_SUPPORT_FIELD_NUMBER = 4;
        private static volatile f3<k> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean debugRedact_;
        private boolean deprecated_;
        private u.f featureSupport_;
        private o features_;
        private byte memoizedIsInitialized = 2;
        private r1.l<u0> uninterpretedOption_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.d<k, a> implements l {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, u0 value) {
                g9();
                ((k) this.f86865b).va(index, value);
                return this;
            }

            public a B9(u0.a builderForValue) {
                g9();
                ((k) this.f86865b).wa(builderForValue.build());
                return this;
            }

            public a C9(u0 value) {
                g9();
                ((k) this.f86865b).wa(value);
                return this;
            }

            public a D9() {
                g9();
                ((k) this.f86865b).xa();
                return this;
            }

            public a E9() {
                g9();
                ((k) this.f86865b).ya();
                return this;
            }

            public a F9() {
                g9();
                ((k) this.f86865b).za();
                return this;
            }

            public a G9() {
                g9();
                ((k) this.f86865b).Aa();
                return this;
            }

            public a H9() {
                g9();
                ((k) this.f86865b).Ba();
                return this;
            }

            public a I9(u.f value) {
                g9();
                ((k) this.f86865b).Ga(value);
                return this;
            }

            public a J9(o value) {
                g9();
                ((k) this.f86865b).Ha(value);
                return this;
            }

            public a K9(int index) {
                g9();
                ((k) this.f86865b).Xa(index);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public boolean L1() {
                return ((k) this.f86865b).L1();
            }

            public a L9(boolean value) {
                g9();
                ((k) this.f86865b).Ya(value);
                return this;
            }

            public a M9(boolean value) {
                g9();
                ((k) this.f86865b).Za(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public u.f N0() {
                return ((k) this.f86865b).N0();
            }

            public a N9(u.f.a builderForValue) {
                g9();
                ((k) this.f86865b).ab(builderForValue.build());
                return this;
            }

            public a O9(u.f value) {
                g9();
                ((k) this.f86865b).ab(value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a P9(o.a builderForValue) {
                g9();
                ((k) this.f86865b).bb((o) builderForValue.build());
                return this;
            }

            public a Q9(o value) {
                g9();
                ((k) this.f86865b).bb(value);
                return this;
            }

            public a R9(int index, u0.a builderForValue) {
                g9();
                ((k) this.f86865b).cb(index, builderForValue.build());
                return this;
            }

            public a S9(int index, u0 value) {
                g9();
                ((k) this.f86865b).cb(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public boolean T1() {
                return ((k) this.f86865b).T1();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public boolean j() {
                return ((k) this.f86865b).j();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public o k() {
                return ((k) this.f86865b).k();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public List<u0> l() {
                return Collections.unmodifiableList(((k) this.f86865b).l());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public boolean m1() {
                return ((k) this.f86865b).m1();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public u0 n(int index) {
                return ((k) this.f86865b).n(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public int o() {
                return ((k) this.f86865b).o();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public boolean v() {
                return ((k) this.f86865b).v();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l
            public boolean w() {
                return ((k) this.f86865b).w();
            }

            public a y9(Iterable<? extends u0> values) {
                g9();
                ((k) this.f86865b).ua(values);
                return this;
            }

            public a z9(int index, u0.a builderForValue) {
                g9();
                ((k) this.f86865b).va(index, builderForValue.build());
                return this;
            }

            private a() {
                super(k.DEFAULT_INSTANCE);
            }
        }

        static {
            k kVar = new k();
            DEFAULT_INSTANCE = kVar;
            k1.M9(k.class, kVar);
        }

        private k() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Aa() {
            this.features_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ba() {
            this.uninterpretedOption_ = j3.e();
        }

        private void Ca() {
            r1.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.b0()) {
                return;
            }
            this.uninterpretedOption_ = k1.o9(lVar);
        }

        public static k Da() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ga(u.f value) {
            value.getClass();
            u.f fVar = this.featureSupport_;
            if (fVar == null || fVar == u.f.da()) {
                this.featureSupport_ = value;
            } else {
                u.f.a aVarFa = u.f.fa(this.featureSupport_);
                aVarFa.l9(value);
                this.featureSupport_ = aVarFa.J1();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ha(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.wa()) {
                this.features_ = value;
            } else {
                o.a aVarYa = o.ya(this.features_);
                aVarYa.l9(value);
                this.features_ = aVarYa.J1();
            }
            this.bitField0_ |= 2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Ia() {
            return (a) DEFAULT_INSTANCE.K8();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Ja(k prototype) {
            return (a) DEFAULT_INSTANCE.L8(prototype);
        }

        public static k Ka(InputStream input) throws IOException {
            return (k) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static k La(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (k) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static k Ma(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (k) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static k Na(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (k) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static k Oa(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (k) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static k Pa(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (k) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static k Qa(InputStream input) throws IOException {
            return (k) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static k Ra(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (k) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static k Sa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (k) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static k Ta(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (k) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static k Ua(byte[] data) throws InvalidProtocolBufferException {
            return (k) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static k Va(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (k) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<k> Wa() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Xa(int index) {
            Ca();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ya(boolean value) {
            this.bitField0_ |= 4;
            this.debugRedact_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Za(boolean value) {
            this.bitField0_ |= 1;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ab(u.f value) {
            value.getClass();
            this.featureSupport_ = value;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bb(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cb(int index, u0 value) {
            value.getClass();
            Ca();
            this.uninterpretedOption_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua(Iterable<? extends u0> values) {
            Ca();
            a.AbstractC0915a.L8(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void va(int index, u0 value) {
            value.getClass();
            Ca();
            this.uninterpretedOption_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wa(u0 value) {
            value.getClass();
            Ca();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xa() {
            this.bitField0_ &= -5;
            this.debugRedact_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ya() {
            this.bitField0_ &= -2;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void za() {
            this.featureSupport_ = null;
            this.bitField0_ &= -9;
        }

        public v0 Ea(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> Fa() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public boolean L1() {
            return this.debugRedact_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public u.f N0() {
            u.f fVar = this.featureSupport_;
            return fVar == null ? u.f.da() : fVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new k();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001ϧ\u0005\u0000\u0001\u0002\u0001ဇ\u0000\u0002ᐉ\u0001\u0003ဇ\u0002\u0004ဉ\u0003ϧЛ", new Object[]{"bitField0_", "deprecated_", "features_", "debugRedact_", "featureSupport_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<k> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (k.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public boolean T1() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public boolean j() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public o k() {
            o oVar = this.features_;
            return oVar == null ? o.wa() : oVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public List<u0> l() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public boolean m1() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public u0 n(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public int o() {
            return this.uninterpretedOption_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public boolean v() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l
        public boolean w() {
            return this.deprecated_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class k0 extends k1<k0, a> implements l0 {
        private static final k0 DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 2;
        private static volatile f3<k0> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private m0 options_;

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<k0, a> implements l0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l0
            public com.google.crypto.tink.shaded.protobuf.u b() {
                return ((k0) this.f86865b).b();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l0
            public String getName() {
                return ((k0) this.f86865b).getName();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l0
            public m0 getOptions() {
                return ((k0) this.f86865b).getOptions();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l0
            public boolean p() {
                return ((k0) this.f86865b).p();
            }

            public a q9() {
                g9();
                ((k0) this.f86865b).W9();
                return this;
            }

            public a r9() {
                g9();
                ((k0) this.f86865b).X9();
                return this;
            }

            public a s9(m0 value) {
                g9();
                ((k0) this.f86865b).Z9(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.l0
            public boolean t() {
                return ((k0) this.f86865b).t();
            }

            public a t9(String value) {
                g9();
                ((k0) this.f86865b).pa(value);
                return this;
            }

            public a u9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((k0) this.f86865b).qa(value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a v9(m0.a builderForValue) {
                g9();
                ((k0) this.f86865b).ra((m0) builderForValue.build());
                return this;
            }

            public a w9(m0 value) {
                g9();
                ((k0) this.f86865b).ra(value);
                return this;
            }

            private a() {
                super(k0.DEFAULT_INSTANCE);
            }
        }

        static {
            k0 k0Var = new k0();
            DEFAULT_INSTANCE = k0Var;
            k1.M9(k0.class, k0Var);
        }

        private k0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void W9() {
            this.bitField0_ &= -2;
            this.name_ = DEFAULT_INSTANCE.name_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X9() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        public static k0 Y9() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z9(m0 value) {
            value.getClass();
            m0 m0Var = this.options_;
            if (m0Var == null || m0Var == m0.ta()) {
                this.options_ = value;
            } else {
                m0.a aVarYa = m0.ya(this.options_);
                aVarYa.l9(value);
                this.options_ = aVarYa.J1();
            }
            this.bitField0_ |= 2;
        }

        public static a aa() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a ba(k0 prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static k0 ca(InputStream input) throws IOException {
            return (k0) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static k0 da(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (k0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static k0 ea(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (k0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static k0 fa(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (k0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static k0 ga(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (k0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static k0 ha(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (k0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static k0 ia(InputStream input) throws IOException {
            return (k0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static k0 ja(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (k0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static k0 ka(ByteBuffer data) throws InvalidProtocolBufferException {
            return (k0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static k0 la(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (k0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static k0 ma(byte[] data) throws InvalidProtocolBufferException {
            return (k0) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static k0 na(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (k0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<k0> oa() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pa(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qa(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.name_ = value.z0(r1.f86999b);
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ra(m0 value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new k0();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᐉ\u0001", new Object[]{"bitField0_", "name_", "options_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<k0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (k0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l0
        public com.google.crypto.tink.shaded.protobuf.u b() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.name_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l0
        public String getName() {
            return this.name_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l0
        public m0 getOptions() {
            m0 m0Var = this.options_;
            return m0Var == null ? m0.ta() : m0Var;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l0
        public boolean p() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.l0
        public boolean t() {
            return (this.bitField0_ & 1) != 0;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface l extends k1.f<k, k.a> {
        boolean L1();

        u.f N0();

        boolean T1();

        boolean j();

        o k();

        List<u0> l();

        boolean m1();

        u0 n(int index);

        int o();

        boolean v();

        boolean w();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface l0 extends p2 {
        com.google.crypto.tink.shaded.protobuf.u b();

        String getName();

        m0 getOptions();

        boolean p();

        boolean t();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class m extends k1.e<m, a> implements n {
        public static final int DECLARATION_FIELD_NUMBER = 2;
        private static final m DEFAULT_INSTANCE;
        public static final int FEATURES_FIELD_NUMBER = 50;
        private static volatile f3<m> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        public static final int VERIFICATION_FIELD_NUMBER = 3;
        private int bitField0_;
        private o features_;
        private byte memoizedIsInitialized = 2;
        private r1.l<u0> uninterpretedOption_ = j3.e();
        private r1.l<b> declaration_ = j3.e();
        private int verification_ = 1;

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.d<m, a> implements n {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, b.a builderForValue) {
                g9();
                ((m) this.f86865b).xa(index, builderForValue.build());
                return this;
            }

            public a B9(int index, b value) {
                g9();
                ((m) this.f86865b).xa(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n
            public List<b> C3() {
                return Collections.unmodifiableList(((m) this.f86865b).C3());
            }

            public a C9(b.a builderForValue) {
                g9();
                ((m) this.f86865b).ya(builderForValue.build());
                return this;
            }

            public a D9(b value) {
                g9();
                ((m) this.f86865b).ya(value);
                return this;
            }

            public a E9(int index, u0.a builderForValue) {
                g9();
                ((m) this.f86865b).za(index, builderForValue.build());
                return this;
            }

            public a F9(int index, u0 value) {
                g9();
                ((m) this.f86865b).za(index, value);
                return this;
            }

            public a G9(u0.a builderForValue) {
                g9();
                ((m) this.f86865b).Aa(builderForValue.build());
                return this;
            }

            public a H9(u0 value) {
                g9();
                ((m) this.f86865b).Aa(value);
                return this;
            }

            public a I9() {
                g9();
                ((m) this.f86865b).Ba();
                return this;
            }

            public a J9() {
                g9();
                ((m) this.f86865b).Ca();
                return this;
            }

            public a K9() {
                g9();
                ((m) this.f86865b).Da();
                return this;
            }

            public a L9() {
                g9();
                ((m) this.f86865b).Ea();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n
            public b M3(int index) {
                return ((m) this.f86865b).M3(index);
            }

            public a M9(o value) {
                g9();
                ((m) this.f86865b).Ma(value);
                return this;
            }

            public a N9(int index) {
                g9();
                ((m) this.f86865b).cb(index);
                return this;
            }

            public a O9(int index) {
                g9();
                ((m) this.f86865b).db(index);
                return this;
            }

            public a P9(int index, b.a builderForValue) {
                g9();
                ((m) this.f86865b).eb(index, builderForValue.build());
                return this;
            }

            public a Q9(int index, b value) {
                g9();
                ((m) this.f86865b).eb(index, value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a R9(o.a builderForValue) {
                g9();
                ((m) this.f86865b).fb((o) builderForValue.build());
                return this;
            }

            public a S9(o value) {
                g9();
                ((m) this.f86865b).fb(value);
                return this;
            }

            public a T9(int index, u0.a builderForValue) {
                g9();
                ((m) this.f86865b).gb(index, builderForValue.build());
                return this;
            }

            public a U9(int index, u0 value) {
                g9();
                ((m) this.f86865b).gb(index, value);
                return this;
            }

            public a V9(d value) {
                g9();
                ((m) this.f86865b).hb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n
            public boolean e8() {
                return ((m) this.f86865b).e8();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n
            public boolean j() {
                return ((m) this.f86865b).j();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n
            public o k() {
                return ((m) this.f86865b).k();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n
            public List<u0> l() {
                return Collections.unmodifiableList(((m) this.f86865b).l());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n
            public u0 n(int index) {
                return ((m) this.f86865b).n(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n
            public int o() {
                return ((m) this.f86865b).o();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n
            public d u7() {
                return ((m) this.f86865b).u7();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n
            public int x3() {
                return ((m) this.f86865b).x3();
            }

            public a y9(Iterable<? extends b> values) {
                g9();
                ((m) this.f86865b).va(values);
                return this;
            }

            public a z9(Iterable<? extends u0> values) {
                g9();
                ((m) this.f86865b).wa(values);
                return this;
            }

            private a() {
                super(m.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class b extends k1<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int FULL_NAME_FIELD_NUMBER = 2;
            public static final int NUMBER_FIELD_NUMBER = 1;
            private static volatile f3<b> PARSER = null;
            public static final int REPEATED_FIELD_NUMBER = 6;
            public static final int RESERVED_FIELD_NUMBER = 5;
            public static final int TYPE_FIELD_NUMBER = 3;
            private int bitField0_;
            private int number_;
            private boolean repeated_;
            private boolean reserved_;
            private String fullName_ = "";
            private String type_ = "";

            /* JADX INFO: compiled from: DescriptorProtos.java */
            public static final class a extends k1.b<b, a> implements c {
                /* synthetic */ a(a aVar) {
                    this();
                }

                public a A9(String value) {
                    g9();
                    ((b) this.f86865b).Ca(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public boolean B2() {
                    return ((b) this.f86865b).B2();
                }

                public a B9(com.google.crypto.tink.shaded.protobuf.u value) {
                    g9();
                    ((b) this.f86865b).Da(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public boolean L5() {
                    return ((b) this.f86865b).L5();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public boolean V0() {
                    return ((b) this.f86865b).V0();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public boolean X2() {
                    return ((b) this.f86865b).X2();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public String Y3() {
                    return ((b) this.f86865b).Y3();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public int getNumber() {
                    return ((b) this.f86865b).getNumber();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public String getType() {
                    return ((b) this.f86865b).getType();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public com.google.crypto.tink.shaded.protobuf.u k3() {
                    return ((b) this.f86865b).k3();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public boolean l4() {
                    return ((b) this.f86865b).l4();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public boolean n0() {
                    return ((b) this.f86865b).n0();
                }

                public a q9() {
                    g9();
                    ((b) this.f86865b).ca();
                    return this;
                }

                public a r9() {
                    g9();
                    ((b) this.f86865b).da();
                    return this;
                }

                public a s9() {
                    g9();
                    ((b) this.f86865b).ea();
                    return this;
                }

                public a t9() {
                    g9();
                    ((b) this.f86865b).fa();
                    return this;
                }

                public a u9() {
                    g9();
                    ((b) this.f86865b).ga();
                    return this;
                }

                public a v9(String value) {
                    g9();
                    ((b) this.f86865b).xa(value);
                    return this;
                }

                public a w9(com.google.crypto.tink.shaded.protobuf.u value) {
                    g9();
                    ((b) this.f86865b).ya(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public boolean x5() {
                    return ((b) this.f86865b).x5();
                }

                public a x9(int value) {
                    g9();
                    ((b) this.f86865b).za(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
                public com.google.crypto.tink.shaded.protobuf.u y7() {
                    return ((b) this.f86865b).y7();
                }

                public a y9(boolean value) {
                    g9();
                    ((b) this.f86865b).Aa(value);
                    return this;
                }

                public a z9(boolean value) {
                    g9();
                    ((b) this.f86865b).Ba(value);
                    return this;
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
                }
            }

            static {
                b bVar = new b();
                DEFAULT_INSTANCE = bVar;
                k1.M9(b.class, bVar);
            }

            private b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Aa(boolean value) {
                this.bitField0_ |= 16;
                this.repeated_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ba(boolean value) {
                this.bitField0_ |= 8;
                this.reserved_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ca(String value) {
                value.getClass();
                this.bitField0_ |= 4;
                this.type_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Da(com.google.crypto.tink.shaded.protobuf.u value) {
                value.getClass();
                this.type_ = value.z0(r1.f86999b);
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ca() {
                this.bitField0_ &= -3;
                this.fullName_ = DEFAULT_INSTANCE.fullName_;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void da() {
                this.bitField0_ &= -2;
                this.number_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ea() {
                this.bitField0_ &= -17;
                this.repeated_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void fa() {
                this.bitField0_ &= -9;
                this.reserved_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ga() {
                this.bitField0_ &= -5;
                this.type_ = DEFAULT_INSTANCE.type_;
            }

            public static b ha() {
                return DEFAULT_INSTANCE;
            }

            public static a ia() {
                return DEFAULT_INSTANCE.K8();
            }

            public static a ja(b prototype) {
                return DEFAULT_INSTANCE.L8(prototype);
            }

            public static b ka(InputStream input) throws IOException {
                return (b) k1.u9(DEFAULT_INSTANCE, input);
            }

            public static b la(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b ma(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                return (b) k1.w9(DEFAULT_INSTANCE, data);
            }

            public static b na(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static b oa(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return (b) k1.y9(DEFAULT_INSTANCE, input);
            }

            public static b pa(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b qa(InputStream input) throws IOException {
                return (b) k1.A9(DEFAULT_INSTANCE, input);
            }

            public static b ra(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b sa(ByteBuffer data) throws InvalidProtocolBufferException {
                return (b) k1.C9(DEFAULT_INSTANCE, data);
            }

            public static b ta(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static b ua(byte[] data) throws InvalidProtocolBufferException {
                return (b) k1.E9(DEFAULT_INSTANCE, data);
            }

            public static b va(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f3<b> wa() {
                return DEFAULT_INSTANCE.p2();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void xa(String value) {
                value.getClass();
                this.bitField0_ |= 2;
                this.fullName_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ya(com.google.crypto.tink.shaded.protobuf.u value) {
                value.getClass();
                this.fullName_ = value.z0(r1.f86999b);
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void za(int value) {
                this.bitField0_ |= 1;
                this.number_ = value;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public boolean B2() {
                return this.reserved_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public boolean L5() {
                return this.repeated_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1
            protected final Object O8(k1.i method, Object arg0, Object arg1) {
                f3 cVar;
                a aVar = null;
                switch (a.f86785a[method.ordinal()]) {
                    case 1:
                        return new b();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return new l3(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0005ဇ\u0003\u0006ဇ\u0004", new Object[]{"bitField0_", "number_", "fullName_", "type_", "reserved_", "repeated_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        f3<b> f3Var = PARSER;
                        if (f3Var != null) {
                            return f3Var;
                        }
                        synchronized (b.class) {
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

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public boolean V0() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public boolean X2() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public String Y3() {
                return this.fullName_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public int getNumber() {
                return this.number_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public String getType() {
                return this.type_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public com.google.crypto.tink.shaded.protobuf.u k3() {
                return com.google.crypto.tink.shaded.protobuf.u.z(this.type_);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public boolean l4() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public boolean n0() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public boolean x5() {
                return (this.bitField0_ & 16) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.m.c
            public com.google.crypto.tink.shaded.protobuf.u y7() {
                return com.google.crypto.tink.shaded.protobuf.u.z(this.fullName_);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public interface c extends p2 {
            boolean B2();

            boolean L5();

            boolean V0();

            boolean X2();

            String Y3();

            int getNumber();

            String getType();

            com.google.crypto.tink.shaded.protobuf.u k3();

            boolean l4();

            boolean n0();

            boolean x5();

            com.google.crypto.tink.shaded.protobuf.u y7();
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum d implements r1.c {
            DECLARATION(0),
            UNVERIFIED(1);

            public static final int DECLARATION_VALUE = 0;
            public static final int UNVERIFIED_VALUE = 1;
            private static final r1.d<d> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<d> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public d a(int number) {
                    return d.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86790a = new b();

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
                if (value == 0) {
                    return DECLARATION;
                }
                if (value != 1) {
                    return null;
                }
                return UNVERIFIED;
            }

            public static r1.d<d> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86790a;
            }

            @Deprecated
            public static d d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            m mVar = new m();
            DEFAULT_INSTANCE = mVar;
            k1.M9(m.class, mVar);
        }

        private m() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Aa(u0 value) {
            value.getClass();
            Ga();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ba() {
            this.declaration_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ca() {
            this.features_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Da() {
            this.uninterpretedOption_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ea() {
            this.bitField0_ &= -3;
            this.verification_ = 1;
        }

        private void Fa() {
            r1.l<b> lVar = this.declaration_;
            if (lVar.b0()) {
                return;
            }
            this.declaration_ = k1.o9(lVar);
        }

        private void Ga() {
            r1.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.b0()) {
                return;
            }
            this.uninterpretedOption_ = k1.o9(lVar);
        }

        public static m Ja() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ma(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.wa()) {
                this.features_ = value;
            } else {
                o.a aVarYa = o.ya(this.features_);
                aVarYa.l9(value);
                this.features_ = aVarYa.J1();
            }
            this.bitField0_ |= 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Na() {
            return (a) DEFAULT_INSTANCE.K8();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Oa(m prototype) {
            return (a) DEFAULT_INSTANCE.L8(prototype);
        }

        public static m Pa(InputStream input) throws IOException {
            return (m) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static m Qa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (m) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static m Ra(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (m) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static m Sa(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (m) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static m Ta(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (m) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static m Ua(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (m) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static m Va(InputStream input) throws IOException {
            return (m) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static m Wa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (m) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static m Xa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (m) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static m Ya(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (m) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static m Za(byte[] data) throws InvalidProtocolBufferException {
            return (m) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static m ab(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (m) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<m> bb() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cb(int index) {
            Fa();
            this.declaration_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void db(int index) {
            Ga();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void eb(int index, b value) {
            value.getClass();
            Fa();
            this.declaration_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fb(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb(int index, u0 value) {
            value.getClass();
            Ga();
            this.uninterpretedOption_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hb(d value) {
            this.verification_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void va(Iterable<? extends b> values) {
            Fa();
            a.AbstractC0915a.L8(values, this.declaration_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wa(Iterable<? extends u0> values) {
            Ga();
            a.AbstractC0915a.L8(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xa(int index, b value) {
            value.getClass();
            Fa();
            this.declaration_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ya(b value) {
            value.getClass();
            Fa();
            this.declaration_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void za(int index, u0 value) {
            value.getClass();
            Ga();
            this.uninterpretedOption_.add(index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n
        public List<b> C3() {
            return this.declaration_;
        }

        public c Ha(int index) {
            return this.declaration_.get(index);
        }

        public List<? extends c> Ia() {
            return this.declaration_;
        }

        public v0 Ka(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> La() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n
        public b M3(int index) {
            return this.declaration_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new m();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0002ϧ\u0004\u0000\u0002\u0002\u0002\u001b\u0003᠌\u00012ᐉ\u0000ϧЛ", new Object[]{"bitField0_", "declaration_", b.class, "verification_", d.b.f86790a, "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<m> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (m.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n
        public boolean e8() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n
        public boolean j() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n
        public o k() {
            o oVar = this.features_;
            return oVar == null ? o.wa() : oVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n
        public List<u0> l() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n
        public u0 n(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n
        public int o() {
            return this.uninterpretedOption_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n
        public d u7() {
            d dVarA = d.a(this.verification_);
            return dVarA == null ? d.UNVERIFIED : dVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n
        public int x3() {
            return this.declaration_.size();
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class m0 extends k1.e<m0, a> implements n0 {
        private static final m0 DEFAULT_INSTANCE;
        public static final int FEATURES_FIELD_NUMBER = 1;
        private static volatile f3<m0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private o features_;
        private byte memoizedIsInitialized = 2;
        private r1.l<u0> uninterpretedOption_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.d<m0, a> implements n0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, u0 value) {
                g9();
                ((m0) this.f86865b).oa(index, value);
                return this;
            }

            public a B9(u0.a builderForValue) {
                g9();
                ((m0) this.f86865b).pa(builderForValue.build());
                return this;
            }

            public a C9(u0 value) {
                g9();
                ((m0) this.f86865b).pa(value);
                return this;
            }

            public a D9() {
                g9();
                ((m0) this.f86865b).qa();
                return this;
            }

            public a E9() {
                g9();
                ((m0) this.f86865b).ra();
                return this;
            }

            public a F9(o value) {
                g9();
                ((m0) this.f86865b).wa(value);
                return this;
            }

            public a G9(int index) {
                g9();
                ((m0) this.f86865b).Ma(index);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a H9(o.a builderForValue) {
                g9();
                ((m0) this.f86865b).Na((o) builderForValue.build());
                return this;
            }

            public a I9(o value) {
                g9();
                ((m0) this.f86865b).Na(value);
                return this;
            }

            public a J9(int index, u0.a builderForValue) {
                g9();
                ((m0) this.f86865b).Oa(index, builderForValue.build());
                return this;
            }

            public a K9(int index, u0 value) {
                g9();
                ((m0) this.f86865b).Oa(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n0
            public boolean j() {
                return ((m0) this.f86865b).j();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n0
            public o k() {
                return ((m0) this.f86865b).k();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n0
            public List<u0> l() {
                return Collections.unmodifiableList(((m0) this.f86865b).l());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n0
            public u0 n(int index) {
                return ((m0) this.f86865b).n(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.n0
            public int o() {
                return ((m0) this.f86865b).o();
            }

            public a y9(Iterable<? extends u0> values) {
                g9();
                ((m0) this.f86865b).na(values);
                return this;
            }

            public a z9(int index, u0.a builderForValue) {
                g9();
                ((m0) this.f86865b).oa(index, builderForValue.build());
                return this;
            }

            private a() {
                super(m0.DEFAULT_INSTANCE);
            }
        }

        static {
            m0 m0Var = new m0();
            DEFAULT_INSTANCE = m0Var;
            k1.M9(m0.class, m0Var);
        }

        private m0() {
        }

        public static m0 Aa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (m0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static m0 Ba(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (m0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static m0 Ca(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (m0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static m0 Da(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (m0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static m0 Ea(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (m0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static m0 Fa(InputStream input) throws IOException {
            return (m0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static m0 Ga(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (m0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static m0 Ha(ByteBuffer data) throws InvalidProtocolBufferException {
            return (m0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static m0 Ia(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (m0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static m0 Ja(byte[] data) throws InvalidProtocolBufferException {
            return (m0) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static m0 Ka(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (m0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<m0> La() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ma(int index) {
            sa();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Na(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Oa(int index, u0 value) {
            value.getClass();
            sa();
            this.uninterpretedOption_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void na(Iterable<? extends u0> values) {
            sa();
            a.AbstractC0915a.L8(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void oa(int index, u0 value) {
            value.getClass();
            sa();
            this.uninterpretedOption_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pa(u0 value) {
            value.getClass();
            sa();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qa() {
            this.features_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ra() {
            this.uninterpretedOption_ = j3.e();
        }

        private void sa() {
            r1.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.b0()) {
                return;
            }
            this.uninterpretedOption_ = k1.o9(lVar);
        }

        public static m0 ta() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wa(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.wa()) {
                this.features_ = value;
            } else {
                o.a aVarYa = o.ya(this.features_);
                aVarYa.l9(value);
                this.features_ = aVarYa.J1();
            }
            this.bitField0_ |= 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a xa() {
            return (a) DEFAULT_INSTANCE.K8();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a ya(m0 prototype) {
            return (a) DEFAULT_INSTANCE.L8(prototype);
        }

        public static m0 za(InputStream input) throws IOException {
            return (m0) k1.u9(DEFAULT_INSTANCE, input);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new m0();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001ϧ\u0002\u0000\u0001\u0002\u0001ᐉ\u0000ϧЛ", new Object[]{"bitField0_", "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<m0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (m0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n0
        public boolean j() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n0
        public o k() {
            o oVar = this.features_;
            return oVar == null ? o.wa() : oVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n0
        public List<u0> l() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n0
        public u0 n(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.n0
        public int o() {
            return this.uninterpretedOption_.size();
        }

        public v0 ua(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> va() {
            return this.uninterpretedOption_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface n extends k1.f<m, m.a> {
        List<m.b> C3();

        m.b M3(int index);

        boolean e8();

        boolean j();

        o k();

        List<u0> l();

        u0 n(int index);

        int o();

        m.d u7();

        int x3();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface n0 extends k1.f<m0, m0.a> {
        boolean j();

        o k();

        List<u0> l();

        u0 n(int index);

        int o();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class o extends k1.e<o, a> implements r {
        private static final o DEFAULT_INSTANCE;
        public static final int ENUM_TYPE_FIELD_NUMBER = 2;
        public static final int FIELD_PRESENCE_FIELD_NUMBER = 1;
        public static final int JSON_FORMAT_FIELD_NUMBER = 6;
        public static final int MESSAGE_ENCODING_FIELD_NUMBER = 5;
        private static volatile f3<o> PARSER = null;
        public static final int REPEATED_FIELD_ENCODING_FIELD_NUMBER = 3;
        public static final int UTF8_VALIDATION_FIELD_NUMBER = 4;
        private int bitField0_;
        private int enumType_;
        private int fieldPresence_;
        private int jsonFormat_;
        private byte memoizedIsInitialized = 2;
        private int messageEncoding_;
        private int repeatedFieldEncoding_;
        private int utf8Validation_;

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.d<o, a> implements r {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9() {
                g9();
                ((o) this.f86865b).sa();
                return this;
            }

            public a B9() {
                g9();
                ((o) this.f86865b).ta();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public e C7() {
                return ((o) this.f86865b).C7();
            }

            public a C9() {
                g9();
                ((o) this.f86865b).ua();
                return this;
            }

            public a D9() {
                g9();
                ((o) this.f86865b).va();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public boolean E6() {
                return ((o) this.f86865b).E6();
            }

            public a E9(b value) {
                g9();
                ((o) this.f86865b).Ma(value);
                return this;
            }

            public a F9(c value) {
                g9();
                ((o) this.f86865b).Na(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public boolean G4() {
                return ((o) this.f86865b).G4();
            }

            public a G9(d value) {
                g9();
                ((o) this.f86865b).Oa(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public boolean H6() {
                return ((o) this.f86865b).H6();
            }

            public a H9(e value) {
                g9();
                ((o) this.f86865b).Pa(value);
                return this;
            }

            public a I9(f value) {
                g9();
                ((o) this.f86865b).Qa(value);
                return this;
            }

            public a J9(g value) {
                g9();
                ((o) this.f86865b).Ra(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public f Q3() {
                return ((o) this.f86865b).Q3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public boolean U2() {
                return ((o) this.f86865b).U2();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public boolean X3() {
                return ((o) this.f86865b).X3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public g Y0() {
                return ((o) this.f86865b).Y0();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public c g7() {
                return ((o) this.f86865b).g7();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public b l0() {
                return ((o) this.f86865b).l0();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public d w4() {
                return ((o) this.f86865b).w4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r
            public boolean x1() {
                return ((o) this.f86865b).x1();
            }

            public a y9() {
                g9();
                ((o) this.f86865b).qa();
                return this;
            }

            public a z9() {
                g9();
                ((o) this.f86865b).ra();
                return this;
            }

            private a() {
                super(o.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum b implements r1.c {
            ENUM_TYPE_UNKNOWN(0),
            OPEN(1),
            CLOSED(2);

            public static final int CLOSED_VALUE = 2;
            public static final int ENUM_TYPE_UNKNOWN_VALUE = 0;
            public static final int OPEN_VALUE = 1;
            private static final r1.d<b> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<b> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public b a(int number) {
                    return b.a(number);
                }
            }

            /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$o$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class C0924b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86791a = new C0924b();

                private C0924b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return b.a(number) != null;
                }
            }

            b(int value) {
                this.value = value;
            }

            public static b a(int value) {
                if (value == 0) {
                    return ENUM_TYPE_UNKNOWN;
                }
                if (value == 1) {
                    return OPEN;
                }
                if (value != 2) {
                    return null;
                }
                return CLOSED;
            }

            public static r1.d<b> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return C0924b.f86791a;
            }

            @Deprecated
            public static b d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum c implements r1.c {
            FIELD_PRESENCE_UNKNOWN(0),
            EXPLICIT(1),
            IMPLICIT(2),
            LEGACY_REQUIRED(3);

            public static final int EXPLICIT_VALUE = 1;
            public static final int FIELD_PRESENCE_UNKNOWN_VALUE = 0;
            public static final int IMPLICIT_VALUE = 2;
            public static final int LEGACY_REQUIRED_VALUE = 3;
            private static final r1.d<c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<c> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public c a(int number) {
                    return c.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86792a = new b();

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
                    return FIELD_PRESENCE_UNKNOWN;
                }
                if (value == 1) {
                    return EXPLICIT;
                }
                if (value == 2) {
                    return IMPLICIT;
                }
                if (value != 3) {
                    return null;
                }
                return LEGACY_REQUIRED;
            }

            public static r1.d<c> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86792a;
            }

            @Deprecated
            public static c d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum d implements r1.c {
            JSON_FORMAT_UNKNOWN(0),
            ALLOW(1),
            LEGACY_BEST_EFFORT(2);

            public static final int ALLOW_VALUE = 1;
            public static final int JSON_FORMAT_UNKNOWN_VALUE = 0;
            public static final int LEGACY_BEST_EFFORT_VALUE = 2;
            private static final r1.d<d> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<d> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public d a(int number) {
                    return d.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86793a = new b();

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
                if (value == 0) {
                    return JSON_FORMAT_UNKNOWN;
                }
                if (value == 1) {
                    return ALLOW;
                }
                if (value != 2) {
                    return null;
                }
                return LEGACY_BEST_EFFORT;
            }

            public static r1.d<d> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86793a;
            }

            @Deprecated
            public static d d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum e implements r1.c {
            MESSAGE_ENCODING_UNKNOWN(0),
            LENGTH_PREFIXED(1),
            DELIMITED(2);

            public static final int DELIMITED_VALUE = 2;
            public static final int LENGTH_PREFIXED_VALUE = 1;
            public static final int MESSAGE_ENCODING_UNKNOWN_VALUE = 0;
            private static final r1.d<e> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<e> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public e a(int number) {
                    return e.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86794a = new b();

                private b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return e.a(number) != null;
                }
            }

            e(int value) {
                this.value = value;
            }

            public static e a(int value) {
                if (value == 0) {
                    return MESSAGE_ENCODING_UNKNOWN;
                }
                if (value == 1) {
                    return LENGTH_PREFIXED;
                }
                if (value != 2) {
                    return null;
                }
                return DELIMITED;
            }

            public static r1.d<e> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86794a;
            }

            @Deprecated
            public static e d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum f implements r1.c {
            REPEATED_FIELD_ENCODING_UNKNOWN(0),
            PACKED(1),
            EXPANDED(2);

            public static final int EXPANDED_VALUE = 2;
            public static final int PACKED_VALUE = 1;
            public static final int REPEATED_FIELD_ENCODING_UNKNOWN_VALUE = 0;
            private static final r1.d<f> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<f> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public f a(int number) {
                    return f.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86795a = new b();

                private b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return f.a(number) != null;
                }
            }

            f(int value) {
                this.value = value;
            }

            public static f a(int value) {
                if (value == 0) {
                    return REPEATED_FIELD_ENCODING_UNKNOWN;
                }
                if (value == 1) {
                    return PACKED;
                }
                if (value != 2) {
                    return null;
                }
                return EXPANDED;
            }

            public static r1.d<f> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86795a;
            }

            @Deprecated
            public static f d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum g implements r1.c {
            UTF8_VALIDATION_UNKNOWN(0),
            VERIFY(2),
            NONE(3);

            public static final int NONE_VALUE = 3;
            public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
            public static final int VERIFY_VALUE = 2;
            private static final r1.d<g> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<g> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public g a(int number) {
                    return g.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86796a = new b();

                private b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return g.a(number) != null;
                }
            }

            g(int value) {
                this.value = value;
            }

            public static g a(int value) {
                if (value == 0) {
                    return UTF8_VALIDATION_UNKNOWN;
                }
                if (value == 2) {
                    return VERIFY;
                }
                if (value != 3) {
                    return null;
                }
                return NONE;
            }

            public static r1.d<g> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86796a;
            }

            @Deprecated
            public static g d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            o oVar = new o();
            DEFAULT_INSTANCE = oVar;
            k1.M9(o.class, oVar);
        }

        private o() {
        }

        public static o Aa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (o) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static o Ba(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (o) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static o Ca(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (o) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static o Da(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (o) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static o Ea(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (o) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static o Fa(InputStream input) throws IOException {
            return (o) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static o Ga(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (o) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static o Ha(ByteBuffer data) throws InvalidProtocolBufferException {
            return (o) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static o Ia(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (o) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static o Ja(byte[] data) throws InvalidProtocolBufferException {
            return (o) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static o Ka(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (o) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<o> La() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ma(b value) {
            this.enumType_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Na(c value) {
            this.fieldPresence_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Oa(d value) {
            this.jsonFormat_ = value.getNumber();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Pa(e value) {
            this.messageEncoding_ = value.getNumber();
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Qa(f value) {
            this.repeatedFieldEncoding_ = value.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ra(g value) {
            this.utf8Validation_ = value.getNumber();
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qa() {
            this.bitField0_ &= -3;
            this.enumType_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ra() {
            this.bitField0_ &= -2;
            this.fieldPresence_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sa() {
            this.bitField0_ &= -33;
            this.jsonFormat_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta() {
            this.bitField0_ &= -17;
            this.messageEncoding_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua() {
            this.bitField0_ &= -5;
            this.repeatedFieldEncoding_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void va() {
            this.bitField0_ &= -9;
            this.utf8Validation_ = 0;
        }

        public static o wa() {
            return DEFAULT_INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a xa() {
            return (a) DEFAULT_INSTANCE.K8();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a ya(o prototype) {
            return (a) DEFAULT_INSTANCE.L8(prototype);
        }

        public static o za(InputStream input) throws IOException {
            return (o) k1.u9(DEFAULT_INSTANCE, input);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public e C7() {
            e eVarA = e.a(this.messageEncoding_);
            return eVarA == null ? e.MESSAGE_ENCODING_UNKNOWN : eVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public boolean E6() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public boolean G4() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public boolean H6() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new o();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005", new Object[]{"bitField0_", "fieldPresence_", c.b.f86792a, "enumType_", b.C0924b.f86791a, "repeatedFieldEncoding_", f.b.f86795a, "utf8Validation_", g.b.f86796a, "messageEncoding_", e.b.f86794a, "jsonFormat_", d.b.f86793a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<o> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (o.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public f Q3() {
            f fVarA = f.a(this.repeatedFieldEncoding_);
            return fVarA == null ? f.REPEATED_FIELD_ENCODING_UNKNOWN : fVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public boolean U2() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public boolean X3() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public g Y0() {
            g gVarA = g.a(this.utf8Validation_);
            return gVarA == null ? g.UTF8_VALIDATION_UNKNOWN : gVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public c g7() {
            c cVarA = c.a(this.fieldPresence_);
            return cVarA == null ? c.FIELD_PRESENCE_UNKNOWN : cVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public b l0() {
            b bVarA = b.a(this.enumType_);
            return bVarA == null ? b.ENUM_TYPE_UNKNOWN : bVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public d w4() {
            d dVarA = d.a(this.jsonFormat_);
            return dVarA == null ? d.JSON_FORMAT_UNKNOWN : dVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r
        public boolean x1() {
            return (this.bitField0_ & 8) != 0;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class o0 extends k1<o0, a> implements p0 {
        private static final o0 DEFAULT_INSTANCE;
        public static final int METHOD_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile f3<o0> PARSER;
        private int bitField0_;
        private q0 options_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private r1.l<g0> method_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<o0, a> implements p0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
            public g0 A8(int index) {
                return ((o0) this.f86865b).A8(index);
            }

            public a A9(int index, g0.a builderForValue) {
                g9();
                ((o0) this.f86865b).Da(index, builderForValue.build());
                return this;
            }

            public a B9(int index, g0 value) {
                g9();
                ((o0) this.f86865b).Da(index, value);
                return this;
            }

            public a C9(String value) {
                g9();
                ((o0) this.f86865b).Ea(value);
                return this;
            }

            public a D9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((o0) this.f86865b).Fa(value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a E9(q0.a builderForValue) {
                g9();
                ((o0) this.f86865b).Ga((q0) builderForValue.build());
                return this;
            }

            public a F9(q0 value) {
                g9();
                ((o0) this.f86865b).Ga(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
            public com.google.crypto.tink.shaded.protobuf.u b() {
                return ((o0) this.f86865b).b();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
            public String getName() {
                return ((o0) this.f86865b).getName();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
            public q0 getOptions() {
                return ((o0) this.f86865b).getOptions();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
            public int j8() {
                return ((o0) this.f86865b).j8();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
            public List<g0> l5() {
                return Collections.unmodifiableList(((o0) this.f86865b).l5());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
            public boolean p() {
                return ((o0) this.f86865b).p();
            }

            public a q9(Iterable<? extends g0> values) {
                g9();
                ((o0) this.f86865b).ca(values);
                return this;
            }

            public a r9(int index, g0.a builderForValue) {
                g9();
                ((o0) this.f86865b).da(index, builderForValue.build());
                return this;
            }

            public a s9(int index, g0 value) {
                g9();
                ((o0) this.f86865b).da(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
            public boolean t() {
                return ((o0) this.f86865b).t();
            }

            public a t9(g0.a builderForValue) {
                g9();
                ((o0) this.f86865b).ea(builderForValue.build());
                return this;
            }

            public a u9(g0 value) {
                g9();
                ((o0) this.f86865b).ea(value);
                return this;
            }

            public a v9() {
                g9();
                ((o0) this.f86865b).fa();
                return this;
            }

            public a w9() {
                g9();
                ((o0) this.f86865b).ga();
                return this;
            }

            public a x9() {
                g9();
                ((o0) this.f86865b).ha();
                return this;
            }

            public a y9(q0 value) {
                g9();
                ((o0) this.f86865b).ma(value);
                return this;
            }

            public a z9(int index) {
                g9();
                ((o0) this.f86865b).Ca(index);
                return this;
            }

            private a() {
                super(o0.DEFAULT_INSTANCE);
            }
        }

        static {
            o0 o0Var = new o0();
            DEFAULT_INSTANCE = o0Var;
            k1.M9(o0.class, o0Var);
        }

        private o0() {
        }

        public static o0 Aa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (o0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<o0> Ba() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ca(int index) {
            ia();
            this.method_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Da(int index, g0 value) {
            value.getClass();
            ia();
            this.method_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ea(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Fa(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.name_ = value.z0(r1.f86999b);
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ga(q0 value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ca(Iterable<? extends g0> values) {
            ia();
            a.AbstractC0915a.L8(values, this.method_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void da(int index, g0 value) {
            value.getClass();
            ia();
            this.method_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ea(g0 value) {
            value.getClass();
            ia();
            this.method_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fa() {
            this.method_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ga() {
            this.bitField0_ &= -2;
            this.name_ = DEFAULT_INSTANCE.name_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ha() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        private void ia() {
            r1.l<g0> lVar = this.method_;
            if (lVar.b0()) {
                return;
            }
            this.method_ = k1.o9(lVar);
        }

        public static o0 ja() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ma(q0 value) {
            value.getClass();
            q0 q0Var = this.options_;
            if (q0Var == null || q0Var == q0.wa()) {
                this.options_ = value;
            } else {
                q0.a aVarBa = q0.Ba(this.options_);
                aVarBa.l9(value);
                this.options_ = aVarBa.J1();
            }
            this.bitField0_ |= 2;
        }

        public static a na() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a oa(o0 prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static o0 pa(InputStream input) throws IOException {
            return (o0) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static o0 qa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (o0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static o0 ra(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (o0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static o0 sa(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (o0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static o0 ta(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (o0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static o0 ua(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (o0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static o0 va(InputStream input) throws IOException {
            return (o0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static o0 wa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (o0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static o0 xa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (o0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static o0 ya(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (o0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static o0 za(byte[] data) throws InvalidProtocolBufferException {
            return (o0) k1.E9(DEFAULT_INSTANCE, data);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
        public g0 A8(int index) {
            return this.method_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new o0();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001ဈ\u0000\u0002Л\u0003ᐉ\u0001", new Object[]{"bitField0_", "name_", "method_", g0.class, "options_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<o0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (o0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
        public com.google.crypto.tink.shaded.protobuf.u b() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.name_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
        public String getName() {
            return this.name_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
        public q0 getOptions() {
            q0 q0Var = this.options_;
            return q0Var == null ? q0.wa() : q0Var;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
        public int j8() {
            return this.method_.size();
        }

        public h0 ka(int index) {
            return this.method_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
        public List<g0> l5() {
            return this.method_;
        }

        public List<? extends h0> la() {
            return this.method_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
        public boolean p() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.p0
        public boolean t() {
            return (this.bitField0_ & 1) != 0;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class p extends k1<p, a> implements q {
        public static final int DEFAULTS_FIELD_NUMBER = 1;
        private static final p DEFAULT_INSTANCE;
        public static final int MAXIMUM_EDITION_FIELD_NUMBER = 5;
        public static final int MINIMUM_EDITION_FIELD_NUMBER = 4;
        private static volatile f3<p> PARSER;
        private int bitField0_;
        private int maximumEdition_;
        private int minimumEdition_;
        private byte memoizedIsInitialized = 2;
        private r1.l<b> defaults_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<p, a> implements q {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, b value) {
                g9();
                ((p) this.f86865b).Aa(index, value);
                return this;
            }

            public a B9(d value) {
                g9();
                ((p) this.f86865b).Ba(value);
                return this;
            }

            public a C9(d value) {
                g9();
                ((p) this.f86865b).Ca(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.q
            public List<b> F2() {
                return Collections.unmodifiableList(((p) this.f86865b).F2());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.q
            public b I5(int index) {
                return ((p) this.f86865b).I5(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.q
            public d a4() {
                return ((p) this.f86865b).a4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.q
            public boolean b5() {
                return ((p) this.f86865b).b5();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.q
            public int g4() {
                return ((p) this.f86865b).g4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.q
            public boolean k4() {
                return ((p) this.f86865b).k4();
            }

            public a q9(Iterable<? extends b> values) {
                g9();
                ((p) this.f86865b).aa(values);
                return this;
            }

            public a r9(int index, b.a builderForValue) {
                g9();
                ((p) this.f86865b).ba(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.q
            public d s5() {
                return ((p) this.f86865b).s5();
            }

            public a s9(int index, b value) {
                g9();
                ((p) this.f86865b).ba(index, value);
                return this;
            }

            public a t9(b.a builderForValue) {
                g9();
                ((p) this.f86865b).ca(builderForValue.build());
                return this;
            }

            public a u9(b value) {
                g9();
                ((p) this.f86865b).ca(value);
                return this;
            }

            public a v9() {
                g9();
                ((p) this.f86865b).da();
                return this;
            }

            public a w9() {
                g9();
                ((p) this.f86865b).ea();
                return this;
            }

            public a x9() {
                g9();
                ((p) this.f86865b).fa();
                return this;
            }

            public a y9(int index) {
                g9();
                ((p) this.f86865b).za(index);
                return this;
            }

            public a z9(int index, b.a builderForValue) {
                g9();
                ((p) this.f86865b).Aa(index, builderForValue.build());
                return this;
            }

            private a() {
                super(p.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class b extends k1<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int EDITION_FIELD_NUMBER = 3;
            public static final int FIXED_FEATURES_FIELD_NUMBER = 5;
            public static final int OVERRIDABLE_FEATURES_FIELD_NUMBER = 4;
            private static volatile f3<b> PARSER;
            private int bitField0_;
            private int edition_;
            private o fixedFeatures_;
            private byte memoizedIsInitialized = 2;
            private o overridableFeatures_;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            public static final class a extends k1.b<b, a> implements c {
                /* synthetic */ a(a aVar) {
                    this();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
                public d C() {
                    return ((b) this.f86865b).C();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
                public o O3() {
                    return ((b) this.f86865b).O3();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
                public boolean U5() {
                    return ((b) this.f86865b).U5();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
                public o a5() {
                    return ((b) this.f86865b).a5();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
                public boolean p0() {
                    return ((b) this.f86865b).p0();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
                public boolean q4() {
                    return ((b) this.f86865b).q4();
                }

                public a q9() {
                    g9();
                    ((b) this.f86865b).Y9();
                    return this;
                }

                public a r9() {
                    g9();
                    ((b) this.f86865b).Z9();
                    return this;
                }

                public a s9() {
                    g9();
                    ((b) this.f86865b).aa();
                    return this;
                }

                public a t9(o value) {
                    g9();
                    ((b) this.f86865b).ca(value);
                    return this;
                }

                public a u9(o value) {
                    g9();
                    ((b) this.f86865b).da(value);
                    return this;
                }

                public a v9(d value) {
                    g9();
                    ((b) this.f86865b).ta(value);
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public a w9(o.a builderForValue) {
                    g9();
                    ((b) this.f86865b).ua((o) builderForValue.build());
                    return this;
                }

                public a x9(o value) {
                    g9();
                    ((b) this.f86865b).ua(value);
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public a y9(o.a builderForValue) {
                    g9();
                    ((b) this.f86865b).va((o) builderForValue.build());
                    return this;
                }

                public a z9(o value) {
                    g9();
                    ((b) this.f86865b).va(value);
                    return this;
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
                }
            }

            static {
                b bVar = new b();
                DEFAULT_INSTANCE = bVar;
                k1.M9(b.class, bVar);
            }

            private b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Y9() {
                this.bitField0_ &= -2;
                this.edition_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Z9() {
                this.fixedFeatures_ = null;
                this.bitField0_ &= -5;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void aa() {
                this.overridableFeatures_ = null;
                this.bitField0_ &= -3;
            }

            public static b ba() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ca(o value) {
                value.getClass();
                o oVar = this.fixedFeatures_;
                if (oVar == null || oVar == o.wa()) {
                    this.fixedFeatures_ = value;
                } else {
                    o.a aVarYa = o.ya(this.fixedFeatures_);
                    aVarYa.l9(value);
                    this.fixedFeatures_ = aVarYa.J1();
                }
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void da(o value) {
                value.getClass();
                o oVar = this.overridableFeatures_;
                if (oVar == null || oVar == o.wa()) {
                    this.overridableFeatures_ = value;
                } else {
                    o.a aVarYa = o.ya(this.overridableFeatures_);
                    aVarYa.l9(value);
                    this.overridableFeatures_ = aVarYa.J1();
                }
                this.bitField0_ |= 2;
            }

            public static a ea() {
                return DEFAULT_INSTANCE.K8();
            }

            public static a fa(b prototype) {
                return DEFAULT_INSTANCE.L8(prototype);
            }

            public static b ga(InputStream input) throws IOException {
                return (b) k1.u9(DEFAULT_INSTANCE, input);
            }

            public static b ha(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b ia(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                return (b) k1.w9(DEFAULT_INSTANCE, data);
            }

            public static b ja(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static b ka(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return (b) k1.y9(DEFAULT_INSTANCE, input);
            }

            public static b la(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b ma(InputStream input) throws IOException {
                return (b) k1.A9(DEFAULT_INSTANCE, input);
            }

            public static b na(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b oa(ByteBuffer data) throws InvalidProtocolBufferException {
                return (b) k1.C9(DEFAULT_INSTANCE, data);
            }

            public static b pa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static b qa(byte[] data) throws InvalidProtocolBufferException {
                return (b) k1.E9(DEFAULT_INSTANCE, data);
            }

            public static b ra(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f3<b> sa() {
                return DEFAULT_INSTANCE.p2();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ta(d value) {
                this.edition_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ua(o value) {
                value.getClass();
                this.fixedFeatures_ = value;
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void va(o value) {
                value.getClass();
                this.overridableFeatures_ = value;
                this.bitField0_ |= 2;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
            public d C() {
                d dVarA = d.a(this.edition_);
                return dVarA == null ? d.EDITION_UNKNOWN : dVarA;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
            public o O3() {
                o oVar = this.fixedFeatures_;
                return oVar == null ? o.wa() : oVar;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1
            protected final Object O8(k1.i method, Object arg0, Object arg1) {
                f3 cVar;
                a aVar = null;
                switch (a.f86785a[method.ordinal()]) {
                    case 1:
                        return new b();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return new l3(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0003\u0005\u0003\u0000\u0000\u0002\u0003᠌\u0000\u0004ᐉ\u0001\u0005ᐉ\u0002", new Object[]{"bitField0_", "edition_", d.b.f86788a, "overridableFeatures_", "fixedFeatures_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        f3<b> f3Var = PARSER;
                        if (f3Var != null) {
                            return f3Var;
                        }
                        synchronized (b.class) {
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
            public boolean U5() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
            public o a5() {
                o oVar = this.overridableFeatures_;
                return oVar == null ? o.wa() : oVar;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
            public boolean p0() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.p.c
            public boolean q4() {
                return (this.bitField0_ & 4) != 0;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public interface c extends p2 {
            d C();

            o O3();

            boolean U5();

            o a5();

            boolean p0();

            boolean q4();
        }

        static {
            p pVar = new p();
            DEFAULT_INSTANCE = pVar;
            k1.M9(p.class, pVar);
        }

        private p() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Aa(int index, b value) {
            value.getClass();
            ga();
            this.defaults_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ba(d value) {
            this.maximumEdition_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ca(d value) {
            this.minimumEdition_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void aa(Iterable<? extends b> values) {
            ga();
            a.AbstractC0915a.L8(values, this.defaults_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ba(int index, b value) {
            value.getClass();
            ga();
            this.defaults_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ca(b value) {
            value.getClass();
            ga();
            this.defaults_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void da() {
            this.defaults_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ea() {
            this.bitField0_ &= -3;
            this.maximumEdition_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fa() {
            this.bitField0_ &= -2;
            this.minimumEdition_ = 0;
        }

        private void ga() {
            r1.l<b> lVar = this.defaults_;
            if (lVar.b0()) {
                return;
            }
            this.defaults_ = k1.o9(lVar);
        }

        public static p ha() {
            return DEFAULT_INSTANCE;
        }

        public static a ka() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a la(p prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static p ma(InputStream input) throws IOException {
            return (p) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static p na(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (p) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static p oa(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (p) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static p pa(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (p) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static p qa(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (p) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static p ra(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (p) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static p sa(InputStream input) throws IOException {
            return (p) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static p ta(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (p) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static p ua(ByteBuffer data) throws InvalidProtocolBufferException {
            return (p) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static p va(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (p) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static p wa(byte[] data) throws InvalidProtocolBufferException {
            return (p) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static p xa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (p) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<p> ya() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void za(int index) {
            ga();
            this.defaults_.remove(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.q
        public List<b> F2() {
            return this.defaults_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.q
        public b I5(int index) {
            return this.defaults_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new p();
                case 2:
                    return new a(aVar);
                case 3:
                    r1.e eVar = d.b.f86788a;
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0005\u0003\u0000\u0001\u0001\u0001Л\u0004᠌\u0000\u0005᠌\u0001", new Object[]{"bitField0_", "defaults_", b.class, "minimumEdition_", eVar, "maximumEdition_", eVar});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<p> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (p.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.q
        public d a4() {
            d dVarA = d.a(this.maximumEdition_);
            return dVarA == null ? d.EDITION_UNKNOWN : dVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.q
        public boolean b5() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.q
        public int g4() {
            return this.defaults_.size();
        }

        public c ia(int index) {
            return this.defaults_.get(index);
        }

        public List<? extends c> ja() {
            return this.defaults_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.q
        public boolean k4() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.q
        public d s5() {
            d dVarA = d.a(this.minimumEdition_);
            return dVarA == null ? d.EDITION_UNKNOWN : dVarA;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface p0 extends p2 {
        g0 A8(int index);

        com.google.crypto.tink.shaded.protobuf.u b();

        String getName();

        q0 getOptions();

        int j8();

        List<g0> l5();

        boolean p();

        boolean t();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface q extends p2 {
        List<p.b> F2();

        p.b I5(int index);

        d a4();

        boolean b5();

        int g4();

        boolean k4();

        d s5();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class q0 extends k1.e<q0, a> implements r0 {
        private static final q0 DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 33;
        public static final int FEATURES_FIELD_NUMBER = 34;
        private static volatile f3<q0> PARSER = null;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        private int bitField0_;
        private boolean deprecated_;
        private o features_;
        private byte memoizedIsInitialized = 2;
        private r1.l<u0> uninterpretedOption_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.d<q0, a> implements r0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, u0 value) {
                g9();
                ((q0) this.f86865b).qa(index, value);
                return this;
            }

            public a B9(u0.a builderForValue) {
                g9();
                ((q0) this.f86865b).ra(builderForValue.build());
                return this;
            }

            public a C9(u0 value) {
                g9();
                ((q0) this.f86865b).ra(value);
                return this;
            }

            public a D9() {
                g9();
                ((q0) this.f86865b).sa();
                return this;
            }

            public a E9() {
                g9();
                ((q0) this.f86865b).ta();
                return this;
            }

            public a F9() {
                g9();
                ((q0) this.f86865b).ua();
                return this;
            }

            public a G9(o value) {
                g9();
                ((q0) this.f86865b).za(value);
                return this;
            }

            public a H9(int index) {
                g9();
                ((q0) this.f86865b).Pa(index);
                return this;
            }

            public a I9(boolean value) {
                g9();
                ((q0) this.f86865b).Qa(value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a J9(o.a builderForValue) {
                g9();
                ((q0) this.f86865b).Ra((o) builderForValue.build());
                return this;
            }

            public a K9(o value) {
                g9();
                ((q0) this.f86865b).Ra(value);
                return this;
            }

            public a L9(int index, u0.a builderForValue) {
                g9();
                ((q0) this.f86865b).Sa(index, builderForValue.build());
                return this;
            }

            public a M9(int index, u0 value) {
                g9();
                ((q0) this.f86865b).Sa(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
            public boolean j() {
                return ((q0) this.f86865b).j();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
            public o k() {
                return ((q0) this.f86865b).k();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
            public List<u0> l() {
                return Collections.unmodifiableList(((q0) this.f86865b).l());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
            public u0 n(int index) {
                return ((q0) this.f86865b).n(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
            public int o() {
                return ((q0) this.f86865b).o();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
            public boolean v() {
                return ((q0) this.f86865b).v();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
            public boolean w() {
                return ((q0) this.f86865b).w();
            }

            public a y9(Iterable<? extends u0> values) {
                g9();
                ((q0) this.f86865b).pa(values);
                return this;
            }

            public a z9(int index, u0.a builderForValue) {
                g9();
                ((q0) this.f86865b).qa(index, builderForValue.build());
                return this;
            }

            private a() {
                super(q0.DEFAULT_INSTANCE);
            }
        }

        static {
            q0 q0Var = new q0();
            DEFAULT_INSTANCE = q0Var;
            k1.M9(q0.class, q0Var);
        }

        private q0() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Aa() {
            return (a) DEFAULT_INSTANCE.K8();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a Ba(q0 prototype) {
            return (a) DEFAULT_INSTANCE.L8(prototype);
        }

        public static q0 Ca(InputStream input) throws IOException {
            return (q0) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static q0 Da(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (q0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static q0 Ea(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (q0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static q0 Fa(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (q0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static q0 Ga(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (q0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static q0 Ha(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (q0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static q0 Ia(InputStream input) throws IOException {
            return (q0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static q0 Ja(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (q0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static q0 Ka(ByteBuffer data) throws InvalidProtocolBufferException {
            return (q0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static q0 La(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (q0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static q0 Ma(byte[] data) throws InvalidProtocolBufferException {
            return (q0) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static q0 Na(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (q0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<q0> Oa() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Pa(int index) {
            va();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Qa(boolean value) {
            this.bitField0_ |= 2;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ra(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Sa(int index, u0 value) {
            value.getClass();
            va();
            this.uninterpretedOption_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pa(Iterable<? extends u0> values) {
            va();
            a.AbstractC0915a.L8(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qa(int index, u0 value) {
            value.getClass();
            va();
            this.uninterpretedOption_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ra(u0 value) {
            value.getClass();
            va();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sa() {
            this.bitField0_ &= -3;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta() {
            this.features_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua() {
            this.uninterpretedOption_ = j3.e();
        }

        private void va() {
            r1.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.b0()) {
                return;
            }
            this.uninterpretedOption_ = k1.o9(lVar);
        }

        public static q0 wa() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void za(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.wa()) {
                this.features_ = value;
            } else {
                o.a aVarYa = o.ya(this.features_);
                aVarYa.l9(value);
                this.features_ = aVarYa.J1();
            }
            this.bitField0_ |= 1;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new q0();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001!ϧ\u0003\u0000\u0001\u0002!ဇ\u0001\"ᐉ\u0000ϧЛ", new Object[]{"bitField0_", "deprecated_", "features_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<q0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (q0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
        public boolean j() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
        public o k() {
            o oVar = this.features_;
            return oVar == null ? o.wa() : oVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
        public List<u0> l() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
        public u0 n(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
        public int o() {
            return this.uninterpretedOption_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
        public boolean v() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.r0
        public boolean w() {
            return this.deprecated_;
        }

        public v0 xa(int index) {
            return this.uninterpretedOption_.get(index);
        }

        public List<? extends v0> ya() {
            return this.uninterpretedOption_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface r extends k1.f<o, o.a> {
        o.e C7();

        boolean E6();

        boolean G4();

        boolean H6();

        o.f Q3();

        boolean U2();

        boolean X3();

        o.g Y0();

        o.c g7();

        o.b l0();

        o.d w4();

        boolean x1();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface r0 extends k1.f<q0, q0.a> {
        boolean j();

        o k();

        List<u0> l();

        u0 n(int index);

        int o();

        boolean v();

        boolean w();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class s extends k1<s, a> implements t {
        private static final s DEFAULT_INSTANCE;
        public static final int DEFAULT_VALUE_FIELD_NUMBER = 7;
        public static final int EXTENDEE_FIELD_NUMBER = 2;
        public static final int JSON_NAME_FIELD_NUMBER = 10;
        public static final int LABEL_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int NUMBER_FIELD_NUMBER = 3;
        public static final int ONEOF_INDEX_FIELD_NUMBER = 9;
        public static final int OPTIONS_FIELD_NUMBER = 8;
        private static volatile f3<s> PARSER = null;
        public static final int PROTO3_OPTIONAL_FIELD_NUMBER = 17;
        public static final int TYPE_FIELD_NUMBER = 5;
        public static final int TYPE_NAME_FIELD_NUMBER = 6;
        private int bitField0_;
        private int number_;
        private int oneofIndex_;
        private u options_;
        private boolean proto3Optional_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private int label_ = 1;
        private int type_ = 1;
        private String typeName_ = "";
        private String extendee_ = "";
        private String defaultValue_ = "";
        private String jsonName_ = "";

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<s, a> implements t {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean A2() {
                return ((s) this.f86865b).A2();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean A6() {
                return ((s) this.f86865b).A6();
            }

            public a A9() {
                g9();
                ((s) this.f86865b).Ca();
                return this;
            }

            public a B9(u value) {
                g9();
                ((s) this.f86865b).Ea(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean C5() {
                return ((s) this.f86865b).C5();
            }

            public a C9(String value) {
                g9();
                ((s) this.f86865b).Ua(value);
                return this;
            }

            public a D9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((s) this.f86865b).Va(value);
                return this;
            }

            public a E9(String value) {
                g9();
                ((s) this.f86865b).Wa(value);
                return this;
            }

            public a F9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((s) this.f86865b).Xa(value);
                return this;
            }

            public a G9(String value) {
                g9();
                ((s) this.f86865b).Ya(value);
                return this;
            }

            public a H9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((s) this.f86865b).Za(value);
                return this;
            }

            public a I9(b value) {
                g9();
                ((s) this.f86865b).ab(value);
                return this;
            }

            public a J9(String value) {
                g9();
                ((s) this.f86865b).bb(value);
                return this;
            }

            public a K9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((s) this.f86865b).cb(value);
                return this;
            }

            public a L9(int value) {
                g9();
                ((s) this.f86865b).db(value);
                return this;
            }

            public a M9(int value) {
                g9();
                ((s) this.f86865b).eb(value);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a N9(u.b builderForValue) {
                g9();
                ((s) this.f86865b).fb((u) builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public String O() {
                return ((s) this.f86865b).O();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public com.google.crypto.tink.shaded.protobuf.u O7() {
                return ((s) this.f86865b).O7();
            }

            public a O9(u value) {
                g9();
                ((s) this.f86865b).fb(value);
                return this;
            }

            public a P9(boolean value) {
                g9();
                ((s) this.f86865b).gb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public com.google.crypto.tink.shaded.protobuf.u Q4() {
                return ((s) this.f86865b).Q4();
            }

            public a Q9(c value) {
                g9();
                ((s) this.f86865b).hb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public b R5() {
                return ((s) this.f86865b).R5();
            }

            public a R9(String value) {
                g9();
                ((s) this.f86865b).ib(value);
                return this;
            }

            public a S9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((s) this.f86865b).jb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean U7() {
                return ((s) this.f86865b).U7();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean V0() {
                return ((s) this.f86865b).V0();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean W3() {
                return ((s) this.f86865b).W3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public com.google.crypto.tink.shaded.protobuf.u b() {
                return ((s) this.f86865b).b();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public com.google.crypto.tink.shaded.protobuf.u c0() {
                return ((s) this.f86865b).c0();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public int d0() {
                return ((s) this.f86865b).d0();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean d6() {
                return ((s) this.f86865b).d6();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public String g8() {
                return ((s) this.f86865b).g8();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public String getName() {
                return ((s) this.f86865b).getName();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public int getNumber() {
                return ((s) this.f86865b).getNumber();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public u getOptions() {
                return ((s) this.f86865b).getOptions();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public c getType() {
                return ((s) this.f86865b).getType();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public String getTypeName() {
                return ((s) this.f86865b).getTypeName();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean i6() {
                return ((s) this.f86865b).i6();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean n0() {
                return ((s) this.f86865b).n0();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean p() {
                return ((s) this.f86865b).p();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean q5() {
                return ((s) this.f86865b).q5();
            }

            public a q9() {
                g9();
                ((s) this.f86865b).sa();
                return this;
            }

            public a r9() {
                g9();
                ((s) this.f86865b).ta();
                return this;
            }

            public a s9() {
                g9();
                ((s) this.f86865b).ua();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public boolean t() {
                return ((s) this.f86865b).t();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public String t0() {
                return ((s) this.f86865b).t0();
            }

            public a t9() {
                g9();
                ((s) this.f86865b).va();
                return this;
            }

            public a u9() {
                g9();
                ((s) this.f86865b).wa();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t
            public com.google.crypto.tink.shaded.protobuf.u v0() {
                return ((s) this.f86865b).v0();
            }

            public a v9() {
                g9();
                ((s) this.f86865b).xa();
                return this;
            }

            public a w9() {
                g9();
                ((s) this.f86865b).ya();
                return this;
            }

            public a x9() {
                g9();
                ((s) this.f86865b).za();
                return this;
            }

            public a y9() {
                g9();
                ((s) this.f86865b).Aa();
                return this;
            }

            public a z9() {
                g9();
                ((s) this.f86865b).Ba();
                return this;
            }

            private a() {
                super(s.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum b implements r1.c {
            LABEL_OPTIONAL(1),
            LABEL_REPEATED(3),
            LABEL_REQUIRED(2);

            public static final int LABEL_OPTIONAL_VALUE = 1;
            public static final int LABEL_REPEATED_VALUE = 3;
            public static final int LABEL_REQUIRED_VALUE = 2;
            private static final r1.d<b> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<b> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public b a(int number) {
                    return b.a(number);
                }
            }

            /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0$s$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class C0925b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86797a = new C0925b();

                private C0925b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return b.a(number) != null;
                }
            }

            b(int value) {
                this.value = value;
            }

            public static b a(int value) {
                if (value == 1) {
                    return LABEL_OPTIONAL;
                }
                if (value == 2) {
                    return LABEL_REQUIRED;
                }
                if (value != 3) {
                    return null;
                }
                return LABEL_REPEATED;
            }

            public static r1.d<b> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return C0925b.f86797a;
            }

            @Deprecated
            public static b d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum c implements r1.c {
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
            TYPE_SINT64(18);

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
            private static final r1.d<c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<c> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public c a(int number) {
                    return c.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86798a = new b();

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
                switch (value) {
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

            public static r1.d<c> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86798a;
            }

            @Deprecated
            public static c d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            s sVar = new s();
            DEFAULT_INSTANCE = sVar;
            k1.M9(s.class, sVar);
        }

        private s() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Aa() {
            this.bitField0_ &= -1025;
            this.proto3Optional_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ba() {
            this.bitField0_ &= -9;
            this.type_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ca() {
            this.bitField0_ &= -17;
            this.typeName_ = DEFAULT_INSTANCE.typeName_;
        }

        public static s Da() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ea(u value) {
            value.getClass();
            u uVar = this.options_;
            if (uVar == null || uVar == u.rb()) {
                this.options_ = value;
            } else {
                u.b bVarZb = u.zb(this.options_);
                bVarZb.l9(value);
                this.options_ = bVarZb.J1();
            }
            this.bitField0_ |= 512;
        }

        public static a Fa() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a Ga(s prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static s Ha(InputStream input) throws IOException {
            return (s) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static s Ia(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (s) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static s Ja(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (s) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static s Ka(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (s) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static s La(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (s) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static s Ma(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (s) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static s Na(InputStream input) throws IOException {
            return (s) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static s Oa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (s) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static s Pa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (s) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static s Qa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (s) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static s Ra(byte[] data) throws InvalidProtocolBufferException {
            return (s) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static s Sa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (s) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<s> Ta() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ua(String value) {
            value.getClass();
            this.bitField0_ |= 64;
            this.defaultValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Va(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.defaultValue_ = value.z0(r1.f86999b);
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Wa(String value) {
            value.getClass();
            this.bitField0_ |= 32;
            this.extendee_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Xa(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.extendee_ = value.z0(r1.f86999b);
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ya(String value) {
            value.getClass();
            this.bitField0_ |= 256;
            this.jsonName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Za(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.jsonName_ = value.z0(r1.f86999b);
            this.bitField0_ |= 256;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ab(b value) {
            this.label_ = value.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bb(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cb(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.name_ = value.z0(r1.f86999b);
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void db(int value) {
            this.bitField0_ |= 2;
            this.number_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void eb(int value) {
            this.bitField0_ |= 128;
            this.oneofIndex_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fb(u value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 512;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb(boolean value) {
            this.bitField0_ |= 1024;
            this.proto3Optional_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hb(c value) {
            this.type_ = value.getNumber();
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ib(String value) {
            value.getClass();
            this.bitField0_ |= 16;
            this.typeName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void jb(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.typeName_ = value.z0(r1.f86999b);
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sa() {
            this.bitField0_ &= -65;
            this.defaultValue_ = DEFAULT_INSTANCE.defaultValue_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta() {
            this.bitField0_ &= -33;
            this.extendee_ = DEFAULT_INSTANCE.extendee_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua() {
            this.bitField0_ &= -257;
            this.jsonName_ = DEFAULT_INSTANCE.jsonName_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void va() {
            this.bitField0_ &= -5;
            this.label_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wa() {
            this.bitField0_ &= -2;
            this.name_ = DEFAULT_INSTANCE.name_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xa() {
            this.bitField0_ &= -3;
            this.number_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ya() {
            this.bitField0_ &= -129;
            this.oneofIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void za() {
            this.options_ = null;
            this.bitField0_ &= -513;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean A2() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean A6() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean C5() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public String O() {
            return this.defaultValue_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public com.google.crypto.tink.shaded.protobuf.u O7() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.typeName_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new s();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u000b\u0000\u0001\u0001\u0011\u000b\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0005\u0003င\u0001\u0004᠌\u0002\u0005᠌\u0003\u0006ဈ\u0004\u0007ဈ\u0006\bᐉ\t\tင\u0007\nဈ\b\u0011ဇ\n", new Object[]{"bitField0_", "name_", "extendee_", "number_", "label_", b.C0925b.f86797a, "type_", c.b.f86798a, "typeName_", "defaultValue_", "options_", "oneofIndex_", "jsonName_", "proto3Optional_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<s> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (s.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public com.google.crypto.tink.shaded.protobuf.u Q4() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.extendee_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public b R5() {
            b bVarA = b.a(this.label_);
            return bVarA == null ? b.LABEL_OPTIONAL : bVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean U7() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean V0() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean W3() {
            return this.proto3Optional_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public com.google.crypto.tink.shaded.protobuf.u b() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.name_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public com.google.crypto.tink.shaded.protobuf.u c0() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.defaultValue_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public int d0() {
            return this.oneofIndex_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean d6() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public String g8() {
            return this.extendee_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public String getName() {
            return this.name_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public int getNumber() {
            return this.number_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public u getOptions() {
            u uVar = this.options_;
            return uVar == null ? u.rb() : uVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public c getType() {
            c cVarA = c.a(this.type_);
            return cVarA == null ? c.TYPE_DOUBLE : cVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public String getTypeName() {
            return this.typeName_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean i6() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean n0() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean p() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean q5() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public boolean t() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public String t0() {
            return this.jsonName_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t
        public com.google.crypto.tink.shaded.protobuf.u v0() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.jsonName_);
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class s0 extends k1<s0, a> implements t0 {
        private static final s0 DEFAULT_INSTANCE;
        public static final int LOCATION_FIELD_NUMBER = 1;
        private static volatile f3<s0> PARSER;
        private r1.l<b> location_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<s0, a> implements t0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t0
            public b N4(int index) {
                return ((s0) this.f86865b).N4(index);
            }

            public a q9(Iterable<? extends b> values) {
                g9();
                ((s0) this.f86865b).W9(values);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t0
            public int r5() {
                return ((s0) this.f86865b).r5();
            }

            public a r9(int index, b.a builderForValue) {
                g9();
                ((s0) this.f86865b).X9(index, builderForValue.build());
                return this;
            }

            public a s9(int index, b value) {
                g9();
                ((s0) this.f86865b).X9(index, value);
                return this;
            }

            public a t9(b.a builderForValue) {
                g9();
                ((s0) this.f86865b).Y9(builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.t0
            public List<b> u8() {
                return Collections.unmodifiableList(((s0) this.f86865b).u8());
            }

            public a u9(b value) {
                g9();
                ((s0) this.f86865b).Y9(value);
                return this;
            }

            public a v9() {
                g9();
                ((s0) this.f86865b).Z9();
                return this;
            }

            public a w9(int index) {
                g9();
                ((s0) this.f86865b).ta(index);
                return this;
            }

            public a x9(int index, b.a builderForValue) {
                g9();
                ((s0) this.f86865b).ua(index, builderForValue.build());
                return this;
            }

            public a y9(int index, b value) {
                g9();
                ((s0) this.f86865b).ua(index, value);
                return this;
            }

            private a() {
                super(s0.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class b extends k1<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int LEADING_COMMENTS_FIELD_NUMBER = 3;
            public static final int LEADING_DETACHED_COMMENTS_FIELD_NUMBER = 6;
            private static volatile f3<b> PARSER = null;
            public static final int PATH_FIELD_NUMBER = 1;
            public static final int SPAN_FIELD_NUMBER = 2;
            public static final int TRAILING_COMMENTS_FIELD_NUMBER = 4;
            private int bitField0_;
            private int pathMemoizedSerializedSize = -1;
            private int spanMemoizedSerializedSize = -1;
            private r1.g path_ = q1.i();
            private r1.g span_ = q1.i();
            private String leadingComments_ = "";
            private String trailingComments_ = "";
            private r1.l<String> leadingDetachedComments_ = j3.e();

            /* JADX INFO: compiled from: DescriptorProtos.java */
            public static final class a extends k1.b<b, a> implements c {
                /* synthetic */ a(a aVar) {
                    this();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public int A3() {
                    return ((b) this.f86865b).A3();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public boolean A4() {
                    return ((b) this.f86865b).A4();
                }

                public a A9() {
                    g9();
                    ((b) this.f86865b).ta();
                    return this;
                }

                public a B9() {
                    g9();
                    ((b) this.f86865b).ua();
                    return this;
                }

                public a C9(String value) {
                    g9();
                    ((b) this.f86865b).Oa(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public int D0(int index) {
                    return ((b) this.f86865b).D0(index);
                }

                public a D9(com.google.crypto.tink.shaded.protobuf.u value) {
                    g9();
                    ((b) this.f86865b).Pa(value);
                    return this;
                }

                public a E9(int index, String value) {
                    g9();
                    ((b) this.f86865b).Qa(index, value);
                    return this;
                }

                public a F9(int index, int value) {
                    g9();
                    ((b) this.f86865b).Ra(index, value);
                    return this;
                }

                public a G9(int index, int value) {
                    g9();
                    ((b) this.f86865b).Sa(index, value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public int H1() {
                    return ((b) this.f86865b).H1();
                }

                public a H9(String value) {
                    g9();
                    ((b) this.f86865b).Ta(value);
                    return this;
                }

                public a I9(com.google.crypto.tink.shaded.protobuf.u value) {
                    g9();
                    ((b) this.f86865b).Ua(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public List<Integer> J5() {
                    return Collections.unmodifiableList(((b) this.f86865b).J5());
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public com.google.crypto.tink.shaded.protobuf.u N7() {
                    return ((b) this.f86865b).N7();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public String O2() {
                    return ((b) this.f86865b).O2();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public int O6() {
                    return ((b) this.f86865b).O6();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public List<Integer> P0() {
                    return Collections.unmodifiableList(((b) this.f86865b).P0());
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public com.google.crypto.tink.shaded.protobuf.u P4(int index) {
                    return ((b) this.f86865b).P4(index);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public List<String> c3() {
                    return Collections.unmodifiableList(((b) this.f86865b).c3());
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public com.google.crypto.tink.shaded.protobuf.u c5() {
                    return ((b) this.f86865b).c5();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public int f6(int index) {
                    return ((b) this.f86865b).f6(index);
                }

                public a q9(Iterable<String> values) {
                    g9();
                    ((b) this.f86865b).ja(values);
                    return this;
                }

                public a r9(Iterable<? extends Integer> values) {
                    g9();
                    ((b) this.f86865b).ka(values);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public boolean s4() {
                    return ((b) this.f86865b).s4();
                }

                public a s9(Iterable<? extends Integer> values) {
                    g9();
                    ((b) this.f86865b).la(values);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public String t7(int index) {
                    return ((b) this.f86865b).t7(index);
                }

                public a t9(String value) {
                    g9();
                    ((b) this.f86865b).ma(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
                public String u3() {
                    return ((b) this.f86865b).u3();
                }

                public a u9(com.google.crypto.tink.shaded.protobuf.u value) {
                    g9();
                    ((b) this.f86865b).na(value);
                    return this;
                }

                public a v9(int value) {
                    g9();
                    ((b) this.f86865b).oa(value);
                    return this;
                }

                public a w9(int value) {
                    g9();
                    ((b) this.f86865b).pa(value);
                    return this;
                }

                public a x9() {
                    g9();
                    ((b) this.f86865b).qa();
                    return this;
                }

                public a y9() {
                    g9();
                    ((b) this.f86865b).ra();
                    return this;
                }

                public a z9() {
                    g9();
                    ((b) this.f86865b).sa();
                    return this;
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
                }
            }

            static {
                b bVar = new b();
                DEFAULT_INSTANCE = bVar;
                k1.M9(b.class, bVar);
            }

            private b() {
            }

            public static a Aa(b prototype) {
                return DEFAULT_INSTANCE.L8(prototype);
            }

            public static b Ba(InputStream input) throws IOException {
                return (b) k1.u9(DEFAULT_INSTANCE, input);
            }

            public static b Ca(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b Da(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                return (b) k1.w9(DEFAULT_INSTANCE, data);
            }

            public static b Ea(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static b Fa(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return (b) k1.y9(DEFAULT_INSTANCE, input);
            }

            public static b Ga(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b Ha(InputStream input) throws IOException {
                return (b) k1.A9(DEFAULT_INSTANCE, input);
            }

            public static b Ia(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b Ja(ByteBuffer data) throws InvalidProtocolBufferException {
                return (b) k1.C9(DEFAULT_INSTANCE, data);
            }

            public static b Ka(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static b La(byte[] data) throws InvalidProtocolBufferException {
                return (b) k1.E9(DEFAULT_INSTANCE, data);
            }

            public static b Ma(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f3<b> Na() {
                return DEFAULT_INSTANCE.p2();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Oa(String value) {
                value.getClass();
                this.bitField0_ |= 1;
                this.leadingComments_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Pa(com.google.crypto.tink.shaded.protobuf.u value) {
                value.getClass();
                this.leadingComments_ = value.z0(r1.f86999b);
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Qa(int index, String value) {
                value.getClass();
                va();
                this.leadingDetachedComments_.set(index, value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ra(int index, int value) {
                wa();
                this.path_.p(index, value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Sa(int index, int value) {
                xa();
                this.span_.p(index, value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ta(String value) {
                value.getClass();
                this.bitField0_ |= 2;
                this.trailingComments_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Ua(com.google.crypto.tink.shaded.protobuf.u value) {
                value.getClass();
                this.trailingComments_ = value.z0(r1.f86999b);
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ja(Iterable<String> values) {
                va();
                a.AbstractC0915a.L8(values, this.leadingDetachedComments_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ka(Iterable<? extends Integer> values) {
                wa();
                a.AbstractC0915a.L8(values, this.path_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void la(Iterable<? extends Integer> values) {
                xa();
                a.AbstractC0915a.L8(values, this.span_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ma(String value) {
                value.getClass();
                va();
                this.leadingDetachedComments_.add(value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void na(com.google.crypto.tink.shaded.protobuf.u value) {
                va();
                r1.l<String> lVar = this.leadingDetachedComments_;
                value.getClass();
                lVar.add(value.z0(r1.f86999b));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void oa(int value) {
                wa();
                this.path_.d0(value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void pa(int value) {
                xa();
                this.span_.d0(value);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void qa() {
                this.bitField0_ &= -2;
                this.leadingComments_ = DEFAULT_INSTANCE.leadingComments_;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ra() {
                this.leadingDetachedComments_ = j3.e();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void sa() {
                this.path_ = q1.i();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ta() {
                this.span_ = q1.i();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ua() {
                this.bitField0_ &= -3;
                this.trailingComments_ = DEFAULT_INSTANCE.trailingComments_;
            }

            private void va() {
                r1.l<String> lVar = this.leadingDetachedComments_;
                if (lVar.b0()) {
                    return;
                }
                this.leadingDetachedComments_ = k1.o9(lVar);
            }

            private void wa() {
                r1.g gVar = this.path_;
                if (gVar.b0()) {
                    return;
                }
                this.path_ = k1.m9(gVar);
            }

            private void xa() {
                r1.g gVar = this.span_;
                if (gVar.b0()) {
                    return;
                }
                this.span_ = k1.m9(gVar);
            }

            public static b ya() {
                return DEFAULT_INSTANCE;
            }

            public static a za() {
                return DEFAULT_INSTANCE.K8();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public int A3() {
                return this.leadingDetachedComments_.size();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public boolean A4() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public int D0(int index) {
                return this.path_.getInt(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public int H1() {
                return this.path_.size();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public List<Integer> J5() {
                return this.span_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public com.google.crypto.tink.shaded.protobuf.u N7() {
                return com.google.crypto.tink.shaded.protobuf.u.z(this.trailingComments_);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public String O2() {
                return this.trailingComments_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public int O6() {
                return this.span_.size();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1
            protected final Object O8(k1.i method, Object arg0, Object arg1) {
                f3 cVar;
                a aVar = null;
                switch (a.f86785a[method.ordinal()]) {
                    case 1:
                        return new b();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return new l3(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0003\u0000\u0001'\u0002'\u0003ဈ\u0000\u0004ဈ\u0001\u0006\u001a", new Object[]{"bitField0_", "path_", "span_", "leadingComments_", "trailingComments_", "leadingDetachedComments_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        f3<b> f3Var = PARSER;
                        if (f3Var != null) {
                            return f3Var;
                        }
                        synchronized (b.class) {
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

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public List<Integer> P0() {
                return this.path_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public com.google.crypto.tink.shaded.protobuf.u P4(int index) {
                return com.google.crypto.tink.shaded.protobuf.u.z(this.leadingDetachedComments_.get(index));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public List<String> c3() {
                return this.leadingDetachedComments_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public com.google.crypto.tink.shaded.protobuf.u c5() {
                return com.google.crypto.tink.shaded.protobuf.u.z(this.leadingComments_);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public int f6(int index) {
                return this.span_.getInt(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public boolean s4() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public String t7(int index) {
                return this.leadingDetachedComments_.get(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.s0.c
            public String u3() {
                return this.leadingComments_;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public interface c extends p2 {
            int A3();

            boolean A4();

            int D0(int index);

            int H1();

            List<Integer> J5();

            com.google.crypto.tink.shaded.protobuf.u N7();

            String O2();

            int O6();

            List<Integer> P0();

            com.google.crypto.tink.shaded.protobuf.u P4(int index);

            List<String> c3();

            com.google.crypto.tink.shaded.protobuf.u c5();

            int f6(int index);

            boolean s4();

            String t7(int index);

            String u3();
        }

        static {
            s0 s0Var = new s0();
            DEFAULT_INSTANCE = s0Var;
            k1.M9(s0.class, s0Var);
        }

        private s0() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void W9(Iterable<? extends b> values) {
            aa();
            a.AbstractC0915a.L8(values, this.location_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X9(int index, b value) {
            value.getClass();
            aa();
            this.location_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Y9(b value) {
            value.getClass();
            aa();
            this.location_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z9() {
            this.location_ = j3.e();
        }

        private void aa() {
            r1.l<b> lVar = this.location_;
            if (lVar.b0()) {
                return;
            }
            this.location_ = k1.o9(lVar);
        }

        public static s0 ba() {
            return DEFAULT_INSTANCE;
        }

        public static a ea() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a fa(s0 prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static s0 ga(InputStream input) throws IOException {
            return (s0) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static s0 ha(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (s0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static s0 ia(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (s0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static s0 ja(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (s0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static s0 ka(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (s0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static s0 la(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (s0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static s0 ma(InputStream input) throws IOException {
            return (s0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static s0 na(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (s0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static s0 oa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (s0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static s0 pa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (s0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static s0 qa(byte[] data) throws InvalidProtocolBufferException {
            return (s0) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static s0 ra(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (s0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<s0> sa() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta(int index) {
            aa();
            this.location_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua(int index, b value) {
            value.getClass();
            aa();
            this.location_.set(index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t0
        public b N4(int index) {
            return this.location_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new s0();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"location_", b.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<s0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (s0.class) {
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

        public c ca(int index) {
            return this.location_.get(index);
        }

        public List<? extends c> da() {
            return this.location_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t0
        public int r5() {
            return this.location_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.t0
        public List<b> u8() {
            return this.location_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface t extends p2 {
        boolean A2();

        boolean A6();

        boolean C5();

        String O();

        com.google.crypto.tink.shaded.protobuf.u O7();

        com.google.crypto.tink.shaded.protobuf.u Q4();

        s.b R5();

        boolean U7();

        boolean V0();

        boolean W3();

        com.google.crypto.tink.shaded.protobuf.u b();

        com.google.crypto.tink.shaded.protobuf.u c0();

        int d0();

        boolean d6();

        String g8();

        String getName();

        int getNumber();

        u getOptions();

        s.c getType();

        String getTypeName();

        boolean i6();

        boolean n0();

        boolean p();

        boolean q5();

        boolean t();

        String t0();

        com.google.crypto.tink.shaded.protobuf.u v0();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface t0 extends p2 {
        s0.b N4(int index);

        int r5();

        List<s0.b> u8();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class u extends k1.e<u, b> implements v {
        public static final int CTYPE_FIELD_NUMBER = 1;
        public static final int DEBUG_REDACT_FIELD_NUMBER = 16;
        private static final u DEFAULT_INSTANCE;
        public static final int DEPRECATED_FIELD_NUMBER = 3;
        public static final int EDITION_DEFAULTS_FIELD_NUMBER = 20;
        public static final int FEATURES_FIELD_NUMBER = 21;
        public static final int FEATURE_SUPPORT_FIELD_NUMBER = 22;
        public static final int JSTYPE_FIELD_NUMBER = 6;
        public static final int LAZY_FIELD_NUMBER = 5;
        public static final int PACKED_FIELD_NUMBER = 2;
        private static volatile f3<u> PARSER = null;
        public static final int RETENTION_FIELD_NUMBER = 17;
        public static final int TARGETS_FIELD_NUMBER = 19;
        public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
        public static final int UNVERIFIED_LAZY_FIELD_NUMBER = 15;
        public static final int WEAK_FIELD_NUMBER = 10;
        private static final r1.h.a<j> targets_converter_ = new a();
        private int bitField0_;
        private int ctype_;
        private boolean debugRedact_;
        private boolean deprecated_;
        private f featureSupport_;
        private o features_;
        private int jstype_;
        private boolean lazy_;
        private boolean packed_;
        private int retention_;
        private boolean unverifiedLazy_;
        private boolean weak_;
        private byte memoizedIsInitialized = 2;
        private r1.g targets_ = q1.i();
        private r1.l<d> editionDefaults_ = j3.e();
        private r1.l<u0> uninterpretedOption_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        class a implements r1.h.a<j> {
            a() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.h.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public j a(int from) {
                j jVarA = j.a(from);
                return jVarA == null ? j.TARGET_TYPE_UNKNOWN : jVarA;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class b extends k1.d<u, b> implements v {
            /* synthetic */ b(a aVar) {
                this();
            }

            public b A9(Iterable<? extends u0> values) {
                g9();
                ((u) this.f86865b).Ua(values);
                return this;
            }

            public b B9(int index, d.a builderForValue) {
                g9();
                ((u) this.f86865b).Va(index, builderForValue.build());
                return this;
            }

            public b C9(int index, d value) {
                g9();
                ((u) this.f86865b).Va(index, value);
                return this;
            }

            public b D9(d.a builderForValue) {
                g9();
                ((u) this.f86865b).Wa(builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public int E3() {
                return ((u) this.f86865b).E3();
            }

            public b E9(d value) {
                g9();
                ((u) this.f86865b).Wa(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean F8() {
                return ((u) this.f86865b).F8();
            }

            public b F9(j value) {
                g9();
                ((u) this.f86865b).Xa(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public List<d> G8() {
                return Collections.unmodifiableList(((u) this.f86865b).G8());
            }

            public b G9(int index, u0.a builderForValue) {
                g9();
                ((u) this.f86865b).Ya(index, builderForValue.build());
                return this;
            }

            public b H9(int index, u0 value) {
                g9();
                ((u) this.f86865b).Ya(index, value);
                return this;
            }

            public b I9(u0.a builderForValue) {
                g9();
                ((u) this.f86865b).Za(builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public c J3() {
                return ((u) this.f86865b).J3();
            }

            public b J9(u0 value) {
                g9();
                ((u) this.f86865b).Za(value);
                return this;
            }

            public b K9() {
                g9();
                ((u) this.f86865b).ab();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean L1() {
                return ((u) this.f86865b).L1();
            }

            public b L9() {
                g9();
                ((u) this.f86865b).bb();
                return this;
            }

            public b M9() {
                g9();
                ((u) this.f86865b).cb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public f N0() {
                return ((u) this.f86865b).N0();
            }

            public b N9() {
                g9();
                ((u) this.f86865b).db();
                return this;
            }

            public b O9() {
                g9();
                ((u) this.f86865b).eb();
                return this;
            }

            public b P9() {
                g9();
                ((u) this.f86865b).fb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public i Q6() {
                return ((u) this.f86865b).Q6();
            }

            public b Q9() {
                g9();
                ((u) this.f86865b).gb();
                return this;
            }

            public b R9() {
                g9();
                ((u) this.f86865b).hb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean S6() {
                return ((u) this.f86865b).S6();
            }

            public b S9() {
                g9();
                ((u) this.f86865b).ib();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean T1() {
                return ((u) this.f86865b).T1();
            }

            public b T9() {
                g9();
                ((u) this.f86865b).jb();
                return this;
            }

            public b U9() {
                g9();
                ((u) this.f86865b).kb();
                return this;
            }

            public b V9() {
                g9();
                ((u) this.f86865b).lb();
                return this;
            }

            public b W9() {
                g9();
                ((u) this.f86865b).mb();
                return this;
            }

            public b X9() {
                g9();
                ((u) this.f86865b).nb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean Y4() {
                return ((u) this.f86865b).Y4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean Y6() {
                return ((u) this.f86865b).Y6();
            }

            public b Y9(f value) {
                g9();
                ((u) this.f86865b).wb(value);
                return this;
            }

            public b Z9(o value) {
                g9();
                ((u) this.f86865b).xb(value);
                return this;
            }

            public b aa(int index) {
                g9();
                ((u) this.f86865b).Nb(index);
                return this;
            }

            public b ba(int index) {
                g9();
                ((u) this.f86865b).Ob(index);
                return this;
            }

            public b ca(c value) {
                g9();
                ((u) this.f86865b).Pb(value);
                return this;
            }

            public b da(boolean value) {
                g9();
                ((u) this.f86865b).Qb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean e3() {
                return ((u) this.f86865b).e3();
            }

            public b ea(boolean value) {
                g9();
                ((u) this.f86865b).Rb(value);
                return this;
            }

            public b fa(int index, d.a builderForValue) {
                g9();
                ((u) this.f86865b).Sb(index, builderForValue.build());
                return this;
            }

            public b ga(int index, d value) {
                g9();
                ((u) this.f86865b).Sb(index, value);
                return this;
            }

            public b ha(f.a builderForValue) {
                g9();
                ((u) this.f86865b).Tb(builderForValue.build());
                return this;
            }

            public b ia(f value) {
                g9();
                ((u) this.f86865b).Tb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean j() {
                return ((u) this.f86865b).j();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b ja(o.a builderForValue) {
                g9();
                ((u) this.f86865b).Ub((o) builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public o k() {
                return ((u) this.f86865b).k();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean k0() {
                return ((u) this.f86865b).k0();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean k6() {
                return ((u) this.f86865b).k6();
            }

            public b ka(o value) {
                g9();
                ((u) this.f86865b).Ub(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public List<u0> l() {
                return Collections.unmodifiableList(((u) this.f86865b).l());
            }

            public b la(h value) {
                g9();
                ((u) this.f86865b).Vb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean m1() {
                return ((u) this.f86865b).m1();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public d m5(int index) {
                return ((u) this.f86865b).m5(index);
            }

            public b ma(boolean value) {
                g9();
                ((u) this.f86865b).Wb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public u0 n(int index) {
                return ((u) this.f86865b).n(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public h n6() {
                return ((u) this.f86865b).n6();
            }

            public b na(boolean value) {
                g9();
                ((u) this.f86865b).Xb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public int o() {
                return ((u) this.f86865b).o();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean o4() {
                return ((u) this.f86865b).o4();
            }

            public b oa(i value) {
                g9();
                ((u) this.f86865b).Yb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public j p4(int index) {
                return ((u) this.f86865b).p4(index);
            }

            public b pa(int index, j value) {
                g9();
                ((u) this.f86865b).Zb(index, value);
                return this;
            }

            public b qa(int index, u0.a builderForValue) {
                g9();
                ((u) this.f86865b).ac(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public List<j> r8() {
                return ((u) this.f86865b).r8();
            }

            public b ra(int index, u0 value) {
                g9();
                ((u) this.f86865b).ac(index, value);
                return this;
            }

            public b sa(boolean value) {
                g9();
                ((u) this.f86865b).bc(value);
                return this;
            }

            public b ta(boolean value) {
                g9();
                ((u) this.f86865b).cc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean v() {
                return ((u) this.f86865b).v();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean v2() {
                return ((u) this.f86865b).v2();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean v8() {
                return ((u) this.f86865b).v8();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean w() {
                return ((u) this.f86865b).w();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public int x2() {
                return ((u) this.f86865b).x2();
            }

            public b y9(Iterable<? extends d> values) {
                g9();
                ((u) this.f86865b).Sa(values);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v
            public boolean z2() {
                return ((u) this.f86865b).z2();
            }

            public b z9(Iterable<? extends j> values) {
                g9();
                ((u) this.f86865b).Ta(values);
                return this;
            }

            private b() {
                super(u.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum c implements r1.c {
            STRING(0),
            CORD(1),
            STRING_PIECE(2);

            public static final int CORD_VALUE = 1;
            public static final int STRING_PIECE_VALUE = 2;
            public static final int STRING_VALUE = 0;
            private static final r1.d<c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<c> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public c a(int number) {
                    return c.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86799a = new b();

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
                    return STRING;
                }
                if (value == 1) {
                    return CORD;
                }
                if (value != 2) {
                    return null;
                }
                return STRING_PIECE;
            }

            public static r1.d<c> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86799a;
            }

            @Deprecated
            public static c d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class d extends k1<d, a> implements e {
            private static final d DEFAULT_INSTANCE;
            public static final int EDITION_FIELD_NUMBER = 3;
            private static volatile f3<d> PARSER = null;
            public static final int VALUE_FIELD_NUMBER = 2;
            private int bitField0_;
            private int edition_;
            private String value_ = "";

            /* JADX INFO: compiled from: DescriptorProtos.java */
            public static final class a extends k1.b<d, a> implements e {
                /* synthetic */ a(a aVar) {
                    this();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.e
                public d C() {
                    return ((d) this.f86865b).C();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.e
                public String getValue() {
                    return ((d) this.f86865b).getValue();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.e
                public boolean p0() {
                    return ((d) this.f86865b).p0();
                }

                public a q9() {
                    g9();
                    ((d) this.f86865b).V9();
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.e
                public boolean r0() {
                    return ((d) this.f86865b).r0();
                }

                public a r9() {
                    g9();
                    ((d) this.f86865b).W9();
                    return this;
                }

                public a s9(d value) {
                    g9();
                    ((d) this.f86865b).na(value);
                    return this;
                }

                public a t9(String value) {
                    g9();
                    ((d) this.f86865b).oa(value);
                    return this;
                }

                public a u9(com.google.crypto.tink.shaded.protobuf.u value) {
                    g9();
                    ((d) this.f86865b).pa(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.e
                public com.google.crypto.tink.shaded.protobuf.u x() {
                    return ((d) this.f86865b).x();
                }

                private a() {
                    super(d.DEFAULT_INSTANCE);
                }
            }

            static {
                d dVar = new d();
                DEFAULT_INSTANCE = dVar;
                k1.M9(d.class, dVar);
            }

            private d() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void V9() {
                this.bitField0_ &= -2;
                this.edition_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void W9() {
                this.bitField0_ &= -3;
                this.value_ = DEFAULT_INSTANCE.value_;
            }

            public static d X9() {
                return DEFAULT_INSTANCE;
            }

            public static a Y9() {
                return DEFAULT_INSTANCE.K8();
            }

            public static a Z9(d prototype) {
                return DEFAULT_INSTANCE.L8(prototype);
            }

            public static d aa(InputStream input) throws IOException {
                return (d) k1.u9(DEFAULT_INSTANCE, input);
            }

            public static d ba(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (d) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static d ca(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                return (d) k1.w9(DEFAULT_INSTANCE, data);
            }

            public static d da(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (d) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static d ea(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return (d) k1.y9(DEFAULT_INSTANCE, input);
            }

            public static d fa(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (d) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static d ga(InputStream input) throws IOException {
                return (d) k1.A9(DEFAULT_INSTANCE, input);
            }

            public static d ha(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (d) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static d ia(ByteBuffer data) throws InvalidProtocolBufferException {
                return (d) k1.C9(DEFAULT_INSTANCE, data);
            }

            public static d ja(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (d) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static d ka(byte[] data) throws InvalidProtocolBufferException {
                return (d) k1.E9(DEFAULT_INSTANCE, data);
            }

            public static d la(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (d) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f3<d> ma() {
                return DEFAULT_INSTANCE.p2();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void na(d value) {
                this.edition_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void oa(String value) {
                value.getClass();
                this.bitField0_ |= 2;
                this.value_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void pa(com.google.crypto.tink.shaded.protobuf.u value) {
                value.getClass();
                this.value_ = value.z0(r1.f86999b);
                this.bitField0_ |= 2;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.e
            public d C() {
                d dVarA = d.a(this.edition_);
                return dVarA == null ? d.EDITION_UNKNOWN : dVarA;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1
            protected final Object O8(k1.i method, Object arg0, Object arg1) {
                f3 cVar;
                a aVar = null;
                switch (a.f86785a[method.ordinal()]) {
                    case 1:
                        return new d();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return new l3(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဈ\u0001\u0003᠌\u0000", new Object[]{"bitField0_", "value_", "edition_", d.b.f86788a});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        f3<d> f3Var = PARSER;
                        if (f3Var != null) {
                            return f3Var;
                        }
                        synchronized (d.class) {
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

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.e
            public String getValue() {
                return this.value_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.e
            public boolean p0() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.e
            public boolean r0() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.e
            public com.google.crypto.tink.shaded.protobuf.u x() {
                return com.google.crypto.tink.shaded.protobuf.u.z(this.value_);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public interface e extends p2 {
            d C();

            String getValue();

            boolean p0();

            boolean r0();

            com.google.crypto.tink.shaded.protobuf.u x();
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class f extends k1<f, a> implements g {
            private static final f DEFAULT_INSTANCE;
            public static final int DEPRECATION_WARNING_FIELD_NUMBER = 3;
            public static final int EDITION_DEPRECATED_FIELD_NUMBER = 2;
            public static final int EDITION_INTRODUCED_FIELD_NUMBER = 1;
            public static final int EDITION_REMOVED_FIELD_NUMBER = 4;
            private static volatile f3<f> PARSER;
            private int bitField0_;
            private String deprecationWarning_ = "";
            private int editionDeprecated_;
            private int editionIntroduced_;
            private int editionRemoved_;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            public static final class a extends k1.b<f, a> implements g {
                /* synthetic */ a(a aVar) {
                    this();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
                public d C2() {
                    return ((f) this.f86865b).C2();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
                public d M6() {
                    return ((f) this.f86865b).M6();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
                public String T7() {
                    return ((f) this.f86865b).T7();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
                public d Y2() {
                    return ((f) this.f86865b).Y2();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
                public boolean h3() {
                    return ((f) this.f86865b).h3();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
                public boolean i7() {
                    return ((f) this.f86865b).i7();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
                public boolean k5() {
                    return ((f) this.f86865b).k5();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
                public com.google.crypto.tink.shaded.protobuf.u n8() {
                    return ((f) this.f86865b).n8();
                }

                public a q9() {
                    g9();
                    ((f) this.f86865b).Z9();
                    return this;
                }

                public a r9() {
                    g9();
                    ((f) this.f86865b).aa();
                    return this;
                }

                public a s9() {
                    g9();
                    ((f) this.f86865b).ba();
                    return this;
                }

                public a t9() {
                    g9();
                    ((f) this.f86865b).ca();
                    return this;
                }

                public a u9(String value) {
                    g9();
                    ((f) this.f86865b).ta(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
                public boolean v4() {
                    return ((f) this.f86865b).v4();
                }

                public a v9(com.google.crypto.tink.shaded.protobuf.u value) {
                    g9();
                    ((f) this.f86865b).ua(value);
                    return this;
                }

                public a w9(d value) {
                    g9();
                    ((f) this.f86865b).va(value);
                    return this;
                }

                public a x9(d value) {
                    g9();
                    ((f) this.f86865b).wa(value);
                    return this;
                }

                public a y9(d value) {
                    g9();
                    ((f) this.f86865b).xa(value);
                    return this;
                }

                private a() {
                    super(f.DEFAULT_INSTANCE);
                }
            }

            static {
                f fVar = new f();
                DEFAULT_INSTANCE = fVar;
                k1.M9(f.class, fVar);
            }

            private f() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Z9() {
                this.bitField0_ &= -5;
                this.deprecationWarning_ = DEFAULT_INSTANCE.deprecationWarning_;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void aa() {
                this.bitField0_ &= -3;
                this.editionDeprecated_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ba() {
                this.bitField0_ &= -2;
                this.editionIntroduced_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ca() {
                this.bitField0_ &= -9;
                this.editionRemoved_ = 0;
            }

            public static f da() {
                return DEFAULT_INSTANCE;
            }

            public static a ea() {
                return DEFAULT_INSTANCE.K8();
            }

            public static a fa(f prototype) {
                return DEFAULT_INSTANCE.L8(prototype);
            }

            public static f ga(InputStream input) throws IOException {
                return (f) k1.u9(DEFAULT_INSTANCE, input);
            }

            public static f ha(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (f) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static f ia(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                return (f) k1.w9(DEFAULT_INSTANCE, data);
            }

            public static f ja(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (f) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f ka(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return (f) k1.y9(DEFAULT_INSTANCE, input);
            }

            public static f la(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (f) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static f ma(InputStream input) throws IOException {
                return (f) k1.A9(DEFAULT_INSTANCE, input);
            }

            public static f na(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (f) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static f oa(ByteBuffer data) throws InvalidProtocolBufferException {
                return (f) k1.C9(DEFAULT_INSTANCE, data);
            }

            public static f pa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (f) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f qa(byte[] data) throws InvalidProtocolBufferException {
                return (f) k1.E9(DEFAULT_INSTANCE, data);
            }

            public static f ra(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (f) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f3<f> sa() {
                return DEFAULT_INSTANCE.p2();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ta(String value) {
                value.getClass();
                this.bitField0_ |= 4;
                this.deprecationWarning_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void ua(com.google.crypto.tink.shaded.protobuf.u value) {
                value.getClass();
                this.deprecationWarning_ = value.z0(r1.f86999b);
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void va(d value) {
                this.editionDeprecated_ = value.getNumber();
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void wa(d value) {
                this.editionIntroduced_ = value.getNumber();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void xa(d value) {
                this.editionRemoved_ = value.getNumber();
                this.bitField0_ |= 8;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
            public d C2() {
                d dVarA = d.a(this.editionDeprecated_);
                return dVarA == null ? d.EDITION_UNKNOWN : dVarA;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
            public d M6() {
                d dVarA = d.a(this.editionRemoved_);
                return dVarA == null ? d.EDITION_UNKNOWN : dVarA;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1
            protected final Object O8(k1.i method, Object arg0, Object arg1) {
                f3 cVar;
                a aVar = null;
                switch (a.f86785a[method.ordinal()]) {
                    case 1:
                        return new f();
                    case 2:
                        return new a(aVar);
                    case 3:
                        r1.e eVar = d.b.f86788a;
                        return new l3(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004᠌\u0003", new Object[]{"bitField0_", "editionIntroduced_", eVar, "editionDeprecated_", eVar, "deprecationWarning_", "editionRemoved_", eVar});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        f3<f> f3Var = PARSER;
                        if (f3Var != null) {
                            return f3Var;
                        }
                        synchronized (f.class) {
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

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
            public String T7() {
                return this.deprecationWarning_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
            public d Y2() {
                d dVarA = d.a(this.editionIntroduced_);
                return dVarA == null ? d.EDITION_UNKNOWN : dVarA;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
            public boolean h3() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
            public boolean i7() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
            public boolean k5() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
            public com.google.crypto.tink.shaded.protobuf.u n8() {
                return com.google.crypto.tink.shaded.protobuf.u.z(this.deprecationWarning_);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u.g
            public boolean v4() {
                return (this.bitField0_ & 2) != 0;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public interface g extends p2 {
            d C2();

            d M6();

            String T7();

            d Y2();

            boolean h3();

            boolean i7();

            boolean k5();

            com.google.crypto.tink.shaded.protobuf.u n8();

            boolean v4();
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum h implements r1.c {
            JS_NORMAL(0),
            JS_STRING(1),
            JS_NUMBER(2);

            public static final int JS_NORMAL_VALUE = 0;
            public static final int JS_NUMBER_VALUE = 2;
            public static final int JS_STRING_VALUE = 1;
            private static final r1.d<h> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<h> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public h a(int number) {
                    return h.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86800a = new b();

                private b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return h.a(number) != null;
                }
            }

            h(int value) {
                this.value = value;
            }

            public static h a(int value) {
                if (value == 0) {
                    return JS_NORMAL;
                }
                if (value == 1) {
                    return JS_STRING;
                }
                if (value != 2) {
                    return null;
                }
                return JS_NUMBER;
            }

            public static r1.d<h> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86800a;
            }

            @Deprecated
            public static h d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum i implements r1.c {
            RETENTION_UNKNOWN(0),
            RETENTION_RUNTIME(1),
            RETENTION_SOURCE(2);

            public static final int RETENTION_RUNTIME_VALUE = 1;
            public static final int RETENTION_SOURCE_VALUE = 2;
            public static final int RETENTION_UNKNOWN_VALUE = 0;
            private static final r1.d<i> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<i> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public i a(int number) {
                    return i.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86801a = new b();

                private b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return i.a(number) != null;
                }
            }

            i(int value) {
                this.value = value;
            }

            public static i a(int value) {
                if (value == 0) {
                    return RETENTION_UNKNOWN;
                }
                if (value == 1) {
                    return RETENTION_RUNTIME;
                }
                if (value != 2) {
                    return null;
                }
                return RETENTION_SOURCE;
            }

            public static r1.d<i> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86801a;
            }

            @Deprecated
            public static i d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public enum j implements r1.c {
            TARGET_TYPE_UNKNOWN(0),
            TARGET_TYPE_FILE(1),
            TARGET_TYPE_EXTENSION_RANGE(2),
            TARGET_TYPE_MESSAGE(3),
            TARGET_TYPE_FIELD(4),
            TARGET_TYPE_ONEOF(5),
            TARGET_TYPE_ENUM(6),
            TARGET_TYPE_ENUM_ENTRY(7),
            TARGET_TYPE_SERVICE(8),
            TARGET_TYPE_METHOD(9);

            public static final int TARGET_TYPE_ENUM_ENTRY_VALUE = 7;
            public static final int TARGET_TYPE_ENUM_VALUE = 6;
            public static final int TARGET_TYPE_EXTENSION_RANGE_VALUE = 2;
            public static final int TARGET_TYPE_FIELD_VALUE = 4;
            public static final int TARGET_TYPE_FILE_VALUE = 1;
            public static final int TARGET_TYPE_MESSAGE_VALUE = 3;
            public static final int TARGET_TYPE_METHOD_VALUE = 9;
            public static final int TARGET_TYPE_ONEOF_VALUE = 5;
            public static final int TARGET_TYPE_SERVICE_VALUE = 8;
            public static final int TARGET_TYPE_UNKNOWN_VALUE = 0;
            private static final r1.d<j> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: DescriptorProtos.java */
            class a implements r1.d<j> {
                a() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.d
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public j a(int number) {
                    return j.a(number);
                }
            }

            /* JADX INFO: compiled from: DescriptorProtos.java */
            private static final class b implements r1.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final r1.e f86802a = new b();

                private b() {
                }

                @Override // com.google.crypto.tink.shaded.protobuf.r1.e
                public boolean a(int number) {
                    return j.a(number) != null;
                }
            }

            j(int value) {
                this.value = value;
            }

            public static j a(int value) {
                switch (value) {
                    case 0:
                        return TARGET_TYPE_UNKNOWN;
                    case 1:
                        return TARGET_TYPE_FILE;
                    case 2:
                        return TARGET_TYPE_EXTENSION_RANGE;
                    case 3:
                        return TARGET_TYPE_MESSAGE;
                    case 4:
                        return TARGET_TYPE_FIELD;
                    case 5:
                        return TARGET_TYPE_ONEOF;
                    case 6:
                        return TARGET_TYPE_ENUM;
                    case 7:
                        return TARGET_TYPE_ENUM_ENTRY;
                    case 8:
                        return TARGET_TYPE_SERVICE;
                    case 9:
                        return TARGET_TYPE_METHOD;
                    default:
                        return null;
                }
            }

            public static r1.d<j> b() {
                return internalValueMap;
            }

            public static r1.e c() {
                return b.f86802a;
            }

            @Deprecated
            public static j d(int value) {
                return a(value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.r1.c
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            u uVar = new u();
            DEFAULT_INSTANCE = uVar;
            k1.M9(u.class, uVar);
        }

        private u() {
        }

        public static u Ab(InputStream input) throws IOException {
            return (u) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static u Bb(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (u) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u Cb(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (u) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static u Db(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (u) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u Eb(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (u) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static u Fb(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (u) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u Gb(InputStream input) throws IOException {
            return (u) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static u Hb(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (u) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u Ib(ByteBuffer data) throws InvalidProtocolBufferException {
            return (u) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static u Jb(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (u) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u Kb(byte[] data) throws InvalidProtocolBufferException {
            return (u) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static u Lb(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (u) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<u> Mb() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Nb(int index) {
            ob();
            this.editionDefaults_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ob(int index) {
            qb();
            this.uninterpretedOption_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Pb(c value) {
            this.ctype_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Qb(boolean value) {
            this.bitField0_ |= 128;
            this.debugRedact_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Rb(boolean value) {
            this.bitField0_ |= 32;
            this.deprecated_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Sa(Iterable<? extends d> values) {
            ob();
            a.AbstractC0915a.L8(values, this.editionDefaults_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Sb(int index, d value) {
            value.getClass();
            ob();
            this.editionDefaults_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ta(Iterable<? extends j> values) {
            pb();
            Iterator<? extends j> it = values.iterator();
            while (it.hasNext()) {
                this.targets_.d0(it.next().getNumber());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Tb(f value) {
            value.getClass();
            this.featureSupport_ = value;
            this.bitField0_ |= 1024;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ua(Iterable<? extends u0> values) {
            qb();
            a.AbstractC0915a.L8(values, this.uninterpretedOption_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ub(o value) {
            value.getClass();
            this.features_ = value;
            this.bitField0_ |= 512;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Va(int index, d value) {
            value.getClass();
            ob();
            this.editionDefaults_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Vb(h value) {
            this.jstype_ = value.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Wa(d value) {
            value.getClass();
            ob();
            this.editionDefaults_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Wb(boolean value) {
            this.bitField0_ |= 8;
            this.lazy_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Xa(j value) {
            value.getClass();
            pb();
            this.targets_.d0(value.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Xb(boolean value) {
            this.bitField0_ |= 2;
            this.packed_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ya(int index, u0 value) {
            value.getClass();
            qb();
            this.uninterpretedOption_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Yb(i value) {
            this.retention_ = value.getNumber();
            this.bitField0_ |= 256;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Za(u0 value) {
            value.getClass();
            qb();
            this.uninterpretedOption_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Zb(int index, j value) {
            value.getClass();
            pb();
            this.targets_.p(index, value.getNumber());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ab() {
            this.bitField0_ &= -2;
            this.ctype_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ac(int index, u0 value) {
            value.getClass();
            qb();
            this.uninterpretedOption_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bb() {
            this.bitField0_ &= -129;
            this.debugRedact_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bc(boolean value) {
            this.bitField0_ |= 16;
            this.unverifiedLazy_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cb() {
            this.bitField0_ &= -33;
            this.deprecated_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cc(boolean value) {
            this.bitField0_ |= 64;
            this.weak_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void db() {
            this.editionDefaults_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void eb() {
            this.featureSupport_ = null;
            this.bitField0_ &= -1025;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fb() {
            this.features_ = null;
            this.bitField0_ &= -513;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb() {
            this.bitField0_ &= -5;
            this.jstype_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hb() {
            this.bitField0_ &= -9;
            this.lazy_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ib() {
            this.bitField0_ &= -3;
            this.packed_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void jb() {
            this.bitField0_ &= -257;
            this.retention_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void kb() {
            this.targets_ = q1.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lb() {
            this.uninterpretedOption_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mb() {
            this.bitField0_ &= -17;
            this.unverifiedLazy_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void nb() {
            this.bitField0_ &= -65;
            this.weak_ = false;
        }

        private void ob() {
            r1.l<d> lVar = this.editionDefaults_;
            if (lVar.b0()) {
                return;
            }
            this.editionDefaults_ = k1.o9(lVar);
        }

        private void pb() {
            r1.g gVar = this.targets_;
            if (gVar.b0()) {
                return;
            }
            this.targets_ = k1.m9(gVar);
        }

        private void qb() {
            r1.l<u0> lVar = this.uninterpretedOption_;
            if (lVar.b0()) {
                return;
            }
            this.uninterpretedOption_ = k1.o9(lVar);
        }

        public static u rb() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wb(f value) {
            value.getClass();
            f fVar = this.featureSupport_;
            if (fVar == null || fVar == f.da()) {
                this.featureSupport_ = value;
            } else {
                f.a aVarFa = f.fa(this.featureSupport_);
                aVarFa.l9(value);
                this.featureSupport_ = aVarFa.J1();
            }
            this.bitField0_ |= 1024;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xb(o value) {
            value.getClass();
            o oVar = this.features_;
            if (oVar == null || oVar == o.wa()) {
                this.features_ = value;
            } else {
                o.a aVarYa = o.ya(this.features_);
                aVarYa.l9(value);
                this.features_ = aVarYa.J1();
            }
            this.bitField0_ |= 512;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static b yb() {
            return (b) DEFAULT_INSTANCE.K8();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static b zb(u prototype) {
            return (b) DEFAULT_INSTANCE.L8(prototype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public int E3() {
            return this.editionDefaults_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean F8() {
            return this.unverifiedLazy_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public List<d> G8() {
            return this.editionDefaults_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public c J3() {
            c cVarA = c.a(this.ctype_);
            return cVarA == null ? c.STRING : cVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean L1() {
            return this.debugRedact_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public f N0() {
            f fVar = this.featureSupport_;
            return fVar == null ? f.da() : fVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new u();
                case 2:
                    return new b(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u000e\u0000\u0001\u0001ϧ\u000e\u0000\u0003\u0002\u0001᠌\u0000\u0002ဇ\u0001\u0003ဇ\u0005\u0005ဇ\u0003\u0006᠌\u0002\nဇ\u0006\u000fဇ\u0004\u0010ဇ\u0007\u0011᠌\b\u0013ࠞ\u0014\u001b\u0015ᐉ\t\u0016ဉ\nϧЛ", new Object[]{"bitField0_", "ctype_", c.b.f86799a, "packed_", "deprecated_", "lazy_", "jstype_", h.b.f86800a, "weak_", "unverifiedLazy_", "debugRedact_", "retention_", i.b.f86801a, "targets_", j.b.f86802a, "editionDefaults_", d.class, "features_", "featureSupport_", "uninterpretedOption_", u0.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<u> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (u.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public i Q6() {
            i iVarA = i.a(this.retention_);
            return iVarA == null ? i.RETENTION_UNKNOWN : iVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean S6() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean T1() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean Y4() {
            return this.lazy_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean Y6() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean e3() {
            return this.weak_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean j() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public o k() {
            o oVar = this.features_;
            return oVar == null ? o.wa() : oVar;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean k0() {
            return this.packed_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean k6() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public List<u0> l() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean m1() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public d m5(int index) {
            return this.editionDefaults_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public u0 n(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public h n6() {
            h hVarA = h.a(this.jstype_);
            return hVarA == null ? h.JS_NORMAL : hVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public int o() {
            return this.uninterpretedOption_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean o4() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public j p4(int index) {
            j jVarA = j.a(this.targets_.getInt(index));
            return jVarA == null ? j.TARGET_TYPE_UNKNOWN : jVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public List<j> r8() {
            return new r1.h(this.targets_, targets_converter_);
        }

        public e sb(int index) {
            return this.editionDefaults_.get(index);
        }

        public List<? extends e> tb() {
            return this.editionDefaults_;
        }

        public v0 ub(int index) {
            return this.uninterpretedOption_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean v() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean v2() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean v8() {
            return (this.bitField0_ & 8) != 0;
        }

        public List<? extends v0> vb() {
            return this.uninterpretedOption_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean w() {
            return this.deprecated_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public int x2() {
            return this.targets_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v
        public boolean z2() {
            return (this.bitField0_ & 16) != 0;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class u0 extends k1<u0, a> implements v0 {
        public static final int AGGREGATE_VALUE_FIELD_NUMBER = 8;
        private static final u0 DEFAULT_INSTANCE;
        public static final int DOUBLE_VALUE_FIELD_NUMBER = 6;
        public static final int IDENTIFIER_VALUE_FIELD_NUMBER = 3;
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int NEGATIVE_INT_VALUE_FIELD_NUMBER = 5;
        private static volatile f3<u0> PARSER = null;
        public static final int POSITIVE_INT_VALUE_FIELD_NUMBER = 4;
        public static final int STRING_VALUE_FIELD_NUMBER = 7;
        private int bitField0_;
        private double doubleValue_;
        private long negativeIntValue_;
        private long positiveIntValue_;
        private byte memoizedIsInitialized = 2;
        private r1.l<b> name_ = j3.e();
        private String identifierValue_ = "";
        private com.google.crypto.tink.shaded.protobuf.u stringValue_ = com.google.crypto.tink.shaded.protobuf.u.f87125f;
        private String aggregateValue_ = "";

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<u0, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public boolean A5() {
                return ((u0) this.f86865b).A5();
            }

            public a A9() {
                g9();
                ((u0) this.f86865b).sa();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public boolean B6() {
                return ((u0) this.f86865b).B6();
            }

            public a B9() {
                g9();
                ((u0) this.f86865b).ta();
                return this;
            }

            public a C9(int index) {
                g9();
                ((u0) this.f86865b).Na(index);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public String D6() {
                return ((u0) this.f86865b).D6();
            }

            public a D9(String value) {
                g9();
                ((u0) this.f86865b).Oa(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public b E4(int index) {
                return ((u0) this.f86865b).E4(index);
            }

            public a E9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((u0) this.f86865b).Pa(value);
                return this;
            }

            public a F9(double value) {
                g9();
                ((u0) this.f86865b).Qa(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public List<b> G2() {
                return Collections.unmodifiableList(((u0) this.f86865b).G2());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public long G3() {
                return ((u0) this.f86865b).G3();
            }

            public a G9(String value) {
                g9();
                ((u0) this.f86865b).Ra(value);
                return this;
            }

            public a H9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((u0) this.f86865b).Sa(value);
                return this;
            }

            public a I9(int index, b.a builderForValue) {
                g9();
                ((u0) this.f86865b).Ta(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public com.google.crypto.tink.shaded.protobuf.u J7() {
                return ((u0) this.f86865b).J7();
            }

            public a J9(int index, b value) {
                g9();
                ((u0) this.f86865b).Ta(index, value);
                return this;
            }

            public a K9(long value) {
                g9();
                ((u0) this.f86865b).Ua(value);
                return this;
            }

            public a L9(long value) {
                g9();
                ((u0) this.f86865b).Va(value);
                return this;
            }

            public a M9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((u0) this.f86865b).Wa(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public int P5() {
                return ((u0) this.f86865b).P5();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public com.google.crypto.tink.shaded.protobuf.u Z5() {
                return ((u0) this.f86865b).Z5();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public boolean b3() {
                return ((u0) this.f86865b).b3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public long m4() {
                return ((u0) this.f86865b).m4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public boolean p7() {
                return ((u0) this.f86865b).p7();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public double q0() {
                return ((u0) this.f86865b).q0();
            }

            public a q9(Iterable<? extends b> values) {
                g9();
                ((u0) this.f86865b).ka(values);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public String r3() {
                return ((u0) this.f86865b).r3();
            }

            public a r9(int index, b.a builderForValue) {
                g9();
                ((u0) this.f86865b).la(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public com.google.crypto.tink.shaded.protobuf.u s0() {
                return ((u0) this.f86865b).s0();
            }

            public a s9(int index, b value) {
                g9();
                ((u0) this.f86865b).la(index, value);
                return this;
            }

            public a t9(b.a builderForValue) {
                g9();
                ((u0) this.f86865b).ma(builderForValue.build());
                return this;
            }

            public a u9(b value) {
                g9();
                ((u0) this.f86865b).ma(value);
                return this;
            }

            public a v9() {
                g9();
                ((u0) this.f86865b).na();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public boolean w8() {
                return ((u0) this.f86865b).w8();
            }

            public a w9() {
                g9();
                ((u0) this.f86865b).oa();
                return this;
            }

            public a x9() {
                g9();
                ((u0) this.f86865b).pa();
                return this;
            }

            public a y9() {
                g9();
                ((u0) this.f86865b).qa();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
            public boolean z0() {
                return ((u0) this.f86865b).z0();
            }

            public a z9() {
                g9();
                ((u0) this.f86865b).ra();
                return this;
            }

            private a() {
                super(u0.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class b extends k1<b, a> implements c {
            private static final b DEFAULT_INSTANCE;
            public static final int IS_EXTENSION_FIELD_NUMBER = 2;
            public static final int NAME_PART_FIELD_NUMBER = 1;
            private static volatile f3<b> PARSER;
            private int bitField0_;
            private boolean isExtension_;
            private byte memoizedIsInitialized = 2;
            private String namePart_ = "";

            /* JADX INFO: compiled from: DescriptorProtos.java */
            public static final class a extends k1.b<b, a> implements c {
                /* synthetic */ a(a aVar) {
                    this();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u0.c
                public String Y5() {
                    return ((b) this.f86865b).Y5();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u0.c
                public boolean Z6() {
                    return ((b) this.f86865b).Z6();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u0.c
                public boolean o8() {
                    return ((b) this.f86865b).o8();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u0.c
                public com.google.crypto.tink.shaded.protobuf.u p3() {
                    return ((b) this.f86865b).p3();
                }

                public a q9() {
                    g9();
                    ((b) this.f86865b).V9();
                    return this;
                }

                public a r9() {
                    g9();
                    ((b) this.f86865b).W9();
                    return this;
                }

                public a s9(boolean value) {
                    g9();
                    ((b) this.f86865b).na(value);
                    return this;
                }

                public a t9(String value) {
                    g9();
                    ((b) this.f86865b).oa(value);
                    return this;
                }

                public a u9(com.google.crypto.tink.shaded.protobuf.u value) {
                    g9();
                    ((b) this.f86865b).pa(value);
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.d0.u0.c
                public boolean z6() {
                    return ((b) this.f86865b).z6();
                }

                private a() {
                    super(b.DEFAULT_INSTANCE);
                }
            }

            static {
                b bVar = new b();
                DEFAULT_INSTANCE = bVar;
                k1.M9(b.class, bVar);
            }

            private b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void V9() {
                this.bitField0_ &= -3;
                this.isExtension_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void W9() {
                this.bitField0_ &= -2;
                this.namePart_ = DEFAULT_INSTANCE.namePart_;
            }

            public static b X9() {
                return DEFAULT_INSTANCE;
            }

            public static a Y9() {
                return DEFAULT_INSTANCE.K8();
            }

            public static a Z9(b prototype) {
                return DEFAULT_INSTANCE.L8(prototype);
            }

            public static b aa(InputStream input) throws IOException {
                return (b) k1.u9(DEFAULT_INSTANCE, input);
            }

            public static b ba(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b ca(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
                return (b) k1.w9(DEFAULT_INSTANCE, data);
            }

            public static b da(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static b ea(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
                return (b) k1.y9(DEFAULT_INSTANCE, input);
            }

            public static b fa(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b ga(InputStream input) throws IOException {
                return (b) k1.A9(DEFAULT_INSTANCE, input);
            }

            public static b ha(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
                return (b) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
            }

            public static b ia(ByteBuffer data) throws InvalidProtocolBufferException {
                return (b) k1.C9(DEFAULT_INSTANCE, data);
            }

            public static b ja(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static b ka(byte[] data) throws InvalidProtocolBufferException {
                return (b) k1.E9(DEFAULT_INSTANCE, data);
            }

            public static b la(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
                return (b) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
            }

            public static f3<b> ma() {
                return DEFAULT_INSTANCE.p2();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void na(boolean value) {
                this.bitField0_ |= 2;
                this.isExtension_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void oa(String value) {
                value.getClass();
                this.bitField0_ |= 1;
                this.namePart_ = value;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void pa(com.google.crypto.tink.shaded.protobuf.u value) {
                value.getClass();
                this.namePart_ = value.z0(r1.f86999b);
                this.bitField0_ |= 1;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.k1
            protected final Object O8(k1.i method, Object arg0, Object arg1) {
                f3 cVar;
                a aVar = null;
                switch (a.f86785a[method.ordinal()]) {
                    case 1:
                        return new b();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return new l3(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔇ\u0001", new Object[]{"bitField0_", "namePart_", "isExtension_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        f3<b> f3Var = PARSER;
                        if (f3Var != null) {
                            return f3Var;
                        }
                        synchronized (b.class) {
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u0.c
            public String Y5() {
                return this.namePart_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u0.c
            public boolean Z6() {
                return this.isExtension_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u0.c
            public boolean o8() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u0.c
            public com.google.crypto.tink.shaded.protobuf.u p3() {
                return com.google.crypto.tink.shaded.protobuf.u.z(this.namePart_);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.u0.c
            public boolean z6() {
                return (this.bitField0_ & 1) != 0;
            }
        }

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public interface c extends p2 {
            String Y5();

            boolean Z6();

            boolean o8();

            com.google.crypto.tink.shaded.protobuf.u p3();

            boolean z6();
        }

        static {
            u0 u0Var = new u0();
            DEFAULT_INSTANCE = u0Var;
            k1.M9(u0.class, u0Var);
        }

        private u0() {
        }

        public static u0 Aa(InputStream input) throws IOException {
            return (u0) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static u0 Ba(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (u0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u0 Ca(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (u0) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static u0 Da(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (u0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u0 Ea(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (u0) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static u0 Fa(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (u0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u0 Ga(InputStream input) throws IOException {
            return (u0) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static u0 Ha(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (u0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static u0 Ia(ByteBuffer data) throws InvalidProtocolBufferException {
            return (u0) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static u0 Ja(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (u0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static u0 Ka(byte[] data) throws InvalidProtocolBufferException {
            return (u0) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static u0 La(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (u0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<u0> Ma() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Na(int index) {
            ua();
            this.name_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Oa(String value) {
            value.getClass();
            this.bitField0_ |= 32;
            this.aggregateValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Pa(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.aggregateValue_ = value.z0(r1.f86999b);
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Qa(double value) {
            this.bitField0_ |= 8;
            this.doubleValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ra(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.identifierValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Sa(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.identifierValue_ = value.z0(r1.f86999b);
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ta(int index, b value) {
            value.getClass();
            ua();
            this.name_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ua(long value) {
            this.bitField0_ |= 4;
            this.negativeIntValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Va(long value) {
            this.bitField0_ |= 2;
            this.positiveIntValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Wa(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.bitField0_ |= 16;
            this.stringValue_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ka(Iterable<? extends b> values) {
            ua();
            a.AbstractC0915a.L8(values, this.name_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void la(int index, b value) {
            value.getClass();
            ua();
            this.name_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ma(b value) {
            value.getClass();
            ua();
            this.name_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void na() {
            this.bitField0_ &= -33;
            this.aggregateValue_ = DEFAULT_INSTANCE.aggregateValue_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void oa() {
            this.bitField0_ &= -9;
            this.doubleValue_ = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pa() {
            this.bitField0_ &= -2;
            this.identifierValue_ = DEFAULT_INSTANCE.identifierValue_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qa() {
            this.name_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ra() {
            this.bitField0_ &= -5;
            this.negativeIntValue_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sa() {
            this.bitField0_ &= -3;
            this.positiveIntValue_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta() {
            this.bitField0_ &= -17;
            this.stringValue_ = DEFAULT_INSTANCE.stringValue_;
        }

        private void ua() {
            r1.l<b> lVar = this.name_;
            if (lVar.b0()) {
                return;
            }
            this.name_ = k1.o9(lVar);
        }

        public static u0 va() {
            return DEFAULT_INSTANCE;
        }

        public static a ya() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a za(u0 prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public boolean A5() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public boolean B6() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public String D6() {
            return this.aggregateValue_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public b E4(int index) {
            return this.name_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public List<b> G2() {
            return this.name_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public long G3() {
            return this.negativeIntValue_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public com.google.crypto.tink.shaded.protobuf.u J7() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.identifierValue_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new u0();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0002\b\u0007\u0000\u0001\u0001\u0002Л\u0003ဈ\u0000\u0004ဃ\u0001\u0005ဂ\u0002\u0006က\u0003\u0007ည\u0004\bဈ\u0005", new Object[]{"bitField0_", "name_", b.class, "identifierValue_", "positiveIntValue_", "negativeIntValue_", "doubleValue_", "stringValue_", "aggregateValue_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<u0> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (u0.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public int P5() {
            return this.name_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public com.google.crypto.tink.shaded.protobuf.u Z5() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.aggregateValue_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public boolean b3() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public long m4() {
            return this.positiveIntValue_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public boolean p7() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public double q0() {
            return this.doubleValue_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public String r3() {
            return this.identifierValue_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public com.google.crypto.tink.shaded.protobuf.u s0() {
            return this.stringValue_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public boolean w8() {
            return (this.bitField0_ & 32) != 0;
        }

        public c wa(int index) {
            return this.name_.get(index);
        }

        public List<? extends c> xa() {
            return this.name_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.v0
        public boolean z0() {
            return (this.bitField0_ & 16) != 0;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface v extends k1.f<u, u.b> {
        int E3();

        boolean F8();

        List<u.d> G8();

        u.c J3();

        boolean L1();

        u.f N0();

        u.i Q6();

        boolean S6();

        boolean T1();

        boolean Y4();

        boolean Y6();

        boolean e3();

        boolean j();

        o k();

        boolean k0();

        boolean k6();

        List<u0> l();

        boolean m1();

        u.d m5(int index);

        u0 n(int index);

        u.h n6();

        int o();

        boolean o4();

        u.j p4(int index);

        List<u.j> r8();

        boolean v();

        boolean v2();

        boolean v8();

        boolean w();

        int x2();

        boolean z2();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface v0 extends p2 {
        boolean A5();

        boolean B6();

        String D6();

        u0.b E4(int index);

        List<u0.b> G2();

        long G3();

        com.google.crypto.tink.shaded.protobuf.u J7();

        int P5();

        com.google.crypto.tink.shaded.protobuf.u Z5();

        boolean b3();

        long m4();

        boolean p7();

        double q0();

        String r3();

        com.google.crypto.tink.shaded.protobuf.u s0();

        boolean w8();

        boolean z0();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class w extends k1<w, a> implements x {
        private static final w DEFAULT_INSTANCE;
        public static final int DEPENDENCY_FIELD_NUMBER = 3;
        public static final int EDITION_FIELD_NUMBER = 14;
        public static final int ENUM_TYPE_FIELD_NUMBER = 5;
        public static final int EXTENSION_FIELD_NUMBER = 7;
        public static final int MESSAGE_TYPE_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 8;
        public static final int PACKAGE_FIELD_NUMBER = 2;
        private static volatile f3<w> PARSER = null;
        public static final int PUBLIC_DEPENDENCY_FIELD_NUMBER = 10;
        public static final int SERVICE_FIELD_NUMBER = 6;
        public static final int SOURCE_CODE_INFO_FIELD_NUMBER = 9;
        public static final int SYNTAX_FIELD_NUMBER = 12;
        public static final int WEAK_DEPENDENCY_FIELD_NUMBER = 11;
        private int bitField0_;
        private int edition_;
        private a0 options_;
        private s0 sourceCodeInfo_;
        private byte memoizedIsInitialized = 2;
        private String name_ = "";
        private String package_ = "";
        private r1.l<String> dependency_ = j3.e();
        private r1.g publicDependency_ = q1.i();
        private r1.g weakDependency_ = q1.i();
        private r1.l<b> messageType_ = j3.e();
        private r1.l<e> enumType_ = j3.e();
        private r1.l<o0> service_ = j3.e();
        private r1.l<s> extension_ = j3.e();
        private String syntax_ = "";

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<w, a> implements x {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a A9(int index, e value) {
                g9();
                ((w) this.f86865b).bb(index, value);
                return this;
            }

            public a Aa(int index, o0 value) {
                g9();
                ((w) this.f86865b).uc(index, value);
                return this;
            }

            public a B9(e.a builderForValue) {
                g9();
                ((w) this.f86865b).cb(builderForValue.build());
                return this;
            }

            public a Ba(s0.a builderForValue) {
                g9();
                ((w) this.f86865b).vc(builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public d C() {
                return ((w) this.f86865b).C();
            }

            public a C9(e value) {
                g9();
                ((w) this.f86865b).cb(value);
                return this;
            }

            public a Ca(s0 value) {
                g9();
                ((w) this.f86865b).vc(value);
                return this;
            }

            public a D9(int index, s.a builderForValue) {
                g9();
                ((w) this.f86865b).db(index, builderForValue.build());
                return this;
            }

            public a Da(String value) {
                g9();
                ((w) this.f86865b).wc(value);
                return this;
            }

            public a E9(int index, s value) {
                g9();
                ((w) this.f86865b).db(index, value);
                return this;
            }

            public a Ea(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((w) this.f86865b).xc(value);
                return this;
            }

            public a F9(s.a builderForValue) {
                g9();
                ((w) this.f86865b).eb(builderForValue.build());
                return this;
            }

            public a Fa(int index, int value) {
                g9();
                ((w) this.f86865b).yc(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public List<Integer> G7() {
                return Collections.unmodifiableList(((w) this.f86865b).G7());
            }

            public a G9(s value) {
                g9();
                ((w) this.f86865b).eb(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public boolean H2() {
                return ((w) this.f86865b).H2();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public com.google.crypto.tink.shaded.protobuf.u H3(int index) {
                return ((w) this.f86865b).H3(index);
            }

            public a H9(int index, b.a builderForValue) {
                g9();
                ((w) this.f86865b).fb(index, builderForValue.build());
                return this;
            }

            public a I9(int index, b value) {
                g9();
                ((w) this.f86865b).fb(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public int J6() {
                return ((w) this.f86865b).J6();
            }

            public a J9(b.a builderForValue) {
                g9();
                ((w) this.f86865b).gb(builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public int K0() {
                return ((w) this.f86865b).K0();
            }

            public a K9(b value) {
                g9();
                ((w) this.f86865b).gb(value);
                return this;
            }

            public a L9(int value) {
                g9();
                ((w) this.f86865b).hb(value);
                return this;
            }

            public a M9(int index, o0.a builderForValue) {
                g9();
                ((w) this.f86865b).ib(index, builderForValue.build());
                return this;
            }

            public a N9(int index, o0 value) {
                g9();
                ((w) this.f86865b).ib(index, value);
                return this;
            }

            public a O9(o0.a builderForValue) {
                g9();
                ((w) this.f86865b).jb(builderForValue.build());
                return this;
            }

            public a P9(o0 value) {
                g9();
                ((w) this.f86865b).jb(value);
                return this;
            }

            public a Q9(int value) {
                g9();
                ((w) this.f86865b).kb(value);
                return this;
            }

            public a R9() {
                g9();
                ((w) this.f86865b).lb();
                return this;
            }

            public a S9() {
                g9();
                ((w) this.f86865b).mb();
                return this;
            }

            public a T9() {
                g9();
                ((w) this.f86865b).nb();
                return this;
            }

            public a U9() {
                g9();
                ((w) this.f86865b).ob();
                return this;
            }

            public a V9() {
                g9();
                ((w) this.f86865b).pb();
                return this;
            }

            public a W9() {
                g9();
                ((w) this.f86865b).qb();
                return this;
            }

            public a X9() {
                g9();
                ((w) this.f86865b).rb();
                return this;
            }

            public a Y9() {
                g9();
                ((w) this.f86865b).sb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public List<s> Z0() {
                return Collections.unmodifiableList(((w) this.f86865b).Z0());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public s0 Z3() {
                return ((w) this.f86865b).Z3();
            }

            public a Z9() {
                g9();
                ((w) this.f86865b).tb();
                return this;
            }

            public a aa() {
                g9();
                ((w) this.f86865b).ub();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public com.google.crypto.tink.shaded.protobuf.u b() {
                return ((w) this.f86865b).b();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public int b4() {
                return ((w) this.f86865b).b4();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public int b6(int index) {
                return ((w) this.f86865b).b6(index);
            }

            public a ba() {
                g9();
                ((w) this.f86865b).vb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public String c7() {
                return ((w) this.f86865b).c7();
            }

            public a ca() {
                g9();
                ((w) this.f86865b).wb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public int d3() {
                return ((w) this.f86865b).d3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public List<o0> d5() {
                return Collections.unmodifiableList(((w) this.f86865b).d5());
            }

            public a da() {
                g9();
                ((w) this.f86865b).xb();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public s e2(int index) {
                return ((w) this.f86865b).e2(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public List<b> e4() {
                return Collections.unmodifiableList(((w) this.f86865b).e4());
            }

            public a ea(a0 value) {
                g9();
                ((w) this.f86865b).Ob(value);
                return this;
            }

            public a fa(s0 value) {
                g9();
                ((w) this.f86865b).Pb(value);
                return this;
            }

            public a ga(int index) {
                g9();
                ((w) this.f86865b).fc(index);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public String getName() {
                return ((w) this.f86865b).getName();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public a0 getOptions() {
                return ((w) this.f86865b).getOptions();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public com.google.crypto.tink.shaded.protobuf.u h8() {
                return ((w) this.f86865b).h8();
            }

            public a ha(int index) {
                g9();
                ((w) this.f86865b).gc(index);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public String i() {
                return ((w) this.f86865b).i();
            }

            public a ia(int index) {
                g9();
                ((w) this.f86865b).hc(index);
                return this;
            }

            public a ja(int index) {
                g9();
                ((w) this.f86865b).ic(index);
                return this;
            }

            public a ka(int index, String value) {
                g9();
                ((w) this.f86865b).jc(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public int l1() {
                return ((w) this.f86865b).l1();
            }

            public a la(d value) {
                g9();
                ((w) this.f86865b).kc(value);
                return this;
            }

            public a ma(int index, e.a builderForValue) {
                g9();
                ((w) this.f86865b).lc(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public List<String> n7() {
                return Collections.unmodifiableList(((w) this.f86865b).n7());
            }

            public a na(int index, e value) {
                g9();
                ((w) this.f86865b).lc(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public List<Integer> o3() {
                return Collections.unmodifiableList(((w) this.f86865b).o3());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public boolean o5() {
                return ((w) this.f86865b).o5();
            }

            public a oa(int index, s.a builderForValue) {
                g9();
                ((w) this.f86865b).mc(index, builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public boolean p() {
                return ((w) this.f86865b).p();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public boolean p0() {
                return ((w) this.f86865b).p0();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public int p6() {
                return ((w) this.f86865b).p6();
            }

            public a pa(int index, s value) {
                g9();
                ((w) this.f86865b).mc(index, value);
                return this;
            }

            public a q9(Iterable<String> values) {
                g9();
                ((w) this.f86865b).Sa(values);
                return this;
            }

            public a qa(int index, b.a builderForValue) {
                g9();
                ((w) this.f86865b).nc(index, builderForValue.build());
                return this;
            }

            public a r9(Iterable<? extends e> values) {
                g9();
                ((w) this.f86865b).Ta(values);
                return this;
            }

            public a ra(int index, b value) {
                g9();
                ((w) this.f86865b).nc(index, value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public e s1(int index) {
                return ((w) this.f86865b).s1(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public com.google.crypto.tink.shaded.protobuf.u s3() {
                return ((w) this.f86865b).s3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public String s6(int index) {
                return ((w) this.f86865b).s6(index);
            }

            public a s9(Iterable<? extends s> values) {
                g9();
                ((w) this.f86865b).Ua(values);
                return this;
            }

            public a sa(String value) {
                g9();
                ((w) this.f86865b).oc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public boolean t() {
                return ((w) this.f86865b).t();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public boolean t3() {
                return ((w) this.f86865b).t3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public int t6(int index) {
                return ((w) this.f86865b).t6(index);
            }

            public a t9(Iterable<? extends b> values) {
                g9();
                ((w) this.f86865b).Va(values);
                return this;
            }

            public a ta(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((w) this.f86865b).pc(value);
                return this;
            }

            public a u9(Iterable<? extends Integer> values) {
                g9();
                ((w) this.f86865b).Wa(values);
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a ua(a0.a builderForValue) {
                g9();
                ((w) this.f86865b).qc((a0) builderForValue.build());
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public o0 v3(int index) {
                return ((w) this.f86865b).v3(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public b v6(int index) {
                return ((w) this.f86865b).v6(index);
            }

            public a v9(Iterable<? extends o0> values) {
                g9();
                ((w) this.f86865b).Xa(values);
                return this;
            }

            public a va(a0 value) {
                g9();
                ((w) this.f86865b).qc(value);
                return this;
            }

            public a w9(Iterable<? extends Integer> values) {
                g9();
                ((w) this.f86865b).Ya(values);
                return this;
            }

            public a wa(String value) {
                g9();
                ((w) this.f86865b).rc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public int x8() {
                return ((w) this.f86865b).x8();
            }

            public a x9(String value) {
                g9();
                ((w) this.f86865b).Za(value);
                return this;
            }

            public a xa(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((w) this.f86865b).sc(value);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.x
            public List<e> y0() {
                return Collections.unmodifiableList(((w) this.f86865b).y0());
            }

            public a y9(com.google.crypto.tink.shaded.protobuf.u value) {
                g9();
                ((w) this.f86865b).ab(value);
                return this;
            }

            public a ya(int index, int value) {
                g9();
                ((w) this.f86865b).tc(index, value);
                return this;
            }

            public a z9(int index, e.a builderForValue) {
                g9();
                ((w) this.f86865b).bb(index, builderForValue.build());
                return this;
            }

            public a za(int index, o0.a builderForValue) {
                g9();
                ((w) this.f86865b).uc(index, builderForValue.build());
                return this;
            }

            private a() {
                super(w.DEFAULT_INSTANCE);
            }
        }

        static {
            w wVar = new w();
            DEFAULT_INSTANCE = wVar;
            k1.M9(w.class, wVar);
        }

        private w() {
        }

        private void Ab() {
            r1.l<s> lVar = this.extension_;
            if (lVar.b0()) {
                return;
            }
            this.extension_ = k1.o9(lVar);
        }

        private void Bb() {
            r1.l<b> lVar = this.messageType_;
            if (lVar.b0()) {
                return;
            }
            this.messageType_ = k1.o9(lVar);
        }

        private void Cb() {
            r1.g gVar = this.publicDependency_;
            if (gVar.b0()) {
                return;
            }
            this.publicDependency_ = k1.m9(gVar);
        }

        private void Db() {
            r1.l<o0> lVar = this.service_;
            if (lVar.b0()) {
                return;
            }
            this.service_ = k1.o9(lVar);
        }

        private void Eb() {
            r1.g gVar = this.weakDependency_;
            if (gVar.b0()) {
                return;
            }
            this.weakDependency_ = k1.m9(gVar);
        }

        public static w Fb() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ob(a0 value) {
            value.getClass();
            a0 a0Var = this.options_;
            if (a0Var == null || a0Var == a0.Ib()) {
                this.options_ = value;
            } else {
                a0.a aVarNb = a0.Nb(this.options_);
                aVarNb.l9(value);
                this.options_ = aVarNb.J1();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Pb(s0 value) {
            value.getClass();
            s0 s0Var = this.sourceCodeInfo_;
            if (s0Var == null || s0Var == s0.ba()) {
                this.sourceCodeInfo_ = value;
            } else {
                s0.a aVarFa = s0.fa(this.sourceCodeInfo_);
                aVarFa.l9(value);
                this.sourceCodeInfo_ = aVarFa.J1();
            }
            this.bitField0_ |= 8;
        }

        public static a Qb() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a Rb(w prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Sa(Iterable<String> values) {
            yb();
            a.AbstractC0915a.L8(values, this.dependency_);
        }

        public static w Sb(InputStream input) throws IOException {
            return (w) k1.u9(DEFAULT_INSTANCE, input);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ta(Iterable<? extends e> values) {
            zb();
            a.AbstractC0915a.L8(values, this.enumType_);
        }

        public static w Tb(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (w) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ua(Iterable<? extends s> values) {
            Ab();
            a.AbstractC0915a.L8(values, this.extension_);
        }

        public static w Ub(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (w) k1.w9(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Va(Iterable<? extends b> values) {
            Bb();
            a.AbstractC0915a.L8(values, this.messageType_);
        }

        public static w Vb(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (w) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Wa(Iterable<? extends Integer> values) {
            Cb();
            a.AbstractC0915a.L8(values, this.publicDependency_);
        }

        public static w Wb(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (w) k1.y9(DEFAULT_INSTANCE, input);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Xa(Iterable<? extends o0> values) {
            Db();
            a.AbstractC0915a.L8(values, this.service_);
        }

        public static w Xb(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (w) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ya(Iterable<? extends Integer> values) {
            Eb();
            a.AbstractC0915a.L8(values, this.weakDependency_);
        }

        public static w Yb(InputStream input) throws IOException {
            return (w) k1.A9(DEFAULT_INSTANCE, input);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Za(String value) {
            value.getClass();
            yb();
            this.dependency_.add(value);
        }

        public static w Zb(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (w) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ab(com.google.crypto.tink.shaded.protobuf.u value) {
            yb();
            r1.l<String> lVar = this.dependency_;
            value.getClass();
            lVar.add(value.z0(r1.f86999b));
        }

        public static w ac(ByteBuffer data) throws InvalidProtocolBufferException {
            return (w) k1.C9(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bb(int index, e value) {
            value.getClass();
            zb();
            this.enumType_.add(index, value);
        }

        public static w bc(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (w) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cb(e value) {
            value.getClass();
            zb();
            this.enumType_.add(value);
        }

        public static w cc(byte[] data) throws InvalidProtocolBufferException {
            return (w) k1.E9(DEFAULT_INSTANCE, data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void db(int index, s value) {
            value.getClass();
            Ab();
            this.extension_.add(index, value);
        }

        public static w dc(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (w) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void eb(s value) {
            value.getClass();
            Ab();
            this.extension_.add(value);
        }

        public static f3<w> ec() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fb(int index, b value) {
            value.getClass();
            Bb();
            this.messageType_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fc(int index) {
            zb();
            this.enumType_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb(b value) {
            value.getClass();
            Bb();
            this.messageType_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gc(int index) {
            Ab();
            this.extension_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hb(int value) {
            Cb();
            this.publicDependency_.d0(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hc(int index) {
            Bb();
            this.messageType_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ib(int index, o0 value) {
            value.getClass();
            Db();
            this.service_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ic(int index) {
            Db();
            this.service_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void jb(o0 value) {
            value.getClass();
            Db();
            this.service_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void jc(int index, String value) {
            value.getClass();
            yb();
            this.dependency_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void kb(int value) {
            Eb();
            this.weakDependency_.d0(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void kc(d value) {
            this.edition_ = value.getNumber();
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lb() {
            this.dependency_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lc(int index, e value) {
            value.getClass();
            zb();
            this.enumType_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mb() {
            this.bitField0_ &= -33;
            this.edition_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mc(int index, s value) {
            value.getClass();
            Ab();
            this.extension_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void nb() {
            this.enumType_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void nc(int index, b value) {
            value.getClass();
            Bb();
            this.messageType_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ob() {
            this.extension_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void oc(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pb() {
            this.messageType_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.name_ = value.z0(r1.f86999b);
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qb() {
            this.bitField0_ &= -2;
            this.name_ = DEFAULT_INSTANCE.name_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void qc(a0 value) {
            value.getClass();
            this.options_ = value;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void rb() {
            this.options_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void rc(String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.package_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sb() {
            this.bitField0_ &= -3;
            this.package_ = DEFAULT_INSTANCE.package_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.package_ = value.z0(r1.f86999b);
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tb() {
            this.publicDependency_ = q1.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tc(int index, int value) {
            Cb();
            this.publicDependency_.p(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ub() {
            this.service_ = j3.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void uc(int index, o0 value) {
            value.getClass();
            Db();
            this.service_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void vb() {
            this.sourceCodeInfo_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void vc(s0 value) {
            value.getClass();
            this.sourceCodeInfo_ = value;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wb() {
            this.bitField0_ &= -17;
            this.syntax_ = DEFAULT_INSTANCE.syntax_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wc(String value) {
            value.getClass();
            this.bitField0_ |= 16;
            this.syntax_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xb() {
            this.weakDependency_ = q1.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void xc(com.google.crypto.tink.shaded.protobuf.u value) {
            value.getClass();
            this.syntax_ = value.z0(r1.f86999b);
            this.bitField0_ |= 16;
        }

        private void yb() {
            r1.l<String> lVar = this.dependency_;
            if (lVar.b0()) {
                return;
            }
            this.dependency_ = k1.o9(lVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void yc(int index, int value) {
            Eb();
            this.weakDependency_.p(index, value);
        }

        private void zb() {
            r1.l<e> lVar = this.enumType_;
            if (lVar.b0()) {
                return;
            }
            this.enumType_ = k1.o9(lVar);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public d C() {
            d dVarA = d.a(this.edition_);
            return dVarA == null ? d.EDITION_UNKNOWN : dVarA;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public List<Integer> G7() {
            return this.publicDependency_;
        }

        public f Gb(int index) {
            return this.enumType_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public boolean H2() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public com.google.crypto.tink.shaded.protobuf.u H3(int index) {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.dependency_.get(index));
        }

        public List<? extends f> Hb() {
            return this.enumType_;
        }

        public t Ib(int index) {
            return this.extension_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public int J6() {
            return this.messageType_.size();
        }

        public List<? extends t> Jb() {
            return this.extension_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public int K0() {
            return this.extension_.size();
        }

        public c Kb(int index) {
            return this.messageType_.get(index);
        }

        public List<? extends c> Lb() {
            return this.messageType_;
        }

        public p0 Mb(int index) {
            return this.service_.get(index);
        }

        public List<? extends p0> Nb() {
            return this.service_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new w();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\u000e\r\u0000\u0007\u0005\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004Л\u0005Л\u0006Л\u0007Л\bᐉ\u0002\tဉ\u0003\n\u0016\u000b\u0016\fဈ\u0004\u000e᠌\u0005", new Object[]{"bitField0_", "name_", "package_", "dependency_", "messageType_", b.class, "enumType_", e.class, "service_", o0.class, "extension_", s.class, "options_", "sourceCodeInfo_", "publicDependency_", "weakDependency_", "syntax_", "edition_", d.b.f86788a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<w> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (w.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public List<s> Z0() {
            return this.extension_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public s0 Z3() {
            s0 s0Var = this.sourceCodeInfo_;
            return s0Var == null ? s0.ba() : s0Var;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public com.google.crypto.tink.shaded.protobuf.u b() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.name_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public int b4() {
            return this.service_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public int b6(int index) {
            return this.weakDependency_.getInt(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public String c7() {
            return this.package_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public int d3() {
            return this.publicDependency_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public List<o0> d5() {
            return this.service_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public s e2(int index) {
            return this.extension_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public List<b> e4() {
            return this.messageType_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public String getName() {
            return this.name_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public a0 getOptions() {
            a0 a0Var = this.options_;
            return a0Var == null ? a0.Ib() : a0Var;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public com.google.crypto.tink.shaded.protobuf.u h8() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.package_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public String i() {
            return this.syntax_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public int l1() {
            return this.enumType_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public List<String> n7() {
            return this.dependency_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public List<Integer> o3() {
            return this.weakDependency_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public boolean o5() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public boolean p() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public boolean p0() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public int p6() {
            return this.dependency_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public e s1(int index) {
            return this.enumType_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public com.google.crypto.tink.shaded.protobuf.u s3() {
            return com.google.crypto.tink.shaded.protobuf.u.z(this.syntax_);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public String s6(int index) {
            return this.dependency_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public boolean t() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public boolean t3() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public int t6(int index) {
            return this.publicDependency_.getInt(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public o0 v3(int index) {
            return this.service_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public b v6(int index) {
            return this.messageType_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public int x8() {
            return this.weakDependency_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.x
        public List<e> y0() {
            return this.enumType_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface x extends p2 {
        d C();

        List<Integer> G7();

        boolean H2();

        com.google.crypto.tink.shaded.protobuf.u H3(int index);

        int J6();

        int K0();

        List<s> Z0();

        s0 Z3();

        com.google.crypto.tink.shaded.protobuf.u b();

        int b4();

        int b6(int index);

        String c7();

        int d3();

        List<o0> d5();

        s e2(int index);

        List<b> e4();

        String getName();

        a0 getOptions();

        com.google.crypto.tink.shaded.protobuf.u h8();

        String i();

        int l1();

        List<String> n7();

        List<Integer> o3();

        boolean o5();

        boolean p();

        boolean p0();

        int p6();

        e s1(int index);

        com.google.crypto.tink.shaded.protobuf.u s3();

        String s6(int index);

        boolean t();

        boolean t3();

        int t6(int index);

        o0 v3(int index);

        b v6(int index);

        int x8();

        List<e> y0();
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public static final class y extends k1<y, a> implements z {
        private static final y DEFAULT_INSTANCE;
        public static final int FILE_FIELD_NUMBER = 1;
        private static volatile f3<y> PARSER;
        private byte memoizedIsInitialized = 2;
        private r1.l<w> file_ = j3.e();

        /* JADX INFO: compiled from: DescriptorProtos.java */
        public static final class a extends k1.b<y, a> implements z {
            /* synthetic */ a(a aVar) {
                this();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.z
            public int R3() {
                return ((y) this.f86865b).R3();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.z
            public w U3(int index) {
                return ((y) this.f86865b).U3(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.d0.z
            public List<w> a6() {
                return Collections.unmodifiableList(((y) this.f86865b).a6());
            }

            public a q9(Iterable<? extends w> values) {
                g9();
                ((y) this.f86865b).W9(values);
                return this;
            }

            public a r9(int index, w.a builderForValue) {
                g9();
                ((y) this.f86865b).X9(index, builderForValue.build());
                return this;
            }

            public a s9(int index, w value) {
                g9();
                ((y) this.f86865b).X9(index, value);
                return this;
            }

            public a t9(w.a builderForValue) {
                g9();
                ((y) this.f86865b).Y9(builderForValue.build());
                return this;
            }

            public a u9(w value) {
                g9();
                ((y) this.f86865b).Y9(value);
                return this;
            }

            public a v9() {
                g9();
                ((y) this.f86865b).Z9();
                return this;
            }

            public a w9(int index) {
                g9();
                ((y) this.f86865b).ta(index);
                return this;
            }

            public a x9(int index, w.a builderForValue) {
                g9();
                ((y) this.f86865b).ua(index, builderForValue.build());
                return this;
            }

            public a y9(int index, w value) {
                g9();
                ((y) this.f86865b).ua(index, value);
                return this;
            }

            private a() {
                super(y.DEFAULT_INSTANCE);
            }
        }

        static {
            y yVar = new y();
            DEFAULT_INSTANCE = yVar;
            k1.M9(y.class, yVar);
        }

        private y() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void W9(Iterable<? extends w> values) {
            aa();
            a.AbstractC0915a.L8(values, this.file_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X9(int index, w value) {
            value.getClass();
            aa();
            this.file_.add(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Y9(w value) {
            value.getClass();
            aa();
            this.file_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z9() {
            this.file_ = j3.e();
        }

        private void aa() {
            r1.l<w> lVar = this.file_;
            if (lVar.b0()) {
                return;
            }
            this.file_ = k1.o9(lVar);
        }

        public static y ba() {
            return DEFAULT_INSTANCE;
        }

        public static a ea() {
            return DEFAULT_INSTANCE.K8();
        }

        public static a fa(y prototype) {
            return DEFAULT_INSTANCE.L8(prototype);
        }

        public static y ga(InputStream input) throws IOException {
            return (y) k1.u9(DEFAULT_INSTANCE, input);
        }

        public static y ha(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (y) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static y ia(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            return (y) k1.w9(DEFAULT_INSTANCE, data);
        }

        public static y ja(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (y) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static y ka(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return (y) k1.y9(DEFAULT_INSTANCE, input);
        }

        public static y la(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (y) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static y ma(InputStream input) throws IOException {
            return (y) k1.A9(DEFAULT_INSTANCE, input);
        }

        public static y na(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            return (y) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static y oa(ByteBuffer data) throws InvalidProtocolBufferException {
            return (y) k1.C9(DEFAULT_INSTANCE, data);
        }

        public static y pa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (y) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static y qa(byte[] data) throws InvalidProtocolBufferException {
            return (y) k1.E9(DEFAULT_INSTANCE, data);
        }

        public static y ra(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            return (y) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static f3<y> sa() {
            return DEFAULT_INSTANCE.p2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ta(int index) {
            aa();
            this.file_.remove(index);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ua(int index, w value) {
            value.getClass();
            aa();
            this.file_.set(index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1
        protected final Object O8(k1.i method, Object arg0, Object arg1) {
            f3 cVar;
            a aVar = null;
            switch (a.f86785a[method.ordinal()]) {
                case 1:
                    return new y();
                case 2:
                    return new a(aVar);
                case 3:
                    return new l3(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"file_", w.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    f3<y> f3Var = PARSER;
                    if (f3Var != null) {
                        return f3Var;
                    }
                    synchronized (y.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.z
        public int R3() {
            return this.file_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.z
        public w U3(int index) {
            return this.file_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.d0.z
        public List<w> a6() {
            return this.file_;
        }

        public x ca(int index) {
            return this.file_.get(index);
        }

        public List<? extends x> da() {
            return this.file_;
        }
    }

    /* JADX INFO: compiled from: DescriptorProtos.java */
    public interface z extends p2 {
        int R3();

        w U3(int index);

        List<w> a6();
    }

    private d0() {
    }

    public static void a(com.google.crypto.tink.shaded.protobuf.u0 registry) {
    }
}