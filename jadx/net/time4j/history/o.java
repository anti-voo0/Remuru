package net.time4j.history;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NewYearStrategy.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final o f113967d = new o(n.BEGIN_OF_JANUARY, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator<o> f113968e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ boolean f113969f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<o> f113970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f113971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f113972c;

    /* JADX INFO: compiled from: NewYearStrategy.java */
    private static class b implements Comparator<o> {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(o oVar, o oVar2) {
            if (oVar.f113972c < oVar2.f113972c) {
                return -1;
            }
            return oVar.f113972c > oVar2.f113972c ? 1 : 0;
        }

        b(a aVar) {
        }
    }

    o(n nVar, int i10) {
        this.f113970a = Collections.EMPTY_LIST;
        this.f113971b = nVar;
        this.f113972c = i10;
    }

    static o e(DataInput dataInput) throws IOException {
        int i10 = dataInput.readInt();
        if (i10 == 0) {
            n nVarValueOf = n.valueOf(dataInput.readUTF());
            int i11 = dataInput.readInt();
            return (i11 == Integer.MAX_VALUE && nVarValueOf == n.BEGIN_OF_JANUARY) ? f113967d : new o(nVarValueOf, i11);
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i12 = 0; i12 < i10; i12++) {
            arrayList.add(new o(n.valueOf(dataInput.readUTF()), dataInput.readInt()));
        }
        return new o(arrayList);
    }

    public o b(o oVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f113970a);
        if (arrayList.isEmpty()) {
            arrayList.add(this);
        }
        if (oVar.f113970a.isEmpty()) {
            arrayList.add(oVar);
        } else {
            arrayList.addAll(oVar.f113970a);
        }
        return new o(arrayList);
    }

    int c(h hVar) {
        int iA = hVar.c().a(hVar.e());
        int size = this.f113970a.size();
        int i10 = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            o oVar = this.f113970a.get(i11);
            if (iA >= i10 && iA < oVar.f113972c) {
                return oVar.f113971b.a(this, hVar);
            }
            i10 = oVar.f113972c;
        }
        return this.f113971b.a(this, hVar);
    }

    h d(j jVar, int i10) {
        return f(jVar, i10).b(jVar, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f113970a.equals(oVar.f113970a) && this.f113971b == oVar.f113971b && this.f113972c == oVar.f113972c) {
                return true;
            }
        }
        return false;
    }

    n f(j jVar, int i10) {
        int iA = jVar.a(i10);
        int size = this.f113970a.size();
        int i11 = Integer.MIN_VALUE;
        n nVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            o oVar = this.f113970a.get(i12);
            if (iA >= i11 && iA < oVar.f113972c) {
                return oVar.f113971b;
            }
            i11 = oVar.f113972c;
            nVar = oVar.f113971b;
        }
        return (iA == i11 && jVar == j.BYZANTINE && nVar == n.BEGIN_OF_SEPTEMBER) ? nVar : this.f113971b;
    }

    void g(DataOutput dataOutput) throws IOException {
        int size = this.f113970a.size();
        dataOutput.writeInt(size);
        if (size == 0) {
            dataOutput.writeUTF(this.f113971b.name());
            dataOutput.writeInt(this.f113972c);
            return;
        }
        for (int i10 = 0; i10 < size; i10++) {
            o oVar = this.f113970a.get(i10);
            dataOutput.writeUTF(oVar.f113971b.name());
            dataOutput.writeInt(oVar.f113972c);
        }
    }

    public int hashCode() {
        return (this.f113971b.hashCode() * 37) + (this.f113970a.hashCode() * 17) + this.f113972c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f113970a.isEmpty()) {
            sb2.append('[');
            sb2.append(this.f113971b);
            if (this.f113972c != Integer.MAX_VALUE) {
                sb2.append("->");
                sb2.append(this.f113972c);
            }
        } else {
            boolean z10 = true;
            for (o oVar : this.f113970a) {
                if (z10) {
                    sb2.append('[');
                    z10 = false;
                } else {
                    sb2.append(',');
                }
                sb2.append(oVar.f113971b);
                sb2.append("->");
                sb2.append(oVar.f113972c);
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    o(List<o> list) {
        Collections.sort(list, f113968e);
        Iterator<o> it = list.iterator();
        o oVar = null;
        while (it.hasNext()) {
            o next = it.next();
            if (oVar == null || next.f113972c != oVar.f113972c) {
                oVar = next;
            } else if (next.f113971b == oVar.f113971b) {
                it.remove();
            } else {
                throw new IllegalArgumentException("Multiple strategies with overlapping validity range: " + list);
            }
        }
        this.f113970a = Collections.unmodifiableList(list);
        this.f113971b = n.BEGIN_OF_JANUARY;
        this.f113972c = Integer.MAX_VALUE;
    }
}