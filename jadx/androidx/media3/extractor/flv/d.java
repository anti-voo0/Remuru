package androidx.media3.extractor.flv;

import androidx.annotation.q0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.o;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ScriptTagPayloadReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class d extends TagPayloadReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f55441e = "onMetaData";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f55442f = "duration";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f55443g = "keyframes";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f55444h = "filepositions";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f55445i = "times";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f55446j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f55447k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f55448l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f55449m = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f55450n = 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f55451o = 9;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f55452p = 10;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f55453q = 11;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f55454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f55455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f55456d;

    public d() {
        super(new o());
        this.f55454b = -9223372036854775807L;
        this.f55455c = new long[0];
        this.f55456d = new long[0];
    }

    private static Boolean h(s0 s0Var) {
        return Boolean.valueOf(s0Var.U() == 1);
    }

    @q0
    private static Object i(s0 s0Var, int i10) {
        if (i10 == 0) {
            return k(s0Var);
        }
        if (i10 == 1) {
            return h(s0Var);
        }
        if (i10 == 2) {
            return o(s0Var);
        }
        if (i10 == 3) {
            return m(s0Var);
        }
        if (i10 == 8) {
            return l(s0Var);
        }
        if (i10 == 10) {
            return n(s0Var);
        }
        if (i10 != 11) {
            return null;
        }
        return j(s0Var);
    }

    private static Date j(s0 s0Var) {
        Date date = new Date((long) k(s0Var).doubleValue());
        s0Var.l0(2);
        return date;
    }

    private static Double k(s0 s0Var) {
        return Double.valueOf(Double.longBitsToDouble(s0Var.N()));
    }

    private static HashMap<String, Object> l(s0 s0Var) {
        int iY = s0Var.Y();
        HashMap<String, Object> map = new HashMap<>(iY);
        for (int i10 = 0; i10 < iY; i10++) {
            String strO = o(s0Var);
            Object objI = i(s0Var, s0Var.U());
            if (objI != null) {
                map.put(strO, objI);
            }
        }
        return map;
    }

    private static HashMap<String, Object> m(s0 s0Var) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strO = o(s0Var);
            int iU = s0Var.U();
            if (iU == 9) {
                return map;
            }
            Object objI = i(s0Var, iU);
            if (objI != null) {
                map.put(strO, objI);
            }
        }
    }

    private static ArrayList<Object> n(s0 s0Var) {
        int iY = s0Var.Y();
        ArrayList<Object> arrayList = new ArrayList<>(iY);
        for (int i10 = 0; i10 < iY; i10++) {
            Object objI = i(s0Var, s0Var.U());
            if (objI != null) {
                arrayList.add(objI);
            }
        }
        return arrayList;
    }

    private static String o(s0 s0Var) {
        int iC0 = s0Var.c0();
        int iG = s0Var.g();
        s0Var.l0(iC0);
        return new String(s0Var.f(), iG, iC0);
    }

    private static int p(s0 s0Var) {
        return s0Var.U();
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(s0 s0Var) {
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(s0 s0Var, long j10) {
        if (s0Var.U() != 2 || !"onMetaData".equals(o(s0Var)) || s0Var.a() == 0 || s0Var.U() != 8) {
            return false;
        }
        HashMap<String, Object> mapL = l(s0Var);
        Object obj = mapL.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f55454b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapL.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f55455c = new long[size];
                this.f55456d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f55455c = new long[0];
                        this.f55456d = new long[0];
                        break;
                    }
                    this.f55455c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f55456d[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    public void d() {
    }

    public long e() {
        return this.f55454b;
    }

    public long[] f() {
        return this.f55456d;
    }

    public long[] g() {
        return this.f55455c;
    }
}