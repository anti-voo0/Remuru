package androidx.compose.ui.platform;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidClipboardManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u00060\u0018j\u0002`\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001c¨\u0006 "}, d2 = {"Landroidx/compose/ui/platform/f;", "Landroidx/compose/ui/platform/j1;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/compose/ui/text/f;", "annotatedString", "", "f", "(Landroidx/compose/ui/text/f;)V", "b", "()Landroidx/compose/ui/text/f;", "", "c", "()Z", "Landroidx/compose/ui/platform/f1;", "d", "()Landroidx/compose/ui/platform/f1;", "clipEntry", "e", "(Landroidx/compose/ui/platform/f1;)V", "a", "Landroid/content/Context;", "Landroid/content/ClipboardManager;", "Landroid/content/ClipboardManager;", "_clipboardManager", "g", "()Landroid/content/ClipboardManager;", "clipboardManager", "Landroidx/compose/ui/platform/NativeClipboard;", "nativeClipboard", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidClipboardManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidClipboardManager.android.kt\nandroidx/compose/ui/platform/AndroidClipboardManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,595:1\n1#2:596\n*E\n"})
public final class f implements j1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35259c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f35260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private ClipboardManager f35261b;

    public f(@qd.l Context context) {
        this.f35260a = context;
    }

    private final ClipboardManager g() {
        ClipboardManager clipboardManager = this.f35261b;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        Object systemService = this.f35260a.getSystemService("clipboard");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager2 = (ClipboardManager) systemService;
        this.f35261b = clipboardManager2;
        return clipboardManager2;
    }

    @Override // androidx.compose.ui.platform.j1
    @qd.l
    public ClipboardManager a() {
        return g();
    }

    @Override // androidx.compose.ui.platform.j1
    @qd.m
    public androidx.compose.ui.text.f b() {
        ClipData primaryClip = g().getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        return g.a(itemAt != null ? itemAt.getText() : null);
    }

    @Override // androidx.compose.ui.platform.j1
    public boolean c() {
        ClipDescription primaryClipDescription = g().getPrimaryClipDescription();
        if (primaryClipDescription != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    @Override // androidx.compose.ui.platform.j1
    @qd.m
    public f1 d() {
        ClipData primaryClip = g().getPrimaryClip();
        if (primaryClip != null) {
            return new f1(primaryClip);
        }
        return null;
    }

    @Override // androidx.compose.ui.platform.j1
    public void e(@qd.m f1 f1Var) {
        if (f1Var != null) {
            g().setPrimaryClip(f1Var.a());
        } else if (Build.VERSION.SDK_INT >= 28) {
            g().clearPrimaryClip();
        } else {
            g().setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }

    @Override // androidx.compose.ui.platform.j1
    public void f(@qd.l androidx.compose.ui.text.f fVar) {
        g().setPrimaryClip(ClipData.newPlainText("plain text", g.b(fVar)));
    }
}