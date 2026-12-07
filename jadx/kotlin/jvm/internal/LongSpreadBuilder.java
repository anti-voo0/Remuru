package kotlin.jvm.internal;

import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: PrimitiveSpreadBuilders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0003*\u00020\u0002H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lkotlin/jvm/internal/LongSpreadBuilder;", "Lkotlin/jvm/internal/PrimitiveSpreadBuilder;", "", "", "size", "<init>", "(I)V", "i", "([J)I", "", "value", "", "h", "(J)V", "j", "()[J", "d", "[J", "values", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LongSpreadBuilder extends PrimitiveSpreadBuilder<long[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final long[] f108322d;

    public LongSpreadBuilder(int i10) {
        super(i10);
        this.f108322d = new long[i10];
    }

    public final void h(long j10) {
        long[] jArr = this.f108322d;
        int iB = b();
        e(iB + 1);
        jArr[iB] = j10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int c(@l long[] jArr) {
        Intrinsics.p(jArr, "<this>");
        return jArr.length;
    }

    @l
    public final long[] j() {
        long[] jArr = this.f108322d;
        long[] jArr2 = new long[f()];
        g(jArr, jArr2);
        return jArr2;
    }
}