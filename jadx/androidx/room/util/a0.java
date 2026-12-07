package androidx.room.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ViewInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/room/util/z;", "", "other", "", "a", "(Landroidx/room/util/z;Ljava/lang/Object;)Z", "", "b", "(Landroidx/room/util/z;)I", "", "c", "(Landroidx/room/util/z;)Ljava/lang/String;", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a0 {
    public static final boolean a(@qd.l z zVar, @qd.m Object obj) {
        Intrinsics.p(zVar, "<this>");
        if (zVar == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar2 = (z) obj;
        if (Intrinsics.g(zVar.f62965a, zVar2.f62965a)) {
            String str = zVar.f62966b;
            if (str != null ? Intrinsics.g(str, zVar2.f62966b) : zVar2.f62966b == null) {
                return true;
            }
        }
        return false;
    }

    public static final int b(@qd.l z zVar) {
        Intrinsics.p(zVar, "<this>");
        int iHashCode = zVar.f62965a.hashCode() * 31;
        String str = zVar.f62966b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @qd.l
    public static final String c(@qd.l z zVar) {
        Intrinsics.p(zVar, "<this>");
        StringBuilder sb2 = new StringBuilder("\n            |ViewInfo {\n            |   name = '");
        sb2.append(zVar.f62965a);
        sb2.append("',\n            |   sql = '");
        return StringsKt.x(android.support.v4.media.c.a(sb2, zVar.f62966b, "'\n            |}\n        "), null, 1, null);
    }
}