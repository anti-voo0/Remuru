package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.images.ImageManager.ImageReceiver;
import com.google.android.gms.common.internal.Asserts;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zab implements Runnable {
    final /* synthetic */ ImageManager zaa;
    private final zag zab;

    public zab(ImageManager imageManager, zag zagVar) {
        this.zaa = imageManager;
        this.zab = zagVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkMainThread("LoadImageRunnable must be executed on the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) ImageManager.zag(this.zaa).get(this.zab);
        if (imageReceiver != null) {
            ImageManager imageManager = this.zaa;
            ImageManager.zag(imageManager).remove(this.zab);
            imageReceiver.zac(this.zab);
        }
        zag zagVar = this.zab;
        zad zadVar = zagVar.zaa;
        Uri uri = zadVar.zaa;
        if (uri == null) {
            ImageManager imageManager2 = this.zaa;
            zagVar.zab(ImageManager.zaa(imageManager2), ImageManager.zac(imageManager2), true);
            return;
        }
        Long l10 = (Long) ImageManager.zaf(this.zaa).get(uri);
        if (l10 != null) {
            if (SystemClock.elapsedRealtime() - l10.longValue() < 3600000) {
                zag zagVar2 = this.zab;
                ImageManager imageManager3 = this.zaa;
                zagVar2.zab(ImageManager.zaa(imageManager3), ImageManager.zac(imageManager3), true);
                return;
            } else {
                ImageManager imageManager4 = this.zaa;
                ImageManager.zaf(imageManager4).remove(zadVar.zaa);
            }
        }
        this.zab.zaa(null, false, true, false);
        ImageManager imageManager5 = this.zaa;
        ImageManager.ImageReceiver imageReceiver2 = (ImageManager.ImageReceiver) ImageManager.zah(imageManager5).get(zadVar.zaa);
        if (imageReceiver2 == null) {
            ImageManager.ImageReceiver imageReceiver3 = this.zaa.new ImageReceiver(zadVar.zaa);
            ImageManager imageManager6 = this.zaa;
            ImageManager.zah(imageManager6).put(zadVar.zaa, imageReceiver3);
            imageReceiver2 = imageReceiver3;
        }
        imageReceiver2.zab(this.zab);
        zag zagVar3 = this.zab;
        if (!(zagVar3 instanceof zaf)) {
            ImageManager.zag(this.zaa).put(zagVar3, imageReceiver2);
        }
        synchronized (ImageManager.zad()) {
            try {
                if (!ImageManager.zae().contains(zadVar.zaa)) {
                    ImageManager.zae().add(zadVar.zaa);
                    imageReceiver2.zad();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}