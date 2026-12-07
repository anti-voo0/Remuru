package kotlin.jvm.internal;

import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: PrimitiveSpreadBuilders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0003*\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\"\u0010\u0016\u001a\u00020\u00038\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0006R\"\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00178\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u0012\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lkotlin/jvm/internal/PrimitiveSpreadBuilder;", "", "T", "", "size", "<init>", "(I)V", "c", "(Ljava/lang/Object;)I", "spreadArgument", "", "a", "(Ljava/lang/Object;)V", "f", "()I", "values", "result", "g", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "I", "b", "e", "position", "", "[Ljava/lang/Object;", "d", "()V", "spreads", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PrimitiveSpreadBuilder<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f108325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f108326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final T[] f108327c;

    public PrimitiveSpreadBuilder(int i10) {
        this.f108325a = i10;
        this.f108327c = (T[]) new Object[i10];
    }

    private static /* synthetic */ void d() {
    }

    public final void a(@l T spreadArgument) {
        Intrinsics.p(spreadArgument, "spreadArgument");
        T[] tArr = this.f108327c;
        int i10 = this.f108326b;
        this.f108326b = i10 + 1;
        tArr[i10] = spreadArgument;
    }

    protected final int b() {
        return this.f108326b;
    }

    protected abstract int c(@l T t10);

    protected final void e(int i10) {
        this.f108326b = i10;
    }

    protected final int f() {
        int i10 = this.f108325a - 1;
        int iC = 0;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                T t10 = this.f108327c[i11];
                iC += t10 != null ? c(t10) : 1;
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        return iC;
    }

    @l
    protected final T g(@l T values, @l T result) {
        int i10;
        Intrinsics.p(values, "values");
        Intrinsics.p(result, "result");
        int i11 = this.f108325a - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int i13 = 0;
            int i14 = 0;
            i10 = 0;
            while (true) {
                T t10 = this.f108327c[i13];
                if (t10 != null) {
                    if (i14 < i13) {
                        int i15 = i13 - i14;
                        System.arraycopy(values, i14, result, i10, i15);
                        i10 += i15;
                    }
                    int iC = c(t10);
                    System.arraycopy(t10, 0, result, i10, iC);
                    i10 += iC;
                    i14 = i13 + 1;
                }
                if (i13 == i11) {
                    break;
                }
                i13++;
            }
            i12 = i14;
        } else {
            i10 = 0;
        }
        int i16 = this.f108325a;
        if (i12 < i16) {
            System.arraycopy(values, i12, result, i10, i16 - i12);
        }
        return result;
    }
}