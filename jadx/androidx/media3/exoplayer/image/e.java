package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import androidx.annotation.i;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: ImageOutputBuffer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class e extends androidx.media3.decoder.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public Bitmap f52073e;

    @Override // androidx.media3.decoder.e, androidx.media3.decoder.a
    @i
    public void f() {
        this.f52073e = null;
        super.f();
    }
}