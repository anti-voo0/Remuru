package com.google.firebase.encoders.proto;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: compiled from: ProtobufValueEncoderContext.java */
/* JADX INFO: loaded from: classes5.dex */
class i implements com.google.firebase.encoders.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f89381a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f89382b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.firebase.encoders.c f89383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f89384d;

    i(f fVar) {
        this.f89384d = fVar;
    }

    private void a() {
        if (this.f89381a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f89381a = true;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public com.google.firebase.encoders.g add(int i10) throws IOException {
        a();
        this.f89384d.t(this.f89383c, i10, this.f89382b);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public com.google.firebase.encoders.g b(@q0 String str) throws IOException {
        a();
        this.f89384d.f(this.f89383c, str, this.f89382b);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public com.google.firebase.encoders.g c(boolean z10) throws IOException {
        a();
        this.f89384d.t(this.f89383c, z10 ? 1 : 0, this.f89382b);
        return this;
    }

    void d(com.google.firebase.encoders.c cVar, boolean z10) {
        this.f89381a = false;
        this.f89383c = cVar;
        this.f89382b = z10;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public com.google.firebase.encoders.g e(double d10) throws IOException {
        a();
        this.f89384d.c(this.f89383c, d10, this.f89382b);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public com.google.firebase.encoders.g f(float f10) throws IOException {
        a();
        this.f89384d.e(this.f89383c, f10, this.f89382b);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public com.google.firebase.encoders.g g(@o0 byte[] bArr) throws IOException {
        a();
        this.f89384d.f(this.f89383c, bArr, this.f89382b);
        return this;
    }

    @Override // com.google.firebase.encoders.g
    @o0
    public com.google.firebase.encoders.g add(long j10) throws IOException {
        a();
        this.f89384d.v(this.f89383c, j10, this.f89382b);
        return this;
    }
}