package androidx.paging;

import android.os.Build;
import android.util.Log;
import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PagingLogger.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/paging/t3;", "", "<init>", "()V", "", "level", "", "a", "(I)Z", "", "message", "", "tr", "", "b", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final t3 f60761a = new t3();

    private t3() {
    }

    public static /* synthetic */ void c(t3 t3Var, int i10, String str, Throwable th, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            th = null;
        }
        t3Var.b(i10, str, th);
    }

    public final boolean a(int i10) {
        return Build.ID != null && Log.isLoggable("Paging", i10);
    }

    public final void b(int i10, @qd.l String message, @qd.m Throwable th) {
        Intrinsics.p(message, "message");
        if (i10 != 2 && i10 != 3) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.y4.a("debug level ", i10, " is requested but Paging only supports default logging for level 2 (VERBOSE) or level 3 (DEBUG)"));
        }
    }
}