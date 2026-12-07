package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/compose/material/fn;", "", "Landroidx/compose/ui/unit/i;", "left", "width", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "F", "()F", "b", "c", "right", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabPosition\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,491:1\n49#2:492\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabPosition\n*L\n320#1:492\n*E\n"})
public final class fn {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f17205c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f17207b;

    public /* synthetic */ fn(float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11);
    }

    public final float a() {
        return this.f17206a;
    }

    public final float b() {
        return this.f17206a + this.f17207b;
    }

    public final float c() {
        return this.f17207b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fn)) {
            return false;
        }
        fn fnVar = (fn) obj;
        return androidx.compose.ui.unit.i.l(this.f17206a, fnVar.f17206a) && androidx.compose.ui.unit.i.l(this.f17207b, fnVar.f17207b);
    }

    public int hashCode() {
        return Float.hashCode(this.f17207b) + (Float.hashCode(this.f17206a) * 31);
    }

    @qd.l
    public String toString() {
        return "TabPosition(left=" + ((Object) androidx.compose.ui.unit.i.s(this.f17206a)) + ", right=" + ((Object) androidx.compose.ui.unit.i.s(b())) + ", width=" + ((Object) androidx.compose.ui.unit.i.s(this.f17207b)) + ')';
    }

    private fn(float f10, float f11) {
        this.f17206a = f10;
        this.f17207b = f11;
    }
}