package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lkotlinx/serialization/internal/w0;", "Lkotlinx/serialization/internal/o2;", "", "bufferWithData", "<init>", "([I)V", "", "requiredCapacity", "", "b", "(I)V", "c", "e", "f", "()[I", "a", "[I", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class w0 extends o2<int[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private int[] f111092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f111093b;

    public w0(@qd.l int[] bufferWithData) {
        Intrinsics.p(bufferWithData, "bufferWithData");
        this.f111092a = bufferWithData;
        this.f111093b = bufferWithData.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.o2
    public void b(int i10) {
        int[] iArr = this.f111092a;
        if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            this.f111092a = iArrCopyOf;
        }
    }

    @Override // kotlinx.serialization.internal.o2
    public int d() {
        return this.f111093b;
    }

    public final void e(int i10) {
        o2.c(this, 0, 1, null);
        int[] iArr = this.f111092a;
        int i11 = this.f111093b;
        this.f111093b = i11 + 1;
        iArr[i11] = i10;
    }

    @Override // kotlinx.serialization.internal.o2
    @qd.l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int[] a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f111092a, this.f111093b);
        Intrinsics.o(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }
}