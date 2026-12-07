package com.bumptech.glide.signature;

import androidx.annotation.o0;
import androidx.compose.foundation.text.modifiers.g;
import com.bumptech.glide.load.f;
import com.bumptech.glide.util.k;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ObjectKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f76114c;

    public e(@o0 Object obj) {
        k.e(obj, "Argument must not be null");
        this.f76114c = obj;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f76114c.equals(((e) obj).f76114c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return this.f76114c.hashCode();
    }

    public String toString() {
        return g.a(new StringBuilder("ObjectKey{object="), this.f76114c, '}');
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        messageDigest.update(this.f76114c.toString().getBytes(f.f75491b));
    }
}