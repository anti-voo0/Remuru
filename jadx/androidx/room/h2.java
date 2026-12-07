package androidx.room;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoomRawQuery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/room/h2;", "", "", "sql", "Lkotlin/Function1;", "Lu3/f;", "", "onBindStatement", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "e", "()Lkotlin/jvm/functions/Function1;", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function1;", "bindingFunction", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f62338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<u3.f, Unit> f62339b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public h2(@qd.l String sql) {
        this(sql, null, 2, 0 == true ? 1 : 0);
        Intrinsics.p(sql, "sql");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(u3.f it) {
        Intrinsics.p(it, "it");
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Function1 function1, u3.f it) {
        Intrinsics.p(it, "it");
        function1.invoke(new h(it));
        return Unit.f107790a;
    }

    @qd.l
    public final Function1<u3.f, Unit> e() {
        return this.f62339b;
    }

    @qd.l
    public final String f() {
        return this.f62338a;
    }

    @JvmOverloads
    public h2(@qd.l String sql, @qd.l final Function1<? super u3.f, Unit> onBindStatement) {
        Intrinsics.p(sql, "sql");
        Intrinsics.p(onBindStatement, "onBindStatement");
        this.f62338a = sql;
        this.f62339b = new Function1() { // from class: androidx.room.f2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h2.d(onBindStatement, (u3.f) obj);
            }
        };
    }

    public /* synthetic */ h2(String str, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? new g2() : function1);
    }
}