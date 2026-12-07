package com.google.firebase.encoders.proto;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.work.z0;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.proto.d;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
/* JADX INFO: loaded from: classes5.dex */
final class f implements com.google.firebase.encoders.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f89364f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.firebase.encoders.c f89365g = com.google.android.datatransport.runtime.a.a(1, com.google.firebase.encoders.c.a("key"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.firebase.encoders.c f89366h = com.google.android.datatransport.runtime.a.a(2, com.google.firebase.encoders.c.a("value"));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.firebase.encoders.d<Map.Entry<Object, Object>> f89367i = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f89368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.d<?>> f89369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.f<?>> f89370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.encoders.d<Object> f89371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f89372e = new i(this);

    /* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f89373a;

        static {
            int[] iArr = new int[d.a.values().length];
            f89373a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f89373a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f89373a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f(OutputStream outputStream, Map<Class<?>, com.google.firebase.encoders.d<?>> map, Map<Class<?>, com.google.firebase.encoders.f<?>> map2, com.google.firebase.encoders.d<Object> dVar) {
        this.f89368a = outputStream;
        this.f89369b = map;
        this.f89370c = map2;
        this.f89371d = dVar;
    }

    private <T> f A(com.google.firebase.encoders.d<T> dVar, com.google.firebase.encoders.c cVar, T t10, boolean z10) throws IOException {
        long jZ = z(dVar, t10);
        if (z10 && jZ == 0) {
            return this;
        }
        F((E(cVar) << 3) | 2);
        G(jZ);
        dVar.a(t10, this);
        return this;
    }

    private <T> f B(com.google.firebase.encoders.f<T> fVar, com.google.firebase.encoders.c cVar, T t10, boolean z10) throws IOException {
        this.f89372e.d(cVar, z10);
        fVar.a(t10, this.f89372e);
        return this;
    }

    private static d D(com.google.firebase.encoders.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static int E(com.google.firebase.encoders.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private void F(int i10) throws IOException {
        while ((i10 & z0.f65976n) != 0) {
            this.f89368a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f89368a.write(i10 & 127);
    }

    private void G(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f89368a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f89368a.write(((int) j10) & 127);
    }

    public static /* synthetic */ void b(Map.Entry entry, com.google.firebase.encoders.e eVar) throws IOException {
        eVar.q(f89365g, entry.getKey());
        eVar.q(f89366h, entry.getValue());
    }

    private static ByteBuffer y(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long z(com.google.firebase.encoders.d<T> dVar, T t10) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.f89368a;
            this.f89368a = bVar;
            try {
                dVar.a(t10, this);
                this.f89368a = outputStream;
                long jA = bVar.a();
                bVar.close();
                return jA;
            } catch (Throwable th) {
                this.f89368a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    f C(@q0 Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        com.google.firebase.encoders.d<?> dVar = this.f89369b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e a(@o0 com.google.firebase.encoders.c cVar) throws IOException {
        throw new EncodingException("nested() is not implemented for protobuf encoding.");
    }

    com.google.firebase.encoders.e c(@o0 com.google.firebase.encoders.c cVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        F((E(cVar) << 3) | 1);
        this.f89368a.write(y(8).putDouble(d10).array());
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e d(@o0 String str, @q0 Object obj) throws IOException {
        f(com.google.firebase.encoders.c.d(str), obj, true);
        return this;
    }

    com.google.firebase.encoders.e e(@o0 com.google.firebase.encoders.c cVar, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        F((E(cVar) << 3) | 5);
        this.f89368a.write(y(4).putFloat(f10).array());
        return this;
    }

    com.google.firebase.encoders.e f(@o0 com.google.firebase.encoders.c cVar, @q0 Object obj, boolean z10) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    F((E(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f89364f);
                    F(bytes.length);
                    this.f89368a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(cVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    A(f89367i, cVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    c(cVar, ((Double) obj).doubleValue(), z10);
                    return this;
                }
                if (obj instanceof Float) {
                    e(cVar, ((Float) obj).floatValue(), z10);
                    return this;
                }
                if (obj instanceof Number) {
                    v(cVar, ((Number) obj).longValue(), z10);
                    return this;
                }
                if (obj instanceof Boolean) {
                    t(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    com.google.firebase.encoders.d<?> dVar = this.f89369b.get(obj.getClass());
                    if (dVar != null) {
                        A(dVar, cVar, obj, z10);
                        return this;
                    }
                    com.google.firebase.encoders.f<?> fVar = this.f89370c.get(obj.getClass());
                    if (fVar != null) {
                        B(fVar, cVar, obj, z10);
                        return this;
                    }
                    if (obj instanceof c) {
                        t(cVar, ((c) obj).getNumber(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        t(cVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    A(this.f89371d, cVar, obj, z10);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    F((E(cVar) << 3) | 2);
                    F(bArr.length);
                    this.f89368a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @o0
    public f g(@o0 com.google.firebase.encoders.c cVar, int i10) throws IOException {
        t(cVar, i10, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e h(@o0 com.google.firebase.encoders.c cVar, boolean z10) throws IOException {
        t(cVar, z10 ? 1 : 0, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e i(@o0 com.google.firebase.encoders.c cVar, long j10) throws IOException {
        v(cVar, j10, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e j(@o0 com.google.firebase.encoders.c cVar, int i10) throws IOException {
        t(cVar, i10, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e k(@o0 com.google.firebase.encoders.c cVar, float f10) throws IOException {
        e(cVar, f10, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e l(@o0 com.google.firebase.encoders.c cVar, double d10) throws IOException {
        c(cVar, d10, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e m(@o0 String str, boolean z10) throws IOException {
        t(com.google.firebase.encoders.c.d(str), z10 ? 1 : 0, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e n(@o0 String str, double d10) throws IOException {
        c(com.google.firebase.encoders.c.d(str), d10, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e o(@o0 String str, long j10) throws IOException {
        v(com.google.firebase.encoders.c.d(str), j10, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e p(@o0 String str, int i10) throws IOException {
        t(com.google.firebase.encoders.c.d(str), i10, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e q(@o0 com.google.firebase.encoders.c cVar, @q0 Object obj) throws IOException {
        f(cVar, obj, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e r(@q0 Object obj) throws IOException {
        C(obj);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e s(@o0 String str) throws IOException {
        a(com.google.firebase.encoders.c.d(str));
        throw null;
    }

    f t(@o0 com.google.firebase.encoders.c cVar, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            d dVarD = D(cVar);
            int i11 = a.f89373a[dVarD.intEncoding().ordinal()];
            if (i11 == 1) {
                F(dVarD.tag() << 3);
                F(i10);
                return this;
            }
            if (i11 == 2) {
                F(dVarD.tag() << 3);
                F((i10 << 1) ^ (i10 >> 31));
                return this;
            }
            if (i11 == 3) {
                F((dVarD.tag() << 3) | 5);
                this.f89368a.write(y(4).putInt(i10).array());
                return this;
            }
        }
        return this;
    }

    @o0
    public f u(@o0 com.google.firebase.encoders.c cVar, long j10) throws IOException {
        v(cVar, j10, true);
        return this;
    }

    f v(@o0 com.google.firebase.encoders.c cVar, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            d dVarD = D(cVar);
            int i10 = a.f89373a[dVarD.intEncoding().ordinal()];
            if (i10 == 1) {
                F(dVarD.tag() << 3);
                G(j10);
                return this;
            }
            if (i10 == 2) {
                F(dVarD.tag() << 3);
                G((j10 >> 63) ^ (j10 << 1));
                return this;
            }
            if (i10 == 3) {
                F((dVarD.tag() << 3) | 1);
                this.f89368a.write(y(8).putLong(j10).array());
                return this;
            }
        }
        return this;
    }

    @o0
    public f w(@o0 com.google.firebase.encoders.c cVar, boolean z10) throws IOException {
        t(cVar, z10 ? 1 : 0, true);
        return this;
    }

    f x(@o0 com.google.firebase.encoders.c cVar, boolean z10, boolean z11) throws IOException {
        t(cVar, z10 ? 1 : 0, z11);
        return this;
    }
}