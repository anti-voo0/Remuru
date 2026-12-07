package androidx.dynamicanimation.animation;

import android.util.FloatProperty;
import androidx.annotation.x0;

/* JADX INFO: compiled from: FloatPropertyCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f45422a;

    /* JADX INFO: compiled from: FloatPropertyCompat.java */
    class a extends j<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FloatProperty f45423b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, FloatProperty floatProperty) {
            super(str);
            this.f45423b = floatProperty;
        }

        @Override // androidx.dynamicanimation.animation.j
        public float b(T t10) {
            return ((Float) this.f45423b.get(t10)).floatValue();
        }

        @Override // androidx.dynamicanimation.animation.j
        public void c(T t10, float f10) {
            this.f45423b.setValue(t10, f10);
        }
    }

    public j(String str) {
        this.f45422a = str;
    }

    @x0(24)
    public static <T> j<T> a(FloatProperty<T> floatProperty) {
        return new a(floatProperty.getName(), floatProperty);
    }

    public abstract float b(T t10);

    public abstract void c(T t10, float f10);
}