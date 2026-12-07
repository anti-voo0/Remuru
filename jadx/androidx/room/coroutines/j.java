package androidx.room.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a9\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lu3/d;", "driver", "", "fileName", "", "preparedStatementCacheSize", "Landroidx/room/coroutines/c;", "c", "(Lu3/d;Ljava/lang/String;I)Landroidx/room/coroutines/c;", "maxNumOfReaders", "maxNumOfWriters", "a", "(Lu3/d;Ljava/lang/String;III)Landroidx/room/coroutines/c;", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class j {
    @qd.l
    public static final c a(@qd.l u3.d driver, @qd.l String fileName, int i10, int i11, int i12) {
        Intrinsics.p(driver, "driver");
        Intrinsics.p(fileName, "fileName");
        return new h(driver, fileName, i10, i11, i12);
    }

    public static /* synthetic */ c b(u3.d dVar, String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            i12 = 25;
        }
        return a(dVar, str, i10, i11, i12);
    }

    @qd.l
    public static final c c(@qd.l u3.d driver, @qd.l String fileName, int i10) {
        Intrinsics.p(driver, "driver");
        Intrinsics.p(fileName, "fileName");
        return new h(driver, fileName, i10);
    }

    public static /* synthetic */ c d(u3.d dVar, String str, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 25;
        }
        return c(dVar, str, i10);
    }
}