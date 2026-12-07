package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;

/* JADX INFO: compiled from: ConstraintSet.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f38645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<c> f38646b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<h> f38647c = new ArrayList<>();

    public d(String str) {
        this.f38645a = str;
    }

    public void a(c cVar) {
        this.f38646b.add(cVar);
    }

    public void b(h hVar) {
        this.f38647c.add(hVar);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(android.support.v4.media.c.a(new StringBuilder(), this.f38645a, ":{\n"));
        int i10 = 0;
        if (!this.f38646b.isEmpty()) {
            ArrayList<c> arrayList = this.f38646b;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                c cVar = arrayList.get(i11);
                i11++;
                sb2.append(cVar.toString());
            }
        }
        if (!this.f38647c.isEmpty()) {
            ArrayList<h> arrayList2 = this.f38647c;
            int size2 = arrayList2.size();
            while (i10 < size2) {
                h hVar = arrayList2.get(i10);
                i10++;
                sb2.append(hVar.toString());
            }
        }
        sb2.append("},\n");
        return sb2.toString();
    }
}