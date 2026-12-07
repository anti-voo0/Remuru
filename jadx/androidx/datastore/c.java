package androidx.datastore;

import android.content.Context;
import androidx.annotation.b0;
import androidx.datastore.core.e;
import androidx.datastore.core.f;
import androidx.datastore.core.j;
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

/* JADX INFO: compiled from: DataStoreDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0002BW\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\u0012\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0013\u001a\u00020\u00032\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR,\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/datastore/c;", "T", "Lkotlin/properties/ReadOnlyProperty;", "Landroid/content/Context;", "Landroidx/datastore/core/e;", "", "fileName", "Landroidx/datastore/core/j;", "serializer", "Lu1/b;", "corruptionHandler", "Lkotlin/Function1;", "", "Landroidx/datastore/core/c;", "produceMigrations", "Lkotlinx/coroutines/r0;", "scope", "<init>", "(Ljava/lang/String;Landroidx/datastore/core/j;Lu1/b;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/r0;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "d", "(Landroid/content/Context;Lkotlin/reflect/KProperty;)Landroidx/datastore/core/e;", "a", "Ljava/lang/String;", "b", "Landroidx/datastore/core/j;", "c", "Lu1/b;", "Lkotlin/jvm/functions/Function1;", "e", "Lkotlinx/coroutines/r0;", "", "f", "Ljava/lang/Object;", "lock", "g", "Landroidx/datastore/core/e;", "INSTANCE", "datastore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c<T> implements ReadOnlyProperty<Context, e<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final String f44556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final j<T> f44557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final u1.b<T> f44558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final Function1<Context, List<androidx.datastore.core.c<T>>> f44559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final r0 f44560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final Object f44561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    @b0("lock")
    private volatile e<T> f44562g;

    /* JADX INFO: compiled from: DataStoreDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "T"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function0<File> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f44563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c<T> f44564c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, c<T> cVar) {
            super(0);
            this.f44563b = context;
            this.f44564c = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            Context applicationContext = this.f44563b;
            Intrinsics.o(applicationContext, "applicationContext");
            return b.a(applicationContext, ((c) this.f44564c).f44556a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@l String fileName, @l j<T> serializer, @m u1.b<T> bVar, @l Function1<? super Context, ? extends List<? extends androidx.datastore.core.c<T>>> produceMigrations, @l r0 scope) {
        Intrinsics.p(fileName, "fileName");
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(produceMigrations, "produceMigrations");
        Intrinsics.p(scope, "scope");
        this.f44556a = fileName;
        this.f44557b = serializer;
        this.f44558c = bVar;
        this.f44559d = produceMigrations;
        this.f44560e = scope;
        this.f44561f = new Object();
    }

    @Override // kotlin.properties.ReadOnlyProperty
    @l
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e<T> a(@l Context thisRef, @l KProperty<?> property) {
        e<T> eVar;
        Intrinsics.p(thisRef, "thisRef");
        Intrinsics.p(property, "property");
        e<T> eVar2 = this.f44562g;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (this.f44561f) {
            try {
                if (this.f44562g == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    j<T> jVar = this.f44557b;
                    u1.b<T> bVar = this.f44558c;
                    Function1<Context, List<androidx.datastore.core.c<T>>> function1 = this.f44559d;
                    Intrinsics.o(applicationContext, "applicationContext");
                    this.f44562g = f.f44585a.c(jVar, bVar, function1.invoke(applicationContext), this.f44560e, new a(applicationContext, this));
                }
                eVar = this.f44562g;
                Intrinsics.m(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }
}