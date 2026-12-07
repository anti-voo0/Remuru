package androidx.compose.ui;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Alignment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/j;", "Landroidx/compose/ui/e;", "Landroidx/compose/ui/e$b;", "horizontal", "Landroidx/compose/ui/e$c;", "vertical", "<init>", "(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)V", "Landroidx/compose/ui/unit/v;", "size", "space", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/r;", "a", "(JJLandroidx/compose/ui/unit/x;)J", "b", "Landroidx/compose/ui/e$b;", "c", "Landroidx/compose/ui/e$c;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/CombinedAlignment\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,284:1\n54#2:285\n59#2:287\n85#3:286\n90#3:288\n80#3:290\n32#4:289\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/CombinedAlignment\n*L\n115#1:285\n116#1:287\n115#1:286\n116#1:288\n117#1:290\n117#1:289\n*E\n"})
final class j implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e.b f34015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e.c f34016c;

    public j(@qd.l e.b bVar, @qd.l e.c cVar) {
        this.f34015b = bVar;
        this.f34016c = cVar;
    }

    @Override // androidx.compose.ui.e
    public long a(long j10, long j11, @qd.l androidx.compose.ui.unit.x xVar) {
        return (((long) this.f34015b.a((int) (j10 >> 32), (int) (j11 >> 32), xVar)) << 32) | (((long) this.f34016c.a((int) (j10 & 4294967295L), (int) (j11 & 4294967295L))) & 4294967295L);
    }
}