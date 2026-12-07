package androidx.activity.result;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityResultCaller.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a`\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\t\u0012\u00078\u0001¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\r\u0010\u000e\u001aX\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\f\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0017\u0010\u000b\u001a\u0013\u0012\t\u0012\u00078\u0001¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"I", "O", "Landroidx/activity/result/b;", "Lb/a;", "contract", "input", "Landroidx/activity/result/m;", "registry", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "", "callback", "Landroidx/activity/result/i;", "c", "(Landroidx/activity/result/b;Lb/a;Ljava/lang/Object;Landroidx/activity/result/m;Lkotlin/jvm/functions/Function1;)Landroidx/activity/result/i;", "d", "(Landroidx/activity/result/b;Lb/a;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Landroidx/activity/result/i;", "activity"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {
    public static void a(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static void b(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    @qd.l
    public static final <I, O> i<Unit> c(@qd.l b bVar, @qd.l b.a<I, O> contract, I i10, @qd.l m registry, @qd.l final Function1<O, Unit> callback) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(contract, "contract");
        Intrinsics.p(registry, "registry");
        Intrinsics.p(callback, "callback");
        return new g(bVar.registerForActivityResult(contract, registry, new a() { // from class: androidx.activity.result.c
            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                callback.invoke(obj);
            }
        }), contract, i10);
    }

    @qd.l
    public static final <I, O> i<Unit> d(@qd.l b bVar, @qd.l b.a<I, O> contract, I i10, @qd.l final Function1<O, Unit> callback) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(contract, "contract");
        Intrinsics.p(callback, "callback");
        return new g(bVar.registerForActivityResult(contract, new a() { // from class: androidx.activity.result.d
            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                callback.invoke(obj);
            }
        }), contract, i10);
    }

    private static final void e(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    private static final void f(Function1 function1, Object obj) {
        function1.invoke(obj);
    }
}