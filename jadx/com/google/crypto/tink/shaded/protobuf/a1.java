package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.r1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FieldMask.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends k1<a1, b> implements b1 {
    private static final a1 DEFAULT_INSTANCE;
    private static volatile f3<a1> PARSER = null;
    public static final int PATHS_FIELD_NUMBER = 1;
    private r1.l<String> paths_ = j3.e();

    /* JADX INFO: compiled from: FieldMask.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86752a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86752a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86752a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86752a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86752a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86752a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86752a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86752a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldMask.java */
    public static final class b extends k1.b<a1, b> implements b1 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.b1
        public List<String> A1() {
            return Collections.unmodifiableList(((a1) this.f86865b).A1());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.b1
        public int D1() {
            return ((a1) this.f86865b).D1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.b1
        public u I0(int index) {
            return ((a1) this.f86865b).I0(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.b1
        public String p1(int index) {
            return ((a1) this.f86865b).p1(index);
        }

        public b q9(Iterable<String> values) {
            g9();
            ((a1) this.f86865b).V9(values);
            return this;
        }

        public b r9(String value) {
            g9();
            ((a1) this.f86865b).W9(value);
            return this;
        }

        public b s9(u value) {
            g9();
            ((a1) this.f86865b).X9(value);
            return this;
        }

        public b t9() {
            g9();
            ((a1) this.f86865b).Y9();
            return this;
        }

        public b u9(int index, String value) {
            g9();
            ((a1) this.f86865b).qa(index, value);
            return this;
        }

        private b() {
            super(a1.DEFAULT_INSTANCE);
        }
    }

    static {
        a1 a1Var = new a1();
        DEFAULT_INSTANCE = a1Var;
        k1.M9(a1.class, a1Var);
    }

    private a1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V9(Iterable<String> values) {
        Z9();
        a.AbstractC0915a.L8(values, this.paths_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W9(String value) {
        value.getClass();
        Z9();
        this.paths_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X9(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        Z9();
        this.paths_.add(value.z0(r1.f86999b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y9() {
        this.paths_ = j3.e();
    }

    private void Z9() {
        r1.l<String> lVar = this.paths_;
        if (lVar.b0()) {
            return;
        }
        this.paths_ = k1.o9(lVar);
    }

    public static a1 aa() {
        return DEFAULT_INSTANCE;
    }

    public static b ba() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b ca(a1 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static a1 da(InputStream input) throws IOException {
        return (a1) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static a1 ea(InputStream input, u0 extensionRegistry) throws IOException {
        return (a1) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static a1 fa(u data) throws InvalidProtocolBufferException {
        return (a1) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static a1 ga(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (a1) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static a1 ha(z input) throws IOException {
        return (a1) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static a1 ia(z input, u0 extensionRegistry) throws IOException {
        return (a1) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static a1 ja(InputStream input) throws IOException {
        return (a1) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static a1 ka(InputStream input, u0 extensionRegistry) throws IOException {
        return (a1) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static a1 la(ByteBuffer data) throws InvalidProtocolBufferException {
        return (a1) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static a1 ma(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (a1) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static a1 na(byte[] data) throws InvalidProtocolBufferException {
        return (a1) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static a1 oa(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (a1) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<a1> pa() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qa(int index, String value) {
        value.getClass();
        Z9();
        this.paths_.set(index, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.b1
    public List<String> A1() {
        return this.paths_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.b1
    public int D1() {
        return this.paths_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.b1
    public u I0(int index) {
        return u.z(this.paths_.get(index));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86752a[method.ordinal()]) {
            case 1:
                return new a1();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"paths_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<a1> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (a1.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.b1
    public String p1(int index) {
        return this.paths_.get(index);
    }
}