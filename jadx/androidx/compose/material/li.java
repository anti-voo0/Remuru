package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Shapes.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/compose/material/li;", "", "Landroidx/compose/foundation/shape/e;", "small", "medium", "large", "<init>", "(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;)V", "a", "(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/e;)Landroidx/compose/material/li;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/shape/e;", "e", "()Landroidx/compose/foundation/shape/e;", "b", "d", "c", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShapes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shapes.kt\nandroidx/compose/material/Shapes\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,90:1\n113#2:91\n113#2:92\n113#2:93\n*S KotlinDebug\n*F\n+ 1 Shapes.kt\nandroidx/compose/material/Shapes\n*L\n51#1:91\n53#1:92\n55#1:93\n*E\n"})
public final class li {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f18090d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f18091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f18092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.shape.e f18093c;

    public li() {
        this(null, null, null, 7, null);
    }

    public static li b(li liVar, androidx.compose.foundation.shape.e eVar, androidx.compose.foundation.shape.e eVar2, androidx.compose.foundation.shape.e eVar3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = liVar.f18091a;
        }
        if ((i10 & 2) != 0) {
            eVar2 = liVar.f18092b;
        }
        if ((i10 & 4) != 0) {
            eVar3 = liVar.f18093c;
        }
        liVar.getClass();
        return new li(eVar, eVar2, eVar3);
    }

    @qd.l
    public final li a(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l androidx.compose.foundation.shape.e eVar2, @qd.l androidx.compose.foundation.shape.e eVar3) {
        return new li(eVar, eVar2, eVar3);
    }

    @qd.l
    public final androidx.compose.foundation.shape.e c() {
        return this.f18093c;
    }

    @qd.l
    public final androidx.compose.foundation.shape.e d() {
        return this.f18092b;
    }

    @qd.l
    public final androidx.compose.foundation.shape.e e() {
        return this.f18091a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof li)) {
            return false;
        }
        li liVar = (li) obj;
        return Intrinsics.g(this.f18091a, liVar.f18091a) && Intrinsics.g(this.f18092b, liVar.f18092b) && Intrinsics.g(this.f18093c, liVar.f18093c);
    }

    public int hashCode() {
        return this.f18093c.hashCode() + ((this.f18092b.hashCode() + (this.f18091a.hashCode() * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return "Shapes(small=" + this.f18091a + ", medium=" + this.f18092b + ", large=" + this.f18093c + ')';
    }

    public li(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l androidx.compose.foundation.shape.e eVar2, @qd.l androidx.compose.foundation.shape.e eVar3) {
        this.f18091a = eVar;
        this.f18092b = eVar2;
        this.f18093c = eVar3;
    }

    public li(androidx.compose.foundation.shape.e eVar, androidx.compose.foundation.shape.e eVar2, androidx.compose.foundation.shape.e eVar3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.foundation.shape.o.h(4) : eVar, (i10 & 2) != 0 ? androidx.compose.foundation.shape.o.h(4) : eVar2, (i10 & 4) != 0 ? androidx.compose.foundation.shape.o.h(0) : eVar3);
    }
}