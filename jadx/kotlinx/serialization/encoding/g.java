package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Decoding.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00032\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a@\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0019\b\u0004\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0002\b\rH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"", "T", "Lkotlinx/serialization/encoding/f;", "Lkotlinx/serialization/e;", "deserializer", "Lkotlin/Function0;", "block", "a", "(Lkotlinx/serialization/encoding/f;Lkotlinx/serialization/e;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "Lkotlin/Function1;", "Lkotlinx/serialization/encoding/d;", "Lkotlin/ExtensionFunctionType;", "b", "(Lkotlinx/serialization/encoding/f;Lkotlinx/serialization/descriptors/f;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g {
    @m
    public static final <T> T a(@l f fVar, @l kotlinx.serialization.e<? extends T> deserializer, @l Function0<? extends T> block) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(deserializer, "deserializer");
        Intrinsics.p(block, "block");
        if (deserializer.a().b() || fVar.B()) {
            return (T) block.invoke();
        }
        return null;
    }

    public static final <T> T b(@l f fVar, @l kotlinx.serialization.descriptors.f descriptor, @l Function1<? super d, ? extends T> block) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(block, "block");
        d dVarB = fVar.b(descriptor);
        T t10 = (T) block.invoke(dVarB);
        dVarB.c(descriptor);
        return t10;
    }
}