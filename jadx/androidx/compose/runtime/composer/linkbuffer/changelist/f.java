package androidx.compose.runtime.composer.linkbuffer.changelist;

import androidx.compose.runtime.composer.linkbuffer.changelist.f;
import androidx.compose.runtime.composer.linkbuffer.changelist.l;
import androidx.compose.runtime.composer.linkbuffer.w;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.o6;
import androidx.compose.runtime.p5;
import androidx.compose.runtime.u4;
import androidx.compose.runtime.v4;
import androidx.compose.runtime.y3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:*,- ./0123456\u0019789:;<=\u0017>?@ABCDEFGH&I\u001d$J*K(\u0013LB'\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016*\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u0019\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H$¢\u0006\u0004\b\u0019\u0010\u0014J\u001b\u0010\u001d\u001a\u00020\u001c2\n\u0010\u001b\u001a\u00060\u0002j\u0002`\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u001c2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0016¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010'\u001a\u0004\b(\u0010)R\u0011\u0010+\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b*\u0010\"\u0082\u0001)MNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstu¨\u0006v"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "", "", "ints", "objects", "", "isExternallyVisible", "<init>", "(IIZ)V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "b", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "c", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/composer/linkbuffer/w;)J", "a", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "i", "toString", "()Ljava/lang/String;", "I", "d", "()I", "f", "Z", "h", "()Z", "e", "name", "s", "o0", "c0", "d0", "g0", "f0", "e0", "w", "x", "h0", "l", "a0", "m0", "l0", "n0", "j0", "y", "q", "j", "p0", "k0", "z", "r", "o", "p", "m", "n", "t", "u", "b0", "k", "v", "i0", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$a;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$b;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$c;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$d;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$e;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$f;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$g;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$h;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$i;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$j;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$l;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$m;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$n;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$o;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$p;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$q;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$r;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$t;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$u;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$v;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$w;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$x;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$y;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$z;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$a0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$b0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$c0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$d0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$e0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$f0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$g0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$h0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$i0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$j0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$l0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$m0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$n0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$o0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$p0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation\n+ 2 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/OperationKt\n*L\n1#1,1510:1\n1458#2,6:1511\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation\n*L\n87#1:1511,6\n*E\n"})
public abstract class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29903d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f29906c;

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$a;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "j", "()I", "Value", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$AppendValue\n*L\n1#1,1510:1\n332#1:1511\n332#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$AppendValue\n*L\n336#1:1511\n346#1:1512\n*E\n"})
    public static final class a extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final a f29907e = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29908f = 0;

        private a() {
            super(0, 1, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Object objA = iVar.a(0);
            if (objA instanceof g7) {
                eVar.e((g7) objA);
            }
            wVar.b(objA);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "value" : super.i(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$a0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "l", "()I", "FirstTailGroupToRemove", "m", "TailSlotCount", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$RemoveTailGroupsAndValues\n*L\n1#1,1510:1\n356#1:1511\n359#1:1512\n359#1:1513\n356#1:1514\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$RemoveTailGroupsAndValues\n*L\n363#1:1511\n364#1:1512\n374#1:1513\n375#1:1514\n*E\n"})
    public static final class a0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final a0 f29909e = new a0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29910f = 0;

        private a0() {
            super(2, 0, false, 6, null);
        }

        public static /* synthetic */ boolean j(e0.e eVar, int i10, int i11, Object obj) {
            k(eVar, i10, i11, obj);
            return false;
        }

        private static final boolean k(e0.e eVar, int i10, int i11, Object obj) {
            if (obj instanceof androidx.compose.runtime.c0) {
                ((androidx.compose.runtime.c0) obj).e();
                return false;
            }
            if (obj instanceof g7) {
                eVar.d((g7) obj);
                return false;
            }
            if (!(obj instanceof m6)) {
                return false;
            }
            ((m6) obj).E();
            return false;
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l final e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            int i10 = iVar.getInt(1);
            int i11 = iVar.getInt(0);
            wVar.g0(wVar.q(), i11, i10, new w.a() { // from class: androidx.compose.runtime.composer.linkbuffer.changelist.g
                @Override // androidx.compose.runtime.composer.linkbuffer.w.a
                public final boolean a(int i12, int i13, Object obj) {
                    f.a0.j(eVar, i12, i13, obj);
                    return false;
                }
            });
            wVar.a0(i10);
            while (wVar.m() != i11) {
                wVar.X();
            }
            while (wVar.m() >= 0) {
                wVar.Q(true);
            }
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "firstTailGroupToRemove" : i10 == 1 ? "tailSlotCount" : super.g(i10);
        }

        public final int l() {
            return 0;
        }

        public final int m() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$b;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/a;", "j", "()I", "Changes", "Landroidx/compose/runtime/internal/m0;", "k", "EffectiveNodeIndex", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$ApplyChangeList\n*L\n1#1,1510:1\n1178#1:1511\n1181#1:1512\n1181#1:1513\n1178#1:1514\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$ApplyChangeList\n*L\n1185#1:1511\n1186#1:1512\n1196#1:1513\n1198#1:1514\n*E\n"})
    public static final class b extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final b f29911e = new b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29912f = 0;

        private b() {
            super(0, 2, false, 1, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            androidx.compose.runtime.internal.m0 m0Var = (androidx.compose.runtime.internal.m0) iVar.a(1);
            int iA = m0Var != null ? m0Var.a() : 0;
            androidx.compose.runtime.composer.linkbuffer.changelist.a aVar = (androidx.compose.runtime.composer.linkbuffer.changelist.a) iVar.a(0);
            if (iA > 0) {
                hVar = new p5(hVar, iA);
            }
            aVar.g(hVar, wVar, eVar, hVar2 != null ? new l.b(hVar2, wVar) : null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "changes" : i10 == 1 ? "effectiveNodeIndex" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$b0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class b0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final b0 f29913e = new b0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29914f = 0;

        private b0() {
            super(0, 0, false, 7, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            wVar.S();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$c;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final c f29915e = new c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29916f = 0;

        private c() {
            super(0, 0, false, 3, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            wVar.P(67108864);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$c0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/composer/linkbuffer/a;", "j", "()I", "AnchorHandle", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$SeekToAnchor\n*L\n1#1,1510:1\n158#1:1511\n158#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$SeekToAnchor\n*L\n162#1:1511\n172#1:1512\n*E\n"})
    public static final class c0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final c0 f29917e = new c0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29918f = 0;

        private c0() {
            super(0, 1, false, 1, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            wVar.T(((androidx.compose.runtime.composer.linkbuffer.a) iVar.a(0)).c());
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "anchorHandle" : super.i(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R \u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$d;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/internal/m0;", "j", "()I", "EffectiveNodeIndex", "", "", "k", "Nodes", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$CopyNodesToNewAnchorLocation\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,1510:1\n1008#1:1511\n1011#1:1512\n1008#1:1513\n1011#1:1514\n79#2,5:1515\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$CopyNodesToNewAnchorLocation\n*L\n1015#1:1511\n1016#1:1512\n1026#1:1513\n1027#1:1514\n1029#1:1515,5\n*E\n"})
    public static final class d extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final d f29919e = new d();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29920f = 0;

        private d() {
            super(0, 2, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            int iA = ((androidx.compose.runtime.internal.m0) iVar.a(0)).a();
            List list = (List) iVar.a(1);
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = list.get(i10);
                Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                int i11 = iA + i10;
                hVar.m(i11, obj);
                hVar.l(i11, obj);
            }
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "effectiveNodeIndex" : i10 == 1 ? "nodes" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$d0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "j", "()I", "GroupHandleHighBits", "k", "GroupHandleLowBits", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$SeekToGroupHandle\n*L\n1#1,1510:1\n179#1:1511\n182#1:1512\n179#1,4:1513\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$SeekToGroupHandle\n*L\n186#1:1511\n187#1:1512\n197#1:1513,4\n*E\n"})
    public static final class d0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final d0 f29921e = new d0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29922f = 0;

        private d0() {
            super(2, 0, false, 2, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            wVar.T(androidx.compose.runtime.composer.linkbuffer.changelist.j.a(iVar, 0, 1));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "group[32..63]" : i10 == 1 ? "group[0..31]" : super.g(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0018\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017¨\u0006!"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$e;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/u4;", "l", "()I", "ResolvedState", "Landroidx/compose/runtime/m0;", "k", "ParentCompositionContext", "Landroidx/compose/runtime/v4;", "j", "From", "m", "To", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$CopySlotTableToHandleLocation\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 3 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n1#1,1510:1\n1054#1:1511\n1057#1:1512\n1060#1:1513\n1063#1:1514\n1060#1:1515\n1063#1:1516\n1057#1:1517\n1054#1:1518\n87#2,3:1519\n91#2,3:1523\n70#3:1522\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$CopySlotTableToHandleLocation\n*L\n1067#1:1511\n1068#1:1512\n1069#1:1513\n1070#1:1514\n1080#1:1515\n1081#1:1516\n1082#1:1517\n1085#1:1518\n1091#1:1519,3\n1091#1:1523,3\n1103#1:1522\n*E\n"})
    public static final class e extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final e f29923e = new e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29924f = 0;

        private e() {
            super(0, 4, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            v4 v4Var = (v4) iVar.a(2);
            v4 v4Var2 = (v4) iVar.a(3);
            androidx.compose.runtime.m0 m0Var = (androidx.compose.runtime.m0) iVar.a(1);
            u4 u4VarR = (u4) iVar.a(0);
            if (u4VarR == null && (u4VarR = m0Var.r(v4Var)) == null) {
                throw androidx.compose.runtime.o0.a("Could not resolve state for movable content");
            }
            androidx.compose.runtime.composer.linkbuffer.w wVarP0 = androidx.compose.runtime.composer.linkbuffer.d0.h(u4VarR.b()).P0();
            try {
                wVarP0.Z();
                wVarP0.Z();
                long jD = wVar.D(wVarP0, wVarP0.u(), (((long) (-1)) & 4294967295L) | (((long) wVar.h(wVar.m())) << 32));
                wVarP0.e();
                j1 j1VarB = v4Var2.b();
                Intrinsics.n(j1VarB, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner");
                androidx.compose.runtime.composer.linkbuffer.d0.g(wVar.s(), (int) jD, (o6) j1VarB);
            } catch (Throwable th) {
                wVarP0.e();
                throw th;
            }
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "resolvedState" : i10 == 1 ? "resolvedCompositionContext" : i10 == 2 ? "from" : i10 == 3 ? "to" : super.i(i10);
        }

        public final int j() {
            return 2;
        }

        public final int k() {
            return 1;
        }

        public final int l() {
            return 0;
        }

        public final int m() {
            return 3;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$e0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Lkotlin/Function0;", "j", "()I", "Effect", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$SideEffect\n*L\n1#1,1510:1\n229#1:1511\n229#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$SideEffect\n*L\n233#1:1511\n243#1:1512\n*E\n"})
    public static final class e0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final e0 f29925e = new e0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29926f = 0;

        private e0() {
            super(0, 1, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            eVar.a((Function0) iVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "effect" : super.i(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.composer.linkbuffer.changelist.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$f;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class C0214f extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final C0214f f29927e = new C0214f();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29928f = 0;

        private C0214f() {
            super(0, 0, false, 7, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            androidx.compose.runtime.composer.linkbuffer.z.e(wVar, eVar);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$f0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class f0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final f0 f29929e = new f0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29930f = 0;

        private f0() {
            super(0, 0, false, 7, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            wVar.X();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ9\u0010\u0016\u001a\u00020\u0015*\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0012\u0010\u001d\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0012\u0010\u001f\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$g;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "i", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/internal/m0;", "j", "()I", "EffectiveNodeIndexOut", "l", "GroupHandleLowBits", "k", "GroupHandleHighBits", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$DetermineMovableContentNodeIndex\n*L\n1#1,1510:1\n969#1:1511\n972#1:1512\n966#1:1513\n966#1:1514\n972#1:1515\n969#1:1516\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$DetermineMovableContentNodeIndex\n*L\n976#1:1511\n977#1:1512\n983#1:1513\n993#1:1514\n998#1:1515\n998#1:1516\n*E\n"})
    public static final class g extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final g f29931e = new g();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29932f = 0;

        private g() {
            super(2, 1, false, 4, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            androidx.compose.runtime.internal.m0 m0Var = (androidx.compose.runtime.internal.m0) iVar.a(0);
            long jA = androidx.compose.runtime.composer.linkbuffer.changelist.j.a(iVar, 1, 0);
            Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            m0Var.b(androidx.compose.runtime.composer.linkbuffer.changelist.l.i(wVar, jA, hVar));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "groupHandle[32..63]" : i10 == 1 ? "groupHandle[0..31]" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "effectiveNodeIndexOut" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 1;
        }

        public final int l() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$g0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class g0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final g0 f29933e = new g0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29934f = 0;

        private g0() {
            super(0, 0, false, 7, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            wVar.Z();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$h;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/u4;", "j", "()I", "ResolvedState", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$DisposeMovableContentState\n*L\n1#1,1510:1\n1157#1:1511\n1157#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$DisposeMovableContentState\n*L\n1161#1:1511\n1171#1:1512\n*E\n"})
    public static final class h extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final h f29935e = new h();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29936f = 0;

        private h() {
            super(0, 1, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            ((u4) iVar.a(0)).a();
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "resolvedState" : super.i(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$h0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/m6;", "j", "()I", "Scope", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$StartResumingScope\n*L\n1#1,1510:1\n290#1:1511\n290#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$StartResumingScope\n*L\n294#1:1511\n304#1:1512\n*E\n"})
    public static final class h0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final h0 f29937e = new h0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29938f = 0;

        private h0() {
            super(0, 1, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            eVar.c((m6) iVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "scope" : super.i(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$i;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "", "j", "()I", "Nodes", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$Downs\n*L\n1#1,1510:1\n134#1:1511\n134#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$Downs\n*L\n138#1:1511\n149#1:1512\n*E\n"})
    public static final class i extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final i f29939e = new i();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29940f = 0;

        private i() {
            super(0, 1, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            for (Object obj : (Object[]) iVar.a(0)) {
                hVar.n(obj);
            }
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "nodes" : super.i(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012$\b\u0002\u0010\n\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0013\u001a\u00020\t*\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R3\u0010\n\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR#\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0006¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R+\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010%0$0\u001c8\u0006¢\u0006\u0012\n\u0004\b&\u0010\u001e\u0012\u0004\b(\u0010\"\u001a\u0004\b'\u0010 ¨\u0006*"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$i0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "", "ints", "objects", "Lkotlin/Function3;", "Landroidx/compose/runtime/h;", "Landroidx/compose/runtime/composer/linkbuffer/w;", "Le0/e;", "", "block", "<init>", "(IILkotlin/jvm/functions/Function3;)V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "applier", "slots", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "toString", "()Ljava/lang/String;", "e", "Lkotlin/jvm/functions/Function3;", "l", "()Lkotlin/jvm/functions/Function3;", "", "f", "Ljava/util/List;", "m", "()Ljava/util/List;", "n", "()V", "intParams", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "", "g", "o", "p", "objParams", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$TestOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1510:1\n1#2:1511\n*E\n"})
    public static final class i0 extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f29941h = 8;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final Function3<androidx.compose.runtime.h<?>, androidx.compose.runtime.composer.linkbuffer.w, e0.e, Unit> f29942e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final List<Integer> f29943f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private final List<s<Object>> f29944g;

        @qd.p
        public i0() {
            this(0, 0, null, 7, null);
        }

        public static Unit j(androidx.compose.runtime.h hVar, androidx.compose.runtime.composer.linkbuffer.w wVar, e0.e eVar) {
            return Unit.f107790a;
        }

        private static final Unit k(androidx.compose.runtime.h hVar, androidx.compose.runtime.composer.linkbuffer.w wVar, e0.e eVar) {
            return Unit.f107790a;
        }

        public static /* synthetic */ void n() {
        }

        public static /* synthetic */ void p() {
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            this.f29942e.r(hVar, wVar, eVar);
        }

        @qd.l
        public final Function3<androidx.compose.runtime.h<?>, androidx.compose.runtime.composer.linkbuffer.w, e0.e, Unit> l() {
            return this.f29942e;
        }

        @qd.l
        public final List<Integer> m() {
            return this.f29943f;
        }

        @qd.l
        public final List<s<Object>> o() {
            return this.f29944g;
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String toString() {
            return "TestOperation(ints = " + d() + ", objects = " + f() + ")@" + System.identityHashCode(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @qd.p
        public i0(int i10, int i11, @qd.l Function3<? super androidx.compose.runtime.h<?>, ? super androidx.compose.runtime.composer.linkbuffer.w, ? super e0.e, Unit> function3) {
            super(i10, i11, false, 4, null);
            this.f29942e = function3;
            ArrayList arrayList = new ArrayList(i10);
            for (int i12 = 0; i12 < i10; i12++) {
                arrayList.add(Integer.valueOf(i12));
            }
            this.f29943f = arrayList;
            ArrayList arrayList2 = new ArrayList(i11);
            for (int i13 = 0; i13 < i11; i13++) {
                arrayList2.add(s.a(i13));
            }
            this.f29944g = arrayList2;
        }

        public /* synthetic */ i0(int i10, int i11, Function3 function3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? new androidx.compose.runtime.composer.linkbuffer.changelist.h() : function3);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$j;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Lkotlin/Function1;", "Landroidx/compose/runtime/l0;", "j", "()I", "Action", "k", "Composition", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$EndCompositionScope\n*L\n1#1,1510:1\n571#1:1511\n574#1:1512\n571#1:1513\n574#1:1514\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$EndCompositionScope\n*L\n578#1:1511\n579#1:1512\n589#1:1513\n590#1:1514\n*E\n"})
    public static final class j extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final j f29945e = new j();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29946f = 0;

        private j() {
            super(0, 2, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            ((Function1) iVar.a(0)).invoke((androidx.compose.runtime.l0) iVar.a(1));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "anchor" : i10 == 1 ? "composition" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$j0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "j", "()I", "Data", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateAuxData\n*L\n1#1,1510:1\n509#1:1511\n509#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateAuxData\n*L\n513#1:1511\n523#1:1512\n*E\n"})
    public static final class j0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final j0 f29947e = new j0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29948f = 0;

        private j0() {
            super(0, 1, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            wVar.b0(iVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "data" : super.i(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class k extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final k f29949e = new k();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29950f = 0;

        private k() {
            super(0, 0, false, 7, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            while (wVar.q() >= 0) {
                if (wVar.C()) {
                    hVar.o();
                }
                wVar.g();
            }
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R3\u0010\u001c\u001a#\u0012\u001f\u0012\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u00120\u0019¢\u0006\u0002\b\u001a0\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "k", "()I", "Value", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "j", "Block", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateNode\n*L\n1#1,1510:1\n609#1:1511\n612#1:1512\n609#1:1513\n612#1:1514\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateNode\n*L\n616#1:1511\n617#1:1512\n627#1:1513\n628#1:1514\n*E\n"})
    public static final class k0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final k0 f29951e = new k0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29952f = 0;

        private k0() {
            super(0, 2, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            hVar.k((Function2) iVar.a(1), iVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "value" : i10 == 1 ? "block" : super.i(i10);
        }

        public final int j() {
            return 1;
        }

        public final int k() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$l;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/m6;", "j", "()I", "Scope", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$EndResumingScope\n*L\n1#1,1510:1\n311#1:1511\n311#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$EndResumingScope\n*L\n315#1:1511\n325#1:1512\n*E\n"})
    public static final class l extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final l f29953e = new l();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29954f = 0;

        private l() {
            super(0, 1, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            eVar.h((m6) iVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "scope" : super.i(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$l0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/composer/linkbuffer/k;", "j", "()I", "After", "Landroidx/compose/runtime/y3;", "k", "Holder", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateRememberObserverHolderOrdering\n*L\n1#1,1510:1\n441#1:1511\n444#1:1512\n444#1:1513\n441#1:1514\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateRememberObserverHolderOrdering\n*L\n448#1:1511\n449#1:1512\n459#1:1513\n460#1:1514\n*E\n"})
    public static final class l0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final l0 f29955e = new l0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29956f = 0;

        private l0() {
            super(0, 2, false, 4, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            ((y3) iVar.a(1)).d((androidx.compose.runtime.composer.linkbuffer.k) iVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "after" : i10 == 1 ? "rememberObserverHolder" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\u0011\u001a\u00060\u000fj\u0002`\u0010*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u001a\u001a\u00020\u0019*\u00020\f2\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR \u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0012\u0010\"\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0012\u0010$\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b#\u0010\u001fR\u0012\u0010&\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b%\u0010\u001f¨\u0006'"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$m;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "i", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "c", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/composer/linkbuffer/w;)J", "Landroidx/compose/runtime/h;", "applier", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Lkotlin/Function0;", "", "j", "()I", "Factory", "m", "InsertIndex", "k", "GroupHandleHigh", "l", "GroupHandleLow", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertNodeFixup\n*L\n1#1,1510:1\n779#1:1511\n782#1:1512\n785#1:1513\n776#1:1514\n782#1,4:1515\n776#1:1519\n779#1:1520\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertNodeFixup\n*L\n789#1:1511\n790#1:1512\n791#1:1513\n797#1:1514\n802#1:1515,4\n810#1:1519\n811#1:1520\n*E\n"})
    public static final class m extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final m f29957e = new m();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29958f = 0;

        private m() {
            super(3, 1, false, 4, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Object objInvoke = ((Function0) iVar.a(0)).invoke();
            int i10 = iVar.getInt(0);
            int iA = (int) androidx.compose.runtime.composer.linkbuffer.changelist.j.a(iVar, 1, 2);
            Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            wVar.c0(iA, objInvoke);
            hVar.l(i10, objInvoke);
            hVar.n(objInvoke);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected long c(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar) {
            return androidx.compose.runtime.composer.linkbuffer.changelist.j.a(iVar, 1, 2);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "insertIndex" : i10 == 1 ? "groupHandleHigh" : i10 == 2 ? "groupHandleLow" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "factory" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 1;
        }

        public final int l() {
            return 2;
        }

        public final int m() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ9\u0010\u0016\u001a\u00020\u0015*\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$m0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "i", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "j", "()I", "SlotAddress", "", "k", "Value", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateValue\n*L\n1#1,1510:1\n404#1:1511\n407#1:1512\n407#1:1513\n404#1:1514\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateValue\n*L\n411#1:1511\n417#1:1512\n427#1:1513\n428#1:1514\n*E\n"})
    public static final class m0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final m0 f29959e = new m0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29960f = 0;

        private m0() {
            super(1, 1, false, 4, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Object objA = iVar.a(0);
            int i10 = iVar.getInt(0);
            if (objA instanceof g7) {
                eVar.e((g7) objA);
            }
            Object objV = wVar.V(i10, objA);
            if (objV instanceof g7) {
                eVar.d((g7) objV);
            } else if (objV instanceof m6) {
                ((m6) objV).E();
            }
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "slotAddress" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "value" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ9\u0010\u0016\u001a\u00020\u0015*\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00180\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001e\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0018\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b \u0010\u001b¨\u0006\""}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$n;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "i", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Lkotlin/Function0;", "", "k", "()I", "Factory", "l", "InsertIndex", "Landroidx/compose/runtime/composer/linkbuffer/k;", "j", "Anchor", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertNodeFixupByAnchor\n*L\n1#1,1510:1\n826#1:1511\n823#1:1512\n829#1:1513\n823#1:1514\n826#1:1515\n829#1:1516\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertNodeFixupByAnchor\n*L\n833#1:1511\n839#1:1512\n840#1:1513\n850#1:1514\n851#1:1515\n852#1:1516\n*E\n"})
    public static final class n extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final n f29961e = new n();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29962f = 0;

        private n() {
            super(1, 2, false, 4, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Object objInvoke = ((Function0) iVar.a(0)).invoke();
            int i10 = iVar.getInt(0);
            int iB = ((androidx.compose.runtime.composer.linkbuffer.k) iVar.a(1)).b();
            Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            wVar.c0(iB, objInvoke);
            hVar.l(i10, objInvoke);
            hVar.n(objInvoke);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "insertIndex" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "factory" : i10 == 1 ? "anchor" : super.i(i10);
        }

        public final int j() {
            return 1;
        }

        public final int k() {
            return 0;
        }

        public final int l() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ9\u0010\u0016\u001a\u00020\u0015*\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$n0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "i", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "j", "()I", "SlotIndex", "", "k", "Value", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateValueRelative\n*L\n1#1,1510:1\n468#1:1511\n471#1:1512\n471#1:1513\n468#1:1514\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateValueRelative\n*L\n475#1:1511\n481#1:1512\n491#1:1513\n492#1:1514\n*E\n"})
    public static final class n0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final n0 f29963e = new n0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29964f = 0;

        private n0() {
            super(1, 1, false, 4, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Object objA = iVar.a(0);
            int i10 = iVar.getInt(0);
            if (objA instanceof g7) {
                eVar.e((g7) objA);
            }
            Object objW = wVar.W(i10, objA);
            if (objW instanceof g7) {
                eVar.d((g7) objW);
            } else if (objW instanceof m6) {
                ((m6) objW).E();
            }
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "slotIndex" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "value" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ9\u0010\u0016\u001a\u00020\u0015*\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001c\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0019¨\u0006 "}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$o;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "i", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "k", "()I", "SourceHighBits", "l", "SourceLowBits", "Landroidx/compose/runtime/composer/linkbuffer/r;", "j", "FromSlotTable", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertSlots\n*L\n1#1,1510:1\n687#1:1511\n690#1:1512\n693#1:1513\n693#1:1514\n687#1,4:1515\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertSlots\n*L\n697#1:1511\n698#1:1512\n704#1:1513\n715#1:1514\n716#1:1515,4\n*E\n"})
    public static final class o extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final o f29965e = new o();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29966f = 0;

        private o() {
            super(2, 1, false, 4, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            androidx.compose.runtime.composer.linkbuffer.w.G(wVar, (androidx.compose.runtime.composer.linkbuffer.r) iVar.a(0), androidx.compose.runtime.composer.linkbuffer.changelist.j.a(iVar, 0, 1), 0L, 4, null);
            wVar.X();
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "source[32..63]" : i10 == 1 ? "source[0..31]" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "from" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 0;
        }

        public final int l() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$o0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "j", "()I", "Count", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$Ups\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1510:1\n114#1:1511\n114#1:1512\n1#2:1513\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$Ups\n*L\n118#1:1511\n128#1:1512\n*E\n"})
    public static final class o0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final o0 f29967e = new o0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29968f = 0;

        private o0() {
            super(1, 0, false, 6, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            int i10 = iVar.getInt(0);
            for (int i11 = 0; i11 < i10; i11++) {
                hVar.o();
            }
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "count" : super.g(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ9\u0010\u0016\u001a\u00020\u0015*\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001c\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0019R\u0018\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b!\u0010\u0019¨\u0006#"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$p;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "i", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "l", "()I", "SourceHighBits", "m", "SourceLowBits", "Landroidx/compose/runtime/composer/linkbuffer/r;", "k", "FromSlotTable", "Landroidx/compose/runtime/composer/linkbuffer/changelist/e;", "j", "Fixups", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertSlotsWithFixups\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n*L\n1#1,1510:1\n724#1:1511\n727#1:1512\n730#1:1513\n733#1:1514\n730#1:1515\n733#1:1516\n724#1,4:1524\n87#2,7:1517\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertSlotsWithFixups\n*L\n737#1:1511\n738#1:1512\n744#1:1513\n745#1:1514\n755#1:1515\n756#1:1516\n768#1:1524,4\n758#1:1517,7\n*E\n"})
    public static final class p extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final p f29969e = new p();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29970f = 0;

        private p() {
            super(2, 2, false, 4, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            l.b bVar;
            androidx.compose.runtime.composer.linkbuffer.r rVar = (androidx.compose.runtime.composer.linkbuffer.r) iVar.a(0);
            androidx.compose.runtime.composer.linkbuffer.changelist.e eVar2 = (androidx.compose.runtime.composer.linkbuffer.changelist.e) iVar.a(1);
            androidx.compose.runtime.composer.linkbuffer.w wVarP0 = rVar.P0();
            if (hVar2 != null) {
                try {
                    bVar = new l.b(hVar2, wVar);
                } catch (Throwable th) {
                    wVarP0.e();
                    throw th;
                }
            } else {
                bVar = null;
            }
            eVar2.g(hVar, wVarP0, eVar, bVar);
            Unit unit = Unit.f107790a;
            wVarP0.e();
            androidx.compose.runtime.composer.linkbuffer.w.G(wVar, rVar, androidx.compose.runtime.composer.linkbuffer.changelist.j.a(iVar, 0, 1), 0L, 4, null);
            wVar.X();
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "sourceHandle[32..63]" : i10 == 1 ? "sourceHandle[0..31]" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "from" : i10 == 1 ? "fixups" : super.i(i10);
        }

        public final int j() {
            return 1;
        }

        public final int k() {
            return 0;
        }

        public final int l() {
            return 0;
        }

        public final int m() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$p0;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class p0 extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final p0 f29971e = new p0();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29972f = 0;

        private p0() {
            super(0, 0, false, 7, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            hVar.e();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$q;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "j", "()I", "Offset", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$MoveGroup\n*L\n1#1,1510:1\n540#1:1511\n540#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$MoveGroup\n*L\n544#1:1511\n554#1:1512\n*E\n"})
    public static final class q extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final q f29973e = new q();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29974f = 0;

        private q() {
            super(1, 0, false, 6, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            wVar.H(iVar.getInt(0));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "offset" : super.g(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0012\u0010\u001c\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$r;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "k", "()I", "From", "l", "To", "j", "Count", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$MoveNode\n*L\n1#1,1510:1\n659#1:1511\n662#1:1512\n665#1:1513\n659#1,7:1514\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$MoveNode\n*L\n669#1:1511\n670#1:1512\n671#1:1513\n681#1:1514,7\n*E\n"})
    public static final class r extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final r f29975e = new r();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29976f = 0;

        private r() {
            super(3, 0, false, 6, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            hVar.i(iVar.getInt(0), iVar.getInt(1), iVar.getInt(2));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "from" : i10 == 1 ? "to" : i10 == 2 ? "count" : super.g(i10);
        }

        public final int j() {
            return 2;
        }

        public final int k() {
            return 0;
        }

        public final int l() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "T", "", "", "offset", "b", "(I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    public static final class s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f29977a;

        private /* synthetic */ s(int i10) {
            this.f29977a = i10;
        }

        public static final /* synthetic */ s a(int i10) {
            return new s(i10);
        }

        public static <T> int b(int i10) {
            return i10;
        }

        public static boolean c(int i10, Object obj) {
            return (obj instanceof s) && i10 == ((s) obj).f29977a;
        }

        public static final boolean d(int i10, int i11) {
            return i10 == i11;
        }

        public static int f(int i10) {
            return Integer.hashCode(i10);
        }

        public static String g(int i10) {
            return androidx.compose.animation.core.z.a("ObjectParameter(offset=", i10, ')');
        }

        public final int e() {
            return this.f29977a;
        }

        public boolean equals(Object obj) {
            return c(this.f29977a, obj);
        }

        public final /* synthetic */ int h() {
            return this.f29977a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f29977a);
        }

        public String toString() {
            return g(this.f29977a);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00060\rj\u0002`\u000e*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0018\u001a\u00020\u0017*\u00020\n2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001c\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001e\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0012\u0010 \u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001b¨\u0006!"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$t;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "c", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/composer/linkbuffer/w;)J", "Landroidx/compose/runtime/h;", "applier", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "l", "()I", "InsertIndex", "j", "GroupHandleHigh", "k", "GroupHandleLow", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$PostInsertNodeFixup\n*L\n1#1,1510:1\n863#1:1511\n866#1:1512\n869#1:1513\n866#1,4:1514\n863#1:1518\n866#1,4:1519\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$PostInsertNodeFixup\n*L\n873#1:1511\n874#1:1512\n875#1:1513\n880#1:1514,4\n888#1:1518\n889#1:1519,4\n*E\n"})
    public static final class t extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final t f29978e = new t();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29979f = 0;

        private t() {
            super(3, 0, false, 6, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            int i10 = iVar.getInt(0);
            int iA = (int) androidx.compose.runtime.composer.linkbuffer.changelist.j.a(iVar, 1, 2);
            hVar.o();
            hVar.m(i10, wVar.J(iA));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected long c(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar) {
            return androidx.compose.runtime.composer.linkbuffer.changelist.j.a(iVar, 1, 2);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "insertIndex" : i10 == 1 ? "groupHandleHigh" : i10 == 2 ? "groupHandleLow" : super.g(i10);
        }

        public final int j() {
            return 1;
        }

        public final int k() {
            return 2;
        }

        public final int l() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ9\u0010\u0016\u001a\u00020\u0015*\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$u;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "i", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "k", "()I", "InsertIndex", "Landroidx/compose/runtime/composer/linkbuffer/k;", "j", "Anchor", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$PostInsertNodeFixupByAnchor\n*L\n1#1,1510:1\n899#1:1511\n902#1:1512\n899#1:1513\n902#1:1514\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$PostInsertNodeFixupByAnchor\n*L\n906#1:1511\n912#1:1512\n922#1:1513\n923#1:1514\n*E\n"})
    public static final class u extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final u f29980e = new u();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29981f = 0;

        private u() {
            super(1, 1, false, 4, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            int i10 = iVar.getInt(0);
            int iB = ((androidx.compose.runtime.composer.linkbuffer.k) iVar.a(0)).b();
            hVar.o();
            hVar.m(i10, wVar.J(iB));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "insertIndex" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "anchor" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$v;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/j1;", "j", "()I", "Composition", "Landroidx/compose/runtime/m0;", "k", "ParentCompositionContext", "Landroidx/compose/runtime/v4;", "l", "Reference", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$ReleaseMovableGroup\n*L\n1#1,1510:1\n1122#1:1511\n1125#1:1512\n1128#1:1513\n1122#1:1514\n1125#1:1515\n1128#1:1516\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$ReleaseMovableGroup\n*L\n1132#1:1511\n1133#1:1512\n1134#1:1513\n1145#1:1514\n1146#1:1515\n1147#1:1516\n*E\n"})
    public static final class v extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final v f29982e = new v();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29983f = 0;

        private v() {
            super(0, 3, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            androidx.compose.runtime.composer.linkbuffer.changelist.l.k((j1) iVar.a(0), (androidx.compose.runtime.m0) iVar.a(1), (v4) iVar.a(2), wVar, hVar);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "composition" : i10 == 1 ? "parentCompositionContext" : i10 == 2 ? "reference" : super.i(i10);
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 1;
        }

        public final int l() {
            return 2;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$w;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/g7;", "j", "()I", "Value", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$Remember\n*L\n1#1,1510:1\n249#1:1511\n249#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$Remember\n*L\n253#1:1511\n263#1:1512\n*E\n"})
    public static final class w extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final w f29984e = new w();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29985f = 0;

        private w() {
            super(0, 1, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            eVar.e((g7) iVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "value" : super.i(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$x;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "parameter", "", "i", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/m6;", "j", "()I", "Scope", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$RememberPausingScope\n*L\n1#1,1510:1\n269#1:1511\n269#1:1512\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$RememberPausingScope\n*L\n273#1:1511\n283#1:1512\n*E\n"})
    public static final class x extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final x f29986e = new x();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29987f = 0;

        private x() {
            super(0, 1, false, 5, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            eVar.g((m6) iVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String i(int i10) {
            return i10 == 0 ? "scope" : super.i(i10);
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$y;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class y extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final y f29988e = new y();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29989f = 0;

        private y() {
            super(0, 0, false, 7, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            androidx.compose.runtime.composer.linkbuffer.z.g(wVar, eVar);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/f$z;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "k", "()I", "RemoveIndex", "j", "Count", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$RemoveNode\n*L\n1#1,1510:1\n635#1:1511\n638#1:1512\n635#1,4:1513\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$RemoveNode\n*L\n642#1:1511\n643#1:1512\n653#1:1513,4\n*E\n"})
    public static final class z extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final z f29990e = new z();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f29991f = 0;

        private z() {
            super(2, 0, false, 6, null);
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        protected void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            hVar.b(iVar.getInt(0), iVar.getInt(1));
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.f
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "removeIndex" : i10 == 1 ? "count" : super.g(i10);
        }

        public final int j() {
            return 1;
        }

        public final int k() {
            return 0;
        }
    }

    public /* synthetic */ f(int i10, int i11, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? true : z10);
    }

    protected abstract void a(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2);

    public final void b(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) throws Throwable {
        long jC = c(iVar, wVar);
        try {
            a(iVar, hVar, wVar, eVar, hVar2);
        } catch (Throwable th) {
            throw androidx.compose.runtime.composer.linkbuffer.changelist.l.f(th, hVar2, wVar, jC);
        }
    }

    protected long c(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.i iVar, @qd.l androidx.compose.runtime.composer.linkbuffer.w wVar) {
        return -1L;
    }

    public final int d() {
        return this.f29904a;
    }

    @qd.l
    public final String e() {
        String strV = ((ClassReference) Reflection.d(getClass())).V();
        return strV == null ? "" : strV;
    }

    public final int f() {
        return this.f29905b;
    }

    @qd.l
    public String g(int i10) {
        return androidx.compose.animation.core.z.a("IntParameter(", i10, ')');
    }

    public final boolean h() {
        return this.f29906c;
    }

    @qd.l
    public String i(int i10) {
        return androidx.compose.animation.core.z.a("ObjectParameter(", i10, ')');
    }

    @qd.l
    public String toString() {
        return e();
    }

    public /* synthetic */ f(int i10, int i11, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, z10);
    }

    private f(int i10, int i11, boolean z10) {
        this.f29904a = i10;
        this.f29905b = i11;
        this.f29906c = z10;
    }
}