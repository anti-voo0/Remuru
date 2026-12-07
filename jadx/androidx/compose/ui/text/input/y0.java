package androidx.compose.ui.text.input;

import androidx.compose.runtime.z2;
import androidx.compose.ui.text.n3;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldValue.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB)\b\u0016\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\u000bJ-\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b%\u0010\u0018¨\u0006'"}, d2 = {"Landroidx/compose/ui/text/input/y0;", "", "Landroidx/compose/ui/text/f;", "annotatedString", "Landroidx/compose/ui/text/t4;", "selection", "composition", "<init>", "(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/t4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "text", "(Ljava/lang/String;JLandroidx/compose/ui/text/t4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "f", "(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/t4;)Landroidx/compose/ui/text/input/y0;", "g", "(Ljava/lang/String;JLandroidx/compose/ui/text/t4;)Landroidx/compose/ui/text/input/y0;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/f;", "j", "()Landroidx/compose/ui/text/f;", "b", "J", "l", "()J", "c", "Landroidx/compose/ui/text/t4;", "k", "()Landroidx/compose/ui/text/t4;", "m", "d", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldValue.kt\nandroidx/compose/ui/text/input/TextFieldValue\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n73#2,2:199\n73#2,2:202\n1#3:201\n1#3:204\n*S KotlinDebug\n*F\n+ 1 TextFieldValue.kt\nandroidx/compose/ui/text/input/TextFieldValue\n*L\n162#1:199,2\n163#1:202,2\n162#1:201\n163#1:204\n*E\n"})
public final class y0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f36794e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.f f36796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f36797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final t4 f36798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f36793d = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<y0, Object> f36795f = androidx.compose.runtime.saveable.g0.e(new w0(), new x0());

    /* JADX INFO: compiled from: TextFieldValue.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/input/y0$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/input/y0;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<y0, Object> a() {
            return y0.f36795f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ y0(androidx.compose.ui.text.f fVar, long j10, t4 t4Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, j10, t4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(androidx.compose.runtime.saveable.h0 h0Var, y0 y0Var) {
        return CollectionsKt.t(n3.d2(y0Var.f36796a, n3.v1(), h0Var), n3.d2(t4.b(y0Var.f36797b), n3.E1(t4.f37106b), h0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y0 d(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.f, Object> d0VarV1 = n3.v1();
        Boolean bool = Boolean.FALSE;
        t4 t4VarB = null;
        androidx.compose.ui.text.f fVarB = ((!Intrinsics.g(obj2, bool) || (d0VarV1 instanceof androidx.compose.ui.text.n0)) && obj2 != null) ? d0VarV1.b(obj2) : null;
        Intrinsics.m(fVarB);
        Object obj3 = list.get(1);
        androidx.compose.runtime.saveable.d0<t4, Object> d0VarE1 = n3.E1(t4.f37106b);
        if ((!Intrinsics.g(obj3, bool) || (d0VarE1 instanceof androidx.compose.ui.text.n0)) && obj3 != null) {
            t4VarB = d0VarE1.b(obj3);
        }
        Intrinsics.m(t4VarB);
        return new y0(fVarB, t4VarB.r(), (t4) null, 4, (DefaultConstructorMarker) null);
    }

    public static y0 h(y0 y0Var, androidx.compose.ui.text.f fVar, long j10, t4 t4Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fVar = y0Var.f36796a;
        }
        if ((i10 & 2) != 0) {
            j10 = y0Var.f36797b;
        }
        if ((i10 & 4) != 0) {
            t4Var = y0Var.f36798c;
        }
        y0Var.getClass();
        return new y0(fVar, j10, t4Var);
    }

    public static /* synthetic */ y0 i(y0 y0Var, String str, long j10, t4 t4Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = y0Var.f36797b;
        }
        if ((i10 & 4) != 0) {
            t4Var = y0Var.f36798c;
        }
        return y0Var.g(str, j10, t4Var);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return t4.g(this.f36797b, y0Var.f36797b) && Intrinsics.g(this.f36798c, y0Var.f36798c) && Intrinsics.g(this.f36796a, y0Var.f36796a);
    }

    @qd.l
    public final y0 f(@qd.l androidx.compose.ui.text.f fVar, long j10, @qd.m t4 t4Var) {
        return new y0(fVar, j10, t4Var);
    }

    @qd.l
    public final y0 g(@qd.l String str, long j10, @qd.m t4 t4Var) {
        return new y0(new androidx.compose.ui.text.f(str, null, 2, null), j10, t4Var);
    }

    public int hashCode() {
        int iO = (t4.o(this.f36797b) + (this.f36796a.hashCode() * 31)) * 31;
        t4 t4Var = this.f36798c;
        return iO + (t4Var != null ? Long.hashCode(t4Var.r()) : 0);
    }

    @qd.l
    public final androidx.compose.ui.text.f j() {
        return this.f36796a;
    }

    @qd.m
    public final t4 k() {
        return this.f36798c;
    }

    public final long l() {
        return this.f36797b;
    }

    @qd.l
    public final String m() {
        return this.f36796a.m();
    }

    @qd.l
    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.f36796a) + "', selection=" + ((Object) t4.q(this.f36797b)) + ", composition=" + this.f36798c + ')';
    }

    public /* synthetic */ y0(String str, long j10, t4 t4Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, t4Var);
    }

    private y0(androidx.compose.ui.text.f fVar, long j10, t4 t4Var) {
        this.f36796a = fVar;
        this.f36797b = u4.c(j10, 0, fVar.m().length());
        this.f36798c = t4Var != null ? t4.b(u4.c(t4Var.r(), 0, fVar.m().length())) : null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public y0(androidx.compose.ui.text.f fVar, long j10, t4 t4Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 2) != 0) {
            t4.f37106b.getClass();
            j10 = t4.f37107c;
        }
        this(fVar, j10, (i10 & 4) != 0 ? null : t4Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public y0(String str, long j10, t4 t4Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i10 & 1) != 0 ? "" : str;
        if ((i10 & 2) != 0) {
            t4.f37106b.getClass();
            j10 = t4.f37107c;
        }
        this(str, j10, (i10 & 4) != 0 ? null : t4Var);
    }

    private y0(String str, long j10, t4 t4Var) {
        this(new androidx.compose.ui.text.f(str, null, 2, null), j10, t4Var);
    }
}