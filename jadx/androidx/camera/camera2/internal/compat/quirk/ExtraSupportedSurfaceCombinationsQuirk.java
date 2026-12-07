package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.o0;
import androidx.camera.core.impl.g3;
import androidx.camera.core.impl.h3;
import androidx.camera.core.impl.q2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3360a = "ExtraSupportedSurfaceCombinationsQuirk";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g3 f3361b = e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g3 f3362c = f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<String> f3363d = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set<String> f3364e = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26"));

    @o0
    private static g3 e() {
        g3 g3Var = new g3();
        h3.b bVar = h3.b.YUV;
        g3Var.a(h3.a(bVar, h3.a.VGA));
        g3Var.a(h3.a(h3.b.PRIV, h3.a.PREVIEW));
        g3Var.a(h3.a(bVar, h3.a.MAXIMUM));
        return g3Var;
    }

    private static g3 f() {
        g3 g3Var = new g3();
        h3.b bVar = h3.b.PRIV;
        g3Var.a(h3.a(bVar, h3.a.PREVIEW));
        g3Var.a(h3.a(bVar, h3.a.VGA));
        g3Var.a(h3.a(h3.b.YUV, h3.a.MAXIMUM));
        return g3Var;
    }

    @o0
    private List<g3> h(@o0 String str) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("1")) {
            arrayList.add(f3361b);
        }
        return arrayList;
    }

    private static boolean i() {
        String str = Build.DEVICE;
        return "heroqltevzw".equalsIgnoreCase(str) || "heroqltetmo".equalsIgnoreCase(str);
    }

    static boolean j() {
        return i() || k() || l();
    }

    private static boolean k() {
        if (!"google".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return f3363d.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    private static boolean l() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator<String> it = f3364e.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    @o0
    public List<g3> g(@o0 String str) {
        return i() ? h(str) : (k() || l()) ? Collections.singletonList(f3362c) : Collections.EMPTY_LIST;
    }
}