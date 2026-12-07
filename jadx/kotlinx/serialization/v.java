package kotlinx.serialization;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.collections.Grouping;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.d;
import kotlinx.serialization.descriptors.n;
import kotlinx.serialization.internal.c3;

/* JADX INFO: compiled from: SealedSerializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BI\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00060\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0\b¢\u0006\u0004\b\f\u0010\rBY\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00060\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0\b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\f\u0010\u0010J)\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001d\u0010(R0\u0010-\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R(\u0010/\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,¨\u00060"}, d2 = {"Lkotlinx/serialization/v;", "", "T", "Lkotlinx/serialization/internal/b;", "", "serialName", "Lkotlin/reflect/KClass;", "baseClass", "", "subclasses", "Lkotlinx/serialization/j;", "subclassSerializers", "<init>", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lkotlin/reflect/KClass;[Lkotlinx/serialization/j;)V", "", "classAnnotations", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lkotlin/reflect/KClass;[Lkotlinx/serialization/j;[Ljava/lang/annotation/Annotation;)V", "Lkotlinx/serialization/encoding/d;", "decoder", "klassName", "Lkotlinx/serialization/e;", "h", "(Lkotlinx/serialization/encoding/d;Ljava/lang/String;)Lkotlinx/serialization/e;", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "Lkotlinx/serialization/b0;", "i", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)Lkotlinx/serialization/b0;", "a", "Lkotlin/reflect/KClass;", "j", "()Lkotlin/reflect/KClass;", "", "b", "Ljava/util/List;", "_annotations", "Lkotlinx/serialization/descriptors/f;", "c", "Lkotlin/Lazy;", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "", "d", "Ljava/util/Map;", "class2Serializer", "e", "serialName2Serializer", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@i
@SourceDebugExtension({"SMAP\nSealedSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SealedSerializer.kt\nkotlinx/serialization/SealedClassSerializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,154:1\n1544#2:155\n1246#2,4:165\n53#3:156\n80#3,6:157\n462#4:163\n412#4:164\n82#5:169\n216#6,2:170\n*S KotlinDebug\n*F\n+ 1 SealedSerializer.kt\nkotlinx/serialization/SealedClassSerializer\n*L\n130#1:155\n140#1:165,4\n131#1:156\n131#1:157,6\n140#1:163\n140#1:164\n151#1:169\n109#1:170,2\n*E\n"})
public final class v<T> extends kotlinx.serialization.internal.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final KClass<T> f111155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private List<? extends Annotation> f111156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Lazy f111157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Map<KClass<? extends T>, j<? extends T>> f111158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Map<String, j<? extends T>> f111159e;

    /* JADX INFO: compiled from: _Collections.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0015\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b¸\u0006\u0000"}, d2 = {"kotlin/collections/CollectionsKt___CollectionsKt$groupingBy$1", "Lkotlin/collections/Grouping;", "", "b", "()Ljava/util/Iterator;", "element", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\n_Collections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt$groupingBy$1\n+ 2 SealedSerializer.kt\nkotlinx/serialization/SealedClassSerializer\n*L\n1#1,1546:1\n130#2:1547\n*E\n"})
    public static final class a implements Grouping<Map.Entry<? extends KClass<? extends T>, ? extends j<? extends T>>, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f111160a;

        public a(Iterable iterable) {
            this.f111160a = iterable;
        }

        @Override // kotlin.collections.Grouping
        public String a(Map.Entry<? extends KClass<? extends T>, ? extends j<? extends T>> entry) {
            return entry.getValue().a().h();
        }

        @Override // kotlin.collections.Grouping
        public Iterator<Map.Entry<? extends KClass<? extends T>, ? extends j<? extends T>>> b() {
            return this.f111160a.iterator();
        }
    }

    public v(@qd.l final String serialName, @qd.l KClass<T> baseClass, @qd.l KClass<? extends T>[] subclasses, @qd.l j<? extends T>[] subclassSerializers) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(subclasses, "subclasses");
        Intrinsics.p(subclassSerializers, "subclassSerializers");
        this.f111155a = baseClass;
        this.f111156b = EmptyList.f107855a;
        this.f111157c = LazyKt.b(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: kotlinx.serialization.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return v.n(serialName, this);
            }
        });
        if (subclasses.length != subclassSerializers.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + baseClass.V() + " should be marked @Serializable");
        }
        Map<KClass<? extends T>, j<? extends T>> mapB0 = MapsKt.B0(ArraysKt.VA(subclasses, subclassSerializers));
        this.f111158d = mapB0;
        a aVar = new a(mapB0.entrySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = aVar.b();
        while (itB.hasNext()) {
            Object next = itB.next();
            Object objA = aVar.a(next);
            Object obj = linkedHashMap.get(objA);
            if (obj == null) {
                linkedHashMap.containsKey(objA);
            }
            Map.Entry entry = (Map.Entry) next;
            Map.Entry entry2 = (Map.Entry) obj;
            String str = (String) objA;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + this.f111155a + "' have the same serial name '" + str + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(objA, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.j(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (j) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f111159e = linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.descriptors.f n(String str, final v vVar) {
        return kotlinx.serialization.descriptors.m.h(str, d.b.f110878a, new kotlinx.serialization.descriptors.f[0], new Function1() { // from class: kotlinx.serialization.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v.o(this.f111153a, (kotlinx.serialization.descriptors.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(final v vVar, kotlinx.serialization.descriptors.a buildSerialDescriptor) {
        Intrinsics.p(buildSerialDescriptor, "$this$buildSerialDescriptor");
        kotlinx.serialization.descriptors.a.b(buildSerialDescriptor, "type", ((c3) cc.a.K(StringCompanionObject.f108349a)).a(), null, false, 12, null);
        kotlinx.serialization.descriptors.a.b(buildSerialDescriptor, "value", kotlinx.serialization.descriptors.m.h("kotlinx.serialization.Sealed<" + vVar.f111155a.V() + '>', n.a.f110908a, new kotlinx.serialization.descriptors.f[0], new Function1() { // from class: kotlinx.serialization.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v.p(this.f111154a, (kotlinx.serialization.descriptors.a) obj);
            }
        }), null, false, 12, null);
        buildSerialDescriptor.l(vVar.f111156b);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(v vVar, kotlinx.serialization.descriptors.a buildSerialDescriptor) {
        Intrinsics.p(buildSerialDescriptor, "$this$buildSerialDescriptor");
        for (Map.Entry<String, j<? extends T>> entry : vVar.f111159e.entrySet()) {
            kotlinx.serialization.descriptors.a.b(buildSerialDescriptor, entry.getKey(), entry.getValue().a(), null, false, 12, null);
        }
        return Unit.f107790a;
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return (kotlinx.serialization.descriptors.f) this.f111157c.getValue();
    }

    @Override // kotlinx.serialization.internal.b
    @qd.m
    public e<T> h(@qd.l kotlinx.serialization.encoding.d decoder, @qd.m String str) {
        Intrinsics.p(decoder, "decoder");
        j<? extends T> jVar = this.f111159e.get(str);
        return jVar != null ? jVar : super.h(decoder, str);
    }

    @Override // kotlinx.serialization.internal.b
    @qd.m
    public b0<T> i(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l T value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        j<? extends T> jVar = this.f111158d.get(Reflection.d(value.getClass()));
        j<? extends T> jVarI = jVar != null ? jVar : super.i(encoder, value);
        if (jVarI != null) {
            return jVarI;
        }
        return null;
    }

    @Override // kotlinx.serialization.internal.b
    @qd.l
    public KClass<T> j() {
        return this.f111155a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @PublishedApi
    public v(@qd.l String serialName, @qd.l KClass<T> baseClass, @qd.l KClass<? extends T>[] subclasses, @qd.l j<? extends T>[] subclassSerializers, @qd.l Annotation[] classAnnotations) {
        this(serialName, baseClass, subclasses, subclassSerializers);
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(subclasses, "subclasses");
        Intrinsics.p(subclassSerializers, "subclassSerializers");
        Intrinsics.p(classAnnotations, "classAnnotations");
        this.f111156b = ArraysKt.t(classAnnotations);
    }
}