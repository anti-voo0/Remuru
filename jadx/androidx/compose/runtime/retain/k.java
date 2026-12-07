package androidx.compose.runtime.retain;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.f7;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocalRetainedValuesStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/retain/k;", "Landroidx/compose/runtime/f7;", "Landroidx/compose/runtime/retain/z;", "store", "Landroidx/compose/runtime/h0;", "composer", "<init>", "(Landroidx/compose/runtime/retain/z;Landroidx/compose/runtime/h0;)V", "", "j", "()V", "w", "q", "a", "Landroidx/compose/runtime/retain/z;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/runtime/h0;", "d", "(Landroidx/compose/runtime/h0;)V", "", "c", "Z", "didEnterComposition", "Landroidx/compose/runtime/m;", "value", "Landroidx/compose/runtime/m;", "e", "(Landroidx/compose/runtime/m;)V", "enterCompositionCancellationHandle", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalRetainedValuesStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/RetainContentPresenceIndicator\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,128:1\n85#2:129\n117#2,2:130\n*S KotlinDebug\n*F\n+ 1 LocalRetainedValuesStore.kt\nandroidx/compose/runtime/retain/RetainContentPresenceIndicator\n*L\n99#1:129\n99#1:130,2\n*E\n"})
final class k implements f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z f31066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5 f31067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f31068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.m f31069d;

    public k(@qd.l z zVar, @qd.l h0 h0Var) {
        this.f31066a = zVar;
        this.f31067b = y8.g(h0Var, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(k kVar) {
        kVar.f31068c = true;
        kVar.f31066a.b();
        return Unit.f107790a;
    }

    private final void e(androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.m mVar2 = this.f31069d;
        if (mVar2 != null) {
            mVar2.cancel();
        }
        this.f31069d = mVar;
    }

    @qd.l
    public final h0 b() {
        return (h0) this.f31067b.getValue();
    }

    public final void d(@qd.l h0 h0Var) {
        this.f31067b.setValue(h0Var);
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        e(b().j(new Function0() { // from class: androidx.compose.runtime.retain.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return k.c(this.f31065a);
            }
        }));
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        androidx.compose.runtime.m mVar = this.f31069d;
        if (mVar != null) {
            mVar.cancel();
        }
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        androidx.compose.runtime.m mVar = this.f31069d;
        if (mVar != null) {
            mVar.cancel();
        }
        if (this.f31068c) {
            this.f31066a.a();
            this.f31068c = false;
        }
    }
}