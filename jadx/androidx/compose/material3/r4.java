package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Checkbox.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/compose/material3/r4;", "", "Landroidx/compose/ui/graphics/d4;", "checkPath", "Landroidx/compose/ui/graphics/l4;", "pathMeasure", "pathToDraw", "<init>", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/l4;Landroidx/compose/ui/graphics/d4;)V", "a", "Landroidx/compose/ui/graphics/d4;", "()Landroidx/compose/ui/graphics/d4;", "b", "Landroidx/compose/ui/graphics/l4;", "()Landroidx/compose/ui/graphics/l4;", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.d4 f26641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.l4 f26642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.d4 f26643c;

    public r4() {
        this(null, null, null, 7, null);
    }

    @qd.l
    public final androidx.compose.ui.graphics.d4 a() {
        return this.f26641a;
    }

    @qd.l
    public final androidx.compose.ui.graphics.l4 b() {
        return this.f26642b;
    }

    @qd.l
    public final androidx.compose.ui.graphics.d4 c() {
        return this.f26643c;
    }

    public r4(@qd.l androidx.compose.ui.graphics.d4 d4Var, @qd.l androidx.compose.ui.graphics.l4 l4Var, @qd.l androidx.compose.ui.graphics.d4 d4Var2) {
        this.f26641a = d4Var;
        this.f26642b = l4Var;
        this.f26643c = d4Var2;
    }

    public /* synthetic */ r4(androidx.compose.ui.graphics.d4 d4Var, androidx.compose.ui.graphics.l4 l4Var, androidx.compose.ui.graphics.d4 d4Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.ui.graphics.c1.a() : d4Var, (i10 & 2) != 0 ? androidx.compose.ui.graphics.b1.a() : l4Var, (i10 & 4) != 0 ? androidx.compose.ui.graphics.c1.a() : d4Var2);
    }
}