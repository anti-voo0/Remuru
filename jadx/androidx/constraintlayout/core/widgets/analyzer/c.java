package androidx.constraintlayout.core.widgets.analyzer;

import androidx.compose.runtime.l2;
import androidx.constraintlayout.core.widgets.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: ChainRun.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList<p> f39856k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f39857l;

    public c(androidx.constraintlayout.core.widgets.e eVar, int i10) {
        super(eVar);
        this.f39856k = new ArrayList<>();
        this.f39928f = i10;
        u();
    }

    private void u() {
        androidx.constraintlayout.core.widgets.e eVar;
        androidx.constraintlayout.core.widgets.e eVar2 = this.f39924b;
        androidx.constraintlayout.core.widgets.e eVarV = eVar2.V(this.f39928f);
        while (true) {
            androidx.constraintlayout.core.widgets.e eVar3 = eVarV;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            } else {
                eVarV = eVar2.V(this.f39928f);
            }
        }
        this.f39924b = eVar;
        this.f39856k.add(eVar.a0(this.f39928f));
        androidx.constraintlayout.core.widgets.e eVarR = eVar.R(this.f39928f);
        while (eVarR != null) {
            this.f39856k.add(eVarR.a0(this.f39928f));
            eVarR = eVarR.R(this.f39928f);
        }
        ArrayList<p> arrayList = this.f39856k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            p pVar = arrayList.get(i10);
            i10++;
            p pVar2 = pVar;
            int i11 = this.f39928f;
            if (i11 == 0) {
                pVar2.f39924b.f39999c = this;
            } else if (i11 == 1) {
                pVar2.f39924b.f40001d = this;
            }
        }
        if (this.f39928f == 0 && ((androidx.constraintlayout.core.widgets.f) this.f39924b.U()).P2() && this.f39856k.size() > 1) {
            this.f39924b = ((p) l2.a(this.f39856k, 1)).f39924b;
        }
        this.f39857l = this.f39928f == 0 ? this.f39924b.G() : this.f39924b.i0();
    }

    private androidx.constraintlayout.core.widgets.e v() {
        for (int i10 = 0; i10 < this.f39856k.size(); i10++) {
            p pVar = this.f39856k.get(i10);
            if (pVar.f39924b.l0() != 8) {
                return pVar.f39924b;
            }
        }
        return null;
    }

    private androidx.constraintlayout.core.widgets.e w() {
        for (int size = this.f39856k.size() - 1; size >= 0; size--) {
            p pVar = this.f39856k.get(size);
            if (pVar.f39924b.l0() != 8) {
                return pVar.f39924b;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0160  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.p, androidx.constraintlayout.core.widgets.analyzer.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        float f11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f12;
        int i16;
        int i17;
        float f13;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z11;
        if (this.f39930h.f39878j && this.f39931i.f39878j) {
            androidx.constraintlayout.core.widgets.e eVarU = this.f39924b.U();
            boolean zP2 = eVarU instanceof androidx.constraintlayout.core.widgets.f ? ((androidx.constraintlayout.core.widgets.f) eVarU).P2() : false;
            int i22 = this.f39931i.f39875g - this.f39930h.f39875g;
            int size = this.f39856k.size();
            int i23 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i23 >= size) {
                    i23 = -1;
                    break;
                } else if (this.f39856k.get(i23).f39924b.l0() != 8) {
                    break;
                } else {
                    i23++;
                }
            }
            int i24 = size - 1;
            int i25 = i24;
            while (true) {
                if (i25 < 0) {
                    break;
                }
                if (this.f39856k.get(i25).f39924b.l0() != 8) {
                    i10 = i25;
                    break;
                }
                i25--;
            }
            int i26 = 0;
            while (i26 < 2) {
                int i27 = 0;
                i13 = 0;
                i14 = 0;
                int i28 = 0;
                f11 = 0.0f;
                while (i27 < size) {
                    p pVar = this.f39856k.get(i27);
                    if (pVar.f39924b.l0() == i11) {
                        z11 = zP2;
                    } else {
                        i28++;
                        if (i27 > 0 && i27 >= i23) {
                            i13 += pVar.f39930h.f39874f;
                        }
                        g gVar = pVar.f39927e;
                        int i29 = gVar.f39875g;
                        boolean z12 = pVar.f39926d != e.b.MATCH_CONSTRAINT;
                        if (z12) {
                            int i30 = this.f39928f;
                            if (i30 == 0 && !pVar.f39924b.f40003e.f39927e.f39878j) {
                                return;
                            }
                            if (i30 == 1 && !pVar.f39924b.f40005f.f39927e.f39878j) {
                                return;
                            } else {
                                z11 = zP2;
                            }
                        } else {
                            z11 = zP2;
                            if (pVar.f39923a == 1 && i26 == 0) {
                                i29 = gVar.f39881m;
                                i14++;
                            } else if (gVar.f39878j) {
                            }
                            z12 = true;
                        }
                        if (z12) {
                            i13 += i29;
                        } else {
                            i14++;
                            float f14 = pVar.f39924b.N0[this.f39928f];
                            if (f14 >= 0.0f) {
                                f11 += f14;
                            }
                        }
                        if (i27 < i24 && i27 < i10) {
                            i13 += -pVar.f39931i.f39874f;
                        }
                    }
                    i27++;
                    zP2 = z11;
                    i11 = 8;
                }
                z10 = zP2;
                f10 = 0.0f;
                if (i13 < i22 || i14 == 0) {
                    i12 = i28;
                    break;
                } else {
                    i26++;
                    zP2 = z10;
                    i11 = 8;
                }
            }
            z10 = zP2;
            f10 = 0.0f;
            f11 = 0.0f;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            int i31 = this.f39930h.f39875g;
            if (z10) {
                i31 = this.f39931i.f39875g;
            }
            float f15 = 0.5f;
            if (i13 > i22) {
                i31 = z10 ? i31 + ((int) (((i13 - i22) / 2.0f) + 0.5f)) : i31 - ((int) (((i13 - i22) / 2.0f) + 0.5f));
            }
            if (i14 > 0) {
                float f16 = i22 - i13;
                int i32 = (int) ((f16 / i14) + 0.5f);
                int i33 = 0;
                int i34 = 0;
                while (i33 < size) {
                    p pVar2 = this.f39856k.get(i33);
                    float f17 = f15;
                    int i35 = i31;
                    if (pVar2.f39924b.l0() != 8 && pVar2.f39926d == e.b.MATCH_CONSTRAINT) {
                        g gVar2 = pVar2.f39927e;
                        if (gVar2.f39878j) {
                            f13 = f16;
                            i18 = i32;
                            i21 = i33;
                            i34 = i34;
                        } else {
                            int i36 = f11 > f10 ? (int) (((pVar2.f39924b.N0[this.f39928f] * f16) / f11) + f17) : i32;
                            f13 = f16;
                            if (this.f39928f == 0) {
                                androidx.constraintlayout.core.widgets.e eVar = pVar2.f39924b;
                                i18 = i32;
                                i19 = eVar.A;
                                i20 = eVar.f40045z;
                            } else {
                                i18 = i32;
                                androidx.constraintlayout.core.widgets.e eVar2 = pVar2.f39924b;
                                i19 = eVar2.D;
                                i20 = eVar2.C;
                            }
                            i21 = i33;
                            int i37 = i34;
                            int iMax = Math.max(i20, pVar2.f39923a == 1 ? Math.min(i36, gVar2.f39881m) : i36);
                            if (i19 > 0) {
                                iMax = Math.min(i19, iMax);
                            }
                            if (iMax != i36) {
                                i34 = i37 + 1;
                                i36 = iMax;
                            } else {
                                i34 = i37;
                            }
                            pVar2.f39927e.e(i36);
                        }
                    }
                    i33 = i21 + 1;
                    f15 = f17;
                    i31 = i35;
                    f16 = f13;
                    i32 = i18;
                }
                i15 = i31;
                f12 = f15;
                int i38 = i34;
                if (i38 > 0) {
                    i14 -= i38;
                    i13 = 0;
                    for (int i39 = 0; i39 < size; i39++) {
                        p pVar3 = this.f39856k.get(i39);
                        if (pVar3.f39924b.l0() != 8) {
                            if (i39 > 0 && i39 >= i23) {
                                i13 += pVar3.f39930h.f39874f;
                            }
                            i13 += pVar3.f39927e.f39875g;
                            if (i39 < i24 && i39 < i10) {
                                i13 += -pVar3.f39931i.f39874f;
                            }
                        }
                    }
                }
                i17 = 2;
                if (this.f39857l == 2 && i38 == 0) {
                    i16 = 0;
                    this.f39857l = 0;
                } else {
                    i16 = 0;
                }
            } else {
                i15 = i31;
                f12 = 0.5f;
                i16 = 0;
                i17 = 2;
            }
            if (i13 > i22) {
                this.f39857l = i17;
            }
            if (i12 > 0 && i14 == 0 && i23 == i10) {
                this.f39857l = i17;
            }
            int i40 = this.f39857l;
            if (i40 == 1) {
                int i41 = i12 > 1 ? (i22 - i13) / (i12 - 1) : i12 == 1 ? (i22 - i13) / 2 : i16;
                if (i14 > 0) {
                    i41 = i16;
                }
                int i42 = i15;
                while (i16 < size) {
                    p pVar4 = this.f39856k.get(z10 ? size - (i16 + 1) : i16);
                    if (pVar4.f39924b.l0() == 8) {
                        pVar4.f39930h.e(i42);
                        pVar4.f39931i.e(i42);
                    } else {
                        if (i16 > 0) {
                            i42 = z10 ? i42 - i41 : i42 + i41;
                        }
                        if (i16 > 0 && i16 >= i23) {
                            i42 = z10 ? i42 - pVar4.f39930h.f39874f : i42 + pVar4.f39930h.f39874f;
                        }
                        if (z10) {
                            pVar4.f39931i.e(i42);
                        } else {
                            pVar4.f39930h.e(i42);
                        }
                        g gVar3 = pVar4.f39927e;
                        int i43 = gVar3.f39875g;
                        if (pVar4.f39926d == e.b.MATCH_CONSTRAINT && pVar4.f39923a == 1) {
                            i43 = gVar3.f39881m;
                        }
                        i42 = z10 ? i42 - i43 : i42 + i43;
                        if (z10) {
                            pVar4.f39930h.e(i42);
                        } else {
                            pVar4.f39931i.e(i42);
                        }
                        pVar4.f39929g = true;
                        if (i16 < i24 && i16 < i10) {
                            i42 = z10 ? i42 - (-pVar4.f39931i.f39874f) : i42 + (-pVar4.f39931i.f39874f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i40 == 0) {
                int i44 = (i22 - i13) / (i12 + 1);
                if (i14 > 0) {
                    i44 = i16;
                }
                int i45 = i15;
                while (i16 < size) {
                    p pVar5 = this.f39856k.get(z10 ? size - (i16 + 1) : i16);
                    if (pVar5.f39924b.l0() == 8) {
                        pVar5.f39930h.e(i45);
                        pVar5.f39931i.e(i45);
                    } else {
                        int i46 = z10 ? i45 - i44 : i45 + i44;
                        if (i16 > 0 && i16 >= i23) {
                            i46 = z10 ? i46 - pVar5.f39930h.f39874f : i46 + pVar5.f39930h.f39874f;
                        }
                        if (z10) {
                            pVar5.f39931i.e(i46);
                        } else {
                            pVar5.f39930h.e(i46);
                        }
                        g gVar4 = pVar5.f39927e;
                        int iMin = gVar4.f39875g;
                        if (pVar5.f39926d == e.b.MATCH_CONSTRAINT && pVar5.f39923a == 1) {
                            iMin = Math.min(iMin, gVar4.f39881m);
                        }
                        i45 = z10 ? i46 - iMin : i46 + iMin;
                        if (z10) {
                            pVar5.f39930h.e(i45);
                        } else {
                            pVar5.f39931i.e(i45);
                        }
                        if (i16 < i24 && i16 < i10) {
                            i45 = z10 ? i45 - (-pVar5.f39931i.f39874f) : i45 + (-pVar5.f39931i.f39874f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i40 == 2) {
                float fE = this.f39928f == 0 ? this.f39924b.E() : this.f39924b.g0();
                if (z10) {
                    fE = 1.0f - fE;
                }
                int i47 = (int) (((i22 - i13) * fE) + f12);
                if (i47 < 0 || i14 > 0) {
                    i47 = i16;
                }
                int i48 = z10 ? i15 - i47 : i15 + i47;
                while (i16 < size) {
                    p pVar6 = this.f39856k.get(z10 ? size - (i16 + 1) : i16);
                    if (pVar6.f39924b.l0() == 8) {
                        pVar6.f39930h.e(i48);
                        pVar6.f39931i.e(i48);
                    } else {
                        if (i16 > 0 && i16 >= i23) {
                            i48 = z10 ? i48 - pVar6.f39930h.f39874f : i48 + pVar6.f39930h.f39874f;
                        }
                        if (z10) {
                            pVar6.f39931i.e(i48);
                        } else {
                            pVar6.f39930h.e(i48);
                        }
                        g gVar5 = pVar6.f39927e;
                        int i49 = gVar5.f39875g;
                        if (pVar6.f39926d == e.b.MATCH_CONSTRAINT && pVar6.f39923a == 1) {
                            i49 = gVar5.f39881m;
                        }
                        i48 = z10 ? i48 - i49 : i48 + i49;
                        if (z10) {
                            pVar6.f39930h.e(i48);
                        } else {
                            pVar6.f39931i.e(i48);
                        }
                        if (i16 < i24 && i16 < i10) {
                            i48 = z10 ? i48 - (-pVar6.f39931i.f39874f) : i48 + (-pVar6.f39931i.f39874f);
                        }
                    }
                    i16++;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void d() {
        ArrayList<p> arrayList = this.f39856k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            p pVar = arrayList.get(i10);
            i10++;
            pVar.d();
        }
        int size2 = this.f39856k.size();
        if (size2 < 1) {
            return;
        }
        androidx.constraintlayout.core.widgets.e eVar = this.f39856k.get(0).f39924b;
        androidx.constraintlayout.core.widgets.e eVar2 = this.f39856k.get(size2 - 1).f39924b;
        if (this.f39928f == 0) {
            androidx.constraintlayout.core.widgets.d dVar = eVar.Q;
            androidx.constraintlayout.core.widgets.d dVar2 = eVar2.S;
            f fVarI = i(dVar, 0);
            int iG = dVar.g();
            androidx.constraintlayout.core.widgets.e eVarV = v();
            if (eVarV != null) {
                iG = eVarV.Q.g();
            }
            if (fVarI != null) {
                b(this.f39930h, fVarI, iG);
            }
            f fVarI2 = i(dVar2, 0);
            int iG2 = dVar2.g();
            androidx.constraintlayout.core.widgets.e eVarW = w();
            if (eVarW != null) {
                iG2 = eVarW.S.g();
            }
            if (fVarI2 != null) {
                b(this.f39931i, fVarI2, -iG2);
            }
        } else {
            androidx.constraintlayout.core.widgets.d dVar3 = eVar.R;
            androidx.constraintlayout.core.widgets.d dVar4 = eVar2.T;
            f fVarI3 = i(dVar3, 1);
            int iG3 = dVar3.g();
            androidx.constraintlayout.core.widgets.e eVarV2 = v();
            if (eVarV2 != null) {
                iG3 = eVarV2.R.g();
            }
            if (fVarI3 != null) {
                b(this.f39930h, fVarI3, iG3);
            }
            f fVarI4 = i(dVar4, 1);
            int iG4 = dVar4.g();
            androidx.constraintlayout.core.widgets.e eVarW2 = w();
            if (eVarW2 != null) {
                iG4 = eVarW2.T.g();
            }
            if (fVarI4 != null) {
                b(this.f39931i, fVarI4, -iG4);
            }
        }
        this.f39930h.f39869a = this;
        this.f39931i.f39869a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    public void e() {
        for (int i10 = 0; i10 < this.f39856k.size(); i10++) {
            this.f39856k.get(i10).e();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void f() {
        this.f39925c = null;
        ArrayList<p> arrayList = this.f39856k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            p pVar = arrayList.get(i10);
            i10++;
            pVar.f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    public long j() {
        int size = this.f39856k.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            p pVar = this.f39856k.get(i10);
            j10 = ((long) pVar.f39931i.f39874f) + pVar.j() + j10 + ((long) pVar.f39930h.f39874f);
        }
        return j10;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void n() {
        this.f39930h.f39878j = false;
        this.f39931i.f39878j = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    boolean p() {
        int size = this.f39856k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f39856k.get(i10).p()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f39928f == 0 ? "horizontal : " : "vertical : ");
        ArrayList<p> arrayList = this.f39856k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            p pVar = arrayList.get(i10);
            i10++;
            sb2.append("<");
            sb2.append(pVar);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}