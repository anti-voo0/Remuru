package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CollectionDescriptors.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/serialization/internal/d1;", "Lkotlinx/serialization/internal/n1;", "Lkotlinx/serialization/descriptors/f;", "keyDesc", "valueDesc", "<init>", "(Lkotlinx/serialization/descriptors/f;Lkotlinx/serialization/descriptors/f;)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d1 extends n1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(@qd.l kotlinx.serialization.descriptors.f keyDesc, @qd.l kotlinx.serialization.descriptors.f valueDesc) {
        super("kotlin.collections.LinkedHashMap", keyDesc, valueDesc, null);
        Intrinsics.p(keyDesc, "keyDesc");
        Intrinsics.p(valueDesc, "valueDesc");
    }
}