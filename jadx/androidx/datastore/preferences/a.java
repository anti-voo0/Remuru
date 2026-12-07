package androidx.datastore.preferences;

import android.content.Context;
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

/* JADX INFO: compiled from: PreferenceDataStoreDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ae\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r0\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022 \b\u0002\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u00070\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "name", "Lu1/b;", "Landroidx/datastore/preferences/core/d;", "corruptionHandler", "Lkotlin/Function1;", "Landroid/content/Context;", "", "Landroidx/datastore/core/c;", "produceMigrations", "Lkotlinx/coroutines/r0;", "scope", "Lkotlin/properties/ReadOnlyProperty;", "Landroidx/datastore/core/e;", "a", "(Ljava/lang/String;Lu1/b;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/r0;)Lkotlin/properties/ReadOnlyProperty;", "datastore-preferences_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: androidx.datastore.preferences.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PreferenceDataStoreDelegate.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/content/Context;", "it", "", "Landroidx/datastore/core/c;", "Landroidx/datastore/preferences/core/d;", "<anonymous>", "(Landroid/content/Context;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    static final class C0388a extends Lambda implements Function1<Context, List<? extends androidx.datastore.core.c<androidx.datastore.preferences.core.d>>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0388a f44718b = new C0388a(1);

        C0388a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<androidx.datastore.core.c<androidx.datastore.preferences.core.d>> invoke(@l Context it) {
            Intrinsics.p(it, "it");
            return EmptyList.f107855a;
        }
    }

    @l
    public static final ReadOnlyProperty<Context, androidx.datastore.core.e<androidx.datastore.preferences.core.d>> a(@l String name, @m u1.b<androidx.datastore.preferences.core.d> bVar, @l Function1<? super Context, ? extends List<? extends androidx.datastore.core.c<androidx.datastore.preferences.core.d>>> produceMigrations, @l r0 scope) {
        Intrinsics.p(name, "name");
        Intrinsics.p(produceMigrations, "produceMigrations");
        Intrinsics.p(scope, "scope");
        return new c(name, bVar, produceMigrations, scope);
    }

    public static ReadOnlyProperty b(String str, u1.b bVar, Function1 function1, r0 r0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            function1 = C0388a.f44718b;
        }
        if ((i10 & 8) != 0) {
            j1 j1Var = j1.f110513a;
            kotlinx.coroutines.scheduling.c cVar = kotlinx.coroutines.scheduling.c.f110636d;
            a0 a0VarC = m3.c(null, 1, null);
            cVar.getClass();
            r0Var = s0.a(CoroutineContext.Element.DefaultImpls.d(cVar, a0VarC));
        }
        return a(str, bVar, function1, r0Var);
    }
}