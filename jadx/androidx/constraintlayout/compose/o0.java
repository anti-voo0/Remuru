package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, d2 = {"Landroidx/constraintlayout/compose/o0;", "", "Landroidx/compose/ui/unit/i;", "value", "", "symbol", "debugName", "<init>", "(Landroidx/compose/ui/unit/i;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "dp", "", "d", "(F)V", "c", "(Ljava/lang/String;)V", "", "b", "()Z", "Landroidx/constraintlayout/core/parser/e;", "a", "()Landroidx/constraintlayout/core/parser/e;", "Landroidx/compose/ui/unit/i;", "Ljava/lang/String;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f38200d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.i f38201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private String f38202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f38203c;

    public /* synthetic */ o0(androidx.compose.ui.unit.i iVar, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, str, str2);
    }

    @qd.l
    public final androidx.constraintlayout.core.parser.e a() {
        androidx.compose.ui.unit.i iVar = this.f38201a;
        if (iVar != null) {
            return new androidx.constraintlayout.core.parser.g(iVar.u());
        }
        String str = this.f38202b;
        return str != null ? androidx.constraintlayout.core.parser.j.S(str) : androidx.constraintlayout.core.parser.j.S("wrap");
    }

    public final boolean b() {
        return this.f38201a == null && this.f38202b == null;
    }

    public final void c(@qd.l String str) {
        this.f38201a = null;
        this.f38202b = str;
    }

    public final void d(float f10) {
        this.f38201a = androidx.compose.ui.unit.i.d(f10);
        this.f38202b = null;
    }

    private o0(androidx.compose.ui.unit.i iVar, String str, String str2) {
        this.f38201a = iVar;
        this.f38202b = str;
        this.f38203c = str2;
    }
}