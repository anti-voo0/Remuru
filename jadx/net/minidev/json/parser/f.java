package net.minidev.json.parser;

import java.io.IOException;
import java.io.Reader;
import net.minidev.json.j;

/* JADX INFO: compiled from: JSONParserReader.java */
/* JADX INFO: loaded from: classes7.dex */
class f extends g {
    private Reader D;

    public f(int i10) {
        super(i10);
    }

    @Override // net.minidev.json.parser.b
    protected void g() throws IOException {
        int i10 = this.D.read();
        this.f112420a = i10 == -1 ? (char) 26 : (char) i10;
        this.f112427h++;
    }

    @Override // net.minidev.json.parser.b
    protected void l() throws ParseException, IOException {
        int i10 = this.D.read();
        if (i10 == -1) {
            throw new ParseException(this.f112427h - 1, 3, "EOF");
        }
        this.f112420a = (char) i10;
    }

    @Override // net.minidev.json.parser.b
    protected void o() throws IOException {
        this.f112424e.a(this.f112420a);
        int i10 = this.D.read();
        if (i10 == -1) {
            this.f112420a = (char) 26;
        } else {
            this.f112420a = (char) i10;
            this.f112427h++;
        }
    }

    public Object v(Reader reader) throws ParseException {
        return w(reader, j.f112374c.f112527b);
    }

    public <T> T w(Reader reader, net.minidev.json.writer.j<T> jVar) throws ParseException {
        this.f112422c = jVar.f112530a;
        this.D = reader;
        return (T) super.e(jVar);
    }
}