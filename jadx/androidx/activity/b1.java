package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.d0;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ImmLeaksCleaner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0004\r\u0010\u0011\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0003"}, d2 = {"Landroidx/activity/b1;", "Landroidx/lifecycle/j0;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "a", "Landroid/app/Activity;", "b", "c", "d"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImmLeaksCleaner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImmLeaksCleaner.kt\nandroidx/activity/ImmLeaksCleaner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
public final class b1 implements androidx.lifecycle.j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final b f1236b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final Lazy<a> f1237c = LazyKt.c(new a1());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Activity f1238a;

    /* JADX INFO: compiled from: ImmLeaksCleaner.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, d2 = {"Landroidx/activity/b1$a;", "", "<init>", "()V", "Landroid/view/inputmethod/InputMethodManager;", "", "a", "(Landroid/view/inputmethod/InputMethodManager;)Z", "b", "(Landroid/view/inputmethod/InputMethodManager;)Ljava/lang/Object;", "lock", "Landroid/view/View;", "c", "(Landroid/view/inputmethod/InputMethodManager;)Landroid/view/View;", "servedView", "Landroidx/activity/b1$c;", "Landroidx/activity/b1$d;", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract boolean a(@qd.l InputMethodManager inputMethodManager);

        @qd.m
        public abstract Object b(@qd.l InputMethodManager inputMethodManager);

        @qd.m
        public abstract View c(@qd.l InputMethodManager inputMethodManager);

        private a() {
        }
    }

    /* JADX INFO: compiled from: ImmLeaksCleaner.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/activity/b1$b;", "", "<init>", "()V", "Landroidx/activity/b1$a;", "cleaner$delegate", "Lkotlin/Lazy;", "a", "()Landroidx/activity/b1$a;", "cleaner", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SuppressLint({"SoonBlockedPrivateApi"})
    public static final class b {
        private b() {
        }

        @qd.l
        public final a a() {
            return (a) b1.f1237c.getValue();
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ImmLeaksCleaner.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b*\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\f*\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/activity/b1$c;", "Landroidx/activity/b1$a;", "<init>", "()V", "Landroid/view/inputmethod/InputMethodManager;", "", "a", "(Landroid/view/inputmethod/InputMethodManager;)Z", "", "b", "(Landroid/view/inputmethod/InputMethodManager;)Ljava/lang/Object;", "lock", "Landroid/view/View;", "c", "(Landroid/view/inputmethod/InputMethodManager;)Landroid/view/View;", "servedView", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final c f1239a = new c(null);

        private c() {
            super(null);
        }

        @Override // androidx.activity.b1.a
        public boolean a(@qd.l InputMethodManager inputMethodManager) {
            Intrinsics.p(inputMethodManager, "<this>");
            return false;
        }

        @Override // androidx.activity.b1.a
        @qd.m
        public Object b(@qd.l InputMethodManager inputMethodManager) {
            Intrinsics.p(inputMethodManager, "<this>");
            return null;
        }

        @Override // androidx.activity.b1.a
        @qd.m
        public View c(@qd.l InputMethodManager inputMethodManager) {
            Intrinsics.p(inputMethodManager, "<this>");
            return null;
        }
    }

    /* JADX INFO: compiled from: ImmLeaksCleaner.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000f*\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u0012*\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/activity/b1$d;", "Landroidx/activity/b1$a;", "Ljava/lang/reflect/Field;", "hField", "servedViewField", "nextServedViewField", "<init>", "(Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;Ljava/lang/reflect/Field;)V", "Landroid/view/inputmethod/InputMethodManager;", "", "a", "(Landroid/view/inputmethod/InputMethodManager;)Z", "Ljava/lang/reflect/Field;", "b", "c", "", "(Landroid/view/inputmethod/InputMethodManager;)Ljava/lang/Object;", "lock", "Landroid/view/View;", "(Landroid/view/inputmethod/InputMethodManager;)Landroid/view/View;", "servedView", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Field f1240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Field f1241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final Field f1242c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@qd.l Field hField, @qd.l Field servedViewField, @qd.l Field nextServedViewField) {
            super(null);
            Intrinsics.p(hField, "hField");
            Intrinsics.p(servedViewField, "servedViewField");
            Intrinsics.p(nextServedViewField, "nextServedViewField");
            this.f1240a = hField;
            this.f1241b = servedViewField;
            this.f1242c = nextServedViewField;
        }

        @Override // androidx.activity.b1.a
        public boolean a(@qd.l InputMethodManager inputMethodManager) {
            Intrinsics.p(inputMethodManager, "<this>");
            try {
                this.f1242c.set(inputMethodManager, null);
                return true;
            } catch (IllegalAccessException unused) {
                return false;
            }
        }

        @Override // androidx.activity.b1.a
        @qd.m
        public Object b(@qd.l InputMethodManager inputMethodManager) {
            Intrinsics.p(inputMethodManager, "<this>");
            try {
                return this.f1240a.get(inputMethodManager);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // androidx.activity.b1.a
        @qd.m
        public View c(@qd.l InputMethodManager inputMethodManager) {
            Intrinsics.p(inputMethodManager, "<this>");
            try {
                return (View) this.f1241b.get(inputMethodManager);
            } catch (ClassCastException | IllegalAccessException unused) {
                return null;
            }
        }
    }

    public b1(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        this.f1238a = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a c() {
        try {
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            declaredField3.setAccessible(true);
            return new d(declaredField3, declaredField, declaredField2);
        } catch (NoSuchFieldException unused) {
            return c.f1239a;
        }
    }

    @Override // androidx.lifecycle.j0
    public void k(@qd.l androidx.lifecycle.o0 source, @qd.l d0.a event) {
        Intrinsics.p(source, "source");
        Intrinsics.p(event, "event");
        if (event != d0.a.ON_DESTROY) {
            return;
        }
        Object systemService = this.f1238a.getSystemService("input_method");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        a aVarA = f1236b.a();
        Object objB = aVarA.b(inputMethodManager);
        if (objB == null) {
            return;
        }
        synchronized (objB) {
            View viewC = aVarA.c(inputMethodManager);
            if (viewC == null) {
                return;
            }
            if (viewC.isAttachedToWindow()) {
                return;
            }
            boolean zA = aVarA.a(inputMethodManager);
            if (zA) {
                inputMethodManager.isActive();
            }
        }
    }
}