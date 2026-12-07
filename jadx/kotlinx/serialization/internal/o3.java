package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.UIntArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lkotlinx/serialization/internal/o3;", "Lkotlinx/serialization/internal/o2;", "Lkotlin/UIntArray;", "bufferWithData", "<init>", "([ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "requiredCapacity", "", "b", "(I)V", "Lkotlin/UInt;", "c", "e", "f", "()[I", "a", "[I", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@ExperimentalUnsignedTypes
@PublishedApi
@kotlinx.serialization.g
public final class o3 extends o2<UIntArray> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private int[] f111038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f111039b;

    public /* synthetic */ o3(int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr);
    }

    @Override // kotlinx.serialization.internal.o2
    public /* bridge */ /* synthetic */ UIntArray a() {
        return UIntArray.c(f());
    }

    @Override // kotlinx.serialization.internal.o2
    public void b(int i10) {
        int[] iArr = this.f111038a;
        if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            this.f111038a = iArrCopyOf;
        }
    }

    @Override // kotlinx.serialization.internal.o2
    public int d() {
        return this.f111039b;
    }

    public final void e(int i10) {
        o2.c(this, 0, 1, null);
        int[] iArr = this.f111038a;
        int i11 = this.f111039b;
        this.f111039b = i11 + 1;
        iArr[i11] = i10;
    }

    @qd.l
    public int[] f() {
        int[] iArrCopyOf = Arrays.copyOf(this.f111038a, this.f111039b);
        Intrinsics.o(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    private o3(int[] bufferWithData) {
        Intrinsics.p(bufferWithData, "bufferWithData");
        this.f111038a = bufferWithData;
        this.f111039b = bufferWithData.length;
        b(10);
    }
}