package androidx.compose.foundation.style;

import androidx.collection.k3;
import androidx.collection.s2;
import androidx.compose.foundation.interaction.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StyleState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/style/d;", "Landroidx/compose/foundation/interaction/g;", "T", "", "<init>", "()V", "", "b", "()Z", "interaction", "", "a", "(Landroidx/compose/foundation/interaction/g;)V", "c", "Ljava/lang/Object;", "setOrValue", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d<T extends androidx.compose.foundation.interaction.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private Object f12873a;

    public final void a(@qd.l T t10) {
        Object obj = this.f12873a;
        if (obj == null) {
            this.f12873a = t10;
        } else if (obj instanceof s2) {
            ((s2) obj).C(t10);
        } else {
            if (obj.equals(t10)) {
                return;
            }
            this.f12873a = k3.d((androidx.compose.foundation.interaction.g) obj, t10);
        }
    }

    public final boolean b() {
        return this.f12873a != null;
    }

    public final void c(@qd.l T t10) {
        Object obj = this.f12873a;
        if (Intrinsics.g(obj, t10)) {
            this.f12873a = null;
            return;
        }
        if (obj instanceof s2) {
            s2 s2Var = (s2) obj;
            s2Var.g0(t10);
            int i10 = s2Var.f6035d;
            if (i10 == 0) {
                this.f12873a = null;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f12873a = s2Var.i();
            }
        }
    }
}