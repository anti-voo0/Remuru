package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FocusProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/focus/c;", "Landroidx/compose/ui/focus/i;", "Landroidx/compose/ui/focus/h;", "requestedFocusDirection", "<init>", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "a", "()V", "I", "c", "()I", "", "value", "b", "Z", "d", "()Z", "isCanceled", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f32028c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f32030b;

    public /* synthetic */ c(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    @Override // androidx.compose.ui.focus.i
    public void a() {
        this.f32030b = true;
    }

    @Override // androidx.compose.ui.focus.i
    public int c() {
        return this.f32029a;
    }

    public final boolean d() {
        return this.f32030b;
    }

    private c(int i10) {
        this.f32029a = i10;
    }
}