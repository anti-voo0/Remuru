package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lkotlinx/serialization/internal/k;", "Lkotlinx/serialization/j;", "", "Lkotlinx/serialization/internal/q2;", "", "Lkotlinx/serialization/internal/j;", "<init>", "()V", "", "B", "([B)I", "E", "([B)Lkotlinx/serialization/internal/j;", "C", "()[B", "Lkotlinx/serialization/encoding/d;", "decoder", "index", "builder", "", "checkIndex", "", "D", "(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/j;Z)V", "Lkotlinx/serialization/encoding/e;", "encoder", "content", "size", "F", "(Lkotlinx/serialization/encoding/e;[BI)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class k extends q2<Byte, byte[], j> implements kotlinx.serialization.j<byte[]> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final k f110991c = new k();

    private k() {
        super(cc.a.D(ByteCompanionObject.f108266a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int j(@qd.l byte[] bArr) {
        Intrinsics.p(bArr, "<this>");
        return bArr.length;
    }

    @qd.l
    protected byte[] C() {
        return new byte[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.q2
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void y(@qd.l kotlinx.serialization.encoding.d decoder, int i10, @qd.l j builder, boolean z10) {
        Intrinsics.p(decoder, "decoder");
        Intrinsics.p(builder, "builder");
        builder.e(decoder.z(a(), i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    @qd.l
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public j p(@qd.l byte[] bArr) {
        Intrinsics.p(bArr, "<this>");
        return new j(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.q2
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void A(@qd.l kotlinx.serialization.encoding.e encoder, @qd.l byte[] content, int i10) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.i(a(), i11, content[i11]);
        }
    }

    @Override // kotlinx.serialization.internal.q2
    public byte[] w() {
        return new byte[0];
    }
}