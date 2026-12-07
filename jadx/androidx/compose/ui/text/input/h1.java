package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisualTransformation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/input/h1;", "", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "<init>", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/input/m0;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/f;", "b", "()Landroidx/compose/ui/text/f;", "Landroidx/compose/ui/text/input/m0;", "()Landroidx/compose/ui/text/input/m0;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class h1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36703c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.f f36704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final m0 f36705b;

    public h1(@qd.l androidx.compose.ui.text.f fVar, @qd.l m0 m0Var) {
        this.f36704a = fVar;
        this.f36705b = m0Var;
    }

    @qd.l
    public final m0 a() {
        return this.f36705b;
    }

    @qd.l
    public final androidx.compose.ui.text.f b() {
        return this.f36704a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return Intrinsics.g(this.f36704a, h1Var.f36704a) && Intrinsics.g(this.f36705b, h1Var.f36705b);
    }

    public int hashCode() {
        return this.f36705b.hashCode() + (this.f36704a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "TransformedText(text=" + ((Object) this.f36704a) + ", offsetMapping=" + this.f36705b + ')';
    }
}