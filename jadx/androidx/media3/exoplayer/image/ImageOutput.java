package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import androidx.media3.common.util.h1;

/* JADX INFO: loaded from: classes3.dex */
@h1
public interface ImageOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ImageOutput f52057a = new a();

    class a implements ImageOutput {
        a() {
        }

        @Override // androidx.media3.exoplayer.image.ImageOutput
        public void a() {
        }

        @Override // androidx.media3.exoplayer.image.ImageOutput
        public void onImageAvailable(long j10, Bitmap bitmap) {
        }
    }

    void a();

    void onImageAvailable(long j10, Bitmap bitmap);
}