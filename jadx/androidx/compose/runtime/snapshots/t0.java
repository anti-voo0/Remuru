package androidx.compose.runtime.snapshots;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotWeakSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\u0011H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R0\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010&0%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006-"}, d2 = {"Landroidx/compose/runtime/snapshots/t0;", "", "T", "<init>", "()V", "value", "", "hash", "b", "(Ljava/lang/Object;I)I", "midIndex", "valueHash", "c", "(ILjava/lang/Object;I)I", "", "a", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "block", "", "h", "(Lkotlin/jvm/functions/Function1;)V", "g", "()Z", "I", "e", "()I", "j", "(I)V", "size", "", "[I", "d", "()[I", "i", "([I)V", "hashes", "", "Landroidx/compose/runtime/internal/g1;", "[Landroidx/compose/runtime/internal/g1;", "f", "()[Landroidx/compose/runtime/internal/g1;", "k", "([Landroidx/compose/runtime/internal/g1;)V", "values", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshotWeakSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotWeakSet.kt\nandroidx/compose/runtime/snapshots/SnapshotWeakSet\n+ 2 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n*L\n1#1,243:1\n27#2,2:244\n27#2,2:246\n27#2,2:248\n*S KotlinDebug\n*F\n+ 1 SnapshotWeakSet.kt\nandroidx/compose/runtime/snapshots/SnapshotWeakSet\n*L\n74#1:244,2\n80#1:246,2\n96#1:248,2\n*E\n"})
public final class t0<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f31317d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f31318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private int[] f31319b = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.internal.g1<T>[] f31320c = new androidx.compose.runtime.internal.g1[16];

    private final int b(T t10, int i10) {
        int i11 = this.f31318a - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            int i14 = this.f31319b[i13];
            if (i14 < i10) {
                i12 = i13 + 1;
            } else {
                if (i14 <= i10) {
                    androidx.compose.runtime.internal.g1<T> g1Var = this.f31320c[i13];
                    return t10 == (g1Var != null ? g1Var.get() : null) ? i13 : c(i13, t10, i10);
                }
                i11 = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001d, code lost:
    
        r4 = r4 + 1;
        r0 = r3.f31318a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0021, code lost:
    
        if (r4 >= r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        if (r3.f31319b[r4] == r6) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
    
        return -(r4 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
    
        r2 = r3.f31320c[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
    
        if (r2 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        r2 = r2.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        if (r2 != r5) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003b, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003c, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
    
        r4 = r3.f31318a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int c(int i10, T t10, int i11) {
        int i12 = i10 - 1;
        while (true) {
            if (-1 >= i12 || this.f31319b[i12] != i11) {
                break;
            }
            androidx.compose.runtime.internal.g1<T> g1Var = this.f31320c[i12];
            if ((g1Var != null ? g1Var.get() : null) == t10) {
                return i12;
            }
            i12--;
        }
    }

    public final boolean a(@qd.l T t10) {
        int iB;
        int i10 = this.f31318a;
        int iIdentityHashCode = System.identityHashCode(t10);
        if (i10 > 0) {
            iB = b(t10, iIdentityHashCode);
            if (iB >= 0) {
                return false;
            }
        } else {
            iB = -1;
        }
        int i11 = -(iB + 1);
        androidx.compose.runtime.internal.g1<T>[] g1VarArr = this.f31320c;
        int length = g1VarArr.length;
        if (i10 == length) {
            int i12 = length * 2;
            androidx.compose.runtime.internal.g1<T>[] g1VarArr2 = new androidx.compose.runtime.internal.g1[i12];
            int[] iArr = new int[i12];
            int i13 = i11 + 1;
            System.arraycopy(g1VarArr, i11, g1VarArr2, i13, i10 - i11);
            System.arraycopy(this.f31320c, 0, g1VarArr2, 0, i11);
            ArraysKt.z0(this.f31319b, iArr, i13, i11, i10);
            ArraysKt.I0(this.f31319b, iArr, 0, 0, i11, 6, null);
            this.f31320c = g1VarArr2;
            this.f31319b = iArr;
        } else {
            int i14 = i11 + 1;
            System.arraycopy(g1VarArr, i11, g1VarArr, i14, i10 - i11);
            int[] iArr2 = this.f31319b;
            ArraysKt.z0(iArr2, iArr2, i14, i11, i10);
        }
        this.f31320c[i11] = new androidx.compose.runtime.internal.g1<>(t10);
        this.f31319b[i11] = iIdentityHashCode;
        this.f31318a++;
        return true;
    }

    @qd.l
    public final int[] d() {
        return this.f31319b;
    }

    public final int e() {
        return this.f31318a;
    }

    @qd.l
    public final androidx.compose.runtime.internal.g1<T>[] f() {
        return this.f31320c;
    }

    @qd.p
    public final boolean g() {
        androidx.compose.runtime.internal.g1<T> g1Var;
        int i10 = this.f31318a;
        androidx.compose.runtime.internal.g1<T>[] g1VarArr = this.f31320c;
        int[] iArr = this.f31319b;
        int length = g1VarArr.length;
        if (i10 > length) {
            return false;
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = 0;
        while (i12 < i10) {
            int i13 = iArr[i12];
            if (i13 < i11 || (g1Var = g1VarArr[i12]) == null) {
                return false;
            }
            T t10 = g1Var.get();
            if (t10 != null && i13 != System.identityHashCode(t10)) {
                return false;
            }
            i12++;
            i11 = i13;
        }
        while (i10 < length) {
            if (iArr[i10] != 0 || g1VarArr[i10] != null) {
                return false;
            }
            i10++;
        }
        return true;
    }

    public final void h(@qd.l Function1<? super T, Boolean> function1) {
        int i10 = this.f31318a;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            androidx.compose.runtime.internal.g1<T> g1Var = this.f31320c[i11];
            T t10 = g1Var != null ? g1Var.get() : null;
            if (t10 != null && !function1.invoke(t10).booleanValue()) {
                if (i12 != i11) {
                    this.f31320c[i12] = g1Var;
                    int[] iArr = this.f31319b;
                    iArr[i12] = iArr[i11];
                }
                i12++;
            }
            i11++;
        }
        for (int i13 = i12; i13 < i10; i13++) {
            this.f31320c[i13] = null;
            this.f31319b[i13] = 0;
        }
        if (i12 != i10) {
            this.f31318a = i12;
        }
    }

    public final void i(@qd.l int[] iArr) {
        this.f31319b = iArr;
    }

    public final void j(int i10) {
        this.f31318a = i10;
    }

    public final void k(@qd.l androidx.compose.runtime.internal.g1<T>[] g1VarArr) {
        this.f31320c = g1VarArr;
    }
}