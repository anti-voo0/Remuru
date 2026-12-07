package androidx.room.util;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lu3/c;", "connection", "", "a", "(Lu3/c;)J", "", "b", "(Lu3/c;)I", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "SQLiteConnectionUtil")
public final class p {
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final long a(@qd.l u3.c connection) throws Exception {
        Intrinsics.p(connection, "connection");
        if (b(connection) == 0) {
            return -1L;
        }
        u3.f fVarF2 = connection.F2("SELECT last_insert_rowid()");
        try {
            fVarF2.y2();
            long j10 = fVarF2.getLong(0);
            androidx.activity.c1.a(fVarF2);
            return j10;
        } finally {
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final int b(@qd.l u3.c connection) throws Exception {
        Intrinsics.p(connection, "connection");
        u3.f fVarF2 = connection.F2("SELECT changes()");
        try {
            fVarF2.y2();
            int i10 = (int) fVarF2.getLong(0);
            androidx.activity.c1.a(fVarF2);
            return i10;
        } finally {
        }
    }
}