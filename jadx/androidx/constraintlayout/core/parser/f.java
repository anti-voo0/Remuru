package androidx.constraintlayout.core.parser;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: CLKey.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static ArrayList<String> f39558i;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        f39558i = arrayList;
        arrayList.add("ConstraintSets");
        f39558i.add("Variables");
        f39558i.add("Generate");
        f39558i.add("Transitions");
        f39558i.add("KeyFrames");
        f39558i.add("KeyAttributes");
        f39558i.add("KeyPositions");
        f39558i.add("KeyCycles");
    }

    public f(char[] cArr) {
        super(cArr);
    }

    public static e B0(String str, e eVar) {
        f fVar = new f(str.toCharArray());
        fVar.f39554b = 0L;
        fVar.E(str.length() - 1);
        fVar.F0(eVar);
        return fVar;
    }

    public static e S(char[] cArr) {
        return new f(cArr);
    }

    public String C0() {
        return e();
    }

    public e D0() {
        if (this.f39550h.size() > 0) {
            return this.f39550h.get(0);
        }
        return null;
    }

    public void F0(e eVar) {
        if (this.f39550h.size() > 0) {
            this.f39550h.set(0, eVar);
        } else {
            this.f39550h.add(eVar);
        }
    }

    @Override // androidx.constraintlayout.core.parser.e
    protected String M(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder(i());
        b(sb2, i10);
        String strE = e();
        if (this.f39550h.size() <= 0) {
            return androidx.camera.core.k.a(strE, ": <> ");
        }
        sb2.append(strE);
        sb2.append(": ");
        if (f39558i.contains(strE)) {
            i11 = 3;
        }
        if (i11 > 0) {
            sb2.append(this.f39550h.get(0).M(i10, i11 - 1));
        } else {
            String strO = this.f39550h.get(0).O();
            if (strO.length() + i10 < e.f39551f) {
                sb2.append(strO);
            } else {
                sb2.append(this.f39550h.get(0).M(i10, i11 - 1));
            }
        }
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.e
    protected String O() {
        if (this.f39550h.size() <= 0) {
            return i() + e() + ": <> ";
        }
        return i() + e() + ": " + this.f39550h.get(0).O();
    }

    @Override // androidx.constraintlayout.core.parser.c, androidx.constraintlayout.core.parser.e
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f) || Objects.equals(C0(), ((f) obj).C0())) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.parser.c, androidx.constraintlayout.core.parser.e
    public int hashCode() {
        return super.hashCode();
    }
}