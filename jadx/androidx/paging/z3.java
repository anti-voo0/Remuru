package androidx.paging;

import androidx.recyclerview.widget.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlaceholderPaddedListDiffHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/paging/z3;", "", "Landroidx/recyclerview/widget/k$e;", "diff", "", "hasOverlap", "<init>", "(Landroidx/recyclerview/widget/k$e;Z)V", "a", "Landroidx/recyclerview/widget/k$e;", "()Landroidx/recyclerview/widget/k$e;", "b", "Z", "()Z", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k.e f60902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f60903b;

    public z3(@qd.l k.e diff, boolean z10) {
        Intrinsics.p(diff, "diff");
        this.f60902a = diff;
        this.f60903b = z10;
    }

    @qd.l
    public final k.e a() {
        return this.f60902a;
    }

    public final boolean b() {
        return this.f60903b;
    }
}