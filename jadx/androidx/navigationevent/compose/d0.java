package androidx.navigationevent.compose;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import androidx.navigationevent.g;
import androidx.navigationevent.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationEventState.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B1\b\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\b\u0010\tR+\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\f\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0013\u0010\u0018\"\u0004\b\u0019\u0010\u001aR7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u001c\u0010\u0016R,\u0010\"\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/navigationevent/compose/d0;", "Landroidx/navigationevent/g;", "T", "", "currentInfo", "", "backInfo", "forwardInfo", "<init>", "(Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)V", "Landroidx/navigationevent/j;", "<set-?>", "a", "Landroidx/compose/runtime/e5;", "e", "()Landroidx/navigationevent/j;", "j", "(Landroidx/navigationevent/j;)V", "transitionState", "b", "()Ljava/util/List;", "f", "(Ljava/util/List;)V", "c", "()Landroidx/navigationevent/g;", "g", "(Landroidx/navigationevent/g;)V", "d", "h", "Landroidx/navigationevent/e;", "Landroidx/navigationevent/e;", "()Landroidx/navigationevent/e;", "i", "(Landroidx/navigationevent/e;)V", "sourceHandler", "navigationevent-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationEventState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationEventState.kt\nandroidx/navigationevent/compose/NavigationEventState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,78:1\n85#2:79\n117#2,2:80\n85#2:82\n117#2,2:83\n85#2:85\n117#2,2:86\n85#2:88\n117#2,2:89\n*S KotlinDebug\n*F\n+ 1 NavigationEventState.kt\nandroidx/navigationevent/compose/NavigationEventState\n*L\n53#1:79\n53#1:80,2\n59#1:82\n59#1:83,2\n63#1:85\n63#1:86,2\n67#1:88\n67#1:89,2\n*E\n"})
public final class d0<T extends androidx.navigationevent.g> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f59473f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e5 f59474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5 f59475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e5 f59476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f59477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.navigationevent.e<? extends androidx.navigationevent.g> f59478e;

    public d0(@qd.l T t10, @qd.l List<? extends T> list, @qd.l List<? extends T> list2) {
        this.f59474a = t8.l(j.c.f59570e, null, 2, null);
        this.f59475b = t8.l(list, null, 2, null);
        this.f59476c = t8.l(t10, null, 2, null);
        this.f59477d = t8.l(list2, null, 2, null);
    }

    @qd.l
    public final List<T> a() {
        return (List) this.f59475b.getValue();
    }

    @qd.l
    public final T b() {
        return (T) this.f59476c.getValue();
    }

    @qd.l
    public final List<T> c() {
        return (List) this.f59477d.getValue();
    }

    @qd.m
    public final androidx.navigationevent.e<? extends androidx.navigationevent.g> d() {
        return this.f59478e;
    }

    @qd.l
    public final androidx.navigationevent.j e() {
        return (androidx.navigationevent.j) this.f59474a.getValue();
    }

    public final void f(@qd.l List<? extends T> list) {
        this.f59475b.setValue(list);
    }

    public final void g(@qd.l T t10) {
        this.f59476c.setValue(t10);
    }

    public final void h(@qd.l List<? extends T> list) {
        this.f59477d.setValue(list);
    }

    public final void i(@qd.m androidx.navigationevent.e<? extends androidx.navigationevent.g> eVar) {
        this.f59478e = eVar;
    }

    public final void j(@qd.l androidx.navigationevent.j jVar) {
        this.f59474a.setValue(jVar);
    }

    public d0(androidx.navigationevent.g gVar, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i10 & 2) != 0 ? EmptyList.f107855a : list, (i10 & 4) != 0 ? EmptyList.f107855a : list2);
    }
}