package androidx.datastore.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.datastore.preferences.core.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SharedPreferencesMigration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a3\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a4\u0010\u0013\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a<\u0010\u0017\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00152\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\" \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lkotlin/Function0;", "Landroid/content/SharedPreferences;", "produceSharedPreferences", "", "", "keysToMigrate", "Landroidx/datastore/migrations/a;", "Landroidx/datastore/preferences/core/d;", "d", "(Lkotlin/jvm/functions/Function0;Ljava/util/Set;)Landroidx/datastore/migrations/a;", "Landroid/content/Context;", "context", "sharedPreferencesName", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;)Landroidx/datastore/migrations/a;", "Lkotlin/Function3;", "Landroidx/datastore/migrations/c;", "Lkotlin/coroutines/Continuation;", "", "h", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/Function2;", "", "i", "(Ljava/util/Set;)Lkotlin/jvm/functions/Function2;", "a", "Ljava/util/Set;", "g", "()Ljava/util/Set;", "MIGRATE_ALL_KEYS", "datastore-preferences_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final Set<String> f44748a = new LinkedHashSet();

    /* JADX INFO: compiled from: SharedPreferencesMigration.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/datastore/migrations/c;", "sharedPrefs", "Landroidx/datastore/preferences/core/d;", "currentData", "<anonymous>", "(Landroidx/datastore/migrations/c;Landroidx/datastore/preferences/core/d;)Landroidx/datastore/preferences/core/d;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", f = "SharedPreferencesMigration.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function3<androidx.datastore.migrations.c, androidx.datastore.preferences.core.d, Continuation<? super androidx.datastore.preferences.core.d>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f44750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f44751c;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f44749a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            androidx.datastore.migrations.c cVar = (androidx.datastore.migrations.c) this.f44750b;
            androidx.datastore.preferences.core.d dVar = (androidx.datastore.preferences.core.d) this.f44751c;
            Set setKeySet = dVar.a().keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((d.a) it.next()).a());
            }
            Map mapC = cVar.c();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) mapC).entrySet()) {
                if (!arrayList.contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            androidx.datastore.preferences.core.a aVarD = dVar.d();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Boolean) {
                    aVarD.p(androidx.datastore.preferences.core.f.a(str), value);
                } else if (value instanceof Float) {
                    aVarD.p(androidx.datastore.preferences.core.f.c(str), value);
                } else if (value instanceof Integer) {
                    aVarD.p(androidx.datastore.preferences.core.f.d(str), value);
                } else if (value instanceof Long) {
                    aVarD.p(androidx.datastore.preferences.core.f.e(str), value);
                } else if (value instanceof String) {
                    aVarD.p(androidx.datastore.preferences.core.f.f(str), value);
                } else if (value instanceof Set) {
                    d.a aVarG = androidx.datastore.preferences.core.f.g(str);
                    if (value == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    }
                    aVarD.p(aVarG, (Set) value);
                } else {
                    continue;
                }
            }
            return aVarD.e();
        }

        @Override // kotlin.jvm.functions.Function3
        @m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(@l androidx.datastore.migrations.c cVar, @l androidx.datastore.preferences.core.d dVar, @m Continuation<? super androidx.datastore.preferences.core.d> continuation) {
            a aVar = new a(3, continuation);
            aVar.f44750b = cVar;
            aVar.f44751c = dVar;
            return aVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesMigration.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/d;", "prefs", "", "<anonymous>", "(Landroidx/datastore/preferences/core/d;)Z"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", f = "SharedPreferencesMigration.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<androidx.datastore.preferences.core.d, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f44753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Set<String> f44754c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set<String> set, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f44754c = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @l
        public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
            b bVar = new b(this.f44754c, continuation);
            bVar.f44753b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f44752a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            Set setKeySet = ((androidx.datastore.preferences.core.d) this.f44753b).a().keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((d.a) it.next()).a());
            }
            boolean z10 = true;
            if (this.f44754c != g.g()) {
                Set<String> set = this.f44754c;
                if ((set instanceof Collection) && set.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator<T> it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                            break;
                        }
                    }
                    z10 = false;
                }
            }
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        @m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@l androidx.datastore.preferences.core.d dVar, @m Continuation<? super Boolean> continuation) {
            return ((b) create(dVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @JvmOverloads
    @l
    public static final androidx.datastore.migrations.a<androidx.datastore.preferences.core.d> a(@l Context context, @l String sharedPreferencesName) {
        Intrinsics.p(context, "context");
        Intrinsics.p(sharedPreferencesName, "sharedPreferencesName");
        return e(context, sharedPreferencesName, null, 4, null);
    }

    @JvmOverloads
    @l
    public static final androidx.datastore.migrations.a<androidx.datastore.preferences.core.d> b(@l Context context, @l String sharedPreferencesName, @l Set<String> keysToMigrate) {
        Intrinsics.p(context, "context");
        Intrinsics.p(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.p(keysToMigrate, "keysToMigrate");
        return keysToMigrate == f44748a ? new androidx.datastore.migrations.a<>(context, sharedPreferencesName, null, i(keysToMigrate), h(), 4, null) : new androidx.datastore.migrations.a<>(context, sharedPreferencesName, keysToMigrate, i(keysToMigrate), h());
    }

    @JvmOverloads
    @l
    public static final androidx.datastore.migrations.a<androidx.datastore.preferences.core.d> c(@l Function0<? extends SharedPreferences> produceSharedPreferences) {
        Intrinsics.p(produceSharedPreferences, "produceSharedPreferences");
        return f(produceSharedPreferences, null, 2, null);
    }

    @JvmOverloads
    @l
    public static final androidx.datastore.migrations.a<androidx.datastore.preferences.core.d> d(@l Function0<? extends SharedPreferences> produceSharedPreferences, @l Set<String> keysToMigrate) {
        Intrinsics.p(produceSharedPreferences, "produceSharedPreferences");
        Intrinsics.p(keysToMigrate, "keysToMigrate");
        return keysToMigrate == f44748a ? new androidx.datastore.migrations.a<>(produceSharedPreferences, (Set) null, i(keysToMigrate), h(), 2, (DefaultConstructorMarker) null) : new androidx.datastore.migrations.a<>(produceSharedPreferences, keysToMigrate, i(keysToMigrate), h());
    }

    public static /* synthetic */ androidx.datastore.migrations.a e(Context context, String str, Set set, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            set = f44748a;
        }
        return b(context, str, set);
    }

    public static /* synthetic */ androidx.datastore.migrations.a f(Function0 function0, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            set = f44748a;
        }
        return d(function0, set);
    }

    @l
    public static final Set<String> g() {
        return f44748a;
    }

    private static final Function3<androidx.datastore.migrations.c, androidx.datastore.preferences.core.d, Continuation<? super androidx.datastore.preferences.core.d>, Object> h() {
        return new a(3, null);
    }

    private static final Function2<androidx.datastore.preferences.core.d, Continuation<? super Boolean>, Object> i(Set<String> set) {
        return new b(set, null);
    }
}