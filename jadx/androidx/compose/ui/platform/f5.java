package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InspectableValue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/platform/f5;", "", "", "name", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "a", "()Ljava/lang/String;", "b", "()Ljava/lang/Object;", "c", "(Ljava/lang/String;Ljava/lang/Object;)Landroidx/compose/ui/platform/f5;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "Ljava/lang/Object;", "f", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class f5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35274c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f35275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Object f35276b;

    public f5(@qd.l String str, @qd.m Object obj) {
        this.f35275a = str;
        this.f35276b = obj;
    }

    public static f5 d(f5 f5Var, String str, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = f5Var.f35275a;
        }
        if ((i10 & 2) != 0) {
            obj = f5Var.f35276b;
        }
        f5Var.getClass();
        return new f5(str, obj);
    }

    @qd.l
    public final String a() {
        return this.f35275a;
    }

    @qd.m
    public final Object b() {
        return this.f35276b;
    }

    @qd.l
    public final f5 c(@qd.l String str, @qd.m Object obj) {
        return new f5(str, obj);
    }

    @qd.l
    public final String e() {
        return this.f35275a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5)) {
            return false;
        }
        f5 f5Var = (f5) obj;
        return Intrinsics.g(this.f35275a, f5Var.f35275a) && Intrinsics.g(this.f35276b, f5Var.f35276b);
    }

    @qd.m
    public final Object f() {
        return this.f35276b;
    }

    public int hashCode() {
        int iHashCode = this.f35275a.hashCode() * 31;
        Object obj = this.f35276b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ValueElement(name=");
        sb2.append(this.f35275a);
        sb2.append(", value=");
        return androidx.compose.foundation.text.modifiers.g.a(sb2, this.f35276b, ')');
    }
}