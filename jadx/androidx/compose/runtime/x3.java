package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LinkComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020\u000e2\n\u0010$\u001a\u00060\u0005j\u0002`#2\u0006\u0010%\u001a\u00020\u0005¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b*\u0010)J\u0015\u0010+\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b+\u0010)R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b1\u00102R\"\u00105\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00100\u001a\u0004\b,\u00102\"\u0004\b4\u0010\u0018R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00107R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R'\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010@\u001a\u0004\b3\u0010AR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030C8F¢\u0006\u0006\u001a\u0004\b<\u0010/¨\u0006E"}, d2 = {"Landroidx/compose/runtime/x3;", "", "", "Landroidx/compose/runtime/composer/linkbuffer/j;", "keyInfos", "", "startIndex", "<init>", "(Ljava/util/List;I)V", "key", "dataKey", "d", "(ILjava/lang/Object;)Landroidx/compose/runtime/composer/linkbuffer/j;", "keyInfo", "", "j", "(Landroidx/compose/runtime/composer/linkbuffer/j;)Z", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "g", "()J", "index", "", "h", "(I)V", "from", "to", "m", "(II)V", "count", "l", "(III)V", "insertIndex", "k", "(Landroidx/compose/runtime/composer/linkbuffer/j;I)V", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "group", "newCount", "p", "(II)Z", "o", "(Landroidx/compose/runtime/composer/linkbuffer/j;)I", "i", "q", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "I", "e", "()I", "c", "n", "groupIndex", "Landroidx/compose/runtime/composer/gapbuffer/c;", "Landroidx/compose/runtime/composer/gapbuffer/c;", "placedGroups", "usedKeys", "Landroidx/collection/a2;", "Le0/b;", "f", "Landroidx/collection/a2;", "groupInfos", "Landroidx/compose/runtime/collection/c;", "Lkotlin/Lazy;", "()Landroidx/collection/r2;", "keyMap", "", "used", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkComposer.kt\nandroidx/compose/runtime/LinkPending\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 KeyInfo.kt\nandroidx/compose/runtime/composer/linkbuffer/KeyInfo\n+ 4 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,3250:1\n34#2,4:3251\n40#3:3255\n40#3:3352\n40#3:3377\n40#3:3378\n40#3:3379\n397#4,3:3256\n354#4,6:3259\n364#4,3:3266\n367#4,9:3270\n400#4:3279\n397#4,3:3280\n354#4,6:3283\n364#4,3:3290\n367#4,9:3294\n400#4:3303\n397#4,3:3304\n354#4,6:3307\n364#4,3:3314\n367#4,9:3318\n400#4:3327\n397#4,3:3328\n354#4,6:3331\n364#4,3:3338\n367#4,9:3342\n400#4:3351\n397#4,3:3353\n354#4,6:3356\n364#4,3:3363\n367#4,9:3367\n400#4:3376\n1399#5:3265\n1270#5:3269\n1399#5:3289\n1270#5:3293\n1399#5:3313\n1270#5:3317\n1399#5:3337\n1270#5:3341\n1399#5:3362\n1270#5:3366\n*S KotlinDebug\n*F\n+ 1 LinkComposer.kt\nandroidx/compose/runtime/LinkPending\n*L\n151#1:3251,4\n160#1:3255\n244#1:3352\n267#1:3377\n270#1:3378\n274#1:3379\n212#1:3256,3\n212#1:3259,6\n212#1:3266,3\n212#1:3270,9\n212#1:3279\n218#1:3280,3\n218#1:3283,6\n218#1:3290,3\n218#1:3294,9\n218#1:3303\n228#1:3304,3\n228#1:3307,6\n228#1:3314,3\n228#1:3318,9\n228#1:3327\n234#1:3328,3\n234#1:3331,6\n234#1:3338,3\n234#1:3342,9\n234#1:3351\n254#1:3353,3\n254#1:3356,6\n254#1:3363,3\n254#1:3367,9\n254#1:3376\n212#1:3265\n212#1:3269\n218#1:3289\n218#1:3293\n228#1:3313\n228#1:3317\n234#1:3337\n234#1:3341\n254#1:3362\n254#1:3366\n*E\n"})
final class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<androidx.compose.runtime.composer.linkbuffer.j> f31618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.composer.gapbuffer.c f31621d = new androidx.compose.runtime.composer.gapbuffer.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<androidx.compose.runtime.composer.linkbuffer.j> f31622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<e0.b> f31623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Lazy f31624g;

    /* JADX INFO: compiled from: LinkComposer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Function0<androidx.compose.runtime.collection.c<Object, androidx.compose.runtime.composer.linkbuffer.j>> {
        a() {
        }

        public final androidx.collection.r2<Object, Object> d() {
            androidx.collection.r2<Object, Object> r2Var = new androidx.collection.r2<>(x3.this.b().size());
            x3 x3Var = x3.this;
            int size = x3Var.b().size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.runtime.composer.linkbuffer.j jVar = x3Var.b().get(i10);
                androidx.compose.runtime.collection.c.a(r2Var, jVar.d(), jVar);
            }
            return r2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.runtime.collection.c<Object, androidx.compose.runtime.composer.linkbuffer.j> invoke() {
            return androidx.compose.runtime.collection.c.b(d());
        }
    }

    public x3(@qd.l List<androidx.compose.runtime.composer.linkbuffer.j> list, int i10) {
        this.f31618a = list;
        this.f31619b = i10;
        if (!(i10 >= 0)) {
            z5.d("Invalid start index");
        }
        this.f31622e = new ArrayList();
        androidx.collection.a2<e0.b> a2Var = new androidx.collection.a2<>(0, 1, null);
        int size = list.size();
        int iF = 0;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.runtime.composer.linkbuffer.j jVar = this.f31618a.get(i11);
            a2Var.j0((int) jVar.b(), new e0.b(i11, iF, jVar.f()));
            iF += jVar.f();
        }
        this.f31623f = a2Var;
        this.f31624g = LazyKt.c(new a());
    }

    public final int a() {
        return this.f31620c;
    }

    @qd.l
    public final List<androidx.compose.runtime.composer.linkbuffer.j> b() {
        return this.f31618a;
    }

    @qd.l
    public final androidx.collection.r2<Object, Object> c() {
        return ((androidx.compose.runtime.collection.c) this.f31624g.getValue()).s();
    }

    @qd.m
    public final androidx.compose.runtime.composer.linkbuffer.j d(int i10, @qd.m Object obj) {
        return (androidx.compose.runtime.composer.linkbuffer.j) androidx.compose.runtime.collection.c.o(c(), obj != null ? new h3(Integer.valueOf(i10), obj) : Integer.valueOf(i10));
    }

    public final int e() {
        return this.f31619b;
    }

    @qd.l
    public final List<androidx.compose.runtime.composer.linkbuffer.j> f() {
        return this.f31622e;
    }

    public final long g() {
        return this.f31618a.get(this.f31621d.d(0)).b();
    }

    public final void h(int i10) {
        this.f31621d.f(i10, true);
    }

    public final int i(@qd.l androidx.compose.runtime.composer.linkbuffer.j jVar) {
        e0.b bVar = (e0.b) this.f31623f.n((int) jVar.b());
        if (bVar != null) {
            return bVar.b();
        }
        return -1;
    }

    public final boolean j(@qd.l androidx.compose.runtime.composer.linkbuffer.j jVar) {
        return this.f31622e.add(jVar);
    }

    public final void k(@qd.l androidx.compose.runtime.composer.linkbuffer.j jVar, int i10) {
        this.f31623f.j0((int) jVar.b(), new e0.b(-1, i10, 0));
    }

    public final void l(int i10, int i11, int i12) {
        char c10;
        long j10;
        char c11;
        long j11;
        char c12 = 7;
        long j12 = -9187201950435737472L;
        if (i10 > i11) {
            androidx.collection.a2<e0.b> a2Var = this.f31623f;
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
            androidx.collection.a2<e0.b> a2Var2 = this.f31623f;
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

    public final void m(int i10, int i11) {
        char c10;
        long j10;
        char c11;
        long j11;
        char c12 = 7;
        long j12 = -9187201950435737472L;
        if (i10 > i11) {
            androidx.collection.a2<e0.b> a2Var = this.f31623f;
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
            androidx.collection.a2<e0.b> a2Var2 = this.f31623f;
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

    public final void n(int i10) {
        this.f31620c = i10;
    }

    public final int o(@qd.l androidx.compose.runtime.composer.linkbuffer.j jVar) {
        e0.b bVar = (e0.b) this.f31623f.n((int) jVar.b());
        if (bVar != null) {
            return bVar.c();
        }
        return -1;
    }

    public final boolean p(int i10, int i11) {
        int iB;
        e0.b bVar = (e0.b) this.f31623f.n(i10);
        if (bVar == null) {
            return false;
        }
        int iB2 = bVar.b();
        int iA = i11 - bVar.a();
        bVar.d(i11);
        if (iA == 0) {
            return true;
        }
        androidx.collection.a2<e0.b> a2Var = this.f31623f;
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

    public final int q(@qd.l androidx.compose.runtime.composer.linkbuffer.j jVar) {
        e0.b bVar = (e0.b) this.f31623f.n((int) jVar.b());
        return bVar != null ? bVar.a() : jVar.f();
    }
}