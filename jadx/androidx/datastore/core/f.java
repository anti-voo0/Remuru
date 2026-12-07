package androidx.datastore.core;

import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: DataStoreFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ji\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/datastore/core/f;", "", "<init>", "()V", "T", "Landroidx/datastore/core/j;", "serializer", "Lu1/b;", "corruptionHandler", "", "Landroidx/datastore/core/c;", "migrations", "Lkotlinx/coroutines/r0;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Landroidx/datastore/core/e;", "c", "(Landroidx/datastore/core/j;Lu1/b;Ljava/util/List;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;)Landroidx/datastore/core/e;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f f44585a = new f();

    private f() {
    }

    public static e e(f fVar, j jVar, u1.b bVar, List list, r0 r0Var, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            list = EmptyList.f107855a;
        }
        if ((i10 & 8) != 0) {
            j1 j1Var = j1.f110513a;
            kotlinx.coroutines.scheduling.c cVar = kotlinx.coroutines.scheduling.c.f110636d;
            a0 a0VarC = m3.c(null, 1, null);
            cVar.getClass();
            r0Var = s0.a(CoroutineContext.Element.DefaultImpls.d(cVar, a0VarC));
        }
        return fVar.c(jVar, bVar, list, r0Var, function0);
    }

    @JvmOverloads
    @qd.l
    public final <T> e<T> a(@qd.l j<T> serializer, @qd.l Function0<? extends File> produceFile) {
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(produceFile, "produceFile");
        return e(this, serializer, null, null, null, produceFile, 14, null);
    }

    @JvmOverloads
    @qd.l
    public final <T> e<T> b(@qd.l j<T> serializer, @qd.m u1.b<T> bVar, @qd.l List<? extends c<T>> migrations, @qd.l Function0<? extends File> produceFile) {
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(migrations, "migrations");
        Intrinsics.p(produceFile, "produceFile");
        return e(this, serializer, bVar, migrations, null, produceFile, 8, null);
    }

    @JvmOverloads
    @qd.l
    public final <T> e<T> c(@qd.l j<T> serializer, @qd.m u1.b<T> bVar, @qd.l List<? extends c<T>> migrations, @qd.l r0 scope, @qd.l Function0<? extends File> produceFile) {
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(migrations, "migrations");
        Intrinsics.p(scope, "scope");
        Intrinsics.p(produceFile, "produceFile");
        if (bVar == null) {
            bVar = (u1.b<T>) new u1.a();
        }
        return new l(produceFile, serializer, CollectionsKt.l(d.f44567a.b(migrations)), bVar, scope);
    }

    @JvmOverloads
    @qd.l
    public final <T> e<T> d(@qd.l j<T> serializer, @qd.m u1.b<T> bVar, @qd.l Function0<? extends File> produceFile) {
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(produceFile, "produceFile");
        return e(this, serializer, bVar, null, null, produceFile, 12, null);
    }
}