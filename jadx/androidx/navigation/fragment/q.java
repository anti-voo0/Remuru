package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w0;
import androidx.lifecycle.c1;
import androidx.lifecycle.d0;
import androidx.lifecycle.g2;
import androidx.lifecycle.j0;
import androidx.lifecycle.k2;
import androidx.lifecycle.n2;
import androidx.lifecycle.o0;
import androidx.navigation.a2;
import androidx.navigation.fragment.y;
import androidx.navigation.p0;
import androidx.navigation.t3;
import androidx.navigation.u3;
import androidx.navigation.y2;
import androidx.navigation.y3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.x0;
import x2.a;

/* JADX INFO: compiled from: FragmentNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004[A\\]B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u00100J1\u00104\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u001f2\b\u00103\u001a\u0004\u0018\u000102H\u0017¢\u0006\u0004\b4\u00105J1\u00108\u001a\u00020\u00132\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000f062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u000fH\u0016¢\u0006\u0004\b;\u0010<J\u0011\u0010=\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010,\u001a\u000202H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010/R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001f0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR,\u0010O\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0K0J8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010L\u001a\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020P0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010UR \u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f060W8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010Y¨\u0006^"}, d2 = {"Landroidx/navigation/fragment/q;", "Landroidx/navigation/t3;", "Landroidx/navigation/fragment/q$c;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "containerId", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", "level", "", "Q", "(I)Z", "Landroidx/navigation/p0;", "entry", "Landroidx/fragment/app/Fragment;", "fragment", "", "G", "(Landroidx/navigation/p0;Landroidx/fragment/app/Fragment;)V", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "R", "(Landroidx/navigation/p0;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "Landroidx/fragment/app/w0;", "J", "(Landroidx/navigation/p0;Landroidx/navigation/y2;)Landroidx/fragment/app/w0;", "", "id", "isPop", "deduplicate", "A", "(Ljava/lang/String;ZZ)V", "Landroidx/navigation/y3;", "state", "j", "(Landroidx/navigation/y3;)V", "F", "(Landroidx/fragment/app/Fragment;Landroidx/navigation/p0;Landroidx/navigation/y3;)V", "popUpTo", "savedState", "o", "(Landroidx/navigation/p0;Z)V", "I", "()Landroidx/navigation/fragment/q$c;", "className", "Landroid/os/Bundle;", "args", "P", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/fragment/app/Fragment;", "", "entries", "h", "(Ljava/util/List;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "backStackEntry", "k", "(Landroidx/navigation/p0;)V", "n", "()Landroid/os/Bundle;", "m", "(Landroid/os/Bundle;)V", "d", "Landroid/content/Context;", "e", "Landroidx/fragment/app/FragmentManager;", "f", "", "g", "Ljava/util/Set;", "savedIds", "", "Lkotlin/Pair;", "Ljava/util/List;", "O", "()Ljava/util/List;", "pendingOps", "Landroidx/lifecycle/j0;", "i", "Landroidx/lifecycle/j0;", "fragmentObserver", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "fragmentViewObserver", "Lkotlinx/coroutines/flow/x0;", "N", "()Lkotlinx/coroutines/flow/x0;", "backStack", "c", "b", "a", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@t3.b("fragment")
@SourceDebugExtension({"SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,712:1\n32#2:713\n69#2,2:714\n774#3:716\n865#3,2:717\n1863#3,2:719\n528#3,7:721\n543#3,6:728\n1755#3,3:734\n1863#3,2:737\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator\n*L\n268#1:713\n268#1:714,2\n314#1:716\n314#1:717,2\n322#1:719,2\n99#1:721,7\n148#1:728,6\n247#1:734,3\n273#1:737,2\n*E\n"})
public class q extends t3<c> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Context f59007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final FragmentManager f59008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f59009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Set<String> f59010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final List<Pair<String, Boolean>> f59011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final j0 f59012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final Function1<p0, j0> f59013j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final String f59005l = "FragmentNavigator";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final String f59006m = "androidx-nav-fragment:navigator:savedIds";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final b f59004k = new b();

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/navigation/fragment/q$a;", "Landroidx/lifecycle/g2;", "<init>", "()V", "", "onCleared", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function0;", "a", "Ljava/lang/ref/WeakReference;", "b", "()Ljava/lang/ref/WeakReference;", "c", "(Ljava/lang/ref/WeakReference;)V", "completeTransition", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends g2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<Function0<Unit>> f59014a;

        @qd.l
        public final WeakReference<Function0<Unit>> b() {
            WeakReference<Function0<Unit>> weakReference = this.f59014a;
            if (weakReference != null) {
                return weakReference;
            }
            Intrinsics.S("completeTransition");
            throw null;
        }

        public final void c(@qd.l WeakReference<Function0<Unit>> weakReference) {
            Intrinsics.p(weakReference, "<set-?>");
            this.f59014a = weakReference;
        }

        @Override // androidx.lifecycle.g2
        protected void onCleared() {
            super.onCleared();
            Function0<Unit> function0 = b().get();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/navigation/fragment/q$b;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "KEY_SAVED_IDS", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b!\u0010\u0015¨\u0006\""}, d2 = {"Landroidx/navigation/fragment/q$c;", "Landroidx/navigation/a2;", "Landroidx/navigation/t3;", "fragmentNavigator", "<init>", "(Landroidx/navigation/t3;)V", "Landroidx/navigation/u3;", "navigatorProvider", "(Landroidx/navigation/u3;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "e0", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "w0", "(Ljava/lang/String;)Landroidx/navigation/fragment/q$c;", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "h", "Ljava/lang/String;", "_className", "v0", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @a2.a(Fragment.class)
    @SourceDebugExtension({"SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$Destination\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,712:1\n233#2,3:713\n1#3:716\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$Destination\n*L\n570#1:713,3\n*E\n"})
    public static class c extends a2 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private String f59015h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@qd.l t3<? extends c> fragmentNavigator) {
            super(fragmentNavigator);
            Intrinsics.p(fragmentNavigator, "fragmentNavigator");
        }

        @Override // androidx.navigation.a2
        @androidx.annotation.i
        public void e0(@qd.l Context context, @qd.l AttributeSet attrs) {
            Intrinsics.p(context, "context");
            Intrinsics.p(attrs, "attrs");
            super.e0(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, y.d.f59041c);
            Intrinsics.o(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(y.d.f59042d);
            if (string != null) {
                this.f59015h = string;
            }
            Unit unit = Unit.f107790a;
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.navigation.a2
        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof c) && super.equals(obj) && Intrinsics.g(this.f59015h, ((c) obj).f59015h);
        }

        @Override // androidx.navigation.a2
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this.f59015h;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.navigation.a2
        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            sb2.append(" class=");
            String str = this.f59015h;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            String string = sb2.toString();
            Intrinsics.o(string, "toString(...)");
            return string;
        }

        @qd.l
        public final String v0() {
            String str = this.f59015h;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            Intrinsics.n(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        @qd.l
        public final c w0(@qd.l String className) {
            Intrinsics.p(className, "className");
            this.f59015h = className;
            return this;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@qd.l u3 navigatorProvider) {
            super(navigatorProvider.e(q.class));
            Intrinsics.p(navigatorProvider, "navigatorProvider");
        }
    }

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\nB\u001d\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R0\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028F¢\u0006\u0006\u001a\u0004\b\n\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/navigation/fragment/q$d;", "Landroidx/navigation/t3$a;", "", "Landroid/view/View;", "", "sharedElements", "<init>", "(Ljava/util/Map;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "a", "Ljava/util/LinkedHashMap;", "_sharedElements", "()Ljava/util/Map;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements t3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final LinkedHashMap<View, String> f59016a;

        /* JADX INFO: compiled from: FragmentNavigator.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R0\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0011j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/navigation/fragment/q$d$a;", "", "<init>", "()V", "", "Landroid/view/View;", "", "sharedElements", "b", "(Ljava/util/Map;)Landroidx/navigation/fragment/q$d$a;", "sharedElement", "name", "a", "(Landroid/view/View;Ljava/lang/String;)Landroidx/navigation/fragment/q$d$a;", "Landroidx/navigation/fragment/q$d;", "c", "()Landroidx/navigation/fragment/q$d;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "_sharedElements", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final LinkedHashMap<View, String> f59017a = new LinkedHashMap<>();

            @qd.l
            public final a a(@qd.l View sharedElement, @qd.l String name) {
                Intrinsics.p(sharedElement, "sharedElement");
                Intrinsics.p(name, "name");
                this.f59017a.put(sharedElement, name);
                return this;
            }

            @qd.l
            public final a b(@qd.l Map<View, String> sharedElements) {
                Intrinsics.p(sharedElements, "sharedElements");
                for (Map.Entry<View, String> entry : sharedElements.entrySet()) {
                    a(entry.getKey(), entry.getValue());
                }
                return this;
            }

            @qd.l
            public final d c() {
                return new d(this.f59017a);
            }
        }

        public d(@qd.l Map<View, String> sharedElements) {
            Intrinsics.p(sharedElements, "sharedElements");
            LinkedHashMap<View, String> linkedHashMap = new LinkedHashMap<>();
            this.f59016a = linkedHashMap;
            linkedHashMap.putAll(sharedElements);
        }

        @qd.l
        public final Map<View, String> a() {
            return MapsKt.D0(this.f59016a);
        }
    }

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"androidx/navigation/fragment/q$e", "Landroidx/fragment/app/FragmentManager$p;", "", "c", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "pop", "a", "(Landroidx/fragment/app/Fragment;Z)V", "e", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$onAttach$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,712:1\n543#2,6:713\n543#2,6:720\n295#2,2:726\n1#3:719\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$onAttach$2\n*L\n174#1:713,6\n188#1:720,6\n195#1:726,2\n*E\n"})
    public static final class e implements FragmentManager.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y3 f59018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f59019b;

        e(y3 y3Var, q qVar) {
            this.f59018a = y3Var;
            this.f59019b = qVar;
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public void a(Fragment fragment, boolean z10) {
            p0 p0VarPrevious;
            Intrinsics.p(fragment, "fragment");
            if (z10) {
                List<p0> value = this.f59018a.c().getValue();
                ListIterator<p0> listIterator = value.listIterator(value.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        p0VarPrevious = null;
                        break;
                    } else {
                        p0VarPrevious = listIterator.previous();
                        if (Intrinsics.g(p0VarPrevious.h(), fragment.getTag())) {
                            break;
                        }
                    }
                }
                p0 p0Var = p0VarPrevious;
                if (this.f59019b.Q(2)) {
                    fragment.toString();
                    Objects.toString(p0Var);
                }
                if (p0Var != null) {
                    this.f59018a.k(p0Var);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public void c() {
        }

        @Override // androidx.fragment.app.FragmentManager.p
        public void e(Fragment fragment, boolean z10) {
            Object obj;
            Object objPrevious;
            Intrinsics.p(fragment, "fragment");
            ArrayList arrayList = (ArrayList) CollectionsKt.I4(this.f59018a.c().getValue(), this.f59018a.d().getValue());
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                obj = null;
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (Intrinsics.g(((p0) objPrevious).h(), fragment.getTag())) {
                        break;
                    }
                }
            }
            p0 p0Var = (p0) objPrevious;
            boolean z11 = z10 && this.f59019b.O().isEmpty() && fragment.isRemoving();
            Iterator<T> it = this.f59019b.O().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.g(((Pair) next).e(), fragment.getTag())) {
                    obj = next;
                    break;
                }
            }
            Pair pair = (Pair) obj;
            if (pair != null) {
                this.f59019b.O().remove(pair);
            }
            if (!z11 && this.f59019b.Q(2)) {
                fragment.toString();
                Objects.toString(p0Var);
            }
            boolean z12 = pair != null && ((Boolean) pair.f()).booleanValue();
            if (!z10 && !z12 && p0Var == null) {
                throw new IllegalArgumentException(androidx.fragment.app.q.a("The fragment ", fragment, " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
            }
            if (p0Var != null) {
                this.f59019b.F(fragment, p0Var, this.f59018a);
                if (z11) {
                    if (this.f59019b.Q(2)) {
                        fragment.toString();
                        p0Var.toString();
                    }
                    this.f59018a.j(p0Var, false);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements c1, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function1 f59020a;

        f(Function1 function) {
            Intrinsics.p(function, "function");
            this.f59020a = function;
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof c1) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f59020a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.c1
        public final /* synthetic */ void onChanged(Object obj) {
            this.f59020a.invoke(obj);
        }
    }

    public q(@qd.l Context context, @qd.l FragmentManager fragmentManager, int i10) {
        Intrinsics.p(context, "context");
        Intrinsics.p(fragmentManager, "fragmentManager");
        this.f59007d = context;
        this.f59008e = fragmentManager;
        this.f59009f = i10;
        this.f59010g = new LinkedHashSet();
        this.f59011h = new ArrayList();
        this.f59012i = new j0() { // from class: androidx.navigation.fragment.h
            @Override // androidx.lifecycle.j0
            public final void k(o0 o0Var, d0.a aVar) {
                q.K(this.f58990a, o0Var, aVar);
            }
        };
        this.f59013j = new Function1() { // from class: androidx.navigation.fragment.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q.L(this.f58991a, (p0) obj);
            }
        };
    }

    private final void A(final String str, boolean z10, boolean z11) {
        if (z11) {
            CollectionsKt.N0(this.f59011h, new Function1() { // from class: androidx.navigation.fragment.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(q.C(str, (Pair) obj));
                }
            });
        }
        this.f59011h.add(new Pair<>(str, Boolean.valueOf(z10)));
    }

    static /* synthetic */ void B(q qVar, String str, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPendingOps");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        qVar.A(str, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(String str, Pair it) {
        Intrinsics.p(it, "it");
        return Intrinsics.g(it.e(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(p0 p0Var, y3 y3Var, q qVar, Fragment fragment) {
        for (p0 p0Var2 : y3Var.d().getValue()) {
            if (qVar.Q(2)) {
                Objects.toString(p0Var2);
                Objects.toString(fragment);
            }
            y3Var.f(p0Var2);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a E(x2.a initializer) {
        Intrinsics.p(initializer, "$this$initializer");
        return new a();
    }

    private final void G(final p0 p0Var, final Fragment fragment) {
        fragment.getViewLifecycleOwnerLiveData().k(fragment, new f(new Function1() { // from class: androidx.navigation.fragment.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q.H(this.f58994a, fragment, p0Var, (o0) obj);
            }
        }));
        fragment.getLifecycle().c(this.f59012i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(q qVar, Fragment fragment, p0 p0Var, o0 o0Var) {
        List<Pair<String, Boolean>> list = qVar.f59011h;
        boolean z10 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.g(((Pair) it.next()).e(), fragment.getTag())) {
                    z10 = true;
                    break;
                }
            }
        }
        if (o0Var != null && !z10) {
            d0 lifecycle = fragment.getViewLifecycleOwner().getLifecycle();
            if (lifecycle.d().c(d0.b.CREATED)) {
                lifecycle.c(qVar.f59013j.invoke(p0Var));
            }
        }
        return Unit.f107790a;
    }

    private final w0 J(p0 p0Var, y2 y2Var) {
        a2 a2VarF = p0Var.f();
        Intrinsics.n(a2VarF, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleB = p0Var.b();
        String strV0 = ((c) a2VarF).v0();
        if (strV0.charAt(0) == '.') {
            strV0 = this.f59007d.getPackageName() + strV0;
        }
        Fragment fragmentInstantiate = this.f59008e.L0().instantiate(this.f59007d.getClassLoader(), strV0);
        Intrinsics.o(fragmentInstantiate, "instantiate(...)");
        fragmentInstantiate.setArguments(bundleB);
        w0 w0VarW = this.f59008e.w();
        int iA = y2Var != null ? y2Var.a() : -1;
        int iB = y2Var != null ? y2Var.b() : -1;
        int iC = y2Var != null ? y2Var.c() : -1;
        int iD = y2Var != null ? y2Var.d() : -1;
        if (iA != -1 || iB != -1 || iC != -1 || iD != -1) {
            if (iA == -1) {
                iA = 0;
            }
            if (iB == -1) {
                iB = 0;
            }
            if (iC == -1) {
                iC = 0;
            }
            w0VarW.O(iA, iB, iC, iD != -1 ? iD : 0);
        }
        w0VarW.D(this.f59009f, fragmentInstantiate, p0Var.h());
        w0VarW.Q(fragmentInstantiate);
        w0VarW.R(true);
        return w0VarW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(q qVar, o0 source, d0.a event) {
        Intrinsics.p(source, "source");
        Intrinsics.p(event, "event");
        if (event == d0.a.ON_DESTROY) {
            Fragment fragment = (Fragment) source;
            Object obj = null;
            for (Object obj2 : qVar.e().d().getValue()) {
                if (Intrinsics.g(((p0) obj2).h(), fragment.getTag())) {
                    obj = obj2;
                }
            }
            p0 p0Var = (p0) obj;
            if (p0Var != null) {
                if (qVar.Q(2)) {
                    p0Var.toString();
                    source.toString();
                }
                qVar.e().f(p0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(final q qVar, final p0 entry) {
        Intrinsics.p(entry, "entry");
        return new j0() { // from class: androidx.navigation.fragment.j
            @Override // androidx.lifecycle.j0
            public final void k(o0 o0Var, d0.a aVar) {
                q.M(this.f58992a, entry, o0Var, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(q qVar, p0 p0Var, o0 owner, d0.a event) {
        Intrinsics.p(owner, "owner");
        Intrinsics.p(event, "event");
        if (event == d0.a.ON_RESUME && qVar.e().c().getValue().contains(p0Var)) {
            if (qVar.Q(2)) {
                Objects.toString(p0Var);
                owner.toString();
            }
            qVar.e().f(p0Var);
        }
        if (event == d0.a.ON_DESTROY) {
            if (qVar.Q(2)) {
                Objects.toString(p0Var);
                owner.toString();
            }
            qVar.e().f(p0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Q(int i10) {
        return Log.isLoggable("FragmentManager", i10) || Log.isLoggable("FragmentNavigator", i10);
    }

    private final void R(p0 p0Var, y2 y2Var, t3.a aVar) {
        boolean zIsEmpty = e().c().getValue().isEmpty();
        if (y2Var != null && !zIsEmpty && y2Var.m() && this.f59010g.remove(p0Var.h())) {
            this.f59008e.L1(p0Var.h());
            e().m(p0Var);
            return;
        }
        w0 w0VarJ = J(p0Var, y2Var);
        if (!zIsEmpty) {
            p0 p0Var2 = (p0) CollectionsKt.A3(e().c().getValue());
            if (p0Var2 != null) {
                B(this, p0Var2.h(), false, false, 6, null);
            }
            B(this, p0Var.h(), false, false, 6, null);
            w0VarJ.o(p0Var.h());
        }
        if (aVar instanceof d) {
            for (Map.Entry<View, String> entry : ((d) aVar).a().entrySet()) {
                w0VarJ.n(entry.getKey(), entry.getValue());
            }
        }
        w0VarJ.q();
        if (Q(2)) {
            p0Var.toString();
        }
        e().m(p0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(y3 y3Var, q qVar, FragmentManager fragmentManager, Fragment fragment) {
        p0 p0VarPrevious;
        Intrinsics.p(fragmentManager, "<unused var>");
        Intrinsics.p(fragment, "fragment");
        List<p0> value = y3Var.c().getValue();
        ListIterator<p0> listIterator = value.listIterator(value.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                p0VarPrevious = null;
                break;
            } else {
                p0VarPrevious = listIterator.previous();
                if (Intrinsics.g(p0VarPrevious.h(), fragment.getTag())) {
                    break;
                }
            }
        }
        p0 p0Var = p0VarPrevious;
        if (qVar.Q(2)) {
            fragment.toString();
            Objects.toString(p0Var);
            Objects.toString(qVar.f59008e);
        }
        if (p0Var != null) {
            qVar.G(p0Var, fragment);
            qVar.F(fragment, p0Var, y3Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String T(Pair it) {
        Intrinsics.p(it, "it");
        return (String) it.e();
    }

    public final void F(@qd.l final Fragment fragment, @qd.l final p0 entry, @qd.l final y3 state) {
        Intrinsics.p(fragment, "fragment");
        Intrinsics.p(entry, "entry");
        Intrinsics.p(state, "state");
        n2 viewModelStore = fragment.getViewModelStore();
        Intrinsics.o(viewModelStore, "<get-viewModelStore>(...)");
        x2.d dVar = new x2.d();
        dVar.a(Reflection.d(a.class), new o());
        ((a) new k2(viewModelStore, dVar.b(), a.b.f119643c).c(a.class)).f59014a = new WeakReference<>(new Function0() { // from class: androidx.navigation.fragment.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q.D(entry, state, this, fragment);
            }
        });
    }

    @Override // androidx.navigation.t3
    @qd.l
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public c c() {
        return new c(this);
    }

    @qd.l
    public final x0<List<p0>> N() {
        return e().c();
    }

    @qd.l
    public final List<Pair<String, Boolean>> O() {
        return this.f59011h;
    }

    @Deprecated(message = "Set a custom {@link androidx.fragment.app.FragmentFactory} via\n      {@link FragmentManager#setFragmentFactory(FragmentFactory)} to control\n      instantiation of Fragments.")
    @qd.l
    public Fragment P(@qd.l Context context, @qd.l FragmentManager fragmentManager, @qd.l String className, @qd.m Bundle bundle) {
        Intrinsics.p(context, "context");
        Intrinsics.p(fragmentManager, "fragmentManager");
        Intrinsics.p(className, "className");
        Fragment fragmentInstantiate = fragmentManager.L0().instantiate(context.getClassLoader(), className);
        Intrinsics.o(fragmentInstantiate, "instantiate(...)");
        return fragmentInstantiate;
    }

    @Override // androidx.navigation.t3
    public void h(@qd.l List<p0> entries, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(entries, "entries");
        if (this.f59008e.i1()) {
            return;
        }
        Iterator<p0> it = entries.iterator();
        while (it.hasNext()) {
            R(it.next(), y2Var, aVar);
        }
    }

    @Override // androidx.navigation.t3
    public void j(@qd.l final y3 state) {
        Intrinsics.p(state, "state");
        super.j(state);
        Q(2);
        this.f59008e.q(new androidx.fragment.app.o0() { // from class: androidx.navigation.fragment.m
            @Override // androidx.fragment.app.o0
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                q.S(state, this, fragmentManager, fragment);
            }
        });
        this.f59008e.r(new e(state, this));
    }

    @Override // androidx.navigation.t3
    public void k(@qd.l p0 backStackEntry) {
        Intrinsics.p(backStackEntry, "backStackEntry");
        if (this.f59008e.i1()) {
            return;
        }
        w0 w0VarJ = J(backStackEntry, null);
        List<p0> value = e().c().getValue();
        if (value.size() > 1) {
            p0 p0Var = (p0) CollectionsKt.b3(value, CollectionsKt.L(value) - 1);
            if (p0Var != null) {
                B(this, p0Var.h(), false, false, 6, null);
            }
            B(this, backStackEntry.h(), true, false, 4, null);
            this.f59008e.u1(backStackEntry.h(), 1);
            B(this, backStackEntry.h(), false, false, 2, null);
            w0VarJ.o(backStackEntry.h());
        }
        w0VarJ.q();
        e().g(backStackEntry);
    }

    @Override // androidx.navigation.t3
    public void m(@qd.l Bundle savedState) {
        Intrinsics.p(savedState, "savedState");
        ArrayList<String> stringArrayList = savedState.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.f59010g.clear();
            CollectionsKt.s0(this.f59010g, stringArrayList);
        }
    }

    @Override // androidx.navigation.t3
    @qd.m
    public Bundle n() {
        if (this.f59010g.isEmpty()) {
            return null;
        }
        return androidx.core.os.e.b(new Pair("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.f59010g)));
    }

    @Override // androidx.navigation.t3
    public void o(@qd.l p0 popUpTo, boolean z10) {
        Intrinsics.p(popUpTo, "popUpTo");
        if (this.f59008e.i1()) {
            return;
        }
        List<p0> value = e().c().getValue();
        int iIndexOf = value.indexOf(popUpTo);
        List<p0> listSubList = value.subList(iIndexOf, value.size());
        p0 p0Var = (p0) CollectionsKt.G2(value);
        p0 p0Var2 = (p0) CollectionsKt.b3(value, iIndexOf - 1);
        if (p0Var2 != null) {
            B(this, p0Var2.h(), false, false, 6, null);
        }
        List<p0> list = listSubList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            p0 p0Var3 = (p0) obj;
            if (SequencesKt.D0(SequencesKt.N1(CollectionsKt.E1(this.f59011h), new l()), p0Var3.h()) || !Intrinsics.g(p0Var3.h(), p0Var.h())) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            B(this, ((p0) arrayList.get(i10)).h(), true, false, 4, null);
        }
        if (z10) {
            for (p0 p0Var4 : CollectionsKt.c5(list)) {
                if (Intrinsics.g(p0Var4, p0Var)) {
                    Objects.toString(p0Var4);
                } else {
                    this.f59008e.T1(p0Var4.h());
                    this.f59010g.add(p0Var4.h());
                }
            }
        } else {
            this.f59008e.u1(popUpTo.h(), 1);
        }
        if (Q(2)) {
            popUpTo.toString();
        }
        e().j(popUpTo, z10);
    }
}