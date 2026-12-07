package androidx.navigationevent;

import androidx.navigationevent.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.flow.z0;

/* JADX INFO: compiled from: NavigationEventProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\n0\tH\u0082\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0003J\u001d\u0010\u0015\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00122\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\u001c\u0010\u0016J%\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J)\u0010%\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J%\u0010'\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b'\u0010&J'\u0010*\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b,\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00100R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020/028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u00109\u001a\b\u0012\u0004\u0012\u0002080.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00100R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u000208028\u0006¢\u0006\f\n\u0004\b,\u00104\u001a\u0004\b:\u00106R\u001e\u0010>\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010=R\u001e\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010=R\u001c\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010@R\u001c\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bB\u0010C\u0012\u0004\bD\u0010\u0003R\u0018\u0010G\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001d0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010IR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001d0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010IR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001d0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010IR\u0016\u0010N\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010MR\u0016\u0010O\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010MR\u0016\u0010P\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010M¨\u0006Q"}, d2 = {"Landroidx/navigationevent/i;", "", "<init>", "()V", "", "direction", "Landroidx/navigationevent/e;", "q", "(I)Landroidx/navigationevent/e;", "Lkotlin/Function1;", "", "predicate", "i", "(Lkotlin/jvm/functions/Function1;)Landroidx/navigationevent/e;", "", "Landroidx/navigationevent/g;", "p", "()Ljava/util/List;", "", "m", "handler", "s", "(Landroidx/navigationevent/e;)V", "Landroidx/navigationevent/c;", "dispatcher", "priority", "a", "(Landroidx/navigationevent/c;Landroidx/navigationevent/e;I)V", "n", "Landroidx/navigationevent/h;", "input", "c", "(Landroidx/navigationevent/c;Landroidx/navigationevent/h;I)V", "o", "(Landroidx/navigationevent/h;)V", "Landroidx/navigationevent/b;", "event", "g", "(Landroidx/navigationevent/h;ILandroidx/navigationevent/b;)V", "f", "Landroidx/navigationevent/l;", "onBackCompletedFallback", "e", "(Landroidx/navigationevent/h;ILandroidx/navigationevent/l;)V", "d", "(Landroidx/navigationevent/h;I)V", "Lkotlinx/coroutines/flow/i0;", "Landroidx/navigationevent/j;", "Lkotlinx/coroutines/flow/i0;", "_transitionState", "Lkotlinx/coroutines/flow/x0;", "b", "Lkotlinx/coroutines/flow/x0;", "l", "()Lkotlinx/coroutines/flow/x0;", "transitionState", "Landroidx/navigationevent/f;", "_history", "j", "history", "Lkotlin/collections/ArrayDeque;", "Lkotlin/collections/ArrayDeque;", "overlayHandlers", "defaultHandlers", "Landroidx/navigationevent/e;", "inProgressHandler", "h", "I", "k", "inProgressDirection", "Landroidx/navigationevent/h;", "inProgressInput", "", "Ljava/util/Set;", "unspecifiedInputs", "defaultInputs", "overlayInputs", "Z", "hasEnabledDefaultHandlers", "hasEnabledOverlayHandlers", "hasEnabledAnyHandlers", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationEventProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationEventProcessor.kt\nandroidx/navigationevent/NavigationEventProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,626:1\n577#1:633\n577#1:636\n577#1:639\n1755#2,3:627\n1755#2,3:630\n295#2,2:634\n295#2,2:637\n295#2,2:640\n295#2,2:642\n*S KotlinDebug\n*F\n+ 1 NavigationEventProcessor.kt\nandroidx/navigationevent/NavigationEventProcessor\n*L\n555#1:633\n556#1:636\n557#1:639\n173#1:627,3\n174#1:630,3\n555#1:634,2\n556#1:637,2\n557#1:640,2\n577#1:642,2\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final i0<j> f59551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x0<j> f59552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final i0<f> f59553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final x0<f> f59554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ArrayDeque<e<?>> f59555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final ArrayDeque<e<?>> f59556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private e<?> f59557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f59558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private h f59559i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final Set<h> f59560j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Set<h> f59561k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final Set<h> f59562l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f59563m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f59564n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f59565o;

    public i() {
        i0<j> i0VarA = z0.a(j.c.f59570e);
        this.f59551a = i0VarA;
        this.f59552b = kotlinx.coroutines.flow.k.l(i0VarA);
        i0<f> i0VarA2 = z0.a(new f());
        this.f59553c = i0VarA2;
        this.f59554d = kotlinx.coroutines.flow.k.l(i0VarA2);
        this.f59555e = new ArrayDeque<>();
        this.f59556f = new ArrayDeque<>();
        this.f59560j = new LinkedHashSet();
        this.f59561k = new LinkedHashSet();
        this.f59562l = new LinkedHashSet();
    }

    public static /* synthetic */ void b(i iVar, c cVar, e eVar, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 1;
        }
        iVar.a(cVar, eVar, i10);
    }

    public static /* synthetic */ void h(i iVar, h hVar, int i10, b bVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            bVar = null;
        }
        iVar.g(hVar, i10, bVar);
    }

    private final e<?> i(Function1<? super e<?>, Boolean> function1) {
        e<?> eVar;
        e<?> next;
        Iterator<e<?>> it = this.f59555e.iterator();
        while (true) {
            eVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (function1.invoke(next).booleanValue()) {
                break;
            }
        }
        e<?> eVar2 = next;
        if (eVar2 != null) {
            return eVar2;
        }
        Iterator<e<?>> it2 = this.f59556f.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            e<?> next2 = it2.next();
            if (function1.invoke(next2).booleanValue()) {
                eVar = next2;
                break;
            }
        }
        return eVar;
    }

    private static /* synthetic */ void k() {
    }

    private final List<g> p() {
        ArrayList arrayList = new ArrayList();
        for (e<?> eVar : this.f59555e) {
            if (eVar.n() && !eVar.i().isEmpty()) {
                arrayList.addAll(eVar.i());
            }
        }
        for (e<?> eVar2 : this.f59556f) {
            if (eVar2.n() && !eVar2.i().isEmpty()) {
                arrayList.addAll(eVar2.i());
            }
        }
        return arrayList;
    }

    private final e<?> q(int i10) {
        e<?> next;
        e<?> next2;
        e<?> next3;
        e<?> eVar = null;
        if (i10 == -1) {
            Iterator<e<?>> it = this.f59555e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.n()) {
                    break;
                }
            }
            e<?> eVar2 = next;
            if (eVar2 != null) {
                return eVar2;
            }
            Iterator<e<?>> it2 = this.f59556f.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                e<?> next4 = it2.next();
                if (next4.n()) {
                    eVar = next4;
                    break;
                }
            }
            return eVar;
        }
        if (i10 == 0) {
            Iterator<e<?>> it3 = this.f59555e.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                e<?> eVar3 = next2;
                if (eVar3.n() || eVar3.o()) {
                    break;
                }
            }
            e<?> eVar4 = next2;
            if (eVar4 != null) {
                return eVar4;
            }
            for (e<?> eVar5 : this.f59556f) {
                e<?> eVar6 = eVar5;
                if (eVar6.n() || eVar6.o()) {
                    eVar = eVar5;
                    break;
                }
            }
            return eVar;
        }
        if (i10 != 1) {
            throw new IllegalStateException(("Unsupported direction: '" + i10 + "'.").toString());
        }
        Iterator<e<?>> it4 = this.f59555e.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
            if (next3.o()) {
                break;
            }
        }
        e<?> eVar7 = next3;
        if (eVar7 != null) {
            return eVar7;
        }
        Iterator<e<?>> it5 = this.f59556f.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            e<?> next5 = it5.next();
            if (next5.o()) {
                eVar = next5;
                break;
            }
        }
        return eVar;
    }

    static /* synthetic */ e r(i iVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return iVar.q(i10);
    }

    public final void a(@qd.l c dispatcher, @qd.l e<?> handler, int i10) {
        Intrinsics.p(dispatcher, "dispatcher");
        Intrinsics.p(handler, "handler");
        if (handler.k() != null) {
            throw new IllegalArgumentException(("Handler '" + handler + "' is already registered with a dispatcher").toString());
        }
        if (i10 == 0) {
            this.f59555e.addFirst(handler);
        } else {
            if (i10 != 1) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported priority value: ", i10));
            }
            this.f59556f.addFirst(handler);
        }
        handler.z(dispatcher);
        m();
    }

    public final void c(@qd.l c dispatcher, @qd.l h input, int i10) {
        Intrinsics.p(dispatcher, "dispatcher");
        Intrinsics.p(input, "input");
        if (input.m() == null) {
            (i10 != 0 ? i10 != 1 ? this.f59560j : this.f59561k : this.f59562l).add(input);
            input.r(dispatcher);
            input.n(dispatcher);
            input.k(this.f59554d.getValue());
            input.o(i10 != 0 ? i10 != 1 ? this.f59565o : this.f59563m : this.f59564n);
            return;
        }
        throw new IllegalArgumentException(("Input '" + input + "' is already added to dispatcher " + input.m() + org.apache.commons.io.j.f116242a).toString());
    }

    public final void d(@qd.l h input, int i10) {
        Intrinsics.p(input, "input");
        if (input.equals(this.f59559i) && i10 == this.f59558h) {
            e<?> eVarQ = this.f59557g;
            if (eVarQ == null) {
                eVarQ = q(i10);
            }
            this.f59557g = null;
            this.f59558h = 0;
            this.f59559i = null;
            if (i10 != -1) {
                if (i10 == 1 && eVarQ != null) {
                    eVarQ.e();
                }
            } else if (eVarQ != null) {
                eVarQ.a();
            }
            this.f59551a.setValue(j.c.f59570e);
        }
    }

    public final void e(@qd.l h input, int i10, @qd.m l lVar) {
        Intrinsics.p(input, "input");
        if (input.equals(this.f59559i) && i10 == this.f59558h) {
            e<?> eVarQ = this.f59557g;
            if (eVarQ == null) {
                eVarQ = q(i10);
            }
            this.f59557g = null;
            this.f59558h = 0;
            this.f59559i = null;
            if (i10 != -1) {
                if (i10 == 1 && eVarQ != null) {
                    eVarQ.f();
                }
            } else if (eVarQ != null) {
                eVarQ.b();
            } else if (lVar != null) {
                lVar.a();
            }
            this.f59551a.setValue(j.c.f59570e);
        }
    }

    public final void f(@qd.l h input, int i10, @qd.l b event) {
        Intrinsics.p(input, "input");
        Intrinsics.p(event, "event");
        if (input.equals(this.f59559i) && i10 == this.f59558h) {
            e<?> eVarQ = this.f59557g;
            if (eVarQ == null) {
                eVarQ = q(i10);
            }
            if (i10 != -1) {
                if (i10 == 1 && eVarQ != null) {
                    eVarQ.g(event);
                }
            } else if (eVarQ != null) {
                eVarQ.c(event);
            }
            this.f59551a.setValue(new j.d(event, i10));
        }
    }

    public final void g(@qd.l h input, int i10, @qd.m b bVar) {
        Intrinsics.p(input, "input");
        if (this.f59558h != 0) {
            return;
        }
        e<?> eVarQ = q(i10);
        this.f59557g = eVarQ;
        this.f59558h = i10;
        this.f59559i = input;
        if (bVar != null) {
            if (i10 != -1) {
                if (i10 == 1 && eVarQ != null) {
                    eVarQ.h(bVar);
                }
            } else if (eVarQ != null) {
                eVarQ.d(bVar);
            }
            this.f59551a.setValue(new j.d(bVar, i10));
        }
    }

    @qd.l
    public final x0<f> j() {
        return this.f59554d;
    }

    @qd.l
    public final x0<j> l() {
        return this.f59552b;
    }

    public final void m() {
        boolean z10;
        boolean z11;
        ArrayDeque<e<?>> arrayDeque = this.f59555e;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            for (e<?> eVar : arrayDeque) {
                if (eVar.n() || eVar.o()) {
                    z10 = true;
                    break;
                }
            }
            z10 = false;
        } else {
            z10 = false;
        }
        ArrayDeque<e<?>> arrayDeque2 = this.f59556f;
        if (arrayDeque2 == null || !arrayDeque2.isEmpty()) {
            for (e<?> eVar2 : arrayDeque2) {
                if (eVar2.n() || eVar2.o()) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        } else {
            z11 = false;
        }
        boolean z12 = z10 || z11;
        boolean z13 = this.f59564n != z10;
        boolean z14 = this.f59563m != z11;
        boolean z15 = this.f59565o != z12;
        if (z13) {
            Iterator<h> it = this.f59562l.iterator();
            while (it.hasNext()) {
                it.next().o(z10);
            }
        }
        if (z14) {
            Iterator<h> it2 = this.f59561k.iterator();
            while (it2.hasNext()) {
                it2.next().o(z11);
            }
        }
        if (z15) {
            Iterator<h> it3 = this.f59560j.iterator();
            while (it3.hasNext()) {
                it3.next().o(z12);
            }
        }
        this.f59564n = z10;
        this.f59563m = z11;
        this.f59565o = z12;
        e<?> eVarR = this.f59557g;
        if (eVarR == null) {
            eVarR = r(this, 0, 1, null);
        }
        s(eVarR);
    }

    public final void n(@qd.l e<?> handler) {
        Intrinsics.p(handler, "handler");
        if (handler.equals(this.f59557g)) {
            int i10 = this.f59558h;
            if (i10 == -1) {
                handler.a();
            } else if (i10 == 1) {
                handler.e();
            }
            this.f59557g = null;
            this.f59558h = 0;
            this.f59559i = null;
        }
        this.f59555e.remove(handler);
        this.f59556f.remove(handler);
        handler.z(null);
        m();
    }

    public final void o(@qd.l h input) {
        Intrinsics.p(input, "input");
        this.f59562l.remove(input);
        this.f59561k.remove(input);
        this.f59560j.remove(input);
        input.r(null);
        input.q();
    }

    public final void s(@qd.m e<?> eVar) {
        e<?> eVarR = this.f59557g;
        if (eVarR == null) {
            eVarR = r(this, 0, 1, null);
        }
        if (Intrinsics.g(eVarR, eVar)) {
            f fVar = eVarR == null ? new f() : new f(eVarR.j(), p(), eVarR.l());
            if (Intrinsics.g(this.f59553c.getValue(), fVar)) {
                return;
            }
            this.f59553c.setValue(fVar);
            for (h hVar : this.f59562l) {
                hVar.getClass();
                hVar.p(fVar);
            }
            for (h hVar2 : this.f59561k) {
                hVar2.getClass();
                hVar2.p(fVar);
            }
            for (h hVar3 : this.f59560j) {
                hVar3.getClass();
                hVar3.p(fVar);
            }
        }
    }
}