package androidx.camera.camera2.internal;

import android.content.Context;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Camera2CameraFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements androidx.camera.core.impl.c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f3149j = "Camera2CameraFactory";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f3150k = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final Context f3151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.a f3152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.camera.core.impl.s0 f3153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.camera.core.impl.r0 f3154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.k0 f3155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f3156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v3 f3157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f3158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, e1> f3159i = new HashMap();

    public a0(@androidx.annotation.o0 Context context, @androidx.annotation.o0 androidx.camera.core.impl.s0 s0Var, @androidx.annotation.q0 androidx.camera.core.x xVar, long j10) throws InitializationException {
        this.f3151a = context;
        this.f3153c = s0Var;
        androidx.camera.camera2.internal.compat.k0 k0VarB = androidx.camera.camera2.internal.compat.k0.b(context, s0Var.c());
        this.f3155e = k0VarB;
        this.f3157g = v3.c(context);
        this.f3156f = e(c3.b(this, xVar));
        n.b bVar = new n.b(k0VarB);
        this.f3152b = bVar;
        androidx.camera.core.impl.r0 r0Var = new androidx.camera.core.impl.r0(bVar, 1);
        this.f3154d = r0Var;
        bVar.c(r0Var);
        this.f3158h = j10;
    }

    private List<String> e(@androidx.annotation.o0 List<String> list) throws InitializationException {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.equals("0") || str.equals("1")) {
                arrayList.add(str);
            } else if (b3.a(this.f3155e, str)) {
                arrayList.add(str);
            } else {
                androidx.camera.core.j2.a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    @Override // androidx.camera.core.impl.c0
    @androidx.annotation.o0
    public Object a() {
        return this.f3155e;
    }

    @Override // androidx.camera.core.impl.c0
    @androidx.annotation.o0
    public androidx.camera.core.impl.i0 b(@androidx.annotation.o0 String str) throws CameraUnavailableException {
        if (this.f3156f.contains(str)) {
            return new x0(this.f3151a, this.f3155e, str, f(str), this.f3152b, this.f3154d, this.f3153c.b(), this.f3153c.c(), this.f3157g, this.f3158h);
        }
        throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
    }

    @Override // androidx.camera.core.impl.c0
    @androidx.annotation.o0
    public Set<String> c() {
        return new LinkedHashSet(this.f3156f);
    }

    @Override // androidx.camera.core.impl.c0
    @androidx.annotation.o0
    public o.a d() {
        return this.f3152b;
    }

    e1 f(@androidx.annotation.o0 String str) throws CameraUnavailableException {
        try {
            e1 e1Var = this.f3159i.get(str);
            if (e1Var != null) {
                return e1Var;
            }
            e1 e1Var2 = new e1(str, this.f3155e);
            this.f3159i.put(str, e1Var2);
            return e1Var2;
        } catch (CameraAccessExceptionCompat e10) {
            throw e3.a(e10);
        }
    }

    @androidx.annotation.o0
    public androidx.camera.camera2.internal.compat.k0 g() {
        return this.f3155e;
    }
}