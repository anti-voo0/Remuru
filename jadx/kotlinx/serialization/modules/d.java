package kotlinx.serialization.modules;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.b0;
import kotlinx.serialization.modules.a;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SerializersModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001Bî\u0001\u0012\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012*\u0010\u0007\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u0002\u0012.\u0010\u000b\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\t0\bj\u0006\u0012\u0002\b\u0003`\n0\u0002\u0012&\u0010\r\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u0002\u0012A\u0010\u0013\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00110\bj\u0006\u0012\u0002\b\u0003`\u00120\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\b\b\u0000\u0010\u0019*\u00020\u00182\u000e\u0010\u001a\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00032\u0006\u0010\u001b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011\"\b\b\u0000\u0010\u0019*\u00020\u00182\u000e\u0010\u001a\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001f\u0010 JA\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0019*\u00020\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0010\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*R$\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010+R8\u0010\u0007\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010+R<\u0010\u000b\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\t0\bj\u0006\u0012\u0002\b\u0003`\n0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010+R4\u0010\r\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+RO\u0010\u0013\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00110\bj\u0006\u0012\u0002\b\u0003`\u00120\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010+R\u001a\u0010\u0015\u001a\u00020\u00148\u0010X\u0090\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b.\u00101¨\u00062"}, d2 = {"Lkotlinx/serialization/modules/d;", "Lkotlinx/serialization/modules/f;", "", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/modules/a;", "class2ContextualFactory", "Lkotlinx/serialization/j;", "polyBase2Serializers", "Lkotlin/Function1;", "Lkotlinx/serialization/b0;", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "polyBase2DefaultSerializerProvider", "", "polyBase2NamedSerializers", "Lkotlin/ParameterName;", "name", "className", "Lkotlinx/serialization/e;", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "polyBase2DefaultDeserializerProvider", "", "hasInterfaceContextualSerializers", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Z)V", "", "T", "baseClass", "value", "h", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Lkotlinx/serialization/b0;", "serializedClassName", "g", "(Lkotlin/reflect/KClass;Ljava/lang/String;)Lkotlinx/serialization/e;", "kClass", "", "typeArgumentsSerializers", "c", "(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;", "Lkotlinx/serialization/modules/j;", "collector", "", "a", "(Lkotlinx/serialization/modules/j;)V", "Ljava/util/Map;", "b", "d", "e", "f", "Z", "()Z", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSerializersModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersModule.kt\nkotlinx/serialization/modules/SerialModuleImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,245:1\n216#2,2:246\n216#2:248\n216#2:249\n217#2:251\n217#2:252\n216#2,2:253\n216#2,2:255\n78#3:250\n*S KotlinDebug\n*F\n+ 1 SerializersModule.kt\nkotlinx/serialization/modules/SerialModuleImpl\n*L\n186#1:246,2\n196#1:248\n197#1:249\n197#1:251\n196#1:252\n206#1:253,2\n210#1:255,2\n201#1:250\n*E\n"})
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Map<KClass<?>, a> f111129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    @JvmField
    public final Map<KClass<?>, Map<KClass<?>, kotlinx.serialization.j<?>>> f111130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Map<KClass<?>, Function1<?, b0<?>>> f111131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final Map<KClass<?>, Map<String, kotlinx.serialization.j<?>>> f111132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final Map<KClass<?>, Function1<String, kotlinx.serialization.e<?>>> f111133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f111134f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(@l Map<KClass<?>, ? extends a> class2ContextualFactory, @l Map<KClass<?>, ? extends Map<KClass<?>, ? extends kotlinx.serialization.j<?>>> polyBase2Serializers, @l Map<KClass<?>, ? extends Function1<?, ? extends b0<?>>> polyBase2DefaultSerializerProvider, @l Map<KClass<?>, ? extends Map<String, ? extends kotlinx.serialization.j<?>>> polyBase2NamedSerializers, @l Map<KClass<?>, ? extends Function1<? super String, ? extends kotlinx.serialization.e<?>>> polyBase2DefaultDeserializerProvider, boolean z10) {
        super(null);
        Intrinsics.p(class2ContextualFactory, "class2ContextualFactory");
        Intrinsics.p(polyBase2Serializers, "polyBase2Serializers");
        Intrinsics.p(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        Intrinsics.p(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        Intrinsics.p(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f111129a = class2ContextualFactory;
        this.f111130b = polyBase2Serializers;
        this.f111131c = polyBase2DefaultSerializerProvider;
        this.f111132d = polyBase2NamedSerializers;
        this.f111133e = polyBase2DefaultDeserializerProvider;
        this.f111134f = z10;
    }

    @Override // kotlinx.serialization.modules.f
    public void a(@l j collector) {
        Intrinsics.p(collector, "collector");
        for (Map.Entry<KClass<?>, a> entry : this.f111129a.entrySet()) {
            KClass<?> key = entry.getKey();
            a value = entry.getValue();
            if (value instanceof a.C1206a) {
                Intrinsics.n(key, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                kotlinx.serialization.j<?> jVarB = ((a.C1206a) value).b();
                Intrinsics.n(jVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                collector.d(key, jVarB);
            } else {
                if (!(value instanceof a.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                collector.f(key, ((a.b) value).b());
            }
        }
        for (Map.Entry<KClass<?>, Map<KClass<?>, kotlinx.serialization.j<?>>> entry2 : this.f111130b.entrySet()) {
            KClass<?> key2 = entry2.getKey();
            for (Map.Entry<KClass<?>, kotlinx.serialization.j<?>> entry3 : entry2.getValue().entrySet()) {
                KClass<?> key3 = entry3.getKey();
                kotlinx.serialization.j<?> value2 = entry3.getValue();
                Intrinsics.n(key2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Intrinsics.n(key3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                Intrinsics.n(value2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                collector.c(key2, key3, value2);
            }
        }
        for (Map.Entry<KClass<?>, Function1<?, b0<?>>> entry4 : this.f111131c.entrySet()) {
            KClass<?> key4 = entry4.getKey();
            Function1<?, b0<?>> value3 = entry4.getValue();
            Intrinsics.n(key4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            Intrinsics.n(value3, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
            TypeIntrinsics.q(value3, 1);
            collector.b(key4, value3);
        }
        for (Map.Entry<KClass<?>, Function1<String, kotlinx.serialization.e<?>>> entry5 : this.f111133e.entrySet()) {
            KClass<?> key5 = entry5.getKey();
            Function1<String, kotlinx.serialization.e<?>> value4 = entry5.getValue();
            Intrinsics.n(key5, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            Intrinsics.n(value4, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
            TypeIntrinsics.q(value4, 1);
            collector.a(key5, value4);
        }
    }

    @Override // kotlinx.serialization.modules.f
    @m
    public <T> kotlinx.serialization.j<T> c(@l KClass<T> kClass, @l List<? extends kotlinx.serialization.j<?>> typeArgumentsSerializers) {
        Intrinsics.p(kClass, "kClass");
        Intrinsics.p(typeArgumentsSerializers, "typeArgumentsSerializers");
        a aVar = this.f111129a.get(kClass);
        kotlinx.serialization.j<T> jVar = aVar != null ? (kotlinx.serialization.j<T>) aVar.a(typeArgumentsSerializers) : null;
        if (jVar instanceof kotlinx.serialization.j) {
            return jVar;
        }
        return null;
    }

    @Override // kotlinx.serialization.modules.f
    public boolean e() {
        return this.f111134f;
    }

    @Override // kotlinx.serialization.modules.f
    @m
    public <T> kotlinx.serialization.e<T> g(@l KClass<? super T> baseClass, @m String str) {
        Intrinsics.p(baseClass, "baseClass");
        Map<String, kotlinx.serialization.j<?>> map = this.f111132d.get(baseClass);
        kotlinx.serialization.j<?> jVar = map != null ? map.get(str) : null;
        if (!(jVar instanceof kotlinx.serialization.j)) {
            jVar = null;
        }
        if (jVar != null) {
            return jVar;
        }
        Function1<String, kotlinx.serialization.e<?>> function1 = this.f111133e.get(baseClass);
        Function1<String, kotlinx.serialization.e<?>> function12 = TypeIntrinsics.B(function1, 1) ? function1 : null;
        if (function12 != null) {
            return (kotlinx.serialization.e) function12.invoke(str);
        }
        return null;
    }

    @Override // kotlinx.serialization.modules.f
    @m
    public <T> b0<T> h(@l KClass<? super T> baseClass, @l T value) {
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(value, "value");
        if (baseClass.M(value)) {
            Map<KClass<?>, kotlinx.serialization.j<?>> map = this.f111130b.get(baseClass);
            kotlinx.serialization.j<?> jVar = map != null ? map.get(Reflection.d(value.getClass())) : null;
            kotlinx.serialization.j<?> jVar2 = jVar instanceof b0 ? jVar : null;
            if (jVar2 != null) {
                return jVar2;
            }
            Function1<?, b0<?>> function1 = this.f111131c.get(baseClass);
            Function1<?, b0<?>> function12 = TypeIntrinsics.B(function1, 1) ? function1 : null;
            if (function12 != null) {
                return (b0) function12.invoke(value);
            }
        }
        return null;
    }
}