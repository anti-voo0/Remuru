package androidx.compose.ui.platform;

import android.content.res.Resources;
import androidx.compose.ui.i0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\u001a)\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0002*\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u001b\u0010!\u001a\u00020\u0002*\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010#\u001a\u00020\u0002*\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\u001d\u001a!\u0010'\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030$2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(\"\u0018\u0010*\u001a\u00020\u0002*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001d\"*\u00102\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\b0\u00101\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, d2 = {"Landroidx/compose/ui/node/l0;", "Lkotlin/Function1;", "", "selector", "p", "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/l0;", "Landroidx/collection/q0;", "Landroidx/compose/ui/semantics/b0;", "currentSemanticsNodes", "Landroidx/collection/x1;", "outputBeforeMap", "outputAfterMap", "Landroid/content/res/Resources;", "resources", "", "z", "(Landroidx/collection/q0;Landroidx/collection/x1;Landroidx/collection/x1;Landroid/content/res/Resources;)V", "Landroidx/compose/ui/semantics/z;", "node", "w", "(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Z", "Landroidx/compose/ui/text/f;", "u", "(Landroidx/compose/ui/semantics/z;)Landroidx/compose/ui/text/f;", "", "t", "(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Ljava/lang/String;", "m", "s", "(Landroidx/compose/ui/semantics/z;)Z", "n", "Landroidx/compose/ui/semantics/s;", "oldConfig", "x", "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/s;)Z", "o", "Landroidx/compose/ui/semantics/a;", "", "other", "l", "(Landroidx/compose/ui/semantics/a;Ljava/lang/Object;)Z", "v", "isRtl", "value", "q", "()Z", "y", "(Z)V", "r", "()V", "DisableContentCapture", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat_androidKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3654:1\n65#2,10:3655\n27#3:3665\n1#4:3666\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat_androidKt\n*L\n3538#1:3655,10\n3545#1:3665\n*E\n"})
public final class r {

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35642a;

