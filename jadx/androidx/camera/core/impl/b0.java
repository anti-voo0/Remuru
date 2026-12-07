package androidx.camera.core.impl;

import android.content.Context;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.InitializationException;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
/* JADX INFO: loaded from: classes.dex */
public interface b0 {

    /* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
    public interface a {
        @androidx.annotation.o0
        b0 a(@androidx.annotation.o0 Context context, @androidx.annotation.q0 Object obj, @androidx.annotation.o0 Set<String> set) throws InitializationException;
    }

    @androidx.annotation.q0
    h3 a(int i10, @androidx.annotation.o0 String str, int i11, @androidx.annotation.o0 Size size);

    @androidx.annotation.o0
    Pair<Map<s3<?>, f3>, Map<androidx.camera.core.impl.a, f3>> b(int i10, @androidx.annotation.o0 String str, @androidx.annotation.o0 List<androidx.camera.core.impl.a> list, @androidx.annotation.o0 Map<s3<?>, List<Size>> map, boolean z10, boolean z11);
}