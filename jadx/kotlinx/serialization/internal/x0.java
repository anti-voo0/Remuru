package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lkotlinx/serialization/internal/x0;", "Lkotlinx/serialization/j;", "", "Lkotlinx/serialization/internal/q2;", "", "Lkotlinx/serialization/internal/w0;", "<init>", "()V", "B", "([I)I", "E", "([I)Lkotlinx/serialization/internal/w0;", "C", "()[I", "Lkotlinx/serialization/encoding/d;", "decoder", "index", "builder", "", "checkIndex", "", "D", "(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/w0;Z)V", "Lkotlinx/serialization/encoding/e;", "encoder", "content", "size", "F", "(Lkotlinx/serialization/encoding/e;[II)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class x0 extends q2<Integer, int[], w0> implements kotlinx.serialization.j<int[]> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final x0 f111099c = new x0();

    private x0() {
        super(cc.a.H(IntCompanionObject.f108310a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int j(@qd.l int[] iArr) {
        Intrinsics.p(iArr, "<this>");
        return iArr.length;
    }

    @qd.l
    protected int[] C() {
        return new int[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.q2
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void y(@qd.l kotlinx.serialization.encoding.d decoder, int i10, @qd.l w0 builder, boolean z10) {
        Intrinsics.p(decoder, "decoder");
        Intrinsics.p(builder, "builder");
        builder.e(decoder.e(a(), i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    @qd.l
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public w0 p(@qd.l int[] iArr) {
        Intrinsics.p(iArr, "<this>");
        return new w0(iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.q2
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void A(@qd.l kotlinx.serialization.encoding.e encoder, @qd.l int[] content, int i10) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.m(a(), i11, content[i11]);
        }
    }

    @Override // kotlinx.serialization.internal.q2
    public int[] w() {
        return new int[0];
    }
}