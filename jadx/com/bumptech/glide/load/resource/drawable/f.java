package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.k;
import java.io.IOException;

/* JADX INFO: compiled from: UnitDrawableDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements k<Drawable, Drawable> {
    @Override // com.bumptech.glide.load.k
    public /* bridge */ /* synthetic */ boolean a(@o0 Drawable drawable, @o0 i iVar) throws IOException {
        return true;
    }

    @Override // com.bumptech.glide.load.k
    @q0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public u<Drawable> b(@o0 Drawable drawable, int i10, int i11, @o0 i iVar) {
        return d.e(drawable);
    }

    public boolean d(@o0 Drawable drawable, @o0 i iVar) {
        return true;
    }
}