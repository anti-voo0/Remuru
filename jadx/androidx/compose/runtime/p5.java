package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Applier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\rJ:\u0010 \u001a\u00020\t2\u001f\u0010\u001e\u001a\u001b\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\t0\u001b¢\u0006\u0002\b\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\rR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010)\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/runtime/p5;", "N", "Landroidx/compose/runtime/h;", "applier", "", "offset", "<init>", "(Landroidx/compose/runtime/h;I)V", "node", "", "n", "(Ljava/lang/Object;)V", "o", "()V", "index", "instance", "l", "(ILjava/lang/Object;)V", "m", "count", "b", "(II)V", "from", "to", "i", "(III)V", "clear", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "block", "value", "k", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V", "e", "a", "Landroidx/compose/runtime/h;", "I", "c", "nesting", "()Ljava/lang/Object;", "current", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nApplier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Applier.kt\nandroidx/compose/runtime/OffsetApplier\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,328:1\n1395#2,4:329\n*S KotlinDebug\n*F\n+ 1 Applier.kt\nandroidx/compose/runtime/OffsetApplier\n*L\n263#1:329,4\n*E\n"})
public final class p5<N> implements h<N> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f31000d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h<N> f31001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31003c;

    public p5(@qd.l h<N> hVar, int i10) {
        this.f31001a = hVar;
        this.f31002b = i10;
    }

    @Override // androidx.compose.runtime.h
    public N a() {
        return this.f31001a.a();
    }

    @Override // androidx.compose.runtime.h
    public void b(int i10, int i11) {
        this.f31001a.b(i10 + (this.f31003c == 0 ? this.f31002b : 0), i11);
    }

    @Override // androidx.compose.runtime.h
    public void clear() {
        j0.d("Clear is not valid on OffsetApplier");
    }

    @Override // androidx.compose.runtime.h
    public void e() {
        this.f31001a.e();
    }

    @Override // androidx.compose.runtime.h
    public void i(int i10, int i11, int i12) {
        int i13 = this.f31003c == 0 ? this.f31002b : 0;
        this.f31001a.i(i10 + i13, i11 + i13, i12);
    }

    @Override // androidx.compose.runtime.h
    public void k(@qd.l Function2<? super N, Object, Unit> function2, @qd.m Object obj) {
        this.f31001a.k(function2, obj);
    }

    @Override // androidx.compose.runtime.h
    public void l(int i10, N n10) {
        this.f31001a.l(i10 + (this.f31003c == 0 ? this.f31002b : 0), n10);
    }

    @Override // androidx.compose.runtime.h
    public void m(int i10, N n10) {
        this.f31001a.m(i10 + (this.f31003c == 0 ? this.f31002b : 0), n10);
    }

    @Override // androidx.compose.runtime.h
    public void n(N n10) {
        this.f31003c++;
        this.f31001a.n(n10);
    }

    @Override // androidx.compose.runtime.h
    public void o() {
        if (!(this.f31003c > 0)) {
            j0.d("OffsetApplier up called with no corresponding down");
        }
        this.f31003c--;
        this.f31001a.o();
    }
}