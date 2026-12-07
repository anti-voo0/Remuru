package org.objectweb.asm;

import java.util.Arrays;

/* JADX INFO: compiled from: ConstantDynamic.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f117410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f117411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f117412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object[] f117413d;

    public h(String str, String str2, p pVar, Object... objArr) {
        this.f117410a = str;
        this.f117411b = str2;
        this.f117412c = pVar;
        this.f117413d = objArr;
    }

    public p a() {
        return this.f117412c;
    }

    public Object b(int i10) {
        return this.f117413d[i10];
    }

    public int c() {
        return this.f117413d.length;
    }

    Object[] d() {
        return this.f117413d;
    }

    public String e() {
        return this.f117411b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f117410a.equals(hVar.f117410a) && this.f117411b.equals(hVar.f117411b) && this.f117412c.equals(hVar.f117412c) && Arrays.equals(this.f117413d, hVar.f117413d);
    }

    public String f() {
        return this.f117410a;
    }

    public int g() {
        char cCharAt = this.f117411b.charAt(0);
        return (cCharAt == 'J' || cCharAt == 'D') ? 2 : 1;
    }

    public int hashCode() {
        return ((this.f117410a.hashCode() ^ Integer.rotateLeft(this.f117411b.hashCode(), 8)) ^ Integer.rotateLeft(this.f117412c.hashCode(), 16)) ^ Integer.rotateLeft(Arrays.hashCode(this.f117413d), 24);
    }

    public String toString() {
        return this.f117410a + " : " + this.f117411b + ' ' + this.f117412c + ' ' + Arrays.toString(this.f117413d);
    }
}