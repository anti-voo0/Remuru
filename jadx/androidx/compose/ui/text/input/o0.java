package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: VisualTransformation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/text/input/o0;", "Landroidx/compose/ui/text/input/j1;", "", "mask", "<init>", "(C)V", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/input/h1;", "a", "(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/input/h1;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "C", "()C", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class o0 implements j1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36737c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f36738b;

    public o0() {
        this((char) 0, 1, null);
    }

    @Override // androidx.compose.ui.text.input.j1
    @qd.l
    public h1 a(@qd.l androidx.compose.ui.text.f fVar) {
        return new h1(new androidx.compose.ui.text.f(StringsKt.v2(String.valueOf(this.f36738b), fVar.m().length()), null, 2, null), m0.f36717a.a());
    }

    public final char b() {
        return this.f36738b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o0) && this.f36738b == ((o0) obj).f36738b;
    }

    public int hashCode() {
        return Character.hashCode(this.f36738b);
    }

    public o0(char c10) {
        this.f36738b = c10;
    }

    public /* synthetic */ o0(char c10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Typography.E : c10);
    }
}