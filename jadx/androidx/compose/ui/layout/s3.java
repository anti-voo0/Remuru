package androidx.compose.ui.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: ValueInsets.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a0\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0080\b¢\u0006\u0004\b\n\u0010\u000b\"\u001a\u0010\u000f\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u001a\u0010\u0011\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/core/graphics/m;", "insets", "Landroidx/compose/ui/layout/r3;", "b", "(Landroidx/core/graphics/m;)J", "", "left", "top", "right", "bottom", "a", "(IIII)J", "J", "d", "()J", "ZeroValueInsets", "c", "UnsetValueInsets", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f34291a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f34292b = -1;

    public static final long a(int i10, int i11, int i12, int i13) {
        return (((long) i11) << 32) | (((long) i10) << 48) | (((long) i12) << 16) | ((long) i13);
    }

    public static final long b(@qd.l androidx.core.graphics.m mVar) {
        return (((long) mVar.f43020a) << 48) | (((long) mVar.f43021b) << 32) | (((long) mVar.f43022c) << 16) | ((long) mVar.f43023d);
    }

    public static final long c() {
        return f34292b;
    }

    public static final long d() {
        return f34291a;
    }
}