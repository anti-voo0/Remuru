package androidx.compose.material.ripple;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.i0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RippleContainer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\f\u001a\u00020\u0017*\u00020\u0016¢\u0006\u0004\b\f\u0010\u0018J\u0011\u0010\u0019\u001a\u00020\r*\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001b¨\u0006("}, d2 = {"Landroidx/compose/material/ripple/RippleContainer;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "changed", "", "l", "t", "r", "b", "", "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "requestLayout", "()V", "Landroidx/compose/material/ripple/o;", "Landroidx/compose/material/ripple/RippleHostView;", "(Landroidx/compose/material/ripple/o;)Landroidx/compose/material/ripple/RippleHostView;", "a", "(Landroidx/compose/material/ripple/o;)V", "I", "MaxRippleHosts", "", "Ljava/util/List;", "rippleHosts", "c", "unusedRippleHosts", "Landroidx/compose/material/ripple/p;", "d", "Landroidx/compose/material/ripple/p;", "rippleHostMap", "e", "nextHostIndex", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRippleContainer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RippleContainer.android.kt\nandroidx/compose/material/ripple/RippleContainer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
public final class RippleContainer extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f19063f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<RippleHostView> f19065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<RippleHostView> f19066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final p f19067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19068e;

    public RippleContainer(@qd.l Context context) {
        super(context);
        this.f19064a = 5;
        ArrayList arrayList = new ArrayList();
        this.f19065b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f19066c = arrayList2;
        this.f19067d = new p();
        setClipChildren(false);
        RippleHostView rippleHostView = new RippleHostView(context);
        addView(rippleHostView);
        arrayList.add(rippleHostView);
        arrayList2.add(rippleHostView);
        this.f19068e = 1;
        setTag(i0.b.L, Boolean.TRUE);
    }

    public final void a(@qd.l o oVar) {
        oVar.X9();
        RippleHostView rippleHostViewB = this.f19067d.b(oVar);
        if (rippleHostViewB != null) {
            rippleHostViewB.d();
            this.f19067d.c(oVar);
            this.f19066c.add(rippleHostViewB);
        }
    }

    @qd.l
    public final RippleHostView b(@qd.l o oVar) {
        RippleHostView rippleHostViewB = this.f19067d.b(oVar);
        if (rippleHostViewB != null) {
            return rippleHostViewB;
        }
        RippleHostView rippleHostView = (RippleHostView) CollectionsKt.P0(this.f19066c);
        if (rippleHostView == null) {
            if (this.f19068e > CollectionsKt.L(this.f19065b)) {
                rippleHostView = new RippleHostView(getContext());
                addView(rippleHostView);
                this.f19065b.add(rippleHostView);
            } else {
                rippleHostView = this.f19065b.get(this.f19068e);
                o oVarA = this.f19067d.a(rippleHostView);
                if (oVarA != null) {
                    oVarA.X9();
                    this.f19067d.c(oVarA);
                    rippleHostView.d();
                }
            }
            int i10 = this.f19068e;
            if (i10 < this.f19064a - 1) {
                this.f19068e = i10 + 1;
            } else {
                this.f19068e = 0;
            }
        }
        this.f19067d.d(oVar, rippleHostView);
        return rippleHostView;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }
}