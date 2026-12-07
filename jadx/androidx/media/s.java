package androidx.media;

import android.media.VolumeProvider;
import androidx.annotation.x0;

/* JADX INFO: compiled from: VolumeProviderCompatApi21.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(21)
class s {

    /* JADX INFO: compiled from: VolumeProviderCompatApi21.java */
    static class a extends VolumeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f47505a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, int i11, int i12, b bVar) {
            super(i10, i11, i12);
            this.f47505a = bVar;
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i10) {
            this.f47505a.b(i10);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i10) {
            this.f47505a.a(i10);
        }
    }

    /* JADX INFO: compiled from: VolumeProviderCompatApi21.java */
    public interface b {
        void a(int i10);

        void b(int i10);
    }

    private s() {
    }

    public static Object a(int i10, int i11, int i12, b bVar) {
        return new a(i10, i11, i12, bVar);
    }

    public static void b(Object obj, int i10) {
        ((VolumeProvider) obj).setCurrentVolume(i10);
    }
}