package androidx.vectordrawable.graphics.drawable;

import android.animation.TypeEvaluator;
import androidx.annotation.c1;
import androidx.annotation.o0;

/* JADX INFO: compiled from: ArgbEvaluator.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class f implements TypeEvaluator<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f63803a = new f();

    @o0
    public static f a() {
        return f63803a;
    }

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f10, Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        float f11 = ((iIntValue >> 24) & 255) / 255.0f;
        int iIntValue2 = ((Integer) obj2).intValue();
        float f12 = ((iIntValue2 >> 24) & 255) / 255.0f;
        float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
        float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
        float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
        float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
        float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
        float fA = androidx.appcompat.graphics.drawable.d.a(f12, f11, f10, f11);
        float fA2 = androidx.appcompat.graphics.drawable.d.a(fPow4, fPow, f10, fPow);
        float fA3 = androidx.appcompat.graphics.drawable.d.a(fPow5, fPow2, f10, fPow2);
        float fA4 = androidx.appcompat.graphics.drawable.d.a(fPow6, fPow3, f10, fPow3);
        float fPow7 = ((float) Math.pow(fA2, 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fA3, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fA4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fA * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }
}