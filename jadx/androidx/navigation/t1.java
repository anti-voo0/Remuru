package androidx.navigation;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.internal.f0;
import androidx.navigation.t3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: NavDeepLinkBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u000269B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00002\u0010\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\b\b\u0001\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J+\u0010%\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#H\u0007¢\u0006\u0004\b%\u0010&J)\u0010)\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0010\b\u0002\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#H\u0007¢\u0006\u0004\b)\u0010*J+\u0010+\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#H\u0007¢\u0006\u0004\b+\u0010&J)\u0010-\u001a\u00020\u00002\u0006\u0010,\u001a\u00020'2\u0010\b\u0002\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#H\u0007¢\u0006\u0004\b-\u0010*J\u001d\u0010.\u001a\u00020\u00002\u000e\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#¢\u0006\u0004\b.\u0010/J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010=\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0016\u0010@\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010JR\u001e\u0010N\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Landroidx/navigation/t1;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/navigation/y0;", "navController", "(Landroidx/navigation/y0;)V", "", "destId", "Landroidx/navigation/a2;", "n", "(I)Landroidx/navigation/a2;", "", "A", "()V", "m", "Ljava/lang/Class;", "Landroid/app/Activity;", "activityClass", "r", "(Ljava/lang/Class;)Landroidx/navigation/t1;", "Landroid/content/ComponentName;", "componentName", "q", "(Landroid/content/ComponentName;)Landroidx/navigation/t1;", "navGraphId", "y", "(I)Landroidx/navigation/t1;", "Landroidx/navigation/g2;", "navGraph", "z", "(Landroidx/navigation/g2;)Landroidx/navigation/t1;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "t", "(ILandroid/os/Bundle;)Landroidx/navigation/t1;", "", "destRoute", "v", "(Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/t1;", "f", "route", "h", "p", "(Landroid/os/Bundle;)Landroidx/navigation/t1;", "Landroidx/core/app/q0;", "l", "()Landroidx/core/app/q0;", "Landroid/app/PendingIntent;", "k", "()Landroid/app/PendingIntent;", "a", "Landroid/content/Context;", "Landroidx/navigation/internal/h;", "b", "Landroidx/navigation/internal/h;", "o", "()Landroidx/navigation/internal/h;", "navContext", "c", "Landroid/app/Activity;", "activity", "Landroid/content/Intent;", "d", "Landroid/content/Intent;", "intent", "e", "Landroidx/navigation/g2;", "graph", "", "Landroidx/navigation/t1$a;", "Ljava/util/List;", "destinations", "g", "Landroid/os/Bundle;", "globalArgs", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDeepLinkBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLinkBuilder.android.kt\nandroidx/navigation/NavDeepLinkBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,394:1\n1#2:395\n90#3:396\n90#3:397\n*S KotlinDebug\n*F\n+ 1 NavDeepLinkBuilder.android.kt\nandroidx/navigation/NavDeepLinkBuilder\n*L\n338#1:396\n342#1:397\n*E\n"})
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f59355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.navigation.internal.h f59356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Activity f59357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Intent f59358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private g2 f59359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<a> f59360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private Bundle f59361g;

    /* JADX INFO: compiled from: NavDeepLinkBuilder.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/navigation/t1$a;", "", "", "destinationId", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "<init>", "(ILandroid/os/Bundle;)V", "a", "I", "b", "()I", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f59362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final Bundle f59363b;

        public a(int i10, @qd.m Bundle bundle) {
            this.f59362a = i10;
            this.f59363b = bundle;
        }

        @qd.m
        public final Bundle a() {
            return this.f59363b;
        }

        public final int b() {
            return this.f59362a;
        }
    }

    /* JADX INFO: compiled from: NavDeepLinkBuilder.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0006*\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/navigation/t1$b;", "Landroidx/navigation/u3;", "<init>", "()V", "Landroidx/navigation/t3;", "Landroidx/navigation/a2;", "T", "", "name", "f", "(Ljava/lang/String;)Landroidx/navigation/t3;", "d", "Landroidx/navigation/t3;", "mDestNavigator", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b extends u3 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final t3<a2> f59364d = new a();

        /* JADX INFO: compiled from: NavDeepLinkBuilder.android.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J=\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u000e\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"androidx/navigation/t1$b$a", "Landroidx/navigation/t3;", "Landroidx/navigation/a2;", "c", "()Landroidx/navigation/a2;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "g", "(Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)Landroidx/navigation/a2;", "", "p", "()Z", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a extends t3<a2> {
            a() {
            }

            @Override // androidx.navigation.t3
            public a2 c() {
                return new a2("permissive");
            }

            @Override // androidx.navigation.t3
            public a2 g(a2 destination, Bundle bundle, y2 y2Var, t3.a aVar) {
                Intrinsics.p(destination, "destination");
                throw new IllegalStateException("navigate is not supported");
            }

            @Override // androidx.navigation.t3
            public boolean p() {
                throw new IllegalStateException("popBackStack is not supported");
            }
        }

        public b() {
            b(new q2(this));
        }

        @Override // androidx.navigation.u3
        @qd.l
        public <T extends t3<? extends a2>> T f(@qd.l String name) {
            Intrinsics.p(name, "name");
            try {
                return (T) super.f(name);
            } catch (IllegalStateException unused) {
                t3<a2> t3Var = this.f59364d;
                Intrinsics.n(t3Var, "null cannot be cast to non-null type T of androidx.navigation.NavDeepLinkBuilder.PermissiveNavigatorProvider.getNavigator");
                return t3Var;
            }
        }
    }

    public t1(@qd.l Context context) {
        Intent launchIntentForPackage;
        Intrinsics.p(context, "context");
        this.f59355a = context;
        this.f59356b = new androidx.navigation.internal.h(context);
        Activity activity = (Activity) SequencesKt.i1(SequencesKt.S1(SequencesKt.t(context, new r1()), new s1()));
        this.f59357c = activity;
        if (activity != null) {
            launchIntentForPackage = new Intent(context, activity.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.f59358d = launchIntentForPackage;
        this.f59360f = new ArrayList();
    }

    private final void A() {
        Iterator<a> it = this.f59360f.iterator();
        while (it.hasNext()) {
            int iB = it.next().b();
            if (n(iB) == null) {
                StringBuilder sbA = androidx.appcompat.view.g.a("Navigation destination ", a2.f58648f.d(this.f59356b, iB), " cannot be found in the navigation graph ");
                sbA.append(this.f59359e);
                throw new IllegalArgumentException(sbA.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context c(Context it) {
        Intrinsics.p(it, "it");
        ContextWrapper contextWrapper = it instanceof ContextWrapper ? (ContextWrapper) it : null;
        if (contextWrapper != null) {
            return contextWrapper.getBaseContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Activity d(Context it) {
        Intrinsics.p(it, "it");
        if (it instanceof Activity) {
            return (Activity) it;
        }
        return null;
    }

    public static /* synthetic */ t1 i(t1 t1Var, int i10, Bundle bundle, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        t1Var.f(i10, bundle);
        return t1Var;
    }

    public static /* synthetic */ t1 j(t1 t1Var, String str, Bundle bundle, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        t1Var.h(str, bundle);
        return t1Var;
    }

    private final void m() {
        ArrayList arrayList = new ArrayList();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        a2 a2Var = null;
        for (a aVar : this.f59360f) {
            int iB = aVar.b();
            Bundle bundleA = aVar.a();
            a2 a2VarN = n(iB);
            if (a2VarN == null) {
                StringBuilder sbA = androidx.appcompat.view.g.a("Navigation destination ", a2.f58648f.d(this.f59356b, iB), " cannot be found in the navigation graph ");
                sbA.append(this.f59359e);
                throw new IllegalArgumentException(sbA.toString());
            }
            for (int i10 : a2VarN.m(a2Var)) {
                arrayList.add(Integer.valueOf(i10));
                arrayList2.add(bundleA);
            }
            a2Var = a2VarN;
        }
        this.f59358d.putExtra("android-support-nav:controller:deepLinkIds", CollectionsKt.Z5(arrayList));
        this.f59358d.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList2);
    }

    private final a2 n(@androidx.annotation.d0 int i10) {
        ArrayDeque arrayDeque = new ArrayDeque();
        g2 g2Var = this.f59359e;
        Intrinsics.m(g2Var);
        arrayDeque.addLast(g2Var);
        while (!arrayDeque.isEmpty()) {
            a2 a2Var = (a2) arrayDeque.removeFirst();
            if (a2Var.E() == i10) {
                return a2Var;
            }
            if (a2Var instanceof g2) {
                Iterator<a2> it = ((g2) a2Var).iterator();
                while (true) {
                    f0.a aVar = (f0.a) it;
                    if (aVar.hasNext()) {
                        arrayDeque.addLast(aVar.next());
                    }
                }
            }
        }
        return null;
    }

    public static /* synthetic */ t1 w(t1 t1Var, int i10, Bundle bundle, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        t1Var.t(i10, bundle);
        return t1Var;
    }

    public static /* synthetic */ t1 x(t1 t1Var, String str, Bundle bundle, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        t1Var.v(str, bundle);
        return t1Var;
    }

    @JvmOverloads
    @qd.l
    public final t1 e(@androidx.annotation.d0 int i10) {
        i(this, i10, null, 2, null);
        return this;
    }

    @JvmOverloads
    @qd.l
    public final t1 f(@androidx.annotation.d0 int i10, @qd.m Bundle bundle) {
        this.f59360f.add(new a(i10, bundle));
        if (this.f59359e != null) {
            A();
        }
        return this;
    }

    @JvmOverloads
    @qd.l
    public final t1 g(@qd.l String route) {
        Intrinsics.p(route, "route");
        h(route, null);
        return this;
    }

    @JvmOverloads
    @qd.l
    public final t1 h(@qd.l String route, @qd.m Bundle bundle) {
        Intrinsics.p(route, "route");
        List<a> list = this.f59360f;
        a2.f58648f.getClass();
        list.add(new a("android-app://androidx.navigation/".concat(route).hashCode(), bundle));
        if (this.f59359e != null) {
            A();
        }
        return this;
    }

    @qd.l
    public final PendingIntent k() {
        Bundle bundle = this.f59361g;
        int iE = bundle != null ? androidx.savedstate.f.e(bundle) : 0;
        Iterator<a> it = this.f59360f.iterator();
        while (true) {
            if (!it.hasNext()) {
                PendingIntent pendingIntentT = l().t(iE, 201326592, null);
                Intrinsics.m(pendingIntentT);
                return pendingIntentT;
            }
            a next = it.next();
            iE = (iE * 31) + next.b();
            Bundle bundleA = next.a();
            Integer numValueOf = bundleA != null ? Integer.valueOf(androidx.savedstate.f.e(bundleA)) : null;
            if (numValueOf != null) {
                iE = (iE * 31) + numValueOf.intValue();
            }
        }
    }

    @qd.l
    public final androidx.core.app.q0 l() {
        if (this.f59359e == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link");
        }
        if (this.f59360f.isEmpty()) {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link");
        }
        m();
        androidx.core.app.q0 q0VarJ = androidx.core.app.q0.j(this.f59355a);
        q0VarJ.c(new Intent(this.f59358d));
        int iO = q0VarJ.o();
        for (int i10 = 0; i10 < iO; i10++) {
            Intent intentL = q0VarJ.l(i10);
            if (intentL != null) {
                intentL.putExtra("android-support-nav:controller:deepLinkIntent", this.f59358d);
            }
        }
        return q0VarJ;
    }

    @qd.l
    public final androidx.navigation.internal.h o() {
        return this.f59356b;
    }

    @qd.l
    public final t1 p(@qd.m Bundle bundle) {
        this.f59361g = bundle;
        this.f59358d.putExtra("android-support-nav:controller:deepLinkExtras", bundle);
        return this;
    }

    @qd.l
    public final t1 q(@qd.l ComponentName componentName) {
        Intrinsics.p(componentName, "componentName");
        this.f59358d.setComponent(componentName);
        return this;
    }

    @qd.l
    public final t1 r(@qd.l Class<? extends Activity> activityClass) {
        Intrinsics.p(activityClass, "activityClass");
        q(new ComponentName(this.f59355a, activityClass));
        return this;
    }

    @JvmOverloads
    @qd.l
    public final t1 s(@androidx.annotation.d0 int i10) {
        w(this, i10, null, 2, null);
        return this;
    }

    @JvmOverloads
    @qd.l
    public final t1 t(@androidx.annotation.d0 int i10, @qd.m Bundle bundle) {
        this.f59360f.clear();
        this.f59360f.add(new a(i10, bundle));
        if (this.f59359e != null) {
            A();
        }
        return this;
    }

    @JvmOverloads
    @qd.l
    public final t1 u(@qd.l String destRoute) {
        Intrinsics.p(destRoute, "destRoute");
        v(destRoute, null);
        return this;
    }

    @JvmOverloads
    @qd.l
    public final t1 v(@qd.l String destRoute, @qd.m Bundle bundle) {
        Intrinsics.p(destRoute, "destRoute");
        this.f59360f.clear();
        List<a> list = this.f59360f;
        a2.f58648f.getClass();
        list.add(new a("android-app://androidx.navigation/".concat(destRoute).hashCode(), bundle));
        if (this.f59359e != null) {
            A();
        }
        return this;
    }

    @qd.l
    public final t1 y(@androidx.annotation.n0 int i10) {
        z(new x2(this.f59355a, new b()).b(i10));
        return this;
    }

    @qd.l
    public final t1 z(@qd.l g2 navGraph) {
        Intrinsics.p(navGraph, "navGraph");
        this.f59359e = navGraph;
        A();
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t1(@qd.l y0 navController) {
        this(navController.F());
        Intrinsics.p(navController, "navController");
        this.f59359e = navController.M();
    }
}