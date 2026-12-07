package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.q0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: SingleDocumentFile.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(19)
class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f45311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Uri f45312d;

    d(@q0 a aVar, Context context, Uri uri) {
        super(aVar);
        this.f45311c = context;
        this.f45312d = uri;
    }

    @Override // androidx.documentfile.provider.a
    public boolean a() {
        return b.a(this.f45311c, this.f45312d);
    }

    @Override // androidx.documentfile.provider.a
    public boolean b() {
        return b.b(this.f45311c, this.f45312d);
    }

    @Override // androidx.documentfile.provider.a
    public a c(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.documentfile.provider.a
    public a d(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.documentfile.provider.a
    public boolean e() {
        try {
            return DocumentsContract.deleteDocument(this.f45311c.getContentResolver(), this.f45312d);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.documentfile.provider.a
    public boolean f() {
        return b.d(this.f45311c, this.f45312d);
    }

    @Override // androidx.documentfile.provider.a
    @q0
    public String k() {
        return b.f(this.f45311c, this.f45312d);
    }

    @Override // androidx.documentfile.provider.a
    @q0
    public String m() {
        return b.h(this.f45311c, this.f45312d);
    }

    @Override // androidx.documentfile.provider.a
    public Uri n() {
        return this.f45312d;
    }

    @Override // androidx.documentfile.provider.a
    public boolean o() {
        return b.i(this.f45311c, this.f45312d);
    }

    @Override // androidx.documentfile.provider.a
    public boolean q() {
        return b.j(this.f45311c, this.f45312d);
    }

    @Override // androidx.documentfile.provider.a
    public boolean r() {
        return b.k(this.f45311c, this.f45312d);
    }

    @Override // androidx.documentfile.provider.a
    public long s() {
        return b.l(this.f45311c, this.f45312d);
    }

    @Override // androidx.documentfile.provider.a
    public long t() {
        return b.m(this.f45311c, this.f45312d);
    }

    @Override // androidx.documentfile.provider.a
    public a[] u() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.documentfile.provider.a
    public boolean v(String str) {
        throw new UnsupportedOperationException();
    }
}