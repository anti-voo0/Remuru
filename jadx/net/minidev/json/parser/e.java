package net.minidev.json.parser;

import java.io.IOException;

/* JADX INFO: compiled from: JSONParserMemory.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class e extends b {
    protected int D;

    public e(int i10) {
        super(i10);
    }

    @Override // net.minidev.json.parser.b
    protected void k(boolean[] zArr) throws IOException {
        int i10 = this.f112427h;
        t(zArr);
        w(i10, this.f112427h);
    }

    @Override // net.minidev.json.parser.b
    protected Object m(boolean[] zArr) throws ParseException, IOException {
        int i10 = this.f112427h;
        g();
        s();
        char c10 = this.f112420a;
        if (c10 != '.' && c10 != 'E' && c10 != 'e') {
            u();
            char c11 = this.f112420a;
            if (c11 < 0 || c11 >= '~' || zArr[c11] || c11 == 26) {
                w(i10, this.f112427h);
                return f(this.f112426g);
            }
            t(zArr);
            w(i10, this.f112427h);
            if (this.f112430k) {
                return this.f112426g;
            }
            throw new ParseException(this.f112427h, 1, this.f112426g);
        }
        if (c10 == '.') {
            g();
            s();
        }
        char c12 = this.f112420a;
        if (c12 != 'E' && c12 != 'e') {
            u();
            char c13 = this.f112420a;
            if (c13 < 0 || c13 >= '~' || zArr[c13] || c13 == 26) {
                w(i10, this.f112427h);
                return d();
            }
            t(zArr);
            w(i10, this.f112427h);
            if (this.f112430k) {
                return this.f112426g;
            }
            throw new ParseException(this.f112427h, 1, this.f112426g);
        }
        this.f112424e.a('E');
        g();
        char c14 = this.f112420a;
        if (c14 != '+' && c14 != '-' && (c14 < '0' || c14 > '9')) {
            t(zArr);
            w(i10, this.f112427h);
            if (!this.f112430k) {
                throw new ParseException(this.f112427h, 1, this.f112426g);
            }
            if (!this.f112428i) {
                b();
            }
            return this.f112426g;
        }
        this.f112424e.a(c14);
        g();
        s();
        u();
        char c15 = this.f112420a;
        if (c15 < 0 || c15 >= '~' || zArr[c15] || c15 == 26) {
            w(i10, this.f112427h);
            return d();
        }
        t(zArr);
        w(i10, this.f112427h);
        if (this.f112430k) {
            return this.f112426g;
        }
        throw new ParseException(this.f112427h, 1, this.f112426g);
    }

    @Override // net.minidev.json.parser.b
    protected void p() throws ParseException, IOException {
        if (!this.f112431l && this.f112420a == '\'') {
            if (!this.f112430k) {
                throw new ParseException(this.f112427h, 0, Character.valueOf(this.f112420a));
            }
            k(b.f112418y);
            return;
        }
        int iX = x(this.f112420a, this.f112427h + 1);
        if (iX == -1) {
            throw new ParseException(this.D, 3, null);
        }
        v(this.f112427h + 1, iX);
        if (this.f112426g.indexOf(92) != -1) {
            this.f112424e.c();
            q();
        } else {
            a();
            this.f112427h = iX;
            g();
        }
    }

    protected abstract void v(int i10, int i11);

    protected abstract void w(int i10, int i11);

    protected abstract int x(char c10, int i10);
}