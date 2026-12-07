package androidx.compose.animation;

import androidx.camera.core.impl.r3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001BL\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012#\b\u0002\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JY\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010\u0011R2\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010\u0013R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b(\u0010\u0015R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b*\u0010\u0017¨\u0006+"}, d2 = {"Landroidx/compose/animation/b0;", "", "Landroidx/compose/ui/e;", "alignment", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "fullSize", "size", "Landroidx/compose/animation/core/z0;", "animationSpec", "", "clip", "<init>", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/z0;Z)V", "a", "()Landroidx/compose/ui/e;", "b", "()Lkotlin/jvm/functions/Function1;", "c", "()Landroidx/compose/animation/core/z0;", "d", "()Z", "e", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/z0;Z)Landroidx/compose/animation/b0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/e;", "g", "Lkotlin/jvm/functions/Function1;", "j", "Landroidx/compose/animation/core/z0;", "h", "Z", "i", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6315e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f6316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> f6317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> f6318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f6319d;

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/unit/v;", "it", "d", "(J)J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/ChangeSize$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1464:1\n30#2:1465\n80#3:1466\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/ChangeSize$1\n*L\n868#1:1465\n868#1:1466\n*E\n"})
    static final class a extends Lambda implements Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f6320b = new a(1);

        a() {
            super(1);
        }

        public final long d(long j10) {
            long j11 = 0;
            return (j11 & 4294967295L) | (j11 << 32);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.v invoke(androidx.compose.ui.unit.v vVar) {
            return androidx.compose.ui.unit.v.b(d(vVar.q()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b0(@qd.l androidx.compose.ui.e eVar, @qd.l Function1<? super androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> function1, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, boolean z10) {
        this.f6316a = eVar;
        this.f6317b = function1;
        this.f6318c = z0Var;
        this.f6319d = z10;
    }

    public static b0 f(b0 b0Var, androidx.compose.ui.e eVar, Function1 function1, androidx.compose.animation.core.z0 z0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = b0Var.f6316a;
        }
        if ((i10 & 2) != 0) {
            function1 = b0Var.f6317b;
        }
        if ((i10 & 4) != 0) {
            z0Var = b0Var.f6318c;
        }
        if ((i10 & 8) != 0) {
            z10 = b0Var.f6319d;
        }
        b0Var.getClass();
        return new b0(eVar, function1, z0Var, z10);
    }

    @qd.l
    public final androidx.compose.ui.e a() {
        return this.f6316a;
    }

    @qd.l
    public final Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> b() {
        return this.f6317b;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> c() {
        return this.f6318c;
    }

    public final boolean d() {
        return this.f6319d;
    }

    @qd.l
    public final b0 e(@qd.l androidx.compose.ui.e eVar, @qd.l Function1<? super androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> function1, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, boolean z10) {
        return new b0(eVar, function1, z0Var, z10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.g(this.f6316a, b0Var.f6316a) && Intrinsics.g(this.f6317b, b0Var.f6317b) && Intrinsics.g(this.f6318c, b0Var.f6318c) && this.f6319d == b0Var.f6319d;
    }

    @qd.l
    public final androidx.compose.ui.e g() {
        return this.f6316a;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> h() {
        return this.f6318c;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f6319d) + ((this.f6318c.hashCode() + ((this.f6317b.hashCode() + (this.f6316a.hashCode() * 31)) * 31)) * 31);
    }

    public final boolean i() {
        return this.f6319d;
    }

    @qd.l
    public final Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v> j() {
        return this.f6317b;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChangeSize(alignment=");
        sb2.append(this.f6316a);
        sb2.append(", size=");
        sb2.append(this.f6317b);
        sb2.append(", animationSpec=");
        sb2.append(this.f6318c);
        sb2.append(", clip=");
        return r3.a(sb2, this.f6319d, ')');
    }

    public /* synthetic */ b0(androidx.compose.ui.e eVar, Function1 function1, androidx.compose.animation.core.z0 z0Var, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, (i10 & 2) != 0 ? a.f6320b : function1, z0Var, (i10 & 8) != 0 ? true : z10);
    }
}