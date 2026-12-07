package kotlinx.serialization.modules;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: PolymorphicModuleBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0002\u0018\u0001*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a>\u0010\u000b\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0002\u0018\u0001*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0086\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "Base", "T", "Lkotlinx/serialization/modules/b;", "Lkotlinx/serialization/j;", "serializer", "", "b", "(Lkotlinx/serialization/modules/b;Lkotlinx/serialization/j;)V", "Lkotlin/reflect/KClass;", "clazz", "a", "(Lkotlinx/serialization/modules/b;Lkotlin/reflect/KClass;)V", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final <Base, T extends Base> void a(b<? super Base> bVar, KClass<T> clazz) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(clazz, "clazz");
        Intrinsics.P();
        throw null;
    }

    public static final <Base, T extends Base> void b(b<? super Base> bVar, kotlinx.serialization.j<T> serializer) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(serializer, "serializer");
        Intrinsics.P();
        throw null;
    }
}