package net.minidev.json;

import java.io.IOException;
import net.minidev.json.k;

/* JADX INFO: compiled from: JSONStyle.java */
/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f112356h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f112357i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f112358j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f112359k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f112360l = 16;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h f112361m = new h(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final h f112362n = new h(-1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final h f112363o = new h(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f112364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f112365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f112366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f112367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k.g f112368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k.g f112369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k.h f112370g;

    public h(int i10) {
        boolean z10 = (i10 & 1) == 0;
        this.f112364a = z10;
        boolean z11 = (i10 & 4) == 0;
        this.f112366c = z11;
        boolean z12 = (i10 & 2) == 0;
        this.f112365b = z12;
        this.f112367d = (i10 & 16) > 0;
        k.g gVar = (i10 & 8) > 0 ? k.f112377c : k.f112375a;
        if (z11) {
            this.f112369f = k.f112376b;
        } else {
            this.f112369f = gVar;
        }
        if (z10) {
            this.f112368e = k.f112376b;
        } else {
            this.f112368e = gVar;
        }
        if (z12) {
            this.f112370g = k.f112379e;
        } else {
            this.f112370g = k.f112378d;
        }
    }

    public void a(Appendable appendable) throws IOException {
        appendable.append(',');
    }

    public void b(Appendable appendable) throws IOException {
    }

    public void c(Appendable appendable) throws IOException {
        appendable.append('[');
    }

    public void d(Appendable appendable) throws IOException {
        appendable.append(']');
    }

    public void e(Appendable appendable) throws IOException {
    }

    public void f(String str, Appendable appendable) {
        this.f112370g.a(str, appendable);
    }

    public boolean g() {
        return this.f112367d;
    }

    public boolean h() {
        return false;
    }

    public boolean i(String str) {
        return this.f112368e.a(str);
    }

    public boolean j(String str) {
        return this.f112369f.a(str);
    }

    public void k(Appendable appendable) throws IOException {
    }

    public void l(Appendable appendable) throws IOException {
        appendable.append(':');
    }

    public void m(Appendable appendable) throws IOException {
    }

    public void n(Appendable appendable) throws IOException {
        appendable.append(',');
    }

    public void o(Appendable appendable) throws IOException {
        appendable.append('{');
    }

    public void p(Appendable appendable) throws IOException {
        appendable.append('}');
    }

    public boolean q() {
        return this.f112365b;
    }

    public boolean r() {
        return this.f112364a;
    }

    public boolean s() {
        return this.f112366c;
    }

    public void t(Appendable appendable, String str) throws IOException {
        if (!j(str)) {
            appendable.append(str);
            return;
        }
        appendable.append('\"');
        j.f(str, appendable, this);
        appendable.append('\"');
    }

    public h() {
        this(0);
    }
}