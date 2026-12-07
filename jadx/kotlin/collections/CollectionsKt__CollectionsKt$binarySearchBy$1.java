package kotlin.collections;

import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: Collections.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt$binarySearchBy$1\n*L\n1#1,527:1\n*E\n"})
public final class CollectionsKt__CollectionsKt$binarySearchBy$1<T> implements Function1<T, Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function1<T, K> f107847a;

    /* JADX INFO: Incorrect field signature: TK; */
    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Comparable f107848b;

    /* JADX WARN: Incorrect types in method signature: (Lkotlin/jvm/functions/Function1<-TT;+TK;>;TK;)V */
    public CollectionsKt__CollectionsKt$binarySearchBy$1(Function1 function1, Comparable comparable) {
        this.f107847a = function1;
        this.f107848b = comparable;
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Integer invoke(T t10) {
        return Integer.valueOf(ComparisonsKt.l((Comparable) this.f107847a.invoke(t10), this.f107848b));
    }
}