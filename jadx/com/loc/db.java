package com.loc;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CellCollector.java */
/* JADX INFO: loaded from: classes5.dex */
public final class db {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private eb f91958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private eb f91959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private eh f91960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f91961d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<eb> f91962e = new ArrayList(3);

    /* JADX INFO: compiled from: CellCollector.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f91963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f91964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public eb f91965c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public eb f91966d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public eb f91967e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<eb> f91968f = new ArrayList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<eb> f91969g = new ArrayList();

        public final void a() {
            this.f91963a = (byte) 0;
            this.f91964b = "";
            this.f91965c = null;
            this.f91966d = null;
            this.f91967e = null;
            this.f91968f.clear();
            this.f91969g.clear();
        }

        public final String toString() {
            return "CellInfo{radio=" + ((int) this.f91963a) + ", operator='" + this.f91964b + "', mainCell=" + this.f91965c + ", mainOldInterCell=" + this.f91966d + ", mainNewInterCell=" + this.f91967e + ", cells=" + this.f91968f + ", historyMainCellList=" + this.f91969g + '}';
        }

        public final void a(byte b10, String str, List<eb> list) {
            a();
            this.f91963a = b10;
            this.f91964b = str;
            if (list != null) {
                this.f91968f.addAll(list);
                for (eb ebVar : this.f91968f) {
                    boolean z10 = ebVar.f92048i;
                    if (!z10 && ebVar.f92047h) {
                        this.f91966d = ebVar;
                    } else if (z10 && ebVar.f92047h) {
                        this.f91967e = ebVar;
                    }
                }
            }
            eb ebVar2 = this.f91966d;
            if (ebVar2 == null) {
                ebVar2 = this.f91967e;
            }
            this.f91965c = ebVar2;
        }

        public static boolean a(eb ebVar, eb ebVar2) {
            if (ebVar == null || ebVar2 == null) {
                return (ebVar == null) == (ebVar2 == null);
            }
            if ((ebVar instanceof ed) && (ebVar2 instanceof ed)) {
                ed edVar = (ed) ebVar;
                ed edVar2 = (ed) ebVar2;
                return edVar.f92054j == edVar2.f92054j && edVar.f92055k == edVar2.f92055k;
            }
            if ((ebVar instanceof ec) && (ebVar2 instanceof ec)) {
                ec ecVar = (ec) ebVar;
                ec ecVar2 = (ec) ebVar2;
                return ecVar.f92051l == ecVar2.f92051l && ecVar.f92050k == ecVar2.f92050k && ecVar.f92049j == ecVar2.f92049j;
            }
            if ((ebVar instanceof ee) && (ebVar2 instanceof ee)) {
                ee eeVar = (ee) ebVar;
                ee eeVar2 = (ee) ebVar2;
                return eeVar.f92060j == eeVar2.f92060j && eeVar.f92061k == eeVar2.f92061k;
            }
            if ((ebVar instanceof ef) && (ebVar2 instanceof ef)) {
                ef efVar = (ef) ebVar;
                ef efVar2 = (ef) ebVar2;
                if (efVar.f92065j == efVar2.f92065j && efVar.f92066k == efVar2.f92066k) {
                    return true;
                }
            }
            return false;
        }
    }

    final a a(eh ehVar, boolean z10, byte b10, String str, List<eb> list) {
        if (z10) {
            this.f91961d.a();
            return null;
        }
        this.f91961d.a(b10, str, list);
        if (this.f91961d.f91965c == null) {
            return null;
        }
        if (this.f91960c != null && !a(ehVar) && a.a(this.f91961d.f91966d, this.f91958a) && a.a(this.f91961d.f91967e, this.f91959b)) {
            return null;
        }
        a aVar = this.f91961d;
        this.f91958a = aVar.f91966d;
        this.f91959b = aVar.f91967e;
        this.f91960c = ehVar;
        dx.a(aVar.f91968f);
        a(this.f91961d);
        return this.f91961d;
    }

    private void a(a aVar) {
        synchronized (this.f91962e) {
            try {
                for (eb ebVar : aVar.f91968f) {
                    if (ebVar != null && ebVar.f92047h) {
                        eb ebVarA = ebVar.clone();
                        ebVarA.f92044e = SystemClock.elapsedRealtime();
                        a(ebVarA);
                    }
                }
                this.f91961d.f91969g.clear();
                this.f91961d.f91969g.addAll(this.f91962e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(eb ebVar) {
        if (ebVar == null) {
            return;
        }
        int size = this.f91962e.size();
        if (size != 0) {
            int i10 = -1;
            long jMin = Long.MAX_VALUE;
            int i11 = 0;
            int i12 = -1;
            while (true) {
                if (i11 >= size) {
                    i10 = i12;
                    break;
                }
                eb ebVar2 = this.f91962e.get(i11);
                if (ebVar.equals(ebVar2)) {
                    int i13 = ebVar.f92042c;
                    if (i13 != ebVar2.f92042c) {
                        ebVar2.f92044e = i13;
                        ebVar2.f92042c = i13;
                    }
                } else {
                    jMin = Math.min(jMin, ebVar2.f92044e);
                    if (jMin == ebVar2.f92044e) {
                        i12 = i11;
                    }
                    i11++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (size >= 3) {
                if (ebVar.f92044e <= jMin || i10 >= size) {
                    return;
                } else {
                    this.f91962e.remove(i10);
                }
            }
        }
        this.f91962e.add(ebVar);
    }

    private boolean a(eh ehVar) {
        float f10 = ehVar.f92075g;
        return ehVar.a(this.f91960c) > ((double) ((f10 > 10.0f ? 1 : (f10 == 10.0f ? 0 : -1)) > 0 ? 2000.0f : (f10 > 2.0f ? 1 : (f10 == 2.0f ? 0 : -1)) > 0 ? 500.0f : 100.0f));
    }
}