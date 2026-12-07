package net.minidev.json.writer;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: DefaultMapperOrdered.java */
/* JADX INFO: loaded from: classes7.dex */
public class g extends j<net.minidev.json.c> {
    protected g(i iVar) {
        super(iVar);
    }

    @Override // net.minidev.json.writer.j
    public void a(Object obj, Object obj2) {
        ((net.minidev.json.a) obj).add(obj2);
    }

    @Override // net.minidev.json.writer.j
    public Object c() {
        return new net.minidev.json.a();
    }

    @Override // net.minidev.json.writer.j
    public Object d() {
        return new LinkedHashMap();
    }

    @Override // net.minidev.json.writer.j
    public void g(Object obj, String str, Object obj2) {
        ((Map) obj).put(str, obj2);
    }

    @Override // net.minidev.json.writer.j
    public j<net.minidev.json.c> h(String str) {
        return this.f112530a.f112528c;
    }

    @Override // net.minidev.json.writer.j
    public j<net.minidev.json.c> i(String str) {
        return this.f112530a.f112528c;
    }
}