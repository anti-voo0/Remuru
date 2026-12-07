package net.minidev.json.parser;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import net.minidev.json.writer.j;

/* JADX INFO: compiled from: JSONParserInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
class d extends f {
    public d(int i10) {
        super(i10);
    }

    public Object x(InputStream inputStream) throws ParseException, UnsupportedEncodingException {
        return super.v(new InputStreamReader(inputStream, "utf8"));
    }

    public <T> T y(InputStream inputStream, j<T> jVar) throws ParseException, UnsupportedEncodingException {
        return (T) super.w(new InputStreamReader(inputStream, "utf8"), jVar);
    }
}