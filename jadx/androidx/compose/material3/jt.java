package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B+\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\fB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/material3/jt;", "Landroidx/compose/foundation/e4;", "", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/ui/graphics/o2;", "colorProducer", "Landroidx/compose/ui/graphics/h2;", "color", "<init>", "(ZFLandroidx/compose/ui/graphics/o2;J)V", "(ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(ZFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/ui/node/j;", "a", "(Landroidx/compose/foundation/interaction/h;)Landroidx/compose/ui/node/j;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Z", "b", "F", "c", "Landroidx/compose/ui/graphics/o2;", "d", "J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class jt implements androidx.compose.foundation.e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f23913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.graphics.o2 f23914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f23915d;

    /* JADX INFO: compiled from: Ripple.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements androidx.compose.ui.graphics.o2 {
        a() {
        }

        @Override // androidx.compose.ui.graphics.o2
        public final long a() {
            return jt.this.f23915d;
        }
    }

    public /* synthetic */ jt(boolean z10, float f10, androidx.compose.ui.graphics.o2 o2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, o2Var);
    }

    @Override // androidx.compose.foundation.e4
    @qd.l
    public androidx.compose.ui.node.j a(@qd.l androidx.compose.foundation.interaction.h hVar) {
        androidx.compose.ui.graphics.o2 aVar = this.f23914c;
        if (aVar == null) {
            aVar = new a();
        }
        return new gd(hVar, this.f23912a, this.f23913b, aVar, null);
    }

    @Override // androidx.compose.foundation.e4
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jt)) {
            return false;
        }
        jt jtVar = (jt) obj;
        if (this.f23912a == jtVar.f23912a && androidx.compose.ui.unit.i.l(this.f23913b, jtVar.f23913b) && Intrinsics.g(this.f23914c, jtVar.f23914c)) {
            return androidx.compose.ui.graphics.h2.y(this.f23915d, jtVar.f23915d);
        }
        return false;
    }

    @Override // androidx.compose.foundation.e4
    public int hashCode() {
        int iA = androidx.compose.animation.v0.a(this.f23913b, Boolean.hashCode(this.f23912a) * 31, 31);
        androidx.compose.ui.graphics.o2 o2Var = this.f23914c;
        return androidx.compose.ui.graphics.h2.K(this.f23915d) + ((iA + (o2Var != null ? o2Var.hashCode() : 0)) * 31);
    }

    private jt(boolean z10, float f10, androidx.compose.ui.graphics.o2 o2Var, long j10) {
        this.f23912a = z10;
        this.f23913b = f10;
        this.f23914c = o2Var;
        this.f23915d = j10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private jt(boolean z10, float f10, androidx.compose.ui.graphics.o2 o2Var) {
        this(z10, f10, o2Var, androidx.compose.ui.graphics.h2.f32507o);
        androidx.compose.ui.graphics.h2.f32494b.getClass();
    }

    private jt(boolean z10, float f10, long j10) {
        this(z10, f10, (androidx.compose.ui.graphics.o2) null, j10);
    }

    public jt(boolean z10, float f10, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, (androidx.compose.ui.graphics.o2) null, j10);
    }
}