package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.q0;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.internal.Asserts;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zac implements Runnable {
    final /* synthetic */ ImageManager zaa;
    private final Uri zab;

    @q0
    private final Bitmap zac;
    private final CountDownLatch zad;

    public zac(ImageManager imageManager, @q0 Uri uri, Bitmap bitmap, boolean z10, CountDownLatch countDownLatch) {
        this.zaa = imageManager;
        this.zab = uri;
        this.zac = bitmap;
        this.zad = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkMainThread("OnBitmapLoadedRunnable must be executed in the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) ImageManager.zah(this.zaa).remove(this.zab);
        if (imageReceiver != null) {
            ArrayList arrayListZaa = ImageManager.ImageReceiver.zaa(imageReceiver);
            int size = arrayListZaa.size();
            for (int i10 = 0; i10 < size; i10++) {
                zag zagVar = (zag) arrayListZaa.get(i10);
                Bitmap bitmap = this.zac;
                if (bitmap != null) {
                    zagVar.zac(ImageManager.zaa(this.zaa), bitmap, false);
                } else {
                    ImageManager.zaf(this.zaa).put(this.zab, Long.valueOf(SystemClock.elapsedRealtime()));
                    ImageManager imageManager = this.zaa;
                    zagVar.zab(ImageManager.zaa(imageManager), ImageManager.zac(imageManager), false);
                }
                if (!(zagVar instanceof zaf)) {
                    ImageManager.zag(this.zaa).remove(zagVar);
                }
            }
        }
        this.zad.countDown();
        synchronized (ImageManager.zad()) {
            ImageManager.zae().remove(this.zab);
        }
    }
}