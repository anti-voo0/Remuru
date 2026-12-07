package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/semantics/e;", "", "", "rowIndex", "rowSpan", "columnIndex", "columnSpan", "<init>", "(IIII)V", "a", "I", "c", "()I", "b", "d", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35901e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35905d;

    public e(int i10, int i11, int i12, int i13) {
        this.f35902a = i10;
        this.f35903b = i11;
        this.f35904c = i12;
        this.f35905d = i13;
    }

    public final int a() {
        return this.f35904c;
    }

    public final int b() {
        return this.f35905d;
    }

    public final int c() {
        return this.f35902a;
    }

    public final int d() {
        return this.f35903b;
    }
}