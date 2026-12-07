package androidx.room.paging;

import android.database.Cursor;
import androidx.annotation.c1;
import androidx.paging.w3;
import androidx.paging.y3;
import androidx.room.h2;
import androidx.room.j2;
import androidx.room.u1;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: LimitOffsetPagingSource.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0004\b\f\u0010\rB-\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u000e\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0004\b\f\u0010\u000fB-\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0004\b\f\u0010\u0012J*\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001f\u0010 J&\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0004H\u0094@¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0011\u0010\"\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Landroidx/room/paging/f;", "", "Value", "Landroidx/paging/w3;", "", "Landroidx/room/h2;", "sourceQuery", "Landroidx/room/u1;", "db", "", "", "tables", "<init>", "(Landroidx/room/h2;Landroidx/room/u1;[Ljava/lang/String;)V", "Landroidx/room/j2;", "(Landroidx/room/j2;Landroidx/room/u1;[Ljava/lang/String;)V", "Lv3/g;", "supportSQLiteQuery", "(Lv3/g;Landroidx/room/u1;[Ljava/lang/String;)V", "Landroidx/paging/w3$a;", "params", "Landroidx/paging/w3$b;", "j", "(Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/y3;", "state", "t", "(Landroidx/paging/y3;)Ljava/lang/Integer;", "Landroid/database/Cursor;", "cursor", "", "o", "(Landroid/database/Cursor;)Ljava/util/List;", "limitOffsetQuery", "itemCount", "n", "(Landroidx/room/h2;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Landroidx/room/h2;", "u", "()Landroidx/room/h2;", "c", "Landroidx/room/u1;", "r", "()Landroidx/room/u1;", "Landroidx/room/paging/b;", "d", "Landroidx/room/paging/b;", "implementation", "s", "()I", "", "e", "()Z", "jumpingSupported", "room-paging"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class f<Value> extends w3<Integer, Value> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final h2 f62559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final u1 f62560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final b<Value> f62561d;

    /* JADX INFO: compiled from: LimitOffsetPagingSource.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function3<h2, Integer, Continuation<? super List<? extends Value>>, Object>, SuspendFunction {
        a(Object obj) {
            super(3, obj, f.class, "convertRows", "convertRows(Landroidx/room/RoomRawQuery;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object i(h2 h2Var, int i10, Continuation<? super List<? extends Value>> continuation) {
            return ((f) this.receiver).n(h2Var, i10, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(h2 h2Var, Integer num, Object obj) {
            return i(h2Var, num.intValue(), (Continuation) obj);
        }
    }

    public f(@l h2 sourceQuery, @l u1 db2, @l String... tables) {
        Intrinsics.p(sourceQuery, "sourceQuery");
        Intrinsics.p(db2, "db");
        Intrinsics.p(tables, "tables");
        this.f62559b = sourceQuery;
        this.f62560c = db2;
        this.f62561d = new b<>(tables, this, new a(this));
    }

    public static /* synthetic */ List m(h2 h2Var, f fVar, int i10, u3.c cVar) {
        p(h2Var, fVar, i10, cVar);
        throw null;
    }

    private static final List p(h2 h2Var, f fVar, int i10, u3.c connection) {
        Intrinsics.p(connection, "connection");
        u3.f fVarF2 = connection.F2(h2Var.f());
        try {
            h2Var.e().invoke(fVarF2);
            fVar.o(new h(fVarF2, i10));
            throw null;
        } finally {
        }
    }

    static /* synthetic */ <Value> Object q(final f<Value> fVar, final h2 h2Var, final int i10, Continuation<? super List<? extends Value>> continuation) {
        return androidx.room.util.c.j(((f) fVar).f62560c, true, false, new Function1() { // from class: androidx.room.paging.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                f.m(h2Var, fVar, i10, (u3.c) obj);
                throw null;
            }
        }, continuation);
    }

    @Override // androidx.paging.w3
    public boolean e() {
        return true;
    }

    @Override // androidx.paging.w3
    @m
    public Object j(@l w3.a<Integer> aVar, @l Continuation<? super w3.b<Integer, Value>> continuation) {
        return this.f62561d.n(aVar, continuation);
    }

    @m
    protected Object n(@l h2 h2Var, int i10, @l Continuation<? super List<? extends Value>> continuation) {
        return q(this, h2Var, i10, continuation);
    }

    @l
    protected List<Value> o(@l Cursor cursor) {
        Intrinsics.p(cursor, "cursor");
        throw new NotImplementedError("Unexpected call to a function with no implementation that Room is suppose to generate. Please file a bug at: https://issuetracker.google.com/issues/new?component=413107&template=1096568.");
    }

    @l
    public final u1 r() {
        return this.f62560c;
    }

    public final int s() {
        return this.f62561d.l().get();
    }

    @Override // androidx.paging.w3
    @m
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer g(@l y3<Integer, Value> state) {
        Intrinsics.p(state, "state");
        return androidx.room.paging.util.a.a(state);
    }

    @l
    public final h2 u() {
        return this.f62559b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@l j2 sourceQuery, @l u1 db2, @l String... tables) {
        this(sourceQuery.v(), db2, (String[]) Arrays.copyOf(tables, tables.length));
        Intrinsics.p(sourceQuery, "sourceQuery");
        Intrinsics.p(db2, "db");
        Intrinsics.p(tables, "tables");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@l v3.g supportSQLiteQuery, @l u1 db2, @l String... tables) {
        this(j2.f62379i.b(supportSQLiteQuery).v(), db2, (String[]) Arrays.copyOf(tables, tables.length));
        Intrinsics.p(supportSQLiteQuery, "supportSQLiteQuery");
        Intrinsics.p(db2, "db");
        Intrinsics.p(tables, "tables");
    }
}