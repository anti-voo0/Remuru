package androidx.constraintlayout.compose;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00028\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0004¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\n\b\u0000\u0010\u0012*\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00028\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR&\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001c\u0010\u001d\u0082\u0001\u0004\u001f !\"¨\u0006#"}, d2 = {"Landroidx/constraintlayout/compose/e;", "", "<init>", "()V", "Landroidx/constraintlayout/core/parser/c;", "", "", "propertiesSource", "", "h", "(Landroidx/constraintlayout/core/parser/c;Ljava/util/Map;)V", "T", "initialValue", "nameOverride", "Lkotlin/properties/ObservableProperty;", "d", "(Ljava/lang/Object;Ljava/lang/String;)Lkotlin/properties/ObservableProperty;", "Landroidx/constraintlayout/compose/n2;", "E", "b", "(Landroidx/constraintlayout/compose/n2;Ljava/lang/String;)Lkotlin/properties/ObservableProperty;", "container", "f", "(Landroidx/constraintlayout/core/parser/c;)V", "", "a", "Ljava/util/Map;", "keyFramePropertiesValue", "g", "()Ljava/util/Map;", "customPropertiesValue", "Landroidx/constraintlayout/compose/t0;", "Landroidx/constraintlayout/compose/g1;", "Landroidx/constraintlayout/compose/i1;", "Landroidx/constraintlayout/compose/k1;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@s0
@SourceDebugExtension({"SMAP\nTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/BaseKeyFrameScope\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,969:1\n215#2,2:970\n*S KotlinDebug\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/BaseKeyFrameScope\n*L\n488#1:970,2\n*E\n"})
public abstract class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37938c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<String, Object> f37939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<String, Object> f37940b;

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: TransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/constraintlayout/compose/e$a", "Lkotlin/properties/ObservableProperty;", "Lkotlin/reflect/KProperty;", "property", "oldValue", "newValue", "", "e", "(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/n2;Landroidx/constraintlayout/compose/n2;)V", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a<E> extends ObservableProperty<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f37942c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (TE;Ljava/lang/String;Landroidx/constraintlayout/compose/e;)V */
        a(n2 n2Var, String str, e eVar) {
            super(n2Var);
            this.f37941b = str;
            this.f37942c = eVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Incorrect types in method signature: (Lkotlin/reflect/KProperty<*>;TE;TE;)V */
        @Override // kotlin.properties.ObservableProperty
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(KProperty kProperty, n2 n2Var, n2 n2Var2) {
            String name = this.f37941b;
            if (name == null) {
                name = kProperty.getName();
            }
            if (n2Var2 != null) {
                this.f37942c.f37939a.put(name, n2Var2.getName());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: TransitionScope.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/constraintlayout/compose/e$b", "Lkotlin/properties/ObservableProperty;", "Lkotlin/reflect/KProperty;", "property", "oldValue", "newValue", "", "c", "(Lkotlin/reflect/KProperty;Ljava/lang/Object;Ljava/lang/Object;)V", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b<T> extends ObservableProperty<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f37943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37944c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(T t10, e eVar, String str) {
            super(t10);
            this.f37943b = eVar;
            this.f37944c = str;
        }

        @Override // kotlin.properties.ObservableProperty
        protected void c(KProperty<?> kProperty, T t10, T t11) {
            if (t11 != null) {
                Map map = this.f37943b.f37939a;
                String name = this.f37944c;
                if (name == null) {
                    name = kProperty.getName();
                }
                map.put(name, t11);
                return;
            }
            Map map2 = this.f37943b.f37939a;
            String name2 = this.f37944c;
            if (name2 == null) {
                name2 = kProperty.getName();
            }
            map2.remove(name2);
        }
    }

    public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static ObservableProperty c(e eVar, n2 n2Var, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addNameOnPropertyChange");
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        eVar.getClass();
        return new a(n2Var, str, eVar);
    }

    public static ObservableProperty e(e eVar, Object obj, String str, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addOnPropertyChange");
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        eVar.getClass();
        return new b(obj, eVar, str);
    }

    private final void h(androidx.constraintlayout.core.parser.c cVar, Map<String, ? extends Object> map) {
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            androidx.constraintlayout.core.parser.a aVarC0 = cVar.c0(key);
            if (value instanceof String) {
                char[] charArray = ((String) value).toCharArray();
                Intrinsics.o(charArray, "this as java.lang.String).toCharArray()");
                androidx.constraintlayout.core.parser.j jVar = new androidx.constraintlayout.core.parser.j(charArray);
                jVar.J(0L);
                jVar.E(((long) charArray.length) - 1);
                aVarC0.Q(jVar);
            } else if (value instanceof androidx.compose.ui.unit.i) {
                aVarC0.Q(new androidx.constraintlayout.core.parser.g(((androidx.compose.ui.unit.i) value).u()));
            } else if (value instanceof Number) {
                aVarC0.Q(new androidx.constraintlayout.core.parser.g(((Number) value).floatValue()));
            }
        }
    }

    @qd.l
    protected final <E extends n2> ObservableProperty<E> b(E e10, @qd.m String str) {
        return new a(e10, str, this);
    }

    @qd.l
    protected final <T> ObservableProperty<T> d(T t10, @qd.m String str) {
        return new b(t10, this, str);
    }

    public final void f(@qd.l androidx.constraintlayout.core.parser.c cVar) {
        h(cVar, this.f37939a);
        androidx.constraintlayout.core.parser.h hVarN0 = cVar.n0("custom");
        if (hVarN0 == null) {
            hVarN0 = new androidx.constraintlayout.core.parser.h(new char[0]);
            cVar.x0("custom", hVarN0);
        }
        h(hVarN0, this.f37940b);
    }

    @qd.l
    public final Map<String, Object> g() {
        return this.f37940b;
    }

    private e() {
        this.f37939a = new LinkedHashMap();
        this.f37940b = new LinkedHashMap();
    }
}