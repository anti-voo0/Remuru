package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicSecureTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0003*\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR+\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/text/c6;", "Landroidx/compose/foundation/text/input/c;", "Lkotlin/Function0;", "", "scheduleHide", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/text/input/k;", "x0", "(Landroidx/compose/foundation/text/input/k;)V", "c", "()V", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "", "<set-?>", "Landroidx/compose/runtime/c5;", "a", "()I", "d", "(I)V", "revealCodepointIndex", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nBasicSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text/PasswordInputTransformation\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,425:1\n78#2:426\n111#2,2:427\n*S KotlinDebug\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text/PasswordInputTransformation\n*L\n275#1:426\n275#1:427,2\n*E\n"})
public final class c6 implements androidx.compose.foundation.text.input.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13211d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f13212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f13213c = androidx.compose.runtime.b8.b(-1);

    public c6(@qd.l Function0<Unit> function0) {
        this.f13212b = function0;
    }

    private final void d(int i10) {
        this.f13213c.o(i10);
    }

    public final int a() {
        return this.f13213c.h();
    }

    @qd.l
    public final Function0<Unit> b() {
        return this.f13212b;
    }

    public final void c() {
        d(-1);
    }

    @Override // androidx.compose.foundation.text.input.c
    public void x0(@qd.l androidx.compose.foundation.text.input.k kVar) {
        if (kVar.l().a() != 1 || androidx.compose.ui.text.t4.j(kVar.l().c(0)) != 1 || kVar.y()) {
            d(-1);
            return;
        }
        int iL = androidx.compose.ui.text.t4.l(kVar.l().c(0));
        if (this.f13213c.h() != iL) {
            this.f13212b.invoke();
            d(iL);
        }
    }
}