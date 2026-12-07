package androidx.compose.ui.platform;

import android.content.ClipboardManager;
import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AndroidClipboard.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0012\u0010\n\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u00060\u0012j\u0002`\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/platform/e;", "Landroidx/compose/ui/platform/h1;", "Landroidx/compose/ui/platform/f;", "androidClipboardManager", "<init>", "(Landroidx/compose/ui/platform/f;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "Landroidx/compose/ui/platform/f1;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clipEntry", "", "c", "(Landroidx/compose/ui/platform/f1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/ui/platform/f;", "Landroid/content/ClipboardManager;", "Landroidx/compose/ui/platform/NativeClipboard;", "()Landroid/content/ClipboardManager;", "nativeClipboard", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class e implements h1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35228b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final f f35229a;

    public e(@qd.l f fVar) {
        this.f35229a = fVar;
    }

    @Override // androidx.compose.ui.platform.h1
    @qd.l
    public ClipboardManager a() {
        return this.f35229a.a();
    }

    @Override // androidx.compose.ui.platform.h1
    @qd.m
    public Object b(@qd.l Continuation<? super f1> continuation) {
        return this.f35229a.d();
    }

    @Override // androidx.compose.ui.platform.h1
    @qd.m
    public Object c(@qd.m f1 f1Var, @qd.l Continuation<? super Unit> continuation) {
        this.f35229a.e(f1Var);
        return Unit.f107790a;
    }

    public e(@qd.l Context context) {
        this(new f(context));
    }
}