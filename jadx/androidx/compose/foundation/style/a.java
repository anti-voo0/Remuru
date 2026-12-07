package androidx.compose.foundation.style;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StyleState.kt */
/* JADX INFO: loaded from: classes.dex */
@c
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/style/a;", "Landroidx/compose/foundation/style/d0;", "", "Landroidx/compose/foundation/style/f;", "", "mask", "defaultValue", "<init>", "(IZ)V", "Landroidx/compose/foundation/style/e;", "state", "m", "(Landroidx/compose/foundation/style/e;)Ljava/lang/Boolean;", "value", "", "n", "(ZLandroidx/compose/foundation/style/e;)V", "i", "I", "l", "()I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nStyleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/BooleanPredefinedKey\n+ 2 StyleState.kt\nandroidx/compose/foundation/style/StyleStateKt\n*L\n1#1,685:1\n182#2:686\n*S KotlinDebug\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/BooleanPredefinedKey\n*L\n194#1:686\n*E\n"})
public final class a extends d0<Boolean> implements f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f12868j = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f12869i;

    public /* synthetic */ a(int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? false : z10);
    }

    @Override // androidx.compose.foundation.style.d0
    public /* bridge */ /* synthetic */ void k(Boolean bool, e eVar) {
        n(bool.booleanValue(), eVar);
    }

    public final int l() {
        return this.f12869i;
    }

    @Override // androidx.compose.foundation.style.d0
    @qd.l
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Boolean g(@qd.l e eVar) {
        return Boolean.valueOf((eVar.m() & this.f12869i) != 0);
    }

    public void n(boolean z10, @qd.l e eVar) {
        int i10 = this.f12869i;
        int iM = eVar.m();
        int i11 = i10 & (~iM);
        if (!z10) {
            iM = 0;
        }
        eVar.v(i11 | iM);
    }

    public a(int i10, boolean z10) {
        super(Boolean.valueOf(z10));
        this.f12869i = i10;
    }
}