package net.minidev.json.writer;

import java.io.IOException;

/* JADX INFO: compiled from: CompessorMapper.java */
/* JADX INFO: loaded from: classes7.dex */
public class d extends j<d> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Appendable f112518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private net.minidev.json.h f112519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f112520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f112521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f112522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f112523h;

    public d(i iVar, Appendable appendable, net.minidev.json.h hVar) {
        this(iVar, appendable, hVar, null);
    }

    private void j() throws IOException {
        if (this.f112521f) {
            this.f112518c.append(',');
        } else {
            this.f112521f = true;
        }
    }

    private void k(Object obj) throws IOException {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.f112523h) {
                return;
            }
            dVar.f112523h = true;
            if (dVar.o()) {
                this.f112518c.append('}');
                this.f112521f = true;
            } else if (dVar.m()) {
                this.f112518c.append(']');
                this.f112521f = true;
            }
        }
    }

    private boolean m() {
        return this.f112520e == Boolean.FALSE;
    }

    private boolean n(Object obj) {
        return obj instanceof d;
    }

    private boolean o() {
        return this.f112520e == Boolean.TRUE;
    }

    private void p(Object obj) throws IOException {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.f112522g) {
                return;
            }
            dVar.f112522g = true;
            if (dVar.o()) {
                this.f112518c.append('{');
                this.f112521f = false;
            } else if (dVar.m()) {
                this.f112518c.append('[');
                this.f112521f = false;
            }
        }
    }

    private void q(String str) throws IOException {
        j();
        if (m()) {
            return;
        }
        if (this.f112519d.i(str)) {
            this.f112518c.append('\"');
            net.minidev.json.j.f(str, this.f112518c, this.f112519d);
            this.f112518c.append('\"');
        } else {
            this.f112518c.append(str);
        }
        this.f112518c.append(':');
    }

    private void r(Object obj) throws IOException {
        if (obj instanceof String) {
            this.f112519d.t(this.f112518c, (String) obj);
        } else if (obj instanceof d) {
            k(obj);
        } else {
            net.minidev.json.j.O(obj, this.f112518c, this.f112519d);
        }
    }

    @Override // net.minidev.json.writer.j
    public void a(Object obj, Object obj2) throws IOException {
        j();
        r(obj2);
    }

    @Override // net.minidev.json.writer.j
    public Object c() {
        this.f112520e = Boolean.FALSE;
        try {
            p(this);
        } catch (Exception unused) {
        }
        return this;
    }

    @Override // net.minidev.json.writer.j
    public Object d() {
        this.f112520e = Boolean.TRUE;
        try {
            p(this);
        } catch (Exception unused) {
        }
        return this;
    }

    @Override // net.minidev.json.writer.j
    public void g(Object obj, String str, Object obj2) throws IOException {
        if (obj2 instanceof d) {
            j();
        } else {
            q(str);
            r(obj2);
        }
    }

    @Override // net.minidev.json.writer.j
    public j<?> h(String str) throws IOException {
        p(this);
        q(str);
        d dVar = new d(this.f112530a, this.f112518c, this.f112519d, Boolean.FALSE);
        p(dVar);
        return dVar;
    }

    @Override // net.minidev.json.writer.j
    public j<?> i(String str) throws IOException {
        p(this);
        q(str);
        d dVar = new d(this.f112530a, this.f112518c, this.f112519d, Boolean.TRUE);
        p(dVar);
        return dVar;
    }

    @Override // net.minidev.json.writer.j
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public d b(Object obj) {
        try {
            k(obj);
        } catch (Exception unused) {
        }
        return this;
    }

    public d(i iVar, Appendable appendable, net.minidev.json.h hVar, Boolean bool) {
        super(iVar);
        this.f112521f = false;
        this.f112522g = false;
        this.f112523h = false;
        this.f112518c = appendable;
        this.f112519d = hVar;
        this.f112520e = bool;
    }
}