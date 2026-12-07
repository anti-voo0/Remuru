package org.objectweb.asm.signature;

import org.objectweb.asm.w;

/* JADX INFO: compiled from: SignatureWriter.java */
/* JADX INFO: loaded from: classes7.dex */
public class c extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final StringBuilder f117581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f117582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f117583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f117584h;

    public c() {
        super(w.f117662f);
        this.f117581e = new StringBuilder();
    }

    private void q() {
        if (this.f117584h % 2 == 1) {
            this.f117581e.append('>');
        }
        this.f117584h /= 2;
    }

    private void r() {
        if (this.f117582f) {
            this.f117582f = false;
            this.f117581e.append('>');
        }
    }

    @Override // org.objectweb.asm.signature.b
    public b a() {
        this.f117581e.append('[');
        return this;
    }

    @Override // org.objectweb.asm.signature.b
    public void b(char c10) {
        this.f117581e.append(c10);
    }

    @Override // org.objectweb.asm.signature.b
    public b c() {
        return this;
    }

    @Override // org.objectweb.asm.signature.b
    public void d(String str) {
        this.f117581e.append('L');
        this.f117581e.append(str);
        this.f117584h *= 2;
    }

    @Override // org.objectweb.asm.signature.b
    public void e() {
        q();
        this.f117581e.append(';');
    }

    @Override // org.objectweb.asm.signature.b
    public b f() {
        this.f117581e.append('^');
        return this;
    }

    @Override // org.objectweb.asm.signature.b
    public void g(String str) {
        if (!this.f117582f) {
            this.f117582f = true;
            this.f117581e.append('<');
        }
        this.f117581e.append(str);
        this.f117581e.append(':');
    }

    @Override // org.objectweb.asm.signature.b
    public void h(String str) {
        q();
        this.f117581e.append('.');
        this.f117581e.append(str);
        this.f117584h *= 2;
    }

    @Override // org.objectweb.asm.signature.b
    public b i() {
        return this;
    }

    @Override // org.objectweb.asm.signature.b
    public b j() {
        this.f117581e.append(':');
        return this;
    }

    @Override // org.objectweb.asm.signature.b
    public b k() {
        r();
        if (!this.f117583g) {
            this.f117583g = true;
            this.f117581e.append('(');
        }
        return this;
    }

    @Override // org.objectweb.asm.signature.b
    public b l() {
        r();
        if (!this.f117583g) {
            this.f117581e.append('(');
        }
        this.f117581e.append(')');
        return this;
    }

    @Override // org.objectweb.asm.signature.b
    public b m() {
        r();
        return this;
    }

    @Override // org.objectweb.asm.signature.b
    public b n(char c10) {
        int i10 = this.f117584h;
        if (i10 % 2 == 0) {
            this.f117584h = i10 | 1;
            this.f117581e.append('<');
        }
        if (c10 != '=') {
            this.f117581e.append(c10);
        }
        return this;
    }

    @Override // org.objectweb.asm.signature.b
    public void o() {
        int i10 = this.f117584h;
        if (i10 % 2 == 0) {
            this.f117584h = i10 | 1;
            this.f117581e.append('<');
        }
        this.f117581e.append('*');
    }

    @Override // org.objectweb.asm.signature.b
    public void p(String str) {
        this.f117581e.append('T');
        this.f117581e.append(str);
        this.f117581e.append(';');
    }

    public String toString() {
        return this.f117581e.toString();
    }
}