package com.bumptech.glide.load.model;

import android.util.Base64;
import androidx.annotation.o0;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.n;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DataUrlLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f75514b = "data:image";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f75515c = ";base64";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<Data> f75516a;

    /* JADX INFO: compiled from: DataUrlLoader.java */
    public interface a<Data> {
        Class<Data> a();

        Data b(String str) throws IllegalArgumentException;

        void close(Data data) throws IOException;
    }

    /* JADX INFO: compiled from: DataUrlLoader.java */
    private static final class b<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f75517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<Data> f75518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Data f75519c;

        b(String str, a<Data> aVar) {
            this.f75517a = str;
            this.f75518b = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        @o0
        public Class<Data> a() {
            this.f75518b.getClass();
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            try {
                this.f75518b.close(this.f75519c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @o0
        public com.bumptech.glide.load.a c() {
            return com.bumptech.glide.load.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void d(@o0 com.bumptech.glide.h hVar, @o0 d.a<? super Data> aVar) {
            try {
                Data dataB = this.f75518b.b(this.f75517a);
                this.f75519c = dataB;
                aVar.e(dataB);
            } catch (IllegalArgumentException e10) {
                aVar.f(e10);
            }
        }
    }

    /* JADX INFO: compiled from: DataUrlLoader.java */
    public static final class c<Model> implements o<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<InputStream> f75520a = new a();

        /* JADX INFO: compiled from: DataUrlLoader.java */
        class a implements a<InputStream> {
            a() {
            }

            @Override // com.bumptech.glide.load.model.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.model.e.a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.model.e.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public InputStream b(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // com.bumptech.glide.load.model.o
        public void b() {
        }

        @Override // com.bumptech.glide.load.model.o
        @o0
        public n<Model, InputStream> c(@o0 r rVar) {
            return new e(this.f75520a);
        }
    }

    public e(a<Data> aVar) {
        this.f75516a = aVar;
    }

    @Override // com.bumptech.glide.load.model.n
    public n.a<Data> a(@o0 Model model, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        return new n.a<>(new com.bumptech.glide.signature.e(model), new b(model.toString(), this.f75516a));
    }

    @Override // com.bumptech.glide.load.model.n
    public boolean b(@o0 Model model) {
        return model.toString().startsWith("data:image");
    }
}