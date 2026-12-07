package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: LensFacingCameraFilter.java */
/* JADX INFO: loaded from: classes.dex */
public class y1 implements androidx.camera.core.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4956b;

    public y1(int i10) {
        this.f4956b = i10;
    }

    @Override // androidx.camera.core.u
    @androidx.annotation.o0
    public List<androidx.camera.core.v> b(@androidx.annotation.o0 List<androidx.camera.core.v> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.v vVar : list) {
            androidx.core.util.t.b(vVar instanceof h0, "The camera info doesn't contain internal implementation.");
            if (vVar.l() == this.f4956b) {
                arrayList.add(vVar);
            }
        }
        return arrayList;
    }

    public int c() {
        return this.f4956b;
    }
}