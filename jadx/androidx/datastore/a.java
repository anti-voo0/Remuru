package androidx.datastore;

import android.content.Context;
import androidx.datastore.core.e;
import androidx.datastore.core.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.properties.ReadOnlyProperty;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: DataStoreDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ay\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052 \b\u0002\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t0\u00072\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"T", "", "fileName", "Landroidx/datastore/core/j;", "serializer", "Lu1/b;", "corruptionHandler", "Lkotlin/Function1;", "Landroid/content/Context;", "", "Landroidx/datastore/core/c;", "produceMigrations", "Lkotlinx/coroutines/r0;", "scope", "Lkotlin/properties/ReadOnlyProperty;", "Landroidx/datastore/core/e;", "a", "(Ljava/lang/String;Landroidx/datastore/core/j;Lu1/b;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/r0;)Lkotlin/properties/ReadOnlyProperty;", "datastore_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: androidx.datastore.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DataStoreDelegate.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroid/content/Context;", "it", "", "Landroidx/datastore/core/c;", "<anonymous>", "(Landroid/content/Context;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    static final class C0381a extends Lambda implements Function1<Context, List<? extends androidx.datastore.core.c<Object>>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0381a f44555b = new C0381a(1);

        C0381a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<androidx.datastore.core.c<Object>> invoke(@l Context it) {
            Intrinsics.p(it, "it");
            return EmptyList.f107855a;
        }
    }

    @l
    public static final <T> ReadOnlyProperty<Context, e<T>> a(@l String fileName, @l j<T> serializer, @m u1.b<T> bVar, @l Function1<? super Context, ? extends List<? extends androidx.datastore.core.c<T>>> produceMigrations, @l r0 scope) {
        Intrinsics.p(fileName, "fileName");
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(produceMigrations, "produceMigrations");
        Intrinsics.p(scope, "scope");
        return new c(fileName, serializer, bVar, produceMigrations, scope);
    }

    public static ReadOnlyProperty b(String str, j jVar, u1.b bVar, Function1 function1, r0 r0Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bVar = null;
        }
        if ((i10 & 8) != 0) {
            function1 = C0381a.f44555b;
        }
        if ((i10 & 16) != 0) {
            j1 j1Var = j1.f110513a;
            kotlinx.coroutines.scheduling.c cVar = kotlinx.coroutines.scheduling.c.f110636d;
            a0 a0VarC = m3.c(null, 1, null);
            cVar.getClass();
            r0Var = s0.a(CoroutineContext.Element.DefaultImpls.d(cVar, a0VarC));
        }
        return a(str, jVar, bVar, function1, r0Var);
    }
}