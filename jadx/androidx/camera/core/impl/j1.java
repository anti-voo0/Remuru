package androidx.camera.core.impl;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: EncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public interface j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j1 f4545a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List<Integer> f4546b = Collections.unmodifiableList(Arrays.asList(13, 10, 8, 11, 6, 5, 4, 9, 3, 7, 2));

    /* JADX INFO: compiled from: EncoderProfilesProvider.java */
    class a implements j1 {
        a() {
        }

        @Override // androidx.camera.core.impl.j1
        @androidx.annotation.q0
        public k1 a(int i10) {
            return null;
        }

        @Override // androidx.camera.core.impl.j1
        public boolean b(int i10) {
            return false;
        }
    }

    @androidx.annotation.q0
    k1 a(int i10);

    boolean b(int i10);
}