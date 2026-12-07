package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridMeasuredLine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b \u0010\u001a¨\u0006'"}, d2 = {"Landroidx/compose/foundation/lazy/grid/z0;", "", "", "index", "", "Landroidx/compose/foundation/lazy/grid/w0;", "items", "Landroidx/compose/foundation/lazy/grid/l1;", "slots", "", "Landroidx/compose/foundation/lazy/grid/c;", "spans", "", "isVertical", "mainAxisSpacing", "<init>", "(I[Landroidx/compose/foundation/lazy/grid/w0;Landroidx/compose/foundation/lazy/grid/l1;Ljava/util/List;ZI)V", "e", "()Z", "offset", "layoutWidth", "layoutHeight", "f", "(III)[Landroidx/compose/foundation/lazy/grid/w0;", "a", "I", "()I", "b", "[Landroidx/compose/foundation/lazy/grid/w0;", "()[Landroidx/compose/foundation/lazy/grid/w0;", "c", "Landroidx/compose/foundation/lazy/grid/l1;", "d", "Ljava/util/List;", "Z", "g", "mainAxisSize", "h", "mainAxisSizeWithSpacings", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyGridMeasuredLine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredLine.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n13472#2,2:76\n13537#2,2:78\n13539#2:81\n1#3:80\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasuredLine.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine\n*L\n43#1:76,2\n57#1:78,2\n57#1:81\n*E\n"})
public final class z0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f11225i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final w0[] f11227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final l1 f11228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<c> f11229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f11231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f11232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f11233h;

    public z0(int i10, @qd.l w0[] w0VarArr, @qd.l l1 l1Var, @qd.l List<c> list, boolean z10, int i11) {
        this.f11226a = i10;
        this.f11227b = w0VarArr;
        this.f11228c = l1Var;
        this.f11229d = list;
        this.f11230e = z10;
        this.f11231f = i11;
        int iMax = 0;
        for (w0 w0Var : w0VarArr) {
            iMax = Math.max(iMax, w0Var.t());
        }
        this.f11232g = iMax;
        int i12 = iMax + this.f11231f;
        this.f11233h = i12 >= 0 ? i12 : 0;
    }

    public final int a() {
        return this.f11226a;
    }

    @qd.l
    public final w0[] b() {
        return this.f11227b;
    }

    public final int c() {
        return this.f11232g;
    }

    public final int d() {
        return this.f11233h;
    }

    public final boolean e() {
        return this.f11227b.length == 0;
    }

    @qd.l
    public final w0[] f(int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        w0[] w0VarArr = this.f11227b;
        int length = w0VarArr.length;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < length) {
            w0 w0Var = w0VarArr[i17];
            int i20 = i18 + 1;
            int iH = (int) this.f11229d.get(i18).h();
            int i21 = this.f11228c.a()[i19];
            boolean z10 = this.f11230e;
            int i22 = z10 ? this.f11226a : i19;
            if (z10) {
                i13 = i19;
                i16 = i10;
                i14 = i11;
                i15 = i12;
            } else {
                i13 = this.f11226a;
                i14 = i11;
                i15 = i12;
                i16 = i10;
            }
            w0Var.w(i16, i21, i14, i15, i22, i13);
            Unit unit = Unit.f107790a;
            i19 += iH;
            i17++;
            i18 = i20;
        }
        return this.f11227b;
    }
}