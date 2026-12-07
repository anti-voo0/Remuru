package androidx.activity.result;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityResultLauncher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00040\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/activity/result/i;", "Ljava/lang/Void;", "Landroidx/core/app/g;", "options", "", "a", "(Landroidx/activity/result/i;Landroidx/core/app/g;)V", "c", "activity"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j {
    public static final void a(@qd.l i<Void> iVar, @qd.m androidx.core.app.g gVar) {
        Intrinsics.p(iVar, "<this>");
        iVar.c(null, gVar);
    }

    public static /* synthetic */ void b(i iVar, androidx.core.app.g gVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = null;
        }
        a(iVar, gVar);
    }

    @JvmName(name = "launchUnit")
    public static final void c(@qd.l i<Unit> iVar, @qd.m androidx.core.app.g gVar) {
        Intrinsics.p(iVar, "<this>");
        iVar.c(Unit.f107790a, gVar);
    }

    public static /* synthetic */ void d(i iVar, androidx.core.app.g gVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = null;
        }
        c(iVar, gVar);
    }
}