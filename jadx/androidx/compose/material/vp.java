package androidx.compose.material;

import androidx.compose.animation.core.n3;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J¯\u0001\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\b\n2\u0006\u0010\r\u001a\u00020\f2e\u0010\u0017\u001aa\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u000e¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a²\u0006\f\u0010\u0012\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/vp;", "", "<init>", "()V", "Landroidx/compose/material/cc;", "inputState", "Landroidx/compose/ui/graphics/h2;", "focusedTextStyleColor", "unfocusedTextStyleColor", "Lkotlin/Function1;", "Landroidx/compose/runtime/q;", "contentColor", "", "showLabel", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "labelProgress", "labelTextStyleColor", "labelContentColor", "placeholderOpacity", "", "content", "f", "(Landroidx/compose/material/cc;JJLkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function6;Landroidx/compose/runtime/h0;I)V", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldTransitionScope\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,381:1\n1925#2:382\n1832#2,7:383\n1925#2:390\n1832#2,7:391\n1832#2,7:408\n1832#2,7:425\n67#3,3:398\n71#3:407\n67#3,3:415\n71#3:424\n1247#4,6:401\n1247#4,6:418\n85#5:432\n85#5:433\n85#5:434\n85#5:435\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldTransitionScope\n*L\n291#1:382\n291#1:383,7\n303#1:390\n303#1:391,7\n333#1:408,7\n344#1:425,7\n333#1:398,3\n333#1:407\n344#1:415,3\n344#1:424\n333#1:401,6\n344#1:418,6\n291#1:432\n303#1:433\n333#1:434\n344#1:435\n*E\n"})
final class vp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final vp f19655a = new vp();

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19656a;

        static {
            int[] iArr = new int[cc.values().length];
            try {
                iArr[cc.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cc.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[cc.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19656a = iArr;
        }
    }

    private vp() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11863, key = -883519390, startOffset = 11818)
    @androidx.compose.runtime.q
    public static final androidx.compose.animation.core.z0 g(n3.b bVar, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-883519390);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-883519390, i10, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:292)");
        }
        androidx.compose.animation.core.a4 a4VarT = androidx.compose.animation.core.o.t(150, 0, null, 6, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return a4VarT;
    }

    private static final long h(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(vp vpVar, cc ccVar, long j10, long j11, Function3 function3, boolean z10, Function6 function6, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        vpVar.f(ccVar, j10, j11, function3, z10, function6, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final float j(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 13136, key = 1849239065, startOffset = 12244)
    @androidx.compose.runtime.q
    public static final androidx.compose.animation.core.z0 k(n3.b bVar, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1849239065);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1849239065, i10, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:305)");
        }
        cc ccVar = cc.Focused;
        cc ccVar2 = cc.UnfocusedEmpty;
        androidx.compose.animation.core.z0 z0VarT = bVar.f(ccVar, ccVar2) ? androidx.compose.animation.core.o.t(67, 0, androidx.compose.animation.core.v0.e(), 2, null) : (bVar.f(ccVar2, ccVar) || bVar.f(cc.UnfocusedNotEmpty, ccVar2)) ? new androidx.compose.animation.core.a4(83, 67, androidx.compose.animation.core.v0.e()) : androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return z0VarT;
    }

    private static final float l(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 13540, key = -2017811095, startOffset = 13495)
    @androidx.compose.runtime.q
    public static final androidx.compose.animation.core.z0 m(n3.b bVar, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-2017811095);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2017811095, i10, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:333)");
        }
        androidx.compose.animation.core.a4 a4VarT = androidx.compose.animation.core.o.t(150, 0, null, 6, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return a4VarT;
    }

    private static final long n(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 13930, key = -1176639650, startOffset = 13885)
    @androidx.compose.runtime.q
    public static final androidx.compose.animation.core.z0 o(n3.b bVar, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1176639650);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1176639650, i10, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:344)");
        }
        androidx.compose.animation.core.a4 a4VarT = androidx.compose.animation.core.o.t(150, 0, null, 6, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return a4VarT;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0192  */
    @androidx.compose.runtime.internal.k0(endOffset = 14139, key = 509439888, startOffset = 10900)
    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(@qd.l final cc ccVar, final long j10, final long j11, @qd.l final Function3<? super cc, ? super androidx.compose.runtime.h0, ? super Integer, androidx.compose.ui.graphics.h2> function3, final boolean z10, @qd.l final Function6<? super Float, ? super androidx.compose.ui.graphics.h2, ? super androidx.compose.ui.graphics.h2, ? super Float, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function6, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        float f10;
        int i12;
        int i13;
        float f11;
        int i14;
        float f12;
        int i15;
        androidx.compose.ui.graphics.colorspace.c cVarE;
        boolean zM;
        Object objR0;
        androidx.compose.ui.graphics.colorspace.c cVarE2;
        boolean zM2;
        Object objR02;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(509439888);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.T(ccVar.ordinal()) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.U(j11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.P(z10) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function6) ? 131072 : 65536;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(509439888, i11, -1, "androidx.compose.material.TextFieldTransitionScope.Transition (TextFieldImpl.kt:283)");
            }
            androidx.compose.animation.core.n3 n3VarI = androidx.compose.animation.core.y3.I(ccVar, "TextFieldInputState", h0VarA0, (i11 & 14) | 48, 0);
            qp qpVar = new qp();
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
            androidx.compose.animation.core.b4 b4VarP = androidx.compose.animation.core.v4.P(floatCompanionObject);
            cc ccVar2 = (cc) n3VarI.p();
            h0VarA0.N(389927550);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(389927550, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:294)");
            }
            int[] iArr = a.f19656a;
            int i16 = iArr[ccVar2.ordinal()];
            float f13 = 0.0f;
            if (i16 == 1) {
                f10 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0VarA0.J();
                Float fValueOf = Float.valueOf(f10);
                cc ccVar3 = (cc) n3VarI.y();
                h0VarA0.N(389927550);
                if (androidx.compose.runtime.j0.G()) {
                    i12 = -1;
                    androidx.compose.runtime.j0.Q(389927550, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:294)");
                } else {
                    i12 = -1;
                }
                i13 = iArr[ccVar3.ordinal()];
                if (i13 != 1) {
                    if (i13 == 2) {
                        f11 = 0.0f;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0VarA0.J();
                        androidx.compose.runtime.d9 d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(f11), (androidx.compose.animation.core.z0) qpVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "LabelProgress", h0VarA0, n.c.f61245m);
                        rp rpVar = new rp();
                        androidx.compose.animation.core.b4 b4VarP2 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                        cc ccVar4 = (cc) n3VarI.p();
                        h0VarA0.N(1246942589);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1246942589, 0, i12, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:324)");
                        }
                        i14 = iArr[ccVar4.ordinal()];
                        if (i14 == 1) {
                            f12 = 1.0f;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            h0VarA0.J();
                            Float fValueOf2 = Float.valueOf(f12);
                            cc ccVar5 = (cc) n3VarI.y();
                            h0VarA0.N(1246942589);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1246942589, 0, i12, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:324)");
                            }
                            i15 = iArr[ccVar5.ordinal()];
                            if (i15 == 1) {
                                f13 = 1.0f;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                h0VarA0.J();
                                androidx.compose.runtime.d9 d9VarB2 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf2, Float.valueOf(f13), (androidx.compose.animation.core.z0) rpVar.r(n3VarI.w(), h0VarA0, 0), b4VarP2, "PlaceholderOpacity", h0VarA0, n.c.f61245m);
                                sp spVar = new sp();
                                cc ccVar6 = (cc) n3VarI.y();
                                h0VarA0.N(-2001931362);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-2001931362, 0, i12, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:336)");
                                }
                                long j12 = iArr[ccVar6.ordinal()] != 1 ? j10 : j11;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                h0VarA0.J();
                                cVarE = androidx.compose.ui.graphics.h2.E(j12);
                                zM = h0VarA0.M(cVarE);
                                objR0 = h0VarA0.r0();
                                if (!zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(cVarE);
                                    h0VarA0.h0(objR0);
                                }
                                androidx.compose.animation.core.b4 b4Var = (androidx.compose.animation.core.b4) objR0;
                                cc ccVar7 = (cc) n3VarI.p();
                                h0VarA0.N(-2001931362);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-2001931362, 0, i12, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:336)");
                                }
                                long j13 = iArr[ccVar7.ordinal()] != 1 ? j10 : j11;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                h0VarA0.J();
                                androidx.compose.ui.graphics.h2 h2VarN = androidx.compose.ui.graphics.h2.n(j13);
                                cc ccVar8 = (cc) n3VarI.y();
                                h0VarA0.N(-2001931362);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-2001931362, 0, i12, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:336)");
                                }
                                long j14 = iArr[ccVar8.ordinal()] != 1 ? j10 : j11;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                h0VarA0.J();
                                androidx.compose.runtime.d9 d9VarB3 = androidx.compose.animation.core.y3.B(n3VarI, h2VarN, androidx.compose.ui.graphics.h2.n(j14), (androidx.compose.animation.core.z0) spVar.r(n3VarI.w(), h0VarA0, 0), b4Var, "LabelTextStyleColor", h0VarA0, n.c.f61245m);
                                tp tpVar = new tp();
                                int i17 = (i11 & 7168) | androidx.media3.exoplayer.i5.R0;
                                cVarE2 = androidx.compose.ui.graphics.h2.E(function3.r(n3VarI.y(), h0VarA0, Integer.valueOf((i17 >> 6) & org.objectweb.asm.w.Y1)).M());
                                zM2 = h0VarA0.M(cVarE2);
                                objR02 = h0VarA0.r0();
                                if (!zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(cVarE2);
                                    h0VarA0.h0(objR02);
                                }
                                Object objP = n3VarI.p();
                                int i18 = ((((i17 << 3) & 57344) | 3072) >> 9) & org.objectweb.asm.w.Y1;
                                function6.K(Float.valueOf(j(d9VarB)), androidx.compose.ui.graphics.h2.n(n(d9VarB3)), androidx.compose.ui.graphics.h2.n(h(androidx.compose.animation.core.y3.B(n3VarI, function3.r(objP, h0VarA0, Integer.valueOf(i18)), function3.r(n3VarI.y(), h0VarA0, Integer.valueOf(i18)), (androidx.compose.animation.core.z0) tpVar.r(n3VarI.w(), h0VarA0, 0), (androidx.compose.animation.core.b4) objR02, "LabelContentColor", h0VarA0, n.c.f61245m))), Float.valueOf(l(d9VarB2)), h0VarA0, Integer.valueOf((i11 >> 3) & 57344));
                                h0Var2 = h0VarA0;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                            } else {
                                if (i15 != 2) {
                                    if (i15 != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else if (!z10) {
                                }
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                h0VarA0.J();
                                androidx.compose.runtime.d9 d9VarB22 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf2, Float.valueOf(f13), (androidx.compose.animation.core.z0) rpVar.r(n3VarI.w(), h0VarA0, 0), b4VarP2, "PlaceholderOpacity", h0VarA0, n.c.f61245m);
                                sp spVar2 = new sp();
                                cc ccVar62 = (cc) n3VarI.y();
                                h0VarA0.N(-2001931362);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                if (iArr[ccVar62.ordinal()] != 1) {
                                }
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                h0VarA0.J();
                                cVarE = androidx.compose.ui.graphics.h2.E(j12);
                                zM = h0VarA0.M(cVarE);
                                objR0 = h0VarA0.r0();
                                if (!zM) {
                                    objR0 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(cVarE);
                                    h0VarA0.h0(objR0);
                                    androidx.compose.animation.core.b4 b4Var2 = (androidx.compose.animation.core.b4) objR0;
                                    cc ccVar72 = (cc) n3VarI.p();
                                    h0VarA0.N(-2001931362);
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    if (iArr[ccVar72.ordinal()] != 1) {
                                    }
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    h0VarA0.J();
                                    androidx.compose.ui.graphics.h2 h2VarN2 = androidx.compose.ui.graphics.h2.n(j13);
                                    cc ccVar82 = (cc) n3VarI.y();
                                    h0VarA0.N(-2001931362);
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    if (iArr[ccVar82.ordinal()] != 1) {
                                    }
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    h0VarA0.J();
                                    androidx.compose.runtime.d9 d9VarB32 = androidx.compose.animation.core.y3.B(n3VarI, h2VarN2, androidx.compose.ui.graphics.h2.n(j14), (androidx.compose.animation.core.z0) spVar2.r(n3VarI.w(), h0VarA0, 0), b4Var2, "LabelTextStyleColor", h0VarA0, n.c.f61245m);
                                    tp tpVar2 = new tp();
                                    int i172 = (i11 & 7168) | androidx.media3.exoplayer.i5.R0;
                                    cVarE2 = androidx.compose.ui.graphics.h2.E(function3.r(n3VarI.y(), h0VarA0, Integer.valueOf((i172 >> 6) & org.objectweb.asm.w.Y1)).M());
                                    zM2 = h0VarA0.M(cVarE2);
                                    objR02 = h0VarA0.r0();
                                    if (!zM2) {
                                        objR02 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(cVarE2);
                                        h0VarA0.h0(objR02);
                                        Object objP2 = n3VarI.p();
                                        int i182 = ((((i172 << 3) & 57344) | 3072) >> 9) & org.objectweb.asm.w.Y1;
                                        function6.K(Float.valueOf(j(d9VarB)), androidx.compose.ui.graphics.h2.n(n(d9VarB32)), androidx.compose.ui.graphics.h2.n(h(androidx.compose.animation.core.y3.B(n3VarI, function3.r(objP2, h0VarA0, Integer.valueOf(i182)), function3.r(n3VarI.y(), h0VarA0, Integer.valueOf(i182)), (androidx.compose.animation.core.z0) tpVar2.r(n3VarI.w(), h0VarA0, 0), (androidx.compose.animation.core.b4) objR02, "LabelContentColor", h0VarA0, n.c.f61245m))), Float.valueOf(l(d9VarB22)), h0VarA0, Integer.valueOf((i11 >> 3) & 57344));
                                        h0Var2 = h0VarA0;
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i14 == 2) {
                                if (z10) {
                                }
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                h0VarA0.J();
                                Float fValueOf22 = Float.valueOf(f12);
                                cc ccVar52 = (cc) n3VarI.y();
                                h0VarA0.N(1246942589);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                i15 = iArr[ccVar52.ordinal()];
                                if (i15 == 1) {
                                }
                            } else if (i14 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            f12 = 0.0f;
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            h0VarA0.J();
                            Float fValueOf222 = Float.valueOf(f12);
                            cc ccVar522 = (cc) n3VarI.y();
                            h0VarA0.N(1246942589);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            i15 = iArr[ccVar522.ordinal()];
                            if (i15 == 1) {
                            }
                        }
                    } else if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                f11 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                androidx.compose.runtime.d9 d9VarB4 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(f11), (androidx.compose.animation.core.z0) qpVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "LabelProgress", h0VarA0, n.c.f61245m);
                rp rpVar2 = new rp();
                androidx.compose.animation.core.b4 b4VarP22 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                cc ccVar42 = (cc) n3VarI.p();
                h0VarA0.N(1246942589);
                if (androidx.compose.runtime.j0.G()) {
                }
                i14 = iArr[ccVar42.ordinal()];
                if (i14 == 1) {
                }
            } else if (i16 != 2) {
                if (i16 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f10 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                Float fValueOf3 = Float.valueOf(f10);
                cc ccVar32 = (cc) n3VarI.y();
                h0VarA0.N(389927550);
                if (androidx.compose.runtime.j0.G()) {
                }
                i13 = iArr[ccVar32.ordinal()];
                if (i13 != 1) {
                }
                f11 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                androidx.compose.runtime.d9 d9VarB42 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf3, Float.valueOf(f11), (androidx.compose.animation.core.z0) qpVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "LabelProgress", h0VarA0, n.c.f61245m);
                rp rpVar22 = new rp();
                androidx.compose.animation.core.b4 b4VarP222 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                cc ccVar422 = (cc) n3VarI.p();
                h0VarA0.N(1246942589);
                if (androidx.compose.runtime.j0.G()) {
                }
                i14 = iArr[ccVar422.ordinal()];
                if (i14 == 1) {
                }
            } else {
                f10 = 0.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                Float fValueOf32 = Float.valueOf(f10);
                cc ccVar322 = (cc) n3VarI.y();
                h0VarA0.N(389927550);
                if (androidx.compose.runtime.j0.G()) {
                }
                i13 = iArr[ccVar322.ordinal()];
                if (i13 != 1) {
                }
                f11 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                androidx.compose.runtime.d9 d9VarB422 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf32, Float.valueOf(f11), (androidx.compose.animation.core.z0) qpVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "LabelProgress", h0VarA0, n.c.f61245m);
                rp rpVar222 = new rp();
                androidx.compose.animation.core.b4 b4VarP2222 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                cc ccVar4222 = (cc) n3VarI.p();
                h0VarA0.N(1246942589);
                if (androidx.compose.runtime.j0.G()) {
                }
                i14 = iArr[ccVar4222.ordinal()];
                if (i14 == 1) {
                }
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.up
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return vp.i(this.f19556a, ccVar, j10, j11, function3, z10, function6, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}