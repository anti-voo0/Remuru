package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.s1;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.y8;
import androidx.compose.ui.layout.r2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutPinnableItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R/\u0010)\u001a\u0004\u0018\u00010\u00012\b\u0010$\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b\u0016\u0010'\"\u0004\b%\u0010(R(\u0010+\u001a\u0004\u0018\u00010\u00012\b\u0010*\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010'\"\u0004\b!\u0010(¨\u0006,"}, d2 = {"Landroidx/compose/foundation/lazy/layout/o1;", "Landroidx/compose/ui/layout/r2;", "Landroidx/compose/ui/layout/r2$a;", "Landroidx/compose/foundation/lazy/layout/s1$a;", "", "key", "Landroidx/compose/foundation/lazy/layout/s1;", "pinnedItemList", "<init>", "(Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/s1;)V", "a", "()Landroidx/compose/ui/layout/r2$a;", "", "release", "()V", "d", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "b", "Landroidx/compose/foundation/lazy/layout/s1;", "", "c", "I", "getIndex", "()I", "e", "(I)V", "index", "pinsCount", "Landroidx/compose/ui/layout/r2$a;", "parentHandle", "", "f", "Z", "isDisposed", "<set-?>", "g", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/ui/layout/r2;", "(Landroidx/compose/ui/layout/r2;)V", "_parentPinnableContainer", "value", "parentPinnableContainer", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPinnableItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItem\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,161:1\n85#2:162\n117#2,2:163\n614#3,7:165\n51#4,4:172\n51#4,4:176\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItem\n*L\n120#1:162\n120#1:163,2\n124#1:165,7\n137#1:172,4\n148#1:176,4\n*E\n"})
final class o1 implements androidx.compose.ui.layout.r2, r2.a, s1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Object f11584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final s1 f11585b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private r2.a f11588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11589f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11586c = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final e5 f11590g = y8.g(null, null, 2, null);

    public o1(@qd.m Object obj, @qd.l s1 s1Var) {
        this.f11584a = obj;
        this.f11585b = s1Var;
    }

    private final androidx.compose.ui.layout.r2 c() {
        return (androidx.compose.ui.layout.r2) this.f11590g.getValue();
    }

    private final void g(androidx.compose.ui.layout.r2 r2Var) {
        this.f11590g.setValue(r2Var);
    }

    @Override // androidx.compose.ui.layout.r2
    @qd.l
    public r2.a a() {
        if (this.f11589f) {
            androidx.compose.foundation.internal.g.i("Pin should not be called on an already disposed item ");
        }
        if (this.f11587d == 0) {
            this.f11585b.q(this);
            androidx.compose.ui.layout.r2 r2VarC = c();
            this.f11588e = r2VarC != null ? r2VarC.a() : null;
        }
        this.f11587d++;
        return this;
    }

    @qd.m
    public final androidx.compose.ui.layout.r2 b() {
        return c();
    }

    public final void d() {
        this.f11589f = true;
    }

    public void e(int i10) {
        this.f11586c = i10;
    }

    public final void f(@qd.m androidx.compose.ui.layout.r2 r2Var) {
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            if (r2Var != c()) {
                g(r2Var);
                if (this.f11587d > 0) {
                    r2.a aVar2 = this.f11588e;
                    if (aVar2 != null) {
                        aVar2.release();
                    }
                    this.f11588e = r2Var != null ? r2Var.a() : null;
                }
            }
            Unit unit = Unit.f107790a;
            aVar.z(mVarG, mVarM, function1L);
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.s1.a
    public int getIndex() {
        return this.f11586c;
    }

    @Override // androidx.compose.foundation.lazy.layout.s1.a
    @qd.m
    public Object getKey() {
        return this.f11584a;
    }

    @Override // androidx.compose.ui.layout.r2.a
    public void release() {
        if (this.f11589f) {
            return;
        }
        if (!(this.f11587d > 0)) {
            androidx.compose.foundation.internal.g.i("Release should only be called once");
        }
        int i10 = this.f11587d - 1;
        this.f11587d = i10;
        if (i10 == 0) {
            this.f11585b.s(this);
            r2.a aVar = this.f11588e;
            if (aVar != null) {
                aVar.release();
            }
            this.f11588e = null;
        }
    }
}