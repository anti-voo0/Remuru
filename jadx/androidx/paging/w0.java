package androidx.paging;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InvalidateCallbackTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B-\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR$\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00078\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\u0015\u0010\u0013¨\u0006 "}, d2 = {"Landroidx/paging/w0;", "T", "", "Lkotlin/Function1;", "", "callbackInvoker", "Lkotlin/Function0;", "", "invalidGetter", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "a", "()I", "callback", "d", "(Ljava/lang/Object;)V", "e", "c", "()Z", "Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "Lh3/e;", "Lh3/e;", "lock", "", "Ljava/util/List;", "callbacks", "value", "Z", "invalid", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInvalidateCallbackTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidateCallbackTracker.kt\nandroidx/paging/InvalidateCallbackTracker\n+ 2 SynchronizedLock.kt\nandroidx/paging/internal/SynchronizedLockKt\n+ 3 SynchronizedLock.jvmAndAndroid.kt\nandroidx/paging/internal/SynchronizedLock\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n40#2:84\n40#2:86\n40#2:88\n22#3:85\n22#3:87\n22#3:89\n1#4:90\n1869#5,2:91\n*S KotlinDebug\n*F\n+ 1 InvalidateCallbackTracker.kt\nandroidx/paging/InvalidateCallbackTracker\n*L\n50#1:84\n65#1:86\n72#1:88\n50#1:85\n65#1:87\n72#1:89\n79#1:91,2\n*E\n"})
public final class w0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<T, Unit> f60794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Function0<Boolean> f60795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final h3.e f60796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<T> f60797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f60798e;

    /* JADX WARN: Multi-variable type inference failed */
    public w0(@qd.l Function1<? super T, Unit> callbackInvoker, @qd.m Function0<Boolean> function0) {
        Intrinsics.p(callbackInvoker, "callbackInvoker");
        this.f60794a = callbackInvoker;
        this.f60795b = function0;
        this.f60796c = new h3.e();
        this.f60797d = new ArrayList();
    }

    @androidx.annotation.m1
    public final int a() {
        return this.f60797d.size();
    }

    public final boolean b() {
        return this.f60798e;
    }

    public final boolean c() {
        if (this.f60798e) {
            return false;
        }
        synchronized (this.f60796c) {
            if (this.f60798e) {
                return false;
            }
            this.f60798e = true;
            List listA6 = CollectionsKt.a6(this.f60797d);
            this.f60797d.clear();
            Function1<T, Unit> function1 = this.f60794a;
            Iterator<T> it = listA6.iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
            return true;
        }
    }

    public final void d(T t10) {
        Function0<Boolean> function0 = this.f60795b;
        boolean z10 = true;
        if (function0 != null && function0.invoke().booleanValue()) {
            c();
        }
        if (this.f60798e) {
            this.f60794a.invoke(t10);
            return;
        }
        synchronized (this.f60796c) {
            if (!this.f60798e) {
                this.f60797d.add(t10);
                z10 = false;
            }
        }
        if (z10) {
            this.f60794a.invoke(t10);
        }
    }

    public final void e(T t10) {
        synchronized (this.f60796c) {
            this.f60797d.remove(t10);
        }
    }

    public /* synthetic */ w0(Function1 function1, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i10 & 2) != 0 ? null : function0);
    }
}