package kotlinx.serialization.encoding;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: Encoding.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a:\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aB\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0019\b\u0004\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001ai\u0010\u0015\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f24\b\u0004\u0010\u0007\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"Lkotlinx/serialization/encoding/h;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "Lkotlin/Function1;", "Lkotlinx/serialization/encoding/e;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Lkotlinx/serialization/encoding/h;Lkotlinx/serialization/descriptors/f;Lkotlin/jvm/functions/Function1;)V", "", "collectionSize", "a", "(Lkotlinx/serialization/encoding/h;Lkotlinx/serialization/descriptors/f;ILkotlin/jvm/functions/Function1;)V", "E", "", "collection", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "b", "(Lkotlinx/serialization/encoding/h;Lkotlinx/serialization/descriptors/f;Ljava/util/Collection;Lkotlin/jvm/functions/Function3;)V", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEncoding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,507:1\n488#1,2:508\n490#1,2:513\n1872#2,3:510\n*S KotlinDebug\n*F\n+ 1 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n*L\n501#1:508,2\n501#1:513,2\n502#1:510,3\n*E\n"})
public final class i {
    public static final void a(@l h hVar, @l kotlinx.serialization.descriptors.f descriptor, int i10, @l Function1<? super e, Unit> block) {
        Intrinsics.p(hVar, "<this>");
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(block, "block");
        e eVarX = hVar.x(descriptor, i10);
        block.invoke(eVarX);
        eVarX.c(descriptor);
    }

    public static final <E> void b(@l h hVar, @l kotlinx.serialization.descriptors.f descriptor, @l Collection<? extends E> collection, @l Function3<? super e, ? super Integer, ? super E, Unit> block) {
        Intrinsics.p(hVar, "<this>");
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(collection, "collection");
        Intrinsics.p(block, "block");
        e eVarX = hVar.x(descriptor, collection.size());
        int i10 = 0;
        for (Object obj : collection) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.b0();
                throw null;
            }
            block.r(eVarX, Integer.valueOf(i10), obj);
            i10 = i11;
        }
        eVarX.c(descriptor);
    }

    public static final void c(@l h hVar, @l kotlinx.serialization.descriptors.f descriptor, @l Function1<? super e, Unit> block) {
        Intrinsics.p(hVar, "<this>");
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(block, "block");
        e eVarB = hVar.b(descriptor);
        block.invoke(eVarB);
        eVarB.c(descriptor);
    }
}