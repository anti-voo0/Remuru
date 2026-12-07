package com.loc;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: RssiManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class dx {

    /* JADX INFO: compiled from: RssiManager.java */
    public static class a implements dv {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f92005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f92006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f92007c;

        a(int i10, int i11, int i12) {
            this.f92005a = i10;
            this.f92006b = i11;
            this.f92007c = i12;
        }

        @Override // com.loc.dv
        public final long a() {
            return dx.a(this.f92005a, this.f92006b);
        }

        @Override // com.loc.dv
        public final int b() {
            return this.f92007c;
        }
    }

    /* JADX INFO: compiled from: RssiManager.java */
    public static class b implements dv {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f92008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f92009b;

        b(long j10, int i10) {
            this.f92008a = j10;
            this.f92009b = i10;
        }

        @Override // com.loc.dv
        public final long a() {
            return this.f92008a;
        }

        @Override // com.loc.dv
        public final int b() {
            return this.f92009b;
        }
    }

    public static long a(int i10, int i11) {
        return (((long) i11) & 4294967295L) | ((((long) i10) & 4294967295L) << 32);
    }

    public static synchronized short b(long j10) {
        return dw.a().b(j10);
    }

    public static synchronized short a(long j10) {
        return dw.a().a(j10);
    }

    public static synchronized void b(List<ei> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (ei eiVar : list) {
                        arrayList.add(new b(eiVar.f92081a, eiVar.f92083c));
                    }
                    dw.a().b(arrayList);
                }
            } finally {
            }
        }
    }

    public static synchronized void a(List<eb> list) {
        a aVar;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (eb ebVar : list) {
                        if (ebVar instanceof ed) {
                            ed edVar = (ed) ebVar;
                            aVar = new a(edVar.f92054j, edVar.f92055k, edVar.f92042c);
                        } else if (ebVar instanceof ee) {
                            ee eeVar = (ee) ebVar;
                            aVar = new a(eeVar.f92060j, eeVar.f92061k, eeVar.f92042c);
                        } else if (ebVar instanceof ef) {
                            ef efVar = (ef) ebVar;
                            aVar = new a(efVar.f92065j, efVar.f92066k, efVar.f92042c);
                        } else if (ebVar instanceof ec) {
                            ec ecVar = (ec) ebVar;
                            aVar = new a(ecVar.f92050k, ecVar.f92051l, ecVar.f92042c);
                        }
                        arrayList.add(aVar);
                    }
                    dw.a().a(arrayList);
                }
            } finally {
            }
        }
    }
}