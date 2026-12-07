package androidx.compose.ui.text.input;

import androidx.compose.material3.ob;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EditProcessor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\b*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R$\u0010 \u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/ui/text/input/m;", "", "<init>", "()V", "", "Landroidx/compose/ui/text/input/j;", "editCommands", "failedCommand", "", "c", "(Ljava/util/List;Landroidx/compose/ui/text/input/j;)Ljava/lang/String;", "h", "(Landroidx/compose/ui/text/input/j;)Ljava/lang/String;", "Landroidx/compose/ui/text/input/y0;", "value", "Landroidx/compose/ui/text/input/g1;", "textInputSession", "", "g", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/g1;)V", "b", "(Ljava/util/List;)Landroidx/compose/ui/text/input/y0;", "i", "()Landroidx/compose/ui/text/input/y0;", "a", "Landroidx/compose/ui/text/input/y0;", "f", "mBufferState", "Landroidx/compose/ui/text/input/n;", "Landroidx/compose/ui/text/input/n;", "e", "()Landroidx/compose/ui/text/input/n;", "mBuffer", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nEditProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditProcessor.kt\nandroidx/compose/ui/text/input/EditProcessor\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n35#2,5:170\n1#3:175\n*S KotlinDebug\n*F\n+ 1 EditProcessor.kt\nandroidx/compose/ui/text/input/EditProcessor\n*L\n101#1:170,5\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36714c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private y0 f36715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private n f36716b;

    /* JADX WARN: Multi-variable type inference failed */
    public m() {
        androidx.compose.ui.text.f fVarU = androidx.compose.ui.text.l.u();
        t4.f37106b.getClass();
        y0 y0Var = new y0(fVarU, t4.f37107c, (t4) null, (DefaultConstructorMarker) null);
        this.f36715a = y0Var;
        this.f36716b = new n(y0Var.j(), this.f36715a.l(), (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    private final String c(List<? extends j> list, final j jVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error while applying EditCommand batch to buffer (length=" + this.f36716b.i() + ", composition=" + this.f36716b.e() + ", selection=" + ((Object) t4.q(this.f36716b.j())) + "):");
        sb2.append('\n');
        CollectionsKt.p3(list, sb2, "\n", null, null, 0, null, new Function1() { // from class: androidx.compose.ui.text.input.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m.d(jVar, this, (j) obj);
            }
        }, 60, null);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(j jVar, m mVar, j jVar2) {
        StringBuilder sbA = ob.a(jVar == jVar2 ? " > " : "   ");
        sbA.append(mVar.h(jVar2));
        return sbA.toString();
    }

    private final String h(j jVar) {
        if (jVar instanceof b) {
            StringBuilder sb2 = new StringBuilder("CommitTextCommand(text.length=");
            b bVar = (b) jVar;
            sb2.append(bVar.d().length());
            sb2.append(", newCursorPosition=");
            sb2.append(bVar.c());
            sb2.append(')');
            return sb2.toString();
        }
        if (jVar instanceof u0) {
            StringBuilder sb3 = new StringBuilder("SetComposingTextCommand(text.length=");
            u0 u0Var = (u0) jVar;
            sb3.append(u0Var.d().length());
            sb3.append(", newCursorPosition=");
            sb3.append(u0Var.c());
            sb3.append(')');
            return sb3.toString();
        }
        if (jVar instanceof t0) {
            return ((t0) jVar).toString();
        }
        if (jVar instanceof h) {
            return ((h) jVar).toString();
        }
        if (jVar instanceof i) {
            return ((i) jVar).toString();
        }
        if (jVar instanceof v0) {
            return ((v0) jVar).toString();
        }
        if (jVar instanceof p) {
            ((p) jVar).getClass();
            return "FinishComposingTextCommand()";
        }
        if (jVar instanceof a) {
            ((a) jVar).getClass();
            return "BackspaceCommand()";
        }
        if (jVar instanceof d0) {
            return ((d0) jVar).toString();
        }
        if (jVar instanceof g) {
            ((g) jVar).getClass();
            return "DeleteAllCommand()";
        }
        String strV = ((ClassReference) Reflection.d(jVar.getClass())).V();
        if (strV == null) {
            strV = "{anonymous EditCommand}";
        }
        return "Unknown EditCommand: ".concat(strV);
    }

    @qd.l
    public final y0 b(@qd.l List<? extends j> list) {
        j jVar;
        j jVar2 = null;
        try {
            int size = list.size();
            int i10 = 0;
            j jVar3 = null;
            while (i10 < size) {
                try {
                    jVar = list.get(i10);
                } catch (Exception e10) {
                    e = e10;
                    jVar2 = jVar3;
                }
                try {
                    jVar.a(this.f36716b);
                    i10++;
                    jVar3 = jVar;
                } catch (Exception e11) {
                    e = e11;
                    jVar2 = jVar;
                    throw new RuntimeException(c(list, jVar2), e);
                }
            }
            androidx.compose.ui.text.f fVarU = this.f36716b.u();
            long j10 = this.f36716b.j();
            t4 t4VarB = t4.m(this.f36715a.l()) ? null : t4.b(j10);
            y0 y0Var = new y0(fVarU, t4VarB != null ? t4VarB.r() : u4.b(t4.k(j10), t4.l(j10)), this.f36716b.e(), (DefaultConstructorMarker) null);
            this.f36715a = y0Var;
            return y0Var;
        } catch (Exception e12) {
            e = e12;
        }
    }

    @qd.l
    public final n e() {
        return this.f36716b;
    }

    @qd.l
    public final y0 f() {
        return this.f36715a;
    }

    public final void g(@qd.l y0 y0Var, @qd.m g1 g1Var) {
        boolean zG = Intrinsics.g(y0Var.k(), this.f36716b.e());
        boolean z10 = true;
        boolean z11 = false;
        if (!Intrinsics.g(this.f36715a.j().m(), y0Var.j().m())) {
            this.f36716b = new n(y0Var.j(), y0Var.l(), (DefaultConstructorMarker) null);
        } else if (t4.g(this.f36715a.l(), y0Var.l())) {
            z10 = false;
        } else {
            this.f36716b.r(t4.l(y0Var.l()), t4.k(y0Var.l()));
            z11 = true;
            z10 = false;
        }
        if (y0Var.k() == null) {
            this.f36716b.b();
        } else if (!t4.h(y0Var.k().r())) {
            this.f36716b.p(t4.l(y0Var.k().r()), t4.k(y0Var.k().r()));
        }
        if (z10 || (!z11 && !zG)) {
            this.f36716b.b();
            y0Var = y0.h(y0Var, null, 0L, null, 3, null);
        }
        y0 y0Var2 = this.f36715a;
        this.f36715a = y0Var;
        if (g1Var != null) {
            g1Var.g(y0Var2, y0Var);
        }
    }

    @qd.l
    public final y0 i() {
        return this.f36715a;
    }
}