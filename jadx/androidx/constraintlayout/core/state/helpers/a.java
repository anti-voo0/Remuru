package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.k;
import java.util.ArrayList;

/* JADX INFO: compiled from: AlignHorizontallyReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends androidx.constraintlayout.core.state.f {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f39650q0;

    public a(k kVar) {
        super(kVar, k.d.ALIGN_VERTICALLY);
        this.f39650q0 = 0.5f;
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
            aVarF.x();
            Object obj2 = this.O;
            if (obj2 != null) {
                aVarF.D0(obj2);
            } else {
                Object obj3 = this.P;
                if (obj3 != null) {
                    aVarF.C0(obj3);
                } else {
                    aVarF.D0(k.f39698o);
                }
            }
            Object obj4 = this.Q;
            if (obj4 != null) {
                aVarF.D(obj4);
            } else {
                Object obj5 = this.R;
                if (obj5 != null) {
                    aVarF.C(obj5);
                } else {
                    aVarF.C(k.f39698o);
                }
            }
            float f10 = this.f39650q0;
            if (f10 != 0.5f) {
                aVarF.a0(f10);
            }
        }
    }
}