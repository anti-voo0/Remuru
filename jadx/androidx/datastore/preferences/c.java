package androidx.datastore.preferences;

import android.content.Context;
import androidx.annotation.b0;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.r0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PreferenceDataStoreDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001BI\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n0\t\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u00022\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R,\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/datastore/preferences/c;", "Lkotlin/properties/ReadOnlyProperty;", "Landroid/content/Context;", "Landroidx/datastore/core/e;", "Landroidx/datastore/preferences/core/d;", "", "name", "Lu1/b;", "corruptionHandler", "Lkotlin/Function1;", "", "Landroidx/datastore/core/c;", "produceMigrations", "Lkotlinx/coroutines/r0;", "scope", "<init>", "(Ljava/lang/String;Lu1/b;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/r0;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "d", "(Landroid/content/Context;Lkotlin/reflect/KProperty;)Landroidx/datastore/core/e;", "a", "Ljava/lang/String;", "b", "Lu1/b;", "c", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/r0;", "", "e", "Ljava/lang/Object;", "lock", "f", "Landroidx/datastore/core/e;", "INSTANCE", "datastore-preferences_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c implements ReadOnlyProperty<Context, androidx.datastore.core.e<androidx.datastore.preferences.core.d>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final String f44719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final u1.b<androidx.datastore.preferences.core.d> f44720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Function1<Context, List<androidx.datastore.core.c<androidx.datastore.preferences.core.d>>> f44721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final r0 f44722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final Object f44723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    @b0("lock")
    private volatile androidx.datastore.core.e<androidx.datastore.preferences.core.d> f44724f;

    /* JADX INFO: compiled from: PreferenceDataStoreDelegate.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Ljava/io/File;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<File> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f44725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f44726c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, c cVar) {
            super(0);
            this.f44725b = context;
            this.f44726c = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            Context applicationContext = this.f44725b;
            Intrinsics.o(applicationContext, "applicationContext");
            return b.a(applicationContext, this.f44726c.f44719a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@l String name, @m u1.b<androidx.datastore.preferences.core.d> bVar, @l Function1<? super Context, ? extends List<? extends androidx.datastore.core.c<androidx.datastore.preferences.core.d>>> produceMigrations, @l r0 scope) {
        Intrinsics.p(name, "name");
        Intrinsics.p(produceMigrations, "produceMigrations");
        Intrinsics.p(scope, "scope");
        this.f44719a = name;
        this.f44720b = bVar;
        this.f44721c = produceMigrations;
        this.f44722d = scope;
        this.f44723e = new Object();
    }

    @Override // kotlin.properties.ReadOnlyProperty
    @l
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public androidx.datastore.core.e<androidx.datastore.preferences.core.d> a(@l Context thisRef, @l KProperty<?> property) {
        androidx.datastore.core.e<androidx.datastore.preferences.core.d> eVar;
        Intrinsics.p(thisRef, "thisRef");
        Intrinsics.p(property, "property");
        androidx.datastore.core.e<androidx.datastore.preferences.core.d> eVar2 = this.f44724f;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (this.f44723e) {
            try {
                if (this.f44724f == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    androidx.datastore.preferences.core.c cVar = androidx.datastore.preferences.core.c.f44734a;
                    u1.b<androidx.datastore.preferences.core.d> bVar = this.f44720b;
                    Function1<Context, List<androidx.datastore.core.c<androidx.datastore.preferences.core.d>>> function1 = this.f44721c;
                    Intrinsics.o(applicationContext, "applicationContext");
                    this.f44724f = cVar.c(bVar, function1.invoke(applicationContext), this.f44722d, new a(applicationContext, this));
                }
                eVar = this.f44724f;
                Intrinsics.m(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }
}