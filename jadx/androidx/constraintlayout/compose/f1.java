package androidx.constraintlayout.compose;

import androidx.constraintlayout.core.parser.CLParsingException;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MotionScene.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u001e\u0010\u0006J\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!R0\u0010&\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\"j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R0\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\"j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010+\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Landroidx/constraintlayout/compose/f1;", "Landroidx/constraintlayout/compose/r0;", "Landroidx/constraintlayout/compose/i2;", "", "content", "<init>", "(Ljava/lang/String;)V", "name", "", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "h", "x", "(Ljava/lang/String;)Ljava/lang/String;", "", "index", "A", "(I)Ljava/lang/String;", "w", "", "c", "()F", "y", "()V", "Landroidx/constraintlayout/compose/a0;", "j", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/a0;", "Landroidx/constraintlayout/compose/d3;", "u", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/d3;", "N", "progress", "d", "(F)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "k", "Ljava/util/HashMap;", "constraintSetsContent", "l", "transitionsContent", "m", "F", "forcedProgress", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@s0
@SourceDebugExtension({"SMAP\nMotionScene.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionScene.kt\nandroidx/constraintlayout/compose/JSONMotionScene\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class f1 extends r0 implements i2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f37984n = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final HashMap<String, String> f37985k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final HashMap<String, String> f37986l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f37987m;

    public f1(@qd.l @org.intellij.lang.annotations.d("json5") String str) {
        super(str);
        this.f37985k = new HashMap<>();
        this.f37986l = new HashMap<>();
        this.f37987m = Float.NaN;
        K();
    }

    @Override // androidx.constraintlayout.core.state.c
    @qd.m
    public String A(int i10) {
        return (String) CollectionsKt.p2(this.f37985k.values(), i10);
    }

    @Override // androidx.constraintlayout.compose.r0
    protected void N(@qd.l String str) {
        super.N(str);
        try {
            androidx.constraintlayout.core.state.b.y(this, str);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.constraintlayout.compose.o1
    public float c() {
        return this.f37987m;
    }

    @Override // androidx.constraintlayout.compose.o1
    public void d(float f10) {
        this.f37987m = f10;
        Q();
    }

    @Override // androidx.constraintlayout.core.state.c
    public void h(@qd.l String str, @qd.l String str2) {
        this.f37986l.put(str, str2);
    }

    @Override // androidx.constraintlayout.core.state.c
    public void i(@qd.l String str, @qd.l String str2) {
        this.f37985k.put(str, str2);
    }

    @Override // androidx.constraintlayout.compose.i2
    @qd.m
    public a0 j(@qd.l String str) {
        String strX = x(str);
        if (strX != null) {
            return u.k(strX);
        }
        return null;
    }

    @Override // androidx.constraintlayout.compose.i2
    @qd.m
    public d3 u(@qd.l String str) {
        androidx.constraintlayout.core.parser.h hVarD;
        String strW = w(str);
        if (strW == null) {
            return null;
        }
        try {
            hVarD = androidx.constraintlayout.core.parser.i.d(strW);
        } catch (CLParsingException e10) {
            e10.toString();
            hVarD = null;
        }
        if (hVarD == null) {
            return null;
        }
        return new f3(hVarD);
    }

    @Override // androidx.constraintlayout.core.state.c
    @qd.m
    public String w(@qd.l String str) {
        return this.f37986l.get(str);
    }

    @Override // androidx.constraintlayout.core.state.c
    @qd.m
    public String x(@qd.l String str) {
        return this.f37985k.get(str);
    }

    @Override // androidx.constraintlayout.compose.o1
    public void y() {
        this.f37987m = Float.NaN;
    }
}