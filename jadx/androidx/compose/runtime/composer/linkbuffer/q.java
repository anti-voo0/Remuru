package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.internal.y0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTableAddresSpace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R*\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/q;", "", "", "source", "destination", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;)V", "", "b", "()V", "", "destinationOffset", "startIndex", "endIndex", "e", "(III)V", "a", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "d", "c", "f", "([Ljava/lang/Object;)V", "I", "pendingMoveOffset", "pendingMoveStart", "pendingMoveEnd", "highest", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTableAddresSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotMoveManager\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n1#1,1132:1\n1118#2,6:1133\n1000#2,2:1139\n*S KotlinDebug\n*F\n+ 1 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotMoveManager\n*L\n902#1:1133,6\n920#1:1139,2\n*E\n"})
public final class q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f30105g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object[] f30106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private Object[] f30107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30108c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30109d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30110e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30111f = -1;

    public q(@qd.l Object[] objArr, @qd.l Object[] objArr2) {
        this.f30106a = objArr;
        this.f30107b = objArr2;
    }

    private final void b() {
        int i10 = this.f30108c;
        if (i10 >= 0) {
            Object[] objArr = this.f30106a;
            ArraysKt.B0(objArr, this.f30107b, i10, this.f30109d, this.f30110e);
            if (objArr == this.f30107b) {
                ArraysKt.M1(objArr, s.f30174q, this.f30109d, this.f30110e);
            }
            int i11 = (this.f30110e - this.f30109d) + this.f30108c;
            this.f30108c = -1;
            this.f30110e = -1;
            if (i11 > this.f30111f) {
                this.f30111f = i11;
            }
        }
    }

    @qd.l
    public final Object[] a() {
        b();
        int i10 = this.f30111f;
        if (i10 >= 0) {
            Object[] objArr = this.f30107b;
            if (i10 < objArr.length) {
                int length = objArr.length;
                if (length == i10 + 1) {
                    objArr[i10] = s.f30174q;
                } else {
                    ArraysKt.M1(objArr, s.f30174q, i10, length);
                }
            }
        }
        return this.f30107b;
    }

    @qd.l
    public final Object[] c() {
        return this.f30107b;
    }

    @qd.l
    public final Object[] d() {
        return this.f30106a;
    }

    public final void e(int i10, int i11, int i12) {
        Object[] objArr = this.f30106a;
        Object[] objArr2 = this.f30107b;
        if (objArr == objArr2) {
            if (i11 == i10) {
                return;
            }
            int i13 = (i12 - i11) + i10 + i10;
            if (i13 >= objArr2.length) {
                Object[] objArr3 = this.f30106a;
                Object[] objArrCopyOf = Arrays.copyOf(objArr3, objArr3.length);
                Intrinsics.o(objArrCopyOf, "copyOf(...)");
                this.f30107b = objArrCopyOf;
                break;
            }
            for (int i14 = i10; i14 < i13; i14++) {
                if (objArr2[i14] != s.f30174q) {
                    Object[] objArr32 = this.f30106a;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr32, objArr32.length);
                    Intrinsics.o(objArrCopyOf2, "copyOf(...)");
                    this.f30107b = objArrCopyOf2;
                    break;
                }
            }
        }
        if (this.f30110e == i11) {
            this.f30110e = i12;
            return;
        }
        b();
        this.f30108c = i10;
        this.f30109d = i11;
        this.f30110e = i12;
    }

    public final void f(@qd.l Object[] objArr) {
        this.f30107b = objArr;
    }
}