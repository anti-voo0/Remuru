package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Property;
import androidx.annotation.i1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.collection.o3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MotionSpec.java */
/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f77809c = "MotionSpec";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o3<String, k> f77810a = new o3<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o3<String, PropertyValuesHolder[]> f77811b = new o3<>();

    private static void a(@o0 j jVar, Animator animator) {
        if (!(animator instanceof ObjectAnimator)) {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
        ObjectAnimator objectAnimator = (ObjectAnimator) animator;
        jVar.l(objectAnimator.getPropertyName(), objectAnimator.getValues());
        jVar.m(objectAnimator.getPropertyName(), k.b(objectAnimator));
    }

    @o0
    private PropertyValuesHolder[] b(@o0 PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i10 = 0; i10 < propertyValuesHolderArr.length; i10++) {
            propertyValuesHolderArr2[i10] = propertyValuesHolderArr[i10].clone();
        }
        return propertyValuesHolderArr2;
    }

    @q0
    public static j c(@o0 Context context, @o0 TypedArray typedArray, @i1 int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return d(context, resourceId);
    }

    @q0
    public static j d(@o0 Context context, @androidx.annotation.b int i10) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i10);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return e(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return e(arrayList);
        } catch (Exception unused) {
            Integer.toHexString(i10);
            return null;
        }
    }

    @o0
    private static j e(@o0 List<Animator> list) {
        j jVar = new j();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a(jVar, list.get(i10));
        }
        return jVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            return this.f77810a.equals(((j) obj).f77810a);
        }
        return false;
    }

    @o0
    public <T> ObjectAnimator f(@o0 String str, @o0 T t10, @o0 Property<T, ?> property) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t10, g(str));
        objectAnimatorOfPropertyValuesHolder.setProperty(property);
        h(str).a(objectAnimatorOfPropertyValuesHolder);
        return objectAnimatorOfPropertyValuesHolder;
    }

    @o0
    public PropertyValuesHolder[] g(String str) {
        if (j(str)) {
            return b((PropertyValuesHolder[]) this.f77811b.get(str));
        }
        throw new IllegalArgumentException();
    }

    public k h(String str) {
        if (k(str)) {
            return (k) this.f77810a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public int hashCode() {
        return this.f77810a.hashCode();
    }

    public long i() {
        int size = this.f77810a.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = (k) this.f77810a.l(i10);
            jMax = Math.max(jMax, kVar.d() + kVar.c());
        }
        return jMax;
    }

    public boolean j(String str) {
        return this.f77811b.get(str) != null;
    }

    public boolean k(String str) {
        return this.f77810a.get(str) != null;
    }

    public void l(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f77811b.put(str, propertyValuesHolderArr);
    }

    public void m(String str, @q0 k kVar) {
        this.f77810a.put(str, kVar);
    }

    @o0
    public String toString() {
        return "\n" + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f77810a + "}\n";
    }
}