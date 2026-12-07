package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes7.dex */
public class r implements Cloneable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f117141g = "http://www.w3.org/1999/xhtml";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f117142h = "http://www.w3.org/XML/1998/namespace";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f117143i = "http://www.w3.org/1998/Math/MathML";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f117144j = "http://www.w3.org/2000/svg";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f117145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f117146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q f117147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f117148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i0 f117149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ReentrantLock f117150f;

    public r(p0 p0Var) {
        this.f117148d = false;
        this.f117150f = new ReentrantLock();
        this.f117145a = p0Var;
        this.f117147c = p0Var.g();
        this.f117146b = p.e();
    }

    public static r e() {
        return new r(new m());
    }

    public static org.jsoup.nodes.f i(String str, String str2) {
        m mVar = new m();
        return mVar.q(new StringReader(str), str2, new r(mVar));
    }

    public static org.jsoup.nodes.f j(String str, String str2) {
        org.jsoup.nodes.f fVarV4 = org.jsoup.nodes.f.v4(str2);
        org.jsoup.nodes.o oVarM4 = fVarV4.m4();
        List<org.jsoup.nodes.v> listK = k(str, oVarM4, str2);
        org.jsoup.nodes.v[] vVarArr = (org.jsoup.nodes.v[]) listK.toArray(new org.jsoup.nodes.v[0]);
        for (int length = vVarArr.length - 1; length > 0; length--) {
            vVarArr[length].M0();
        }
        for (org.jsoup.nodes.v vVar : vVarArr) {
            oVarM4.o1(vVar);
        }
        return fVarV4;
    }

    public static List<org.jsoup.nodes.v> k(String str, org.jsoup.nodes.o oVar, String str2) {
        m mVar = new m();
        return mVar.r(new StringReader(str), oVar, str2, new r(mVar));
    }

    public static List<org.jsoup.nodes.v> l(String str, org.jsoup.nodes.o oVar, String str2, p pVar) {
        m mVar = new m();
        r rVar = new r(mVar);
        rVar.f117146b = pVar;
        return mVar.r(new StringReader(str), oVar, str2, rVar);
    }

    public static List<org.jsoup.nodes.v> q(String str, String str2) {
        q0 q0Var = new q0();
        return q0Var.r(new StringReader(str), null, str2, new r(q0Var));
    }

    public static String x(String str, boolean z10) {
        r rVarE = e();
        rVarE.f117145a.k(new StringReader(str), "", rVarE);
        return new n0(rVarE.f117145a).z(z10);
    }

    public static r y() {
        return new r(new q0());
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r clone() {
        return new r(this);
    }

    public String b() {
        return d().f();
    }

    public p c() {
        return this.f117146b;
    }

    public p0 d() {
        return this.f117145a;
    }

    public boolean f() {
        return this.f117146b.c() > 0;
    }

    public boolean g() {
        return this.f117148d;
    }

    public r h() {
        return new r(this);
    }

    public List<org.jsoup.nodes.v> m(Reader reader, org.jsoup.nodes.o oVar, String str) {
        try {
            this.f117150f.lock();
            return this.f117145a.r(reader, oVar, str, this);
        } finally {
            this.f117150f.unlock();
        }
    }

    public List<org.jsoup.nodes.v> n(String str, org.jsoup.nodes.o oVar, String str2) {
        return m(new StringReader(str), oVar, str2);
    }

    public org.jsoup.nodes.f o(Reader reader, String str) {
        try {
            this.f117150f.lock();
            return this.f117145a.q(reader, str, this);
        } finally {
            this.f117150f.unlock();
        }
    }

    public org.jsoup.nodes.f p(String str, String str2) {
        return o(new StringReader(str), str2);
    }

    public r r(int i10) {
        this.f117146b = i10 > 0 ? p.f(i10) : p.e();
        return this;
    }

    public r s(boolean z10) {
        this.f117148d = z10;
        return this;
    }

    public q t() {
        return this.f117147c;
    }

    public r u(q qVar) {
        this.f117147c = qVar;
        return this;
    }

    public r v(i0 i0Var) {
        org.jsoup.helper.k.q(i0Var);
        this.f117149e = new i0(i0Var);
        return this;
    }

    public i0 w() {
        if (this.f117149e == null) {
            this.f117149e = this.f117145a.h();
        }
        return this.f117149e;
    }

    private r(r rVar) {
        this.f117148d = false;
        this.f117150f = new ReentrantLock();
        this.f117145a = rVar.f117145a.m();
        this.f117146b = new p(rVar.f117146b);
        this.f117147c = new q(rVar.f117147c);
        this.f117148d = rVar.f117148d;
    }
}