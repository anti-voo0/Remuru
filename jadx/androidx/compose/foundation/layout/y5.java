package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \b\u0002\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b \u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0011\u0010#R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&\"\u0004\b'\u0010(R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b)\u0010\u001aR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b*\u0010\u001a¨\u0006+"}, d2 = {"Landroidx/compose/foundation/layout/y5;", "", "Landroidx/compose/ui/layout/e1;", "measurable", "", "row", "column", "rowSpan", "columnSpan", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/t2;", "placeable", "offsetX", "offsetY", "<init>", "(Landroidx/compose/ui/layout/e1;IIIILandroidx/compose/ui/e;Landroidx/compose/ui/layout/t2;II)V", "a", "Landroidx/compose/ui/layout/e1;", "d", "()Landroidx/compose/ui/layout/e1;", "b", "I", "h", "()I", "o", "(I)V", "c", "j", "i", "p", "e", "k", "f", "Landroidx/compose/ui/e;", "()Landroidx/compose/ui/e;", "g", "Landroidx/compose/ui/layout/t2;", "()Landroidx/compose/ui/layout/t2;", "n", "(Landroidx/compose/ui/layout/t2;)V", "l", "m", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.e1 f10708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f10713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.t2 f10714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10716i;

    public y5(@qd.l androidx.compose.ui.layout.e1 e1Var, int i10, int i11, int i12, int i13, @qd.l androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.t2 t2Var, int i14, int i15) {
        this.f10708a = e1Var;
        this.f10709b = i10;
        this.f10710c = i11;
        this.f10711d = i12;
        this.f10712e = i13;
        this.f10713f = eVar;
        this.f10714g = t2Var;
        this.f10715h = i14;
        this.f10716i = i15;
    }

    @qd.l
    public final androidx.compose.ui.e a() {
        return this.f10713f;
    }

    public final int b() {
        return this.f10710c;
    }

    public final int c() {
        return this.f10712e;
    }

    @qd.l
    public final androidx.compose.ui.layout.e1 d() {
        return this.f10708a;
    }

    public final int e() {
        return this.f10715h;
    }

    public final int f() {
        return this.f10716i;
    }

    @qd.m
    public final androidx.compose.ui.layout.t2 g() {
        return this.f10714g;
    }

    public final int h() {
        return this.f10709b;
    }

    public final int i() {
        return this.f10711d;
    }

    public final void j(int i10) {
        this.f10710c = i10;
    }

    public final void k(int i10) {
        this.f10712e = i10;
    }

    public final void l(int i10) {
        this.f10715h = i10;
    }

    public final void m(int i10) {
        this.f10716i = i10;
    }

    public final void n(@qd.m androidx.compose.ui.layout.t2 t2Var) {
        this.f10714g = t2Var;
    }

    public final void o(int i10) {
        this.f10709b = i10;
    }

    public final void p(int i10) {
        this.f10711d = i10;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ y5(androidx.compose.ui.layout.e1 r13, int r14, int r15, int r16, int r17, androidx.compose.ui.e r18, androidx.compose.ui.layout.t2 r19, int r20, int r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r12 = this;
            r0 = r22
            r1 = r0 & 64
            if (r1 == 0) goto L9
            r1 = 0
            r9 = r1
            goto Lb
        L9:
            r9 = r19
        Lb:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r1 == 0) goto L12
            r10 = r2
            goto L14
        L12:
            r10 = r20
        L14:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L24
            r11 = r2
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r2 = r12
            goto L30
        L24:
            r11 = r21
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
        L30:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.y5.<init>(androidx.compose.ui.layout.e1, int, int, int, int, androidx.compose.ui.e, androidx.compose.ui.layout.t2, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}