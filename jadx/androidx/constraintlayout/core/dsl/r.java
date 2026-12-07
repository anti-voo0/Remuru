package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;

/* JADX INFO: compiled from: MotionScene.java */
/* JADX INFO: loaded from: classes2.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<u> f38725a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<d> f38726b = new ArrayList<>();

    public void a(d dVar) {
        this.f38726b.add(dVar);
    }

    public void b(u uVar) {
        this.f38725a.add(uVar);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("{\n");
        int i10 = 0;
        if (!this.f38725a.isEmpty()) {
            sb2.append("Transitions:{\n");
            ArrayList<u> arrayList = this.f38725a;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                u uVar = arrayList.get(i11);
                i11++;
                sb2.append(uVar.toString());
            }
            sb2.append("},\n");
        }
        if (!this.f38726b.isEmpty()) {
            sb2.append("ConstraintSets:{\n");
            ArrayList<d> arrayList2 = this.f38726b;
            int size2 = arrayList2.size();
            while (i10 < size2) {
                d dVar = arrayList2.get(i10);
                i10++;
                sb2.append(dVar.toString());
            }
            sb2.append("},\n");
        }
        sb2.append("}\n");
        return sb2.toString();
    }
}