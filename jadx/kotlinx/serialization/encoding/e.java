package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.b0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Encoding.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u001dH&¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"J'\u0010$\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020#H&¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b'\u0010(JA\u0010,\u001a\u00020\u0004\"\n\b\u0000\u0010)*\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b,\u0010-JA\u0010.\u001a\u00020\u0004\"\b\b\u0000\u0010)*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2\b\u0010\f\u001a\u0004\u0018\u00018\u0000H'¢\u0006\u0004\b.\u0010-R\u0014\u00102\u001a\u00020/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lkotlinx/serialization/encoding/e;", "", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "c", "(Lkotlinx/serialization/descriptors/f;)V", "", "index", "", "p", "(Lkotlinx/serialization/descriptors/f;I)Z", "value", "n", "(Lkotlinx/serialization/descriptors/f;IZ)V", "", "i", "(Lkotlinx/serialization/descriptors/f;IB)V", "", "r", "(Lkotlinx/serialization/descriptors/f;IS)V", "", "h", "(Lkotlinx/serialization/descriptors/f;IC)V", "m", "(Lkotlinx/serialization/descriptors/f;II)V", "", "s", "(Lkotlinx/serialization/descriptors/f;IJ)V", "", "B", "(Lkotlinx/serialization/descriptors/f;IF)V", "", "F", "(Lkotlinx/serialization/descriptors/f;ID)V", "", "o", "(Lkotlinx/serialization/descriptors/f;ILjava/lang/String;)V", "Lkotlinx/serialization/encoding/h;", "u", "(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/h;", "T", "Lkotlinx/serialization/b0;", "serializer", "E", "(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/b0;Ljava/lang/Object;)V", "w", "Lkotlinx/serialization/modules/f;", "a", "()Lkotlinx/serialization/modules/f;", "serializersModule", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface e {

    /* JADX INFO: compiled from: Encoding.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        @kotlinx.serialization.g
        public static boolean a(@l e eVar, @l kotlinx.serialization.descriptors.f descriptor, int i10) {
            Intrinsics.p(descriptor, "descriptor");
            return true;
        }
    }

    void B(@l kotlinx.serialization.descriptors.f fVar, int i10, float f10);

    <T> void E(@l kotlinx.serialization.descriptors.f fVar, int i10, @l b0<? super T> b0Var, T t10);

    void F(@l kotlinx.serialization.descriptors.f fVar, int i10, double d10);

    @l
    kotlinx.serialization.modules.f a();

    void c(@l kotlinx.serialization.descriptors.f fVar);

    void h(@l kotlinx.serialization.descriptors.f fVar, int i10, char c10);

    void i(@l kotlinx.serialization.descriptors.f fVar, int i10, byte b10);

    void m(@l kotlinx.serialization.descriptors.f fVar, int i10, int i11);

    void n(@l kotlinx.serialization.descriptors.f fVar, int i10, boolean z10);

    void o(@l kotlinx.serialization.descriptors.f fVar, int i10, @l String str);

    @kotlinx.serialization.g
    boolean p(@l kotlinx.serialization.descriptors.f fVar, int i10);

    void r(@l kotlinx.serialization.descriptors.f fVar, int i10, short s10);

    void s(@l kotlinx.serialization.descriptors.f fVar, int i10, long j10);

    @l
    h u(@l kotlinx.serialization.descriptors.f fVar, int i10);

    @kotlinx.serialization.g
    <T> void w(@l kotlinx.serialization.descriptors.f fVar, int i10, @l b0<? super T> b0Var, @m T t10);
}