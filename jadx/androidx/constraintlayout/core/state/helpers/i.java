package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.k;
import java.util.ArrayList;

/* JADX INFO: compiled from: HorizontalChainReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends d {

    /* JADX INFO: compiled from: HorizontalChainReference.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39690a;

        static {
            int[] iArr = new int[k.a.values().length];
            f39690a = iArr;
            try {
                iArr[k.a.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39690a[k.a.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39690a[k.a.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public i(k kVar) {
        super(kVar, k.d.HORIZONTAL_CHAIN);
    }

    @Override // androidx.constraintlayout.core.state.f, androidx.constraintlayout.core.state.a, androidx.constraintlayout.core.state.h
    public void apply() {
        ArrayList<Object> arrayList = this.f39648o0;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            this.f39646m0.f(obj).x();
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
                Object obj3 = this.O;
                if (obj3 != null) {
                    aVarF.D0(obj3).e0(this.f39595m).g0(this.f39601s);
                } else {
                    Object obj4 = this.P;
                    if (obj4 != null) {
                        aVarF.C0(obj4).e0(this.f39595m).g0(this.f39601s);
                    } else {
                        Object obj5 = this.K;
                        if (obj5 != null) {
                            aVarF.D0(obj5).e0(this.f39591k).g0(this.f39599q);
                        } else {
                            Object obj6 = this.L;
                            if (obj6 != null) {
                                aVarF.C0(obj6).e0(this.f39591k).g0(this.f39599q);
                            } else {
                                String string = aVarF.getKey().toString();
                                aVarF.D0(k.f39698o).f0(Float.valueOf(b1(string))).h0(Float.valueOf(a1(string)));
                            }
                        }
                    }
                }
                aVar2 = aVarF;
            }
            if (aVar != null) {
                String string2 = aVar.getKey().toString();
                String string3 = aVarF.getKey().toString();
                aVar.D(aVarF.getKey()).f0(Float.valueOf(Z0(string2))).h0(Float.valueOf(Y0(string2)));
                aVarF.C0(aVar.getKey()).f0(Float.valueOf(b1(string3))).h0(Float.valueOf(a1(string3)));
            }
            float fD1 = d1(obj2.toString());
            if (fD1 != -1.0f) {
                aVarF.v0(fD1);
            }
            aVar = aVarF;
        }
        if (aVar != null) {
            Object obj7 = this.Q;
            if (obj7 != null) {
                aVar.D(obj7).e0(this.f39596n).g0(this.f39602t);
            } else {
                Object obj8 = this.R;
                if (obj8 != null) {
                    aVar.C(obj8).e0(this.f39596n).g0(this.f39602t);
                } else {
                    Object obj9 = this.M;
                    if (obj9 != null) {
                        aVar.D(obj9).e0(this.f39593l).g0(this.f39600r);
                    } else {
                        Object obj10 = this.N;
                        if (obj10 != null) {
                            aVar.C(obj10).e0(this.f39593l).g0(this.f39600r);
                        } else {
                            String string4 = aVar.getKey().toString();
                            aVar.C(k.f39698o).f0(Float.valueOf(Z0(string4))).h0(Float.valueOf(Y0(string4)));
                        }
                    }
                }
            }
        }
        if (aVar2 == null) {
            return;
        }
        float f10 = this.f39656q0;
        if (f10 != 0.5f) {
            aVar2.a0(f10);
        }
        int i12 = a.f39690a[this.f39662w0.ordinal()];
        if (i12 == 1) {
            aVar2.u0(0);
        } else if (i12 == 2) {
            aVar2.u0(1);
        } else {
            if (i12 != 3) {
                return;
            }
            aVar2.u0(2);
        }
    }
}