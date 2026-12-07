package androidx.room.migration;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: Migration.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/room/migration/c;", "Landroidx/room/migration/b;", "", "startVersion", "endVersion", "Lkotlin/Function1;", "Lv3/d;", "", "migrateCallback", "<init>", "(IILkotlin/jvm/functions/Function1;)V", "db", "b", "(Lv3/d;)V", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class c extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Function1<v3.d, Unit> f62468c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(int i10, int i11, @l Function1<? super v3.d, Unit> migrateCallback) {
        super(i10, i11);
        Intrinsics.p(migrateCallback, "migrateCallback");
        this.f62468c = migrateCallback;
    }

    @Override // androidx.room.migration.b
    public void b(@l v3.d db2) {
        Intrinsics.p(db2, "db");
        this.f62468c.invoke(db2);
    }

    @l
    public final Function1<v3.d, Unit> c() {
        return this.f62468c;
    }
}