package androidx.compose.ui.modifier;

import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.snapshots.k0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: ModifierLocalModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001BY\u0012\u0018\u0010\u0005\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u00126\u0010\u0007\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0006\"\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0004\b\b\u0010\tJ,\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0090\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0090\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0013\u001a\u00020\u00122\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0090\u0002¢\u0006\u0004\b\u0013\u0010\u0014R&\u0010\u0017\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/modifier/o;", "Landroidx/compose/ui/modifier/i;", "Lkotlin/Pair;", "Landroidx/compose/ui/modifier/c;", "", "entry1", "", "entries", "<init>", "(Lkotlin/Pair;[Lkotlin/Pair;)V", "T", "key", "value", "", "c", "(Landroidx/compose/ui/modifier/c;Ljava/lang/Object;)V", "b", "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;", "", "a", "(Landroidx/compose/ui/modifier/c;)Z", "Landroidx/compose/runtime/snapshots/k0;", "Landroidx/compose/runtime/snapshots/k0;", "map", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class o extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34477c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final k0<c<?>, Object> f34478b;

    public o(@qd.l Pair<? extends c<?>, ? extends Object> pair, @qd.l Pair<? extends c<?>, ? extends Object>... pairArr) {
        super(null);
        k0<c<?>, Object> k0Var = new k0<>();
        this.f34478b = k0Var;
        k0Var.put(pair.e(), pair.f());
        k0Var.putAll(MapsKt.H0(pairArr));
    }

    @Override // androidx.compose.ui.modifier.i
    public boolean a(@qd.l c<?> cVar) {
        return this.f34478b.containsKey(cVar);
    }

    @Override // androidx.compose.ui.modifier.i
    @qd.m
    public <T> T b(@qd.l c<T> cVar) {
        T t10 = (T) this.f34478b.get(cVar);
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    @Override // androidx.compose.ui.modifier.i
    public <T> void c(@qd.l c<T> cVar, T t10) {
        this.f34478b.put(cVar, t10);
    }
}