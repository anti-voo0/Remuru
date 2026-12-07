package androidx.compose.ui.platform;

import android.content.ClipDescription;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidClipboardManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/g1;", "", "Landroid/content/ClipDescription;", "clipDescription", "<init>", "(Landroid/content/ClipDescription;)V", "a", "Landroid/content/ClipDescription;", "()Landroid/content/ClipDescription;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35305b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ClipDescription f35306a;

    public g1(@qd.l ClipDescription clipDescription) {
        this.f35306a = clipDescription;
    }

    @qd.l
    public final ClipDescription a() {
        return this.f35306a;
    }
}