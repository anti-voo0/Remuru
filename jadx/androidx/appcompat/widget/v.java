package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import d.a;

/* JADX INFO: compiled from: AppCompatEmojiTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final TextView f3073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.emoji2.viewsintegration.f f3074b;

    v(@androidx.annotation.o0 TextView textView) {
        this.f3073a = textView;
        this.f3074b = new androidx.emoji2.viewsintegration.f(textView, false);
    }

    @androidx.annotation.o0
    InputFilter[] a(@androidx.annotation.o0 InputFilter[] inputFilterArr) {
        return this.f3074b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f3074b.b();
    }

    void c(@androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f3073a.getContext().obtainStyledAttributes(attributeSet, a.m.f96284v0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(a.m.K0) ? typedArrayObtainStyledAttributes.getBoolean(a.m.K0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z10) {
        this.f3074b.c(z10);
    }

    void e(boolean z10) {
        this.f3074b.d(z10);
    }

    @androidx.annotation.q0
    public TransformationMethod f(@androidx.annotation.q0 TransformationMethod transformationMethod) {
        return this.f3074b.f(transformationMethod);
    }
}