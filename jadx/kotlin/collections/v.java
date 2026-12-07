package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: MutableCollections.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u000e\u001a/\u0010\u0005\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0087\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\t\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0087\b¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u000b\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0087\b¢\u0006\u0004\b\u000b\u0010\n\u001a*\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0087\n¢\u0006\u0004\b\r\u0010\u000e\u001a0\u0010\u0010\u001a\u00020\f\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0087\n¢\u0006\u0004\b\u0010\u0010\u0011\u001a0\u0010\u0013\u001a\u00020\f\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0087\n¢\u0006\u0004\b\u0013\u0010\u0014\u001a0\u0010\u0016\u001a\u00020\f\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0087\n¢\u0006\u0004\b\u0016\u0010\u0017\u001a*\u0010\u0018\u001a\u00020\f\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0087\n¢\u0006\u0004\b\u0018\u0010\u000e\u001a0\u0010\u0019\u001a\u00020\f\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0087\n¢\u0006\u0004\b\u0019\u0010\u0011\u001a0\u0010\u001a\u001a\u00020\f\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0087\n¢\u0006\u0004\b\u001a\u0010\u0014\u001a0\u0010\u001b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0087\n¢\u0006\u0004\b\u001b\u0010\u0017\u001a-\u0010\u001c\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001e\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b\u001e\u0010\u001f\u001a/\u0010 \u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0012¢\u0006\u0004\b \u0010!\u001a%\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0000¢\u0006\u0004\b\"\u0010#\u001a-\u0010$\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b$\u0010\u001d\u001a-\u0010%\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b%\u0010\u001f\u001a/\u0010&\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0012¢\u0006\u0004\b&\u0010!\u001a-\u0010'\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b'\u0010\u001d\u001a/\u0010(\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0012¢\u0006\u0004\b(\u0010!\u001a-\u0010)\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b)\u0010\u001f\u001a\u0017\u0010*\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b*\u0010+\u001a1\u0010/\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040-¢\u0006\u0004\b/\u00100\u001a1\u00101\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040-¢\u0006\u0004\b1\u00100\u001a;\u00103\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040-2\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u00104\u001a(\u00108\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u0000052\u0006\u00107\u001a\u000206H\u0087\b¢\u0006\u0004\b8\u00109\u001a\u001f\u0010:\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u000005H\u0007¢\u0006\u0004\b:\u0010;\u001a!\u0010<\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u000005H\u0007¢\u0006\u0004\b<\u0010;\u001a\u001f\u0010=\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u000005H\u0007¢\u0006\u0004\b=\u0010;\u001a!\u0010>\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u000005H\u0007¢\u0006\u0004\b>\u0010;\u001a1\u0010?\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u0000052\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040-¢\u0006\u0004\b?\u0010@\u001a1\u0010A\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u0000052\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040-¢\u0006\u0004\bA\u0010@\u001a;\u0010B\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u0000052\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040-2\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lkotlin/internal/OnlyInputTypes;", "T", "", "element", "", "H0", "(Ljava/util/Collection;Ljava/lang/Object;)Z", "", "elements", "K0", "(Ljava/util/Collection;Ljava/util/Collection;)Z", "U0", "", "D0", "(Ljava/util/Collection;Ljava/lang/Object;)V", "", "C0", "(Ljava/util/Collection;Ljava/lang/Iterable;)V", "", "F0", "(Ljava/util/Collection;[Ljava/lang/Object;)V", "Lkotlin/sequences/Sequence;", "E0", "(Ljava/util/Collection;Lkotlin/sequences/Sequence;)V", "z0", "y0", "B0", "A0", "s0", "(Ljava/util/Collection;Ljava/lang/Iterable;)Z", "t0", "(Ljava/util/Collection;Lkotlin/sequences/Sequence;)Z", "u0", "(Ljava/util/Collection;[Ljava/lang/Object;)Z", "v0", "(Ljava/lang/Iterable;)Ljava/util/Collection;", "J0", "L0", "M0", "T0", "W0", "V0", "Y0", "(Ljava/util/Collection;)Z", "", "Lkotlin/Function1;", "predicate", "I0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z", "S0", "predicateResultToRemove", "w0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;Z)Z", "", "", "index", "G0", "(Ljava/util/List;I)Ljava/lang/Object;", "O0", "(Ljava/util/List;)Ljava/lang/Object;", "P0", "Q0", "R0", "N0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z", "X0", "x0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Z)Z", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
public class v extends u {
    @InlineOnly
    private static final <T> void A0(Collection<? super T> collection, Sequence<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        L0(collection, elements);
    }

