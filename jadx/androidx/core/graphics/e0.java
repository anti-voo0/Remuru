package androidx.core.graphics;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.c1;
import androidx.annotation.x0;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: TypefaceCompatApi28Impl.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@x0(28)
public class e0 extends d0 {
    private static final int C = -1;
    private static final String B = "createFromFamiliesWithDefault";
    private static final String D = "sans-serif";

    @Override // androidx.core.graphics.d0
    protected Method C(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance(cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // androidx.core.graphics.d0, androidx.core.graphics.b0, androidx.core.graphics.g0
    Typeface h(Context context, Typeface typeface, int i10, boolean z10) {
        return Typeface.create(typeface, i10, z10);
    }

    @Override // androidx.core.graphics.d0
    protected Typeface q(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f42910m, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f42916s.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }
}