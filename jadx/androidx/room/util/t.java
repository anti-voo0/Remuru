package androidx.room.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StatementUtil.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"Lu3/f;", "", "name", "", "a", "(Lu3/f;Ljava/lang/String;)I", "b", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/SQLiteStatementUtil")
final /* synthetic */ class t {
    public static final int a(@qd.l u3.f fVar, @qd.l String name) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(name, "name");
        int iA = s.a(fVar, name);
        if (iA >= 0) {
            return iA;
        }
        int iA2 = s.a(fVar, a0.c.a("`", name, '`'));
        if (iA2 >= 0) {
            return iA2;
        }
        return -1;
    }

    private static final int b(u3.f fVar, String str) {
        return -1;
    }
}