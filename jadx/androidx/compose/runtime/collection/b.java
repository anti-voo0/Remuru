package androidx.compose.runtime.collection;

import androidx.collection.n2;
import androidx.collection.z2;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a@\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a:\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0003H\u0080\b¢\u0006\u0004\b\t\u0010\u0006\u001a4\u0010\n\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0003H\u0080\b¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aK\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u00028\u00010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0006\u001aE\u0010\u0013\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u00028\u00010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u000b\u001aE\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u00028\u00010\u000f*\b\u0012\u0004\u0012\u00028\u00000\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0003H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\fH\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"T", "R", "Landroidx/collection/z2;", "Lkotlin/Function1;", "transform", "c", "(Landroidx/collection/z2;Lkotlin/jvm/functions/Function1;)Landroidx/collection/z2;", "", "predicate", "b", "a", "(Landroidx/collection/z2;Lkotlin/jvm/functions/Function1;)Z", "Landroidx/collection/n2;", "h", "(Landroidx/collection/z2;)Landroidx/collection/n2;", "", "K", "selector", "g", "d", "", "f", "(Landroidx/collection/n2;Lkotlin/jvm/functions/Function1;)V", "e", "(Landroidx/collection/n2;)Ljava/lang/Object;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\nandroidx/compose/runtime/collection/ExtensionsKt\n+ 2 ObjectList.kt\nandroidx/collection/ObjectList\n+ 3 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n36#1:80\n37#1:87\n287#2,4:73\n292#2:79\n287#2,6:81\n287#2,4:88\n292#2:94\n287#2,6:95\n287#2,4:101\n292#2:107\n919#3,2:77\n919#3,2:92\n919#3,2:105\n1#4:108\n1011#5,2:109\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\nandroidx/compose/runtime/collection/ExtensionsKt\n*L\n29#1:80\n29#1:87\n24#1:73,4\n24#1:79\n29#1:81,6\n31#1:88,4\n31#1:94\n36#1:95,6\n42#1:101,4\n42#1:107\n24#1:77,2\n31#1:92,2\n42#1:105,2\n64#1:109,2\n*E\n"})
public final class b {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n*L\n1#1,102:1\n*E\n"})
    public static final class a<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f29584a;

        public a(Function1 function1) {
            this.f29584a = function1;
        }

        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            Function1 function1 = this.f29584a;
            return ComparisonsKt.l((Comparable) function1.invoke(t10), (Comparable) function1.invoke(t11));
        }
    }

    public static final <T> boolean a(@l z2<T> z2Var, @l Function1<? super T, Boolean> function1) {
        Object[] objArr = z2Var.f6297a;
        int i10 = z2Var.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!function1.invoke(objArr[i11]).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @l
    public static final <T> z2<T> b(@l z2<T> z2Var, @l Function1<? super T, Boolean> function1) {
        Object[] objArr = z2Var.f6297a;
        int i10 = z2Var.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!function1.invoke(objArr[i11]).booleanValue()) {
                n2 n2Var = new n2(0, 1, null);
                Object[] objArr2 = z2Var.f6297a;
                int i12 = z2Var.f6298b;
                for (int i13 = 0; i13 < i12; i13++) {
                    Object obj = objArr2[i13];
                    if (function1.invoke(obj).booleanValue()) {
                        n2Var.a0(obj);
                    }
                }
                return n2Var;
            }
        }
        return z2Var;
    }

    @l
    public static final <T, R> z2<R> c(@l z2<T> z2Var, @l Function1<? super T, ? extends R> function1) {
        n2 n2Var = new n2(z2Var.f6298b, null);
        Object[] objArr = z2Var.f6297a;
        int i10 = z2Var.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            n2Var.a0(function1.invoke(objArr[i11]));
        }
        return n2Var;
    }

    public static final <T, K extends Comparable<? super K>> boolean d(@l z2<T> z2Var, @l Function1<? super T, ? extends K> function1) {
        if (z2Var.f6298b <= 1) {
            return true;
        }
        K kInvoke = function1.invoke((Object) z2Var.y(0));
        if (kInvoke == null) {
            return false;
        }
        int i10 = z2Var.f6298b;
        int i11 = 1;
        while (i11 < i10) {
            K kInvoke2 = function1.invoke((Object) z2Var.y(i11));
            if (kInvoke2 == null || kInvoke.compareTo(kInvoke2) > 0) {
                return false;
            }
            i11++;
            kInvoke = kInvoke2;
        }
        return true;
    }

    public static final <T> T e(@l n2<T> n2Var) {
        if (n2Var.H()) {
            throw new NoSuchElementException("List is empty.");
        }
        int i10 = n2Var.f6298b - 1;
        T t10 = (T) n2Var.y(i10);
        n2Var.J0(i10);
        return t10;
    }

    public static final <T, K extends Comparable<? super K>> void f(@l n2<T> n2Var, @l Function1<? super T, ? extends K> function1) {
        List listK0 = n2Var.k0();
        if (listK0.size() > 1) {
            CollectionsKt.r0(listK0, new a(function1));
        }
    }

    @l
    public static final <T, K extends Comparable<? super K>> z2<T> g(@l z2<T> z2Var, @l Function1<? super T, ? extends K> function1) {
        if (d(z2Var, function1)) {
            return z2Var;
        }
        n2 n2VarH = h(z2Var);
        f(n2VarH, function1);
        return n2VarH;
    }

    @l
    public static final <T> n2<T> h(@l z2<T> z2Var) {
        n2<T> n2Var = new n2<>(z2Var.f6298b, null);
        Object[] objArr = z2Var.f6297a;
        int i10 = z2Var.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            n2Var.a0(objArr[i11]);
        }
        return n2Var;
    }
}