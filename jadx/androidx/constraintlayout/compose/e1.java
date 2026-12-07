package androidx.constraintlayout.compose;

import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JSONConstraintSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\f2\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b)\u0010*J\u001f\u0010.\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00032\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020,H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\f2\u0006\u00104\u001a\u00020,H\u0016¢\u0006\u0004\b5\u00106R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R0\u0010?\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020,0;j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020,`<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010@R\u0016\u0010C\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Landroidx/constraintlayout/compose/e1;", "Landroidx/constraintlayout/compose/r0;", "Landroidx/constraintlayout/compose/i0;", "", "content", "overrideVariables", "Landroidx/constraintlayout/compose/a0;", "extendFrom", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/constraintlayout/compose/a0;)V", "Landroidx/constraintlayout/core/state/b$e;", "layoutVariables", "", "R", "(Landroidx/constraintlayout/core/state/b$e;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Landroidx/compose/ui/layout/e1;", "measurables", "m", "(Ljava/util/List;)Z", "Landroidx/constraintlayout/core/state/t;", "transition", "", "type", "s", "(Landroidx/constraintlayout/core/state/t;I)V", "Ljava/util/ArrayList;", "Landroidx/constraintlayout/core/state/b$a;", "Lkotlin/collections/ArrayList;", "designElements", "S", "(Ljava/util/ArrayList;)V", "Landroidx/constraintlayout/compose/x2;", "state", "v", "(Landroidx/constraintlayout/compose/x2;)V", "N", "(Ljava/lang/String;)V", "name", "", "value", "g", "(Ljava/lang/String;F)Landroidx/constraintlayout/compose/a0;", "y", "()V", "c", "()F", "progress", "d", "(F)V", "k", "Landroidx/constraintlayout/compose/a0;", "p", "()Landroidx/constraintlayout/compose/a0;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "l", "Ljava/util/HashMap;", "overridedVariables", "Ljava/lang/String;", "n", "Z", "_isDirty", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e1 extends r0 implements i0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f37949o = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final a0 f37950k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final HashMap<String, Float> f37951l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private final String f37952m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f37953n;

    public /* synthetic */ e1(String str, String str2, a0 a0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : a0Var);
    }

    private final void R(b.e eVar) {
        String str = this.f37952m;
        if (str != null) {
            try {
                androidx.constraintlayout.core.parser.h hVarD = androidx.constraintlayout.core.parser.i.d(str);
                int size = hVarD.size();
                for (int i10 = 0; i10 < size; i10++) {
                    androidx.constraintlayout.core.parser.e eVarU = hVarD.U(i10);
                    Intrinsics.n(eVarU, "null cannot be cast to non-null type androidx.constraintlayout.core.parser.CLKey");
                    androidx.constraintlayout.core.parser.f fVar = (androidx.constraintlayout.core.parser.f) eVarU;
                    eVar.g(fVar.e(), fVar.D0().l());
                }
            } catch (CLParsingException e10) {
                System.err.println("exception: " + e10);
            }
        }
        for (String str2 : this.f37951l.keySet()) {
            Float f10 = this.f37951l.get(str2);
            Intrinsics.m(f10);
            eVar.g(str2, f10.floatValue());
        }
    }

    @Override // androidx.constraintlayout.compose.r0
    protected void N(@qd.l String str) {
        super.N(str);
        this.f37953n = true;
    }

    public final void S(@qd.l ArrayList<b.a> arrayList) {
        try {
            arrayList.clear();
            androidx.constraintlayout.core.state.b.l(H(), arrayList);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.constraintlayout.compose.o1
    public float c() {
        return 0.0f;
    }

    @Override // androidx.constraintlayout.compose.o1
    public void d(float f10) {
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof e1) {
            return Intrinsics.g(H(), ((e1) obj).H());
        }
        return false;
    }

    @Override // androidx.constraintlayout.compose.a0
    @qd.l
    public a0 g(@qd.l String str, float f10) {
        this.f37951l.put(str, Float.valueOf(f10));
        return this;
    }

    @Override // androidx.constraintlayout.compose.a0
    public boolean m(@qd.l List<? extends androidx.compose.ui.layout.e1> list) {
        return this.f37953n;
    }

    @Override // androidx.constraintlayout.compose.i0
    @qd.m
    public a0 p() {
        return this.f37950k;
    }

    @Override // androidx.constraintlayout.compose.a0
    public void s(@qd.l androidx.constraintlayout.core.state.t tVar, int i10) {
        R(new b.e());
        androidx.constraintlayout.core.state.b.w(H(), tVar, i10);
    }

    @Override // androidx.constraintlayout.compose.i0
    public void v(@qd.l x2 x2Var) {
        b.e eVar = new b.e();
        R(eVar);
        try {
            androidx.constraintlayout.core.state.b.v(H(), x2Var, eVar);
            this.f37953n = false;
        } catch (Exception unused) {
            this.f37953n = true;
        }
    }

    @Override // androidx.constraintlayout.compose.o1
    public void y() {
    }

    public e1(@qd.l @org.intellij.lang.annotations.d("json5") String str, @qd.m @org.intellij.lang.annotations.d("json5") String str2, @qd.m a0 a0Var) {
        super(str);
        this.f37950k = a0Var;
        this.f37951l = new HashMap<>();
        this.f37952m = str2;
        this.f37953n = true;
        K();
    }
}