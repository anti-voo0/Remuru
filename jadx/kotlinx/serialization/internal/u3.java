package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.UShortArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lkotlinx/serialization/internal/u3;", "Lkotlinx/serialization/internal/o2;", "Lkotlin/UShortArray;", "bufferWithData", "<init>", "([SLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "requiredCapacity", "", "b", "(I)V", "Lkotlin/UShort;", "c", "e", "(S)V", "f", "()[S", "a", "[S", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@ExperimentalUnsignedTypes
@PublishedApi
@kotlinx.serialization.g
public final class u3 extends o2<UShortArray> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private short[] f111076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f111077b;

    public /* synthetic */ u3(short[] sArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(sArr);
    }

    @Override // kotlinx.serialization.internal.o2
    public /* bridge */ /* synthetic */ UShortArray a() {
        return UShortArray.c(f());
    }

    @Override // kotlinx.serialization.internal.o2
    public void b(int i10) {
        short[] sArr = this.f111076a;
        if (sArr.length < i10) {
            int length = sArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i10);
            Intrinsics.o(sArrCopyOf, "copyOf(...)");
            this.f111076a = sArrCopyOf;
        }
    }

    @Override // kotlinx.serialization.internal.o2
    public int d() {
        return this.f111077b;
    }

    public final void e(short s10) {
        o2.c(this, 0, 1, null);
        short[] sArr = this.f111076a;
        int i10 = this.f111077b;
        this.f111077b = i10 + 1;
        sArr[i10] = s10;
    }

    @qd.l
    public short[] f() {
        short[] sArrCopyOf = Arrays.copyOf(this.f111076a, this.f111077b);
        Intrinsics.o(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    private u3(short[] bufferWithData) {
        Intrinsics.p(bufferWithData, "bufferWithData");
        this.f111076a = bufferWithData;
        this.f111077b = bufferWithData.length;
        b(10);
    }
}