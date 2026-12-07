package androidx.camera.core;

import androidx.annotation.c1;
import androidx.camera.core.impl.v0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CaptureBundles.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class h0 {

    /* JADX INFO: compiled from: CaptureBundles.java */
    static final class a implements androidx.camera.core.impl.t0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<androidx.camera.core.impl.v0> f4201a;

        a(List<androidx.camera.core.impl.v0> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.f4201a = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // androidx.camera.core.impl.t0
        public List<androidx.camera.core.impl.v0> a() {
            return this.f4201a;
        }
    }

    private h0() {
    }

    @androidx.annotation.o0
    static androidx.camera.core.impl.t0 a(@androidx.annotation.o0 List<androidx.camera.core.impl.v0> list) {
        return new a(list);
    }

    @androidx.annotation.o0
    static androidx.camera.core.impl.t0 b(@androidx.annotation.o0 androidx.camera.core.impl.v0... v0VarArr) {
        return new a(Arrays.asList(v0VarArr));
    }

    @androidx.annotation.o0
    public static androidx.camera.core.impl.t0 c() {
        return b(new v0.a());
    }
}