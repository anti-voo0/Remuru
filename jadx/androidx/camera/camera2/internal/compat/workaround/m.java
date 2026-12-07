package androidx.camera.camera2.internal.compat.workaround;

import android.util.Size;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.core.j2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: OutputSizesCorrector.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3418d = "OutputSizesCorrector";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExtraSupportedOutputSizeQuirk f3420b = (ExtraSupportedOutputSizeQuirk) androidx.camera.camera2.internal.compat.quirk.c.b(ExtraSupportedOutputSizeQuirk.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f3421c;

    public m(@o0 String str) {
        this.f3419a = str;
        this.f3421c = new e(str);
    }

    private void a(@o0 List<Size> list, @o0 Class<?> cls) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f3420b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] sizeArrF = extraSupportedOutputSizeQuirk.f(cls);
        if (sizeArrF.length > 0) {
            list.addAll(Arrays.asList(sizeArrF));
        }
    }

    private void b(@o0 List<Size> list, int i10) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f3420b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] sizeArrE = extraSupportedOutputSizeQuirk.e(i10);
        if (sizeArrE.length > 0) {
            list.addAll(Arrays.asList(sizeArrE));
        }
    }

    private void e(@o0 List<Size> list, @o0 Class<?> cls) {
        List<Size> listB = this.f3421c.b(cls);
        if (listB.isEmpty()) {
            return;
        }
        list.removeAll(listB);
    }

    private void f(@o0 List<Size> list, int i10) {
        List<Size> listA = this.f3421c.a(i10);
        if (listA.isEmpty()) {
            return;
        }
        list.removeAll(listA);
    }

    @o0
    public Size[] c(@o0 Size[] sizeArr, int i10) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        b(arrayList, i10);
        f(arrayList, i10);
        if (arrayList.isEmpty()) {
            j2.q("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    @o0
    public <T> Size[] d(@o0 Size[] sizeArr, @o0 Class<T> cls) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        a(arrayList, cls);
        e(arrayList, cls);
        if (arrayList.isEmpty()) {
            j2.q("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}