package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NodeKind.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/node/e;", "Landroidx/compose/ui/focus/c0;", "<init>", "()V", "", "a", "()Z", "", "b", "c", "Ljava/lang/Boolean;", "canFocusValue", "value", "Z", "M", "(Z)V", "canFocus", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeKind.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/CanFocusChecker\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,441:1\n78#2,5:442\n*S KotlinDebug\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/CanFocusChecker\n*L\n418#1:442,5\n*E\n"})
final class e implements androidx.compose.ui.focus.c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final e f34562b = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private static Boolean f34563c;

    private e() {
    }

    @Override // androidx.compose.ui.focus.c0
    public void M(boolean z10) {
        f34563c = Boolean.valueOf(z10);
    }

    @Override // androidx.compose.ui.focus.c0
    public boolean Z() {
        Boolean bool = f34563c;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw androidx.compose.ui.autofill.a.a("canFocus is read before it is written");
    }

    public final boolean a() {
        return f34563c != null;
    }

    public final void b() {
        f34563c = null;
    }
}