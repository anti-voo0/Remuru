package androidx.navigationevent;

import androidx.camera.camera2.internal.o3;
import androidx.compose.runtime.z2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationEventHistory.kt */
/* JADX INFO: loaded from: classes3.dex */
@z2
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0010¢\u0006\u0004\b\u0007\u0010\tB1\b\u0011\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u001c"}, d2 = {"Landroidx/navigationevent/f;", "", "", "Landroidx/navigationevent/g;", "mergedHistory", "", "currentIndex", "<init>", "(Ljava/util/List;I)V", "()V", "currentInfo", "backInfo", "forwardInfo", "(Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "I", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<g> f59545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f59546b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public f(@qd.l g currentInfo) {
        this(currentInfo, null, null, 6, null);
        Intrinsics.p(currentInfo, "currentInfo");
    }

    public final int a() {
        return this.f59546b;
    }

    @qd.l
    public final List<g> b() {
        return this.f59545a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f59546b == fVar.f59546b && Intrinsics.g(this.f59545a, fVar.f59545a);
    }

    public int hashCode() {
        return this.f59545a.hashCode() + (this.f59546b * 31);
    }

    @qd.l
    public String toString() {
        return "NavigationEventHistory(currentIndex=" + this.f59546b + ", mergedHistory=" + this.f59545a + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public f(@qd.l g currentInfo, @qd.l List<? extends g> backInfo) {
        this(currentInfo, backInfo, null, 4, null);
        Intrinsics.p(currentInfo, "currentInfo");
        Intrinsics.p(backInfo, "backInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private f(List<? extends g> list, int i10) {
        this.f59545a = list;
        this.f59546b = i10;
        if (list.isEmpty() && i10 == -1) {
            return;
        }
        if (!list.isEmpty()) {
            int size = list.size();
            if (i10 >= 0 && i10 < size) {
                return;
            }
        }
        StringBuilder sbA = o3.a("Invalid 'NavigationEventHistory' state:  'currentIndex' must be within the bounds of 'mergedHistory' (or -1 if empty). Received: currentIndex = '", i10, "', bounds = '");
        sbA.append(CollectionsKt.K(list));
        sbA.append("'.");
        throw new IllegalArgumentException(sbA.toString().toString());
    }

    public f() {
        this(EmptyList.f107855a, -1);
    }

    public f(g gVar, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i10 & 2) != 0 ? EmptyList.f107855a : list, (i10 & 4) != 0 ? EmptyList.f107855a : list2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public f(@qd.l g currentInfo, @qd.l List<? extends g> backInfo, @qd.l List<? extends g> forwardInfo) {
        Intrinsics.p(currentInfo, "currentInfo");
        Intrinsics.p(backInfo, "backInfo");
        Intrinsics.p(forwardInfo, "forwardInfo");
        List listJ = CollectionsKt.j();
        CollectionsKt.s0(listJ, backInfo);
        listJ.add(currentInfo);
        CollectionsKt.s0(listJ, forwardInfo);
        this((List<? extends g>) CollectionsKt.b(listJ), backInfo.size());
    }
}