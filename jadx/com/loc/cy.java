package com.loc;

import android.os.SystemClock;
import com.loc.db;
import java.util.List;

/* JADX INFO: compiled from: FpsBufferBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cy extends cx {
    public cy() {
        super(2048);
    }

    private int a(long j10, List<ei> list) {
        b(list);
        int size = list.size();
        if (size <= 0) {
            return -1;
        }
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            ei eiVar = list.get(i10);
            int iA = this.f91923a.a(eiVar.f92082b);
            long j11 = eiVar.f92081a;
            iArr[i10] = du.a(this.f91923a, j11 == j10 && j11 != -1, j11, (short) eiVar.f92083c, iA, eiVar.f92087g, (short) eiVar.f92084d);
        }
        return dt.a(this.f91923a, dt.a(this.f91923a, iArr));
    }

    private static void b(List<ei> list) {
        for (ei eiVar : list) {
            eiVar.f92087g = dx.b(eiVar.f92081a);
        }
    }

    private int a(db.a aVar) {
        int iA;
        int i10;
        cz czVar;
        int i11;
        int i12;
        int i13;
        byte b10;
        int iA2;
        int iA3;
        byte b11;
        a(aVar.f91968f);
        int size = aVar.f91968f.size();
        int[] iArr = new int[size];
        for (int i14 = 0; i14 < size; i14++) {
            eb ebVar = aVar.f91968f.get(i14);
            if (ebVar instanceof ed) {
                ed edVar = (ed) ebVar;
                iA2 = !edVar.f92048i ? Cdo.a(this.f91923a, edVar.f92054j, edVar.f92055k, edVar.f92042c, edVar.f92056l) : Cdo.a(this.f91923a, edVar.b(), edVar.c(), edVar.f92054j, edVar.f92055k, edVar.f92042c, edVar.f92057m, edVar.f92058n, edVar.f92043d, edVar.f92056l);
                i13 = -1;
                b10 = 1;
            } else {
                if (ebVar instanceof ee) {
                    ee eeVar = (ee) ebVar;
                    iA3 = dp.a(this.f91923a, eeVar.b(), eeVar.c(), eeVar.f92060j, eeVar.f92061k, eeVar.f92062l, eeVar.f92042c, eeVar.f92063m, eeVar.f92043d);
                    b11 = 3;
                } else if (ebVar instanceof ec) {
                    ec ecVar = (ec) ebVar;
                    boolean z10 = ecVar.f92048i;
                    cz czVar2 = this.f91923a;
                    int i15 = ecVar.f92049j;
                    int i16 = ecVar.f92050k;
                    int i17 = ecVar.f92051l;
                    int i18 = ecVar.f92052m;
                    int i19 = ecVar.f92053n;
                    int i20 = ecVar.f92042c;
                    iA2 = !z10 ? di.a(czVar2, i15, i16, i17, i18, i19, i20) : di.a(czVar2, i15, i16, i17, i18, i19, i20, ecVar.f92043d);
                    b10 = 2;
                    i13 = -1;
                } else if (ebVar instanceof ef) {
                    ef efVar = (ef) ebVar;
                    iA3 = ds.a(this.f91923a, efVar.b(), efVar.c(), efVar.f92065j, efVar.f92066k, efVar.f92067l, efVar.f92042c, efVar.f92068m, efVar.f92043d);
                    b11 = 4;
                } else {
                    i13 = -1;
                    b10 = 0;
                    iA2 = -1;
                }
                b10 = b11;
                iA2 = iA3;
                i13 = -1;
            }
            if (iA2 == i13) {
                return i13;
            }
            iArr[i14] = dl.a(this.f91923a, ebVar.f92047h ? (byte) 1 : (byte) 0, ebVar.f92048i ? (byte) 1 : (byte) 0, (short) ebVar.f92046g, b10, iA2);
        }
        int iA4 = this.f91923a.a(aVar.f91964b);
        int iA5 = dj.a(this.f91923a, iArr);
        int size2 = aVar.f91969g.size();
        int[] iArr2 = new int[size2];
        for (int i21 = 0; i21 < size2; i21++) {
            eb ebVar2 = aVar.f91969g.get(i21);
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - ebVar2.f92044e) / 1000;
            if (jElapsedRealtime > 32767 || jElapsedRealtime < 0) {
                jElapsedRealtime = 32767;
            }
            if (ebVar2 instanceof ed) {
                ed edVar2 = (ed) ebVar2;
                czVar = this.f91923a;
                i11 = edVar2.f92054j;
                i12 = edVar2.f92055k;
            } else if (ebVar2 instanceof ee) {
                ee eeVar2 = (ee) ebVar2;
                czVar = this.f91923a;
                i11 = eeVar2.f92060j;
                i12 = eeVar2.f92061k;
            } else {
                if (ebVar2 instanceof ec) {
                    ec ecVar2 = (ec) ebVar2;
                    iA = dq.a(this.f91923a, ecVar2.f92049j, ecVar2.f92050k, ecVar2.f92051l, (short) jElapsedRealtime);
                    i10 = 2;
                } else if (ebVar2 instanceof ef) {
                    ef efVar2 = (ef) ebVar2;
                    czVar = this.f91923a;
                    i11 = efVar2.f92065j;
                    i12 = efVar2.f92066k;
                } else {
                    iA = 0;
                    i10 = 0;
                }
                iArr2[i21] = dk.a(this.f91923a, (byte) i10, iA);
            }
            iA = dr.a(czVar, i11, i12, (short) jElapsedRealtime);
            i10 = 1;
            iArr2[i21] = dk.a(this.f91923a, (byte) i10, iA);
        }
        return dj.a(this.f91923a, iA4, aVar.f91963a, iA5, dj.b(this.f91923a, iArr2));
    }

    private int a(eh ehVar) {
        return dn.a(this.f91923a, ehVar.f92071c, ehVar.f92079k, (int) (ehVar.f92073e * 1000000.0d), (int) (ehVar.f92072d * 1000000.0d), (int) ehVar.f92074f, (int) ehVar.f92077i, (int) ehVar.f92075g, (short) ehVar.f92076h, ehVar.f92080l);
    }

    private static void a(List<eb> list) {
        int i10;
        int i11;
        if (list == null || list.size() == 0) {
            return;
        }
        for (eb ebVar : list) {
            if (ebVar instanceof ed) {
                ed edVar = (ed) ebVar;
                i10 = edVar.f92054j;
                i11 = edVar.f92055k;
            } else if (ebVar instanceof ee) {
                ee eeVar = (ee) ebVar;
                i10 = eeVar.f92060j;
                i11 = eeVar.f92061k;
            } else if (ebVar instanceof ef) {
                ef efVar = (ef) ebVar;
                i10 = efVar.f92065j;
                i11 = efVar.f92066k;
            } else if (ebVar instanceof ec) {
                ec ecVar = (ec) ebVar;
                i10 = ecVar.f92050k;
                i11 = ecVar.f92051l;
            }
            ebVar.f92046g = dx.a(dx.a(i10, i11));
        }
    }

    public final byte[] a(eh ehVar, db.a aVar, long j10, List<ei> list) {
        List<eb> list2;
        a();
        try {
            int iA = a(ehVar);
            int iA2 = -1;
            int iA3 = (aVar == null || (list2 = aVar.f91968f) == null || list2.size() <= 0) ? -1 : a(aVar);
            if (list != null && list.size() > 0) {
                iA2 = a(j10, list);
            }
            dg.a(this.f91923a);
            dg.a(this.f91923a, iA);
            if (iA3 > 0) {
                dg.c(this.f91923a, iA3);
            }
            if (iA2 > 0) {
                dg.b(this.f91923a, iA2);
            }
            this.f91923a.c(dg.b(this.f91923a));
            return this.f91923a.c();
        } catch (Throwable th) {
            el.a(th);
            return null;
        }
    }
}