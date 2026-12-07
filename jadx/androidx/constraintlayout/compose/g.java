package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u001d\b\u0004\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\n\b\u0000\u0010\b*\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00028\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u001aR+\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f\"\u0004\b \u0010!\u0082\u0001\u0004#$%&¨\u0006'"}, d2 = {"Landroidx/constraintlayout/compose/g;", "", "", "Landroidx/constraintlayout/compose/q;", "targets", "<init>", "([Landroidx/constraintlayout/compose/q;)V", "Landroidx/constraintlayout/compose/n2;", "E", "initialValue", "", "nameOverride", "Lkotlin/properties/ObservableProperty;", "a", "(Landroidx/constraintlayout/compose/n2;Ljava/lang/String;)Lkotlin/properties/ObservableProperty;", "Landroidx/constraintlayout/core/parser/h;", "Landroidx/constraintlayout/core/parser/h;", "e", "()Landroidx/constraintlayout/core/parser/h;", "keyFramePropsObject", "Landroidx/constraintlayout/core/parser/a;", "b", "Landroidx/constraintlayout/core/parser/a;", "targetsContainer", "c", "d", "()Landroidx/constraintlayout/core/parser/a;", "framesContainer", "Landroidx/constraintlayout/compose/q0;", "<set-?>", "Lkotlin/properties/ObservableProperty;", "()Landroidx/constraintlayout/compose/q0;", "f", "(Landroidx/constraintlayout/compose/q0;)V", "easing", "Landroidx/constraintlayout/compose/u0;", "Landroidx/constraintlayout/compose/h1;", "Landroidx/constraintlayout/compose/j1;", "Landroidx/constraintlayout/compose/l1;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@s0
@SourceDebugExtension({"SMAP\nTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/BaseKeyFramesScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n1#2:970\n13579#3,2:971\n*S KotlinDebug\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/BaseKeyFramesScope\n*L\n286#1:971,2\n*E\n"})
public abstract class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final /* synthetic */ KProperty<Object>[] f37993e = {f.a(g.class, "easing", "getEasing()Landroidx/constraintlayout/compose/Easing;", 0)};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f37994f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f37995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.a f37996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.a f37997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f37998d;

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: TransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/constraintlayout/compose/g$a", "Lkotlin/properties/ObservableProperty;", "Lkotlin/reflect/KProperty;", "property", "oldValue", "newValue", "", "e", "(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/n2;Landroidx/constraintlayout/compose/n2;)V", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a<E> extends ObservableProperty<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f38000c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (TE;Ljava/lang/String;Landroidx/constraintlayout/compose/g;)V */
        a(n2 n2Var, String str, g gVar) {
            super(n2Var);
            this.f37999b = str;
            this.f38000c = gVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Incorrect types in method signature: (Lkotlin/reflect/KProperty<*>;TE;TE;)V */
        @Override // kotlin.properties.ObservableProperty
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(KProperty kProperty, n2 n2Var, n2 n2Var2) {
            String name = this.f37999b;
            if (name == null) {
                name = kProperty.getName();
            }
            if (n2Var2 != null) {
                this.f38000c.e().z0(name, n2Var2.getName());
            }
        }
    }

    public /* synthetic */ g(q[] qVarArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(qVarArr);
    }

    public static ObservableProperty b(g gVar, n2 n2Var, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addNameOnPropertyChange");
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        gVar.getClass();
        return new a(n2Var, str, gVar);
    }

    @qd.l
    public final <E extends n2> ObservableProperty<E> a(E e10, @qd.m String str) {
        return new a(e10, str, this);
    }

    @qd.l
    public final q0 c() {
        return (q0) this.f37998d.a(this, f37993e[0]);
    }

    @qd.l
    public final androidx.constraintlayout.core.parser.a d() {
        return this.f37997c;
    }

    @qd.l
    public final androidx.constraintlayout.core.parser.h e() {
        return this.f37995a;
    }

    public final void f(@qd.l q0 q0Var) {
        this.f37998d.b(this, f37993e[0], q0Var);
    }

    private g(q... qVarArr) {
        androidx.constraintlayout.core.parser.h hVar = new androidx.constraintlayout.core.parser.h(new char[0]);
        hVar.clear();
        this.f37995a = hVar;
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        this.f37996b = aVar;
        androidx.constraintlayout.core.parser.a aVar2 = new androidx.constraintlayout.core.parser.a(new char[0]);
        this.f37997c = aVar2;
        q0.f38268b.getClass();
        this.f37998d = new a(q0.f38270d, "transitionEasing", this);
        hVar.x0("target", aVar);
        hVar.x0("frames", aVar2);
        for (q qVar : qVarArr) {
            char[] charArray = qVar.c().toString().toCharArray();
            Intrinsics.o(charArray, "this as java.lang.String).toCharArray()");
            androidx.constraintlayout.core.parser.a aVar3 = this.f37996b;
            androidx.constraintlayout.core.parser.j jVar = new androidx.constraintlayout.core.parser.j(charArray);
            jVar.J(0L);
            jVar.E(((long) charArray.length) - 1);
            aVar3.Q(jVar);
        }
    }
}