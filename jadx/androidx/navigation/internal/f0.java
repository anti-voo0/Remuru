package androidx.navigation.internal;

import androidx.annotation.c1;
import androidx.camera.camera2.internal.o3;
import androidx.collection.q3;
import androidx.collection.s3;
import androidx.navigation.a2;
import androidx.navigation.g2;
import androidx.navigation.k0;
import androidx.navigation.y1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NavGraphImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010)\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00192\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\u00020\u00192\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0 \"\u00020\u000bH\u0000¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&J7\u0010(\u001a\u0004\u0018\u00010\u000b2\u0006\u0010$\u001a\u00020#2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030,H\u0000¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u0004\u0018\u00010\u000b\"\u0004\b\u0000\u0010/2\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b0\u00101J!\u00103\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00102\u001a\u00020\bH\u0001¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b05H\u0000¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00192\u0006\u00108\u001a\u00020\u0002H\u0000¢\u0006\u0004\b9\u0010\u0005J\u0017\u0010:\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000bH\u0000¢\u0006\u0004\b:\u0010\u001bJ\u000f\u0010;\u001a\u00020\u0019H\u0000¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006H\u0000¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u00192\u0006\u0010@\u001a\u00020#H\u0000¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00192\u0006\u0010C\u001a\u00020\u0006H\u0000¢\u0006\u0004\bD\u0010EJ'\u0010F\u001a\u00020\u0019\"\b\b\u0000\u0010/*\u00020\u00012\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0000¢\u0006\u0004\bF\u0010GJ!\u0010H\u001a\u00020\u0019\"\b\b\u0000\u0010/*\u00020\u00012\u0006\u0010C\u001a\u00028\u0000H\u0000¢\u0006\u0004\bH\u0010IJ7\u0010N\u001a\u00020\u0019\"\u0004\b\u0000\u0010/2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000J2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060LH\u0000¢\u0006\u0004\bN\u0010OR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0T8AX\u0080\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\"\u0010@\u001a\u00020#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010F\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010BR$\u0010`\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010ER.\u0010c\u001a\u0004\u0018\u00010\u00062\b\u0010C\u001a\u0004\u0018\u00010\u00068\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\\\u001a\u0004\ba\u0010^\"\u0004\bb\u0010ER$\u0010f\u001a\u00020#2\u0006\u0010@\u001a\u00020#8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bd\u0010Z\"\u0004\be\u0010BR\u0014\u0010h\u001a\u00020\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010^¨\u0006i"}, d2 = {"Landroidx/navigation/internal/f0;", "", "Landroidx/navigation/g2;", "graph", "<init>", "(Landroidx/navigation/g2;)V", "", "route", "", "searchChildren", "searchParent", "Landroidx/navigation/a2;", "lastVisited", "Landroidx/navigation/a2$c;", "z", "(Ljava/lang/String;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;", "bestMatch", "Landroidx/navigation/y1;", "navDeepLinkRequest", "y", "(Landroidx/navigation/a2$c;Landroidx/navigation/y1;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;", "superBestMatch", "x", "(Landroidx/navigation/a2$c;Landroidx/navigation/y1;)Landroidx/navigation/a2$c;", "node", "", "d", "(Landroidx/navigation/a2;)V", "", "nodes", "e", "(Ljava/util/Collection;)V", "", "f", "([Landroidx/navigation/a2;)V", "", "resId", "h", "(I)Landroidx/navigation/a2;", "matchingDest", "m", "(ILandroidx/navigation/a2;ZLandroidx/navigation/a2;)Landroidx/navigation/a2;", "j", "(Ljava/lang/String;)Landroidx/navigation/a2;", "Lkotlin/reflect/KClass;", "l", "(Lkotlin/reflect/KClass;)Landroidx/navigation/a2;", "T", "i", "(Ljava/lang/Object;)Landroidx/navigation/a2;", "searchParents", "k", "(Ljava/lang/String;Z)Landroidx/navigation/a2;", "", "w", "()Ljava/util/Iterator;", "other", "c", "A", "g", "()V", "superName", "o", "(Ljava/lang/String;)Ljava/lang/String;", "startDestId", "F", "(I)V", "startDestRoute", "H", "(Ljava/lang/String;)V", "I", "(Lkotlin/reflect/KClass;)V", "G", "(Ljava/lang/Object;)V", "Lkotlinx/serialization/j;", "serializer", "Lkotlin/Function1;", "parseRoute", "J", "(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function1;)V", "a", "Landroidx/navigation/g2;", "p", "()Landroidx/navigation/g2;", "Landroidx/collection/q3;", "b", "Landroidx/collection/q3;", "q", "()Landroidx/collection/q3;", "s", "()I", "B", "Ljava/lang/String;", "t", "()Ljava/lang/String;", "C", "startDestIdName", "v", "L", "startDestinationRoute", "u", "K", "startDestinationId", "r", "startDestDisplayName", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavGraphImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphImpl.kt\nandroidx/navigation/internal/NavGraphImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,372:1\n1611#2,9:373\n1863#2:382\n1864#2:384\n1620#2:385\n1611#2,9:386\n1863#2:395\n1864#2:397\n1620#2:398\n1246#2,4:404\n1#3:383\n1#3:396\n1#3:399\n183#4,2:400\n462#5:402\n412#5:403\n*S KotlinDebug\n*F\n+ 1 NavGraphImpl.kt\nandroidx/navigation/internal/NavGraphImpl\n*L\n55#1:373,9\n55#1:382\n55#1:384\n55#1:385\n94#1:386,9\n94#1:395\n94#1:397\n94#1:398\n322#1:404,4\n55#1:383\n94#1:396\n221#1:400,2\n322#1:402\n322#1:403\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final g2 f59138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final q3<a2> f59139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f59140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private String f59141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private String f59142e;

    /* JADX INFO: compiled from: NavGraphImpl.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0016\u0010\u0010\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/navigation/internal/f0$a", "", "Landroidx/navigation/a2;", "", "hasNext", "()Z", "a", "()Landroidx/navigation/a2;", "", "remove", "()V", "", "I", "index", "b", "Z", "wentToNext", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavGraphImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphImpl.kt\nandroidx/navigation/internal/NavGraphImpl$iterator$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1#2:373\n*E\n"})
    public static final class a implements Iterator<a2>, KMutableIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f59143a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f59144b;

        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a2 next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f59144b = true;
            q3<a2> q3VarQ = f0.this.q();
            int i10 = this.f59143a + 1;
            this.f59143a = i10;
            return (a2) q3VarQ.y(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f59143a + 1 < f0.this.q().x();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f59144b) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            q3<a2> q3VarQ = f0.this.q();
            ((a2) q3VarQ.y(this.f59143a)).r0(null);
            q3VarQ.s(this.f59143a);
            this.f59143a--;
            this.f59144b = false;
        }
    }

    public f0(@qd.l g2 graph) {
        Intrinsics.p(graph, "graph");
        this.f59138a = graph;
        this.f59139b = new q3<>(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String D(a2 startDestination) {
        Intrinsics.p(startDestination, "startDestination");
        String strO = startDestination.O();
        Intrinsics.m(strO);
        return strO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String E(Object obj, a2 startDestination) {
        Intrinsics.p(startDestination, "startDestination");
        Map mapS = startDestination.s();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.j(mapS.size()));
        for (Map.Entry entry : mapS.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((k0) entry.getValue()).b());
        }
        return androidx.navigation.serialization.p.t(obj, linkedHashMap);
    }

    public static /* synthetic */ a2 n(f0 f0Var, int i10, a2 a2Var, boolean z10, a2 a2Var2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            a2Var2 = null;
        }
        return f0Var.m(i10, a2Var, z10, a2Var2);
    }

    public final void A(@qd.l a2 node) {
        Intrinsics.p(node, "node");
        int iJ = this.f59139b.j(node.E());
        if (iJ >= 0) {
            ((a2) this.f59139b.y(iJ)).r0(null);
            this.f59139b.s(iJ);
        }
    }

    public final void B(int i10) {
        this.f59140c = i10;
    }

    public final void C(@qd.m String str) {
        this.f59141d = str;
    }

    public final void F(int i10) {
        K(i10);
    }

    public final <T> void G(@qd.l final T startDestRoute) {
        Intrinsics.p(startDestRoute, "startDestRoute");
        J(kotlinx.serialization.k0.i(Reflection.d(startDestRoute.getClass())), new Function1() { // from class: androidx.navigation.internal.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f0.E(startDestRoute, (a2) obj);
            }
        });
    }

    public final void H(@qd.l String startDestRoute) {
        Intrinsics.p(startDestRoute, "startDestRoute");
        L(startDestRoute);
    }

    public final <T> void I(@qd.l KClass<T> startDestRoute) {
        Intrinsics.p(startDestRoute, "startDestRoute");
        J(kotlinx.serialization.k0.i(startDestRoute), new e0());
    }

    public final <T> void J(@qd.l kotlinx.serialization.j<T> serializer, @qd.l Function1<? super a2, String> parseRoute) {
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(parseRoute, "parseRoute");
        int iK = androidx.navigation.serialization.p.k(serializer);
        a2 a2VarH = h(iK);
        if (a2VarH != null) {
            L(parseRoute.invoke(a2VarH));
            this.f59140c = iK;
        } else {
            throw new IllegalStateException(("Cannot find startDestination " + serializer.a().h() + " from NavGraph. Ensure the starting NavDestination was added with route from KClass.").toString());
        }
    }

    public final void K(int i10) {
        if (i10 == this.f59138a.E()) {
            StringBuilder sbA = o3.a("Start destination ", i10, " cannot use the same id as the graph ");
            sbA.append(this.f59138a);
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        if (this.f59142e != null) {
            L(null);
        }
        this.f59140c = i10;
        this.f59141d = null;
    }

    public final void L(@qd.m String str) {
        int iHashCode;
        if (str == null) {
            iHashCode = 0;
        } else {
            if (str.equals(this.f59138a.O())) {
                StringBuilder sbA = androidx.appcompat.view.g.a("Start destination ", str, " cannot use the same route as the graph ");
                sbA.append(this.f59138a);
                throw new IllegalArgumentException(sbA.toString().toString());
            }
            if (StringsKt.O3(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            a2.f58648f.getClass();
            iHashCode = "android-app://androidx.navigation/".concat(str).hashCode();
        }
        this.f59140c = iHashCode;
        this.f59142e = str;
    }

    public final void c(@qd.l g2 other) {
        Intrinsics.p(other, "other");
        Iterator<a2> it = other.iterator();
        while (true) {
            a aVar = (a) it;
            if (!aVar.hasNext()) {
                return;
            }
            a2 next = aVar.next();
            aVar.remove();
            d(next);
        }
    }

    public final void d(@qd.l a2 node) {
        Intrinsics.p(node, "node");
        int iE = node.E();
        String strO = node.O();
        if (iE == 0 && strO == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (this.f59138a.O() != null && Intrinsics.g(strO, this.f59138a.O())) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + this.f59138a).toString());
        }
        if (iE == this.f59138a.E()) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + this.f59138a).toString());
        }
        a2 a2Var = (a2) this.f59139b.g(iE);
        if (a2Var == node) {
            return;
        }
        if (node.M() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (a2Var != null) {
            a2Var.r0(null);
        }
        node.r0(this.f59138a);
        this.f59139b.n(node.E(), node);
    }

    public final void e(@qd.l Collection<? extends a2> nodes) {
        Intrinsics.p(nodes, "nodes");
        for (a2 a2Var : nodes) {
            if (a2Var != null) {
                d(a2Var);
            }
        }
    }

    public final void f(@qd.l a2... nodes) {
        Intrinsics.p(nodes, "nodes");
        for (a2 a2Var : nodes) {
            d(a2Var);
        }
    }

    public final void g() {
        a aVar = new a();
        while (aVar.hasNext()) {
            aVar.next();
            aVar.remove();
        }
    }

    @qd.m
    public final a2 h(int i10) {
        return n(this, i10, this.f59138a, false, null, 8, null);
    }

    @qd.m
    public final <T> a2 i(@qd.m T t10) {
        if (t10 != null) {
            return h(androidx.navigation.serialization.p.k(kotlinx.serialization.k0.i(Reflection.d(t10.getClass()))));
        }
        return null;
    }

    @qd.m
    public final a2 j(@qd.m String str) {
        if (str == null || StringsKt.O3(str)) {
            return null;
        }
        return k(str, true);
    }

    @qd.m
    @c1({c1.a.LIBRARY_GROUP})
    public final a2 k(@qd.l String route, boolean z10) {
        Object next;
        Intrinsics.p(route, "route");
        Iterator it = SequencesKt.j(s3.k(this.f59139b)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            a2 a2Var = (a2) next;
            if (StringsKt.d2(a2Var.O(), route, false, 2, null) || a2Var.c0(route) != null) {
                break;
            }
        }
        a2 a2Var2 = (a2) next;
        if (a2Var2 != null) {
            return a2Var2;
        }
        if (!z10 || this.f59138a.M() == null) {
            return null;
        }
        g2 g2VarM = this.f59138a.M();
        Intrinsics.m(g2VarM);
        return g2VarM.C0(route);
    }

    @qd.m
    public final a2 l(@qd.l KClass<?> route) {
        Intrinsics.p(route, "route");
        return h(androidx.navigation.serialization.p.k(kotlinx.serialization.k0.i(route)));
    }

    @qd.m
    public final a2 m(int i10, @qd.m a2 a2Var, boolean z10, @qd.m a2 a2Var2) {
        a2 a2Var3 = (a2) this.f59139b.g(i10);
        if (a2Var2 != null) {
            if (Intrinsics.g(a2Var3, a2Var2) && Intrinsics.g(a2Var3.M(), a2Var2.M())) {
                return a2Var3;
            }
            a2Var3 = null;
        } else if (a2Var3 != null) {
            return a2Var3;
        }
        if (z10) {
            Iterator it = SequencesKt.j(s3.k(this.f59139b)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    a2Var3 = null;
                    break;
                }
                a2 a2Var4 = (a2) it.next();
                a2 a2VarF0 = (!(a2Var4 instanceof g2) || Intrinsics.g(a2Var4, a2Var)) ? null : ((g2) a2Var4).F0(i10, this.f59138a, true, a2Var2);
                if (a2VarF0 != null) {
                    a2Var3 = a2VarF0;
                    break;
                }
            }
        }
        if (a2Var3 != null) {
            return a2Var3;
        }
        if (this.f59138a.M() == null || Intrinsics.g(this.f59138a.M(), a2Var)) {
            return null;
        }
        g2 g2VarM = this.f59138a.M();
        Intrinsics.m(g2VarM);
        return g2VarM.F0(i10, this.f59138a, z10, a2Var2);
    }

    @qd.l
    public final String o(@qd.l String superName) {
        Intrinsics.p(superName, "superName");
        return this.f59138a.E() != 0 ? superName : "the root navigation";
    }

    @qd.l
    public final g2 p() {
        return this.f59138a;
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP})
    public final q3<a2> q() {
        return this.f59139b;
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP})
    public final String r() {
        if (this.f59141d == null) {
            String strValueOf = this.f59142e;
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.f59140c);
            }
            this.f59141d = strValueOf;
        }
        String str = this.f59141d;
        Intrinsics.m(str);
        return str;
    }

    public final int s() {
        return this.f59140c;
    }

    @qd.m
    public final String t() {
        return this.f59141d;
    }

    public final int u() {
        return this.f59140c;
    }

    @qd.m
    public final String v() {
        return this.f59142e;
    }

    @qd.l
    public final Iterator<a2> w() {
        return new a();
    }

    @qd.m
    @c1({c1.a.LIBRARY_GROUP})
    public final a2.c x(@qd.m a2.c cVar, @qd.l y1 navDeepLinkRequest) {
        Intrinsics.p(navDeepLinkRequest, "navDeepLinkRequest");
        return y(cVar, navDeepLinkRequest, true, false, this.f59138a);
    }

    @qd.m
    @c1({c1.a.LIBRARY_GROUP})
    public final a2.c y(@qd.m a2.c cVar, @qd.l y1 navDeepLinkRequest, boolean z10, boolean z11, @qd.l a2 lastVisited) {
        a2.c cVar2;
        Intrinsics.p(navDeepLinkRequest, "navDeepLinkRequest");
        Intrinsics.p(lastVisited, "lastVisited");
        a2.c cVarU0 = null;
        if (z10) {
            g2 g2Var = this.f59138a;
            ArrayList arrayList = new ArrayList();
            for (a2 a2Var : g2Var) {
                a2.c cVarA0 = !Intrinsics.g(a2Var, lastVisited) ? a2Var.a0(navDeepLinkRequest) : null;
                if (cVarA0 != null) {
                    arrayList.add(cVarA0);
                }
            }
            cVar2 = (a2.c) CollectionsKt.U3(arrayList);
        } else {
            cVar2 = null;
        }
        g2 g2VarM = this.f59138a.M();
        if (g2VarM != null && z11 && !g2VarM.equals(lastVisited)) {
            cVarU0 = g2VarM.U0(navDeepLinkRequest, z10, true, this.f59138a);
        }
        return (a2.c) CollectionsKt.U3(CollectionsKt.S(cVar, cVar2, cVarU0));
    }

    @qd.m
    @c1({c1.a.LIBRARY_GROUP})
    public final a2.c z(@qd.l String route, boolean z10, boolean z11, @qd.l a2 lastVisited) {
        a2.c cVar;
        Intrinsics.p(route, "route");
        Intrinsics.p(lastVisited, "lastVisited");
        a2.c cVarC0 = this.f59138a.c0(route);
        a2.c cVarW0 = null;
        if (z10) {
            g2 g2Var = this.f59138a;
            ArrayList arrayList = new ArrayList();
            for (a2 a2Var : g2Var) {
                a2.c cVarW02 = Intrinsics.g(a2Var, lastVisited) ? null : a2Var instanceof g2 ? ((g2) a2Var).W0(route, true, false, this.f59138a) : a2Var.c0(route);
                if (cVarW02 != null) {
                    arrayList.add(cVarW02);
                }
            }
            cVar = (a2.c) CollectionsKt.U3(arrayList);
        } else {
            cVar = null;
        }
        g2 g2VarM = this.f59138a.M();
        if (g2VarM != null && z11 && !g2VarM.equals(lastVisited)) {
            cVarW0 = g2VarM.W0(route, z10, true, this.f59138a);
        }
        return (a2.c) CollectionsKt.U3(CollectionsKt.S(cVarC0, cVar, cVarW0));
    }
}