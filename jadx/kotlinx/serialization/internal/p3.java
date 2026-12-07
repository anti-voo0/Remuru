package kotlinx.serialization.internal;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lkotlinx/serialization/internal/p3;", "Lkotlinx/serialization/j;", "Lkotlin/UIntArray;", "Lkotlinx/serialization/internal/q2;", "Lkotlin/UInt;", "Lkotlinx/serialization/internal/o3;", "<init>", "()V", "", "B", "([I)I", "E", "([I)Lkotlinx/serialization/internal/o3;", "C", "()[I", "Lkotlinx/serialization/encoding/d;", "decoder", "index", "builder", "", "checkIndex", "", "D", "(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/o3;Z)V", "Lkotlinx/serialization/encoding/e;", "encoder", "content", "size", "F", "(Lkotlinx/serialization/encoding/e;[II)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@ExperimentalUnsignedTypes
@PublishedApi
@kotlinx.serialization.g
public final class p3 extends q2<UInt, UIntArray, o3> implements kotlinx.serialization.j<UIntArray> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final p3 f111044c = new p3();

    private p3() {
        super(cc.a.y(UInt.f107762b));
    }

    @Override // kotlinx.serialization.internal.q2
    public /* bridge */ /* synthetic */ void A(kotlinx.serialization.encoding.e eVar, UIntArray uIntArray, int i10) {
        F(eVar, uIntArray.G(), i10);
    }

    protected int B(@qd.l int[] collectionSize) {
        Intrinsics.p(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @qd.l
    protected int[] C() {
        return new int[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.q2
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void y(@qd.l kotlinx.serialization.encoding.d decoder, int i10, @qd.l o3 builder, boolean z10) {
        Intrinsics.p(decoder, "decoder");
        Intrinsics.p(builder, "builder");
        builder.e(decoder.k(a(), i10).s());
    }

    @qd.l
    protected o3 E(@qd.l int[] toBuilder) {
        Intrinsics.p(toBuilder, "$this$toBuilder");
        return new o3(toBuilder, null);
    }

    protected void F(@qd.l kotlinx.serialization.encoding.e encoder, @qd.l int[] content, int i10) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.u(a(), i11).q(content[i11]);
        }
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int j(Object obj) {
        return B(((UIntArray) obj).G());
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object p(Object obj) {
        return E(((UIntArray) obj).G());
    }

    @Override // kotlinx.serialization.internal.q2
    public UIntArray w() {
        return UIntArray.c(new int[0]);
    }
}