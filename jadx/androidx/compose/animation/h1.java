package androidx.compose.animation;

import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LookaheadAnimationVisualDebugHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aT\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00002\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a*\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\"\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011\" \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0017"}, d2 = {"", "isEnabled", "Landroidx/compose/ui/graphics/h2;", "overlayColor", "multipleMatchesColor", "unmatchedElementColor", "isShowKeyLabelEnabled", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "b", "(ZJJJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "debugColor", "a", "(JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "", "I", "colorIndex", "Landroidx/collection/r2;", "", "Landroidx/collection/r2;", "keyToColor", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f7190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.collection.r2<Object, androidx.compose.ui.graphics.h2> f7191b = new androidx.collection.r2<>(0, 1, null);

    /* JADX INFO: compiled from: LookaheadAnimationVisualDebugHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f7192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f7193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7194d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.f7192b = j10;
            this.f7193c = function2;
            this.f7194d = i10;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            h1.a(this.f7192b, this.f7193c, h0Var, n6.a(this.f7194d | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LookaheadAnimationVisualDebugHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f7196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f7197d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f7198e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f7199f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f7200g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f7201h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f7202i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(boolean z10, long j10, long j11, long j12, boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.f7195b = z10;
            this.f7196c = j10;
            this.f7197d = j11;
            this.f7198e = j12;
            this.f7199f = z11;
            this.f7200g = function2;
            this.f7201h = i10;
            this.f7202i = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            h1.b(this.f7195b, this.f7196c, this.f7197d, this.f7198e, this.f7199f, this.f7200g, h0Var, n6.a(this.f7201h | 1), this.f7202i);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 22238, key = 1657127863, startOffset = 21990)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @s0
    @androidx.compose.runtime.q
    public static final void a(long j10, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1657127863);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1657127863, i11, -1, "androidx.compose.animation.CustomizedLookaheadAnimationVisualDebugging (LookaheadAnimationVisualDebugHelper.kt:591)");
            }
            androidx.compose.runtime.y0.f(d0.a().e(androidx.compose.ui.graphics.h2.n(j10)), function2, h0VarA0, (i11 & org.objectweb.asm.w.Y1) | h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new a(j10, function2, i10));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 21189, key = 1722790302, startOffset = 20523)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @s0
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(boolean z10, long j10, long j11, long j12, boolean z11, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        boolean z12;
        int i12;
        long j13;
        int i13;
        long j14;
        int i14;
        long j15;
        int i15;
        boolean z13;
        boolean z14;
        long j16;
        long j17;
        long j18;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1722790302);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else if ((i10 & 6) == 0) {
            z12 = z10;
            i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
        } else {
            z12 = z10;
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                j13 = j10;
                i12 |= h0VarA0.U(j13) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    j14 = j11;
                    i12 |= h0VarA0.U(j14) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        j15 = j12;
                        i12 |= h0VarA0.U(j15) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            i12 |= h0VarA0.P(z11) ? 16384 : 8192;
                        }
                        if ((i10 & n.c.f61245m) == 0) {
                            i12 |= h0VarA0.t0(function2) ? 131072 : 65536;
                        }
                        if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
                            z14 = i16 != 0 ? true : z12;
                            long jD = i17 != 0 ? androidx.compose.ui.graphics.j2.d(2150934611L) : j13;
                            long jD2 = i13 != 0 ? androidx.compose.ui.graphics.j2.d(4293542709L) : j14;
                            long jD3 = i14 != 0 ? androidx.compose.ui.graphics.j2.d(4288323750L) : j15;
                            boolean z15 = i15 != 0 ? false : z11;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1722790302, i12, -1, "androidx.compose.animation.LookaheadAnimationVisualDebugging (LookaheadAnimationVisualDebugHelper.kt:558)");
                            }
                            androidx.compose.runtime.y0.f(d0.c().e(new e1(z14, jD, jD2, jD3, z15, null)), function2, h0VarA0, h6.f30453i | ((i12 >> 12) & org.objectweb.asm.w.Y1));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j16 = jD;
                            j17 = jD2;
                            j18 = jD3;
                            z13 = z15;
                        } else {
                            h0VarA0.E();
                            z13 = z11;
                            z14 = z12;
                            j16 = j13;
                            j17 = j14;
                            j18 = j15;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new b(z14, j16, j17, j18, z13, function2, i10, i11));
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    if ((i10 & n.c.f61245m) == 0) {
                    }
                    if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                j15 = j12;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                if ((i10 & n.c.f61245m) == 0) {
                }
                if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            j14 = j11;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            j15 = j12;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            if ((i10 & n.c.f61245m) == 0) {
            }
            if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        j13 = j10;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        j14 = j11;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        j15 = j12;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        if ((i10 & n.c.f61245m) == 0) {
        }
        if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }
}