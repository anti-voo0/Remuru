package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.proto.d;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: AtProtobuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d.a f89360b = d.a.DEFAULT;

    /* JADX INFO: renamed from: com.google.firebase.encoders.proto.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtProtobuf.java */
    private static final class C0957a implements d {

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        private final int f89361y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        private final d.a f89362z0;

        C0957a(int i10, d.a aVar) {
            this.f89361y0 = i10;
            this.f89362z0 = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f89361y0 == dVar.tag() && this.f89362z0.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f89361y0) + (this.f89362z0.hashCode() ^ 2041407134);
        }

        @Override // com.google.firebase.encoders.proto.d
        public d.a intEncoding() {
            return this.f89362z0;
        }

        @Override // com.google.firebase.encoders.proto.d
        public int tag() {
            return this.f89361y0;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f89361y0 + "intEncoding=" + this.f89362z0 + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0957a(this.f89359a, this.f89360b);
    }

    public a c(d.a aVar) {
        this.f89360b = aVar;
        return this;
    }

    public a d(int i10) {
        this.f89359a = i10;
        return this;
    }
}