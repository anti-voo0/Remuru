package androidx.camera.core.streamsharing;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.camera.core.impl.g2;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.utils.y;
import androidx.camera.core.j2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: ResolutionsMerger.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f5561h = "ResolutionsMerger";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final double f5562i = Math.sqrt(2.3703703703703702d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final Size f5563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Rational f5564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final Rational f5565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final Set<s3<?>> f5566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final androidx.camera.core.internal.k f5567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    private final h0 f5568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final Map<s3<?>, List<Size>> f5569g;

    /* JADX INFO: compiled from: ResolutionsMerger.java */
    private static class a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final Rational f5570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5571b;

        a(@o0 Rational rational, boolean z10) {
            this.f5570a = rational;
            this.f5571b = z10;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(@o0 Rational rational, @o0 Rational rational2) {
            float fC = b.c(rational, this.f5570a);
            float fC2 = b.c(rational2, this.f5570a);
            return this.f5571b ? Float.compare(fC2, fC) : Float.compare(fC, fC2);
        }
    }

    b(@o0 i0 i0Var, @o0 Set<s3<?>> set) {
        this(y.p(i0Var.m().p()), i0Var.f(), set);
    }

    private static boolean A(@o0 Collection<Size> collection, @o0 Size size) {
        Iterator<Size> it = collection.iterator();
        while (it.hasNext()) {
            if (!y(it.next(), size)) {
                return true;
            }
        }
        return false;
    }

    private boolean B(@o0 Rational rational, @o0 Size size) {
        if (this.f5564b.equals(rational) || androidx.camera.core.impl.utils.b.a(size, rational)) {
            return false;
        }
        return b(this.f5564b.floatValue(), rational.floatValue(), N(size).floatValue());
    }

    private boolean C(@o0 Size size, @o0 Size size2) {
        return B(N(size), size2);
    }

    private boolean D() {
        Iterator it = ((HashSet) l()).iterator();
        while (it.hasNext()) {
            if (!androidx.camera.core.impl.utils.b.a((Size) it.next(), this.f5565c)) {
                return true;
            }
        }
        return false;
    }

    @o0
    private static List<Size> E(@o0 List<Size> list) {
        return list.isEmpty() ? list : new ArrayList(new LinkedHashSet(list));
    }

    @o0
    @m1
    static Rect F(@o0 Rect rect) {
        return new Rect(rect.top, rect.left, rect.bottom, rect.right);
    }

    @o0
    private List<Size> G(@o0 List<Size> list, boolean z10) {
        HashMap map = (HashMap) x(list);
        ArrayList arrayList = new ArrayList(map.keySet());
        K(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Rational rational = (Rational) obj;
            if (!rational.equals(androidx.camera.core.impl.utils.b.f4708c) && !rational.equals(androidx.camera.core.impl.utils.b.f4706a)) {
                List<Size> list2 = (List) map.get(rational);
                Objects.requireNonNull(list2);
                arrayList2.addAll(I(rational, list2, z10));
            }
        }
        return arrayList2;
    }

    @o0
    private List<Size> H(@o0 List<Size> list) {
        ArrayList arrayList = new ArrayList();
        if (D()) {
            arrayList.addAll(I(this.f5564b, list, false));
        }
        arrayList.addAll(I(this.f5565c, list, false));
        arrayList.addAll(G(list, false));
        if (arrayList.isEmpty()) {
            j2.q("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(G(list, true));
        }
        j2.a("ResolutionsMerger", "Parent resolutions: " + arrayList);
        return arrayList;
    }

    private List<Size> I(@o0 Rational rational, @o0 List<Size> list, boolean z10) {
        List<Size> listG = g(rational, list);
        L(listG);
        HashSet hashSet = new HashSet(listG);
        Iterator<s3<?>> it = this.f5566d.iterator();
        while (it.hasNext()) {
            List<Size> listV = v(it.next());
            if (!z10) {
                listV = d(rational, listV);
            }
            if (listV.isEmpty()) {
                return new ArrayList();
            }
            listG = f(listV, listG);
            hashSet.retainAll(p(listV, listG));
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : listG) {
            if (!hashSet.contains(size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private boolean J() {
        boolean z10;
        androidx.camera.core.resolutionselector.c cVarA0;
        Iterator<s3<?>> it = this.f5566d.iterator();
        while (true) {
            z10 = false;
            if (!it.hasNext()) {
                break;
            }
            s3<?> next = it.next();
            if (!next.M(false) && (next instanceof u1) && (cVarA0 = ((u1) next).a0(null)) != null) {
                z10 = true;
                if (cVarA0.a() == 1) {
                    break;
                }
            }
        }
        return z10;
    }

    private void K(@o0 List<Rational> list) {
        Collections.sort(list, new a(M(this.f5563a), true));
    }

    @m1
    static void L(@o0 List<Size> list) {
        Collections.sort(list, new androidx.camera.core.impl.utils.g(true));
    }

    @o0
    private static Rational M(@o0 Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    @o0
    private static Rational N(@o0 Size size) {
        Rational rational = androidx.camera.core.impl.utils.b.f4706a;
        Size size2 = androidx.camera.core.internal.utils.c.f5072c;
        if (androidx.camera.core.impl.utils.b.b(size, rational, size2)) {
            return rational;
        }
        Rational rational2 = androidx.camera.core.impl.utils.b.f4708c;
        return androidx.camera.core.impl.utils.b.b(size, rational2, size2) ? rational2 : M(size);
    }

    private boolean b(float f10, float f11, float f12) {
        if (f10 != f11 && f11 != f12) {
            if (f10 > f11) {
                return f11 < f12;
            }
            if (f11 > f12) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float c(@o0 Rational rational, @o0 Rational rational2) {
        float fFloatValue = rational.floatValue();
        float fFloatValue2 = rational2.floatValue();
        return fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
    }

    @o0
    private List<Size> d(@o0 Rational rational, @o0 List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (!B(rational, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    private static List<Size> e(@o0 List<Size> list) {
        Rational rationalM;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            Iterator it = map.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    rationalM = null;
                    break;
                }
                rationalM = (Rational) it.next();
                if (androidx.camera.core.impl.utils.b.a(size, rationalM)) {
                    break;
                }
            }
            if (rationalM != null) {
                Size size2 = (Size) map.get(rationalM);
                Objects.requireNonNull(size2);
                if (size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth() || (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight())) {
                }
            } else {
                rationalM = M(size);
            }
            arrayList.add(size);
            map.put(rationalM, size);
        }
        return arrayList;
    }

    @o0
    @m1
    static List<Size> f(@o0 Collection<Size> collection, @o0 List<Size> list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (A(collection, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    @o0
    @m1
    static List<Size> g(@o0 Rational rational, @o0 List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (androidx.camera.core.impl.utils.b.a(size, rational)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    @o0
    private static Rational h(@o0 Size size) {
        return ((double) size.getWidth()) / ((double) size.getHeight()) > f5562i ? androidx.camera.core.impl.utils.b.f4708c : androidx.camera.core.impl.utils.b.f4706a;
    }

    @o0
    private List<Size> i() {
        return this.f5568f.x(34);
    }

    @o0
    private List<Size> j() {
        return this.f5568f.B(34);
    }

    @o0
    private static Rect k(@o0 Rational rational, @o0 Size size) {
        RectF rectF;
        RectF rectF2;
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rationalM = M(size);
        if (rational.floatValue() == rationalM.floatValue()) {
            rectF2 = new RectF(0.0f, 0.0f, width, height);
        } else {
            if (rational.floatValue() > rationalM.floatValue()) {
                float f10 = width;
                float fFloatValue = f10 / rational.floatValue();
                float f11 = (height - fFloatValue) / 2.0f;
                rectF = new RectF(0.0f, f11, f10, fFloatValue + f11);
            } else {
                float f12 = height;
                float fFloatValue2 = rational.floatValue() * f12;
                float f13 = (width - fFloatValue2) / 2.0f;
                rectF = new RectF(f13, 0.0f, fFloatValue2 + f13, f12);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    @o0
    private Set<Size> l() {
        HashSet hashSet = new HashSet();
        Iterator<s3<?>> it = this.f5566d.iterator();
        while (it.hasNext()) {
            hashSet.addAll(v(it.next()));
        }
        return hashSet;
    }

    @o0
    @m1
    static Rect m(@o0 Size size, @o0 Size size2) {
        return k(M(size2), size);
    }

    @o0
    private static Rational n(@o0 Rational rational) {
        Rational rational2 = androidx.camera.core.impl.utils.b.f4706a;
        if (rational.equals(rational2)) {
            return androidx.camera.core.impl.utils.b.f4708c;
        }
        if (rational.equals(androidx.camera.core.impl.utils.b.f4708c)) {
            return rational2;
        }
        throw new IllegalArgumentException("Invalid sensor aspect-ratio: " + rational);
    }

    @o0
    @m1
    static List<Size> p(@o0 Collection<Size> collection, @o0 List<Size> list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        List<Size> listE = E(list);
        ArrayList arrayList = new ArrayList();
        for (Size size : listE) {
            if (z(collection, size)) {
                arrayList.add(size);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    @o0
    private Pair<Rect, Size> t(@o0 Rect rect, @o0 s3<?> s3Var, boolean z10) {
        Size sizeQ;
        if (z10) {
            sizeQ = r(y.p(rect), s3Var);
        } else {
            Size sizeP = y.p(rect);
            sizeQ = q(sizeP, s3Var);
            rect = m(sizeP, sizeQ);
        }
        return new Pair<>(rect, sizeQ);
    }

    @o0
    private static Rational u(@o0 Size size) {
        Rational rationalH = h(size);
        j2.a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + size + ") is " + rationalH + ".");
        return rationalH;
    }

    @o0
    private List<Size> v(@o0 s3<?> s3Var) {
        if (!this.f5566d.contains(s3Var)) {
            throw new IllegalArgumentException("Invalid child config: " + s3Var);
        }
        if (this.f5569g.containsKey(s3Var)) {
            List<Size> list = this.f5569g.get(s3Var);
            Objects.requireNonNull(list);
            return list;
        }
        List<Size> listE = e(this.f5567e.m(s3Var));
        this.f5569g.put(s3Var, listE);
        return listE;
    }

    @o0
    private static List<Size> w(@o0 List<Pair<Integer, Size[]>> list) {
        for (Pair<Integer, Size[]> pair : list) {
            if (((Integer) pair.first).equals(34)) {
                return Arrays.asList((Size[]) pair.second);
            }
        }
        return new ArrayList();
    }

    @o0
    private Map<Rational, List<Size>> x(@o0 List<Size> list) {
        List arrayList;
        HashMap map = new HashMap();
        Rational rational = androidx.camera.core.impl.utils.b.f4706a;
        map.put(rational, new ArrayList());
        Rational rational2 = androidx.camera.core.impl.utils.b.f4708c;
        map.put(rational2, new ArrayList());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rational);
        arrayList2.add(rational2);
        for (Size size : list) {
            if (size.getHeight() > 0) {
                int size2 = arrayList2.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size2) {
                        arrayList = null;
                        break;
                    }
                    Object obj = arrayList2.get(i10);
                    i10++;
                    Rational rational3 = (Rational) obj;
                    if (androidx.camera.core.impl.utils.b.b(size, rational3, androidx.camera.core.internal.utils.c.f5072c)) {
                        arrayList = (List) map.get(rational3);
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Rational rationalM = M(size);
                    arrayList2.add(rationalM);
                    map.put(rationalM, arrayList);
                }
                arrayList.add(size);
            }
        }
        return map;
    }

    @m1
    static boolean y(@o0 Size size, @o0 Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    private static boolean z(@o0 Collection<Size> collection, @o0 Size size) {
        Iterator<Size> it = collection.iterator();
        while (it.hasNext()) {
            if (y(it.next(), size)) {
                return false;
            }
        }
        return true;
    }

    @o0
    List<Size> o(@o0 g2 g2Var) {
        List<Size> listJ = j();
        if (J()) {
            ArrayList arrayList = new ArrayList(listJ);
            arrayList.addAll(i());
            listJ = arrayList;
        }
        List list = (List) g2Var.f(u1.f4696u, null);
        if (list != null) {
            listJ = w(list);
        }
        return H(listJ);
    }

    @o0
    @m1
    Size q(@o0 Size size, @o0 s3<?> s3Var) {
        List<Size> listV = v(s3Var);
        for (Size size2 : listV) {
            if (!C(size, size2) && !y(size2, size)) {
                return size2;
            }
        }
        for (Size size3 : listV) {
            if (!y(size3, size)) {
                return size3;
            }
        }
        return size;
    }

    @o0
    @m1
    Size r(@o0 Size size, @o0 s3<?> s3Var) {
        Iterator<Size> it = v(s3Var).iterator();
        while (it.hasNext()) {
            Size sizeP = y.p(m(it.next(), size));
            if (!y(sizeP, size)) {
                return sizeP;
            }
        }
        return size;
    }

    @o0
    Pair<Rect, Size> s(@o0 s3<?> s3Var, @o0 Rect rect, int i10, boolean z10) {
        boolean z11;
        if (y.j(i10)) {
            rect = F(rect);
            z11 = true;
        } else {
            z11 = false;
        }
        Pair<Rect, Size> pairT = t(rect, s3Var, z10);
        Rect rectF = (Rect) pairT.first;
        Size sizeS = (Size) pairT.second;
        if (z11) {
            sizeS = y.s(sizeS);
            rectF = F(rectF);
        }
        return new Pair<>(rectF, sizeS);
    }

    private b(@o0 Size size, @o0 h0 h0Var, @o0 Set<s3<?>> set) {
        this(size, h0Var, set, new androidx.camera.core.internal.k(h0Var, size));
    }

    @m1
    b(@o0 Size size, @o0 h0 h0Var, @o0 Set<s3<?>> set, @o0 androidx.camera.core.internal.k kVar) {
        this.f5569g = new HashMap();
        this.f5563a = size;
        Rational rationalU = u(size);
        this.f5564b = rationalU;
        this.f5565c = n(rationalU);
        this.f5568f = h0Var;
        this.f5566d = set;
        this.f5567e = kVar;
    }
}