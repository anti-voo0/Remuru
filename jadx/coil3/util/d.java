package coil3.util;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: collections.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0004\u0010\u0003\u001a4\u0010\n\u001a\u00020\b\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0080\b¢\u0006\u0004\b\n\u0010\u000b\u001a:\u0010\r\u001a\u00020\b\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\fH\u0080\b¢\u0006\u0004\b\r\u0010\u000e\u001aF\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007H\u0080\b¢\u0006\u0004\b\u0012\u0010\u0013\u001aF\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0007H\u0080\b¢\u0006\u0004\b\u0014\u0010\u0013\u001aH\u0010\u0017\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0015\u001a\u00028\u00012\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fH\u0080\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a>\u0010\u0019\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007H\u0080\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a4\u0010\u001e\u001a\u00020\b\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0\u0007H\u0080\b¢\u0006\u0004\b\u001e\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcoil3/util/t;", "", "a", "(J)I", "b", "T", "", "Lkotlin/Function1;", "", "action", "g", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "f", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "", "R", "transform", "h", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "d", "initial", "operation", "e", "(Ljava/util/List;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "c", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "", "predicate", "i", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\ncollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 collections.kt\ncoil3/util/CollectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class d {
    public static final int a(long j10) {
        return (int) (j10 >> 32);
    }

    public static final int b(long j10) {
        return (int) (j10 & 4294967295L);
    }

    @qd.m
    public static final <R, T> T c(@qd.l List<? extends R> list, @qd.l Function1<? super R, ? extends T> function1) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            T tInvoke = function1.invoke(list.get(i10));
            if (tInvoke != null) {
                return tInvoke;
            }
        }
        return null;
    }

    @qd.l
    public static final <T, R> List<R> d(@qd.l List<? extends T> list, @qd.l Function1<? super T, ? extends List<? extends R>> function1) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            CollectionsKt.s0(arrayList, function1.invoke(list.get(i10)));
        }
        return arrayList;
    }

    public static final <T, R> R e(@qd.l List<? extends T> list, R r10, @qd.l Function2<? super R, ? super T, ? extends R> function2) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            r10 = function2.invoke(r10, list.get(i10));
        }
        return r10;
    }

    public static final <T> void f(@qd.l List<? extends T> list, @qd.l Function2<? super Integer, ? super T, Unit> function2) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            function2.invoke(Integer.valueOf(i10), list.get(i10));
        }
    }

    public static final <T> void g(@qd.l List<? extends T> list, @qd.l Function1<? super T, Unit> function1) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            function1.invoke(list.get(i10));
        }
    }

    @qd.l
    public static final <T, R> List<R> h(@qd.l List<? extends T> list, @qd.l Function1<? super T, ? extends R> function1) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            R rInvoke = function1.invoke(list.get(i10));
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
        }
        return arrayList;
    }

    public static final <T> void i(@qd.l List<T> list, @qd.l Function1<? super T, Boolean> function1) {
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            int i12 = i11 - i10;
            if (function1.invoke(list.get(i12)).booleanValue()) {
                list.remove(i12);
                i10++;
            }
        }
    }
}