package androidx.compose.foundation.text.input.internal.selection;

import android.content.ClipDescription;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.platform.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TextFieldSelectionState.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0010¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/b;", "", "Landroidx/compose/ui/platform/h1;", "clipboard", "<init>", "(Landroidx/compose/ui/platform/h1;)V", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/ui/platform/h1;", "", "b", "Z", "_hasClip", "_hasText", "()Z", "hasText", "hasClip", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14313d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h1 f14314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14316c;

    public b(@qd.l h1 h1Var) {
        this.f14314a = h1Var;
    }

    public final boolean a() {
        return this.f14315b;
    }

    public final boolean b() {
        return this.f14316c;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(@qd.l Continuation<? super Unit> continuation) {
        boolean z10;
        ClipDescription primaryClipDescription;
        boolean zHasPrimaryClip = this.f14314a.a().hasPrimaryClip();
        this.f14315b = zHasPrimaryClip;
        if (!zHasPrimaryClip || (primaryClipDescription = this.f14314a.a().getPrimaryClipDescription()) == null) {
            z10 = false;
        } else {
            z10 = true;
            if (!primaryClipDescription.hasMimeType("text/*")) {
            }
        }
        this.f14316c = z10;
        return Unit.f107790a;
    }
}