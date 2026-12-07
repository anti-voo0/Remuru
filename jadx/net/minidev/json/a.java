package net.minidev.json;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: JSONArray.java */
/* JADX INFO: loaded from: classes7.dex */
public class a extends ArrayList<Object> implements List<Object>, c, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f112344a = 9106884089231309568L;

    public a() {
    }

    public static String l(List<? extends Object> list) {
        return m(list, j.f112372a);
    }

    public static String m(List<? extends Object> list, h hVar) {
        StringBuilder sb2 = new StringBuilder();
        try {
            o(list, sb2, hVar);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public static void o(Iterable<? extends Object> iterable, Appendable appendable, h hVar) throws IOException {
        if (iterable == null) {
            appendable.append("null");
        } else {
            net.minidev.json.reader.e.f112448g.a(iterable, appendable, hVar);
        }
    }

    public static void q(List<? extends Object> list, Appendable appendable) throws IOException {
        o(list, appendable, j.f112372a);
    }

    @Override // net.minidev.json.f
    public void b(Appendable appendable) throws IOException {
        o(this, appendable, j.f112372a);
    }

    @Override // net.minidev.json.c
    public String c(h hVar) {
        return m(this, hVar);
    }

    @Override // net.minidev.json.b
    public String e() {
        return m(this, j.f112372a);
    }

    public a f(Object obj) {
        add(obj);
        return this;
    }

    @Override // net.minidev.json.g
    public void i(Appendable appendable, h hVar) throws IOException {
        o(this, appendable, hVar);
    }

    public void j(Object obj) {
        e.j(this, obj);
    }

    public String n(h hVar) {
        return c(hVar);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return e();
    }

    public a(int i10) {
        super(i10);
    }
}