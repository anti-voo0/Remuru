package androidx.constraintlayout.core.state;

import androidx.annotation.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: State.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f39694k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f39695l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f39696m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f39697n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Integer f39698o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.constraintlayout.core.state.d f39699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39700b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected HashMap<Object, h> f39701c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected HashMap<Object, f> f39702d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    HashMap<String, ArrayList<String>> f39703e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.constraintlayout.core.state.a f39704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f39705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList<Object> f39706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList<androidx.constraintlayout.core.widgets.e> f39707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f39708j;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 androidx.constraintlayout.core.state.k$a, still in use, count: 1, list:
      (r0v0 androidx.constraintlayout.core.state.k$a) from 0x0044: INVOKE 
      (wrap:java.util.Map<java.lang.String, androidx.constraintlayout.core.state.k$a>:0x0040: SGET  A[WRAPPED] (LINE:65) androidx.constraintlayout.core.state.k.a.chainMap java.util.Map)
      ("spread")
      (r0v0 androidx.constraintlayout.core.state.k$a)
     INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:69)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: State.java */
    public static final class a {
        SPREAD,
        SPREAD_INSIDE,
        PACKED;

        public static Map<String, a> chainMap = new HashMap();
        public static Map<String, Integer> valueMap = new HashMap();

        static {
            chainMap.put("packed", new a());
            chainMap.put("spread_inside", new a());
            chainMap.put("spread", new a());
            valueMap.put("packed", 2);
            valueMap.put("spread_inside", 1);
            valueMap.put("spread", 0);
        }

        private a() {
        }

        public static a b(String str) {
            if (chainMap.containsKey(str)) {
                return chainMap.get(str);
            }
            return null;
        }

        public static int c(String str) {
            if (valueMap.containsKey(str)) {
                return valueMap.get(str).intValue();
            }
            return -1;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: State.java */
    public enum b {
        LEFT_TO_LEFT,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        RIGHT_TO_RIGHT,
        START_TO_START,
        START_TO_END,
        END_TO_START,
        END_TO_END,
        TOP_TO_TOP,
        TOP_TO_BOTTOM,
        TOP_TO_BASELINE,
        BOTTOM_TO_TOP,
        BOTTOM_TO_BOTTOM,
        BOTTOM_TO_BASELINE,
        BASELINE_TO_BASELINE,
        BASELINE_TO_TOP,
        BASELINE_TO_BOTTOM,
        CENTER_HORIZONTALLY,
        CENTER_VERTICALLY,
        CIRCULAR_CONSTRAINT
    }

    /* JADX INFO: compiled from: State.java */
    public enum c {
        LEFT,
        RIGHT,
        START,
        END,
        TOP,
        BOTTOM
    }

    /* JADX INFO: compiled from: State.java */
    public enum d {
        HORIZONTAL_CHAIN,
        VERTICAL_CHAIN,
        ALIGN_HORIZONTALLY,
        ALIGN_VERTICALLY,
        BARRIER,
        LAYER,
        HORIZONTAL_FLOW,
        VERTICAL_FLOW,
        GRID,
        ROW,
        COLUMN,
        FLOW
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 androidx.constraintlayout.core.state.k$e, still in use, count: 1, list:
      (r0v0 androidx.constraintlayout.core.state.k$e) from 0x0036: INVOKE 
      (wrap:java.util.Map<java.lang.String, androidx.constraintlayout.core.state.k$e>:0x0032: SGET  A[WRAPPED] (LINE:51) androidx.constraintlayout.core.state.k.e.wrapMap java.util.Map)
      ("none")
      (r0v0 androidx.constraintlayout.core.state.k$e)
     INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:55)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: State.java */
    public static final class e {
        NONE,
        CHAIN,
        ALIGNED;

        public static Map<String, e> wrapMap = new HashMap();
        public static Map<String, Integer> valueMap = new HashMap();

        static {
            wrapMap.put("none", new e());
            wrapMap.put("chain", new e());
            wrapMap.put("aligned", new e());
            valueMap.put("none", 0);
            valueMap.put("chain", 3);
            valueMap.put("aligned", 2);
        }

        private e() {
        }

        public static e b(String str) {
            if (wrapMap.containsKey(str)) {
                return wrapMap.get(str);
            }
            return null;
        }

        public static int c(String str) {
            if (valueMap.containsKey(str)) {
                return valueMap.get(str).intValue();
            }
            return -1;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    public k() {
        androidx.constraintlayout.core.state.a aVar = new androidx.constraintlayout.core.state.a(this);
        this.f39704f = aVar;
        this.f39705g = 0;
        this.f39706h = new ArrayList<>();
        this.f39707i = new ArrayList<>();
        this.f39708j = true;
        Integer num = f39698o;
        aVar.c(num);
        this.f39701c.put(num, aVar);
    }

    private String i() {
        StringBuilder sb2 = new StringBuilder("__HELPER_KEY_");
        int i10 = this.f39705g;
        this.f39705g = i10 + 1;
        return android.support.v4.media.b.a(sb2, i10, "__");
    }

    public boolean A() {
        return !this.f39700b;
    }

    public void B(Object obj, Object obj2) {
        androidx.constraintlayout.core.state.a aVarF = f(obj);
        if (aVarF != null) {
            aVarF.z0(obj2);
        }
    }

    h C(Object obj) {
        return this.f39701c.get(obj);
    }

    public void D() {
        Iterator<Object> it = this.f39701c.keySet().iterator();
        while (it.hasNext()) {
            this.f39701c.get(it.next()).a().R0();
        }
        this.f39701c.clear();
        this.f39701c.put(f39698o, this.f39704f);
        this.f39702d.clear();
        this.f39703e.clear();
        this.f39706h.clear();
        this.f39708j = true;
    }

    public boolean E(int i10) {
        return this.f39704f.G().t(i10);
    }

    public boolean F(int i10) {
        return this.f39704f.Y().t(i10);
    }

    public void G(androidx.constraintlayout.core.state.d dVar) {
        this.f39699a = dVar;
    }

    public k H(androidx.constraintlayout.core.state.e eVar) {
        this.f39704f.t0(eVar);
        return this;
    }

    @Deprecated
    public void I(boolean z10) {
        this.f39700b = z10;
    }

    public void J(boolean z10) {
        this.f39700b = !z10;
    }

    public void K(String str, String str2) {
        ArrayList<String> arrayList;
        androidx.constraintlayout.core.state.a aVarF = f(str);
        if (aVarF != null) {
            aVarF.w0(str2);
            if (this.f39703e.containsKey(str2)) {
                arrayList = this.f39703e.get(str2);
            } else {
                arrayList = new ArrayList<>();
                this.f39703e.put(str2, arrayList);
            }
            arrayList.add(str);
        }
    }

    public k L(androidx.constraintlayout.core.state.e eVar) {
        this.f39704f.A0(eVar);
        return this;
    }

    public androidx.constraintlayout.core.state.helpers.j M() {
        return (androidx.constraintlayout.core.state.helpers.j) u(null, d.VERTICAL_CHAIN);
    }

    public androidx.constraintlayout.core.state.helpers.j N(Object... objArr) {
        androidx.constraintlayout.core.state.helpers.j jVar = (androidx.constraintlayout.core.state.helpers.j) u(null, d.VERTICAL_CHAIN);
        jVar.P0(objArr);
        return jVar;
    }

    public androidx.constraintlayout.core.state.helpers.h O(Object obj) {
        return s(obj, 1);
    }

    public k P(androidx.constraintlayout.core.state.e eVar) {
        return L(eVar);
    }

    public void a(androidx.constraintlayout.core.widgets.f fVar) {
        f fVar2;
        androidx.constraintlayout.core.widgets.j jVarR0;
        androidx.constraintlayout.core.widgets.j jVarR02;
        fVar.q2();
        this.f39704f.Y().j(this, fVar, 0);
        this.f39704f.G().j(this, fVar, 1);
        for (Object obj : this.f39702d.keySet()) {
            androidx.constraintlayout.core.widgets.j jVarR03 = this.f39702d.get(obj).R0();
            if (jVarR03 != null) {
                h hVarF = this.f39701c.get(obj);
                if (hVarF == null) {
                    hVarF = f(obj);
                }
                hVarF.b(jVarR03);
            }
        }
        for (Object obj2 : this.f39701c.keySet()) {
            h hVar = this.f39701c.get(obj2);
            if (hVar != this.f39704f && (hVar.d() instanceof f) && (jVarR02 = ((f) hVar.d()).R0()) != null) {
                h hVarF2 = this.f39701c.get(obj2);
                if (hVarF2 == null) {
                    hVarF2 = f(obj2);
                }
                hVarF2.b(jVarR02);
            }
        }
        Iterator<Object> it = this.f39701c.keySet().iterator();
        while (it.hasNext()) {
            h hVar2 = this.f39701c.get(it.next());
            if (hVar2 != this.f39704f) {
                androidx.constraintlayout.core.widgets.e eVarA = hVar2.a();
                eVarA.k1(hVar2.getKey().toString());
                eVarA.T1(null);
                if (hVar2.d() instanceof androidx.constraintlayout.core.state.helpers.h) {
                    hVar2.apply();
                }
                fVar.a(eVarA);
            } else {
                hVar2.b(fVar);
            }
        }
        Iterator<Object> it2 = this.f39702d.keySet().iterator();
        while (it2.hasNext()) {
            f fVar3 = this.f39702d.get(it2.next());
            if (fVar3.R0() != null) {
                ArrayList<Object> arrayList = fVar3.f39648o0;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList.get(i10);
                    i10++;
                    fVar3.R0().a(this.f39701c.get(obj3).a());
                }
                fVar3.apply();
            } else {
                fVar3.apply();
            }
        }
        Iterator<Object> it3 = this.f39701c.keySet().iterator();
        while (it3.hasNext()) {
            h hVar3 = this.f39701c.get(it3.next());
            if (hVar3 != this.f39704f && (hVar3.d() instanceof f) && (jVarR0 = (fVar2 = (f) hVar3.d()).R0()) != null) {
                ArrayList<Object> arrayList2 = fVar2.f39648o0;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj4 = arrayList2.get(i11);
                    i11++;
                    h hVar4 = this.f39701c.get(obj4);
                    if (hVar4 != null) {
                        jVarR0.a(hVar4.a());
                    } else if (obj4 instanceof h) {
                        jVarR0.a(((h) obj4).a());
                    } else {
                        System.out.println("couldn't find reference for " + obj4);
                    }
                }
                hVar3.apply();
            }
        }
        for (Object obj5 : this.f39701c.keySet()) {
            h hVar5 = this.f39701c.get(obj5);
            hVar5.apply();
            androidx.constraintlayout.core.widgets.e eVarA2 = hVar5.a();
            if (eVarA2 != null && obj5 != null) {
                eVarA2.f40023o = obj5.toString();
            }
        }
    }

    public androidx.constraintlayout.core.state.helpers.c b(Object obj, c cVar) {
        androidx.constraintlayout.core.state.a aVarF = f(obj);
        if (aVarF.d() == null || !(aVarF.d() instanceof androidx.constraintlayout.core.state.helpers.c)) {
            androidx.constraintlayout.core.state.helpers.c cVar2 = new androidx.constraintlayout.core.state.helpers.c(this);
            cVar2.U0(cVar);
            aVarF.s0(cVar2);
        }
        return (androidx.constraintlayout.core.state.helpers.c) aVarF.d();
    }

    public void c(Object obj) {
        this.f39706h.add(obj);
        this.f39708j = true;
    }

    public androidx.constraintlayout.core.state.helpers.a d(Object... objArr) {
        androidx.constraintlayout.core.state.helpers.a aVar = (androidx.constraintlayout.core.state.helpers.a) u(null, d.ALIGN_HORIZONTALLY);
        aVar.P0(objArr);
        return aVar;
    }

    public androidx.constraintlayout.core.state.helpers.b e(Object... objArr) {
        androidx.constraintlayout.core.state.helpers.b bVar = (androidx.constraintlayout.core.state.helpers.b) u(null, d.ALIGN_VERTICALLY);
        bVar.P0(objArr);
        return bVar;
    }

    public androidx.constraintlayout.core.state.a f(Object obj) {
        h hVarH = this.f39701c.get(obj);
        if (hVarH == null) {
            hVarH = h(obj);
            this.f39701c.put(obj, hVarH);
            hVarH.c(obj);
        }
        if (hVarH instanceof androidx.constraintlayout.core.state.a) {
            return (androidx.constraintlayout.core.state.a) hVarH;
        }
        return null;
    }

    public int g(Object obj) {
        if (obj instanceof Float) {
            return Math.round(((Float) obj).floatValue());
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    public androidx.constraintlayout.core.state.a h(Object obj) {
        return new androidx.constraintlayout.core.state.a(this);
    }

    public void j() {
        for (Object obj : this.f39701c.keySet()) {
            androidx.constraintlayout.core.state.a aVarF = f(obj);
            if (aVarF != null) {
                aVarF.z0(obj);
            }
        }
    }

    androidx.constraintlayout.core.state.d k() {
        return this.f39699a;
    }

    public androidx.constraintlayout.core.state.helpers.f l(Object obj, boolean z10) {
        androidx.constraintlayout.core.state.a aVarF = f(obj);
        if (aVarF.d() == null || !(aVarF.d() instanceof androidx.constraintlayout.core.state.helpers.f)) {
            aVarF.s0(z10 ? new androidx.constraintlayout.core.state.helpers.f(this, d.VERTICAL_FLOW) : new androidx.constraintlayout.core.state.helpers.f(this, d.HORIZONTAL_FLOW));
        }
        return (androidx.constraintlayout.core.state.helpers.f) aVarF.d();
    }

    @o0
    public androidx.constraintlayout.core.state.helpers.g m(@o0 Object obj, @o0 String str) {
        androidx.constraintlayout.core.state.a aVarF = f(obj);
        if (aVarF.d() == null || !(aVarF.d() instanceof androidx.constraintlayout.core.state.helpers.g)) {
            d dVar = d.GRID;
            if (str.charAt(0) == 'r') {
                dVar = d.ROW;
            } else if (str.charAt(0) == 'c') {
                dVar = d.COLUMN;
            }
            aVarF.s0(new androidx.constraintlayout.core.state.helpers.g(this, dVar));
        }
        return (androidx.constraintlayout.core.state.helpers.g) aVarF.d();
    }

    public androidx.constraintlayout.core.state.helpers.f n() {
        return (androidx.constraintlayout.core.state.helpers.f) u(null, d.HORIZONTAL_FLOW);
    }

    public androidx.constraintlayout.core.state.helpers.f o(Object... objArr) {
        androidx.constraintlayout.core.state.helpers.f fVar = (androidx.constraintlayout.core.state.helpers.f) u(null, d.HORIZONTAL_FLOW);
        fVar.P0(objArr);
        return fVar;
    }

    public ArrayList<String> p(String str) {
        if (this.f39703e.containsKey(str)) {
            return this.f39703e.get(str);
        }
        return null;
    }

    public androidx.constraintlayout.core.state.helpers.f q() {
        return (androidx.constraintlayout.core.state.helpers.f) u(null, d.VERTICAL_FLOW);
    }

    public androidx.constraintlayout.core.state.helpers.f r(Object... objArr) {
        androidx.constraintlayout.core.state.helpers.f fVar = (androidx.constraintlayout.core.state.helpers.f) u(null, d.VERTICAL_FLOW);
        fVar.P0(objArr);
        return fVar;
    }

    public androidx.constraintlayout.core.state.helpers.h s(Object obj, int i10) {
        androidx.constraintlayout.core.state.a aVarF = f(obj);
        if (aVarF.d() == null || !(aVarF.d() instanceof androidx.constraintlayout.core.state.helpers.h)) {
            androidx.constraintlayout.core.state.helpers.h hVar = new androidx.constraintlayout.core.state.helpers.h(this);
            hVar.h(i10);
            hVar.c(obj);
            aVarF.s0(hVar);
        }
        return (androidx.constraintlayout.core.state.helpers.h) aVarF.d();
    }

    public k t(androidx.constraintlayout.core.state.e eVar) {
        return H(eVar);
    }

    public f u(Object obj, d dVar) {
        if (obj == null) {
            obj = i();
        }
        f iVar = this.f39702d.get(obj);
        if (iVar == null) {
            switch (dVar) {
                case HORIZONTAL_CHAIN:
                    iVar = new androidx.constraintlayout.core.state.helpers.i(this);
                    break;
                case VERTICAL_CHAIN:
                    iVar = new androidx.constraintlayout.core.state.helpers.j(this);
                    break;
                case ALIGN_HORIZONTALLY:
                    iVar = new androidx.constraintlayout.core.state.helpers.a(this);
                    break;
                case ALIGN_VERTICALLY:
                    iVar = new androidx.constraintlayout.core.state.helpers.b(this);
                    break;
                case BARRIER:
                    iVar = new androidx.constraintlayout.core.state.helpers.c(this);
                    break;
                case LAYER:
                default:
                    iVar = new f(this, dVar);
                    break;
                case HORIZONTAL_FLOW:
                case VERTICAL_FLOW:
                    iVar = new androidx.constraintlayout.core.state.helpers.f(this, dVar);
                    break;
                case GRID:
                case ROW:
                case COLUMN:
                    iVar = new androidx.constraintlayout.core.state.helpers.g(this, dVar);
                    break;
            }
            iVar.c(obj);
            this.f39702d.put(obj, iVar);
        }
        return iVar;
    }

    public androidx.constraintlayout.core.state.helpers.i v() {
        return (androidx.constraintlayout.core.state.helpers.i) u(null, d.HORIZONTAL_CHAIN);
    }

    public androidx.constraintlayout.core.state.helpers.i w(Object... objArr) {
        androidx.constraintlayout.core.state.helpers.i iVar = (androidx.constraintlayout.core.state.helpers.i) u(null, d.HORIZONTAL_CHAIN);
        iVar.P0(objArr);
        return iVar;
    }

    public androidx.constraintlayout.core.state.helpers.h x(Object obj) {
        return s(obj, 0);
    }

    public boolean y(androidx.constraintlayout.core.widgets.e eVar) {
        if (this.f39708j) {
            this.f39707i.clear();
            ArrayList<Object> arrayList = this.f39706h;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                androidx.constraintlayout.core.widgets.e eVarA = this.f39701c.get(obj).a();
                if (eVarA != null) {
                    this.f39707i.add(eVarA);
                }
            }
            this.f39708j = false;
        }
        return this.f39707i.contains(eVar);
    }

    @Deprecated
    public boolean z() {
        return this.f39700b;
    }
}