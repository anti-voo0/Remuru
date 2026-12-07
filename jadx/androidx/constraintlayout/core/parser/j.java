package androidx.constraintlayout.core.parser;

import androidx.annotation.o0;

/* JADX INFO: compiled from: CLString.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends e {
    public j(char[] cArr) {
        super(cArr);
    }

    public static e Q(char[] cArr) {
        return new j(cArr);
    }

    @o0
    public static j S(@o0 String str) {
        j jVar = new j(str.toCharArray());
        jVar.f39554b = 0L;
        jVar.E(str.length() - 1);
        return jVar;
    }

    @Override // androidx.constraintlayout.core.parser.e
    protected String M(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        b(sb2, i10);
        sb2.append("'");
        sb2.append(e());
        sb2.append("'");
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.e
    protected String O() {
        return "'" + e() + "'";
    }

    @Override // androidx.constraintlayout.core.parser.e
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof j) && e().equals(((j) obj).e())) {
            return true;
        }
        return super.equals(obj);
    }

    @Override // androidx.constraintlayout.core.parser.e
    public int hashCode() {
        return super.hashCode();
    }
}