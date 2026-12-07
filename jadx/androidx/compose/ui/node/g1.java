package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import androidx.compose.ui.g0.d;
import androidx.compose.ui.platform.f5;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: ModifierNodeElement.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H¦\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010 \u001a\u0004\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010#\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/g0$d;", "N", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/platform/k2;", "<init>", "()V", "a", "()Landroidx/compose/ui/g0$d;", "node", "", "d", "(Landroidx/compose/ui/g0$d;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "_inspectorValues", "b", "()Landroidx/compose/ui/platform/n2;", "inspectorValues", "", "l0", "()Ljava/lang/String;", "nameFallback", "o", "()Ljava/lang/Object;", "valueOverride", "Lkotlin/sequences/Sequence;", "Landroidx/compose/ui/platform/f5;", "O", "()Lkotlin/sequences/Sequence;", "inspectableElements", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 2)
@SourceDebugExtension({"SMAP\nModifierNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierNodeElement.kt\nandroidx/compose/ui/node/ModifierNodeElement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
public abstract class g1<N extends g0.d> implements g0.c, androidx.compose.ui.platform.k2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f34603b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.platform.n2 f34604a;

    private final androidx.compose.ui.platform.n2 b() {
        androidx.compose.ui.platform.n2 n2Var = this.f34604a;
        if (n2Var != null) {
            return n2Var;
        }
        androidx.compose.ui.platform.n2 n2Var2 = new androidx.compose.ui.platform.n2();
        n2Var2.d(((ClassReference) Reflection.d(getClass())).V());
        c(n2Var2);
        this.f34604a = n2Var2;
        return n2Var2;
    }

    @Override // androidx.compose.ui.platform.k2
    @qd.l
    public final Sequence<f5> O() {
        return b().b();
    }

    @qd.l
    public abstract N a();

    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        androidx.compose.ui.d.d(n2Var, this);
    }

    public abstract void d(@qd.l N n10);

    public abstract boolean equals(@qd.m Object obj);

    public abstract int hashCode();

    @Override // androidx.compose.ui.platform.k2
    @qd.m
    public final String l0() {
        return b().a();
    }

    @Override // androidx.compose.ui.platform.k2
    @qd.m
    public final Object o() {
        return b().c();
    }
}