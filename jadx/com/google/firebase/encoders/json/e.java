package com.google.firebase.encoders.json;

import androidx.annotation.o0;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements n6.b<e> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.firebase.encoders.d<Object> f89342e = new com.google.firebase.encoders.json.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.firebase.encoders.f<String> f89343f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.firebase.encoders.f<Boolean> f89344g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f89345h = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.d<?>> f89346a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.f<?>> f89347b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.firebase.encoders.d<Object> f89348c = f89342e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f89349d = false;

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    class a implements com.google.firebase.encoders.a {
        a() {
        }

        @Override // com.google.firebase.encoders.a
        public String a(@o0 Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                b(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }

        @Override // com.google.firebase.encoders.a
        public void b(@o0 Object obj, @o0 Writer writer) throws IOException {
            f fVar = new f(writer, e.this.f89346a, e.this.f89347b, e.this.f89348c, e.this.f89349d);
            fVar.x(obj, false);
            fVar.H();
        }
    }

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    private static final class b implements com.google.firebase.encoders.f<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f89351a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f89351a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // com.google.firebase.encoders.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(@o0 Date date, @o0 com.google.firebase.encoders.g gVar) throws IOException {
            gVar.b(f89351a.format(date));
        }

        b(a aVar) {
        }
    }

    public e() {
        n(String.class, f89343f);
        n(Boolean.class, f89344g);
        n(Date.class, f89345h);
    }

    public static void d(Object obj, com.google.firebase.encoders.e eVar) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    @Override // n6.b
    @o0
    public /* bridge */ /* synthetic */ n6.b a(@o0 Class cls, @o0 com.google.firebase.encoders.f fVar) {
        n(cls, fVar);
        return this;
    }

    @Override // n6.b
    @o0
    public /* bridge */ /* synthetic */ n6.b b(@o0 Class cls, @o0 com.google.firebase.encoders.d dVar) {
        m(cls, dVar);
        return this;
    }

    @o0
    public com.google.firebase.encoders.a j() {
        return new a();
    }

    @o0
    public e k(@o0 n6.a aVar) {
        aVar.a(this);
        return this;
    }

    @o0
    public e l(boolean z10) {
        this.f89349d = z10;
        return this;
    }

    @o0
    public <T> e m(@o0 Class<T> cls, @o0 com.google.firebase.encoders.d<? super T> dVar) {
        this.f89346a.put(cls, dVar);
        this.f89347b.remove(cls);
        return this;
    }

    @o0
    public <T> e n(@o0 Class<T> cls, @o0 com.google.firebase.encoders.f<? super T> fVar) {
        this.f89347b.put(cls, fVar);
        this.f89346a.remove(cls);
        return this;
    }

    @o0
    public e o(@o0 com.google.firebase.encoders.d<Object> dVar) {
        this.f89348c = dVar;
        return this;
    }
}