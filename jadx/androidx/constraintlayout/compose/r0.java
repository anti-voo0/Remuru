package androidx.constraintlayout.compose;

import androidx.compose.runtime.e5;
import androidx.constraintlayout.core.parser.CLParsingException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!\b!\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\r\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u0011J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\"\u0010\u0005J\u001d\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0018¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0018H\u0004¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0018H\u0004¢\u0006\u0004\b+\u0010)R\u0016\u0010-\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0014R\u0016\u0010.\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u00101\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00105R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010\u001eR\u0018\u0010=\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010?\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00108¨\u0006@"}, d2 = {"Landroidx/constraintlayout/compose/r0;", "Landroidx/constraintlayout/compose/o1;", "", "content", "<init>", "(Ljava/lang/String;)V", "", "K", "()V", "Landroidx/compose/runtime/e5;", "", "needsUpdate", "D", "(Landroidx/compose/runtime/e5;)V", "Q", "P", "H", "()Ljava/lang/String;", "name", "B", "I", "Landroidx/constraintlayout/compose/b2;", "b", "()Landroidx/constraintlayout/compose/b2;", "", "z", "()I", "q", "information", "e", "J", "Landroidx/constraintlayout/compose/n1;", "t", "()Landroidx/constraintlayout/compose/n1;", "N", "width", "height", "O", "(II)V", "mode", "M", "(I)V", "debugMode", "L", "a", "forcedWidth", "forcedHeight", "c", "Landroidx/constraintlayout/compose/b2;", "forcedDrawDebug", "d", "Landroidx/compose/runtime/e5;", "updateFlag", "Landroidx/constraintlayout/compose/n1;", "layoutInformationMode", "f", "Ljava/lang/String;", "layoutInformation", "g", "last", "h", "debugName", "i", "currentContent", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@PublishedApi
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class r0 implements o1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f38282j = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private e5<Long> f38286d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private String f38290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private String f38291i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f38283a = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38284b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private b2 f38285c = b2.UNKNOWN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private n1 f38287e = n1.NONE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private String f38288f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38289g = System.nanoTime();

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u0015¨\u0006\u001b"}, d2 = {"androidx/constraintlayout/compose/r0$a", "Landroidx/constraintlayout/core/state/j;", "", "content", "", "b", "(Ljava/lang/String;)V", "", "progress", "e", "(F)V", "", "width", "height", "a", "(II)V", "g", "()Ljava/lang/String;", "h", "mode", "d", "(I)V", "", "f", "()J", "debugMode", "c", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements androidx.constraintlayout.core.state.j {
        a() {
        }

        @Override // androidx.constraintlayout.core.state.j
        public void a(int i10, int i11) {
            r0.this.O(i10, i11);
        }

        @Override // androidx.constraintlayout.core.state.j
        public void b(String str) {
            if (str == null) {
                return;
            }
            r0.this.N(str);
        }

        @Override // androidx.constraintlayout.core.state.j
        public void c(int i10) {
            r0.this.L(i10);
        }

        @Override // androidx.constraintlayout.core.state.j
        public void d(int i10) {
            r0.this.M(i10);
        }

        @Override // androidx.constraintlayout.core.state.j
        public void e(float f10) {
            r0.this.d(f10);
        }

        @Override // androidx.constraintlayout.core.state.j
        public long f() {
            return r0.this.f38289g;
        }

        @Override // androidx.constraintlayout.core.state.j
        public String g() {
            return r0.this.f38291i;
        }

        @Override // androidx.constraintlayout.core.state.j
        public String h() {
            return r0.this.f38288f;
        }
    }

    public r0(@qd.l @org.intellij.lang.annotations.d("json5") String str) {
        this.f38291i = str;
    }

    public final void B(@qd.m String str) {
        this.f38290h = str;
    }

    @Override // androidx.constraintlayout.compose.o1
    public void D(@qd.l e5<Long> e5Var) {
        this.f38286d = e5Var;
    }

    @qd.l
    public final String H() {
        return this.f38291i;
    }

    @qd.m
    public final String I() {
        return this.f38290h;
    }

    @qd.l
    public final String J() {
        return this.f38288f;
    }

    protected final void K() {
        try {
            N(this.f38291i);
            if (this.f38290h != null) {
                androidx.constraintlayout.core.state.i.c().f(this.f38290h, new a());
            }
        } catch (CLParsingException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011 A[PHI: r1
      0x0011: PHI (r1v3 androidx.constraintlayout.compose.b2) = (r1v1 androidx.constraintlayout.compose.b2), (r1v2 androidx.constraintlayout.compose.b2) binds: [B:6:0x000f, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void L(int i10) {
        b2 b2Var = b2.UNKNOWN;
        if (i10 != b2Var.ordinal()) {
            b2 b2Var2 = b2.NONE;
            if (i10 == b2Var2.ordinal()) {
                b2Var = b2Var2;
            } else {
                b2Var2 = b2.SHOW_ALL;
                if (i10 == b2Var2.ordinal()) {
                }
            }
        }
        this.f38285c = b2Var;
        Q();
    }

    protected final void M(int i10) {
        n1 n1Var = n1.NONE;
        if (i10 == n1Var.ordinal()) {
            this.f38287e = n1Var;
        } else {
            n1 n1Var2 = n1.BOUNDS;
            if (i10 == n1Var2.ordinal()) {
                this.f38287e = n1Var2;
            }
        }
        Q();
    }

    protected void N(@qd.l String str) {
        androidx.constraintlayout.core.parser.h hVarN0;
        this.f38291i = str;
        try {
            androidx.constraintlayout.core.parser.h hVarD = androidx.constraintlayout.core.parser.i.d(str);
            boolean z10 = this.f38290h == null;
            if (z10 && (hVarN0 = hVarD.n0("Header")) != null) {
                this.f38290h = hVarN0.u0("exportAs");
                this.f38287e = n1.BOUNDS;
            }
            if (z10) {
                return;
            }
            Q();
        } catch (CLParsingException | Exception unused) {
        }
    }

    public final void O(int i10, int i11) {
        this.f38283a = i10;
        this.f38284b = i11;
        Q();
    }

    public final void P(@qd.l String str) {
        N(str);
    }

    protected final void Q() {
        e5<Long> e5Var = this.f38286d;
        if (e5Var != null) {
            Intrinsics.m(e5Var);
            e5Var.setValue(Long.valueOf(((Number) e5Var.getValue()).longValue() + 1));
        }
    }

    @Override // androidx.constraintlayout.compose.o1
    @qd.l
    public b2 b() {
        return this.f38285c;
    }

    @Override // androidx.constraintlayout.compose.o1
    public void e(@qd.l String str) {
        this.f38289g = System.nanoTime();
        this.f38288f = str;
    }

    @Override // androidx.constraintlayout.compose.o1
    public int q() {
        return this.f38284b;
    }

    @Override // androidx.constraintlayout.compose.o1
    @qd.l
    public n1 t() {
        return this.f38287e;
    }

    @Override // androidx.constraintlayout.compose.o1
    public int z() {
        return this.f38283a;
    }
}