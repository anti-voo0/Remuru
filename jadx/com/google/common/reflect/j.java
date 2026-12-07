package com.google.common.reflect;

import com.google.common.collect.k6;
import com.google.common.collect.mb;
import com.google.common.collect.r4;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;

/* JADX INFO: compiled from: Parameter.java */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class j implements AnnotatedElement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<?, ?> f84698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f84699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q<?> f84700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k6<Annotation> f84701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f84702e;

    j(g<?, ?> declaration, int position, q<?> type, Annotation[] annotations, Object annotatedType) {
        this.f84698a = declaration;
        this.f84699b = position;
        this.f84700c = type;
        this.f84701d = k6.E(annotations);
        this.f84702e = annotatedType;
    }

    public g<?, ?> a() {
        return this.f84698a;
    }

    public q<?> b() {
        return this.f84700c;
    }

    public boolean equals(@tb.a Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f84699b == jVar.f84699b && this.f84698a.equals(jVar.f84698a)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.AnnotatedElement
    @tb.a
    public <A extends Annotation> A getAnnotation(Class<A> annotationType) {
        annotationType.getClass();
        mb it = this.f84701d.iterator();
        while (it.hasNext()) {
            Annotation annotation = (Annotation) it.next();
            if (annotationType.isInstance(annotation)) {
                return annotationType.cast(annotation);
            }
        }
        return null;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getAnnotations() {
        return getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends Annotation> A[] getAnnotationsByType(Class<A> cls) {
        return (A[]) getDeclaredAnnotationsByType(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    @tb.a
    public <A extends Annotation> A getDeclaredAnnotation(Class<A> annotationType) {
        annotationType.getClass();
        return (A) r4.E(this.f84701d).w(annotationType).x().j();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getDeclaredAnnotations() {
        return (Annotation[]) this.f84701d.toArray(new Annotation[0]);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends Annotation> A[] getDeclaredAnnotationsByType(Class<A> cls) {
        return (A[]) ((Annotation[]) r4.E(this.f84701d).w(cls).U(cls));
    }

    public int hashCode() {
        return this.f84699b;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public boolean isAnnotationPresent(Class<? extends Annotation> annotationType) {
        return getAnnotation(annotationType) != null;
    }

    public String toString() {
        return this.f84700c + " arg" + this.f84699b;
    }
}