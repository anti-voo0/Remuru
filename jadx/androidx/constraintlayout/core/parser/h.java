package androidx.constraintlayout.core.parser;

import androidx.annotation.o0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: CLObject.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends c implements Iterable<f> {

    /* JADX INFO: compiled from: CLObject.java */
    private static class a implements Iterator<f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        h f39560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f39561b = 0;

        a(h hVar) {
            this.f39560a = hVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f next() {
            f fVar = (f) this.f39560a.f39550h.get(this.f39561b);
            this.f39561b++;
            return fVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f39561b < this.f39560a.size();
        }
    }

    public h(char[] cArr) {
        super(cArr);
    }

    public static h B0(char[] cArr) {
        return new h(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.c, androidx.constraintlayout.core.parser.e
    @o0
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public h clone() {
        return (h) super.clone();
    }

    public String D0() {
        return M(0, 0);
    }

    @Override // androidx.constraintlayout.core.parser.e
    public String M(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder(i());
        sb2.append("{\n");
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
            sb2.append(eVar2.M(e.f39552g + i10, i11 - 1));
        }
        sb2.append("\n");
        b(sb2, i10);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.parser.e
    public String O() {
        StringBuilder sb2 = new StringBuilder(android.support.v4.media.c.a(new StringBuilder(), i(), "{ "));
        ArrayList<e> arrayList = this.f39550h;
        int size = arrayList.size();
        boolean z10 = true;
        int i10 = 0;
        while (i10 < size) {
            e eVar = arrayList.get(i10);
            i10++;
            e eVar2 = eVar;
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(eVar2.O());
        }
        sb2.append(" }");
        return sb2.toString();
    }

    @Override // java.lang.Iterable
    public Iterator<f> iterator() {
        return new a(this);
    }
}