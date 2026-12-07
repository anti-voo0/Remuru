package net.minidev.json.writer;

import java.io.IOException;
import java.lang.reflect.Type;
import net.minidev.json.parser.ParseException;

/* JADX INFO: compiled from: UpdaterMapper.java */
/* JADX INFO: loaded from: classes7.dex */
public class l<T> extends j<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final T f112533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final j<?> f112534d;

    public l(i iVar, T t10) {
        super(iVar);
        if (t10 == null) {
            throw new NullPointerException("can not update null Object");
        }
        this.f112533c = t10;
        this.f112534d = iVar.a(t10.getClass());
    }

    @Override // net.minidev.json.writer.j
    public void a(Object obj, Object obj2) throws ParseException, IOException {
        this.f112534d.a(obj, obj2);
    }

    @Override // net.minidev.json.writer.j
    public T b(Object obj) {
        T t10 = this.f112533c;
        return t10 != null ? t10 : (T) this.f112534d.b(obj);
    }

    @Override // net.minidev.json.writer.j
    public Object c() {
        T t10 = this.f112533c;
        return t10 != null ? t10 : this.f112534d.c();
    }

    @Override // net.minidev.json.writer.j
    public Object d() {
        T t10 = this.f112533c;
        return t10 != null ? t10 : this.f112534d.d();
    }

    @Override // net.minidev.json.writer.j
    public void g(Object obj, String str, Object obj2) throws ParseException, IOException {
        this.f112534d.g(obj, str, obj2);
    }

    @Override // net.minidev.json.writer.j
    public j<?> h(String str) throws ParseException, IOException {
        return this.f112534d.h(str);
    }

    @Override // net.minidev.json.writer.j
    public j<?> i(String str) throws ParseException, IOException {
        Object objF = this.f112534d.f(this.f112533c, str);
        return objF == null ? this.f112534d.i(str) : new l(this.f112530a, objF, this.f112534d.e(str));
    }

    public l(i iVar, T t10, Type type) {
        super(iVar);
        if (t10 != null) {
            this.f112533c = t10;
            this.f112534d = iVar.c(type);
            return;
        }
        throw new NullPointerException("can not update null Object");
    }
}