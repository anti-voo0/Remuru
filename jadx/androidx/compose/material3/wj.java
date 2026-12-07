package androidx.compose.material3;

import androidx.compose.material3.im;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MaterialTheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\u001a@\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aJ\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aR\u0010\u0010\u001a\u00020\u00072\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0001¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\" \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001e\u001a\u00020\u001b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\" \u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u00148\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u0012\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/compose/material3/o6;", "colorScheme", "Landroidx/compose/material3/bx;", "shapes", "Landroidx/compose/material3/ka0;", "typography", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "j", "(Landroidx/compose/material3/o6;Landroidx/compose/material3/bx;Landroidx/compose/material3/ka0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/material3/im;", "motionScheme", "i", "(Landroidx/compose/material3/o6;Landroidx/compose/material3/im;Landroidx/compose/material3/bx;Landroidx/compose/material3/ka0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "g", "Landroidx/compose/foundation/text/selection/v5;", "q", "(Landroidx/compose/material3/o6;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/text/selection/v5;", "Landroidx/compose/runtime/g6;", "", "a", "Landroidx/compose/runtime/g6;", "o", "()Landroidx/compose/runtime/g6;", "LocalUsingExpressiveTheme", "", "b", "F", "TextSelectionBackgroundOpacity", "c", "p", "()V", "_localMotionScheme", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material3/MaterialThemeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,234:1\n75#2:235\n1282#3,6:236\n*S KotlinDebug\n*F\n+ 1 MaterialTheme.kt\nandroidx/compose/material3/MaterialThemeKt\n*L\n192#1:235\n220#1:236,6\n*E\n"})
public final class wj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<Boolean> f28475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f28476b = 0.4f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<im> f28477c;

    /* JADX INFO: compiled from: MaterialTheme.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o6 f28478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ im f28479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ bx f28480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ka0 f28481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28482e;

        /* JADX WARN: Multi-variable type inference failed */
        a(o6 o6Var, im imVar, bx bxVar, ka0 ka0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f28478a = o6Var;
            this.f28479b = imVar;
            this.f28480c = bxVar;
            this.f28481d = ka0Var;
            this.f28482e = function2;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1535649272, i10, -1, "androidx.compose.material3.MaterialExpressiveTheme.<anonymous> (MaterialTheme.kt:201)");
            }
            o6 o6VarN = this.f28478a;
            if (o6VarN == null) {
                o6VarN = r6.n();
            }
            o6 o6Var = o6VarN;
            im imVar = this.f28479b;
            if (imVar == null) {
                im.f22957a.getClass();
                imVar = im.b.f22959b;
            }
            im imVar2 = imVar;
            bx bxVar = this.f28480c;
            bx bxVar2 = bxVar == null ? new bx(null, null, null, null, null, 31, null) : bxVar;
            ka0 ka0Var = this.f28481d;
            wj.i(o6Var, imVar2, bxVar2, ka0Var == null ? new ka0(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null) : ka0Var, this.f28482e, h0Var, 0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MaterialTheme.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ka0 f28483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28484b;

        /* JADX WARN: Multi-variable type inference failed */
        b(ka0 ka0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f28483a = ka0Var;
            this.f28484b = function2;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1750539308, i10, -1, "androidx.compose.material3.MaterialTheme.<anonymous> (MaterialTheme.kt:106)");
            }
            q50.o(this.f28483a.e(), this.f28484b, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f28475a = new androidx.compose.runtime.e9(new tj(), defaultConstructorMarker);
        f28477c = new androidx.compose.runtime.e9(new uj(), defaultConstructorMarker);
    }

    public static /* synthetic */ boolean e() {
        return false;
    }

    private static final boolean f() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a7  */
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.m o6 o6Var, @qd.m im imVar, @qd.m bx bxVar, @qd.m ka0 ka0Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        o6 o6Var2;
        int i12;
        im imVar2;
        int i13;
        bx bxVar2;
        int i14;
        ka0 ka0Var2;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        final o6 o6Var3;
        final im imVar3;
        final bx bxVar3;
        final ka0 ka0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        o6 o6Var4;
        o6 o6Var5;
        im imVar4;
        ka0 ka0Var4;
        bx bxVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1317329884);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            o6Var2 = o6Var;
        } else if ((i10 & 6) == 0) {
            o6Var2 = o6Var;
            i12 = (h0VarA0.M(o6Var2) ? 4 : 2) | i10;
        } else {
            o6Var2 = o6Var;
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                imVar2 = imVar;
                i12 |= h0VarA0.M(imVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    bxVar2 = bxVar;
                    i12 |= h0VarA0.M(bxVar2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        ka0Var2 = ka0Var;
                        i12 |= h0VarA0.M(ka0Var2) ? 2048 : 1024;
                    }
                    if ((i11 & 16) != 0) {
                        if ((i10 & 24576) == 0) {
                            function22 = function2;
                            i12 |= h0VarA0.t0(function22) ? 16384 : 8192;
                        }
                        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                            if (i15 != 0) {
                                o6Var2 = null;
                            }
                            im imVar5 = i16 != 0 ? null : imVar2;
                            bx bxVar5 = i13 != 0 ? null : bxVar2;
                            ka0 ka0Var5 = i14 != 0 ? null : ka0Var2;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1317329884, i12, -1, "androidx.compose.material3.MaterialExpressiveTheme (MaterialTheme.kt:190)");
                            }
                            androidx.compose.runtime.g6<Boolean> g6Var = f28475a;
                            if (((Boolean) h0VarA0.f0(g6Var)).booleanValue()) {
                                h0VarA0.N(1458674654);
                                if (o6Var2 == null) {
                                    h0VarA0.N(-1061322393);
                                    o6 o6VarA = qj.f26453a.a(h0VarA0, 6);
                                    h0VarA0.J();
                                    o6Var5 = o6VarA;
                                } else {
                                    h0VarA0.N(-1061323292);
                                    h0VarA0.J();
                                    o6Var5 = o6Var2;
                                }
                                if (imVar5 == null) {
                                    h0VarA0.N(-1061320152);
                                    im imVarC = qj.f26453a.c(h0VarA0, 6);
                                    h0VarA0.J();
                                    imVar4 = imVarC;
                                } else {
                                    h0VarA0.N(-1061321082);
                                    h0VarA0.J();
                                    imVar4 = imVar5;
                                }
                                if (ka0Var5 == null) {
                                    h0VarA0.N(-1061318010);
                                    ka0 ka0VarE = qj.f26453a.e(h0VarA0, 6);
                                    h0VarA0.J();
                                    ka0Var4 = ka0VarE;
                                } else {
                                    h0VarA0.N(-1061318878);
                                    h0VarA0.J();
                                    ka0Var4 = ka0Var5;
                                }
                                if (bxVar5 == null) {
                                    h0VarA0.N(-1061316190);
                                    bx bxVarD = qj.f26453a.d(h0VarA0, 6);
                                    h0VarA0.J();
                                    bxVar4 = bxVarD;
                                } else {
                                    h0VarA0.N(-1061316934);
                                    h0VarA0.J();
                                    bxVar4 = bxVar5;
                                }
                                i(o6Var5, imVar4, bxVar4, ka0Var4, function22, h0VarA0, i12 & 57344, 0);
                                h0VarA0.J();
                                o6Var4 = o6Var2;
                            } else {
                                h0VarA0.N(1459011221);
                                o6Var4 = o6Var2;
                                androidx.compose.runtime.y0.f(g6Var.e(Boolean.TRUE), androidx.compose.runtime.internal.a0.e(1535649272, true, new a(o6Var4, imVar5, bxVar5, ka0Var5, function2), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                h0VarA0.J();
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            o6Var3 = o6Var4;
                            imVar3 = imVar5;
                            bxVar3 = bxVar5;
                            ka0Var3 = ka0Var5;
                        } else {
                            h0VarA0.E();
                            o6Var3 = o6Var2;
                            imVar3 = imVar2;
                            bxVar3 = bxVar2;
                            ka0Var3 = ka0Var2;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.vj
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return wj.h(o6Var3, imVar3, bxVar3, ka0Var3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    function22 = function2;
                    if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                ka0Var2 = ka0Var;
                if ((i11 & 16) != 0) {
                }
                function22 = function2;
                if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            bxVar2 = bxVar;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            ka0Var2 = ka0Var;
            if ((i11 & 16) != 0) {
            }
            function22 = function2;
            if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        imVar2 = imVar;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        bxVar2 = bxVar;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        ka0Var2 = ka0Var;
        if ((i11 & 16) != 0) {
        }
        function22 = function2;
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(o6 o6Var, im imVar, bx bxVar, ka0 ka0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(o6Var, imVar, bxVar, ka0Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0169  */
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.m o6 o6Var, @qd.m im imVar, @qd.m bx bxVar, @qd.m ka0 ka0Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        o6 o6VarA;
        int i12;
        im imVarC;
        bx bxVarD;
        ka0 ka0VarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(904511636);
        if ((i10 & 6) == 0) {
            if ((i11 & 1) == 0) {
                o6VarA = o6Var;
                int i13 = h0VarA0.M(o6VarA) ? 4 : 2;
                i12 = i13 | i10;
            } else {
                o6VarA = o6Var;
            }
            i12 = i13 | i10;
        } else {
            o6VarA = o6Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                imVarC = imVar;
                int i14 = h0VarA0.M(imVarC) ? 32 : 16;
                i12 |= i14;
            } else {
                imVarC = imVar;
            }
            i12 |= i14;
        } else {
            imVarC = imVar;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                bxVarD = bxVar;
                int i15 = h0VarA0.M(bxVarD) ? 256 : 128;
                i12 |= i15;
            } else {
                bxVarD = bxVar;
            }
            i12 |= i15;
        } else {
            bxVarD = bxVar;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                ka0VarE = ka0Var;
                int i16 = h0VarA0.M(ka0VarE) ? 2048 : 1024;
                i12 |= i16;
            } else {
                ka0VarE = ka0Var;
            }
            i12 |= i16;
        } else {
            ka0VarE = ka0Var;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 1) != 0) {
                    o6VarA = qj.f26453a.a(h0VarA0, 6);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    imVarC = qj.f26453a.c(h0VarA0, 6);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    bxVarD = qj.f26453a.d(h0VarA0, 6);
                    i12 &= -897;
                }
                if ((i11 & 8) != 0) {
                    ka0VarE = qj.f26453a.e(h0VarA0, 6);
                    i12 &= -7169;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(904511636, i12, -1, "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:95)");
                }
                androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{r6.p().e(o6VarA), f28477c.e(imVarC), androidx.compose.foundation.a4.d().e(ht.e(false, 0.0f, 0L, 7, null)), dx.h().e(bxVarD), androidx.compose.foundation.text.selection.x5.c().e(q(o6VarA, h0VarA0, i12 & 14)), ma0.d().e(ka0VarE)}, androidx.compose.runtime.internal.a0.e(-1750539308, true, new b(ka0VarE, function2), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{r6.p().e(o6VarA), f28477c.e(imVarC), androidx.compose.foundation.a4.d().e(ht.e(false, 0.0f, 0L, 7, null)), dx.h().e(bxVarD), androidx.compose.foundation.text.selection.x5.c().e(q(o6VarA, h0VarA0, i12 & 14)), ma0.d().e(ka0VarE)}, androidx.compose.runtime.internal.a0.e(-1750539308, true, new b(ka0VarE, function2), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                if (androidx.compose.runtime.j0.G()) {
                }
            }
        } else {
            h0VarA0.E();
        }
        final bx bxVar2 = bxVarD;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final o6 o6Var2 = o6VarA;
            final im imVar2 = imVarC;
            final ka0 ka0Var2 = ka0VarE;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.rj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return wj.l(o6Var2, imVar2, bxVar2, ka0Var2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e7  */
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@qd.m o6 o6Var, @qd.m bx bxVar, @qd.m ka0 ka0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        final ka0 ka0Var2;
        final bx bxVar2;
        final o6 o6Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-449719819);
        if ((i10 & 6) == 0) {
            i12 = (((i11 & 1) == 0 && h0VarA0.M(o6Var)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i11 & 2) == 0 && h0VarA0.M(bxVar)) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= ((i11 & 4) == 0 && h0VarA0.M(ka0Var)) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 1) != 0) {
                    o6Var = qj.f26453a.a(h0VarA0, 6);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    bxVar = qj.f26453a.d(h0VarA0, 6);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    ka0Var = qj.f26453a.e(h0VarA0, 6);
                    i12 &= -897;
                }
                o6 o6Var3 = o6Var;
                bx bxVar3 = bxVar;
                ka0 ka0Var3 = ka0Var;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-449719819, i12, -1, "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:59)");
                }
                int i13 = i12 << 3;
                i(o6Var3, qj.f26453a.c(h0VarA0, 6), bxVar3, ka0Var3, function2, h0VarA0, (i12 & 14) | (i13 & 896) | (i13 & 7168) | (i13 & 57344), 0);
                function22 = function2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                o6Var2 = o6Var3;
                bxVar2 = bxVar3;
                ka0Var2 = ka0Var3;
            } else {
                h0VarA0.E();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                o6 o6Var32 = o6Var;
                bx bxVar32 = bxVar;
                ka0 ka0Var32 = ka0Var;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                int i132 = i12 << 3;
                i(o6Var32, qj.f26453a.c(h0VarA0, 6), bxVar32, ka0Var32, function2, h0VarA0, (i12 & 14) | (i132 & 896) | (i132 & 7168) | (i132 & 57344), 0);
                function22 = function2;
                if (androidx.compose.runtime.j0.G()) {
                }
                o6Var2 = o6Var32;
                bxVar2 = bxVar32;
                ka0Var2 = ka0Var32;
            }
        } else {
            function22 = function2;
            h0VarA0.E();
            ka0Var2 = ka0Var;
            bxVar2 = bxVar;
            o6Var2 = o6Var;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.sj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return wj.k(o6Var2, bxVar2, ka0Var2, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(o6 o6Var, bx bxVar, ka0 ka0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        j(o6Var, bxVar, ka0Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(o6 o6Var, im imVar, bx bxVar, ka0 ka0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(o6Var, imVar, bxVar, ka0Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final im m() {
        im.f22957a.getClass();
        return im.c.f22966b;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<Boolean> o() {
        return f28475a;
    }

    private static /* synthetic */ void p() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.foundation.text.selection.v5 q(@qd.l o6 o6Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1866455512, i10, -1, "androidx.compose.material3.rememberTextSelectionColors (MaterialTheme.kt:217)");
        }
        long jD0 = o6Var.D0();
        boolean zU = h0Var.U(jD0);
        Object objR0 = h0Var.r0();
        if (zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            androidx.compose.foundation.text.selection.v5 v5Var = new androidx.compose.foundation.text.selection.v5(jD0, androidx.compose.ui.graphics.h2.w(jD0, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
            h0Var.h0(v5Var);
            objR0 = v5Var;
        }
        androidx.compose.foundation.text.selection.v5 v5Var2 = (androidx.compose.foundation.text.selection.v5) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v5Var2;
    }
}