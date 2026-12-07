package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.n5;
import androidx.camera.core.impl.t2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: ForceCloseCaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final CaptureSessionOnClosedNotCalledQuirk f3412a;

    /* JADX INFO: compiled from: ForceCloseCaptureSession.java */
    @FunctionalInterface
    public interface a {
        void a(@o0 n5 n5Var);
    }

    public h(@o0 t2 t2Var) {
        this.f3412a = (CaptureSessionOnClosedNotCalledQuirk) t2Var.c(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    private void a(@o0 Set<n5> set) {
        for (n5 n5Var : set) {
            n5Var.f().x(n5Var);
        }
    }

    private void b(@o0 Set<n5> set) {
        for (n5 n5Var : set) {
            n5Var.f().y(n5Var);
        }
    }

    public void c(@o0 n5 n5Var, @o0 List<n5> list, @o0 List<n5> list2, @o0 a aVar) {
        n5 next;
        n5 next2;
        if (d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<n5> it = list.iterator();
            while (it.hasNext() && (next2 = it.next()) != n5Var) {
                linkedHashSet.add(next2);
            }
            b(linkedHashSet);
        }
        aVar.a(n5Var);
        if (d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<n5> it2 = list2.iterator();
            while (it2.hasNext() && (next = it2.next()) != n5Var) {
                linkedHashSet2.add(next);
            }
            a(linkedHashSet2);
        }
    }

    public boolean d() {
        return this.f3412a != null;
    }
}