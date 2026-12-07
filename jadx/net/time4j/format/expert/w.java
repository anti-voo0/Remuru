package net.time4j.format.expert;

import java.text.ParsePosition;

/* JADX INFO: compiled from: ParseLog.java */
/* JADX INFO: loaded from: classes7.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ParsePosition f113800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f113801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private net.time4j.engine.r<?> f113802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f113803d;

    public w() {
        this(0);
    }

    void a() {
        this.f113800a.setErrorIndex(-1);
        this.f113801b = "";
    }

    void b() {
        this.f113803d = false;
    }

    public int c() {
        return this.f113800a.getErrorIndex();
    }

    public String d() {
        return this.f113801b;
    }

    ParsePosition e() {
        return this.f113800a;
    }

    public int f() {
        return this.f113800a.getIndex();
    }

    public net.time4j.engine.r<?> g() {
        if (this.f113802c == null) {
            this.f113802c = new z(0, false);
        }
        return this.f113802c;
    }

    net.time4j.engine.r<?> h() {
        return this.f113802c;
    }

    public boolean i() {
        return this.f113800a.getErrorIndex() != -1;
    }

    boolean j() {
        return this.f113803d;
    }

    public void k() {
        this.f113800a.setIndex(0);
        this.f113800a.setErrorIndex(-1);
        this.f113801b = "";
        this.f113803d = false;
        this.f113802c = null;
    }

    public void l(int i10, String str) {
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Undefined error index: ", i10));
        }
        if (str == null || str.isEmpty()) {
            str = android.support.v4.media.a.a("Error occurred at position: ", i10);
        }
        this.f113801b = str;
        this.f113800a.setErrorIndex(i10);
    }

    public void m(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Undefined position: ", i10));
        }
        this.f113800a.setIndex(i10);
    }

    void n(net.time4j.engine.r<?> rVar) {
        this.f113802c = rVar;
    }

    public void o() {
        if (!i()) {
            this.f113801b = "Warning state active.";
            this.f113800a.setErrorIndex(f());
        }
        this.f113803d = true;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "[position=");
        sbA.append(f());
        sbA.append(", error-index=");
        sbA.append(c());
        sbA.append(", error-message=\"");
        sbA.append(this.f113801b);
        sbA.append('\"');
        if (this.f113803d) {
            sbA.append(", warning-active");
        }
        if (this.f113802c != null) {
            sbA.append(", raw-values=");
            sbA.append(this.f113802c);
        }
        sbA.append(']');
        return sbA.toString();
    }

    public w(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Undefined: ", i10));
        }
        this.f113800a = new ParsePosition(i10);
        this.f113801b = "";
        this.f113802c = null;
        this.f113803d = false;
    }

    w(ParsePosition parsePosition) {
        if (parsePosition.getIndex() >= 0) {
            parsePosition.setErrorIndex(-1);
            this.f113800a = parsePosition;
            this.f113801b = "";
            this.f113802c = null;
            this.f113803d = false;
            return;
        }
        throw new IllegalArgumentException("Undefined position: " + parsePosition.getIndex());
    }
}