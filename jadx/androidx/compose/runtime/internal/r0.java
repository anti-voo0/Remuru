package androidx.compose.runtime.internal;

import androidx.compose.runtime.f7;
import androidx.compose.runtime.g7;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RememberEventDispatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/internal/r0;", "Landroidx/compose/runtime/f7;", "", "abandoning", "<init>", "(Ljava/util/Set;)V", "", "j", "()V", "w", "q", "a", "Ljava/util/Set;", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/g7;", "b", "Landroidx/compose/runtime/collection/d;", "()Landroidx/compose/runtime/collection/d;", "pausedRemembers", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRememberEventDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/PausedCompositionRemembers\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,308:1\n1107#2:309\n1085#2,2:310\n424#3,8:312\n*S KotlinDebug\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/PausedCompositionRemembers\n*L\n49#1:309\n49#1:310,2\n52#1:312,8\n*E\n"})
public final class r0 implements f7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30678c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Set<f7> f30679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<g7> f30680b = new androidx.compose.runtime.collection.d<>(new g7[16], 0);

    public r0(@qd.l Set<f7> set) {
        this.f30679a = set;
    }

    @qd.l
    public final androidx.compose.runtime.collection.d<g7> a() {
        return this.f30680b;
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        androidx.compose.runtime.collection.d<g7> dVar = this.f30680b;
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            f7 f7VarA = ((g7) objArr[i10]).a();
            this.f30679a.remove(f7VarA);
            f7VarA.j();
        }
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
    }
}