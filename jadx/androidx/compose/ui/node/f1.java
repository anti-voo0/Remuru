package androidx.compose.ui.node;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ViewInterop.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086\b¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/node/f1;", "Landroidx/compose/ui/node/v2;", "<init>", "()V", "T", "", "id", "Lkotlin/Function0;", "factory", "d", "(ILkotlin/jvm/functions/Function0;)Landroidx/compose/ui/node/v2;", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "parent", "", "a", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "c", "b", "I", "getId", "()I", "", "Ljava/util/List;", "e", "()Ljava/util/List;", "adapters", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nViewInterop.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInterop.android.kt\nandroidx/compose/ui/node/MergedViewAdapter\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,96:1\n118#2:97\n35#2,5:98\n119#2:103\n35#2,5:104\n35#2,5:109\n35#2,5:114\n*S KotlinDebug\n*F\n+ 1 ViewInterop.android.kt\nandroidx/compose/ui/node/MergedViewAdapter\n*L\n52#1:97\n52#1:98,5\n52#1:103\n60#1:104,5\n64#1:109,5\n68#1:114,5\n*E\n"})
public final class f1 implements v2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34576c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<v2> f34578b = new ArrayList();

    @Override // androidx.compose.ui.node.v2
    public void a(@qd.l View view, @qd.l ViewGroup viewGroup) {
        List<v2> list = this.f34578b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).a(view, viewGroup);
        }
    }

    @Override // androidx.compose.ui.node.v2
    public void b(@qd.l View view, @qd.l ViewGroup viewGroup) {
        List<v2> list = this.f34578b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).b(view, viewGroup);
        }
    }

    @Override // androidx.compose.ui.node.v2
    public void c(@qd.l View view, @qd.l ViewGroup viewGroup) {
        List<v2> list = this.f34578b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).c(view, viewGroup);
        }
    }

    @qd.l
    public final <T extends v2> T d(int i10, @qd.l Function0<? extends T> function0) {
        v2 v2Var;
        List<v2> list = this.f34578b;
        int size = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                v2Var = null;
                break;
            }
            v2Var = list.get(i11);
            if (v2Var.getId() == i10) {
                break;
            }
            i11++;
        }
        T t10 = v2Var instanceof v2 ? (T) v2Var : null;
        if (t10 != null) {
            return t10;
        }
        T tInvoke = function0.invoke();
        this.f34578b.add(tInvoke);
        return tInvoke;
    }

    @qd.l
    public final List<v2> e() {
        return this.f34578b;
    }

    @Override // androidx.compose.ui.node.v2
    public int getId() {
        return this.f34577a;
    }
}