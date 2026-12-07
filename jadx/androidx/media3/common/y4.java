package androidx.media3.common;

import java.util.List;

/* JADX INFO: compiled from: VideoCompositorSettings.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y4 f49196a = new a();

    /* JADX INFO: compiled from: VideoCompositorSettings.java */
    class a implements y4 {

        /* JADX INFO: renamed from: androidx.media3.common.y4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VideoCompositorSettings.java */
        class C0431a implements j1 {
            C0431a() {
            }
        }

        a() {
        }

        @Override // androidx.media3.common.y4
        public androidx.media3.common.util.v0 a(List<androidx.media3.common.util.v0> list) {
            return list.get(0);
        }

        @Override // androidx.media3.common.y4
        public j1 b(int i10, long j10) {
            return new C0431a();
        }
    }

    androidx.media3.common.util.v0 a(List<androidx.media3.common.util.v0> list);

    j1 b(int i10, long j10);
}