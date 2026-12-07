package androidx.compose.material.ripple;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RippleContainer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/compose/material/ripple/p;", "", "<init>", "()V", "Landroidx/compose/material/ripple/o;", "indicationInstance", "Landroidx/compose/material/ripple/RippleHostView;", "rippleHostView", "", "d", "(Landroidx/compose/material/ripple/o;Landroidx/compose/material/ripple/RippleHostView;)V", "b", "(Landroidx/compose/material/ripple/o;)Landroidx/compose/material/ripple/RippleHostView;", "a", "(Landroidx/compose/material/ripple/RippleHostView;)Landroidx/compose/material/ripple/o;", "c", "(Landroidx/compose/material/ripple/o;)V", "", "Ljava/util/Map;", "indicationToHostMap", "hostToIndicationMap", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRippleContainer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RippleContainer.android.kt\nandroidx/compose/material/ripple/RippleHostMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<o, RippleHostView> f19162a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<RippleHostView, o> f19163b = new LinkedHashMap();

    @qd.m
    public final o a(@qd.l RippleHostView rippleHostView) {
        return this.f19163b.get(rippleHostView);
    }

    @qd.m
    public final RippleHostView b(@qd.l o oVar) {
        return this.f19162a.get(oVar);
    }

    public final void c(@qd.l o oVar) {
        RippleHostView rippleHostView = this.f19162a.get(oVar);
        if (rippleHostView != null) {
            this.f19163b.remove(rippleHostView);
        }
        this.f19162a.remove(oVar);
    }

    public final void d(@qd.l o oVar, @qd.l RippleHostView rippleHostView) {
        this.f19162a.put(oVar, rippleHostView);
        this.f19163b.put(rippleHostView, oVar);
    }
}