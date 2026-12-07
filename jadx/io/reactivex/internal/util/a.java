package io.reactivex.internal.util;

import io.reactivex.i0;

/* JADX INFO: compiled from: AppendOnlyLinkedArrayList.java */
/* JADX INFO: loaded from: classes7.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f103345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f103346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f103347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f103348d;

    /* JADX INFO: renamed from: io.reactivex.internal.util.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppendOnlyLinkedArrayList.java */
    public interface InterfaceC1138a<T> extends qb.r<T> {
        @Override // qb.r
        boolean test(T t10);
    }

    public a(int i10) {
        this.f103345a = i10;
        Object[] objArr = new Object[i10 + 1];
        this.f103346b = objArr;
        this.f103347c = objArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <U> boolean a(i0<? super U> i0Var) {
        Object[] objArr = this.f103346b;
        int i10 = this.f103345a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i11 = 0; i11 < i10; i11++) {
                Object[] objArr2 = objArr[i11];
                if (objArr2 == null) {
                    break;
                }
                if (q.c(objArr2, i0Var)) {
                    return true;
                }
            }
            objArr = objArr[i10];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <U> boolean b(org.reactivestreams.v<? super U> vVar) {
        Object[] objArr = this.f103346b;
        int i10 = this.f103345a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i11 = 0; i11 < i10; i11++) {
                Object[] objArr2 = objArr[i11];
                if (objArr2 == null) {
                    break;
                }
                if (q.d(objArr2, vVar)) {
                    return true;
                }
            }
            objArr = objArr[i10];
        }
    }

    public void c(T t10) {
        int i10 = this.f103345a;
        int i11 = this.f103348d;
        if (i11 == i10) {
            Object[] objArr = new Object[i10 + 1];
            this.f103347c[i10] = objArr;
            this.f103347c = objArr;
            i11 = 0;
        }
        this.f103347c[i11] = t10;
        this.f103348d = i11 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0018, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(InterfaceC1138a<? super T> interfaceC1138a) {
        int i10 = this.f103345a;
        for (Object[] objArr = this.f103346b; objArr != null; objArr = (Object[]) objArr[i10]) {
            for (int i11 = 0; i11 < i10; i11++) {
                Object obj = objArr[i11];
                if (obj == null) {
                    break;
                } else {
                    if (interfaceC1138a.test(obj)) {
                        return;
                    }
                }
            }
        }
    }

    public <S> void e(S s10, qb.d<? super S, ? super T> dVar) throws Exception {
        Object[] objArr = this.f103346b;
        int i10 = this.f103345a;
        while (true) {
            for (int i11 = 0; i11 < i10; i11++) {
                Object obj = objArr[i11];
                if (obj == null || dVar.a(s10, obj)) {
                    return;
                }
            }
            objArr = (Object[]) objArr[i10];
        }
    }

    public void f(T t10) {
        this.f103346b[0] = t10;
    }
}