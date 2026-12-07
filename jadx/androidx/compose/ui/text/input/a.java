package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: EditCommand.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/input/a;", "Landroidx/compose/ui/text/input/j;", "<init>", "()V", "Landroidx/compose/ui/text/input/n;", "buffer", "", "a", "(Landroidx/compose/ui/text/input/n;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f36617a = 0;

    @Override // androidx.compose.ui.text.input.j
    public void a(@qd.l n nVar) {
        if (nVar.m()) {
            nVar.c(nVar.g(), nVar.f());
            return;
        }
        if (nVar.h() != -1) {
            if (nVar.h() == 0) {
                return;
            }
            nVar.c(androidx.compose.ui.text.s.b(nVar.toString(), nVar.h()), nVar.h());
        } else {
            int iL = nVar.l();
            int iK = nVar.k();
            int iL2 = nVar.l();
            nVar.r(iL2, iL2);
            nVar.c(iL, iK);
        }
    }

    public boolean equals(@qd.m Object obj) {
        return obj instanceof a;
    }

    public int hashCode() {
        return ((ClassReference) Reflection.d(a.class)).hashCode();
    }

    @qd.l
    public String toString() {
        return "BackspaceCommand()";
    }
}