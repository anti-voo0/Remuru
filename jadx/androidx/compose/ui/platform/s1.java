package androidx.compose.ui.platform;

import kotlin.Metadata;

/* JADX INFO: compiled from: SoftwareKeyboardController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/platform/s1;", "Landroidx/compose/ui/platform/v4;", "Landroidx/compose/ui/text/input/a1;", "textInputService", "<init>", "(Landroidx/compose/ui/text/input/a1;)V", "", "a", "()V", "c", "Landroidx/compose/ui/text/input/a1;", "b", "()Landroidx/compose/ui/text/input/a1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class s1 implements v4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35669b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.a1 f35670a;

    public s1(@qd.l androidx.compose.ui.text.input.a1 a1Var) {
        this.f35670a = a1Var;
    }

    @Override // androidx.compose.ui.platform.v4
    public void a() {
        this.f35670a.c();
    }

    @qd.l
    public final androidx.compose.ui.text.input.a1 b() {
        return this.f35670a;
    }

    @Override // androidx.compose.ui.platform.v4
    public void c() {
        this.f35670a.b();
    }
}