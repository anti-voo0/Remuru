package net.minidev.json.parser;

import java.io.IOException;

/* JADX INFO: compiled from: JSONParserStream.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class g extends b {
    public g(int i10) {
        super(i10);
    }

    @Override // net.minidev.json.parser.b
    protected void k(boolean[] zArr) throws IOException {
        this.f112424e.c();
        t(zArr);
        this.f112426g = this.f112424e.toString().trim();
    }

    @Override // net.minidev.json.parser.b
    protected Object m(boolean[] zArr) throws ParseException, IOException {
        this.f112424e.c();
        this.f112424e.a(this.f112420a);
        g();
        s();
        char c10 = this.f112420a;
        if (c10 != '.' && c10 != 'E' && c10 != 'e') {
            u();
            char c11 = this.f112420a;
            if (c11 < 0 || c11 >= '~' || zArr[c11] || c11 == 26) {
                String strTrim = this.f112424e.toString().trim();
                this.f112426g = strTrim;
                return f(strTrim);
            }
            t(zArr);
            String strTrim2 = this.f112424e.toString().trim();
            this.f112426g = strTrim2;
            if (this.f112430k) {
                return strTrim2;
            }
            throw new ParseException(this.f112427h, 1, this.f112426g);
        }
        if (c10 == '.') {
            this.f112424e.a(c10);
            g();
            s();
        }
        char c12 = this.f112420a;
        if (c12 != 'E' && c12 != 'e') {
            u();
            char c13 = this.f112420a;
            if (c13 < 0 || c13 >= '~' || zArr[c13] || c13 == 26) {
                this.f112426g = this.f112424e.toString().trim();
                return d();
            }
            t(zArr);
            String strTrim3 = this.f112424e.toString().trim();
            this.f112426g = strTrim3;
            if (this.f112430k) {
                return strTrim3;
            }
            throw new ParseException(this.f112427h, 1, this.f112426g);
        }
        this.f112424e.a('E');
        g();
        char c14 = this.f112420a;
        if (c14 != '+' && c14 != '-' && (c14 < '0' || c14 > '9')) {
            t(zArr);
            this.f112426g = this.f112424e.toString().trim();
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
            this.f112426g = this.f112424e.toString().trim();
            return d();
        }
        t(zArr);
        String strTrim4 = this.f112424e.toString().trim();
        this.f112426g = strTrim4;
        if (this.f112430k) {
            return strTrim4;
        }
        throw new ParseException(this.f112427h, 1, this.f112426g);
    }

    @Override // net.minidev.json.parser.b
    protected void p() throws ParseException, IOException {
        if (this.f112431l || this.f112420a != '\'') {
            this.f112424e.c();
            q();
        } else {
            if (!this.f112430k) {
                throw new ParseException(this.f112427h, 0, Character.valueOf(this.f112420a));
            }
            k(b.f112418y);
        }
    }
}