package androidx.compose.ui.draganddrop;

import android.content.ClipData;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DragAndDrop.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/draganddrop/l;", "", "Landroid/content/ClipData;", "clipData", "localState", "", "flags", "<init>", "(Landroid/content/ClipData;Ljava/lang/Object;I)V", "a", "Landroid/content/ClipData;", "()Landroid/content/ClipData;", "b", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "I", "()I", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f31880d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ClipData f31881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Object f31882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31883c;

    public l(@qd.l ClipData clipData, @qd.m Object obj, int i10) {
        this.f31881a = clipData;
        this.f31882b = obj;
        this.f31883c = i10;
    }

    @qd.l
    public final ClipData a() {
        return this.f31881a;
    }

    public final int b() {
        return this.f31883c;
    }

    @qd.m
    public final Object c() {
        return this.f31882b;
    }

    public /* synthetic */ l(ClipData clipData, Object obj, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(clipData, (i11 & 2) != 0 ? null : obj, (i11 & 4) != 0 ? 0 : i10);
    }
}