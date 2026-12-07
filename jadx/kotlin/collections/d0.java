package kotlin.collections;

import a0.d;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Grouping.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\u001a¥\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032b\u0010\f\u001a^\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00018\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00028\u00020\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a¹\u0001\u0010\u0013\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0016\b\u0003\u0010\u0011*\u0010\u0012\u0006\b\u0000\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0012\u001a\u00028\u00032b\u0010\f\u001a^\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00018\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00028\u00020\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aÆ\u0001\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000326\u0010\u0016\u001a2\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u00152K\u0010\f\u001aG\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u0017H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001aÚ\u0001\u0010\u001a\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0016\b\u0003\u0010\u0011*\u0010\u0012\u0006\b\u0000\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0012\u001a\u00028\u000326\u0010\u0016\u001a2\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u00152K\u0010\f\u001aG\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u0017H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0081\u0001\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u001c\u001a\u00028\u000226\u0010\f\u001a2\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u0015H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0095\u0001\u0010\u001f\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0016\b\u0003\u0010\u0011*\u0010\u0012\u0006\b\u0000\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0012\u001a\u00028\u00032\u0006\u0010\u001c\u001a\u00028\u000226\u0010\f\u001a2\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00020\u0015H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0092\u0001\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010!\"\b\b\u0001\u0010\u0000*\u00028\u0000\"\u0004\b\u0002\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00032K\u0010\f\u001aG\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00000\u0017H\u0087\bø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a¦\u0001\u0010$\u001a\u00028\u0003\"\u0004\b\u0000\u0010!\"\b\b\u0001\u0010\u0000*\u00028\u0000\"\u0004\b\u0002\u0010\u0001\"\u0016\b\u0003\u0010\u0011*\u0010\u0012\u0006\b\u0000\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00000\u0010*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00032\u0006\u0010\u0012\u001a\u00028\u00032K\u0010\f\u001aG\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00000\u0017H\u0087\bø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001aK\u0010'\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0016\b\u0002\u0010\u0011*\u0010\u0012\u0006\b\u0000\u0012\u00028\u0001\u0012\u0004\u0012\u00020&0\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0012\u001a\u00028\u0002H\u0007¢\u0006\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"T", "K", "R", "Lkotlin/collections/Grouping;", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "key", "accumulator", "element", "", "first", "operation", "", "c", "(Lkotlin/collections/Grouping;Lkotlin/jvm/functions/Function4;)Ljava/util/Map;", "", "M", "destination", "d", "(Lkotlin/collections/Grouping;Ljava/util/Map;Lkotlin/jvm/functions/Function4;)Ljava/util/Map;", "Lkotlin/Function2;", "initialValueSelector", "Lkotlin/Function3;", "g", "(Lkotlin/collections/Grouping;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)Ljava/util/Map;", "i", "(Lkotlin/collections/Grouping;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)Ljava/util/Map;", "initialValue", "f", "(Lkotlin/collections/Grouping;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/Map;", "h", "(Lkotlin/collections/Grouping;Ljava/util/Map;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/Map;", "S", "j", "(Lkotlin/collections/Grouping;Lkotlin/jvm/functions/Function3;)Ljava/util/Map;", "k", "(Lkotlin/collections/Grouping;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)Ljava/util/Map;", "", "e", "(Lkotlin/collections/Grouping;Ljava/util/Map;)Ljava/util/Map;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/GroupingKt")
@SourceDebugExtension({"SMAP\nGrouping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n*L\n1#1,291:1\n80#1,6:292\n53#1:298\n80#1,6:299\n80#1,6:305\n53#1:311\n80#1,6:312\n80#1,6:318\n53#1:324\n80#1,6:325\n80#1,6:331\n189#1:337\n80#1,6:338\n*S KotlinDebug\n*F\n+ 1 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n*L\n53#1:292,6\n112#1:298\n112#1:299,6\n143#1:305,6\n164#1:311\n164#1:312,6\n189#1:318,6\n211#1:324\n211#1:325,6\n239#1:331,6\n257#1:337\n257#1:338,6\n*E\n"})
class d0 extends c0 {
    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <T, K, R> Map<K, R> c(@qd.l Grouping<T, ? extends K> grouping, @qd.l Function4<? super K, ? super R, ? super T, ? super Boolean, ? extends R> operation) {
        Intrinsics.p(grouping, "<this>");
        Intrinsics.p(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = grouping.b();
        while (itB.hasNext()) {
            a0.d dVar = (Object) itB.next();
            Object objA = grouping.a(dVar);
            a0.d dVar2 = (Object) linkedHashMap.get(objA);
            linkedHashMap.put(objA, operation.H(objA, dVar2, dVar, Boolean.valueOf(dVar2 == null && !linkedHashMap.containsKey(objA))));
        }
        return linkedHashMap;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <T, K, R, M extends Map<? super K, R>> M d(@qd.l Grouping<T, ? extends K> grouping, @qd.l M destination, @qd.l Function4<? super K, ? super R, ? super T, ? super Boolean, ? extends R> operation) {
        Intrinsics.p(grouping, "<this>");
        Intrinsics.p(destination, "destination");
        Intrinsics.p(operation, "operation");
        Iterator itB = grouping.b();
        while (itB.hasNext()) {
            a0.d dVar = (Object) itB.next();
            Object objA = grouping.a(dVar);
            a0.d dVar2 = (Object) destination.get(objA);
            destination.put(objA, operation.H(objA, dVar2, dVar, Boolean.valueOf(dVar2 == null && !destination.containsKey(objA))));
        }
        return destination;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <T, K, M extends Map<? super K, Integer>> M e(@qd.l Grouping<T, ? extends K> grouping, @qd.l M destination) {
        Intrinsics.p(grouping, "<this>");
        Intrinsics.p(destination, "destination");
        Iterator itB = grouping.b();
        while (itB.hasNext()) {
            Object objA = grouping.a(itB.next());
            Object obj = destination.get(objA);
            if (obj == null && !destination.containsKey(objA)) {
                obj = 0;
            }
            destination.put(objA, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        return destination;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <T, K, R> Map<K, R> f(@qd.l Grouping<T, ? extends K> grouping, R r10, @qd.l Function2<? super R, ? super T, ? extends R> operation) {
        Intrinsics.p(grouping, "<this>");
        Intrinsics.p(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = grouping.b();
        while (itB.hasNext()) {
            a0.d dVar = (Object) itB.next();
            Object objA = grouping.a(dVar);
            d.a aVar = (Object) linkedHashMap.get(objA);
            if (aVar == null && !linkedHashMap.containsKey(objA)) {
                aVar = (Object) r10;
            }
            linkedHashMap.put(objA, operation.invoke(aVar, dVar));
        }
        return linkedHashMap;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <T, K, R> Map<K, R> g(@qd.l Grouping<T, ? extends K> grouping, @qd.l Function2<? super K, ? super T, ? extends R> initialValueSelector, @qd.l Function3<? super K, ? super R, ? super T, ? extends R> operation) {
        Intrinsics.p(grouping, "<this>");
        Intrinsics.p(initialValueSelector, "initialValueSelector");
        Intrinsics.p(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = grouping.b();
        while (itB.hasNext()) {
            a0.d dVar = (Object) itB.next();
            Object objA = grouping.a(dVar);
            R rInvoke = (Object) linkedHashMap.get(objA);
            if (rInvoke == null && !linkedHashMap.containsKey(objA)) {
                rInvoke = initialValueSelector.invoke(objA, dVar);
            }
            linkedHashMap.put(objA, operation.r(objA, rInvoke, dVar));
        }
        return linkedHashMap;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <T, K, R, M extends Map<? super K, R>> M h(@qd.l Grouping<T, ? extends K> grouping, @qd.l M destination, R r10, @qd.l Function2<? super R, ? super T, ? extends R> operation) {
        Intrinsics.p(grouping, "<this>");
        Intrinsics.p(destination, "destination");
        Intrinsics.p(operation, "operation");
        Iterator itB = grouping.b();
        while (itB.hasNext()) {
            a0.d dVar = (Object) itB.next();
            Object objA = grouping.a(dVar);
            d.a aVar = (Object) destination.get(objA);
            if (aVar == null && !destination.containsKey(objA)) {
                aVar = (Object) r10;
            }
            destination.put(objA, operation.invoke(aVar, dVar));
        }
        return destination;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <T, K, R, M extends Map<? super K, R>> M i(@qd.l Grouping<T, ? extends K> grouping, @qd.l M destination, @qd.l Function2<? super K, ? super T, ? extends R> initialValueSelector, @qd.l Function3<? super K, ? super R, ? super T, ? extends R> operation) {
        Intrinsics.p(grouping, "<this>");
        Intrinsics.p(destination, "destination");
        Intrinsics.p(initialValueSelector, "initialValueSelector");
        Intrinsics.p(operation, "operation");
        Iterator itB = grouping.b();
        while (itB.hasNext()) {
            a0.d dVar = (Object) itB.next();
            Object objA = grouping.a(dVar);
            R rInvoke = (Object) destination.get(objA);
            if (rInvoke == null && !destination.containsKey(objA)) {
                rInvoke = initialValueSelector.invoke(objA, dVar);
            }
            destination.put(objA, operation.r(objA, rInvoke, dVar));
        }
        return destination;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <S, T extends S, K> Map<K, S> j(@qd.l Grouping<T, ? extends K> grouping, @qd.l Function3<? super K, ? super S, ? super T, ? extends S> operation) {
        Intrinsics.p(grouping, "<this>");
        Intrinsics.p(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = grouping.b();
        while (itB.hasNext()) {
            S sR = (Object) itB.next();
            Object objA = grouping.a(sR);
            a0.d dVar = (Object) linkedHashMap.get(objA);
            if (!(dVar == null && !linkedHashMap.containsKey(objA))) {
                sR = operation.r(objA, dVar, sR);
            }
            linkedHashMap.put(objA, sR);
        }
        return linkedHashMap;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <S, T extends S, K, M extends Map<? super K, S>> M k(@qd.l Grouping<T, ? extends K> grouping, @qd.l M destination, @qd.l Function3<? super K, ? super S, ? super T, ? extends S> operation) {
        Intrinsics.p(grouping, "<this>");
        Intrinsics.p(destination, "destination");
        Intrinsics.p(operation, "operation");
        Iterator itB = grouping.b();
        while (itB.hasNext()) {
            S sR = (Object) itB.next();
            Object objA = grouping.a(sR);
            a0.d dVar = (Object) destination.get(objA);
            if (!(dVar == null && !destination.containsKey(objA))) {
                sR = operation.r(objA, dVar, sR);
            }
            destination.put(objA, sR);
        }
        return destination;
    }
}