        static {
            int[] iArr = new int[x0.a.values().length];
            try {
                iArr[x0.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x0.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x0.a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f35642a = iArr;
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/l0;", "it", "", "d", "(Landroidx/compose/ui/node/l0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<androidx.compose.ui.node.l0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f35643b = new b(1);

        b() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Boolean invoke(androidx.compose.ui.node.l0 l0Var) {
            boolean z10;
            androidx.compose.ui.semantics.s sVarX0 = l0Var.x0();
            if (sVarX0 != null) {
                z10 = sVarX0.t() && sVarX0.e(androidx.compose.ui.semantics.f0.f35911a.g());
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/semantics/z;", "it", "", "d", "(Landroidx/compose/ui/semantics/z;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<androidx.compose.ui.semantics.z, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.collection.q0<androidx.compose.ui.semantics.b0> f35644b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.collection.q0<androidx.compose.ui.semantics.b0> q0Var) {
            super(1);
            this.f35644b = q0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(androidx.compose.ui.semantics.z zVar) {
            return Boolean.valueOf(this.f35644b.e(zVar.s()));
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/semantics/z;", "it", "", "d", "(Landroidx/compose/ui/semantics/z;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<androidx.compose.ui.semantics.z, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Resources f35645b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Resources resources) {
            super(1);
            this.f35645b = resources;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(androidx.compose.ui.semantics.z zVar) {
            return Boolean.valueOf(r.w(zVar, this.f35645b));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(androidx.compose.ui.semantics.a<?> aVar, Object obj) {
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof androidx.compose.ui.semantics.a)) {
            return false;
        }
        androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) obj;
        if (!Intrinsics.g(aVar.b(), aVar2.b())) {
            return false;
        }
        if (aVar.a() != null || aVar2.a() == null) {
            return aVar.a() == null || aVar2.a() != null;
        }
        return false;
    }

    private static final String m(androidx.compose.ui.semantics.z zVar, Resources resources) {
        androidx.compose.ui.semantics.s sVarR = zVar.b().r();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        Collection collection = (Collection) androidx.compose.ui.semantics.t.a(sVarR, f0Var.d());
        if (collection != null && !collection.isEmpty()) {
            return null;
        }
        Collection collection2 = (Collection) androidx.compose.ui.semantics.t.a(sVarR, f0Var.N());
        if (collection2 != null && !collection2.isEmpty()) {
            return null;
        }
        CharSequence charSequence = (CharSequence) androidx.compose.ui.semantics.t.a(sVarR, f0Var.g());
        if (charSequence == null || charSequence.length() == 0) {
            return resources.getString(i0.c.f33551o);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(androidx.compose.ui.semantics.z zVar) {
        return !zVar.r().e(androidx.compose.ui.semantics.f0.f35911a.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(androidx.compose.ui.semantics.z zVar) {
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        if (sVarG.e(f0Var.g()) && !Intrinsics.g(androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.j()), Boolean.TRUE)) {
            return true;
        }
        androidx.compose.ui.node.l0 l0VarP = p(zVar.u(), b.f35643b);
        if (l0VarP != null) {
            androidx.compose.ui.semantics.s sVarX0 = l0VarP.x0();
            if (!(sVarX0 != null ? Intrinsics.g(androidx.compose.ui.semantics.t.a(sVarX0, f0Var.j()), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.node.l0 p(androidx.compose.ui.node.l0 l0Var, Function1<? super androidx.compose.ui.node.l0, Boolean> function1) {
        for (androidx.compose.ui.node.l0 l0VarL0 = l0Var.L0(); l0VarL0 != null; l0VarL0 = l0VarL0.L0()) {
            if (function1.invoke(l0VarL0).booleanValue()) {
                return l0VarL0;
            }
        }
        return null;
    }

    public static final boolean q() {
        return androidx.compose.ui.contentcapture.n.f31829a.a();
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use ContentCapture.isEnabled instead", replaceWith = @ReplaceWith(expression = "!ContentCaptureManager.isEnabled", imports = {"androidx.compose.ui.contentcapture.ContentCaptureManager.Companion.isEnabled"}))
    @androidx.compose.ui.q
    public static /* synthetic */ void r() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(androidx.compose.ui.semantics.z zVar) {
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        x0.a aVar = (x0.a) androidx.compose.ui.semantics.t.a(sVarG, f0Var.S());
        androidx.compose.ui.semantics.n nVar = (androidx.compose.ui.semantics.n) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.H());
        boolean z10 = aVar != null;
        if (((Boolean) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.J())) == null) {
            return z10;
        }
        androidx.compose.ui.semantics.n.f35988b.getClass();
        int i10 = androidx.compose.ui.semantics.n.f35993g;
        if (nVar != null && nVar.p() == i10) {
            return z10;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t(androidx.compose.ui.semantics.z zVar, Resources resources) {
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        Object objA = androidx.compose.ui.semantics.t.a(sVarG, f0Var.L());
        x0.a aVar = (x0.a) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.S());
        androidx.compose.ui.semantics.n nVar = (androidx.compose.ui.semantics.n) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.H());
        if (aVar != null) {
            int i10 = a.f35642a[aVar.ordinal()];
            if (i10 == 1) {
                androidx.compose.ui.semantics.n.f35988b.getClass();
                int i11 = androidx.compose.ui.semantics.n.f35991e;
                if (nVar != null && nVar.p() == i11 && objA == null) {
                    objA = resources.getString(i0.c.f33553q);
                }
            } else if (i10 == 2) {
                androidx.compose.ui.semantics.n.f35988b.getClass();
                int i12 = androidx.compose.ui.semantics.n.f35991e;
                if (nVar != null && nVar.p() == i12 && objA == null) {
                    objA = resources.getString(i0.c.f33552p);
                }
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (objA == null) {
                    objA = resources.getString(i0.c.f33544h);
                }
            }
        }
        Boolean bool = (Boolean) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.J());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            androidx.compose.ui.semantics.n.f35988b.getClass();
            int i13 = androidx.compose.ui.semantics.n.f35993g;
            if ((nVar == null || nVar.p() != i13) && objA == null) {
                objA = zBooleanValue ? resources.getString(i0.c.f33549m) : resources.getString(i0.c.f33546j);
            }
        }
        androidx.compose.ui.semantics.m mVar = (androidx.compose.ui.semantics.m) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.G());
        if (mVar != null) {
            androidx.compose.ui.semantics.m.f35982d.getClass();
            if (mVar != androidx.compose.ui.semantics.m.f35984f) {
                if (objA == null) {
                    ClosedFloatingPointRange<Float> closedFloatingPointRangeC = mVar.c();
                    float fB = closedFloatingPointRangeC.e().floatValue() - closedFloatingPointRangeC.B().floatValue() == 0.0f ? 0.0f : (mVar.b() - closedFloatingPointRangeC.B().floatValue()) / (closedFloatingPointRangeC.e().floatValue() - closedFloatingPointRangeC.B().floatValue());
                    if (fB < 0.0f) {
                        fB = 0.0f;
                    }
                    if (fB > 1.0f) {
                        fB = 1.0f;
                    }
                    objA = resources.getString(i0.c.f33556t, Integer.valueOf(fB == 0.0f ? 0 : fB == 1.0f ? 100 : RangesKt.I(Math.round(fB * 100), 1, 99)));
                }
            } else if (objA == null) {
                objA = resources.getString(i0.c.f33543g);
            }
        }
        if (zVar.G().e(f0Var.g())) {
            objA = m(zVar, resources);
        }
        return (String) objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.f u(androidx.compose.ui.semantics.z zVar) {
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) androidx.compose.ui.semantics.t.a(sVarG, f0Var.g());
        List list = (List) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.N());
        return fVar == null ? list != null ? (androidx.compose.ui.text.f) CollectionsKt.L2(list) : null : fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(androidx.compose.ui.semantics.z zVar) {
        return ((androidx.compose.ui.node.l0) zVar.t()).getLayoutDirection() == androidx.compose.ui.unit.x.Rtl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(androidx.compose.ui.semantics.z zVar, Resources resources) {
        List list = (List) androidx.compose.ui.semantics.t.a(zVar.G(), androidx.compose.ui.semantics.f0.f35911a.d());
        return !androidx.compose.ui.semantics.e0.m(zVar) && (zVar.G().t() || (zVar.L() && ((list != null ? (String) CollectionsKt.L2(list) : null) != null || u(zVar) != null || t(zVar, resources) != null || s(zVar))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(androidx.compose.ui.semantics.z zVar, androidx.compose.ui.semantics.s sVar) {
        Iterator<Map.Entry<? extends androidx.compose.ui.semantics.j0<?>, ? extends Object>> it = sVar.iterator();
        while (it.hasNext()) {
            if (!zVar.r().e(it.next().getKey())) {
                return true;
            }
        }
        return false;
    }

    public static final void y(boolean z10) {
        androidx.compose.ui.contentcapture.n.f31829a.c(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(androidx.collection.q0<androidx.compose.ui.semantics.b0> q0Var, androidx.collection.x1 x1Var, androidx.collection.x1 x1Var2, Resources resources) {
        x1Var.P();
        x1Var2.P();
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) q0Var.n(-1);
        androidx.compose.ui.semantics.z zVarB = b0Var != null ? b0Var.b() : null;
        Intrinsics.m(zVarB);
        List<androidx.compose.ui.semantics.z> listG = androidx.compose.ui.semantics.o0.g(zVarB, new c(q0Var), new d(resources), CollectionsKt.l(zVarB));
        int iL = CollectionsKt.L(listG);
        int i10 = 1;
        if (1 > iL) {
            return;
        }
        while (true) {
            ArrayList arrayList = (ArrayList) listG;
            int iS = ((androidx.compose.ui.semantics.z) arrayList.get(i10 - 1)).s();
            int iS2 = ((androidx.compose.ui.semantics.z) arrayList.get(i10)).s();
            x1Var.k0(iS, iS2);
            x1Var2.k0(iS2, iS);
            if (i10 == iL) {
                return;
            } else {
                i10++;
            }
        }
    }
}