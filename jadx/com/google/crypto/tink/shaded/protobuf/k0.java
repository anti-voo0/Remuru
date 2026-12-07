package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Empty.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends k1<k0, b> implements l0 {
    private static final k0 DEFAULT_INSTANCE;
    private static volatile f3<k0> PARSER;

    /* JADX INFO: compiled from: Empty.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86862a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86862a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86862a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86862a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86862a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86862a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86862a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86862a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Empty.java */
    public static final class b extends k1.b<k0, b> implements l0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        private b() {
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

    public static k0 Q9() {
        return DEFAULT_INSTANCE;
    }

    public static b R9() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b S9(k0 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static k0 T9(InputStream input) throws IOException {
        return (k0) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static k0 U9(InputStream input, u0 extensionRegistry) throws IOException {
        return (k0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static k0 V9(u data) throws InvalidProtocolBufferException {
        return (k0) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static k0 W9(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (k0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static k0 X9(z input) throws IOException {
        return (k0) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static k0 Y9(z input, u0 extensionRegistry) throws IOException {
        return (k0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static k0 Z9(InputStream input) throws IOException {
        return (k0) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static k0 aa(InputStream input, u0 extensionRegistry) throws IOException {
        return (k0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static k0 ba(ByteBuffer data) throws InvalidProtocolBufferException {
        return (k0) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static k0 ca(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (k0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static k0 da(byte[] data) throws InvalidProtocolBufferException {
        return (k0) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static k0 ea(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (k0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<k0> fa() {
        return DEFAULT_INSTANCE.p2();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86862a[method.ordinal()]) {
            case 1:
                return new k0();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0000", null);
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
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}