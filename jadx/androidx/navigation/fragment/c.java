package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.d0;
import androidx.lifecycle.j0;
import androidx.lifecycle.o0;
import androidx.navigation.a2;
import androidx.navigation.fragment.y;
import androidx.navigation.p0;
import androidx.navigation.t3;
import androidx.navigation.u3;
import androidx.navigation.y2;
import androidx.navigation.y3;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.flow.x0;

/* JADX INFO: compiled from: DialogFragmentNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u00013\b\u0007\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002?@B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\"\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u0014J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u00109\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0015078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00108R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001c0:8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006A"}, d2 = {"Landroidx/navigation/fragment/c;", "Landroidx/navigation/t3;", "Landroidx/navigation/fragment/c$b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "", "popUpToIndex", "Landroidx/navigation/p0;", "popUpTo", "", "savedState", "", "y", "(ILandroidx/navigation/p0;Z)V", "entry", "w", "(Landroidx/navigation/p0;)V", "Landroidx/fragment/app/o;", "u", "(Landroidx/navigation/p0;)Landroidx/fragment/app/o;", "o", "(Landroidx/navigation/p0;Z)V", "t", "()Landroidx/navigation/fragment/c$b;", "", "entries", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "h", "(Ljava/util/List;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "backStackEntry", "k", "Landroidx/navigation/y3;", "state", "j", "(Landroidx/navigation/y3;)V", "d", "Landroid/content/Context;", "e", "Landroidx/fragment/app/FragmentManager;", "", "", "f", "Ljava/util/Set;", "restoredTagsAwaitingAttach", "androidx/navigation/fragment/c$c", "g", "Landroidx/navigation/fragment/c$c;", "observer", "", "Ljava/util/Map;", "transitioningFragments", "Lkotlinx/coroutines/flow/x0;", "v", "()Lkotlinx/coroutines/flow/x0;", "backStack", "i", "b", "a", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@t3.b("dialog")
public final class c extends t3<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Context f58980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final FragmentManager f58981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Set<String> f58982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final C0486c f58983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Map<String, androidx.fragment.app.o> f58984h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final String f58979j = "DialogFragmentNavigator";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final a f58978i = new a();

    /* JADX INFO: compiled from: DialogFragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/fragment/c$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: DialogFragmentNavigator.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0012\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/navigation/fragment/c$b;", "Landroidx/navigation/a2;", "Landroidx/navigation/v;", "Landroidx/navigation/t3;", "fragmentNavigator", "<init>", "(Landroidx/navigation/t3;)V", "Landroidx/navigation/u3;", "navigatorProvider", "(Landroidx/navigation/u3;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "e0", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "w0", "(Ljava/lang/String;)Landroidx/navigation/fragment/c$b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "h", "Ljava/lang/String;", "_className", "v0", "()Ljava/lang/String;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @a2.a(androidx.fragment.app.o.class)
    @SourceDebugExtension({"SMAP\nDialogFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$Destination\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n*L\n1#1,319:1\n1#2:320\n233#3,3:321\n*S KotlinDebug\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$Destination\n*L\n283#1:321,3\n*E\n"})
    public static class b extends a2 implements androidx.navigation.v {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private String f58985h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@qd.l t3<? extends b> fragmentNavigator) {
            super(fragmentNavigator);
            Intrinsics.p(fragmentNavigator, "fragmentNavigator");
        }

        @Override // androidx.navigation.a2
        @androidx.annotation.i
        public void e0(@qd.l Context context, @qd.l AttributeSet attrs) {
            Intrinsics.p(context, "context");
            Intrinsics.p(attrs, "attrs");
            super.e0(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, y.d.f59039a);
            Intrinsics.o(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(y.d.f59040b);
            if (string != null) {
                this.f58985h = string;
            }
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.navigation.a2
        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof b) && super.equals(obj) && Intrinsics.g(this.f58985h, ((b) obj).f58985h);
        }

        @Override // androidx.navigation.a2
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this.f58985h;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @qd.l
        public final String v0() {
            String str = this.f58985h;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            Intrinsics.n(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        @qd.l
        public final b w0(@qd.l String className) {
            Intrinsics.p(className, "className");
            this.f58985h = className;
            return this;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@qd.l u3 navigatorProvider) {
            super(navigatorProvider.e(c.class));
            Intrinsics.p(navigatorProvider, "navigatorProvider");
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.fragment.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DialogFragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/navigation/fragment/c$c", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDialogFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$observer$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,319:1\n1755#2,3:320\n528#2,7:323\n388#2,7:331\n528#2,7:338\n1#3:330\n*S KotlinDebug\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$observer$1\n*L\n55#1:320,3\n70#1:323,7\n79#1:331,7\n95#1:338,7\n*E\n"})
    public static final class C0486c implements j0 {

        /* JADX INFO: renamed from: androidx.navigation.fragment.c$c$a */
        /* JADX INFO: compiled from: DialogFragmentNavigator.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58987a;

            static {
                int[] iArr = new int[d0.a.values().length];
                try {
                    iArr[d0.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[d0.a.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[d0.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[d0.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f58987a = iArr;
            }
        }

        C0486c() {
        }

        @Override // androidx.lifecycle.j0
        public void k(o0 source, d0.a event) {
            int iNextIndex;
            Intrinsics.p(source, "source");
            Intrinsics.p(event, "event");
            int i10 = a.f58987a[event.ordinal()];
            if (i10 == 1) {
                androidx.fragment.app.o oVar = (androidx.fragment.app.o) source;
                List<p0> value = c.this.e().c().getValue();
                if (!(value instanceof Collection) || !value.isEmpty()) {
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.g(((p0) it.next()).h(), oVar.getTag())) {
                            return;
                        }
                    }
                }
                oVar.dismiss();
                return;
            }
            Object obj = null;
            if (i10 == 2) {
                androidx.fragment.app.o oVar2 = (androidx.fragment.app.o) source;
                for (Object obj2 : c.this.e().d().getValue()) {
                    if (Intrinsics.g(((p0) obj2).h(), oVar2.getTag())) {
                        obj = obj2;
                    }
                }
                p0 p0Var = (p0) obj;
                if (p0Var != null) {
                    c.this.e().f(p0Var);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    return;
                }
                androidx.fragment.app.o oVar3 = (androidx.fragment.app.o) source;
                for (Object obj3 : c.this.e().d().getValue()) {
                    if (Intrinsics.g(((p0) obj3).h(), oVar3.getTag())) {
                        obj = obj3;
                    }
                }
                p0 p0Var2 = (p0) obj;
                if (p0Var2 != null) {
                    c.this.e().f(p0Var2);
                }
                oVar3.getLifecycle().g(this);
                return;
            }
            androidx.fragment.app.o oVar4 = (androidx.fragment.app.o) source;
            if (oVar4.requireDialog().isShowing()) {
                return;
            }
            List<p0> value2 = c.this.e().c().getValue();
            ListIterator<p0> listIterator = value2.listIterator(value2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (Intrinsics.g(listIterator.previous().h(), oVar4.getTag())) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            p0 p0Var3 = (p0) CollectionsKt.b3(value2, iNextIndex);
            if (!Intrinsics.g(CollectionsKt.A3(value2), p0Var3)) {
                oVar4.toString();
            }
            if (p0Var3 != null) {
                c.this.y(iNextIndex, p0Var3, false);
            }
        }
    }

    public c(@qd.l Context context, @qd.l FragmentManager fragmentManager) {
        Intrinsics.p(context, "context");
        Intrinsics.p(fragmentManager, "fragmentManager");
        this.f58980d = context;
        this.f58981e = fragmentManager;
        this.f58982f = new LinkedHashSet();
        this.f58983g = new C0486c();
        this.f58984h = new LinkedHashMap();
    }

    private final androidx.fragment.app.o u(p0 p0Var) {
        a2 a2VarF = p0Var.f();
        Intrinsics.n(a2VarF, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        b bVar = (b) a2VarF;
        String strV0 = bVar.v0();
        if (strV0.charAt(0) == '.') {
            strV0 = this.f58980d.getPackageName() + strV0;
        }
        Fragment fragmentInstantiate = this.f58981e.L0().instantiate(this.f58980d.getClassLoader(), strV0);
        Intrinsics.o(fragmentInstantiate, "instantiate(...)");
        if (!androidx.fragment.app.o.class.isAssignableFrom(fragmentInstantiate.getClass())) {
            throw new IllegalArgumentException(("Dialog destination " + bVar.v0() + " is not an instance of DialogFragment").toString());
        }
        androidx.fragment.app.o oVar = (androidx.fragment.app.o) fragmentInstantiate;
        oVar.setArguments(p0Var.b());
        oVar.getLifecycle().c(this.f58983g);
        this.f58984h.put(p0Var.h(), oVar);
        return oVar;
    }

    private final void w(p0 p0Var) {
        u(p0Var).show(this.f58981e, p0Var.h());
        p0 p0Var2 = (p0) CollectionsKt.A3(e().c().getValue());
        boolean zA2 = CollectionsKt.a2(e().d().getValue(), p0Var2);
        e().m(p0Var);
        if (p0Var2 == null || zA2) {
            return;
        }
        e().f(p0Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(c cVar, FragmentManager fragmentManager, Fragment childFragment) {
        Intrinsics.p(fragmentManager, "<unused var>");
        Intrinsics.p(childFragment, "childFragment");
        Set<String> set = cVar.f58982f;
        if (TypeIntrinsics.a(set).remove(childFragment.getTag())) {
            childFragment.getLifecycle().c(cVar.f58983g);
        }
        Map<String, androidx.fragment.app.o> map = cVar.f58984h;
        TypeIntrinsics.k(map).remove(childFragment.getTag());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(int i10, p0 p0Var, boolean z10) {
        p0 p0Var2 = (p0) CollectionsKt.b3(e().c().getValue(), i10 - 1);
        boolean zA2 = CollectionsKt.a2(e().d().getValue(), p0Var2);
        e().j(p0Var, z10);
        if (p0Var2 == null || zA2) {
            return;
        }
        e().f(p0Var2);
    }

    @Override // androidx.navigation.t3
    public a2 c() {
        return new b(this);
    }

    @Override // androidx.navigation.t3
    public void h(@qd.l List<p0> entries, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(entries, "entries");
        if (this.f58981e.i1()) {
            return;
        }
        Iterator<p0> it = entries.iterator();
        while (it.hasNext()) {
            w(it.next());
        }
    }

    @Override // androidx.navigation.t3
    public void j(@qd.l y3 state) {
        d0 lifecycle;
        Intrinsics.p(state, "state");
        super.j(state);
        for (p0 p0Var : state.c().getValue()) {
            androidx.fragment.app.o oVar = (androidx.fragment.app.o) this.f58981e.w0(p0Var.h());
            if (oVar == null || (lifecycle = oVar.getLifecycle()) == null) {
                this.f58982f.add(p0Var.h());
            } else {
                lifecycle.c(this.f58983g);
            }
        }
        this.f58981e.q(new androidx.fragment.app.o0() { // from class: androidx.navigation.fragment.b
            @Override // androidx.fragment.app.o0
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                c.x(this.f58977a, fragmentManager, fragment);
            }
        });
    }

    @Override // androidx.navigation.t3
    public void k(@qd.l p0 backStackEntry) {
        Intrinsics.p(backStackEntry, "backStackEntry");
        if (this.f58981e.i1()) {
            return;
        }
        androidx.fragment.app.o oVar = this.f58984h.get(backStackEntry.h());
        if (oVar == null) {
            Fragment fragmentW0 = this.f58981e.w0(backStackEntry.h());
            oVar = fragmentW0 instanceof androidx.fragment.app.o ? (androidx.fragment.app.o) fragmentW0 : null;
        }
        if (oVar != null) {
            oVar.getLifecycle().g(this.f58983g);
            oVar.dismiss();
        }
        u(backStackEntry).show(this.f58981e, backStackEntry.h());
        e().h(backStackEntry);
    }

    @Override // androidx.navigation.t3
    public void o(@qd.l p0 popUpTo, boolean z10) {
        Intrinsics.p(popUpTo, "popUpTo");
        if (this.f58981e.i1()) {
            return;
        }
        List<p0> value = e().c().getValue();
        int iIndexOf = value.indexOf(popUpTo);
        Iterator it = CollectionsKt.c5(value.subList(iIndexOf, value.size())).iterator();
        while (it.hasNext()) {
            Fragment fragmentW0 = this.f58981e.w0(((p0) it.next()).h());
            if (fragmentW0 != null) {
                ((androidx.fragment.app.o) fragmentW0).dismiss();
            }
        }
        y(iIndexOf, popUpTo, z10);
    }

    @qd.l
    public b t() {
        return new b(this);
    }

    @qd.l
    public final x0<List<p0>> v() {
        return e().c();
    }
}