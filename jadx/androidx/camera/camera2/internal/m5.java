package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.f3;
import androidx.camera.core.impl.h3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: SupportedSurfaceCombination.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
final class m5 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f3674z = "SupportedSurfaceCombination";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f3683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final h f3684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.w f3685k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.f f3686l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f3687m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f3688n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3689o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3690p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3691q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3692r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f3693s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.m1
    androidx.camera.core.impl.i3 f3694t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.o0
    private final v3 f3696v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final w3 f3699y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<androidx.camera.core.impl.g3> f3675a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<androidx.camera.core.impl.g3> f3676b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<androidx.camera.core.impl.g3> f3677c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<androidx.camera.core.impl.g3> f3678d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<b, List<androidx.camera.core.impl.g3>> f3679e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<androidx.camera.core.impl.g3> f3680f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<androidx.camera.core.impl.g3> f3681g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<androidx.camera.core.impl.g3> f3682h = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    List<Integer> f3695u = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.x f3697w = new androidx.camera.camera2.internal.compat.workaround.x();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.t f3698x = new androidx.camera.camera2.internal.compat.workaround.t();

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    @androidx.annotation.x0(23)
    static class a {
        private a() {
        }

        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    /* JADX INFO: compiled from: SupportedSurfaceCombination.java */
    @r5.c
    static abstract class b {
        b() {
        }

        @androidx.annotation.o0
        static b e(int i10, int i11, boolean z10, boolean z11) {
            return new g(i10, i11, z10, z11);
        }

        abstract int a();

        abstract int b();

        abstract boolean c();

        abstract boolean d();
    }

    m5(@androidx.annotation.o0 Context context, @androidx.annotation.o0 String str, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.k0 k0Var, @androidx.annotation.o0 h hVar) throws CameraUnavailableException {
        this.f3688n = false;
        this.f3689o = false;
        this.f3690p = false;
        this.f3691q = false;
        this.f3692r = false;
        this.f3693s = false;
        str.getClass();
        this.f3683i = str;
        hVar.getClass();
        this.f3684j = hVar;
        this.f3686l = new androidx.camera.camera2.internal.compat.workaround.f();
        this.f3696v = v3.c(context);
        try {
            androidx.camera.camera2.internal.compat.w wVarD = k0Var.d(str);
            this.f3685k = wVarD;
            Integer num = (Integer) wVarD.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f3687m = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) wVarD.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 3) {
                        this.f3688n = true;
                    } else if (i10 == 6) {
                        this.f3689o = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i10 == 16) {
                        this.f3692r = true;
                    }
                }
            }
            w3 w3Var = new w3(this.f3685k);
            this.f3699y = w3Var;
            k();
            if (this.f3692r) {
                n();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f3690p = zHasSystemFeature;
            if (zHasSystemFeature) {
                h();
            }
            if (w3Var.d()) {
                g();
            }
            if (M()) {
                m();
            }
            boolean zH = k5.h(this.f3685k);
            this.f3691q = zH;
            if (zH) {
                j();
            }
            boolean zA = e6.a(this.f3685k);
            this.f3693s = zA;
            if (zA) {
                i();
            }
            l();
        } catch (CameraAccessExceptionCompat e10) {
            throw e3.a(e10);
        }
    }

    private static int A(@androidx.annotation.o0 Map<androidx.camera.core.impl.s3<?>, androidx.camera.core.m0> map) {
        Iterator<androidx.camera.core.m0> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next().a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private List<androidx.camera.core.impl.g3> C(@androidx.annotation.o0 b bVar) {
        List<androidx.camera.core.impl.g3> list;
        if (this.f3679e.containsKey(bVar)) {
            return this.f3679e.get(bVar);
        }
        ArrayList arrayList = new ArrayList();
        if (bVar.d()) {
            list = arrayList;
            if (bVar.a() == 0) {
                arrayList.addAll(this.f3681g);
                list = arrayList;
            }
        } else if (bVar.b() == 8) {
            int iA = bVar.a();
            if (iA == 1) {
                list = this.f3677c;
            } else if (iA != 2) {
                arrayList.addAll(bVar.c() ? this.f3678d : this.f3675a);
                list = arrayList;
            } else {
                arrayList.addAll(this.f3676b);
                arrayList.addAll(this.f3675a);
                list = arrayList;
            }
        } else {
            list = arrayList;
            if (bVar.b() == 10) {
                list = arrayList;
                if (bVar.a() == 0) {
                    arrayList.addAll(this.f3680f);
                    list = arrayList;
                }
            }
        }
        this.f3679e.put(bVar, list);
        return list;
    }

    private Pair<List<androidx.camera.core.impl.h3>, Integer> D(int i10, List<androidx.camera.core.impl.a> list, List<Size> list2, List<androidx.camera.core.impl.s3<?>> list3, List<Integer> list4, int i11, @androidx.annotation.q0 Map<Integer, androidx.camera.core.impl.a> map, @androidx.annotation.q0 Map<Integer, androidx.camera.core.impl.s3<?>> map2) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.a aVar : list) {
            arrayList.add(aVar.g());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), aVar);
            }
        }
        for (int i12 = 0; i12 < list2.size(); i12++) {
            Size size = list2.get(i12);
            androidx.camera.core.impl.s3<?> s3Var = list3.get(list4.get(i12).intValue());
            int inputFormat = s3Var.getInputFormat();
            arrayList.add(androidx.camera.core.impl.h3.h(i10, inputFormat, size, G(inputFormat)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), s3Var);
            }
            i11 = F(i11, s3Var.getInputFormat(), size);
        }
        return new Pair<>(arrayList, Integer.valueOf(i11));
    }

    @androidx.annotation.q0
    private Range<Integer> E(@androidx.annotation.o0 List<androidx.camera.core.impl.a> list, @androidx.annotation.o0 List<androidx.camera.core.impl.s3<?>> list2, @androidx.annotation.o0 List<Integer> list3) {
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        Range<Integer> rangeH = null;
        while (it.hasNext()) {
            rangeH = H(it.next().h(), rangeH);
        }
        Iterator<Integer> it2 = list3.iterator();
        while (it2.hasNext()) {
            rangeH = H(list2.get(it2.next().intValue()).b0(null), rangeH);
        }
        return rangeH;
    }

    private int F(int i10, int i11, Size size) {
        return Math.min(i10, r(this.f3685k, i11, size));
    }

    private Range<Integer> H(Range<Integer> range, Range<Integer> range2) {
        if (range2 == null) {
            return range;
        }
        if (range != null) {
            try {
                return range2.intersect(range);
            } catch (IllegalArgumentException unused) {
            }
        }
        return range2;
    }

    private static List<Integer> I(List<androidx.camera.core.impl.s3<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<androidx.camera.core.impl.s3<?>> it = list.iterator();
        while (it.hasNext()) {
            int iW = it.next().w(0);
            if (!arrayList2.contains(Integer.valueOf(iW))) {
                arrayList2.add(Integer.valueOf(iW));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            int iIntValue = ((Integer) obj).intValue();
            for (androidx.camera.core.impl.s3<?> s3Var : list) {
                if (iIntValue == s3Var.w(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(s3Var)));
                }
            }
        }
        return arrayList;
    }

    private static boolean L(@androidx.annotation.o0 List<androidx.camera.core.impl.a> list, @androidx.annotation.o0 Map<androidx.camera.core.impl.s3<?>, List<Size>> map) {
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().d() == 4101) {
                return true;
            }
        }
        Iterator<androidx.camera.core.impl.s3<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().getInputFormat() == 4101) {
                return true;
            }
        }
        return false;
    }

    private boolean M() {
        int[] iArrB = this.f3685k.c().b();
        if (iArrB == null) {
            return false;
        }
        for (int i10 : iArrB) {
            if (i10 == 4101) {
                return true;
            }
        }
        return false;
    }

    private boolean N(@androidx.annotation.o0 b bVar, @androidx.annotation.o0 List<androidx.camera.core.impl.a> list, @androidx.annotation.o0 Map<androidx.camera.core.impl.s3<?>, List<Size>> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().g());
        }
        androidx.camera.core.impl.utils.g gVar = new androidx.camera.core.impl.utils.g(false);
        for (androidx.camera.core.impl.s3<?> s3Var : map.keySet()) {
            List<Size> list2 = map.get(s3Var);
            androidx.core.util.t.b((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + s3Var + ".");
            Size size = (Size) Collections.min(list2, gVar);
            int inputFormat = s3Var.getInputFormat();
            arrayList.add(androidx.camera.core.impl.h3.h(bVar.a(), inputFormat, size, G(inputFormat)));
        }
        return c(bVar, arrayList);
    }

    private void O() {
        this.f3696v.g();
        if (this.f3694t == null) {
            l();
        } else {
            this.f3694t = androidx.camera.core.impl.i3.a(this.f3694t.b(), this.f3694t.j(), this.f3696v.f(), this.f3694t.h(), this.f3694t.f(), this.f3694t.d(), this.f3694t.l());
        }
    }

    private void Q(@androidx.annotation.o0 Map<Integer, Size> map, int i10) {
        Size sizeS = s(this.f3685k.c().e(), i10, true);
        if (sizeS != null) {
            map.put(Integer.valueOf(i10), sizeS);
        }
    }

    private void R(@androidx.annotation.o0 Map<Integer, Size> map, @androidx.annotation.o0 Size size, int i10) {
        if (this.f3690p) {
            Size sizeS = s(this.f3685k.c().e(), i10, false);
            Integer numValueOf = Integer.valueOf(i10);
            if (sizeS != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeS), new androidx.camera.core.impl.utils.g(false));
            }
            map.put(numValueOf, size);
        }
    }

    private void S(@androidx.annotation.o0 Map<Integer, Size> map, int i10) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.f3692r || (streamConfigurationMap = (StreamConfigurationMap) this.f3685k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i10), s(streamConfigurationMap, i10, true));
    }

    private void b() {
    }

    private static Range<Integer> d(Range<Integer> range, Range<Integer> range2, Range<Integer> range3) {
        double dW = w(range2.intersect(range));
        double dW2 = w(range3.intersect(range));
        double dW3 = dW2 / ((double) w(range3));
        double dW4 = dW / ((double) w(range2));
        return (dW2 <= dW ? dW2 != dW ? dW4 >= 0.5d || dW3 <= dW4 : dW3 <= dW4 && (dW3 != dW4 || ((Integer) range3.getLower()).intValue() <= ((Integer) range2.getLower()).intValue()) : dW3 < 0.5d && dW3 < dW4) ? range2 : range3;
    }

    @androidx.annotation.o0
    private b e(int i10, @androidx.annotation.o0 Map<androidx.camera.core.impl.s3<?>, androidx.camera.core.m0> map, boolean z10, boolean z11) {
        int iA = A(map);
        if (i10 != 0 && z11) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", this.f3683i, androidx.camera.core.impl.j0.a(i10)));
        }
        if (i10 == 0 || iA != 10) {
            return new g(i10, iA, z10, z11);
        }
        throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.f3683i, androidx.camera.core.impl.j0.a(i10)));
    }

    @androidx.annotation.o0
    private Map<androidx.camera.core.impl.s3<?>, List<Size>> f(@androidx.annotation.o0 Map<androidx.camera.core.impl.s3<?>, List<Size>> map, @androidx.annotation.o0 b bVar, @androidx.annotation.q0 Range<Integer> range) {
        HashMap map2 = new HashMap();
        for (androidx.camera.core.impl.s3<?> s3Var : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            for (Size size : map.get(s3Var)) {
                int inputFormat = s3Var.getInputFormat();
                h3.a aVarC = androidx.camera.core.impl.h3.h(bVar.a(), inputFormat, size, G(inputFormat)).c();
                int iR = range != null ? r(this.f3685k, inputFormat, size) : Integer.MAX_VALUE;
                Set hashSet = (Set) map3.get(aVarC);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map3.put(aVarC, hashSet);
                }
                if (!hashSet.contains(Integer.valueOf(iR))) {
                    arrayList.add(size);
                    hashSet.add(Integer.valueOf(iR));
                }
            }
            map2.put(s3Var, arrayList);
        }
        return map2;
    }

    private void g() {
        this.f3680f.addAll(w4.b());
    }

    private void h() {
        this.f3677c.addAll(w4.d());
    }

    private void i() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f3678d.addAll(w4.i());
        }
    }

    private void j() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f3682h.addAll(w4.k());
        }
    }

    private void k() {
        this.f3675a.addAll(w4.a(this.f3687m, this.f3688n, this.f3689o));
        this.f3675a.addAll(this.f3686l.a(this.f3683i));
    }

    private void l() {
        this.f3694t = androidx.camera.core.impl.i3.a(androidx.camera.core.internal.utils.c.f5072c, new HashMap(), this.f3696v.f(), new HashMap(), x(), new HashMap(), new HashMap());
    }

    private void m() {
        this.f3681g.addAll(w4.l());
    }

    private void n() {
        this.f3676b.addAll(w4.m());
    }

    private List<List<Size>> o(List<List<Size>> list) {
        Iterator<List<Size>> it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= it.next().size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / list.get(0).size();
        int i11 = size;
        for (int i12 = 0; i12 < list.size(); i12++) {
            List<Size> list2 = list.get(i12);
            for (int i13 = 0; i13 < size; i13++) {
                ((List) arrayList.get(i13)).add(list2.get((i13 % i11) / size2));
            }
            if (i12 < list.size() - 1) {
                i11 = size2;
                size2 /= list.get(i12 + 1).size();
            }
        }
        return arrayList;
    }

    @androidx.annotation.o0
    private Range<Integer> q(@androidx.annotation.q0 Range<Integer> range, int i10) {
        if (range != null) {
            Range<Integer> rangeD = androidx.camera.core.impl.f3.f4514a;
            if (!range.equals(rangeD)) {
                Range<Integer>[] rangeArr = (Range[]) this.f3685k.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                if (rangeArr == null) {
                    return rangeD;
                }
                Range<T> range2 = new Range<>(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i10)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i10)));
                int iW = 0;
                for (Range<Integer> range3 : rangeArr) {
                    if (i10 >= ((Integer) range3.getLower()).intValue()) {
                        if (rangeD.equals(androidx.camera.core.impl.f3.f4514a)) {
                            rangeD = range3;
                        }
                        if (range3.equals(range2)) {
                            return range3;
                        }
                        try {
                            int iW2 = w(range3.intersect(range2));
                            if (iW == 0) {
                                iW = iW2;
                            } else {
                                if (iW2 >= iW) {
                                    rangeD = d(range2, rangeD, range3);
                                    iW = w(range2.intersect(rangeD));
                                }
                                range3 = rangeD;
                            }
                        } catch (IllegalArgumentException unused) {
                            if (iW != 0 || (v(range3, range2) >= v(rangeD, range2) && (v(range3, range2) != v(rangeD, range2) || (((Integer) range3.getLower()).intValue() <= ((Integer) rangeD.getUpper()).intValue() && w(range3) >= w(rangeD))))) {
                            }
                        }
                        rangeD = range3;
                    }
                }
                return rangeD;
            }
        }
        return androidx.camera.core.impl.f3.f4514a;
    }

    static int r(androidx.camera.camera2.internal.compat.w wVar, int i10, Size size) {
        try {
            return (int) (1.0E9d / ((StreamConfigurationMap) wVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(i10, size));
        } catch (Exception unused) {
            return 0;
        }
    }

    private Size s(StreamConfigurationMap streamConfigurationMap, int i10, boolean z10) {
        Size[] highResolutionOutputSizes;
        Size[] outputSizes = i10 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i10);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        androidx.camera.core.impl.utils.g gVar = new androidx.camera.core.impl.utils.g(false);
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), gVar);
        Size size2 = androidx.camera.core.internal.utils.c.f5070a;
        if (z10 && (highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i10)) != null && highResolutionOutputSizes.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(highResolutionOutputSizes), gVar);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), gVar);
    }

    private int t(@androidx.annotation.o0 List<androidx.camera.core.impl.a> list) {
        int iF = Integer.MAX_VALUE;
        for (androidx.camera.core.impl.a aVar : list) {
            iF = F(iF, aVar.d(), aVar.f());
        }
        return iF;
    }

    private static int v(Range<Integer> range, Range<Integer> range2) {
        androidx.core.util.t.o((range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    private static int w(Range<Integer> range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    @androidx.annotation.o0
    private Size x() {
        try {
            int i10 = Integer.parseInt(this.f3683i);
            CamcorderProfile camcorderProfileA = this.f3684j.b(i10, 1) ? this.f3684j.a(i10, 1) : null;
            return camcorderProfileA != null ? new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight) : y(i10);
        } catch (NumberFormatException unused) {
            return z();
        }
    }

    @androidx.annotation.o0
    private Size y(int i10) {
        Size size = androidx.camera.core.internal.utils.c.f5073d;
        CamcorderProfile camcorderProfileA = this.f3684j.b(i10, 10) ? this.f3684j.a(i10, 10) : this.f3684j.b(i10, 8) ? this.f3684j.a(i10, 8) : this.f3684j.b(i10, 12) ? this.f3684j.a(i10, 12) : this.f3684j.b(i10, 6) ? this.f3684j.a(i10, 6) : this.f3684j.b(i10, 5) ? this.f3684j.a(i10, 5) : this.f3684j.b(i10, 4) ? this.f3684j.a(i10, 4) : null;
        return camcorderProfileA != null ? new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight) : size;
    }

    @androidx.annotation.o0
    private Size z() {
        Size[] outputSizes = this.f3685k.c().e().getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return androidx.camera.core.internal.utils.c.f5073d;
        }
        Arrays.sort(outputSizes, new androidx.camera.core.impl.utils.g(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = androidx.camera.core.internal.utils.c.f5075f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return androidx.camera.core.internal.utils.c.f5073d;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.annotation.o0
    Pair<Map<androidx.camera.core.impl.s3<?>, androidx.camera.core.impl.f3>, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.f3>> B(int i10, @androidx.annotation.o0 List<androidx.camera.core.impl.a> list, @androidx.annotation.o0 Map<androidx.camera.core.impl.s3<?>, List<Size>> map, boolean z10, boolean z11) {
        HashMap map2;
        HashMap map3;
        Map<androidx.camera.core.impl.s3<?>, androidx.camera.core.m0> map4;
        ArrayList arrayList;
        int i11;
        HashMap map5;
        List<Integer> list2;
        List<androidx.camera.core.impl.h3> list3;
        List<androidx.camera.core.impl.h3> list4;
        String str;
        String str2;
        HashMap map6;
        HashMap map7;
        int i12;
        int iIntValue;
        List<Size> list5;
        List<Size> list6;
        HashMap map8;
        List<Size> list7;
        boolean z12;
        m5 m5Var = this;
        m5Var.O();
        ArrayList arrayList2 = new ArrayList(map.keySet());
        List<Integer> listI = I(arrayList2);
        Map<androidx.camera.core.impl.s3<?>, androidx.camera.core.m0> mapG = m5Var.f3699y.g(list, arrayList2, listI);
        b bVarE = m5Var.e(i10, mapG, z10, L(list, map));
        boolean zN = m5Var.N(bVarE, list, map);
        String str3 = " New configs: ";
        String str4 = "No supported surface combination is found for camera device - Id : ";
        if (!zN) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + m5Var.f3683i + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList2);
        }
        Range<Integer> rangeE = m5Var.E(list, arrayList2, listI);
        Map<androidx.camera.core.impl.s3<?>, List<Size>> mapF = m5Var.f(map, bVarE, rangeE);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = (ArrayList) listI;
        int size = arrayList4.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList4.get(i13);
            int i14 = i13 + 1;
            androidx.camera.core.impl.s3 s3Var = (androidx.camera.core.impl.s3) arrayList2.get(((Integer) obj).intValue());
            arrayList3.add(m5Var.a((List) ((HashMap) mapF).get(s3Var), s3Var.getInputFormat()));
            i13 = i14;
            listI = listI;
        }
        List<Integer> list8 = listI;
        List<List<Size>> listO = m5Var.o(arrayList3);
        HashMap map9 = new HashMap();
        HashMap map10 = new HashMap();
        ArrayList arrayList5 = arrayList4;
        HashMap map11 = new HashMap();
        HashMap map12 = new HashMap();
        boolean zD = k5.d(list, arrayList2);
        int iT = m5Var.t(list);
        if (!m5Var.f3691q || zD) {
            map2 = map10;
            map3 = map11;
            map4 = mapG;
            arrayList = arrayList5;
            i11 = iT;
            map5 = map12;
            list2 = list8;
            list3 = null;
        } else {
            ArrayList arrayList6 = (ArrayList) listO;
            map4 = mapG;
            int size2 = arrayList6.size();
            int i15 = 0;
            List<androidx.camera.core.impl.h3> list9 = null;
            while (true) {
                if (i15 >= size2) {
                    m5Var = this;
                    arrayList = arrayList5;
                    map3 = map11;
                    list2 = list8;
                    i11 = iT;
                    map5 = map12;
                    z12 = zN;
                    map2 = map10;
                    break;
                }
                int i16 = i15 + 1;
                List<Size> list10 = (List) arrayList6.get(i15);
                m5Var = this;
                ArrayList arrayList7 = arrayList6;
                int i17 = size2;
                arrayList = arrayList5;
                list2 = list8;
                z12 = zN;
                map2 = map10;
                Pair<List<androidx.camera.core.impl.h3>, Integer> pairD = m5Var.D(i10, list, list10, arrayList2, list2, iT, map11, map12);
                map3 = map11;
                i11 = iT;
                map5 = map12;
                List<androidx.camera.core.impl.h3> listU = m5Var.u(bVarE, (List) pairD.first);
                if (listU != null && !k5.a(map3, map5, listU)) {
                    listU = null;
                }
                if (listU == null) {
                    list9 = listU;
                } else {
                    if (k5.c(m5Var.f3685k, listU)) {
                        list9 = listU;
                        break;
                    }
                    list9 = null;
                }
                map3.clear();
                map5.clear();
                map12 = map5;
                iT = i11;
                map10 = map2;
                zN = z12;
                i15 = i16;
                map11 = map3;
                list8 = list2;
                arrayList5 = arrayList;
                arrayList6 = arrayList7;
                size2 = i17;
            }
            if (list9 == null && !z12) {
                throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + m5Var.f3683i + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList2);
            }
            list3 = list9;
        }
        ArrayList arrayList8 = (ArrayList) listO;
        int size3 = arrayList8.size();
        int i18 = i11;
        int i19 = 0;
        boolean z13 = false;
        boolean z14 = false;
        List<Size> list11 = null;
        List<Size> list12 = null;
        int i20 = Integer.MAX_VALUE;
        int i21 = Integer.MAX_VALUE;
        while (true) {
            if (i19 >= size3) {
                list4 = list3;
                str = str3;
                str2 = str4;
                map6 = map3;
                map7 = map5;
                i12 = i21;
                iIntValue = i20;
                list5 = list11;
                list6 = list12;
                break;
            }
            int i22 = i19 + 1;
            List<Size> list13 = (List) arrayList8.get(i19);
            int i23 = size3;
            HashMap map13 = map5;
            int i24 = i18;
            str2 = str4;
            map7 = map13;
            ArrayList arrayList9 = arrayList8;
            str = str3;
            map6 = map3;
            list4 = list3;
            Pair<List<androidx.camera.core.impl.h3>, Integer> pairD2 = m5Var.D(i10, list, list13, arrayList2, list2, i24, null, null);
            List<androidx.camera.core.impl.h3> list14 = (List) pairD2.first;
            iIntValue = ((Integer) pairD2.second).intValue();
            boolean z15 = rangeE == null || i24 <= iIntValue || iIntValue >= ((Integer) rangeE.getLower()).intValue();
            if (z13 || !m5Var.c(bVarE, list14)) {
                list7 = list13;
                i20 = i20;
            } else {
                list7 = list13;
                int i25 = i20;
                if (i25 != Integer.MAX_VALUE && i25 >= iIntValue) {
                    i20 = i25;
                } else {
                    i20 = iIntValue;
                    list11 = list7;
                }
                if (z15) {
                    if (z14) {
                        list6 = list12;
                        i12 = i21;
                        list5 = list7;
                        break;
                    }
                    i20 = iIntValue;
                    list11 = list7;
                    z13 = true;
                }
            }
            if (list4 == null || z14 || m5Var.u(bVarE, list14) == null) {
                i21 = i21;
            } else {
                int i26 = i21;
                if (i26 != Integer.MAX_VALUE && i26 >= iIntValue) {
                    i21 = i26;
                } else {
                    i21 = iIntValue;
                    list12 = list7;
                }
                if (!z15) {
                    continue;
                } else {
                    if (z13) {
                        i12 = iIntValue;
                        list5 = list11;
                        iIntValue = i20;
                        list6 = list7;
                        break;
                    }
                    i21 = iIntValue;
                    list12 = list7;
                    z14 = true;
                }
            }
            str4 = str2;
            i18 = i24;
            map5 = map7;
            map3 = map6;
            arrayList8 = arrayList9;
            list3 = list4;
            i19 = i22;
            size3 = i23;
            str3 = str;
        }
        if (list5 == null) {
            throw new IllegalArgumentException(str2 + m5Var.f3683i + " and Hardware level: " + m5Var.f3687m + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + str + arrayList2);
        }
        Range<Integer> rangeQ = rangeE != null ? m5Var.q(rangeE, iIntValue) : null;
        int size4 = arrayList2.size();
        int i27 = 0;
        while (i27 < size4) {
            Object obj2 = arrayList2.get(i27);
            i27++;
            androidx.camera.core.impl.s3 s3Var2 = (androidx.camera.core.impl.s3) obj2;
            f3.a aVarA = androidx.camera.core.impl.f3.a(list5.get(arrayList.indexOf(Integer.valueOf(arrayList2.indexOf(s3Var2)))));
            int i28 = size4;
            androidx.camera.core.m0 m0Var = (androidx.camera.core.m0) ((HashMap) map4).get(s3Var2);
            m0Var.getClass();
            aVarA.b(m0Var);
            aVarA.d(k5.e(s3Var2));
            aVarA.f(z11);
            if (rangeQ != null) {
                aVarA.c(rangeQ);
            }
            map2.put(s3Var2, aVarA.a());
            size4 = i28;
        }
        if (list4 == null || iIntValue != i12 || list5.size() != list6.size()) {
            map8 = map9;
            break;
        }
        for (int i29 = 0; i29 < list5.size(); i29++) {
            if (!list5.get(i29).equals(list6.get(i29))) {
                map8 = map9;
                break;
            }
        }
        map8 = map9;
        if (!k5.k(m5Var.f3685k, list, map2, map8)) {
            k5.l(map2, map8, map6, map7, list4);
        }
        return new Pair<>(map2, map8);
    }

    @androidx.annotation.o0
    @androidx.annotation.m1
    androidx.camera.core.impl.i3 G(int i10) {
        if (!this.f3695u.contains(Integer.valueOf(i10))) {
            R(this.f3694t.j(), androidx.camera.core.internal.utils.c.f5074e, i10);
            R(this.f3694t.h(), androidx.camera.core.internal.utils.c.f5076g, i10);
            Q(this.f3694t.d(), i10);
            S(this.f3694t.l(), i10);
            this.f3695u.add(Integer.valueOf(i10));
        }
        return this.f3694t;
    }

    boolean J() {
        return this.f3689o;
    }

    boolean K() {
        return this.f3688n;
    }

    androidx.camera.core.impl.h3 P(int i10, int i11, Size size) {
        return androidx.camera.core.impl.h3.h(i10, i11, size, G(i11));
    }

    @androidx.annotation.o0
    @androidx.annotation.m1
    List<Size> a(@androidx.annotation.o0 List<Size> list, int i10) {
        Rational rational;
        int iA = this.f3697w.a(this.f3683i, this.f3685k);
        if (iA == 0) {
            rational = androidx.camera.core.impl.utils.b.f4706a;
        } else if (iA == 1) {
            rational = androidx.camera.core.impl.utils.b.f4708c;
        } else if (iA != 2) {
            rational = null;
        } else {
            Size sizeC = G(256).c(256);
            rational = new Rational(sizeC.getWidth(), sizeC.getHeight());
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Size size : list) {
                if (androidx.camera.core.impl.utils.b.a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.f3698x.a(androidx.camera.core.impl.h3.e(i10), list);
    }

    boolean c(@androidx.annotation.o0 b bVar, List<androidx.camera.core.impl.h3> list) {
        Iterator<androidx.camera.core.impl.g3> it = C(bVar).iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 = it.next().d(list) != null;
            if (z10) {
                break;
            }
        }
        return z10;
    }

    String p() {
        return this.f3683i;
    }

    @androidx.annotation.q0
    List<androidx.camera.core.impl.h3> u(@androidx.annotation.o0 b bVar, List<androidx.camera.core.impl.h3> list) {
        if (!k5.n(bVar)) {
            return null;
        }
        Iterator<androidx.camera.core.impl.g3> it = this.f3682h.iterator();
        while (it.hasNext()) {
            List<androidx.camera.core.impl.h3> listD = it.next().d(list);
            if (listD != null) {
                return listD;
            }
        }
        return null;
    }
}