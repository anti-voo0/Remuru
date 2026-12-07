package kotlin.collections;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Sets.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a6\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a4\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0086\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a4\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a.\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0087\b¢\u0006\u0004\b\u000f\u0010\u0004\u001a.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0004\u001a6\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\b\u001a4\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u000b\u001a4\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u000e\u001a.\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0087\b¢\u0006\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"T", "", "element", "y", "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "", "elements", "A", "(Ljava/util/Set;[Ljava/lang/Object;)Ljava/util/Set;", "", "x", "(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;", "Lkotlin/sequences/Sequence;", "z", "(Ljava/util/Set;Lkotlin/sequences/Sequence;)Ljava/util/Set;", "B", "D", "F", "C", "E", "G", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/SetsKt")
@SourceDebugExtension({"SMAP\n_Sets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sets.kt\nkotlin/collections/SetsKt___SetsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n865#2,2:141\n855#2,2:143\n1#3:145\n*S KotlinDebug\n*F\n+ 1 _Sets.kt\nkotlin/collections/SetsKt___SetsKt\n*L\n29#1:141,2\n53#1:143,2\n*E\n"})
public class p0 extends o0 {
    @qd.l
    public static final <T> Set<T> A(@qd.l Set<? extends T> set, @qd.l T[] elements) {
        Intrinsics.p(set, "<this>");
        Intrinsics.p(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(set);
        v.M0(linkedHashSet, elements);
        return linkedHashSet;
    }

    @InlineOnly
    private static final <T> Set<T> B(Set<? extends T> set, T t10) {
        Intrinsics.p(set, "<this>");
        return y(set, t10);
    }

    @qd.l
    public static <T> Set<T> C(@qd.l Set<? extends T> set, @qd.l Iterable<? extends T> elements) {
        int size;
        Intrinsics.p(set, "<this>");
        Intrinsics.p(elements, "elements");
        Integer numE0 = CollectionsKt__IterablesKt.e0(elements);
        if (numE0 != null) {
            size = set.size() + numE0.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(h0.j(size));
        linkedHashSet.addAll(set);
        v.s0(linkedHashSet, elements);
        return linkedHashSet;
    }

    @qd.l
    public static <T> Set<T> D(@qd.l Set<? extends T> set, T t10) {
        Intrinsics.p(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(h0.j(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(t10);
        return linkedHashSet;
    }

    @qd.l
    public static final <T> Set<T> E(@qd.l Set<? extends T> set, @qd.l Sequence<? extends T> elements) {
        Intrinsics.p(set, "<this>");
        Intrinsics.p(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(h0.j(set.size() * 2));
        linkedHashSet.addAll(set);
        v.t0(linkedHashSet, elements);
        return linkedHashSet;
    }

    @qd.l
    public static final <T> Set<T> F(@qd.l Set<? extends T> set, @qd.l T[] elements) {
        Intrinsics.p(set, "<this>");
        Intrinsics.p(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(h0.j(set.size() + elements.length));
        linkedHashSet.addAll(set);
        v.u0(linkedHashSet, elements);
        return linkedHashSet;
    }

    @InlineOnly
    private static final <T> Set<T> G(Set<? extends T> set, T t10) {
        Intrinsics.p(set, "<this>");
        return D(set, t10);
    }

    @qd.l
    public static <T> Set<T> x(@qd.l Set<? extends T> set, @qd.l Iterable<? extends T> elements) {
        Intrinsics.p(set, "<this>");
        Intrinsics.p(elements, "elements");
        Collection<?> collectionV0 = v.v0(elements);
        if (collectionV0.isEmpty()) {
            return CollectionsKt___CollectionsKt.f6(set);
        }
        if (!(collectionV0 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionV0);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (T t10 : set) {
            if (!((Set) collectionV0).contains(t10)) {
                linkedHashSet2.add(t10);
            }
        }
        return linkedHashSet2;
    }

    @qd.l
    public static <T> Set<T> y(@qd.l Set<? extends T> set, T t10) {
        Intrinsics.p(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(h0.j(set.size()));
        boolean z10 = false;
        for (T t11 : set) {
            boolean z11 = true;
            if (!z10 && Intrinsics.g(t11, t10)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                linkedHashSet.add(t11);
            }
        }
        return linkedHashSet;
    }

    @qd.l
    public static final <T> Set<T> z(@qd.l Set<? extends T> set, @qd.l Sequence<? extends T> elements) {
        Intrinsics.p(set, "<this>");
        Intrinsics.p(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(set);
        v.L0(linkedHashSet, elements);
        return linkedHashSet;
    }
}