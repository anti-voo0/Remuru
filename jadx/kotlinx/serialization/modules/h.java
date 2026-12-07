package kotlinx.serialization.modules;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SerializersModuleBuilders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a*\u0010\t\u001a\u00020\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001a,\u0010\u0010\u001a\u00020\u00062\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013\u001a.\u0010\u0014\u001a\u00020\r\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0015\u001ab\u0010\u001a\u001a\u00020\r\"\b\b\u0000\u0010\u0016*\u00020\u0000*\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\u001f\b\u0002\u0010\u000f\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0019\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001c"}, d2 = {"", "T", "Lkotlin/reflect/KClass;", "kClass", "Lkotlinx/serialization/j;", "serializer", "Lkotlinx/serialization/modules/f;", "f", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)Lkotlinx/serialization/modules/f;", "g", "(Lkotlinx/serialization/j;)Lkotlinx/serialization/modules/f;", "Lkotlin/Function1;", "Lkotlinx/serialization/modules/g;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/serialization/modules/f;", "a", "()Lkotlinx/serialization/modules/f;", "c", "(Lkotlinx/serialization/modules/g;Lkotlinx/serialization/j;)V", "Base", "baseClass", "baseSerializer", "Lkotlinx/serialization/modules/b;", "d", "(Lkotlinx/serialization/modules/g;Lkotlin/reflect/KClass;Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function1;)V", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSerializersModuleBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n1#1,272:1\n31#1,3:273\n*S KotlinDebug\n*F\n+ 1 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n15#1:273,3\n*E\n"})
public final class h {

    /* JADX INFO: compiled from: SerializersModuleBuilders.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a implements Function1<b<Object>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f111141a = new a();

        public final void d(b<Object> bVar) {
            Intrinsics.p(bVar, "<this>");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b<Object> bVar) {
            d(bVar);
            return Unit.f107790a;
        }
    }

    @l
    public static final f a() {
        return k.a();
    }

    @l
    public static final f b(@l Function1<? super g, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        g gVar = new g();
        builderAction.invoke(gVar);
        return gVar.g();
    }

    public static final <T> void c(g gVar, kotlinx.serialization.j<T> serializer) {
        Intrinsics.p(gVar, "<this>");
        Intrinsics.p(serializer, "serializer");
        Intrinsics.P();
        throw null;
    }

    public static final <Base> void d(@l g gVar, @l KClass<Base> baseClass, @m kotlinx.serialization.j<Base> jVar, @l Function1<? super b<? super Base>, Unit> builderAction) {
        Intrinsics.p(gVar, "<this>");
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(builderAction, "builderAction");
        b bVar = new b(baseClass, jVar);
        builderAction.invoke(bVar);
        bVar.a(gVar);
    }

    public static /* synthetic */ void e(g gVar, KClass baseClass, kotlinx.serialization.j jVar, Function1 builderAction, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            jVar = null;
        }
        if ((i10 & 4) != 0) {
            builderAction = a.f111141a;
        }
        Intrinsics.p(gVar, "<this>");
        Intrinsics.p(baseClass, "baseClass");
        Intrinsics.p(builderAction, "builderAction");
        b bVar = new b(baseClass, jVar);
        builderAction.invoke(bVar);
        bVar.a(gVar);
    }

    @l
    public static final <T> f f(@l KClass<T> kClass, @l kotlinx.serialization.j<T> serializer) {
        Intrinsics.p(kClass, "kClass");
        Intrinsics.p(serializer, "serializer");
        g gVar = new g();
        gVar.d(kClass, serializer);
        return gVar.g();
    }

    public static final <T> f g(kotlinx.serialization.j<T> serializer) {
        Intrinsics.p(serializer, "serializer");
        Intrinsics.P();
        throw null;
    }
}