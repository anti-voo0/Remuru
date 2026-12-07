package androidx.compose.material3;

import androidx.compose.animation.core.n3;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Checkbox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aW\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001ag\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aQ\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00152\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aa\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a?\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a3\u0010%\u001a\u00020\u0003*\u00020\u001e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010&\u001a;\u0010,\u001a\u00020\u0003*\u00020\u001e2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-\"\u0014\u00101\u001a\u00020.8\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u00100\"\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00107\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104\"\u0014\u00109\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00104¨\u0006:"}, d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/g0;", "modifier", "enabled", "Landroidx/compose/material3/s4;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "i", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/drawscope/n;", "checkmarkStroke", "outlineStroke", "j", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "Lx0/a;", "state", "Lkotlin/Function0;", "onClick", "r", "(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "s", "(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "value", "o", "(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/graphics/h2;", "boxColor", "borderColor", "", "radius", "stroke", "v", "(Landroidx/compose/ui/graphics/drawscope/f;JJFLandroidx/compose/ui/graphics/drawscope/n;)V", "checkColor", "checkFraction", "crossCenterGravitation", "Landroidx/compose/material3/r4;", "drawingCache", "w", "(Landroidx/compose/ui/graphics/drawscope/f;JFFLandroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/material3/r4;)V", "", "a", "I", "SnapAnimationDelay", "Landroidx/compose/ui/unit/i;", "b", "F", "CheckboxDefaultPadding", "c", "CheckboxSize", "d", "RadiusSize", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 6 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 11 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,739:1\n75#2:740\n75#2:754\n1#3:741\n1282#4,6:742\n1282#4,6:748\n1282#4,6:774\n1282#4,6:780\n60#5:755\n1925#6:756\n1923#6:757\n1832#6,7:758\n1925#6:765\n1923#6:766\n1832#6,7:767\n57#7:786\n57#7:821\n60#8:787\n53#8,3:790\n53#8,3:794\n53#8,3:798\n53#8,3:802\n53#8,3:806\n53#8,3:810\n53#8,3:814\n53#8,3:818\n60#8:822\n22#9:788\n22#9:823\n33#10:789\n33#10:801\n33#10:813\n33#11:793\n33#11:805\n33#11:817\n30#12:797\n30#12:809\n113#13:824\n113#13:825\n113#13:826\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxKt\n*L\n99#1:740\n216#1:754\n104#1:742,6\n167#1:748,6\n440#1:774,6\n444#1:780,6\n285#1:755\n406#1:756\n406#1:757\n406#1:758,7\n424#1:765\n424#1:766\n424#1:767,7\n463#1:786\n496#1:821\n463#1:787\n467#1:790,3\n468#1:794,3\n474#1:798,3\n475#1:802,3\n476#1:806,3\n481#1:810,3\n482#1:814,3\n483#1:818,3\n496#1:822\n463#1:788\n496#1:823\n467#1:789\n475#1:801\n482#1:813\n468#1:793\n476#1:805\n483#1:817\n474#1:797\n481#1:809\n736#1:824\n737#1:825\n738#1:826\n*E\n"})
public final class c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f20740a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f20741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f20742c = 20;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f20743d;

    /* JADX INFO: compiled from: Checkbox.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<n3.b<x0.a>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f20744a;

        a(androidx.compose.animation.core.z0<Float> z0Var) {
            this.f20744a = z0Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final androidx.compose.animation.core.z0<Float> d(n3.b<x0.a> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(630790831);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(630790831, i10, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:425)");
            }
            Object objL = bVar.l();
            x0.a aVar = x0.a.Off;
            androidx.compose.animation.core.z0<Float> z0VarP = objL == aVar ? androidx.compose.animation.core.o.p(0, 1, null) : bVar.j() == aVar ? new androidx.compose.animation.core.m2<>(100) : this.f20744a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return z0VarP;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<x0.a> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(bVar, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: Checkbox.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<n3.b<x0.a>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f20745a;

        b(androidx.compose.animation.core.z0<Float> z0Var) {
            this.f20745a = z0Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final androidx.compose.animation.core.z0<Float> d(n3.b<x0.a> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(1780794470);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1780794470, i10, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:407)");
            }
            Object objL = bVar.l();
            x0.a aVar = x0.a.Off;
            androidx.compose.animation.core.z0<Float> m2Var = (objL != aVar && bVar.j() == aVar) ? new androidx.compose.animation.core.m2<>(100) : this.f20745a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return m2Var;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<x0.a> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(bVar, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: Checkbox.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20746a;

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
            f20746a = iArr;
        }
    }

    static {
        float f10 = 2;
        f20741b = f10;
        f20743d = f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0134  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final boolean z10, @qd.m final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m s4 s4Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        s4 s4VarA;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final s4 s4Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z14;
        s4 s4Var3;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1406741137);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        s4VarA = s4Var;
                        int i16 = h0VarA0.M(s4VarA) ? 16384 : 8192;
                        i12 |= i16;
                    } else {
                        s4VarA = s4Var;
                    }
                    i12 |= i16;
                } else {
                    s4VarA = s4Var;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        z13 = z12;
                        s4Var2 = s4VarA;
                        jVar3 = jVar2;
                    } else {
                        h0VarA0.u0();
                        Function0 function0 = null;
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i15 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                s4VarA = t4.f27398a.a(h0VarA0, 6);
                            }
                            if (i14 != 0) {
                                z14 = z12;
                                s4Var3 = s4VarA;
                                jVar4 = null;
                            }
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:97)");
                            }
                            float fFloor = (float) Math.floor(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(t4.f27398a.d()));
                            x0.a aVarA = x0.b.a(z10);
                            if (function1 == null) {
                                h0VarA0.N(2066152950);
                                boolean z15 = ((i12 & org.objectweb.asm.w.Y1) == 32) | ((i12 & 14) == 4);
                                Object objR0 = h0VarA0.r0();
                                if (z15 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new Function0() { // from class: androidx.compose.material3.a5
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return c5.k(function1, z10);
                                        }
                                    };
                                    h0VarA0.h0(objR0);
                                }
                                function0 = (Function0) objR0;
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(2066218639);
                                h0VarA0.J();
                            }
                            Function0 function02 = function0;
                            androidx.compose.ui.graphics.n5.f32807b.getClass();
                            int i17 = 0;
                            androidx.compose.ui.graphics.e4 e4Var = null;
                            float f10 = 0.0f;
                            DefaultConstructorMarker defaultConstructorMarker = null;
                            h0Var2 = h0VarA0;
                            s(aVarA, function02, new androidx.compose.ui.graphics.drawscope.n(fFloor, f10, androidx.compose.ui.graphics.n5.f32810e, i17, e4Var, 26, defaultConstructorMarker), new androidx.compose.ui.graphics.drawscope.n(fFloor, f10, 0, i17, e4Var, 30, defaultConstructorMarker), g0Var4, z14, s4Var3, jVar4, h0Var2, (i12 << 6) & 33546240, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            z13 = z14;
                            s4Var2 = s4Var3;
                            jVar3 = jVar4;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                        }
                        z14 = z12;
                        jVar4 = jVar2;
                        s4Var3 = s4VarA;
                        androidx.compose.ui.g0 g0Var42 = g0Var2;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        float fFloor2 = (float) Math.floor(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(t4.f27398a.d()));
                        x0.a aVarA2 = x0.b.a(z10);
                        if (function1 == null) {
                        }
                        Function0 function022 = function0;
                        androidx.compose.ui.graphics.n5.f32807b.getClass();
                        int i172 = 0;
                        androidx.compose.ui.graphics.e4 e4Var2 = null;
                        float f102 = 0.0f;
                        DefaultConstructorMarker defaultConstructorMarker2 = null;
                        h0Var2 = h0VarA0;
                        s(aVarA2, function022, new androidx.compose.ui.graphics.drawscope.n(fFloor2, f102, androidx.compose.ui.graphics.n5.f32810e, i172, e4Var2, 26, defaultConstructorMarker2), new androidx.compose.ui.graphics.drawscope.n(fFloor2, f102, 0, i172, e4Var2, 30, defaultConstructorMarker2), g0Var42, z14, s4Var3, jVar4, h0Var2, (i12 << 6) & 33546240, 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var42;
                        z13 = z14;
                        s4Var2 = s4Var3;
                        jVar3 = jVar4;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.b5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return c5.l(z10, function1, g0Var3, z13, s4Var2, jVar3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                jVar2 = jVar;
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z11;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z11;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0103  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(final boolean z10, @qd.m final Function1<? super Boolean, Unit> function1, @qd.l final androidx.compose.ui.graphics.drawscope.n nVar, @qd.l final androidx.compose.ui.graphics.drawscope.n nVar2, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m s4 s4Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.graphics.drawscope.n nVar3;
        androidx.compose.ui.graphics.drawscope.n nVar4;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        s4 s4VarA;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final androidx.compose.foundation.interaction.j jVar3;
        final s4 s4Var2;
        androidx.compose.runtime.o7 o7VarC0;
        int i16;
        androidx.compose.foundation.interaction.j jVar4;
        boolean z14;
        boolean z15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(534932591);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
            nVar3 = nVar;
        } else {
            nVar3 = nVar;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(nVar3) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            nVar4 = nVar2;
        } else {
            nVar4 = nVar2;
            if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.t0(nVar4) ? 2048 : 1024;
            }
        }
        int i17 = i11 & 16;
        if (i17 != 0) {
            i12 |= 24576;
        } else {
            if ((i10 & 24576) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                if ((196608 & i10) == 0) {
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 131072 : 65536;
                }
                if ((1572864 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        s4VarA = s4Var;
                        int i18 = h0VarA0.M(s4VarA) ? 1048576 : 524288;
                        i12 |= i18;
                    } else {
                        s4VarA = s4Var;
                    }
                    i12 |= i18;
                } else {
                    s4VarA = s4Var;
                }
                i14 = i11 & 128;
                if (i14 != 0) {
                    i12 |= 12582912;
                    jVar2 = jVar;
                } else {
                    jVar2 = jVar;
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.M(jVar2) ? 8388608 : 4194304;
                    }
                }
                i15 = i12;
                if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
                    h0VarA0.u0();
                    Function0 function0 = null;
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if (i17 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 64) != 0) {
                            i16 = i15 & (-3670017);
                            s4VarA = t4.f27398a.a(h0VarA0, 6);
                        } else {
                            i16 = i15;
                        }
                        if (i14 != 0) {
                            jVar4 = null;
                        }
                        z14 = z12;
                        z15 = true;
                        s4 s4Var3 = s4VarA;
                        androidx.compose.ui.g0 g0Var4 = g0Var2;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(534932591, i16, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:161)");
                        }
                        x0.a aVarA = x0.b.a(z10);
                        if (function1 != null) {
                            h0VarA0.N(1848599606);
                            boolean z16 = (i16 & org.objectweb.asm.w.Y1) == 32 ? z15 : false;
                            if ((i16 & 14) != 4) {
                                z15 = false;
                            }
                            boolean z17 = z16 | z15;
                            Object objR0 = h0VarA0.r0();
                            if (z17 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new Function0() { // from class: androidx.compose.material3.x4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return c5.m(function1, z10);
                                    }
                                };
                                h0VarA0.h0(objR0);
                            }
                            function0 = (Function0) objR0;
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(1848665295);
                            h0VarA0.J();
                        }
                        h0Var2 = h0VarA0;
                        s(aVarA, function0, nVar3, nVar4, g0Var4, z14, s4Var3, jVar4, h0Var2, i16 & 33554304, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        z13 = z14;
                        s4Var2 = s4Var3;
                        jVar3 = jVar4;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 64) != 0) {
                            i16 = i15 & (-3670017);
                        } else {
                            jVar4 = jVar2;
                            z14 = z12;
                            z15 = true;
                            i16 = i15;
                            s4 s4Var32 = s4VarA;
                            androidx.compose.ui.g0 g0Var42 = g0Var2;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            x0.a aVarA2 = x0.b.a(z10);
                            if (function1 != null) {
                            }
                            h0Var2 = h0VarA0;
                            s(aVarA2, function0, nVar3, nVar4, g0Var42, z14, s4Var32, jVar4, h0Var2, i16 & 33554304, 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            g0Var3 = g0Var42;
                            z13 = z14;
                            s4Var2 = s4Var32;
                            jVar3 = jVar4;
                        }
                    }
                    jVar4 = jVar2;
                    z14 = z12;
                    z15 = true;
                    s4 s4Var322 = s4VarA;
                    androidx.compose.ui.g0 g0Var422 = g0Var2;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    x0.a aVarA22 = x0.b.a(z10);
                    if (function1 != null) {
                    }
                    h0Var2 = h0VarA0;
                    s(aVarA22, function0, nVar3, nVar4, g0Var422, z14, s4Var322, jVar4, h0Var2, i16 & 33554304, 0);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    g0Var3 = g0Var422;
                    z13 = z14;
                    s4Var2 = s4Var322;
                    jVar3 = jVar4;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    z13 = z12;
                    jVar3 = jVar2;
                    s4Var2 = s4VarA;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.y4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return c5.n(z10, function1, nVar, nVar2, g0Var3, z13, s4Var2, jVar3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= n.c.f61245m;
            z12 = z11;
            if ((1572864 & i10) == 0) {
            }
            i14 = i11 & 128;
            if (i14 != 0) {
            }
            i15 = i12;
            if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 32;
        if (i13 != 0) {
        }
        z12 = z11;
        if ((1572864 & i10) == 0) {
        }
        i14 = i11 & 128;
        if (i14 != 0) {
        }
        i15 = i12;
        if (h0VarA0.r((i12 & 4793491) != 4793490, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(!z10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, s4 s4Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        i(z10, function1, g0Var, z11, s4Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(!z10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z10, Function1 function1, androidx.compose.ui.graphics.drawscope.n nVar, androidx.compose.ui.graphics.drawscope.n nVar2, androidx.compose.ui.g0 g0Var, boolean z11, s4 s4Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        j(z10, function1, nVar, nVar2, g0Var, z11, s4Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ab  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void o(final boolean z10, final x0.a aVar, final androidx.compose.ui.g0 g0Var, final s4 s4Var, final androidx.compose.ui.graphics.drawscope.n nVar, final androidx.compose.ui.graphics.drawscope.n nVar2, androidx.compose.runtime.h0 h0Var, final int i10) throws Throwable {
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        float f10;
        int i12;
        int i13;
        float f11;
        final androidx.compose.runtime.d9 d9VarB;
        int i14;
        float f12;
        Float f13;
        int i15;
        final androidx.compose.runtime.d9 d9VarB2;
        Object objR0;
        h0.a aVar2;
        final r4 r4Var;
        final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarC;
        final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarB3;
        final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarA;
        boolean zM;
        Object objR02;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-891330208);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.T(aVar.ordinal()) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(s4Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(nVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(nVar2) ? 131072 : 65536;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-891330208, i11, -1, "androidx.compose.material3.CheckboxImpl (Checkbox.kt:401)");
            }
            int i16 = i11 >> 3;
            int i17 = i16 & 14;
            androidx.compose.animation.core.n3 n3VarI = androidx.compose.animation.core.y3.I(aVar, null, h0VarA0, i17, 2);
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.DefaultSpatial, h0VarA0, 6);
            b bVar = new b(z0VarB);
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
            androidx.compose.animation.core.b4 b4VarP = androidx.compose.animation.core.v4.P(floatCompanionObject);
            x0.a aVar3 = (x0.a) n3VarI.p();
            h0VarA0.N(-768316570);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-768316570, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:415)");
            }
            int[] iArr = c.f20746a;
            int i18 = iArr[aVar3.ordinal()];
            float f14 = 0.0f;
            if (i18 == 1) {
                f10 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0VarA0.J();
                Float fValueOf = Float.valueOf(f10);
                x0.a aVar4 = (x0.a) n3VarI.y();
                h0VarA0.N(-768316570);
                int i19 = i11;
                if (androidx.compose.runtime.j0.G()) {
                    i12 = -1;
                    androidx.compose.runtime.j0.Q(-768316570, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:415)");
                } else {
                    i12 = -1;
                }
                i13 = iArr[aVar4.ordinal()];
                if (i13 != 1) {
                    if (i13 == 2) {
                        f11 = 0.0f;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0VarA0.J();
                        d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(f11), bVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "FloatAnimation", h0VarA0, 0);
                        a aVar5 = new a(z0VarB);
                        androidx.compose.animation.core.b4 b4VarP2 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                        x0.a aVar6 = (x0.a) n3VarI.p();
                        h0VarA0.N(1840054703);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1840054703, 0, i12, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:433)");
                        }
                        i14 = iArr[aVar6.ordinal()];
                        if (i14 != 1 || i14 == 2) {
                            f12 = 0.0f;
                        } else {
                            if (i14 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            f12 = 1.0f;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0VarA0.J();
                        Float fValueOf2 = Float.valueOf(f12);
                        x0.a aVar7 = (x0.a) n3VarI.y();
                        h0VarA0.N(1840054703);
                        if (androidx.compose.runtime.j0.G()) {
                            f13 = fValueOf2;
                        } else {
                            f13 = fValueOf2;
                            androidx.compose.runtime.j0.Q(1840054703, 0, i12, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:433)");
                        }
                        i15 = iArr[aVar7.ordinal()];
                        if (i15 != 1 && i15 != 2) {
                            if (i15 == 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            f14 = 1.0f;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0VarA0.J();
                        d9VarB2 = androidx.compose.animation.core.y3.B(n3VarI, f13, Float.valueOf(f14), aVar5.r(n3VarI.w(), h0VarA0, 0), b4VarP2, "FloatAnimation", h0VarA0, 0);
                        h0Var2 = h0VarA0;
                        objR0 = h0Var2.r0();
                        aVar2 = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar2.a()) {
                            Object r4Var2 = new r4(null, null, null, 7, null);
                            h0Var2.h0(r4Var2);
                            objR0 = r4Var2;
                        }
                        r4Var = (r4) objR0;
                        d9VarC = s4Var.c(aVar, h0Var2, i17 | ((i19 >> 6) & org.objectweb.asm.w.Y1));
                        int i20 = (i16 & 896) | (i19 & 126);
                        d9VarB3 = s4Var.b(z10, aVar, h0Var2, i20);
                        d9VarA = s4Var.a(z10, aVar, h0Var2, i20);
                        androidx.compose.ui.g0 g0VarO = androidx.compose.foundation.layout.u9.o(androidx.compose.foundation.layout.u9.H(g0Var, androidx.compose.ui.e.f31990a.i(), false, 2, null), f20742c);
                        zM = h0Var2.M(d9VarB3) | h0Var2.M(d9VarA) | h0Var2.t0(nVar2) | h0Var2.M(d9VarC) | h0Var2.M(d9VarB) | h0Var2.M(d9VarB2) | h0Var2.t0(nVar);
                        objR02 = h0Var2.r0();
                        if (!zM || objR02 == aVar2.a()) {
                            Object obj = new Function1() { // from class: androidx.compose.material3.u4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return c5.p(d9VarB3, d9VarA, nVar2, d9VarC, d9VarB, d9VarB2, nVar, r4Var, (androidx.compose.ui.graphics.drawscope.f) obj2);
                                }
                            };
                            h0Var2.h0(obj);
                            objR02 = obj;
                        }
                        androidx.compose.foundation.q1.e(g0VarO, (Function1) objR02, h0Var2, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                    } else if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                f11 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(f11), bVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "FloatAnimation", h0VarA0, 0);
                a aVar52 = new a(z0VarB);
                androidx.compose.animation.core.b4 b4VarP22 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                x0.a aVar62 = (x0.a) n3VarI.p();
                h0VarA0.N(1840054703);
                if (androidx.compose.runtime.j0.G()) {
                }
                i14 = iArr[aVar62.ordinal()];
                if (i14 != 1) {
                    f12 = 0.0f;
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    h0VarA0.J();
                    Float fValueOf22 = Float.valueOf(f12);
                    x0.a aVar72 = (x0.a) n3VarI.y();
                    h0VarA0.N(1840054703);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    i15 = iArr[aVar72.ordinal()];
                    if (i15 != 1) {
                        if (i15 == 3) {
                        }
                    }
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    h0VarA0.J();
                    d9VarB2 = androidx.compose.animation.core.y3.B(n3VarI, f13, Float.valueOf(f14), aVar52.r(n3VarI.w(), h0VarA0, 0), b4VarP22, "FloatAnimation", h0VarA0, 0);
                    h0Var2 = h0VarA0;
                    objR0 = h0Var2.r0();
                    aVar2 = androidx.compose.runtime.h0.f30440a;
                    if (objR0 == aVar2.a()) {
                    }
                    r4Var = (r4) objR0;
                    d9VarC = s4Var.c(aVar, h0Var2, i17 | ((i19 >> 6) & org.objectweb.asm.w.Y1));
                    int i202 = (i16 & 896) | (i19 & 126);
                    d9VarB3 = s4Var.b(z10, aVar, h0Var2, i202);
                    d9VarA = s4Var.a(z10, aVar, h0Var2, i202);
                    androidx.compose.ui.g0 g0VarO2 = androidx.compose.foundation.layout.u9.o(androidx.compose.foundation.layout.u9.H(g0Var, androidx.compose.ui.e.f31990a.i(), false, 2, null), f20742c);
                    zM = h0Var2.M(d9VarB3) | h0Var2.M(d9VarA) | h0Var2.t0(nVar2) | h0Var2.M(d9VarC) | h0Var2.M(d9VarB) | h0Var2.M(d9VarB2) | h0Var2.t0(nVar);
                    objR02 = h0Var2.r0();
                    if (!zM) {
                        Object obj2 = new Function1() { // from class: androidx.compose.material3.u4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj22) {
                                return c5.p(d9VarB3, d9VarA, nVar2, d9VarC, d9VarB, d9VarB2, nVar, r4Var, (androidx.compose.ui.graphics.drawscope.f) obj22);
                            }
                        };
                        h0Var2.h0(obj2);
                        objR02 = obj2;
                        androidx.compose.foundation.q1.e(g0VarO2, (Function1) objR02, h0Var2, 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                    }
                }
            } else if (i18 != 2) {
                if (i18 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f10 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                Float fValueOf3 = Float.valueOf(f10);
                x0.a aVar42 = (x0.a) n3VarI.y();
                h0VarA0.N(-768316570);
                int i192 = i11;
                if (androidx.compose.runtime.j0.G()) {
                }
                i13 = iArr[aVar42.ordinal()];
                if (i13 != 1) {
                }
                f11 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf3, Float.valueOf(f11), bVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "FloatAnimation", h0VarA0, 0);
                a aVar522 = new a(z0VarB);
                androidx.compose.animation.core.b4 b4VarP222 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                x0.a aVar622 = (x0.a) n3VarI.p();
                h0VarA0.N(1840054703);
                if (androidx.compose.runtime.j0.G()) {
                }
                i14 = iArr[aVar622.ordinal()];
                if (i14 != 1) {
                }
            } else {
                f10 = 0.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                Float fValueOf32 = Float.valueOf(f10);
                x0.a aVar422 = (x0.a) n3VarI.y();
                h0VarA0.N(-768316570);
                int i1922 = i11;
                if (androidx.compose.runtime.j0.G()) {
                }
                i13 = iArr[aVar422.ordinal()];
                if (i13 != 1) {
                }
                f11 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf32, Float.valueOf(f11), bVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "FloatAnimation", h0VarA0, 0);
                a aVar5222 = new a(z0VarB);
                androidx.compose.animation.core.b4 b4VarP2222 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                x0.a aVar6222 = (x0.a) n3VarI.p();
                h0VarA0.N(1840054703);
                if (androidx.compose.runtime.j0.G()) {
                }
                i14 = iArr[aVar6222.ordinal()];
                if (i14 != 1) {
                }
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.v4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return c5.q(z10, aVar, g0Var, s4Var, nVar, nVar2, i10, (androidx.compose.runtime.h0) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.d9 d9Var2, androidx.compose.ui.graphics.drawscope.n nVar, androidx.compose.runtime.d9 d9Var3, androidx.compose.runtime.d9 d9Var4, androidx.compose.runtime.d9 d9Var5, androidx.compose.ui.graphics.drawscope.n nVar2, r4 r4Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        v(fVar, ((androidx.compose.ui.graphics.h2) d9Var.getValue()).M(), ((androidx.compose.ui.graphics.h2) d9Var2.getValue()).M(), fVar.va(f20743d), nVar);
        w(fVar, ((androidx.compose.ui.graphics.h2) d9Var3.getValue()).M(), ((Number) d9Var4.getValue()).floatValue(), ((Number) d9Var5.getValue()).floatValue(), nVar2, r4Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(boolean z10, x0.a aVar, androidx.compose.ui.g0 g0Var, s4 s4Var, androidx.compose.ui.graphics.drawscope.n nVar, androidx.compose.ui.graphics.drawscope.n nVar2, int i10, androidx.compose.runtime.h0 h0Var, int i11) throws Throwable {
        o(z10, aVar, g0Var, s4Var, nVar, nVar2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(@qd.l final x0.a aVar, @qd.m final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m s4 s4Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        Function0<Unit> function02;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        s4 s4VarA;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final s4 s4Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.foundation.interaction.j jVar4;
        int i15;
        boolean z13;
        s4 s4Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1608358065);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.T(aVar.ordinal()) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        int i16 = i11 & 4;
        if (i16 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        s4VarA = s4Var;
                        int i17 = h0VarA0.M(s4VarA) ? 16384 : 8192;
                        i12 |= i17;
                    } else {
                        s4VarA = s4Var;
                    }
                    i12 |= i17;
                } else {
                    s4VarA = s4Var;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        z12 = z11;
                        s4Var2 = s4VarA;
                        jVar3 = jVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            boolean z14 = i13 == 0 ? z11 : true;
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                s4VarA = t4.f27398a.a(h0VarA0, 6);
                            }
                            if (i14 != 0) {
                                g0Var4 = g0Var5;
                                jVar4 = null;
                            } else {
                                g0Var4 = g0Var5;
                                jVar4 = jVar2;
                            }
                            i15 = 6;
                            z13 = z14;
                            s4Var3 = s4VarA;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            g0Var4 = g0Var2;
                            s4Var3 = s4VarA;
                            jVar4 = jVar2;
                            i15 = 6;
                            z13 = z11;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1608358065, i12, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:214)");
                        }
                        float fFloor = (float) Math.floor(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(t4.f27398a.d()));
                        androidx.compose.ui.graphics.n5.f32807b.getClass();
                        int i18 = 0;
                        androidx.compose.ui.graphics.e4 e4Var = null;
                        float f10 = 0.0f;
                        DefaultConstructorMarker defaultConstructorMarker = null;
                        androidx.compose.ui.graphics.drawscope.n nVar = new androidx.compose.ui.graphics.drawscope.n(fFloor, f10, androidx.compose.ui.graphics.n5.f32810e, i18, e4Var, 26, defaultConstructorMarker);
                        androidx.compose.ui.graphics.drawscope.n nVar2 = new androidx.compose.ui.graphics.drawscope.n(fFloor, f10, 0, i18, e4Var, 30, defaultConstructorMarker);
                        int i19 = i12 & 126;
                        int i20 = i12 << i15;
                        h0Var2 = h0VarA0;
                        s(aVar, function02, nVar, nVar2, g0Var4, z13, s4Var3, jVar4, h0Var2, i19 | (57344 & i20) | (458752 & i20) | (3670016 & i20) | (i20 & 29360128), 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        z12 = z13;
                        s4Var2 = s4Var3;
                        jVar3 = jVar4;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.z4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return c5.t(aVar, function0, g0Var3, z12, s4Var2, jVar3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                jVar2 = jVar;
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(@qd.l final x0.a aVar, @qd.m final Function0<Unit> function0, @qd.l final androidx.compose.ui.graphics.drawscope.n nVar, @qd.l final androidx.compose.ui.graphics.drawscope.n nVar2, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m s4 s4Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.graphics.drawscope.n nVar3;
        androidx.compose.ui.graphics.drawscope.n nVar4;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        s4 s4VarA;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z12;
        final s4 s4Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        int i15;
        boolean z13;
        androidx.compose.ui.g0 g0Var4;
        char c10;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.foundation.interaction.j jVar5;
        androidx.compose.ui.g0 g0VarJ;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-406243761);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.T(aVar.ordinal()) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
            nVar3 = nVar;
        } else {
            nVar3 = nVar;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(nVar3) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            nVar4 = nVar2;
        } else {
            nVar4 = nVar2;
            if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.t0(nVar4) ? 2048 : 1024;
            }
        }
        int i16 = i11 & 16;
        if (i16 != 0) {
            i12 |= 24576;
        } else {
            if ((i10 & 24576) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
            }
            i13 = i11 & 32;
            if (i13 == 0) {
                i12 |= n.c.f61245m;
            } else {
                if ((196608 & i10) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 131072 : 65536;
                }
                if ((1572864 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        s4VarA = s4Var;
                        int i17 = h0VarA0.M(s4VarA) ? 1048576 : 524288;
                        i12 |= i17;
                    } else {
                        s4VarA = s4Var;
                    }
                    i12 |= i17;
                } else {
                    s4VarA = s4Var;
                }
                i14 = i11 & 128;
                if (i14 == 0) {
                    if ((12582912 & i10) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        h0Var2 = h0VarA0;
                        z12 = z11;
                        s4Var2 = s4VarA;
                        jVar3 = jVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                                s4VarA = t4.f27398a.a(h0VarA0, 6);
                            }
                            if (i14 != 0) {
                                i15 = i12;
                                z13 = z11;
                                g0Var4 = g0Var5;
                                c10 = 6;
                                jVar4 = null;
                            } else {
                                i15 = i12;
                                z13 = z11;
                                g0Var4 = g0Var5;
                                c10 = 6;
                                jVar4 = jVar2;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                            }
                            i15 = i12;
                            c10 = 6;
                            z13 = z11;
                            jVar4 = jVar2;
                            g0Var4 = g0Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-406243761, i15, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)");
                        }
                        if (function0 != null) {
                            g0.a aVar2 = androidx.compose.ui.g0.O;
                            androidx.compose.ui.semantics.n.f35988b.getClass();
                            int i18 = androidx.compose.ui.semantics.n.f35990d;
                            androidx.compose.foundation.e4 e4VarE = ht.e(false, c0.q.f67691a.F() / 2, 0L, 4, null);
                            androidx.compose.ui.semantics.n nVarJ = androidx.compose.ui.semantics.n.j(i18);
                            boolean z14 = z13;
                            g0VarJ = androidx.compose.foundation.selection.j.j(aVar2, aVar, jVar4, e4VarE, z14, nVarJ, function0);
                            jVar5 = jVar4;
                            z13 = z14;
                        } else {
                            jVar5 = jVar4;
                            g0VarJ = androidx.compose.ui.g0.O;
                        }
                        int i19 = i15 << 6;
                        s4 s4Var3 = s4VarA;
                        o(z13, aVar, androidx.compose.foundation.layout.d8.s(g0Var4.w3(function0 != null ? xi.j(androidx.compose.ui.g0.O) : androidx.compose.ui.g0.O).w3(g0VarJ), f20741b), s4Var3, nVar3, nVar4, h0VarA0, ((i15 >> 15) & 14) | ((i15 << 3) & org.objectweb.asm.w.Y1) | ((i15 >> 9) & 7168) | (57344 & i19) | (i19 & org.objectweb.asm.w.f117652d));
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        z12 = z13;
                        h0Var2 = h0VarA0;
                        g0Var3 = g0Var4;
                        jVar3 = jVar5;
                        s4Var2 = s4Var3;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.w4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return c5.u(aVar, function0, nVar, nVar2, g0Var3, z12, s4Var2, jVar3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 12582912;
                jVar2 = jVar;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((1572864 & i10) == 0) {
            }
            i14 = i11 & 128;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 32;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((1572864 & i10) == 0) {
        }
        i14 = i11 & 128;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(x0.a aVar, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, s4 s4Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        r(aVar, function0, g0Var, z10, s4Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(x0.a aVar, Function0 function0, androidx.compose.ui.graphics.drawscope.n nVar, androidx.compose.ui.graphics.drawscope.n nVar2, androidx.compose.ui.g0 g0Var, boolean z10, s4 s4Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        s(aVar, function0, nVar, nVar2, g0Var, z10, s4Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final void v(androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11, float f10, androidx.compose.ui.graphics.drawscope.n nVar) {
        float fG = nVar.g() / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() >> 32));
        if (androidx.compose.ui.graphics.h2.y(j10, j11)) {
            androidx.compose.ui.graphics.drawscope.f.hb(fVar, j10, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), androidx.compose.ui.graphics.drawscope.m.f32414b, 0.0f, null, 0, 226, null);
            return;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(nVar.g())) << 32) | (((long) Float.floatToRawIntBits(nVar.g())) & 4294967295L);
        float f11 = 2;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat - (nVar.g() * f11))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat - (nVar.g() * f11))) & 4294967295L);
        float fMax = Math.max(0.0f, f10 - nVar.g());
        androidx.compose.ui.graphics.drawscope.f.hb(fVar, j10, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L), androidx.compose.ui.graphics.drawscope.m.f32414b, 0.0f, null, 0, 224, null);
        float f12 = f10 - fG;
        androidx.compose.ui.graphics.drawscope.f.hb(fVar, j11, (((long) Float.floatToRawIntBits(fG)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat - nVar.g())) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat - nVar.g())) & 4294967295L), (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), nVar, 0.0f, null, 0, 224, null);
    }

    private static final void w(androidx.compose.ui.graphics.drawscope.f fVar, long j10, float f10, float f11, androidx.compose.ui.graphics.drawscope.n nVar, r4 r4Var) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() >> 32));
        float fR = androidx.compose.ui.util.f.r(0.4f, 0.5f, f11);
        float fR2 = androidx.compose.ui.util.f.r(0.7f, 0.5f, f11);
        float fR3 = androidx.compose.ui.util.f.r(0.5f, 0.5f, f11);
        float fR4 = androidx.compose.ui.util.f.r(0.3f, 0.5f, f11);
        r4Var.a().rewind();
        r4Var.a().E(0.2f * fIntBitsToFloat, fR3 * fIntBitsToFloat);
        r4Var.a().I(fR * fIntBitsToFloat, fR2 * fIntBitsToFloat);
        r4Var.a().I(0.8f * fIntBitsToFloat, fIntBitsToFloat * fR4);
        r4Var.b().d(r4Var.a(), false);
        r4Var.c().rewind();
        r4Var.b().b(0.0f, r4Var.b().getLength() * f10, r4Var.c(), true);
        androidx.compose.ui.graphics.drawscope.f.m2(fVar, r4Var.c(), j10, 0.0f, nVar, null, 0, 52, null);
    }
}