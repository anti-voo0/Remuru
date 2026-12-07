package androidx.compose.ui.platform;

import android.content.ClipData;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidClipboardManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/platform/f1;", "", "Landroid/content/ClipData;", "clipData", "<init>", "(Landroid/content/ClipData;)V", "a", "Landroid/content/ClipData;", "()Landroid/content/ClipData;", "Landroidx/compose/ui/platform/g1;", "b", "()Landroidx/compose/ui/platform/g1;", "clipMetadata", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35266b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ClipData f35267a;

    public f1(@qd.l ClipData clipData) {
        this.f35267a = clipData;
    }

    @qd.l
    public final ClipData a() {
        return this.f35267a;
    }

    @qd.l
    public final g1 b() {
        return new g1(this.f35267a.getDescription());
    }
}