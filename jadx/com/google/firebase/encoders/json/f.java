package com.google.firebase.encoders.json;

import android.util.Base64;
import android.util.JsonWriter;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: JsonValueObjectEncoderContext.java */
/* JADX INFO: loaded from: classes5.dex */
final class f implements com.google.firebase.encoders.e, com.google.firebase.encoders.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f89352a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f89353b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JsonWriter f89354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.d<?>> f89355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.f<?>> f89356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.encoders.d<Object> f89357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f89358g;

    f(@o0 Writer writer, @o0 Map<Class<?>, com.google.firebase.encoders.d<?>> map, @o0 Map<Class<?>, com.google.firebase.encoders.f<?>> map2, com.google.firebase.encoders.d<Object> dVar, boolean z10) {
        this.f89354c = new JsonWriter(writer);
        this.f89355d = map;
        this.f89356e = map2;
        this.f89357f = dVar;
        this.f89358g = z10;
    }

    private boolean G(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private f J(@o0 String str, @q0 Object obj) throws EncodingException, IOException {
        L();
        this.f89354c.name(str);
        if (obj == null) {
            this.f89354c.nullValue();
            return this;
        }
        x(obj, false);
        return this;
    }

    private f K(@o0 String str, @q0 Object obj) throws EncodingException, IOException {
        if (obj == null) {
            return this;
        }
        L();
        this.f89354c.name(str);
        x(obj, false);
        return this;
    }

    private void L() throws IOException {
        if (!this.f89353b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        f fVar = this.f89352a;
        if (fVar != null) {
            fVar.L();
            this.f89352a.f89353b = false;
            this.f89352a = null;
            this.f89354c.endObject();
        }
    }

    @o0
    public f A(@o0 String str, int i10) throws IOException {
        L();
        this.f89354c.name(str);
        v(i10);
        return this;
    }

    @o0
    public f B(@o0 String str, long j10) throws IOException {
        L();
        this.f89354c.name(str);
        w(j10);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public f d(@o0 String str, @q0 Object obj) throws IOException {
        return this.f89358g ? K(str, obj) : J(str, obj);
    }

    @o0
    public f D(@o0 String str, boolean z10) throws IOException {
        L();
        this.f89354c.name(str);
        E(z10);
        return this;
    }

    @o0
    public f E(boolean z10) throws IOException {
        L();
        this.f89354c.value(z10);
        return this;
    }

    @o0
    public f F(@q0 byte[] bArr) throws IOException {
        L();
        if (bArr == null) {
            this.f89354c.nullValue();
            return this;
        }
        this.f89354c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    void H() throws IOException {
        L();
        this.f89354c.flush();
    }

    f I(com.google.firebase.encoders.d<Object> dVar, Object obj, boolean z10) throws IOException {
        if (!z10) {
            this.f89354c.beginObject();
        }
        dVar.a(obj, this);
        if (!z10) {
            this.f89354c.endObject();
        }
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e a(@o0 com.google.firebase.encoders.c cVar) throws IOException {
        return s(cVar.b());
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.g add(int i10) throws IOException {
        v(i10);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.g b(@q0 String str) throws IOException {
        y(str);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.g c(boolean z10) throws IOException {
        E(z10);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.g e(double d10) throws IOException {
        t(d10);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.g f(float f10) throws IOException {
        u(f10);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.g g(@q0 byte[] bArr) throws IOException {
        F(bArr);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e h(@o0 com.google.firebase.encoders.c cVar, boolean z10) throws IOException {
        D(cVar.b(), z10);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e i(@o0 com.google.firebase.encoders.c cVar, long j10) throws IOException {
        B(cVar.b(), j10);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e j(@o0 com.google.firebase.encoders.c cVar, int i10) throws IOException {
        A(cVar.b(), i10);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e k(@o0 com.google.firebase.encoders.c cVar, float f10) throws IOException {
        z(cVar.b(), f10);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e l(@o0 com.google.firebase.encoders.c cVar, double d10) throws IOException {
        z(cVar.b(), d10);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.e m(@o0 String str, boolean z10) throws IOException {
        D(str, z10);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.e n(@o0 String str, double d10) throws IOException {
        z(str, d10);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.e o(@o0 String str, long j10) throws IOException {
        B(str, j10);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.e p(@o0 String str, int i10) throws IOException {
        A(str, i10);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e q(@o0 com.google.firebase.encoders.c cVar, @q0 Object obj) throws IOException {
        return d(cVar.b(), obj);
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e r(@q0 Object obj) throws IOException {
        x(obj, true);
        return this;
    }

    @Override // com.google.firebase.encoders.e
    @o0
    public com.google.firebase.encoders.e s(@o0 String str) throws IOException {
        L();
        this.f89352a = new f(this);
        this.f89354c.name(str);
        this.f89354c.beginObject();
        return this.f89352a;
    }

    @o0
    public f t(double d10) throws IOException {
        L();
        this.f89354c.value(d10);
        return this;
    }

    @o0
    public f u(float f10) throws IOException {
        L();
        this.f89354c.value(f10);
        return this;
    }

    @o0
    public f v(int i10) throws IOException {
        L();
        this.f89354c.value(i10);
        return this;
    }

    @o0
    public f w(long j10) throws IOException {
        L();
        this.f89354c.value(j10);
        return this;
    }

    @o0
    f x(@q0 Object obj, boolean z10) throws IOException {
        if (z10 && G(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f89354c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f89354c.value((Number) obj);
            return this;
        }
        int i10 = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f89354c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    x(it.next(), false);
                }
                this.f89354c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f89354c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        d((String) key, entry.getValue());
                    } catch (ClassCastException e10) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), (Throwable) e10);
                    }
                }
                this.f89354c.endObject();
                return this;
            }
            com.google.firebase.encoders.d<?> dVar = this.f89355d.get(obj.getClass());
            if (dVar != null) {
                I(dVar, obj, z10);
                return this;
            }
            com.google.firebase.encoders.f<?> fVar = this.f89356e.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                I(this.f89357f, obj, z10);
                return this;
            }
            if (obj instanceof g) {
                v(((g) obj).getNumber());
                return this;
            }
            y(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            F((byte[]) obj);
            return this;
        }
        this.f89354c.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i10 < length) {
                this.f89354c.value(r6[i10]);
                i10++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i10 < length2) {
                w(jArr[i10]);
                i10++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i10 < length3) {
                this.f89354c.value(dArr[i10]);
                i10++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i10 < length4) {
                this.f89354c.value(zArr[i10]);
                i10++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                x(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                x(obj2, false);
            }
        }
        this.f89354c.endArray();
        return this;
    }

    @o0
    public f y(@q0 String str) throws IOException {
        L();
        this.f89354c.value(str);
        return this;
    }

    @o0
    public f z(@o0 String str, double d10) throws IOException {
        L();
        this.f89354c.name(str);
        t(d10);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.g add(long j10) throws IOException {
        w(j10);
        return this;
    }

    private f(f fVar) {
        this.f89354c = fVar.f89354c;
        this.f89355d = fVar.f89355d;
        this.f89356e = fVar.f89356e;
        this.f89357f = fVar.f89357f;
        this.f89358g = fVar.f89358g;
    }
}