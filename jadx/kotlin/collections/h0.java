package kotlin.collections;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: MapsJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a9\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001aP\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012#\u0010\u000b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0081\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001aX\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u000f\u001a\u00020\u000e2#\u0010\u000b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0081\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bH\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001aE\u0010\u001d\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\u0006\u0010\u001a\u001a\u00028\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aA\u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 \"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001f\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b!\u0010\"\u001aG\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 \"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u000e\u0010$\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000#¢\u0006\u0004\b%\u0010&\u001a[\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 \"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001f\"\u0004\b\u0001\u0010\u00012*\u0010(\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020'\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b)\u0010*\u001ac\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 \"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010$\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000#2*\u0010(\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020'\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b+\u0010,\u001a \u0010/\u001a\u00020.*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-0\u0004H\u0087\b¢\u0006\u0004\b/\u00100\u001a8\u00101\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0081\b¢\u0006\u0004\b1\u0010\u0018\u001a9\u00102\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0000¢\u0006\u0004\b2\u0010\u0018\u001a\u0017\u00104\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000eH\u0001¢\u0006\u0004\b4\u00105\"\u0014\u00108\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00107\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00069"}, d2 = {"K", "V", "Lkotlin/Pair;", "pair", "", "k", "(Lkotlin/Pair;)Ljava/util/Map;", "Lkotlin/Function1;", "", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "f", "(Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "", "capacity", "e", "(ILkotlin/jvm/functions/Function1;)Ljava/util/Map;", "g", "()Ljava/util/Map;", "h", "(I)Ljava/util/Map;", "builder", "d", "(Ljava/util/Map;)Ljava/util/Map;", "Ljava/util/concurrent/ConcurrentMap;", "key", "Lkotlin/Function0;", "defaultValue", "i", "(Ljava/util/concurrent/ConcurrentMap;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "Ljava/util/SortedMap;", "q", "(Ljava/util/Map;)Ljava/util/SortedMap;", "Ljava/util/Comparator;", "comparator", "r", "(Ljava/util/Map;Ljava/util/Comparator;)Ljava/util/SortedMap;", "", "pairs", "m", "([Lkotlin/Pair;)Ljava/util/SortedMap;", "l", "(Ljava/util/Comparator;[Lkotlin/Pair;)Ljava/util/SortedMap;", "", "Ljava/util/Properties;", "n", "(Ljava/util/Map;)Ljava/util/Properties;", "p", "o", "expectedSize", "j", "(I)I", "a", "I", "INT_MAX_POWER_OF_TWO", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/MapsKt")
@SourceDebugExtension({"SMAP\nMapsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public class h0 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f107969a = 1073741824;

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static <K, V> Map<K, V> d(@qd.l Map<K, V> builder) {
        Intrinsics.p(builder, "builder");
        return ((MapBuilder) builder).m();
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @InlineOnly
    private static final <K, V> Map<K, V> e(int i10, Function1<? super Map<K, V>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        MapBuilder mapBuilder = new MapBuilder(i10);
        builderAction.invoke(mapBuilder);
        return d(mapBuilder);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @InlineOnly
    private static final <K, V> Map<K, V> f(Function1<? super Map<K, V>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        MapBuilder mapBuilder = new MapBuilder();
        builderAction.invoke(mapBuilder);
        return d(mapBuilder);
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static <K, V> Map<K, V> g() {
        return new MapBuilder();
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static <K, V> Map<K, V> h(int i10) {
        return new MapBuilder(i10);
    }

    public static final <K, V> V i(@qd.l ConcurrentMap<K, V> concurrentMap, K k10, @qd.l Function0<? extends V> defaultValue) {
        Intrinsics.p(concurrentMap, "<this>");
        Intrinsics.p(defaultValue, "defaultValue");
        V v10 = concurrentMap.get(k10);
        if (v10 != null) {
            return v10;
        }
        V vInvoke = defaultValue.invoke();
        V vPutIfAbsent = concurrentMap.putIfAbsent(k10, vInvoke);
        return vPutIfAbsent == null ? vInvoke : vPutIfAbsent;
    }

    @PublishedApi
    public static int j(int i10) {
        if (i10 < 0) {
            return i10;
        }
        if (i10 < 3) {
            return i10 + 1;
        }
        if (i10 < 1073741824) {
            return (int) ((i10 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    @qd.l
    public static <K, V> Map<K, V> k(@qd.l Pair<? extends K, ? extends V> pair) {
        Intrinsics.p(pair, "pair");
        Map<K, V> mapSingletonMap = Collections.singletonMap(pair.e(), pair.f());
        Intrinsics.o(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static final <K, V> SortedMap<K, V> l(@qd.l Comparator<? super K> comparator, @qd.l Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.p(comparator, "comparator");
        Intrinsics.p(pairs, "pairs");
        TreeMap treeMap = new TreeMap(comparator);
        i0.y0(treeMap, pairs);
        return treeMap;
    }

    @qd.l
    public static final <K extends Comparable<? super K>, V> SortedMap<K, V> m(@qd.l Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.p(pairs, "pairs");
        TreeMap treeMap = new TreeMap();
        i0.y0(treeMap, pairs);
        return treeMap;
    }

    @InlineOnly
    private static final Properties n(Map<String, String> map) {
        Intrinsics.p(map, "<this>");
        Properties properties = new Properties();
        properties.putAll(map);
        return properties;
    }

    @qd.l
    public static final <K, V> Map<K, V> o(@qd.l Map<? extends K, ? extends V> map) {
        Intrinsics.p(map, "<this>");
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> mapSingletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        Intrinsics.o(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    @InlineOnly
    private static final <K, V> Map<K, V> p(Map<K, ? extends V> map) {
        Intrinsics.p(map, "<this>");
        return o(map);
    }

    @qd.l
    public static final <K extends Comparable<? super K>, V> SortedMap<K, V> q(@qd.l Map<? extends K, ? extends V> map) {
        Intrinsics.p(map, "<this>");
        return new TreeMap(map);
    }

    @qd.l
    public static final <K, V> SortedMap<K, V> r(@qd.l Map<? extends K, ? extends V> map, @qd.l Comparator<? super K> comparator) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(comparator, "comparator");
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        return treeMap;
    }
}