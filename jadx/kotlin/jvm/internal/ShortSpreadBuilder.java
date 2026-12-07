package kotlin.jvm.internal;

import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: PrimitiveSpreadBuilders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0003*\u00020\u0002H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lkotlin/jvm/internal/ShortSpreadBuilder;", "Lkotlin/jvm/internal/PrimitiveSpreadBuilder;", "", "", "size", "<init>", "(I)V", "i", "([S)I", "", "value", "", "h", "(S)V", "j", "()[S", "d", "[S", "values", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ShortSpreadBuilder extends PrimitiveSpreadBuilder<short[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final short[] f108347d;

    public ShortSpreadBuilder(int i10) {
        super(i10);
        this.f108347d = new short[i10];
    }

    public final void h(short s10) {
        short[] sArr = this.f108347d;
        int iB = b();
        e(iB + 1);
        sArr[iB] = s10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int c(@l short[] sArr) {
        Intrinsics.p(sArr, "<this>");
        return sArr.length;
    }

    @l
    public final short[] j() {
        short[] sArr = this.f108347d;
        short[] sArr2 = new short[f()];
        g(sArr, sArr2);
        return sArr2;
    }
}