package androidx.compose.ui.modifier;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ModifierLocalModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ,\u0010\f\u001a\u00020\b\"\u0004\b\u0000\u0010\u000b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00028\u0000H\u0090\u0002¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0090\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0011\u001a\u00020\u00102\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0090\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R/\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/modifier/q;", "Landroidx/compose/ui/modifier/i;", "Landroidx/compose/ui/modifier/c;", "key", "<init>", "(Landroidx/compose/ui/modifier/c;)V", "", "value", "", "d", "(Ljava/lang/Object;)V", "T", "c", "(Landroidx/compose/ui/modifier/c;Ljava/lang/Object;)V", "b", "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;", "", "a", "(Landroidx/compose/ui/modifier/c;)Z", "Landroidx/compose/ui/modifier/c;", "<set-?>", "Landroidx/compose/runtime/e5;", "e", "()Ljava/lang/Object;", "f", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nModifierLocalModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/SingleLocalMap\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,237:1\n85#2:238\n117#2,2:239\n66#3,4:241\n66#3,4:245\n*S KotlinDebug\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/SingleLocalMap\n*L\n44#1:238\n44#1:239,2\n51#1:241,4\n57#1:245,4\n*E\n"})
public final class q extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34480d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c<?> f34481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e5 f34482c;

    public q(@qd.l c<?> cVar) {
        super(null);
        this.f34481b = cVar;
        this.f34482c = t8.l(null, null, 2, null);
    }

    private final Object e() {
        return this.f34482c.getValue();
    }

    private final void f(Object obj) {
        this.f34482c.setValue(obj);
    }

    @Override // androidx.compose.ui.modifier.i
    public boolean a(@qd.l c<?> cVar) {
        return cVar == this.f34481b;
    }

    @Override // androidx.compose.ui.modifier.i
    @qd.m
    public <T> T b(@qd.l c<T> cVar) {
        if (cVar != this.f34481b) {
            u0.a.i("Check failed.");
        }
        T t10 = (T) this.f34482c.getValue();
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    @Override // androidx.compose.ui.modifier.i
    public <T> void c(@qd.l c<T> cVar, T t10) {
        if (!(cVar == this.f34481b)) {
            u0.a.i("Check failed.");
        }
        f(t10);
    }

    public final void d(@qd.m Object obj) {
        f(obj);
    }
}