package net.minidev.json.parser;

import java.nio.charset.StandardCharsets;
import net.minidev.json.j;

/* JADX INFO: compiled from: JSONParserByteArray.java */
/* JADX INFO: loaded from: classes7.dex */
class c extends e {
    private byte[] E;

    public c(int i10) {
        super(i10);
    }

    @Override // net.minidev.json.parser.b
    protected void g() {
        int i10 = this.f112427h + 1;
        this.f112427h = i10;
        if (i10 >= this.D) {
            this.f112420a = (char) 26;
        } else {
            this.f112420a = (char) this.E[i10];
        }
    }

    @Override // net.minidev.json.parser.b
    protected void l() throws ParseException {
        int i10 = this.f112427h + 1;
        this.f112427h = i10;
        if (i10 < this.D) {
            this.f112420a = (char) this.E[i10];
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
            this.f112420a = (char) this.E[i10];
        }
    }

    @Override // net.minidev.json.parser.e
    protected void v(int i10, int i11) {
        this.f112426g = new String(this.E, i10, i11 - i10, StandardCharsets.UTF_8);
    }

    @Override // net.minidev.json.parser.e
    protected void w(int i10, int i11) {
        byte[] bArr = this.E;
        while (i10 < i11 && bArr[i10] <= 32) {
            i10++;
        }
        while (i10 < i11 && bArr[i11 - 1] <= 32) {
            i11--;
        }
        this.f112426g = new String(this.E, i10, i11 - i10, StandardCharsets.UTF_8);
    }

    @Override // net.minidev.json.parser.e
    protected int x(char c10, int i10) {
        while (i10 < this.D) {
            if (this.E[i10] == ((byte) c10)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public Object y(byte[] bArr) throws ParseException {
        return z(bArr, j.f112374c.f112527b);
    }

    public <T> T z(byte[] bArr, net.minidev.json.writer.j<T> jVar) throws ParseException {
        this.f112422c = jVar.f112530a;
        this.E = bArr;
        this.D = bArr.length;
        return (T) e(jVar);
    }
}