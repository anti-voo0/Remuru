package pa;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.compose.runtime.internal.y0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sand.airdroidkid.common.base.k2;
import com.sand.airdroidkid.common.components.y1;
import com.sand.airdroidkid.common.extension.y;
import com.sand.airdroidkids.e1;
import com.sand.airdroidkids.repository.s;
import com.sand.airdroidkids.ui.KidAboutActivity;
import com.sand.airdroidkids.ui.KidFeedbackActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.log4j.Logger;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: KidMenuPopWindow.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lpa/g;", "Landroid/widget/PopupWindow;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Lcom/sand/airdroidkids/components/dm/e;", "kidDeviceManager", "Lcom/sand/airdroidkid/common/base/g;", "appHelper", "Lkotlin/Function0;", "", "onRemoveDoFinish", "<init>", "(Landroid/content/Context;Lcom/sand/airdroidkids/components/dm/e;Lcom/sand/airdroidkid/common/base/g;Lkotlin/jvm/functions/Function0;)V", "i", "()V", "", "isVisible", "o", "(Z)V", "p", "Landroid/view/View;", "anchor", "q", "(Landroid/view/View;)V", "v", "onClick", "a", "Landroid/content/Context;", "b", "Lcom/sand/airdroidkids/components/dm/e;", "c", "Lcom/sand/airdroidkid/common/base/g;", "d", "Lkotlin/jvm/functions/Function0;", "Lorg/apache/log4j/Logger;", "e", "Lorg/apache/log4j/Logger;", "logger", "Lqa/a;", "f", "Lkotlin/Lazy;", "h", "()Lqa/a;", "kidUninstallConfirmDialog", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nKidMenuPopWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidMenuPopWindow.kt\ncom/sand/airdroidkids/ui/base/views/KidMenuPopWindow\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,126:1\n257#2,2:127\n257#2,2:129\n257#2,2:131\n*S KotlinDebug\n*F\n+ 1 KidMenuPopWindow.kt\ncom/sand/airdroidkids/ui/base/views/KidMenuPopWindow\n*L\n70#1:127,2\n74#1:129,2\n78#1:131,2\n*E\n"})
public final class g extends PopupWindow implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f118142g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Context f118143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final com.sand.airdroidkids.components.dm.e f118144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final com.sand.airdroidkid.common.base.g f118145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final Function0<Unit> f118146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final Logger f118147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final Lazy f118148f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@l Context context, @l com.sand.airdroidkids.components.dm.e kidDeviceManager, @l com.sand.airdroidkid.common.base.g appHelper, @l Function0<Unit> onRemoveDoFinish) {
        super(context);
        Intrinsics.p(context, "context");
        Intrinsics.p(kidDeviceManager, "kidDeviceManager");
        Intrinsics.p(appHelper, "appHelper");
        Intrinsics.p(onRemoveDoFinish, "onRemoveDoFinish");
        this.f118143a = context;
        this.f118144b = kidDeviceManager;
        this.f118145c = appHelper;
        this.f118146d = onRemoveDoFinish;
        this.f118147e = com.sand.airdroidkid.common.configs.log.e.c.f("KidMenuPopWindow");
        this.f118148f = LazyKt.c(new Function0() { // from class: pa.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return g.j(this.f118137a);
            }
        });
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(qa.a aVar, DialogInterface dialogInterface, int i10) {
        aVar.dismiss();
    }

    public static Unit d() {
        return Unit.f107790a;
    }

    private static final Unit g() {
        return Unit.f107790a;
    }

    private final qa.a h() {
        return (qa.a) this.f118148f.getValue();
    }

    private final void i() {
        this.f118147e.debug("initLayout");
        setContentView(LayoutInflater.from(this.f118143a).inflate(e1.n.L1, (ViewGroup) null));
        setOutsideTouchable(true);
        setBackgroundDrawable(androidx.core.content.e.getDrawable(this.f118143a, e1.h.Ka));
        setFocusable(true);
        ((ConstraintLayout) getContentView().findViewById(e1.k.Ba)).setOnClickListener(this);
        ((ConstraintLayout) getContentView().findViewById(e1.k.va)).setOnClickListener(this);
        ((ConstraintLayout) getContentView().findViewById(e1.k.Fa)).setOnClickListener(this);
        ((ConstraintLayout) getContentView().findViewById(e1.k.Ia)).setOnClickListener(this);
        setElevation(11.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qa.a j(final g gVar) {
        final qa.a aVar = new qa.a(gVar.f118143a);
        aVar.v(e1.r.t, new DialogInterface.OnClickListener() { // from class: pa.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                g.k(aVar, gVar, dialogInterface, i10);
            }
        });
        aVar.n(e1.r.X4, new DialogInterface.OnClickListener() { // from class: pa.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                g.a(aVar, dialogInterface, i10);
            }
        });
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(qa.a aVar, final g gVar, DialogInterface dialogInterface, int i10) {
        aVar.dismiss();
        gVar.f118144b.o(new Function0() { // from class: pa.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return g.l(this.f118138a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(g gVar) {
        gVar.f118146d.invoke();
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void m(qa.a aVar, DialogInterface dialogInterface, int i10) {
        aVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(g gVar) {
        gVar.f118144b.m();
        com.sand.airdroidkid.common.base.g gVar2 = gVar.f118145c;
        String packageName = gVar.f118143a.getPackageName();
        Intrinsics.o(packageName, "getPackageName(...)");
        gVar2.z(packageName);
        return Unit.f107790a;
    }

    public final void o(boolean z10) {
        View viewFindViewById = getContentView().findViewById(e1.k.Ba);
        Intrinsics.o(viewFindViewById, "findViewById(...)");
        viewFindViewById.setVisibility(z10 ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(@m View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = e1.k.Ba;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            this.f118143a.startActivity(new Intent(this.f118143a, (Class<?>) KidFeedbackActivity.class));
        } else {
            int i11 = e1.k.va;
            if (numValueOf != null && numValueOf.intValue() == i11) {
                this.f118143a.startActivity(new Intent(this.f118143a, (Class<?>) KidAboutActivity.class));
            } else {
                int i12 = e1.k.Fa;
                if (numValueOf != null && numValueOf.intValue() == i12) {
                    com.sand.airdroidkid.common.repository.d.a.getClass();
                    if (com.sand.airdroidkid.common.components.g.m.k0()) {
                        s.a.getClass();
                        if (!y1.m.i0()) {
                            this.f118147e.info("uninstall from KidMenuPopWindow");
                            this.f118144b.o(new Function0() { // from class: pa.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return g.n(this.f118136a);
                                }
                            });
                        }
                    }
                } else {
                    int i13 = e1.k.Ia;
                    if (numValueOf != null && numValueOf.intValue() == i13) {
                        this.f118147e.debug("remove do");
                        h().I();
                        h().show();
                    }
                }
            }
        }
        dismiss();
    }

    public final void p(boolean z10) {
        View viewFindViewById = getContentView().findViewById(e1.k.Fa);
        Intrinsics.o(viewFindViewById, "findViewById(...)");
        viewFindViewById.setVisibility(z10 ? 0 : 8);
    }

    public final void q(@l View anchor) {
        Intrinsics.p(anchor, "anchor");
        View viewFindViewById = getContentView().findViewById(e1.k.Ia);
        Intrinsics.o(viewFindViewById, "findViewById(...)");
        viewFindViewById.setVisibility(this.f118144b.l() ? 0 : 8);
        getContentView().measure(0, 0);
        int iA = y.a(15, this.f118143a);
        showAsDropDown(anchor, k2.c.l(this.f118143a) ? (-anchor.getMeasuredWidth()) + iA : (-(getContentView().getMeasuredWidth() - anchor.getMeasuredWidth())) - iA, y.a(-5, this.f118143a));
    }

    public /* synthetic */ g(Context context, com.sand.airdroidkids.components.dm.e eVar, com.sand.airdroidkid.common.base.g gVar, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, eVar, gVar, (i10 & 8) != 0 ? new a() : function0);
    }
}