package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: DragAndDrop.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/draganddrop/c;", "", "Landroid/view/DragEvent;", "dragEvent", "<init>", "(Landroid/view/DragEvent;)V", "a", "Landroid/view/DragEvent;", "()Landroid/view/DragEvent;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31849b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final DragEvent f31850a;

    public c(@qd.l DragEvent dragEvent) {
        this.f31850a = dragEvent;
    }

    @qd.l
    public final DragEvent a() {
        return this.f31850a;
    }
}