package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: EditorInfo.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/input/internal/u1;", "", "<init>", "()V", "Landroid/view/inputmethod/EditorInfo;", "editorInfo", "", "a", "(Landroid/view/inputmethod/EditorInfo;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(34)
final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final u1 f14461a = new u1();

    private u1() {
    }

    public final void a(@qd.l EditorInfo editorInfo) {
        t1.a(editorInfo, CollectionsKt.Q(l1.a(), p1.a(), m1.a(), n1.a(), q1.a(), r1.a(), s1.a()));
        o1.a(editorInfo, SetsKt.u(l1.a(), p1.a(), m1.a(), n1.a()));
    }
}