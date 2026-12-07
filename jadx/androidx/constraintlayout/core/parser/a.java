package androidx.constraintlayout.core.parser;

import java.util.ArrayList;

/* JADX INFO: compiled from: CLArray.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends c {
    public a(char[] cArr) {
        super(cArr);
    }

    public static e S(char[] cArr) {
        return new a(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.e
    protected String M(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        String strO = O();
        if (i11 > 0 || strO.length() + i10 >= e.f39551f) {
            sb2.append("[\n");
            ArrayList<e> arrayList = this.f39550h;
            int size = arrayList.size();
            boolean z10 = true;
            int i12 = 0;
            while (i12 < size) {
                e eVar = arrayList.get(i12);
                i12++;
                e eVar2 = eVar;
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append(",\n");
                }
                b(sb2, e.f39552g + i10);
                sb2.append(eVar2.M(e.f39552g + i10, i11 - 1));
            }
            sb2.append("\n");
            b(sb2, i10);
            sb2.append("]");
        } else {
            sb2.append(strO);
        }
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.e
    protected String O() {
        StringBuilder sb2 = new StringBuilder(android.support.v4.media.c.a(new StringBuilder(), i(), "["));
        boolean z10 = true;
        for (int i10 = 0; i10 < this.f39550h.size(); i10++) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(this.f39550h.get(i10).O());
        }
        return ((Object) sb2) + "]";
    }
}