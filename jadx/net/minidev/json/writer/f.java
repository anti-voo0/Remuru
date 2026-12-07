package net.minidev.json.writer;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DefaultMapperCollection.java */
/* JADX INFO: loaded from: classes7.dex */
public class f<T> extends j<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Class<T> f112524c;

    public f(i iVar, Class<T> cls) {
        super(iVar);
        this.f112524c = cls;
    }

    @Override // net.minidev.json.writer.j
    public void a(Object obj, Object obj2) {
        ((List) obj).add(obj2);
    }

    @Override // net.minidev.json.writer.j
    public Object c() {
        try {
            return this.f112524c.getConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // net.minidev.json.writer.j
    public Object d() {
        try {
            return this.f112524c.getConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // net.minidev.json.writer.j
    public void g(Object obj, String str, Object obj2) {
        ((Map) obj).put(str, obj2);
    }

    @Override // net.minidev.json.writer.j
    public j<T> h(String str) {
        return this;
    }

    @Override // net.minidev.json.writer.j
    public j<T> i(String str) {
        return this;
    }
}