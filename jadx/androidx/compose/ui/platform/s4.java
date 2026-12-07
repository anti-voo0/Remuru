package androidx.compose.ui.platform;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsUtils.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/platform/s4;", "", "Landroidx/compose/ui/semantics/z;", "semanticsNode", "Landroidx/collection/q0;", "Landroidx/compose/ui/semantics/b0;", "currentSemanticsNodes", "<init>", "(Landroidx/compose/ui/semantics/z;Landroidx/collection/q0;)V", "Landroidx/compose/ui/semantics/s;", "a", "Landroidx/compose/ui/semantics/s;", "b", "()Landroidx/compose/ui/semantics/s;", "unmergedConfig", "Landroidx/collection/b2;", "Landroidx/collection/b2;", "()Landroidx/collection/b2;", "children", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSemanticsUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsNodeCopy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n*L\n1#1,125:1\n35#2,3:126\n39#2:130\n425#3:129\n*S KotlinDebug\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsNodeCopy\n*L\n48#1:126,3\n48#1:130\n49#1:129\n*E\n"})
public final class s4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35675c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.semantics.s f35676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.collection.b2 f35677b;

    public s4(@qd.l androidx.compose.ui.semantics.z zVar, @qd.l androidx.collection.q0<androidx.compose.ui.semantics.b0> q0Var) {
        this.f35676a = zVar.G();
        List<androidx.compose.ui.semantics.z> listB = zVar.B();
        this.f35677b = new androidx.collection.b2(listB.size());
        int size = listB.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.semantics.z zVar2 = listB.get(i10);
            if (q0Var.e(zVar2.s())) {
                this.f35677b.G(zVar2.s());
            }
        }
    }

    @qd.l
    public final androidx.collection.b2 a() {
        return this.f35677b;
    }

    @qd.l
    public final androidx.compose.ui.semantics.s b() {
        return this.f35676a;
    }
}