package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;

/* JADX INFO: compiled from: KeyFrames.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<q> f38708a = new ArrayList<>();

    public void a(q qVar) {
        this.f38708a.add(qVar);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f38708a.isEmpty()) {
            sb2.append("keyFrames:{\n");
            ArrayList<q> arrayList = this.f38708a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                q qVar = arrayList.get(i10);
                i10++;
                sb2.append(qVar.toString());
            }
            sb2.append("},\n");
        }
        return sb2.toString();
    }
}