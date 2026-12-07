package kotlinx.serialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.internal.v2;

/* JADX INFO: compiled from: ContextAware.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\n\u001a\u00020\u0001*\u00020\u00012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\"$\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lkotlinx/serialization/modules/f;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "c", "(Lkotlinx/serialization/modules/f;Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/descriptors/f;", "", "d", "(Lkotlinx/serialization/modules/f;Lkotlinx/serialization/descriptors/f;)Ljava/util/List;", "Lkotlin/reflect/KClass;", "context", "e", "(Lkotlinx/serialization/descriptors/f;Lkotlin/reflect/KClass;)Lkotlinx/serialization/descriptors/f;", "a", "(Lkotlinx/serialization/descriptors/f;)Lkotlin/reflect/KClass;", "b", "(Lkotlinx/serialization/descriptors/f;)V", "capturedKClass", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nkotlinx/serialization/descriptors/ContextAwareKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1#2:112\n1557#3:113\n1628#3,3:114\n*S KotlinDebug\n*F\n+ 1 ContextAware.kt\nkotlinx/serialization/descriptors/ContextAwareKt\n*L\n76#1:113\n76#1:114,3\n*E\n"})
public final class b {
    @qd.m
    public static final KClass<?> a(@qd.l f fVar) {
        Intrinsics.p(fVar, "<this>");
        if (fVar instanceof c) {
            return ((c) fVar).f110875b;
        }
        if (fVar instanceof v2) {
            return a(((v2) fVar).j());
        }
        return null;
    }

    @kotlinx.serialization.g
    public static /* synthetic */ void b(f fVar) {
    }

    @qd.m
    @kotlinx.serialization.g
    public static final f c(@qd.l kotlinx.serialization.modules.f fVar, @qd.l f descriptor) {
        kotlinx.serialization.j jVarD;
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(descriptor, "descriptor");
        KClass<?> kClassA = a(descriptor);
        if (kClassA == null || (jVarD = kotlinx.serialization.modules.f.d(fVar, kClassA, null, 2, null)) == null) {
            return null;
        }
        return jVarD.a();
    }

    @qd.l
    @kotlinx.serialization.g
    public static final List<f> d(@qd.l kotlinx.serialization.modules.f fVar, @qd.l f descriptor) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(descriptor, "descriptor");
        KClass<?> kClassA = a(descriptor);
        if (kClassA == null) {
            return EmptyList.f107855a;
        }
        Map<KClass<?>, kotlinx.serialization.j<?>> map = ((kotlinx.serialization.modules.d) fVar).f111130b.get(kClassA);
        Collection<kotlinx.serialization.j<?>> collectionValues = map != null ? map.values() : null;
        if (collectionValues == null) {
            collectionValues = EmptyList.f107855a;
        }
        Collection<kotlinx.serialization.j<?>> collection = collectionValues;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((kotlinx.serialization.j) it.next()).a());
        }
        return arrayList;
    }

    @qd.l
    public static final f e(@qd.l f fVar, @qd.l KClass<?> context) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(context, "context");
        return new c(fVar, context);
    }
}