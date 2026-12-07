package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: CollectionsJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a2\u0010\b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`\u0007\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005H\u0081\b¢\u0006\u0004\b\b\u0010\t\u001a>\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\n2\u001d\u0010\u000f\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0081\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aF\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\n2\u0006\u0010\u0013\u001a\u00020\u00122\u001d\u0010\u000f\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0081\bø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\nH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0087\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000 H\u0007¢\u0006\u0004\b!\u0010\"\u001a-\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&\u001a$\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00052\n\u0010(\u001a\u0006\u0012\u0002\b\u00030'H\u0081\b¢\u0006\u0004\b*\u0010+\u001a6\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\n\u0010(\u001a\u0006\u0012\u0002\b\u00030'2\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0081\b¢\u0006\u0004\b-\u0010.\u001a1\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010/\u001a\u00020\u00122\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0000¢\u0006\u0004\b0\u00101\u001a3\u00104\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010)0\u0005\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00052\u0006\u00103\u001a\u000202H\u0000¢\u0006\u0004\b4\u00105\u001a\u0018\u00107\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u0012H\u0081\b¢\u0006\u0004\b7\u00108\u001a\u0018\u0010:\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u0012H\u0081\b¢\u0006\u0004\b:\u00108\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006;"}, d2 = {"T", "element", "", "l", "(Ljava/lang/Object;)Ljava/util/List;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "E", "Lkotlin/Function1;", "", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "d", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "capacity", "c", "(ILkotlin/jvm/functions/Function1;)Ljava/util/List;", "j", "()Ljava/util/List;", "k", "(I)Ljava/util/List;", "builder", "b", "(Ljava/util/List;)Ljava/util/List;", "Ljava/util/Enumeration;", "p", "(Ljava/util/Enumeration;)Ljava/util/List;", "", "m", "(Ljava/lang/Iterable;)Ljava/util/List;", "Ljava/util/Random;", "random", "n", "(Ljava/lang/Iterable;Ljava/util/Random;)Ljava/util/List;", "", "collection", "", "g", "(Ljava/util/Collection;)[Ljava/lang/Object;", "array", "h", "(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;", "collectionSize", "o", "(I[Ljava/lang/Object;)[Ljava/lang/Object;", "", "isVarargs", "i", "([Ljava/lang/Object;Z)[Ljava/lang/Object;", "index", "f", "(I)I", "count", "e", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension({"SMAP\nCollectionsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionsJVM.kt\nkotlin/collections/CollectionsKt__CollectionsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public class s {
    @InlineOnly
    private static final <T> ArrayList<T> a(T[] tArr) {
        Intrinsics.p(tArr, "<this>");
        return new ArrayList<>(CollectionsKt__CollectionsKt.u(tArr, true));
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static <E> List<E> b(@qd.l List<E> builder) {
        Intrinsics.p(builder, "builder");
        return ((ListBuilder) builder).x();
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @InlineOnly
    private static final <E> List<E> c(int i10, Function1<? super List<E>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        ListBuilder listBuilder = new ListBuilder(i10);
        builderAction.invoke(listBuilder);
        return b(listBuilder);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @InlineOnly
    private static final <E> List<E> d(Function1<? super List<E>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        List listJ = j();
        builderAction.invoke(listJ);
        return b(listJ);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @InlineOnly
    private static final int e(int i10) {
        if (i10 >= 0) {
            return i10;
        }
        CollectionsKt__CollectionsKt.a0();
        throw null;
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @InlineOnly
    private static final int f(int i10) {
        if (i10 >= 0) {
            return i10;
        }
        CollectionsKt__CollectionsKt.b0();
        throw null;
    }

    @InlineOnly
    private static final Object[] g(Collection<?> collection) {
        Intrinsics.p(collection, "collection");
        return CollectionToArray.a(collection);
    }

    @InlineOnly
    private static final <T> T[] h(Collection<?> collection, T[] array) {
        Intrinsics.p(collection, "collection");
        Intrinsics.p(array, "array");
        return (T[]) CollectionToArray.b(collection, array);
    }

    @qd.l
    public static final <T> Object[] i(@qd.l T[] tArr, boolean z10) {
        Intrinsics.p(tArr, "<this>");
        if (z10 && tArr.getClass().equals(Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static <E> List<E> j() {
        return new ListBuilder(0, 1, null);
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static <E> List<E> k(int i10) {
        return new ListBuilder(i10);
    }

    @qd.l
    public static <T> List<T> l(T t10) {
        List<T> listSingletonList = Collections.singletonList(t10);
        Intrinsics.o(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    @SinceKotlin(version = "1.2")
    @qd.l
    public static final <T> List<T> m(@qd.l Iterable<? extends T> iterable) {
        Intrinsics.p(iterable, "<this>");
        List<T> listC6 = CollectionsKt___CollectionsKt.c6(iterable);
        Collections.shuffle(listC6);
        return listC6;
    }

    @SinceKotlin(version = "1.2")
    @qd.l
    public static final <T> List<T> n(@qd.l Iterable<? extends T> iterable, @qd.l Random random) {
        Intrinsics.p(iterable, "<this>");
        Intrinsics.p(random, "random");
        List<T> listC6 = CollectionsKt___CollectionsKt.c6(iterable);
        Collections.shuffle(listC6, random);
        return listC6;
    }

    @qd.l
    public static <T> T[] o(int i10, @qd.l T[] array) {
        Intrinsics.p(array, "array");
        if (i10 < array.length) {
            array[i10] = null;
        }
        return array;
    }

    @InlineOnly
    private static final <T> List<T> p(Enumeration<T> enumeration) {
        Intrinsics.p(enumeration, "<this>");
        ArrayList list = Collections.list(enumeration);
        Intrinsics.o(list, "list(...)");
        return list;
    }
}