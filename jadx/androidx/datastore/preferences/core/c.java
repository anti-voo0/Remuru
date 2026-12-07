package androidx.datastore.preferences.core;

import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PreferenceDataStoreFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/datastore/preferences/core/c;", "", "<init>", "()V", "Lu1/b;", "Landroidx/datastore/preferences/core/d;", "corruptionHandler", "", "Landroidx/datastore/core/c;", "migrations", "Lkotlinx/coroutines/r0;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Landroidx/datastore/core/e;", "c", "(Lu1/b;Ljava/util/List;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;)Landroidx/datastore/core/e;", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final c f44734a = new c();

    /* JADX INFO: compiled from: PreferenceDataStoreFactory.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Ljava/io/File;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<File> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<File> f44735b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function0<? extends File> function0) {
            super(0);
            this.f44735b = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            File fileInvoke = this.f44735b.invoke();
            String strF0 = FilesKt.f0(fileInvoke);
            h hVar = h.f44742a;
            if (strF0.equals(hVar.c())) {
                return fileInvoke;
            }
            throw new IllegalStateException(("File extension for file: " + fileInvoke + " does not match required extension for Preferences file: " + hVar.c()).toString());
        }
    }

    private c() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static androidx.datastore.core.e e(c cVar, u1.b bVar, List list, r0 r0Var, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = null;
        }
        if ((i10 & 2) != 0) {
            list = EmptyList.f107855a;
        }
        if ((i10 & 4) != 0) {
            j1 j1Var = j1.f110513a;
            kotlinx.coroutines.scheduling.c cVar2 = kotlinx.coroutines.scheduling.c.f110636d;
            a0 a0VarC = m3.c(null, 1, null);
            cVar2.getClass();
            r0Var = s0.a(CoroutineContext.Element.DefaultImpls.d(cVar2, a0VarC));
        }
        return cVar.c(bVar, list, r0Var, function0);
    }

    @JvmOverloads
    @l
    public final androidx.datastore.core.e<d> a(@l Function0<? extends File> produceFile) {
        Intrinsics.p(produceFile, "produceFile");
        return e(this, null, null, null, produceFile, 7, null);
    }

    @JvmOverloads
    @l
    public final androidx.datastore.core.e<d> b(@m u1.b<d> bVar, @l List<? extends androidx.datastore.core.c<d>> migrations, @l Function0<? extends File> produceFile) {
        Intrinsics.p(migrations, "migrations");
        Intrinsics.p(produceFile, "produceFile");
        return e(this, bVar, migrations, null, produceFile, 4, null);
    }

    @JvmOverloads
    @l
    public final androidx.datastore.core.e<d> c(@m u1.b<d> bVar, @l List<? extends androidx.datastore.core.c<d>> migrations, @l r0 scope, @l Function0<? extends File> produceFile) {
        Intrinsics.p(migrations, "migrations");
        Intrinsics.p(scope, "scope");
        Intrinsics.p(produceFile, "produceFile");
        return new b(androidx.datastore.core.f.f44585a.c(h.f44742a, bVar, migrations, scope, new a(produceFile)));
    }

    @JvmOverloads
    @l
    public final androidx.datastore.core.e<d> d(@m u1.b<d> bVar, @l Function0<? extends File> produceFile) {
        Intrinsics.p(produceFile, "produceFile");
        return e(this, bVar, null, null, produceFile, 6, null);
    }
}