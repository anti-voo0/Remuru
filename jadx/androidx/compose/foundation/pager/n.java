package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MeasuredPage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0015\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001c\u001a\u00020\b*\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001aH\u0082\b¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00107R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00108R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00109R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010:R\u0014\u0010<\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010:R\u0017\u0010>\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010+\u001a\u0004\b1\u0010-R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010\u001e\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\u00028\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bD\u0010+\u001a\u0004\b.\u0010-R\u0016\u0010F\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010+R\u0018\u0010H\u001a\u00020\u0002*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010G¨\u0006I"}, d2 = {"Landroidx/compose/foundation/pager/n;", "Landroidx/compose/foundation/pager/p;", "", "index", "size", "", "Landroidx/compose/ui/layout/t2;", "placeables", "Landroidx/compose/ui/unit/r;", "visualOffset", "", "key", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/ui/e$b;", "horizontalAlignment", "Landroidx/compose/ui/e$c;", "verticalAlignment", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "reverseLayout", "<init>", "(IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "f", "(I)J", "Lkotlin/Function1;", "mainAxisMap", "c", "(JLkotlin/jvm/functions/Function1;)J", "offset", "layoutWidth", "layoutHeight", "", "i", "(III)V", "Landroidx/compose/ui/layout/t2$a;", "scope", "h", "(Landroidx/compose/ui/layout/t2$a;)V", "delta", "a", "(I)V", "I", "getIndex", "()I", "b", "g", "Ljava/util/List;", "d", "J", "e", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "Landroidx/compose/ui/e$b;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/ui/unit/x;", "Z", "j", "isVertical", "k", "crossAxisSize", "", "l", "[I", "placeableOffsets", "value", "m", "n", "mainAxisLayoutSize", "(Landroidx/compose/ui/layout/t2;)I", "mainAxisSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMeasuredPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasuredPage.kt\nandroidx/compose/foundation/pager/MeasuredPage\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,129:1\n125#1:153\n35#2,5:130\n71#2,3:135\n75#2:148\n109#3,5:138\n109#3,5:143\n97#3,4:149\n32#4:154\n32#4:156\n32#4:158\n80#5:155\n80#5:157\n80#5:159\n*S KotlinDebug\n*F\n+ 1 MeasuredPage.kt\nandroidx/compose/foundation/pager/MeasuredPage\n*L\n94#1:153\n52#1:130,5\n68#1:135,3\n68#1:148\n72#1:138,5\n79#1:143,5\n88#1:149,4\n94#1:154\n119#1:156\n125#1:158\n94#1:155\n119#1:157\n125#1:159\n*E\n"})
public final class n implements p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f12478o = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<t2> f12481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f12482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Object f12483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final e.b f12484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final e.c f12485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.x f12486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f12487i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f12488j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f12489k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final int[] f12490l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12491m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f12492n;

    public /* synthetic */ n(int i10, int i11, List list, long j10, Object obj, u3 u3Var, e.b bVar, e.c cVar, androidx.compose.ui.unit.x xVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, list, j10, obj, u3Var, bVar, cVar, xVar, z10);
    }

    private final long c(long j10, Function1<? super Integer, Integer> function1) {
        return (((long) (this.f12488j ? (int) (j10 >> 32) : function1.invoke(Integer.valueOf((int) (j10 >> 32))).intValue())) << 32) | (((long) (this.f12488j ? function1.invoke(Integer.valueOf((int) (j10 & 4294967295L))).intValue() : (int) (j10 & 4294967295L))) & 4294967295L);
    }

    private final int e(t2 t2Var) {
        return this.f12488j ? t2Var.t1() : t2Var.w1();
    }

    private final long f(int i10) {
        int[] iArr = this.f12490l;
        int i11 = i10 * 2;
        return (((long) iArr[i11]) << 32) | (((long) iArr[i11 + 1]) & 4294967295L);
    }

    public final void a(int i10) {
        this.f12491m += i10;
        int length = this.f12490l.length;
        for (int i11 = 0; i11 < length; i11++) {
            boolean z10 = this.f12488j;
            if ((z10 && i11 % 2 == 1) || (!z10 && i11 % 2 == 0)) {
                int[] iArr = this.f12490l;
                iArr[i11] = iArr[i11] + i10;
            }
        }
    }

    @Override // androidx.compose.foundation.pager.p
    public int b() {
        return this.f12491m;
    }

    public final int d() {
        return this.f12489k;
    }

    public final int g() {
        return this.f12480b;
    }

    @Override // androidx.compose.foundation.pager.p
    public int getIndex() {
        return this.f12479a;
    }

    @Override // androidx.compose.foundation.pager.p
    @qd.l
    public Object getKey() {
        return this.f12483e;
    }

    public final void h(@qd.l t2.a aVar) {
        t2.a aVar2;
        int i10 = 0;
        if (!(this.f12492n != Integer.MIN_VALUE)) {
            androidx.compose.foundation.internal.g.g("position() should be called first");
        }
        int size = this.f12481c.size();
        while (i10 < size) {
            t2 t2Var = this.f12481c.get(i10);
            long jF = f(i10);
            if (this.f12487i) {
                jF = (((long) (this.f12488j ? (this.f12492n - ((int) (jF & 4294967295L))) - e(t2Var) : (int) (jF & 4294967295L))) & 4294967295L) | (((long) (this.f12488j ? (int) (jF >> 32) : (this.f12492n - ((int) (jF >> 32))) - e(t2Var))) << 32);
            }
            long jS = androidx.compose.ui.unit.r.s(jF, this.f12482d);
            if (this.f12488j) {
                aVar2 = aVar;
                t2.a.M0(aVar2, t2Var, jS, 0.0f, null, 6, null);
            } else {
                aVar2 = aVar;
                t2.a.y0(aVar2, t2Var, jS, 0.0f, null, 6, null);
            }
            i10++;
            aVar = aVar2;
        }
    }

    public final void i(int i10, int i11, int i12) {
        int iW1;
        this.f12491m = i10;
        this.f12492n = this.f12488j ? i12 : i11;
        List<t2> list = this.f12481c;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            t2 t2Var = list.get(i13);
            int i14 = i13 * 2;
            if (this.f12488j) {
                int[] iArr = this.f12490l;
                e.b bVar = this.f12484f;
                if (bVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null horizontalAlignment");
                }
                iArr[i14] = bVar.a(t2Var.w1(), i11, this.f12486h);
                this.f12490l[i14 + 1] = i10;
                iW1 = t2Var.t1();
            } else {
                int[] iArr2 = this.f12490l;
                iArr2[i14] = i10;
                int i15 = i14 + 1;
                e.c cVar = this.f12485g;
                if (cVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null verticalAlignment");
                }
                iArr2[i15] = cVar.a(t2Var.t1(), i12);
                iW1 = t2Var.w1();
            }
            i10 = iW1 + i10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private n(int i10, int i11, List<? extends t2> list, long j10, Object obj, u3 u3Var, e.b bVar, e.c cVar, androidx.compose.ui.unit.x xVar, boolean z10) {
        this.f12479a = i10;
        this.f12480b = i11;
        this.f12481c = list;
        this.f12482d = j10;
        this.f12483e = obj;
        this.f12484f = bVar;
        this.f12485g = cVar;
        this.f12486h = xVar;
        this.f12487i = z10;
        this.f12488j = u3Var == u3.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            t2 t2Var = (t2) list.get(i12);
            iMax = Math.max(iMax, !this.f12488j ? t2Var.t1() : t2Var.w1());
        }
        this.f12489k = iMax;
        this.f12490l = new int[this.f12481c.size() * 2];
        this.f12492n = Integer.MIN_VALUE;
    }
}