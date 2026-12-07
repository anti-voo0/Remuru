package kotlinx.serialization.modules;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.b0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PolymorphicModuleBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u00012\u00020\u0001B)\b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\r\u001a\u00020\f\"\b\b\u0001\u0010\t*\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\r\u0010\bJ:\u0010\u0015\u001a\u00020\f2+\u0010\u0014\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00130\u000e¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u0018\u001a\u00020\f2+\u0010\u0017\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00130\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR6\u0010\"\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0003\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00050 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R,\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010#\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010$R.\u0010\u0014\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0013\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006&"}, d2 = {"Lkotlinx/serialization/modules/b;", "", "Base", "Lkotlin/reflect/KClass;", "baseClass", "Lkotlinx/serialization/j;", "baseSerializer", "<init>", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)V", "T", "subclass", "serializer", "", "d", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "className", "Lkotlinx/serialization/e;", "defaultDeserializerProvider", "c", "(Lkotlin/jvm/functions/Function1;)V", "defaultSerializerProvider", "b", "Lkotlinx/serialization/modules/g;", "builder", "a", "(Lkotlinx/serialization/modules/g;)V", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/j;", "", "Lkotlin/Pair;", "Ljava/util/List;", "subclasses", "Lkotlinx/serialization/b0;", "Lkotlin/jvm/functions/Function1;", "e", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPolymorphicModuleBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PolymorphicModuleBuilder.kt\nkotlinx/serialization/modules/PolymorphicModuleBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,119:1\n1863#2:120\n1864#2:122\n78#3:121\n*S KotlinDebug\n*F\n+ 1 PolymorphicModuleBuilder.kt\nkotlinx/serialization/modules/PolymorphicModuleBuilder\n*L\n88#1:120\n88#1:122\n92#1:121\n*E\n"})
public final class b<Base> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final KClass<Base> f111124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final kotlinx.serialization.j<Base> f111125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final List<Pair<KClass<? extends Base>, kotlinx.serialization.j<? extends Base>>> f111126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private Function1<? super Base, ? extends b0<? super Base>> f111127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private Function1<? super String, ? extends kotlinx.serialization.e<? extends Base>> f111128e;

    @PublishedApi
    public b(@l KClass<Base> baseClass, @m kotlinx.serialization.j<Base> jVar) {
        Intrinsics.p(baseClass, "baseClass");
        this.f111124a = baseClass;
        this.f111125b = jVar;
        this.f111126c = new ArrayList();
    }

    @PublishedApi
    public final void a(@l g builder) {
        Intrinsics.p(builder, "builder");
        kotlinx.serialization.j<Base> jVar = this.f111125b;
        if (jVar != null) {
            KClass<Base> kClass = this.f111124a;
            g.l(builder, kClass, kClass, jVar, false, 8, null);
        }
        Iterator<T> it = this.f111126c.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            KClass kClass2 = (KClass) pair.a();
            kotlinx.serialization.j jVar2 = (kotlinx.serialization.j) pair.b();
            KClass<Base> kClass3 = this.f111124a;
            Intrinsics.n(kClass2, "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder>");
            Intrinsics.n(jVar2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            g.l(builder, kClass3, kClass2, jVar2, false, 8, null);
        }
        Function1<? super Base, ? extends b0<? super Base>> function1 = this.f111127d;
        if (function1 != null) {
            builder.j(this.f111124a, function1, false);
        }
        Function1<? super String, ? extends kotlinx.serialization.e<? extends Base>> function12 = this.f111128e;
        if (function12 != null) {
            builder.i(this.f111124a, function12, false);
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Deprecated in favor of function with more precise name: defaultDeserializer", replaceWith = @ReplaceWith(expression = "defaultDeserializer(defaultSerializerProvider)", imports = {}))
    public final void b(@l Function1<? super String, ? extends kotlinx.serialization.e<? extends Base>> defaultSerializerProvider) {
        Intrinsics.p(defaultSerializerProvider, "defaultSerializerProvider");
        c(defaultSerializerProvider);
    }

    public final void c(@l Function1<? super String, ? extends kotlinx.serialization.e<? extends Base>> defaultDeserializerProvider) {
        Intrinsics.p(defaultDeserializerProvider, "defaultDeserializerProvider");
        if (this.f111128e == null) {
            this.f111128e = defaultDeserializerProvider;
            return;
        }
        throw new IllegalArgumentException(("Default deserializer provider is already registered for class " + this.f111124a + ": " + this.f111128e).toString());
    }

    public final <T extends Base> void d(@l KClass<T> subclass, @l kotlinx.serialization.j<T> serializer) {
        Intrinsics.p(subclass, "subclass");
        Intrinsics.p(serializer, "serializer");
        this.f111126c.add(new Pair<>(subclass, serializer));
    }

    public /* synthetic */ b(KClass kClass, kotlinx.serialization.j jVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kClass, (i10 & 2) != 0 ? null : jVar);
    }
}