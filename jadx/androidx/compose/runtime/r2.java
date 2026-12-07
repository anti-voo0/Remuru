package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GapComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010!J\u0015\u0010#\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b#\u0010!R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\"\u0010.\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010(\u001a\u0004\b$\u0010*\"\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00102R'\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b+\u00107R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0003098F¢\u0006\u0006\u001a\u0004\b5\u0010'¨\u0006;"}, d2 = {"Landroidx/compose/runtime/r2;", "", "", "Landroidx/compose/runtime/composer/gapbuffer/i;", "keyInfos", "", "startIndex", "<init>", "(Ljava/util/List;I)V", "key", "dataKey", "d", "(ILjava/lang/Object;)Landroidx/compose/runtime/composer/gapbuffer/i;", "keyInfo", "", "h", "(Landroidx/compose/runtime/composer/gapbuffer/i;)Z", "from", "to", "", "k", "(II)V", "count", "j", "(III)V", "insertIndex", "i", "(Landroidx/compose/runtime/composer/gapbuffer/i;I)V", "group", "newCount", "n", "(II)Z", "m", "(Landroidx/compose/runtime/composer/gapbuffer/i;)I", "g", "o", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "I", "e", "()I", "c", "l", "(I)V", "groupIndex", "usedKeys", "Landroidx/collection/a2;", "Le0/b;", "Landroidx/collection/a2;", "groupInfos", "Landroidx/compose/runtime/collection/c;", "f", "Lkotlin/Lazy;", "()Landroidx/collection/r2;", "keyMap", "", "used", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGapComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapComposer.kt\nandroidx/compose/runtime/GapPending\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,3423:1\n34#2,4:3424\n397#3,3:3428\n354#3,6:3431\n364#3,3:3438\n367#3,9:3442\n400#3:3451\n397#3,3:3452\n354#3,6:3455\n364#3,3:3462\n367#3,9:3466\n400#3:3475\n397#3,3:3476\n354#3,6:3479\n364#3,3:3486\n367#3,9:3490\n400#3:3499\n397#3,3:3500\n354#3,6:3503\n364#3,3:3510\n367#3,9:3514\n400#3:3523\n397#3,3:3524\n354#3,6:3527\n364#3,3:3534\n367#3,9:3538\n400#3:3547\n1399#4:3437\n1270#4:3441\n1399#4:3461\n1270#4:3465\n1399#4:3485\n1270#4:3489\n1399#4:3509\n1270#4:3513\n1399#4:3533\n1270#4:3537\n*S KotlinDebug\n*F\n+ 1 GapComposer.kt\nandroidx/compose/runtime/GapPending\n*L\n78#1:3424,4\n122#1:3428,3\n122#1:3431,6\n122#1:3438,3\n122#1:3442,9\n122#1:3451\n128#1:3452,3\n128#1:3455,6\n128#1:3462,3\n128#1:3466,9\n128#1:3475\n138#1:3476,3\n138#1:3479,6\n138#1:3486,3\n138#1:3490,9\n138#1:3499\n144#1:3500,3\n144#1:3503,6\n144#1:3510,3\n144#1:3514,9\n144#1:3523\n164#1:3524,3\n164#1:3527,6\n164#1:3534,3\n164#1:3538,9\n164#1:3547\n122#1:3437\n122#1:3441\n128#1:3461\n128#1:3465\n138#1:3485\n138#1:3489\n144#1:3509\n144#1:3513\n164#1:3533\n164#1:3537\n*E\n"})
final class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<androidx.compose.runtime.composer.gapbuffer.i> f31032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<androidx.compose.runtime.composer.gapbuffer.i> f31035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<e0.b> f31036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Lazy f31037f;

    /* JADX INFO: compiled from: GapComposer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Function0<androidx.compose.runtime.collection.c<Object, androidx.compose.runtime.composer.gapbuffer.i>> {
        a() {
        }

        public final androidx.collection.r2<Object, Object> d() {
            androidx.collection.r2<Object, Object> r2Var = new androidx.collection.r2<>(r2.this.b().size());
            r2 r2Var2 = r2.this;
            int size = r2Var2.b().size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.runtime.composer.gapbuffer.i iVar = r2Var2.b().get(i10);
                androidx.compose.runtime.collection.c.a(r2Var, p2.D(iVar), iVar);
            }
            return r2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.runtime.collection.c<Object, androidx.compose.runtime.composer.gapbuffer.i> invoke() {
            return androidx.compose.runtime.collection.c.b(d());
        }
    }

    public r2(@qd.l List<androidx.compose.runtime.composer.gapbuffer.i> list, int i10) {
        this.f31032a = list;
        this.f31033b = i10;
        if (!(i10 >= 0)) {
            z5.d("Invalid start index");
        }
        this.f31035d = new ArrayList();
        androidx.collection.a2<e0.b> a2Var = new androidx.collection.a2<>(0, 1, null);
        int size = list.size();
        int iD = 0;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.runtime.composer.gapbuffer.i iVar = this.f31032a.get(i11);
            a2Var.j0(iVar.c(), new e0.b(i11, iD, iVar.d()));
            iD += iVar.d();
        }
        this.f31036e = a2Var;
        this.f31037f = LazyKt.c(new a());
    }

    public final int a() {
        return this.f31034c;
    }

    @qd.l
    public final List<androidx.compose.runtime.composer.gapbuffer.i> b() {
        return this.f31032a;
    }

    @qd.l
    public final androidx.collection.r2<Object, Object> c() {
        return ((androidx.compose.runtime.collection.c) this.f31037f.getValue()).s();
    }

    @qd.m
    public final androidx.compose.runtime.composer.gapbuffer.i d(int i10, @qd.m Object obj) {
        return (androidx.compose.runtime.composer.gapbuffer.i) androidx.compose.runtime.collection.c.o(c(), obj != null ? new h3(Integer.valueOf(i10), obj) : Integer.valueOf(i10));
    }

    public final int e() {
        return this.f31033b;
    }

    @qd.l
    public final List<androidx.compose.runtime.composer.gapbuffer.i> f() {
        return this.f31035d;
    }

    public final int g(@qd.l androidx.compose.runtime.composer.gapbuffer.i iVar) {
        e0.b bVar = (e0.b) this.f31036e.n(iVar.c());
        if (bVar != null) {
            return bVar.b();
        }
        return -1;
    }

    public final boolean h(@qd.l androidx.compose.runtime.composer.gapbuffer.i iVar) {
        return this.f31035d.add(iVar);
    }

    public final void i(@qd.l androidx.compose.runtime.composer.gapbuffer.i iVar, int i10) {
        this.f31036e.j0(iVar.c(), new e0.b(-1, i10, 0));
    }

    public final void j(int i10, int i11, int i12) {
        char c10;
        long j10;
        char c11;
        long j11;
        char c12 = 7;
        long j12 = -9187201950435737472L;
        if (i10 > i11) {
            androidx.collection.a2<e0.b> a2Var = this.f31036e;
            Object[] objArr = a2Var.f6157c;
            long[] jArr = a2Var.f6155a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i13 = 0;
            while (true) {
                long j13 = jArr[i13];
                if ((((~j13) << c12) & j13 & j12) != j12) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j13 & 255) < 128) {
                            c11 = c12;
                            e0.b bVar = (e0.b) objArr[(i13 << 3) + i15];
                            j11 = j12;
                            int iB = bVar.b();
                            if (i10 <= iB && iB < i10 + i12) {
                                bVar.e((iB - i10) + i11);
                            } else if (i11 <= iB && iB < i10) {
                                bVar.e(iB + i12);
                            }
                        } else {
                            c11 = c12;
                            j11 = j12;
                        }
                        j13 >>= 8;
                        i15++;
                        c12 = c11;
                        j12 = j11;
                    }
                    c10 = c12;
                    j10 = j12;
                    if (i14 != 8) {
                        return;
                    }
                } else {
                    c10 = c12;
                    j10 = j12;
                }
                if (i13 == length) {
                    return;
                }
                i13++;
                c12 = c10;
                j12 = j10;
            }
        } else {
            if (i11 <= i10) {
                return;
            }
            androidx.collection.a2<e0.b> a2Var2 = this.f31036e;
            Object[] objArr2 = a2Var2.f6157c;
            long[] jArr2 = a2Var2.f6155a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i16 = 0;
            while (true) {
                long j14 = jArr2[i16];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8 - ((~(i16 - length2)) >>> 31);
                    for (int i18 = 0; i18 < i17; i18++) {
                        if ((j14 & 255) < 128) {
                            e0.b bVar2 = (e0.b) objArr2[(i16 << 3) + i18];
                            int iB2 = bVar2.b();
                            if (i10 <= iB2 && iB2 < i10 + i12) {
                                bVar2.e((iB2 - i10) + i11);
                            } else if (i10 + 1 <= iB2 && iB2 < i11) {
                                bVar2.e(iB2 - i12);
                            }
                        }
                        j14 >>= 8;
                    }
                    if (i17 != 8) {
                        return;
                    }
                }
                if (i16 == length2) {
                    return;
                } else {
                    i16++;
                }
            }
        }
    }

    public final void k(int i10, int i11) {
        char c10;
        long j10;
        char c11;
        long j11;
        char c12 = 7;
        long j12 = -9187201950435737472L;
        if (i10 > i11) {
            androidx.collection.a2<e0.b> a2Var = this.f31036e;
            Object[] objArr = a2Var.f6157c;
            long[] jArr = a2Var.f6155a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                long j13 = jArr[i12];
                if ((((~j13) << c12) & j13 & j12) != j12) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j13 & 255) < 128) {
                            c11 = c12;
                            e0.b bVar = (e0.b) objArr[(i12 << 3) + i14];
                            j11 = j12;
                            int iC = bVar.c();
                            if (iC == i10) {
                                bVar.f(i11);
                            } else if (i11 <= iC && iC < i10) {
                                bVar.f(iC + 1);
                            }
                        } else {
                            c11 = c12;
                            j11 = j12;
                        }
                        j13 >>= 8;
                        i14++;
                        c12 = c11;
                        j12 = j11;
                    }
                    c10 = c12;
                    j10 = j12;
                    if (i13 != 8) {
                        return;
                    }
                } else {
                    c10 = c12;
                    j10 = j12;
                }
                if (i12 == length) {
                    return;
                }
                i12++;
                c12 = c10;
                j12 = j10;
            }
        } else {
            if (i11 <= i10) {
                return;
            }
            androidx.collection.a2<e0.b> a2Var2 = this.f31036e;
            Object[] objArr2 = a2Var2.f6157c;
            long[] jArr2 = a2Var2.f6155a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i15 = 0;
            while (true) {
                long j14 = jArr2[i15];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                    for (int i17 = 0; i17 < i16; i17++) {
                        if ((j14 & 255) < 128) {
                            e0.b bVar2 = (e0.b) objArr2[(i15 << 3) + i17];
                            int iC2 = bVar2.c();
                            if (iC2 == i10) {
                                bVar2.f(i11);
                            } else if (i10 + 1 <= iC2 && iC2 < i11) {
                                bVar2.f(iC2 - 1);
                            }
                        }
                        j14 >>= 8;
                    }
                    if (i16 != 8) {
                        return;
                    }
                }
                if (i15 == length2) {
                    return;
                } else {
                    i15++;
                }
            }
        }
    }

    public final void l(int i10) {
        this.f31034c = i10;
    }

    public final int m(@qd.l androidx.compose.runtime.composer.gapbuffer.i iVar) {
        e0.b bVar = (e0.b) this.f31036e.n(iVar.c());
        if (bVar != null) {
            return bVar.c();
        }
        return -1;
    }

    public final boolean n(int i10, int i11) {
        int iB;
        e0.b bVar = (e0.b) this.f31036e.n(i10);
        if (bVar == null) {
            return false;
        }
        int iB2 = bVar.b();
        int iA = i11 - bVar.a();
        bVar.d(i11);
        if (iA == 0) {
            return true;
        }
        androidx.collection.a2<e0.b> a2Var = this.f31036e;
        Object[] objArr = a2Var.f6157c;
        long[] jArr = a2Var.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i12 = 0;
        while (true) {
            long j10 = jArr[i12];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i12 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j10) < 128) {
                        e0.b bVar2 = (e0.b) objArr[(i12 << 3) + i14];
                        if (bVar2.b() >= iB2 && !bVar2.equals(bVar) && (iB = bVar2.b() + iA) >= 0) {
                            bVar2.e(iB);
                        }
                    }
                    j10 >>= 8;
                }
                if (i13 != 8) {
                    return true;
                }
            }
            if (i12 == length) {
                return true;
            }
            i12++;
        }
    }

    public final int o(@qd.l androidx.compose.runtime.composer.gapbuffer.i iVar) {
        e0.b bVar = (e0.b) this.f31036e.n(iVar.c());
        return bVar != null ? bVar.a() : iVar.d();
    }
}