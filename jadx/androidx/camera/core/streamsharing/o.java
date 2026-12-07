package androidx.camera.core.streamsharing;

import androidx.annotation.o0;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.m1;
import androidx.camera.core.impl.u0;
import androidx.camera.core.streamsharing.f;
import androidx.core.util.t;
import com.google.common.util.concurrent.t1;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: VirtualCameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends m1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f5617d = 100;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f5618e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.a f5619c;

    o(@o0 CameraControlInternal cameraControlInternal, @o0 f.a aVar) {
        super(cameraControlInternal);
        this.f5619c = aVar;
    }

    private int A(@o0 u0 u0Var) {
        Integer num = (Integer) u0Var.g().f(u0.f4666j, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    private int z(@o0 u0 u0Var) {
        Integer num = (Integer) u0Var.g().f(u0.f4667k, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    @Override // androidx.camera.core.impl.m1, androidx.camera.core.impl.CameraControlInternal
    @o0
    public t1<List<Void>> h(@o0 final List<u0> list, int i10, int i11) {
        t.b(list.size() == 1, "Only support one capture config.");
        final t1 t1VarT = t(i10, i11);
        androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(t1VarT);
        androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.core.streamsharing.l
            @Override // androidx.camera.core.impl.utils.futures.a
            public final t1 apply(Object obj) {
                return ((androidx.camera.core.imagecapture.k) t1VarT.get()).a();
            }
        };
        Executor executorB = androidx.camera.core.impl.utils.executor.c.b();
        dVarB.getClass();
        return androidx.camera.core.impl.utils.futures.n.k(Collections.singletonList((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar, executorB), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.core.streamsharing.m
            @Override // androidx.camera.core.impl.utils.futures.a
            public final t1 apply(Object obj) {
                o oVar = this.f5614a;
                List list2 = list;
                return oVar.f5619c.a(oVar.z((u0) list2.get(0)), oVar.A((u0) list2.get(0)));
            }
        }, androidx.camera.core.impl.utils.executor.c.b()), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.core.streamsharing.n
            @Override // androidx.camera.core.impl.utils.futures.a
            public final t1 apply(Object obj) {
                return ((androidx.camera.core.imagecapture.k) t1VarT.get()).b();
            }
        }, androidx.camera.core.impl.utils.executor.c.b())));
    }
}