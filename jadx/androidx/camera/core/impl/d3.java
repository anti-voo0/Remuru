package androidx.camera.core.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SingleImageProxyBundle.java */
/* JADX INFO: loaded from: classes.dex */
public final class d3 implements v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.core.c2 f4476b;

    public d3(@androidx.annotation.o0 androidx.camera.core.c2 c2Var, @androidx.annotation.o0 String str) {
        androidx.camera.core.y1 y1VarL2 = c2Var.l2();
        if (y1VarL2 == null) {
            throw new IllegalArgumentException("ImageProxy has no associated ImageInfo");
        }
        Integer num = (Integer) y1VarL2.a().d(str);
        if (num == null) {
            throw new IllegalArgumentException("ImageProxy has no associated tag");
        }
        this.f4475a = num.intValue();
        this.f4476b = c2Var;
    }

    @Override // androidx.camera.core.impl.v1
    @androidx.annotation.o0
    public List<Integer> a() {
        return Collections.singletonList(Integer.valueOf(this.f4475a));
    }

    @Override // androidx.camera.core.impl.v1
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<androidx.camera.core.c2> b(int i10) {
        return i10 != this.f4475a ? androidx.camera.core.impl.utils.futures.n.n(new IllegalArgumentException("Capture id does not exist in the bundle")) : androidx.camera.core.impl.utils.futures.n.p(this.f4476b);
    }

    public void c() {
        this.f4476b.close();
    }

    d3(@androidx.annotation.o0 androidx.camera.core.c2 c2Var, int i10) {
        this.f4475a = i10;
        this.f4476b = c2Var;
    }
}