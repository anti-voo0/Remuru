package net.minidev.json.parser;

import net.minidev.json.j;

/* JADX INFO: compiled from: JSONParserString.java */
/* JADX INFO: loaded from: classes7.dex */
class h extends e {
    private String E;

    public h(int i10) {
        super(i10);
    }

    @Override // net.minidev.json.parser.b
    protected void g() {
        int i10 = this.f112427h + 1;
        this.f112427h = i10;
        if (i10 >= this.D) {
            this.f112420a = (char) 26;
        } else {
            this.f112420a = this.E.charAt(i10);
        }
    }

    @Override // net.minidev.json.parser.b
    protected void l() throws ParseException {
        int i10 = this.f112427h + 1;
        this.f112427h = i10;
        if (i10 < this.D) {
            this.f112420a = this.E.charAt(i10);
        } else {
            this.f112420a = (char) 26;
            throw new ParseException(this.f112427h - 1, 3, "EOF");
        }
    }

    @Override // net.minidev.json.parser.b
    protected void o() {
        int i10 = this.f112427h + 1;
        this.f112427h = i10;
        if (i10 >= this.D) {
            this.f112420a = (char) 26;
        } else {
            this.f112420a = this.E.charAt(i10);
        }
    }

    @Override // net.minidev.json.parser.e
    protected void v(int i10, int i11) {
        this.f112426g = this.E.substring(i10, i11);
    }

    @Override // net.minidev.json.parser.e
    protected void w(int i10, int i11) {
        while (i10 < i11 - 1 && Character.isWhitespace(this.E.charAt(i10))) {
            i10++;
        }
        while (true) {
            int i12 = i11 - 1;
            if (i12 <= i10 || !Character.isWhitespace(this.E.charAt(i12))) {
                break;
            } else {
                i11--;
            }
        }
        v(i10, i11);
    }

    @Override // net.minidev.json.parser.e
    protected int x(char c10, int i10) {
        return this.E.indexOf(c10, i10);
    }

    public Object y(String str) throws ParseException {
        return z(str, j.f112374c.f112527b);
    }

    public <T> T z(String str, net.minidev.json.writer.j<T> jVar) throws ParseException {
        this.f112422c = jVar.f112530a;
        this.E = str;
        this.D = str.length();
        return (T) e(jVar);
    }
}