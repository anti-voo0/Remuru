package androidx.room;

import androidx.annotation.c1;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EntityDeleteOrUpdateAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0014\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/room/x;", "T", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "Lu3/f;", "statement", "entity", "", "a", "(Lu3/f;Ljava/lang/Object;)V", "Lu3/c;", "connection", "", "c", "(Lu3/c;Ljava/lang/Object;)I", "", "entities", "d", "(Lu3/c;Ljava/lang/Iterable;)I", "", "e", "(Lu3/c;[Ljava/lang/Object;)I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class x<T> {
    protected abstract void a(@qd.l u3.f fVar, T t10);

    @qd.l
    protected abstract String b();

    public final int c(@qd.l u3.c connection, @qd.m T t10) throws Exception {
        Intrinsics.p(connection, "connection");
        if (t10 == null) {
            return 0;
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            a(fVarF2, t10);
            fVarF2.y2();
            androidx.activity.c1.a(fVarF2);
            return androidx.room.util.p.b(connection);
        } finally {
        }
    }

    public final int d(@qd.l u3.c connection, @qd.m Iterable<? extends T> iterable) {
        Intrinsics.p(connection, "connection");
        int iB = 0;
        if (iterable == null) {
            return 0;
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            for (T t10 : iterable) {
                if (t10 != null) {
                    a(fVarF2, t10);
                    fVarF2.y2();
                    fVarF2.reset();
                    iB += androidx.room.util.p.b(connection);
                }
            }
            Unit unit = Unit.f107790a;
            AutoCloseableKt.c(fVarF2, null);
            return iB;
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int e(@qd.l u3.c connection, @qd.m T[] tArr) {
        Intrinsics.p(connection, "connection");
        int iB = 0;
        if (tArr == null) {
            return 0;
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            Iterator itA = ArrayIteratorKt.a(tArr);
            while (itA.hasNext()) {
                Object next = itA.next();
                if (next != null) {
                    a(fVarF2, next);
                    fVarF2.y2();
                    fVarF2.reset();
                    iB += androidx.room.util.p.b(connection);
                }
            }
            Unit unit = Unit.f107790a;
            AutoCloseableKt.c(fVarF2, null);
            return iB;
        } finally {
        }
    }
}