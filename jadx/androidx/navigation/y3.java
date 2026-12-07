package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.c1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigatorState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0018\u0010\bJ\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u001b\u0010\bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040$0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\"R*\u0010.\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R#\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!0/8\u0006¢\u0006\f\n\u0004\b*\u00100\u001a\u0004\b%\u00101R#\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040$0/8\u0006¢\u0006\f\n\u0004\b\u001a\u00100\u001a\u0004\b(\u00101¨\u00064"}, d2 = {"Landroidx/navigation/y3;", "", "<init>", "()V", "Landroidx/navigation/p0;", "backStackEntry", "", "l", "(Landroidx/navigation/p0;)V", "m", "Landroidx/navigation/a2;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "b", "(Landroidx/navigation/a2;Landroid/os/Bundle;)Landroidx/navigation/p0;", "popUpTo", "", "saveState", "i", "(Landroidx/navigation/p0;Z)V", "j", "g", "h", "entry", "f", "k", "Landroidx/navigation/internal/g0;", "a", "Landroidx/navigation/internal/g0;", "backStackLock", "Lkotlinx/coroutines/flow/i0;", "", "Lkotlinx/coroutines/flow/i0;", "_backStack", "", "c", "_transitionsInProgress", "value", "d", "Z", "e", "()Z", "n", "(Z)V", "isNavigating", "Lkotlinx/coroutines/flow/x0;", "Lkotlinx/coroutines/flow/x0;", "()Lkotlinx/coroutines/flow/x0;", "backStack", "transitionsInProgress", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigatorState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigatorState.kt\nandroidx/navigation/NavigatorState\n+ 2 SynchronizedObject.kt\nandroidx/navigation/internal/SynchronizedObjectKt\n+ 3 SynchronizedObject.jvmCommon.kt\nandroidx/navigation/internal/SynchronizedObject_jvmCommonKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n38#2:220\n38#2:228\n38#2:249\n24#3:221\n24#3:229\n24#3:250\n1755#4,3:222\n1755#4,3:225\n967#4,7:230\n1755#4,3:237\n2632#4,3:240\n543#4,6:243\n388#4,7:251\n461#4,6:259\n1#5:258\n*S KotlinDebug\n*F\n+ 1 NavigatorState.kt\nandroidx/navigation/NavigatorState\n*L\n59#1:220\n102#1:228\n157#1:249\n59#1:221\n102#1:229\n157#1:250\n76#1:222,3\n77#1:225,3\n103#1:230,7\n125#1:237,3\n126#1:240,3\n132#1:243,6\n160#1:251,7\n183#1:259,6\n*E\n"})
public abstract class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.navigation.internal.g0 f59442a = new androidx.navigation.internal.g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<List<p0>> f59443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<Set<p0>> f59444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f59445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.x0<List<p0>> f59446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.x0<Set<p0>> f59447f;

    public y3() {
        kotlinx.coroutines.flow.i0<List<p0>> i0VarA = kotlinx.coroutines.flow.z0.a(EmptyList.f107855a);
        this.f59443b = i0VarA;
        kotlinx.coroutines.flow.i0<Set<p0>> i0VarA2 = kotlinx.coroutines.flow.z0.a(EmptySet.f107857a);
        this.f59444c = i0VarA2;
        this.f59446e = kotlinx.coroutines.flow.k.l(i0VarA);
        this.f59447f = kotlinx.coroutines.flow.k.l(i0VarA2);
    }

    @qd.l
    public abstract p0 b(@qd.l a2 a2Var, @qd.m Bundle bundle);

    @qd.l
    public final kotlinx.coroutines.flow.x0<List<p0>> c() {
        return this.f59446e;
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<Set<p0>> d() {
        return this.f59447f;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final boolean e() {
        return this.f59445d;
    }

    public void f(@qd.l p0 entry) {
        Intrinsics.p(entry, "entry");
        kotlinx.coroutines.flow.i0<Set<p0>> i0Var = this.f59444c;
        i0Var.setValue(SetsKt.y(i0Var.getValue(), entry));
    }

    @androidx.annotation.i
    public void g(@qd.l p0 backStackEntry) {
        int iNextIndex;
        Intrinsics.p(backStackEntry, "backStackEntry");
        synchronized (this.f59442a) {
            try {
                List<p0> listD6 = CollectionsKt.d6(this.f59446e.getValue());
                ArrayList arrayList = (ArrayList) listD6;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (Intrinsics.g(((p0) listIterator.previous()).h(), backStackEntry.h())) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                arrayList.set(iNextIndex, backStackEntry);
                this.f59443b.setValue(listD6);
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.i
    public void h(@qd.l p0 backStackEntry) {
        Intrinsics.p(backStackEntry, "backStackEntry");
        List<p0> value = this.f59446e.getValue();
        ListIterator<p0> listIterator = value.listIterator(value.size());
        while (listIterator.hasPrevious()) {
            p0 p0VarPrevious = listIterator.previous();
            if (Intrinsics.g(p0VarPrevious.h(), backStackEntry.h())) {
                kotlinx.coroutines.flow.i0<Set<p0>> i0Var = this.f59444c;
                i0Var.setValue(SetsKt.D(SetsKt.D(i0Var.getValue(), p0VarPrevious), backStackEntry));
                g(backStackEntry);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public void i(@qd.l p0 popUpTo, boolean z10) {
        Intrinsics.p(popUpTo, "popUpTo");
        synchronized (this.f59442a) {
            try {
                kotlinx.coroutines.flow.i0<List<p0>> i0Var = this.f59443b;
                List<p0> value = i0Var.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : value) {
                    if (Intrinsics.g((p0) obj, popUpTo)) {
                        break;
                    } else {
                        arrayList.add(obj);
                    }
                }
                i0Var.setValue(arrayList);
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(@qd.l p0 popUpTo, boolean z10) {
        p0 p0VarPrevious;
        Intrinsics.p(popUpTo, "popUpTo");
        Set<p0> value = this.f59444c.getValue();
        if (!(value instanceof Collection) || !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((p0) it.next()) == popUpTo) {
                    List<p0> value2 = this.f59446e.getValue();
                    if ((value2 instanceof Collection) && value2.isEmpty()) {
                        return;
                    }
                    Iterator<T> it2 = value2.iterator();
                    while (it2.hasNext()) {
                        if (((p0) it2.next()) == popUpTo) {
                        }
                    }
                    return;
                }
            }
        }
        kotlinx.coroutines.flow.i0<Set<p0>> i0Var = this.f59444c;
        i0Var.setValue(SetsKt.D(i0Var.getValue(), popUpTo));
        List<p0> value3 = this.f59446e.getValue();
        ListIterator<p0> listIterator = value3.listIterator(value3.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                p0VarPrevious = null;
                break;
            }
            p0VarPrevious = listIterator.previous();
            p0 p0Var = p0VarPrevious;
            if (!Intrinsics.g(p0Var, popUpTo) && this.f59446e.getValue().lastIndexOf(p0Var) < this.f59446e.getValue().lastIndexOf(popUpTo)) {
                break;
            }
        }
        p0 p0Var2 = p0VarPrevious;
        if (p0Var2 != null) {
            kotlinx.coroutines.flow.i0<Set<p0>> i0Var2 = this.f59444c;
            i0Var2.setValue(SetsKt.D(i0Var2.getValue(), p0Var2));
        }
        i(popUpTo, z10);
    }

    @androidx.annotation.i
    public void k(@qd.l p0 entry) {
        Intrinsics.p(entry, "entry");
        kotlinx.coroutines.flow.i0<Set<p0>> i0Var = this.f59444c;
        i0Var.setValue(SetsKt.D(i0Var.getValue(), entry));
    }

    public void l(@qd.l p0 backStackEntry) {
        Intrinsics.p(backStackEntry, "backStackEntry");
        synchronized (this.f59442a) {
            kotlinx.coroutines.flow.i0<List<p0>> i0Var = this.f59443b;
            i0Var.setValue(CollectionsKt.J4(i0Var.getValue(), backStackEntry));
            Unit unit = Unit.f107790a;
        }
    }

    public void m(@qd.l p0 backStackEntry) {
        Intrinsics.p(backStackEntry, "backStackEntry");
        Set<p0> value = this.f59444c.getValue();
        if (!(value instanceof Collection) || !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((p0) it.next()) == backStackEntry) {
                    List<p0> value2 = this.f59446e.getValue();
                    if (!(value2 instanceof Collection) || !value2.isEmpty()) {
                        Iterator<T> it2 = value2.iterator();
                        while (it2.hasNext()) {
                            if (((p0) it2.next()) == backStackEntry) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        p0 p0Var = (p0) CollectionsKt.A3(this.f59446e.getValue());
        if (p0Var != null) {
            kotlinx.coroutines.flow.i0<Set<p0>> i0Var = this.f59444c;
            i0Var.setValue(SetsKt.D(i0Var.getValue(), p0Var));
        }
        kotlinx.coroutines.flow.i0<Set<p0>> i0Var2 = this.f59444c;
        i0Var2.setValue(SetsKt.D(i0Var2.getValue(), backStackEntry));
        l(backStackEntry);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void n(boolean z10) {
        this.f59445d = z10;
    }
}