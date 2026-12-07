package y2;

import androidx.activity.c1;
import androidx.annotation.l0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ViewModelImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B%\b\u0016\u0012\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u00060\bj\u0002`\t0\u0007\"\u00060\bj\u0002`\t¢\u0006\u0004\b\u0002\u0010\u000bB-\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u00060\bj\u0002`\t0\u0007\"\u00060\bj\u0002`\t¢\u0006\u0004\b\u0002\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\r\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0003J!\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\r\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u000e2\n\u0010\r\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u0016\u0010\u0010J%\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u0017*\u00060\bj\u0002`\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\b\u0012\u00060\bj\u0002`\t0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010\n\u001a\f\u0012\b\u0012\u00060\bj\u0002`\t0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010&¨\u0006("}, d2 = {"Ly2/i;", "", "<init>", "()V", "Lkotlinx/coroutines/r0;", "viewModelScope", "(Lkotlinx/coroutines/r0;)V", "", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeables", "([Ljava/lang/AutoCloseable;)V", "(Lkotlinx/coroutines/r0;[Ljava/lang/AutoCloseable;)V", "closeable", "", "g", "(Ljava/lang/AutoCloseable;)V", "f", "", "key", "e", "(Ljava/lang/String;Ljava/lang/AutoCloseable;)V", "d", "T", "h", "(Ljava/lang/String;)Ljava/lang/AutoCloseable;", "Ly2/f;", "a", "Ly2/f;", "lock", "", "b", "Ljava/util/Map;", "keyToCloseables", "", "c", "Ljava/util/Set;", "", "Z", "isCleared", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewModelImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelImpl.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelImpl\n+ 2 SynchronizedObject.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObjectKt\n+ 3 SynchronizedObject.jvm.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObject_jvmKt\n*L\n1#1,132:1\n38#2:133\n38#2:135\n38#2:137\n38#2:139\n23#3:134\n23#3:136\n23#3:138\n23#3:140\n*S KotlinDebug\n*F\n+ 1 ViewModelImpl.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelImpl\n*L\n80#1:133\n103#1:135\n117#1:137\n122#1:139\n80#1:134\n103#1:136\n117#1:138\n122#1:140\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final f f119813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Map<String, AutoCloseable> f119814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Set<AutoCloseable> f119815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f119816d;

    public i() {
        this.f119813a = new f();
        this.f119814b = new LinkedHashMap();
        this.f119815c = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                c1.a(autoCloseable);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void d(@l AutoCloseable closeable) {
        Intrinsics.p(closeable, "closeable");
        if (this.f119816d) {
            g(closeable);
            return;
        }
        synchronized (this.f119813a) {
            this.f119815c.add(closeable);
            Unit unit = Unit.f107790a;
        }
    }

    public final void e(@l String key, @l AutoCloseable closeable) {
        AutoCloseable autoCloseablePut;
        Intrinsics.p(key, "key");
        Intrinsics.p(closeable, "closeable");
        if (this.f119816d) {
            g(closeable);
            return;
        }
        synchronized (this.f119813a) {
            autoCloseablePut = this.f119814b.put(key, closeable);
        }
        g(autoCloseablePut);
    }

    @l0
    public final void f() {
        if (this.f119816d) {
            return;
        }
        this.f119816d = true;
        synchronized (this.f119813a) {
            try {
                Iterator<AutoCloseable> it = this.f119814b.values().iterator();
                while (it.hasNext()) {
                    g(it.next());
                }
                Iterator<AutoCloseable> it2 = this.f119815c.iterator();
                while (it2.hasNext()) {
                    g(it2.next());
                }
                this.f119815c.clear();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @m
    public final <T extends AutoCloseable> T h(@l String key) {
        T t10;
        Intrinsics.p(key, "key");
        synchronized (this.f119813a) {
            t10 = (T) this.f119814b.get(key);
        }
        return t10;
    }

    public i(@l r0 viewModelScope) {
        Intrinsics.p(viewModelScope, "viewModelScope");
        this.f119813a = new f();
        this.f119814b = new LinkedHashMap();
        this.f119815c = new LinkedHashSet();
        e("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c.a(viewModelScope));
    }

    public i(@l AutoCloseable... closeables) {
        Intrinsics.p(closeables, "closeables");
        this.f119813a = new f();
        this.f119814b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f119815c = linkedHashSet;
        CollectionsKt.u0(linkedHashSet, closeables);
    }

    public i(@l r0 viewModelScope, @l AutoCloseable... closeables) {
        Intrinsics.p(viewModelScope, "viewModelScope");
        Intrinsics.p(closeables, "closeables");
        this.f119813a = new f();
        this.f119814b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f119815c = linkedHashSet;
        e("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c.a(viewModelScope));
        CollectionsKt.u0(linkedHashSet, closeables);
    }
}