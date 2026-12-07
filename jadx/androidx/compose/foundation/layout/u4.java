package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContextualFlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017\"\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/u4;", "", "", "lineIndex", "positionInLine", "Landroidx/compose/ui/unit/i;", "maxMainAxisSize", "maxCrossAxisSize", "<init>", "(IIFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "i", "(IIFF)V", "a", "I", "()I", "e", "(I)V", "b", "d", "h", "c", "F", "()F", "g", "(F)V", "f", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nContextualFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextualFlowLayout.kt\nandroidx/compose/foundation/layout/FlowLineInfo\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,584:1\n118#2:585\n118#2:586\n*S KotlinDebug\n*F\n+ 1 ContextualFlowLayout.kt\nandroidx/compose/foundation/layout/FlowLineInfo\n*L\n567#1:585\n568#1:586\n*E\n"})
public final class u4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10492e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f10496d;

    public u4(int i10, int i11, float f10, float f11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? 0 : f10, (i12 & 8) != 0 ? 0 : f11);
    }

    public final int a() {
        return this.f10493a;
    }

    public final float b() {
        return this.f10496d;
    }

    public final float c() {
        return this.f10495c;
    }

    public final int d() {
        return this.f10494b;
    }

    public final void e(int i10) {
        this.f10493a = i10;
    }

    public final void f(float f10) {
        this.f10496d = f10;
    }

    public final void g(float f10) {
        this.f10495c = f10;
    }

    public final void h(int i10) {
        this.f10494b = i10;
    }

    public final void i(int i10, int i11, float f10, float f11) {
        this.f10493a = i10;
        this.f10494b = i11;
        this.f10495c = f10;
        this.f10496d = f11;
    }

    public /* synthetic */ u4(int i10, int i11, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, f10, f11);
    }

    private u4(int i10, int i11, float f10, float f11) {
        this.f10493a = i10;
        this.f10494b = i11;
        this.f10495c = f10;
        this.f10496d = f11;
    }
}