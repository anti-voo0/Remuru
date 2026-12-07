package androidx.camera.core.internal;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.utils.b;
import androidx.camera.core.j2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SupportedOutputSizesSorter.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f5051f = "SupportedOutputSizesCollector";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f5052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rational f5055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f5056e;

    public k(@o0 h0 h0Var, @q0 Size size) {
        this.f5052a = h0Var;
        this.f5053b = h0Var.t();
        this.f5054c = h0Var.l();
        Rational rationalH = size != null ? h(size) : i(h0Var);
        this.f5055d = rationalH;
        this.f5056e = new l(h0Var, rationalH);
    }

    @o0
    private static LinkedHashMap<Rational, List<Size>> a(@o0 List<Size> list, @o0 androidx.camera.core.resolutionselector.a aVar, Rational rational) {
        return b(o(list), aVar, rational);
    }

    private static LinkedHashMap<Rational, List<Size>> b(@o0 Map<Rational, List<Size>> map, @o0 androidx.camera.core.resolutionselector.a aVar, Rational rational) {
        int i10 = 0;
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        Rational rationalN = n(aVar.b(), z10);
        if (aVar.a() == 0) {
            Rational rationalN2 = n(aVar.b(), z10);
            ArrayList arrayList = new ArrayList(map.keySet());
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                Rational rational2 = (Rational) obj;
                if (!rational2.equals(rationalN2)) {
                    map.remove(rational2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(map.keySet());
        Collections.sort(arrayList2, new b.a(rationalN, rational));
        LinkedHashMap<Rational, List<Size>> linkedHashMap = new LinkedHashMap<>();
        int size2 = arrayList2.size();
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            Rational rational3 = (Rational) obj2;
            linkedHashMap.put(rational3, map.get(rational3));
        }
        return linkedHashMap;
    }

    @o0
    private List<Size> c(@o0 List<Size> list, @o0 androidx.camera.core.resolutionselector.c cVar, int i10) {
        if (cVar.a() != 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(this.f5052a.x(i10));
        Collections.sort(arrayList, new androidx.camera.core.impl.utils.g(true));
        return arrayList;
    }

    private static void d(@o0 LinkedHashMap<Rational, List<Size>> linkedHashMap, @o0 Size size) {
        int iC = androidx.camera.core.internal.utils.c.c(size);
        Iterator<Rational> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            List<Size> list = linkedHashMap.get(it.next());
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (androidx.camera.core.internal.utils.c.c(size2) <= iC) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    @o0
    private static List<Size> e(@o0 List<Size> list, @q0 androidx.camera.core.resolutionselector.b bVar, int i10, int i11, int i12) {
        if (bVar == null) {
            return list;
        }
        List<Size> listA = bVar.a(new ArrayList(list), androidx.camera.core.impl.utils.e.b(androidx.camera.core.impl.utils.e.c(i10), i11, i12 == 1));
        if (list.containsAll(listA)) {
            return listA;
        }
        throw new IllegalArgumentException("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
    }

    private static void f(@o0 LinkedHashMap<Rational, List<Size>> linkedHashMap, @q0 androidx.camera.core.resolutionselector.d dVar) {
        if (dVar == null) {
            return;
        }
        Iterator<Rational> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            g(linkedHashMap.get(it.next()), dVar);
        }
    }

    private static void g(@o0 List<Size> list, @o0 androidx.camera.core.resolutionselector.d dVar) {
        if (list.isEmpty()) {
            return;
        }
        int iB = dVar.b();
        if (dVar.equals(androidx.camera.core.resolutionselector.d.f5549c)) {
            return;
        }
        Size sizeA = dVar.a();
        if (iB == 0) {
            s(list, sizeA);
            return;
        }
        if (iB == 1) {
            q(list, sizeA, true);
            return;
        }
        if (iB == 2) {
            q(list, sizeA, false);
        } else if (iB == 3) {
            r(list, sizeA, true);
        } else {
            if (iB != 4) {
                return;
            }
            r(list, sizeA, false);
        }
    }

    @o0
    private Rational h(@o0 Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    @q0
    private Rational i(@o0 h0 h0Var) {
        List listB = h0Var.B(256);
        if (listB.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(listB, new androidx.camera.core.impl.utils.g(false));
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @o0
    private List<Size> j(@q0 List<Pair<Integer, Size[]>> list, int i10) {
        List listL = l(list, i10);
        if (listL == null) {
            listL = this.f5052a.B(i10);
        }
        ArrayList arrayList = new ArrayList(listL);
        Collections.sort(arrayList, new androidx.camera.core.impl.utils.g(true));
        if (arrayList.isEmpty()) {
            j2.q("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + i10 + ".");
        }
        return arrayList;
    }

    @o0
    static List<Rational> k(@o0 List<Size> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(androidx.camera.core.impl.utils.b.f4706a);
        arrayList.add(androidx.camera.core.impl.utils.b.f4708c);
        for (Size size : list) {
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                int size2 = arrayList.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size2) {
                        arrayList.add(rational);
                        break;
                    }
                    Object obj = arrayList.get(i10);
                    i10++;
                    if (androidx.camera.core.impl.utils.b.b(size, (Rational) obj, androidx.camera.core.internal.utils.c.f5072c)) {
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    @q0
    private List<Size> l(@q0 List<Pair<Integer, Size[]>> list, int i10) {
        Size[] sizeArr;
        if (list != null) {
            for (Pair<Integer, Size[]> pair : list) {
                if (((Integer) pair.first).intValue() == i10) {
                    sizeArr = (Size[]) pair.second;
                    break;
                }
            }
            sizeArr = null;
        } else {
            sizeArr = null;
        }
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }

    @q0
    static Rational n(int i10, boolean z10) {
        if (i10 == -1) {
            return null;
        }
        if (i10 == 0) {
            return z10 ? androidx.camera.core.impl.utils.b.f4706a : androidx.camera.core.impl.utils.b.f4707b;
        }
        if (i10 == 1) {
            return z10 ? androidx.camera.core.impl.utils.b.f4708c : androidx.camera.core.impl.utils.b.f4709d;
        }
        j2.c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i10);
        return null;
    }

    static Map<Rational, List<Size>> o(@o0 List<Size> list) {
        HashMap map = new HashMap();
        ArrayList arrayList = (ArrayList) k(list);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            map.put((Rational) obj, new ArrayList());
        }
        for (Size size2 : list) {
            for (Rational rational : map.keySet()) {
                if (androidx.camera.core.impl.utils.b.b(size2, rational, androidx.camera.core.internal.utils.c.f5072c)) {
                    ((List) map.get(rational)).add(size2);
                }
            }
        }
        return map;
    }

    @o0
    public static List<Size> p(@o0 androidx.camera.core.resolutionselector.c cVar, @o0 List<Size> list, @q0 Size size, int i10, @o0 Rational rational, int i11, int i12) {
        LinkedHashMap<Rational, List<Size>> linkedHashMapA = a(list, cVar.b(), rational);
        if (size != null) {
            d(linkedHashMapA, size);
        }
        f(linkedHashMapA, cVar.d());
        ArrayList arrayList = new ArrayList();
        Iterator<List<Size>> it = linkedHashMapA.values().iterator();
        while (it.hasNext()) {
            for (Size size2 : it.next()) {
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        return e(arrayList, cVar.c(), i10, i11, i12);
    }

    static void q(@o0 List<Size> list, @o0 Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    private static void r(@o0 List<Size> list, @o0 Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Size size2 = list.get(i10);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    private static void s(@o0 List<Size> list, @o0 Size size) {
        boolean zContains = list.contains(size);
        list.clear();
        if (zContains) {
            list.add(size);
        }
    }

    @o0
    public List<Size> m(@o0 s3<?> s3Var) {
        u1 u1Var = (u1) s3Var;
        List listC = u1Var.C(null);
        if (listC != null) {
            return listC;
        }
        androidx.camera.core.resolutionselector.c cVarA0 = u1Var.a0(null);
        List<Size> listJ = j(u1Var.m(null), s3Var.getInputFormat());
        if (cVarA0 == null) {
            return this.f5056e.f(listJ, s3Var);
        }
        Size sizeK = ((u1) s3Var).k(null);
        int iZ = u1Var.z(0);
        if (!s3Var.M(false)) {
            listJ = c(listJ, cVarA0, s3Var.getInputFormat());
        }
        return p(u1Var.S(), listJ, sizeK, iZ, this.f5055d, this.f5053b, this.f5054c);
    }
}