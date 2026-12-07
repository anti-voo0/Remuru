package com.google.firebase.encoders.proto;

import androidx.annotation.o0;
import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ProtobufEncoder.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.d<?>> f89374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.f<?>> f89375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.encoders.d<Object> f89376c;

    /* JADX INFO: compiled from: ProtobufEncoder.java */
    public static final class a implements n6.b<a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.d<Object> f89377d = new g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, com.google.firebase.encoders.d<?>> f89378a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Class<?>, com.google.firebase.encoders.f<?>> f89379b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.firebase.encoders.d<Object> f89380c = f89377d;

        public static void c(Object obj, com.google.firebase.encoders.e eVar) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        @Override // n6.b
        @o0
        public /* bridge */ /* synthetic */ n6.b a(@o0 Class cls, @o0 com.google.firebase.encoders.f fVar) {
            g(cls, fVar);
            return this;
        }

        @Override // n6.b
        @o0
        public /* bridge */ /* synthetic */ n6.b b(@o0 Class cls, @o0 com.google.firebase.encoders.d dVar) {
            f(cls, dVar);
            return this;
        }

        public h d() {
            return new h(new HashMap(this.f89378a), new HashMap(this.f89379b), this.f89380c);
        }

        @o0
        public a e(@o0 n6.a aVar) {
            aVar.a(this);
            return this;
        }

        @o0
        public <U> a f(@o0 Class<U> cls, @o0 com.google.firebase.encoders.d<? super U> dVar) {
            this.f89378a.put(cls, dVar);
            this.f89379b.remove(cls);
            return this;
        }

        @o0
        public <U> a g(@o0 Class<U> cls, @o0 com.google.firebase.encoders.f<? super U> fVar) {
            this.f89379b.put(cls, fVar);
            this.f89378a.remove(cls);
            return this;
        }

        @o0
        public a h(@o0 com.google.firebase.encoders.d<Object> dVar) {
            this.f89380c = dVar;
            return this;
        }
    }

    h(Map<Class<?>, com.google.firebase.encoders.d<?>> map, Map<Class<?>, com.google.firebase.encoders.f<?>> map2, com.google.firebase.encoders.d<Object> dVar) {
        this.f89374a = map;
        this.f89375b = map2;
        this.f89376c = dVar;
    }

    public static a a() {
        return new a();
    }

    public void b(@o0 Object obj, @o0 OutputStream outputStream) throws IOException {
        new f(outputStream, this.f89374a, this.f89375b, this.f89376c).C(obj);
    }

    @o0
    public byte[] c(@o0 Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}