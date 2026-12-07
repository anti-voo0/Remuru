package androidx.compose.ui.autofill;

import android.view.ViewStructure;
import androidx.annotation.x0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutofillUtils.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/autofill/o;", "", "<init>", "()V", "Landroid/view/ViewStructure;", "structure", "", "length", "", "a", "(Landroid/view/ViewStructure;I)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@x0(28)
@y0(parameters = 1)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final o f31736a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31737b = 0;

    private o() {
    }

    @x0(28)
    public final void a(@qd.l ViewStructure viewStructure, int i10) {
        viewStructure.setMaxTextLength(i10);
    }
}