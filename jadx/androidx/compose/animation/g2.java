package androidx.compose.animation;

import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010(\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010*R+\u00102\u001a\u00020)2\u0006\u0010\"\u001a\u00020)8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R+\u0010<\u001a\u00020)2\u0006\u0010\"\u001a\u00020)8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010-\u001a\u0004\b:\u0010/\"\u0004\b;\u00101R\u0016\u0010=\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020?0>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010@R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020?0>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010@R\u0011\u0010D\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b,\u0010C¨\u0006E"}, d2 = {"Landroidx/compose/animation/g2;", "", "Landroidx/compose/animation/w1;", "sharedElement", "<init>", "(Landroidx/compose/animation/w1;)V", "", "m", "()V", "Landroidx/compose/animation/w2;", "request", "c", "(Landroidx/compose/animation/w2;)V", "l", "", "hasVisibleContent", "a", "(Z)V", "k", "r", "Lo0/j;", "q", "()Lo0/j;", "Lo0/n;", "lookaheadSize", "Lo0/g;", "topLeft", "structuralOffset", "b", "(JJJ)V", "Landroidx/compose/animation/w1;", "h", "()Landroidx/compose/animation/w1;", "Landroidx/compose/animation/g2$a;", "<set-?>", "Landroidx/compose/runtime/e5;", "i", "()Landroidx/compose/animation/g2$a;", "o", "(Landroidx/compose/animation/g2$a;)V", "state", "", "I", "lastHandledRequestId", "d", "Landroidx/compose/runtime/c5;", "g", "()I", "n", "(I)V", "requestId", "e", "Landroidx/compose/animation/w2;", "requestToBeHandled", "Landroidx/compose/animation/x;", "f", "Landroidx/compose/animation/x;", "targetBoundsProvider", "j", "p", "targetBoundsProviderUpdateRequestId", "lastHandledTargetProviderUpdateRequestId", "", "Landroidx/compose/animation/x1;", "()Ljava/util/List;", "allEntries", "enabledEntries", "()Z", "activeMatchDeferred", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSharedTransitionStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachine\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,601:1\n85#2:602\n117#2,2:603\n78#3:605\n111#3,2:606\n78#3:612\n111#3,2:613\n33#4,4:608\n33#4,4:615\n33#4,4:619\n33#4,4:651\n103#5:623\n35#5,5:624\n104#5:629\n118#5:630\n35#5,5:631\n119#5:636\n118#5:637\n35#5,5:638\n119#5:643\n118#5:644\n35#5,5:645\n119#5:650\n*S KotlinDebug\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachine\n*L\n105#1:602\n105#1:603,2\n110#1:605\n110#1:606,2\n135#1:612\n135#1:613,2\n116#1:608,4\n149#1:615,4\n166#1:619,4\n266#1:651,4\n174#1:623\n174#1:624,5\n174#1:629\n222#1:630\n222#1:631,5\n222#1:636\n250#1:637\n250#1:638,5\n250#1:643\n252#1:644\n252#1:645,5\n252#1:650\n*E\n"})
public final class g2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f7176i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w1 f7177a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7179c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private x f7182f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7184h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5 f7178b = y8.g(j1.f7263b, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final c5 f7180d = b8.b(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private w2 f7181e = w2.NoRequest;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final c5 f7183g = b8.b(0);

    /* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0000H&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$\u0082\u0001\u0003()*¨\u0006+"}, d2 = {"Landroidx/compose/animation/g2$a;", "", "<init>", "()V", "Lo0/j;", "bounds", "", "i", "(Lo0/j;)V", "Landroidx/compose/animation/x;", "previousTargetBoundsProvider", "g", "(Landroidx/compose/animation/x;)Landroidx/compose/animation/g2$a;", "h", "()Landroidx/compose/animation/g2$a;", "Landroidx/compose/animation/w1;", "sharedElement", "f", "(Landroidx/compose/animation/w1;)Lo0/j;", "targetBoundsProvider", "Lo0/n;", "lookaheadSize", "Lo0/g;", "topLeft", "structuralOffset", "a", "(Landroidx/compose/animation/w1;Landroidx/compose/animation/x;JJJ)Landroidx/compose/animation/g2$a;", "Landroidx/compose/animation/x2;", "e", "()Landroidx/compose/animation/x2;", "targetData", "c", "()Lo0/j;", "currentBounds", "", "b", "()Z", "activeMatchFound", "d", "matchIsOrHasBeenConfigured", "Landroidx/compose/animation/b;", "Landroidx/compose/animation/i1;", "Landroidx/compose/animation/j1;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f7185a = 0;

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @qd.l
        public a a(@qd.l w1 w1Var, @qd.l x xVar, long j10, long j11, long j12) {
            throw new IllegalStateException(("Active match can only be configured in ActiveMatchFoundConfigPending or ActiveMatchConfigured state. Current state: " + this).toString());
        }

        public boolean b() {
            return this instanceof androidx.compose.animation.a;
        }

        @qd.m
        public o0.j c() {
            return null;
        }

        public boolean d() {
            return false;
        }

        @qd.m
        public x2 e() {
            return null;
        }

        @qd.m
        public o0.j f(@qd.l w1 w1Var) {
            return c();
        }

        @qd.l
        public abstract a g(@qd.m x xVar);

        @qd.l
        public abstract a h();

        public void i(@qd.l o0.j jVar) {
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7186a;

        static {
            int[] iArr = new int[w2.values().length];
            try {
                iArr[w2.NoMatchFound.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w2.NoRequest.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w2.MatchFound.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w2.VisibleContentAbsentDuringTransition.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f7186a = iArr;
        }
    }

    public g2(@qd.l w1 w1Var) {
        this.f7177a = w1Var;
    }

    private final List<x1> e() {
        return this.f7177a.e();
    }

    private final List<x1> f() {
        return this.f7177a.g();
    }

    private final int g() {
        return this.f7180d.h();
    }

    private final int j() {
        return this.f7183g.h();
    }

    private final void n(int i10) {
        this.f7180d.o(i10);
    }

    private final void o(a aVar) {
        this.f7178b.setValue(aVar);
    }

    private final void p(int i10) {
        this.f7183g.o(i10);
    }

    public final void a(boolean z10) {
        if (this.f7177a.g().size() > 1 && z10) {
            c(w2.MatchFound);
        } else if (!this.f7177a.l().o()) {
            m();
        } else if (!z10) {
            c(w2.VisibleContentAbsentDuringTransition);
        }
        k();
    }

    public final void b(long j10, long j11, long j12) {
        a aVarI = i();
        w1 w1Var = this.f7177a;
        x xVar = this.f7182f;
        Intrinsics.m(xVar);
        o(aVarI.a(w1Var, xVar, j10, j11, j12));
    }

    public final void c(@qd.l w2 w2Var) {
        this.f7181e = w2Var;
        n(this.f7179c + 1);
    }

    public final boolean d() {
        return this.f7181e == w2.MatchFound;
    }

    @qd.l
    public final w1 h() {
        return this.f7177a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final a i() {
        return (a) this.f7178b.getValue();
    }

    public final void k() {
        x1 x1Var;
        List<x1> listG = this.f7177a.g();
        int size = listG.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                x1Var = null;
                break;
            }
            x1Var = listG.get(i10);
            if (x1Var.r()) {
                break;
            } else {
                i10++;
            }
        }
        x1 x1Var2 = x1Var;
        if (x1Var2 == null && this.f7182f == null) {
            return;
        }
        if (Intrinsics.g(x1Var2 != null ? x1Var2.e() : null, this.f7182f)) {
            return;
        }
        p(this.f7184h + 1);
    }

    public final void l() {
        a aVarI;
        if (this.f7180d.h() != this.f7179c) {
            this.f7179c = this.f7180d.h();
            int i10 = b.f7186a[this.f7181e.ordinal()];
            if (i10 == 1) {
                aVarI = j1.f7263b;
            } else if (i10 == 2) {
                aVarI = i();
            } else if (i10 == 3) {
                aVarI = i().g(this.f7182f);
            } else {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                List<x1> listG = this.f7177a.g();
                int size = listG.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        aVarI = i().h();
                        break;
                    } else {
                        if (Intrinsics.g(listG.get(i11).e(), this.f7182f)) {
                            aVarI = j1.f7263b;
                            break;
                        }
                        i11++;
                    }
                }
            }
            o(aVarI);
            this.f7181e = w2.NoRequest;
        }
        r();
    }

    public final void m() {
        this.f7181e = w2.NoRequest;
        this.f7179c = this.f7180d.h();
        o(j1.f7263b);
    }

    @qd.m
    public final o0.j q() {
        l();
        return i().f(this.f7177a);
    }

    public final void r() {
        x1 x1Var;
        x1 x1Var2;
        if (this.f7183g.h() != this.f7184h) {
            int i10 = 0;
            x xVarE = null;
            if (this.f7177a.l().o()) {
                List<x1> listG = this.f7177a.g();
                int size = listG.size();
                while (true) {
                    if (i10 >= size) {
                        x1Var2 = null;
                        break;
                    }
                    x1Var2 = listG.get(i10);
                    if (x1Var2.r()) {
                        break;
                    } else {
                        i10++;
                    }
                }
                x1 x1Var3 = x1Var2;
                if (x1Var3 != null) {
                    xVarE = x1Var3.e();
                }
            } else {
                List<x1> listE = this.f7177a.e();
                int size2 = listE.size();
                while (true) {
                    if (i10 >= size2) {
                        x1Var = null;
                        break;
                    }
                    x1Var = listE.get(i10);
                    if (x1Var.r()) {
                        break;
                    } else {
                        i10++;
                    }
                }
                x1 x1Var4 = x1Var;
                if (x1Var4 != null) {
                    xVarE = x1Var4.e();
                }
            }
            if (!Intrinsics.g(xVarE, this.f7182f)) {
                this.f7182f = xVarE;
            }
            this.f7184h = this.f7183g.h();
        }
    }
}