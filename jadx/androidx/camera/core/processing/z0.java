package androidx.camera.core.processing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: TargetUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class z0 {
    private z0() {
    }

    public static void a(@androidx.annotation.o0 Collection<Integer> collection, int i10) {
        androidx.core.util.t.b(collection.contains(Integer.valueOf(i10)), String.format(Locale.US, "Effects target %s is not in the supported list %s.", b(i10), c(collection)));
    }

    @androidx.annotation.o0
    public static String b(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i10 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join("|", arrayList);
    }

    @androidx.annotation.o0
    private static String c(@androidx.annotation.o0 Collection<Integer> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(b(it.next().intValue()));
        }
        return "[" + String.join(", ", arrayList) + "]";
    }

    public static int d(int i10) {
        int i11 = 0;
        while (i10 != 0) {
            i11 += i10 & 1;
            i10 >>= 1;
        }
        return i11;
    }

    public static boolean e(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}