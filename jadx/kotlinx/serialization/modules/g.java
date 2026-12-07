package kotlinx.serialization.modules;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.b0;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.modules.a;
import kotlinx.serialization.modules.j;
import qd.l;

/* JADX INFO: compiled from: SerializersModuleBuilders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJX\u0010\u0013\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062/\u0010\u0012\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014JM\u0010\u001a\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u0004\"\b\b\u0001\u0010\u0016*\u00028\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJR\u0010\u001f\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062)\u0010\u001e\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d0\rH\u0016¢\u0006\u0004\b\u001f\u0010\u0014JT\u0010$\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062+\u0010#\u001a'\u0012\u0015\u0012\u0013\u0018\u00010 ¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(!\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"0\rH\u0016¢\u0006\u0004\b$\u0010\u0014J\u0015\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J9\u0010-\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0012\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b-\u0010.JZ\u0010/\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062)\u0010\u001e\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d0\r2\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b/\u00100J\\\u00101\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062+\u0010#\u001a'\u0012\u0015\u0012\u0013\u0018\u00010 ¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(!\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"0\r2\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b1\u00100JW\u00104\u001a\u00020\n\"\b\b\u0000\u0010\u0015*\u00020\u0004\"\b\b\u0001\u0010\u0016*\u00028\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\b\b\u0002\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020%H\u0001¢\u0006\u0004\b6\u00107R$\u0010:\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020*088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00109R8\u0010;\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b08088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00109R<\u0010=\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001d0\rj\u0006\u0012\u0002\b\u0003`<088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00109R4\u0010>\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020 \u0012\b\u0012\u0006\u0012\u0002\b\u00030\b08088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00109RO\u0010A\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010 ¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\"0\rj\u0006\u0012\u0002\b\u0003`?088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00109R\u0016\u0010C\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010B¨\u0006D"}, d2 = {"Lkotlinx/serialization/modules/g;", "Lkotlinx/serialization/modules/j;", "<init>", "()V", "", "T", "Lkotlin/reflect/KClass;", "kClass", "Lkotlinx/serialization/j;", "serializer", "", "d", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "typeArgumentsSerializers", "provider", "f", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Base", "Sub", "baseClass", "actualClass", "actualSerializer", "c", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)V", "value", "Lkotlinx/serialization/b0;", "defaultSerializerProvider", "b", "", "className", "Lkotlinx/serialization/e;", "defaultDeserializerProvider", "a", "Lkotlinx/serialization/modules/f;", "module", "h", "(Lkotlinx/serialization/modules/f;)V", "forClass", "Lkotlinx/serialization/modules/a;", "", "allowOverwrite", "m", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/modules/a;Z)V", "j", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;Z)V", "i", "concreteClass", "concreteSerializer", "k", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/j;Z)V", "g", "()Lkotlinx/serialization/modules/f;", "", "Ljava/util/Map;", "class2ContextualProvider", "polyBase2Serializers", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "polyBase2DefaultSerializerProvider", "polyBase2NamedSerializers", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "e", "polyBase2DefaultDeserializerProvider", "Z", "hasInterfaceContextualSerializers", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSerializersModuleBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuilder\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n381#2,7:273\n381#2,7:280\n1#3:287\n*S KotlinDebug\n*F\n+ 1 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuilder\n*L\n197#1:273,7\n199#1:280,7\n*E\n"})
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Map<KClass<?>, a> f111135a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Map<KClass<?>, Map<KClass<?>, kotlinx.serialization.j<?>>> f111136b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Map<KClass<?>, Function1<?, b0<?>>> f111137c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final Map<KClass<?>, Map<String, kotlinx.serialization.j<?>>> f111138d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final Map<KClass<?>, Function1<String, kotlinx.serialization.e<?>>> f111139e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f111140f;

    @PublishedApi
    public g() {
    }

    public static /* synthetic */ void l(g gVar, KClass kClass, KClass kClass2, kotlinx.serialization.j jVar, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.k(kClass, kClass2, jVar, z10);
    }

    public static /* synthetic */ void n(g gVar, KClass kClass, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        gVar.m(kClass, aVar, z10);
    }

    @Override // kotlinx.serialization.modules.j
    public <Base> void a(@l KClass<Base> baseClass, @l Function1<? super String, ? extends kotlinx.serialization.e<? extends Base>> defaultDeserializerProvider) {
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(defaultDeserializerProvider, "defaultDeserializerProvider");
        i(baseClass, defaultDeserializerProvider, false);
    }

    @Override // kotlinx.serialization.modules.j
    public <Base> void b(@l KClass<Base> baseClass, @l Function1<? super Base, ? extends b0<? super Base>> defaultSerializerProvider) {
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(defaultSerializerProvider, "defaultSerializerProvider");
        j(baseClass, defaultSerializerProvider, false);
    }

    @Override // kotlinx.serialization.modules.j
    public <Base, Sub extends Base> void c(@l KClass<Base> baseClass, @l KClass<Sub> actualClass, @l kotlinx.serialization.j<Sub> actualSerializer) {
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(actualClass, "actualClass");
        Intrinsics.p(actualSerializer, "actualSerializer");
        k(baseClass, actualClass, actualSerializer, false);
    }

    @Override // kotlinx.serialization.modules.j
    public <T> void d(@l KClass<T> kClass, @l kotlinx.serialization.j<T> serializer) {
        Intrinsics.p(kClass, "kClass");
        Intrinsics.p(serializer, "serializer");
        m(kClass, new a.C1206a(serializer), false);
    }

    @Override // kotlinx.serialization.modules.j
    @Deprecated(level = DeprecationLevel.WARNING, message = "Deprecated in favor of function with more precise name: polymorphicDefaultDeserializer", replaceWith = @ReplaceWith(expression = "polymorphicDefaultDeserializer(baseClass, defaultDeserializerProvider)", imports = {}))
    public <Base> void e(@l KClass<Base> kClass, @l Function1<? super String, ? extends kotlinx.serialization.e<? extends Base>> function1) {
        j.a.d(this, kClass, function1);
    }

    @Override // kotlinx.serialization.modules.j
    public <T> void f(@l KClass<T> kClass, @l Function1<? super List<? extends kotlinx.serialization.j<?>>, ? extends kotlinx.serialization.j<?>> provider) {
        Intrinsics.p(kClass, "kClass");
        Intrinsics.p(provider, "provider");
        m(kClass, new a.b(provider), false);
    }

    @l
    @PublishedApi
    public final f g() {
        return new d(this.f111135a, this.f111136b, this.f111137c, this.f111138d, this.f111139e, this.f111140f);
    }

    public final void h(@l f module) {
        Intrinsics.p(module, "module");
        module.a(this);
    }

    @JvmName(name = "registerDefaultPolymorphicDeserializer")
    public final <Base> void i(@l KClass<Base> baseClass, @l Function1<? super String, ? extends kotlinx.serialization.e<? extends Base>> defaultDeserializerProvider, boolean z10) {
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(defaultDeserializerProvider, "defaultDeserializerProvider");
        Function1<String, kotlinx.serialization.e<?>> function1 = this.f111139e.get(baseClass);
        if (function1 == null || function1.equals(defaultDeserializerProvider) || z10) {
            this.f111139e.put(baseClass, defaultDeserializerProvider);
            return;
        }
        throw new IllegalArgumentException("Default deserializers provider for " + baseClass + " is already registered: " + function1);
    }

    @JvmName(name = "registerDefaultPolymorphicSerializer")
    public final <Base> void j(@l KClass<Base> baseClass, @l Function1<? super Base, ? extends b0<? super Base>> defaultSerializerProvider, boolean z10) {
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(defaultSerializerProvider, "defaultSerializerProvider");
        Function1<?, b0<?>> function1 = this.f111137c.get(baseClass);
        if (function1 == null || function1.equals(defaultSerializerProvider) || z10) {
            this.f111137c.put(baseClass, defaultSerializerProvider);
            return;
        }
        throw new IllegalArgumentException("Default serializers provider for " + baseClass + " is already registered: " + function1);
    }

    @JvmName(name = "registerPolymorphicSerializer")
    public final <Base, Sub extends Base> void k(@l KClass<Base> baseClass, @l KClass<Sub> concreteClass, @l kotlinx.serialization.j<Sub> concreteSerializer, boolean z10) {
        Object next;
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(concreteClass, "concreteClass");
        Intrinsics.p(concreteSerializer, "concreteSerializer");
        String strH = concreteSerializer.a().h();
        Map<KClass<?>, Map<KClass<?>, kotlinx.serialization.j<?>>> map = this.f111136b;
        Map<KClass<?>, kotlinx.serialization.j<?>> map2 = map.get(baseClass);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(baseClass, map2);
        }
        Map<KClass<?>, kotlinx.serialization.j<?>> map3 = map2;
        kotlinx.serialization.j<?> jVar = map3.get(concreteClass);
        Map<KClass<?>, Map<String, kotlinx.serialization.j<?>>> map4 = this.f111138d;
        Map<String, kotlinx.serialization.j<?>> map5 = map4.get(baseClass);
        if (map5 == null) {
            map5 = new HashMap<>();
            map4.put(baseClass, map5);
        }
        Map<String, kotlinx.serialization.j<?>> map6 = map5;
        if (z10) {
            if (jVar != null) {
                map6.remove(jVar.a().h());
            }
            map3.put(concreteClass, concreteSerializer);
            map6.put(strH, concreteSerializer);
            return;
        }
        if (jVar != null) {
            if (!jVar.equals(concreteSerializer)) {
                throw new e(baseClass, concreteClass);
            }
            map6.remove(jVar.a().h());
        }
        kotlinx.serialization.j<?> jVar2 = map6.get(strH);
        if (jVar2 == null) {
            map3.put(concreteClass, concreteSerializer);
            map6.put(strH, concreteSerializer);
            return;
        }
        Map<KClass<?>, kotlinx.serialization.j<?>> map7 = this.f111136b.get(baseClass);
        Intrinsics.m(map7);
        Iterator it = ((CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1) MapsKt.T0(map7)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Map.Entry) next).getValue() == jVar2) {
                    break;
                }
            }
        }
        throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + baseClass + "' have the same serial name '" + strH + "': '" + concreteClass + "' and '" + ((Map.Entry) next) + '\'');
    }

    @JvmName(name = "registerSerializer")
    public final <T> void m(@l KClass<T> forClass, @l a provider, boolean z10) {
        a aVar;
        Intrinsics.p(forClass, "forClass");
        Intrinsics.p(provider, "provider");
        if (!z10 && (aVar = this.f111135a.get(forClass)) != null && !aVar.equals(provider)) {
            throw new e("Contextual serializer or serializer provider for " + forClass + " already registered in this module");
        }
        this.f111135a.put(forClass, provider);
        if (e2.n(forClass)) {
            this.f111140f = true;
        }
    }
}