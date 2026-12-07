package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR#\u0010\u0007\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Landroidx/compose/ui/input/pointer/z0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/input/pointer/d1;", "", "key1", "key2", "", "keys", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "pointerInputEventHandler", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V", "Landroidx/compose/ui/platform/n2;", "", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/ui/input/pointer/d1;", "node", "k", "(Landroidx/compose/ui/input/pointer/d1;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "d", "g", "[Ljava/lang/Object;", "h", "()[Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "j", "()Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class z0 extends g1<d1> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f34000g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Object f34001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Object f34002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Object[] f34003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final PointerInputEventHandler f34004f;

    public z0(@qd.m Object obj, @qd.m Object obj2, @qd.m Object[] objArr, @qd.l PointerInputEventHandler pointerInputEventHandler) {
        this.f34001c = obj;
        this.f34002d = obj2;
        this.f34003e = objArr;
        this.f34004f = pointerInputEventHandler;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("pointerInput");
        n2Var.b().c("key1", this.f34001c);
        n2Var.b().c("key2", this.f34002d);
        n2Var.b().c("keys", this.f34003e);
        n2Var.b().c("pointerInputEventHandler", this.f34004f);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public d1 a() {
        return new d1(this.f34001c, this.f34002d, this.f34003e, this.f34004f);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        if (!Intrinsics.g(this.f34001c, z0Var.f34001c) || !Intrinsics.g(this.f34002d, z0Var.f34002d)) {
            return false;
        }
        Object[] objArr = this.f34003e;
        if (objArr != null) {
            Object[] objArr2 = z0Var.f34003e;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (z0Var.f34003e != null) {
            return false;
        }
        return this.f34004f == z0Var.f34004f;
    }

    @qd.m
    public final Object f() {
        return this.f34001c;
    }

    @qd.m
    public final Object g() {
        return this.f34002d;
    }

    @qd.m
    public final Object[] h() {
        return this.f34003e;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        Object obj = this.f34001c;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f34002d;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f34003e;
        return this.f34004f.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @qd.l
    public final PointerInputEventHandler j() {
        return this.f34004f;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l d1 d1Var) {
        d1Var.nc(this.f34001c, this.f34002d, this.f34003e, this.f34004f);
    }

    public /* synthetic */ z0(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : obj2, (i10 & 4) != 0 ? null : objArr, pointerInputEventHandler);
    }
}