package kotlin.collections;

import androidx.camera.camera2.internal.y4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.comparisons.ComparisonsKt;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Collections.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000H\u0087\b¢\u0006\u0004\b\r\u0010\t\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0000H\u0087\b¢\u0006\u0004\b\u0000\u0010\t\u001a&\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000fj\b\u0012\u0004\u0012\u00028\u0000`\u0010\"\u0004\b\u0000\u0010\u0000H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\u0013\u0010\f\u001a7\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000fj\b\u0012\u0004\u0012\u00028\u0000`\u0010\"\u0004\b\u0000\u0010\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0000*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0000*\u00020\u00162\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001\"\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001a\u0010\f\u001aJ\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u001c\u001a\u00020\u001b2!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00028\u00000\u001dH\u0087\bø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001aJ\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u001c\u001a\u00020\u001b2!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00028\u00000\u001dH\u0087\bø\u0001\u0000¢\u0006\u0004\b$\u0010#\u001aM\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010%2\u001f\b\u0001\u0010(\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00020&0\u001d¢\u0006\u0002\b'H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b)\u0010*\u001aU\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010%2\u0006\u0010+\u001a\u00020\u001b2\u001f\b\u0001\u0010(\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00020&0\u001d¢\u0006\u0002\b'H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b%\u0010#\u001a \u0010,\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087\b¢\u0006\u0004\b,\u0010-\u001a3\u0010.\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000¢\u0006\u0004\b.\u0010-\u001a(\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0087\b¢\u0006\u0004\b/\u00100\u001a(\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H\u0087\b¢\u0006\u0004\b1\u00102\u001aJ\u00106\u001a\u00028\u0001\"\u0010\b\u0000\u00103*\u0006\u0012\u0002\b\u00030\u0004*\u00028\u0001\"\u0004\b\u0001\u0010\u0018*\u00028\u00002\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u000104H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b6\u00107\u001a3\u00109\u001a\u00020\u0002\"\t\b\u0000\u0010\u0000¢\u0006\u0002\b8*\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087\b¢\u0006\u0004\b9\u0010:\u001a-\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000;2\u0006\u0010=\u001a\u00020<H\u0007¢\u0006\u0004\b>\u0010?\u001a%\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0000¢\u0006\u0004\b@\u00102\u001aG\u0010D\u001a\u00020\u001b\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000A*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00072\b\u0010\u0017\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010B\u001a\u00020\u001b2\b\b\u0002\u0010C\u001a\u00020\u001b¢\u0006\u0004\bD\u0010E\u001aU\u0010I\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0017\u001a\u00028\u00002\u001a\u0010H\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Fj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`G2\b\b\u0002\u0010B\u001a\u00020\u001b2\b\b\u0002\u0010C\u001a\u00020\u001b¢\u0006\u0004\bI\u0010J\u001ai\u00103\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010K*\b\u0012\u0004\u0012\u00028\u00010A*\b\u0012\u0004\u0012\u00028\u00000\u00072\b\u0010L\u001a\u0004\u0018\u00018\u00012\b\b\u0002\u0010B\u001a\u00020\u001b2\b\b\u0002\u0010C\u001a\u00020\u001b2\u0016\b\u0004\u0010M\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u001dH\u0086\bø\u0001\u0000¢\u0006\u0004\b3\u0010N\u001aE\u0010P\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00072\b\b\u0002\u0010B\u001a\u00020\u001b2\b\b\u0002\u0010C\u001a\u00020\u001b2\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001b0\u001d¢\u0006\u0004\bP\u0010Q\u001a'\u0010R\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001bH\u0002¢\u0006\u0004\bR\u0010S\u001a\u000f\u0010T\u001a\u00020&H\u0001¢\u0006\u0004\bT\u0010U\u001a\u000f\u0010V\u001a\u00020&H\u0001¢\u0006\u0004\bV\u0010U\u001a#\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00012\n\u0010W\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0000¢\u0006\u0004\bX\u0010Y\u001a5\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\n\u0010W\u001a\u0006\u0012\u0002\b\u00030\u00042\f\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b[\u0010\\\"\u0019\u0010_\u001a\u00020]*\u0006\u0012\u0002\b\u00030\u00048F¢\u0006\u0006\u001a\u0004\bK\u0010^\"!\u0010b\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00078F¢\u0006\u0006\u001a\u0004\b`\u0010a\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006c"}, d2 = {"T", "", "", "isVarargs", "", "u", "([Ljava/lang/Object;Z)Ljava/util/Collection;", "", "J", "()Ljava/util/List;", "elements", "Q", "([Ljava/lang/Object;)Ljava/util/List;", "P", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "s", "()Ljava/util/ArrayList;", "U", "t", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "", "element", "R", "(Ljava/lang/Object;)Ljava/util/List;", "S", "", "size", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "init", "q", "(ILkotlin/jvm/functions/Function1;)Ljava/util/List;", "r", "E", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "F", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "capacity", "N", "(Ljava/util/Collection;)Z", "O", "W", "(Ljava/util/Collection;)Ljava/util/Collection;", "X", "(Ljava/util/List;)Ljava/util/List;", "C", "Lkotlin/Function0;", "defaultValue", "M", "(Ljava/util/Collection;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlin/internal/OnlyInputTypes;", "I", "(Ljava/util/Collection;Ljava/util/Collection;)Z", "", "Lkotlin/random/Random;", "random", "Z", "(Ljava/lang/Iterable;Lkotlin/random/Random;)Ljava/util/List;", "V", "", "fromIndex", "toIndex", "x", "(Ljava/util/List;Ljava/lang/Comparable;II)I", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "y", "(Ljava/util/List;Ljava/lang/Object;Ljava/util/Comparator;II)I", "K", "key", "selector", "(Ljava/util/List;Ljava/lang/Comparable;IILkotlin/jvm/functions/Function1;)I", "comparison", "w", "(Ljava/util/List;IILkotlin/jvm/functions/Function1;)I", "Y", "(III)V", "b0", "()V", "a0", "collection", "G", "(Ljava/util/Collection;)[Ljava/lang/Object;", "array", "H", "(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;", "Lkotlin/ranges/IntRange;", "(Ljava/util/Collection;)Lkotlin/ranges/IntRange;", "indices", "L", "(Ljava/util/List;)I", "lastIndex", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,527:1\n1#2:528\n*E\n"})
public class CollectionsKt__CollectionsKt extends s {
    public static /* synthetic */ int A(List list, Comparable comparable, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = list.size();
        }
        return x(list, comparable, i10, i11);
    }

    public static /* synthetic */ int B(List list, Object obj, Comparator comparator, int i10, int i11, int i12, Object obj2) {
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = list.size();
        }
        return y(list, obj, comparator, i10, i11);
    }

    public static final <T, K extends Comparable<? super K>> int C(@qd.l List<? extends T> list, @qd.m K k10, int i10, int i11, @qd.l Function1<? super T, ? extends K> selector) {
        Intrinsics.p(list, "<this>");
        Intrinsics.p(selector, "selector");
        return w(list, i10, i11, new CollectionsKt__CollectionsKt$binarySearchBy$1(selector, k10));
    }

    public static /* synthetic */ int D(List list, Comparable comparable, int i10, int i11, Function1 selector, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = list.size();
        }
        Intrinsics.p(list, "<this>");
        Intrinsics.p(selector, "selector");
        return w(list, i10, i11, new CollectionsKt__CollectionsKt$binarySearchBy$1(selector, comparable));
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final <E> List<E> E(int i10, @BuilderInference Function1<? super List<E>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        ListBuilder listBuilder = new ListBuilder(i10);
        builderAction.invoke(listBuilder);
        return s.b(listBuilder);
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final <E> List<E> F(@BuilderInference Function1<? super List<E>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        List listJ = s.j();
        builderAction.invoke(listJ);
        return s.b(listJ);
    }

    @qd.l
    public static final Object[] G(@qd.l Collection<?> collection) {
        Intrinsics.p(collection, "collection");
        int i10 = 0;
        if (collection.isEmpty()) {
            return new Object[0];
        }
        Object[] objArr = new Object[collection.size()];
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return objArr;
    }

    @qd.l
    public static final <T> T[] H(@qd.l Collection<?> collection, @qd.l T[] array) {
        Intrinsics.p(collection, "collection");
        Intrinsics.p(array, "array");
        int i10 = 0;
        if (collection.isEmpty()) {
            s.o(0, array);
            return array;
        }
        if (array.length < collection.size()) {
            array = (T[]) d.a(array, collection.size());
        }
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            array[i10] = it.next();
            i10++;
        }
        s.o(collection.size(), array);
        return array;
    }

    @InlineOnly
    private static final <T> boolean I(Collection<? extends T> collection, Collection<? extends T> elements) {
        Intrinsics.p(collection, "<this>");
        Intrinsics.p(elements, "elements");
        return collection.containsAll(elements);
    }

    @qd.l
    public static <T> List<T> J() {
        return EmptyList.f107855a;
    }

    @qd.l
    public static IntRange K(@qd.l Collection<?> collection) {
        Intrinsics.p(collection, "<this>");
        return new IntRange(0, collection.size() - 1, 1);
    }

    public static <T> int L(@qd.l List<? extends T> list) {
        Intrinsics.p(list, "<this>");
        return list.size() - 1;
    }

    /* JADX WARN: Incorrect types in method signature: <C::Ljava/util/Collection<*>;:TR;R:Ljava/lang/Object;>(TC;Lkotlin/jvm/functions/Function0<+TR;>;)TR; */
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final Object M(Collection collection, Function0 defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        return collection.isEmpty() ? defaultValue.invoke() : collection;
    }

    @InlineOnly
    private static final <T> boolean N(Collection<? extends T> collection) {
        Intrinsics.p(collection, "<this>");
        return !collection.isEmpty();
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <T> boolean O(Collection<? extends T> collection) {
        return collection == null || collection.isEmpty();
    }

    @InlineOnly
    private static final <T> List<T> P() {
        return EmptyList.f107855a;
    }

    @qd.l
    public static <T> List<T> Q(@qd.l T... elements) {
        Intrinsics.p(elements, "elements");
        return elements.length > 0 ? ArraysKt___ArraysJvmKt.t(elements) : EmptyList.f107855a;
    }

    @qd.l
    public static <T> List<T> R(@qd.m T t10) {
        return t10 != null ? s.l(t10) : EmptyList.f107855a;
    }

    @qd.l
    public static <T> List<T> S(@qd.l T... elements) {
        Intrinsics.p(elements, "elements");
        return ArraysKt___ArraysKt.lb(elements);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <T> List<T> T() {
        return new ArrayList();
    }

    @qd.l
    public static <T> List<T> U(@qd.l T... elements) {
        Intrinsics.p(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(u(elements, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final <T> List<T> V(@qd.l List<? extends T> list) {
        Intrinsics.p(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : s.l(list.get(0)) : EmptyList.f107855a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InlineOnly
    private static final <T> Collection<T> W(Collection<? extends T> collection) {
        return collection == 0 ? EmptyList.f107855a : collection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InlineOnly
    private static final <T> List<T> X(List<? extends T> list) {
        return list == 0 ? EmptyList.f107855a : list;
    }

    private static final void Y(int i10, int i11, int i12) {
        if (i11 > i12) {
            throw new IllegalArgumentException(androidx.compose.runtime.collection.e.a("fromIndex (", i11, ") is greater than toIndex (", i12, ")."));
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException(y4.a("fromIndex (", i11, ") is less than zero."));
        }
        if (i12 > i10) {
            throw new IndexOutOfBoundsException(androidx.compose.runtime.collection.e.a("toIndex (", i12, ") is greater than size (", i10, ")."));
        }
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    public static final <T> List<T> Z(@qd.l Iterable<? extends T> iterable, @qd.l Random random) {
        Intrinsics.p(iterable, "<this>");
        Intrinsics.p(random, "random");
        List<T> listC6 = CollectionsKt___CollectionsKt.c6(iterable);
        CollectionsKt___CollectionsKt.j5(listC6, random);
        return listC6;
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    public static void a0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    public static void b0() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <T> List<T> q(int i10, Function1<? super Integer, ? extends T> init) {
        Intrinsics.p(init, "init");
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(init.invoke(Integer.valueOf(i11)));
        }
        return arrayList;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <T> List<T> r(int i10, Function1<? super Integer, ? extends T> init) {
        Intrinsics.p(init, "init");
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(init.invoke(Integer.valueOf(i11)));
        }
        return arrayList;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <T> ArrayList<T> s() {
        return new ArrayList<>();
    }

    @qd.l
    public static <T> ArrayList<T> t(@qd.l T... elements) {
        Intrinsics.p(elements, "elements");
        return elements.length == 0 ? new ArrayList<>() : new ArrayList<>(u(elements, true));
    }

    @qd.l
    public static final <T> Collection<T> u(@qd.l T[] tArr, boolean z10) {
        Intrinsics.p(tArr, "<this>");
        return new c(tArr, z10);
    }

    public static /* synthetic */ Collection v(Object[] objArr, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return u(objArr, z10);
    }

    public static final <T> int w(@qd.l List<? extends T> list, int i10, int i11, @qd.l Function1<? super T, Integer> comparison) {
        Intrinsics.p(list, "<this>");
        Intrinsics.p(comparison, "comparison");
        Y(list.size(), i10, i11);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int iIntValue = comparison.invoke(list.get(i13)).intValue();
            if (iIntValue < 0) {
                i10 = i13 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final <T extends Comparable<? super T>> int x(@qd.l List<? extends T> list, @qd.m T t10, int i10, int i11) {
        Intrinsics.p(list, "<this>");
        Y(list.size(), i10, i11);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int iL = ComparisonsKt.l(list.get(i13), t10);
            if (iL < 0) {
                i10 = i13 + 1;
            } else {
                if (iL <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final <T> int y(@qd.l List<? extends T> list, T t10, @qd.l Comparator<? super T> comparator, int i10, int i11) {
        Intrinsics.p(list, "<this>");
        Intrinsics.p(comparator, "comparator");
        Y(list.size(), i10, i11);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int iCompare = comparator.compare(list.get(i13), t10);
            if (iCompare < 0) {
                i10 = i13 + 1;
            } else {
                if (iCompare <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static /* synthetic */ int z(List list, int i10, int i11, Function1 function1, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = list.size();
        }
        return w(list, i10, i11, function1);
    }
}