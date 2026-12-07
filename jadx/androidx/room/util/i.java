package androidx.room.util;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FtsTableInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/room/util/h;", "", "other", "", "a", "(Landroidx/room/util/h;Ljava/lang/Object;)Z", "", "b", "(Landroidx/room/util/h;)I", "", "c", "(Landroidx/room/util/h;)Ljava/lang/String;", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i {
    public static final boolean a(@qd.l h hVar, @qd.m Object obj) {
        Intrinsics.p(hVar, "<this>");
        if (hVar == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar2 = (h) obj;
        if (Intrinsics.g(hVar.f62923a, hVar2.f62923a) && Intrinsics.g(hVar.f62924b, hVar2.f62924b)) {
            return Intrinsics.g(hVar.f62925c, hVar2.f62925c);
        }
        return false;
    }

    public static final int b(@qd.l h hVar) {
        Intrinsics.p(hVar, "<this>");
        return hVar.f62925c.hashCode() + ((hVar.f62924b.hashCode() + (hVar.f62923a.hashCode() * 31)) * 31);
    }

    @qd.l
    public static final String c(@qd.l h hVar) {
        Intrinsics.p(hVar, "<this>");
        return StringsKt.x("\n            |FtsTableInfo {\n            |   name = '" + hVar.f62923a + "',\n            |   columns = {" + x.g(CollectionsKt.v5(hVar.f62924b)) + "\n            |   options = {" + x.g(CollectionsKt.v5(hVar.f62925c)) + "\n            |}\n        ", null, 1, null);
    }
}