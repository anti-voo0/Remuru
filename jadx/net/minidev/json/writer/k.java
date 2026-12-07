package net.minidev.json.writer;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import net.minidev.json.parser.ParseException;

/* JADX INFO: compiled from: MapperRemapped.java */
/* JADX INFO: loaded from: classes7.dex */
public class k<T> extends j<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, String> f112531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j<T> f112532d;

    public k(j<T> jVar) {
        super(jVar.f112530a);
        this.f112532d = jVar;
        this.f112531c = new HashMap();
    }

    private String j(String str) {
        String str2 = this.f112531c.get(str);
        return str2 != null ? str2 : str;
    }

    @Override // net.minidev.json.writer.j
    public Object d() {
        return this.f112532d.d();
    }

    @Override // net.minidev.json.writer.j
    public Type e(String str) {
        return this.f112532d.e(j(str));
    }

    @Override // net.minidev.json.writer.j
    public Object f(Object obj, String str) {
        return this.f112532d.f(obj, j(str));
    }

    @Override // net.minidev.json.writer.j
    public void g(Object obj, String str, Object obj2) throws ParseException, IOException {
        this.f112532d.g(obj, j(str), obj2);
    }

    @Override // net.minidev.json.writer.j
    public j<?> h(String str) throws ParseException, IOException {
        return this.f112532d.h(j(str));
    }

    @Override // net.minidev.json.writer.j
    public j<?> i(String str) throws ParseException, IOException {
        return this.f112532d.i(j(str));
    }

    public void k(String str, String str2) {
        this.f112531c.put(str, str2);
    }
}