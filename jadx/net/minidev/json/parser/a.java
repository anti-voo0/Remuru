package net.minidev.json.parser;

import java.io.InputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import net.minidev.json.j;

/* JADX INFO: compiled from: JSONParser.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f112392f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f112393g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f112394h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f112395i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f112396j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f112397k = 32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f112398l = 64;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f112399m = 128;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f112400n = 256;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f112401o = 512;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f112402p = 1024;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f112403q = 2048;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f112404r = 4096;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f112405s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f112406t = 656;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f112407u = 4032;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f112408v = 1168;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f112409w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f112410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f112411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f112412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f112413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f112414e;

    static {
        f112409w = System.getProperty("JSON_SMART_SIMPLE") != null ? f112407u : -1;
    }

    public a() {
        this.f112410a = f112409w;
    }

    private d a() {
        if (this.f112411b == null) {
            this.f112411b = new d(this.f112410a);
        }
        return this.f112411b;
    }

    private c b() {
        if (this.f112412c == null) {
            this.f112412c = new c(this.f112410a);
        }
        return this.f112412c;
    }

    private f c() {
        if (this.f112413d == null) {
            this.f112413d = new f(this.f112410a);
        }
        return this.f112413d;
    }

    private h d() {
        if (this.f112414e == null) {
            this.f112414e = new h(this.f112410a);
        }
        return this.f112414e;
    }

    public Object e(InputStream inputStream) throws ParseException, UnsupportedEncodingException {
        return a().x(inputStream);
    }

    public <T> T f(InputStream inputStream, Class<T> cls) throws ParseException, UnsupportedEncodingException {
        return (T) a().y(inputStream, j.f112374c.a(cls));
    }

    public <T> T g(InputStream inputStream, net.minidev.json.writer.j<T> jVar) throws ParseException, UnsupportedEncodingException {
        return (T) a().y(inputStream, jVar);
    }

    public Object h(Reader reader) throws ParseException {
        return c().v(reader);
    }

    public <T> T i(Reader reader, Class<T> cls) throws ParseException {
        return (T) c().w(reader, j.f112374c.a(cls));
    }

    public <T> T j(Reader reader, net.minidev.json.writer.j<T> jVar) throws ParseException {
        return (T) c().w(reader, jVar);
    }

    public Object k(String str) throws ParseException {
        return d().y(str);
    }

    public <T> T l(String str, Class<T> cls) throws ParseException {
        return (T) d().z(str, j.f112374c.a(cls));
    }

    public <T> T m(String str, net.minidev.json.writer.j<T> jVar) throws ParseException {
        return (T) d().z(str, jVar);
    }

    public Object n(byte[] bArr) throws ParseException {
        return b().y(bArr);
    }

    public <T> T o(byte[] bArr, Class<T> cls) throws ParseException {
        return (T) b().z(bArr, j.f112374c.a(cls));
    }

    public <T> T p(byte[] bArr, net.minidev.json.writer.j<T> jVar) throws ParseException {
        return (T) b().z(bArr, jVar);
    }

    public a(int i10) {
        this.f112410a = i10;
    }
}