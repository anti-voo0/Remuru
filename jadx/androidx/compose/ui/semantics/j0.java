package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u001e\b\u0002\u0010\u0006\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bBC\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\rJ!\u0010\u0010\u001a\u0004\u0018\u00018\u00002\b\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J,\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0018\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u001dR0\u0010\u0006\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b%\u0010&R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b\u001e\u0010\u001d\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Landroidx/compose/ui/semantics/j0;", "T", "", "", "name", "Lkotlin/Function2;", "mergePolicy", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "", "isImportantForAccessibility", "(Ljava/lang/String;Z)V", "accessibilityExtraKey", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Ljava/lang/String;)V", "parentValue", "childValue", "f", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/ui/semantics/k0;", "thisRef", "Lkotlin/reflect/KProperty;", "property", "d", "(Landroidx/compose/ui/semantics/k0;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "value", "", "h", "(Landroidx/compose/ui/semantics/k0;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "c", "b", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "Z", "e", "()Z", "g", "(Ljava/lang/String;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class j0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35971e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f35972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<T, T, T> f35973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private String f35975d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0006\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u00012\b\u0010\u0002\u001a\u0004\u0018\u0001H\u00012\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "T", "parentValue", "childValue", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a extends Lambda implements Function2<T, T, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f35976b = new a(2);

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final T invoke(T t10, T t11) {
            return t10 == null ? t11 : t10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j0(@qd.l String str, @qd.l Function2<? super T, ? super T, ? extends T> function2) {
        this.f35972a = str;
        this.f35973b = function2;
    }

    @qd.m
    public final String a() {
        return this.f35975d;
    }

    @qd.l
    public final Function2<T, T, T> b() {
        return this.f35973b;
    }

    @qd.l
    public final String c() {
        return this.f35972a;
    }

    public final T d(@qd.l k0 k0Var, @qd.l KProperty<?> kProperty) {
        h0.d();
        throw null;
    }

    public final boolean e() {
        return this.f35974c;
    }

    @qd.m
    public final T f(@qd.m T t10, T t11) {
        return this.f35973b.invoke(t10, t11);
    }

    public final void g(@qd.m String str) {
        this.f35975d = str;
    }

    public final void h(@qd.l k0 k0Var, @qd.l KProperty<?> kProperty, T t10) {
        k0Var.b(this, t10);
    }

    @qd.l
    public String toString() {
        return "AccessibilityKey: " + this.f35972a;
    }

    public /* synthetic */ j0(String str, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? a.f35976b : function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j0(@qd.l String str, boolean z10) {
        this(str, (Function2) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        this.f35974c = z10;
    }

    public /* synthetic */ j0(String str, boolean z10, Function2 function2, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, function2, (i10 & 8) != 0 ? null : str2);
    }

    public j0(@qd.l String str, boolean z10, @qd.l Function2<? super T, ? super T, ? extends T> function2, @qd.m String str2) {
        this(str, function2);
        this.f35974c = z10;
        this.f35975d = str2;
    }
}