package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontFamily.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/text/font/a1;", "Landroidx/compose/ui/text/font/y;", "Landroidx/compose/ui/text/font/o1;", "typeface", "<init>", "(Landroidx/compose/ui/text/font/o1;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "i", "Landroidx/compose/ui/text/font/o1;", "n", "()Landroidx/compose/ui/text/font/o1;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class a1 extends y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f36371j = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final o1 f36372i;

    public a1(@qd.l o1 o1Var) {
        super(true, null);
        this.f36372i = o1Var;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && Intrinsics.g(this.f36372i, ((a1) obj).f36372i);
    }

    public int hashCode() {
        return this.f36372i.hashCode();
    }

    @qd.l
    public final o1 n() {
        return this.f36372i;
    }

    @qd.l
    public String toString() {
        return "LoadedFontFamily(typeface=" + this.f36372i + ')';
    }
}