    @InlineOnly
    private static final <T> void B0(Collection<? super T> collection, T[] elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        M0(collection, elements);
    }

    @InlineOnly
    private static final <T> void C0(Collection<? super T> collection, Iterable<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        s0(collection, elements);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InlineOnly
    private static final <T> void D0(Collection<? super T> collection, T t10) {
        Intrinsics.p(collection, "<this>");
        collection.add(t10);
    }

    @InlineOnly
    private static final <T> void E0(Collection<? super T> collection, Sequence<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        t0(collection, elements);
    }

    @InlineOnly
    private static final <T> void F0(Collection<? super T> collection, T[] elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        u0(collection, elements);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use removeAt(index) instead.", replaceWith = @ReplaceWith(expression = "removeAt(index)", imports = {}))
    @InlineOnly
    private static final <T> T G0(List<T> list, int i10) {
        Intrinsics.p(list, "<this>");
        return list.remove(i10);
    }

    @InlineOnly
    private static final <T> boolean H0(Collection<? extends T> collection, T t10) {
        Intrinsics.p(collection, "<this>");
        return TypeIntrinsics.a(collection).remove(t10);
    }

    public static <T> boolean I0(@qd.l Iterable<? extends T> iterable, @qd.l Function1<? super T, Boolean> predicate) {
        Intrinsics.p(iterable, "<this>");
        Intrinsics.p(predicate, "predicate");
        return w0(iterable, predicate, true);
    }

    public static <T> boolean J0(@qd.l Collection<? super T> collection, @qd.l Iterable<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        return collection.removeAll(v0(elements));
    }

    @InlineOnly
    private static final <T> boolean K0(Collection<? extends T> collection, Collection<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        return TypeIntrinsics.a(collection).removeAll(elements);
    }

    public static <T> boolean L0(@qd.l Collection<? super T> collection, @qd.l Sequence<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        List listI3 = SequencesKt.I3(elements);
        return !listI3.isEmpty() && collection.removeAll(listI3);
    }

    public static <T> boolean M0(@qd.l Collection<? super T> collection, @qd.l T[] elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        return !(elements.length == 0) && collection.removeAll(ArraysKt___ArraysJvmKt.t(elements));
    }

    public static <T> boolean N0(@qd.l List<T> list, @qd.l Function1<? super T, Boolean> predicate) {
        Intrinsics.p(list, "<this>");
        Intrinsics.p(predicate, "predicate");
        return x0(list, predicate, true);
    }

    @SinceKotlin(version = "1.4")
    public static <T> T O0(@qd.l List<T> list) {
        Intrinsics.p(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    @qd.m
    @SinceKotlin(version = "1.4")
    public static <T> T P0(@qd.l List<T> list) {
        Intrinsics.p(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    @SinceKotlin(version = "1.4")
    public static <T> T Q0(@qd.l List<T> list) {
        Intrinsics.p(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(CollectionsKt__CollectionsKt.L(list));
    }

    @qd.m
    @SinceKotlin(version = "1.4")
    public static <T> T R0(@qd.l List<T> list) {
        Intrinsics.p(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(CollectionsKt__CollectionsKt.L(list));
    }

    public static <T> boolean S0(@qd.l Iterable<? extends T> iterable, @qd.l Function1<? super T, Boolean> predicate) {
        Intrinsics.p(iterable, "<this>");
        Intrinsics.p(predicate, "predicate");
        return w0(iterable, predicate, false);
    }

    public static <T> boolean T0(@qd.l Collection<? super T> collection, @qd.l Iterable<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        return collection.retainAll(v0(elements));
    }

    @InlineOnly
    private static final <T> boolean U0(Collection<? extends T> collection, Collection<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        return TypeIntrinsics.a(collection).retainAll(elements);
    }

    public static final <T> boolean V0(@qd.l Collection<? super T> collection, @qd.l Sequence<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        List listI3 = SequencesKt.I3(elements);
        if (!listI3.isEmpty()) {
            return collection.retainAll(listI3);
        }
        boolean z10 = !collection.isEmpty();
        collection.clear();
        return z10;
    }

    public static final <T> boolean W0(@qd.l Collection<? super T> collection, @qd.l T[] elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        if (!(elements.length == 0)) {
            return collection.retainAll(ArraysKt___ArraysJvmKt.t(elements));
        }
        boolean z10 = !collection.isEmpty();
        collection.clear();
        return z10;
    }

    public static final <T> boolean X0(@qd.l List<T> list, @qd.l Function1<? super T, Boolean> predicate) {
        Intrinsics.p(list, "<this>");
        Intrinsics.p(predicate, "predicate");
        return x0(list, predicate, false);
    }

    private static final boolean Y0(Collection<?> collection) {
        boolean z10 = !collection.isEmpty();
        collection.clear();
        return z10;
    }

    public static <T> boolean s0(@qd.l Collection<? super T> collection, @qd.l Iterable<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        if (elements instanceof Collection) {
            return collection.addAll((Collection) elements);
        }
        Iterator<? extends T> it = elements.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> boolean t0(@qd.l Collection<? super T> collection, @qd.l Sequence<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        Iterator<? extends T> it = elements.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> boolean u0(@qd.l Collection<? super T> collection, @qd.l T[] elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        return collection.addAll(ArraysKt___ArraysJvmKt.t(elements));
    }

    @qd.l
    public static <T> Collection<T> v0(@qd.l Iterable<? extends T> iterable) {
        Intrinsics.p(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : CollectionsKt___CollectionsKt.a6(iterable);
    }

    private static final <T> boolean w0(Iterable<? extends T> iterable, Function1<? super T, Boolean> function1, boolean z10) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (function1.invoke(it.next()).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    private static final <T> boolean x0(List<T> list, Function1<? super T, Boolean> function1, boolean z10) {
        int i10;
        if (!(list instanceof RandomAccess)) {
            Intrinsics.n(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return w0(TypeIntrinsics.c(list), function1, z10);
        }
        int iL = CollectionsKt__CollectionsKt.L(list);
        if (iL >= 0) {
            int i11 = 0;
            i10 = 0;
            while (true) {
                T t10 = list.get(i11);
                if (function1.invoke(t10).booleanValue() != z10) {
                    if (i10 != i11) {
                        list.set(i10, t10);
                    }
                    i10++;
                }
                if (i11 == iL) {
                    break;
                }
                i11++;
            }
        } else {
            i10 = 0;
        }
        if (i10 >= list.size()) {
            return false;
        }
        int iL2 = CollectionsKt__CollectionsKt.L(list);
        if (i10 > iL2) {
            return true;
        }
        while (true) {
            list.remove(iL2);
            if (iL2 == i10) {
                return true;
            }
            iL2--;
        }
    }

    @InlineOnly
    private static final <T> void y0(Collection<? super T> collection, Iterable<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        J0(collection, elements);
    }

    @InlineOnly
    private static final <T> void z0(Collection<? super T> collection, T t10) {
        Intrinsics.p(collection, "<this>");
        collection.remove(t10);
    }
}