package androidx.camera.core.internal.compat;

import android.media.ImageWriter;
import android.view.Surface;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.x0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ImageWriterCompatApi26Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(26)
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5022a = "ImageWriterCompatApi26";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f5023b;

    static {
        try {
            Class cls = Integer.TYPE;
            f5023b = ImageWriter.class.getMethod("newInstance", Surface.class, cls, cls);
        } catch (NoSuchMethodException unused) {
        }
    }

    private c() {
    }

    @o0
    static ImageWriter a(@o0 Surface surface, @g0(from = 1) int i10, int i11) {
        try {
            Object objInvoke = f5023b.invoke(null, surface, Integer.valueOf(i10), Integer.valueOf(i11));
            try {
                objInvoke.getClass();
                return (ImageWriter) objInvoke;
            } catch (InvocationTargetException e10) {
                e = e10;
                throw new RuntimeException("Unable to invoke newInstance(Surface, int, int) via reflection.", e);
            }
        } catch (IllegalAccessException | InvocationTargetException e11) {
            e = e11;
        }
    }
}