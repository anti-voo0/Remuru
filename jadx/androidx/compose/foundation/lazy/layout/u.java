package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutBeyondBoundsInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/lazy/layout/u;", "", "<init>", "()V", "", "start", "end", "Landroidx/compose/foundation/lazy/layout/u$a;", "a", "(II)Landroidx/compose/foundation/lazy/layout/u$a;", "interval", "", "e", "(Landroidx/compose/foundation/lazy/layout/u$a;)V", "", "d", "()Z", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/collection/d;", "beyondBoundsItems", "c", "()I", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyLayoutBeyondBoundsInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutBeyondBoundsInfo.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,110:1\n1107#2:111\n1085#2,2:112\n1#3:114\n519#4:115\n424#4,8:116\n424#4,8:128\n97#5,4:124\n*S KotlinDebug\n*F\n+ 1 LazyLayoutBeyondBoundsInfo.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo\n*L\n48#1:111\n48#1:112,2\n69#1:115\n75#1:116,8\n88#1:128,8\n80#1:124,4\n*E\n"})
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f11660b = androidx.compose.runtime.collection.d.f29586d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<a> f11661a = new androidx.compose.runtime.collection.d<>(new a[16], 0);

    /* JADX INFO: compiled from: LazyLayoutBeyondBoundsInfo.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/lazy/layout/u$a;", "", "", "start", "end", "<init>", "(II)V", "a", "()I", "b", "c", "(II)Landroidx/compose/foundation/lazy/layout/u$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "f", "e", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nLazyLayoutBeyondBoundsInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutBeyondBoundsInfo.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,110:1\n97#2,4:111\n97#2,4:115\n*S KotlinDebug\n*F\n+ 1 LazyLayoutBeyondBoundsInfo.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval\n*L\n105#1:111,4\n106#1:115,4\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f11662c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11664b;

        public a(int i10, int i11) {
            this.f11663a = i10;
            this.f11664b = i11;
            if (!(i10 >= 0)) {
                androidx.compose.foundation.internal.g.g("negative start index");
            }
            if (i11 >= i10) {
                return;
            }
            androidx.compose.foundation.internal.g.g("end index greater than start");
        }

        public static a d(a aVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = aVar.f11663a;
            }
            if ((i12 & 2) != 0) {
                i11 = aVar.f11664b;
            }
            aVar.getClass();
            return new a(i10, i11);
        }

        public final int a() {
            return this.f11663a;
        }

        public final int b() {
            return this.f11664b;
        }

        @qd.l
        public final a c(int i10, int i11) {
            return new a(i10, i11);
        }

        public final int e() {
            return this.f11664b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11663a == aVar.f11663a && this.f11664b == aVar.f11664b;
        }

        public final int f() {
            return this.f11663a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f11664b) + (Integer.hashCode(this.f11663a) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Interval(start=");
            sb2.append(this.f11663a);
            sb2.append(", end=");
            return androidx.collection.j0.a(sb2, this.f11664b, ')');
        }
    }

    @qd.l
    public final a a(int i10, int i11) {
        a aVar = new a(i10, i11);
        this.f11661a.add(aVar);
        return aVar;
    }

    public final int b() {
        int iE = this.f11661a.n().e();
        androidx.compose.runtime.collection.d<a> dVar = this.f11661a;
        a[] aVarArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            a aVar = aVarArr[i10];
            if (aVar.e() > iE) {
                iE = aVar.e();
            }
        }
        return iE;
    }

    public final int c() {
        int iF = this.f11661a.n().f();
        androidx.compose.runtime.collection.d<a> dVar = this.f11661a;
        a[] aVarArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            a aVar = aVarArr[i10];
            if (aVar.f() < iF) {
                iF = aVar.f();
            }
        }
        if (!(iF >= 0)) {
            androidx.compose.foundation.internal.g.g("negative minIndex");
        }
        return iF;
    }

    public final boolean d() {
        return this.f11661a.J() != 0;
    }

    public final void e(@qd.l a aVar) {
        this.f11661a.remove(aVar);
    }
}