package androidx.compose.ui.text.android;

import android.text.StaticLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: StaticLayoutFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/android/u0;", "", "<init>", "()V", "Landroid/text/StaticLayout$Builder;", "builder", "", "justificationMode", "", "a", "(Landroid/text/StaticLayout$Builder;I)V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(26)
final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final u0 f36299a = new u0();

    private u0() {
    }

    @JvmStatic
    public static final void a(@qd.l StaticLayout.Builder builder, int i10) {
        builder.setJustificationMode(i10);
    }
}