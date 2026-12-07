package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.k;
import java.util.ArrayList;

/* JADX INFO: compiled from: VerticalChainReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends d {

    /* JADX INFO: compiled from: VerticalChainReference.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39691a;

        static {
            int[] iArr = new int[k.a.values().length];
            f39691a = iArr;
            try {
                iArr[k.a.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39691a[k.a.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39691a[k.a.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(k kVar) {
        super(kVar, k.d.VERTICAL_CHAIN);
    }

    @Override // androidx.constraintlayout.core.state.f, androidx.constraintlayout.core.state.a, androidx.constraintlayout.core.state.h
    public void apply() {
        ArrayList<Object> arrayList = this.f39648o0;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            this.f39646m0.f(obj).y();
        }
        ArrayList<Object> arrayList2 = this.f39648o0;
        int size2 = arrayList2.size();
        androidx.constraintlayout.core.state.a aVar = null;
        int i11 = 0;
        androidx.constraintlayout.core.state.a aVar2 = null;
        while (i11 < size2) {
            Object obj2 = arrayList2.get(i11);
            i11++;
            androidx.constraintlayout.core.state.a aVarF = this.f39646m0.f(obj2);
            if (aVar2 == null) {
                Object obj3 = this.S;
                if (obj3 != null) {
                    aVarF.H0(obj3).e0(this.f39597o).g0(this.f39603u);
                } else {
                    Object obj4 = this.T;
                    if (obj4 != null) {
                        aVarF.G0(obj4).e0(this.f39597o).g0(this.f39603u);
                    } else {
                        String string = aVarF.getKey().toString();
                        aVarF.H0(k.f39698o).f0(Float.valueOf(b1(string))).h0(Float.valueOf(a1(string)));
                    }
                }
                aVar2 = aVarF;
            }
            if (aVar != null) {
                String string2 = aVar.getKey().toString();
                String string3 = aVarF.getKey().toString();
                aVar.r(aVarF.getKey()).f0(Float.valueOf(Z0(string2))).h0(Float.valueOf(Y0(string2)));
                aVarF.G0(aVar.getKey()).f0(Float.valueOf(b1(string3))).h0(Float.valueOf(a1(string3)));
            }
            float fD1 = d1(obj2.toString());
            if (fD1 != -1.0f) {
                aVarF.y0(fD1);
            }
            aVar = aVarF;
        }
        if (aVar != null) {
            Object obj5 = this.V;
            if (obj5 != null) {
                aVar.r(obj5).e0(this.f39598p).g0(this.f39604v);
            } else {
                Object obj6 = this.W;
                if (obj6 != null) {
                    aVar.q(obj6).e0(this.f39598p).g0(this.f39604v);
                } else {
                    String string4 = aVar.getKey().toString();
                    aVar.q(k.f39698o).f0(Float.valueOf(Z0(string4))).h0(Float.valueOf(Y0(string4)));
                }
            }
        }
        if (aVar2 == null) {
            return;
        }
        float f10 = this.f39656q0;
        if (f10 != 0.5f) {
            aVar2.M0(f10);
        }
        int i12 = a.f39691a[this.f39662w0.ordinal()];
        if (i12 == 1) {
            aVar2.x0(0);
        } else if (i12 == 2) {
            aVar2.x0(1);
        } else {
            if (i12 != 3) {
                return;
            }
            aVar2.x0(2);
        }
    }
}