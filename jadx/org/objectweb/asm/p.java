package org.objectweb.asm;

import androidx.compose.foundation.layout.bc;

/* JADX INFO: compiled from: Handle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f117536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f117537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f117538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f117539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f117540e;

    @Deprecated
    public p(int i10, String str, String str2, String str3) {
        this(i10, str, str2, str3, i10 == 9);
    }

    public String a() {
        return this.f117539d;
    }

    public String b() {
        return this.f117538c;
    }

    public String c() {
        return this.f117537b;
    }

    public int d() {
        return this.f117536a;
    }

    public boolean e() {
        return this.f117540e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f117536a == pVar.f117536a && this.f117540e == pVar.f117540e && this.f117537b.equals(pVar.f117537b) && this.f117538c.equals(pVar.f117538c) && this.f117539d.equals(pVar.f117539d);
    }

    public int hashCode() {
        return (this.f117539d.hashCode() * this.f117538c.hashCode() * this.f117537b.hashCode()) + this.f117536a + (this.f117540e ? 64 : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f117537b);
        sb2.append('.');
        sb2.append(this.f117538c);
        sb2.append(this.f117539d);
        sb2.append(" (");
        sb2.append(this.f117536a);
        return bc.a(sb2, this.f117540e ? " itf" : "", ')');
    }

    public p(int i10, String str, String str2, String str3, boolean z10) {
        this.f117536a = i10;
        this.f117537b = str;
        this.f117538c = str2;
        this.f117539d = str3;
        this.f117540e = z10;
    }
}