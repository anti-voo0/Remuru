package g4;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: WindowSizeClassSelectors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"", "Lg4/b;", "", "widthDp", "heightDp", "a", "(Ljava/util/Set;FF)Lg4/b;", "", "b", "(Ljava/util/Set;II)Lg4/b;", "c", "window-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "WindowSizeClassSelectors")
@SourceDebugExtension({"SMAP\nWindowSizeClassSelectors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowSizeClassSelectors.kt\nandroidx/window/core/layout/WindowSizeClassSelectors\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1863#2,2:111\n1863#2,2:113\n1863#2,2:115\n1863#2,2:117\n*S KotlinDebug\n*F\n+ 1 WindowSizeClassSelectors.kt\nandroidx/window/core/layout/WindowSizeClassSelectors\n*L\n59#1:111,2\n65#1:113,2\n93#1:115,2\n99#1:117,2\n*E\n"})
public final class c {
    @l
    public static final b a(@l Set<b> set, float f10, float f11) {
        Intrinsics.p(set, "<this>");
        return b(set, (int) f10, (int) f11);
    }

    @l
    public static final b b(@l Set<b> set, int i10, int i11) {
        Intrinsics.p(set, "<this>");
        Set<b> set2 = set;
        int iC = 0;
        for (b bVar : set2) {
            if (bVar.c() <= i10 && bVar.c() > iC) {
                iC = bVar.c();
            }
        }
        b bVar2 = new b(0, 0);
        for (b bVar3 : set2) {
            if (bVar3.c() == iC && bVar3.b() <= i11 && bVar2.b() <= bVar3.b()) {
                bVar2 = bVar3;
            }
        }
        return bVar2;
    }

    @l
    public static final b c(@l Set<b> set, int i10, int i11) {
        Intrinsics.p(set, "<this>");
        Set<b> set2 = set;
        int iB = 0;
        for (b bVar : set2) {
            if (bVar.b() <= i11 && bVar.b() > iB) {
                iB = bVar.b();
            }
        }
        b bVar2 = new b(0, 0);
        for (b bVar3 : set2) {
            if (bVar3.b() == iB && bVar3.c() <= i10 && bVar2.c() <= bVar3.c()) {
                bVar2 = bVar3;
            }
        }
        return bVar2;
    }
}