package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.k;
import java.util.ArrayList;

/* JADX INFO: compiled from: AlignVerticallyReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends androidx.constraintlayout.core.state.f {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f39651q0;

    public b(k kVar) {
        super(kVar, k.d.ALIGN_VERTICALLY);
        this.f39651q0 = 0.5f;
    }

    @Override // androidx.constraintlayout.core.state.f, androidx.constraintlayout.core.state.a, androidx.constraintlayout.core.state.h
    public void apply() {
        ArrayList arrayList = this.f39648o0;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            androidx.constraintlayout.core.state.a aVarF = this.f39646m0.f(obj);
            aVarF.y();
            Object obj2 = this.S;
            if (obj2 != null) {
                aVarF.H0(obj2);
            } else {
                Object obj3 = this.T;
                if (obj3 != null) {
                    aVarF.G0(obj3);
                } else {
                    aVarF.H0(k.f39698o);
                }
            }
            Object obj4 = this.V;
            if (obj4 != null) {
                aVarF.r(obj4);
            } else {
                Object obj5 = this.W;
                if (obj5 != null) {
                    aVarF.q(obj5);
                } else {
                    aVarF.q(k.f39698o);
                }
            }
            float f10 = this.f39651q0;
            if (f10 != 0.5f) {
                aVarF.M0(f10);
            }
        }
    }
}