package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.composer.gapbuffer.changelist.j;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.internal.m0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.o0;
import androidx.compose.runtime.o6;
import androidx.compose.runtime.p2;
import androidx.compose.runtime.p5;
import androidx.compose.runtime.u4;
import androidx.compose.runtime.v4;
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
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:&&'\u001d\u0016()*+,\u0011-./0123456789:;<=>?#@\u001a!$AB\u0014CB\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u0011\u001a\u00020\u0010*\u00020\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0016\u001a\u00020\u0010*\u00020\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH$¢\u0006\u0004\b\u0016\u0010\u0012J\u001b\u0010\u001a\u001a\u00020\u00192\n\u0010\u0018\u001a\u00060\u0002j\u0002`\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u00192\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b#\u0010\"R\u0011\u0010%\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b$\u0010\u001f\u0082\u0001%DEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefgh¨\u0006i"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "", "", "ints", "objects", "<init>", "(II)V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "b", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/composer/gapbuffer/e;", "c", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/composer/gapbuffer/q;)Landroidx/compose/runtime/composer/gapbuffer/e;", "a", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "h", "toString", "()Ljava/lang/String;", "I", "d", "()I", "f", "e", "name", "t", "k0", "b0", "w", "x", "d0", "l", "f0", "j0", "g0", "h0", "n", "m", "y", "r", "j", "c0", "i", "l0", "i0", "z", "s", "p", "q", "o", "u", "a0", "k", "v", "e0", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$a;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$b;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$c;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$d;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$e;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$f;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$g;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$h;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$i;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$j;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$k;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$l;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$m;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$n;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$o;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$p;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$q;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$r;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$s;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$u;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$v;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$w;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$x;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$y;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$z;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$a0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$b0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$c0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$d0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$e0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$f0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$g0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$h0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$i0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$j0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$k0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$l0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation\n+ 2 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/OperationKt\n*L\n1#1,1159:1\n1108#2,6:1160\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation\n*L\n63#1:1160,6\n*E\n"})
public abstract class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f29634c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29636b;

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$a;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "i", "()I", "Distance", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$AdvanceSlotsBy\n*L\n1#1,1159:1\n133#1:1160\n133#1:1161\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$AdvanceSlotsBy\n*L\n137#1:1160\n147#1:1161\n*E\n"})
    public static final class a extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final a f29637d = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29638e = 0;

        private a() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            qVar.B(gVar.getInt(0));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "distance" : super.g(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$a0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class a0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final a0 f29639d = new a0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29640e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private a0() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            qVar.n1();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$b;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/composer/gapbuffer/e;", "i", "()I", "Anchor", "", "j", "Value", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$AppendValue\n*L\n1#1,1159:1\n259#1:1160\n262#1:1161\n259#1:1162\n262#1:1163\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$AppendValue\n*L\n266#1:1160\n267#1:1161\n277#1:1162\n278#1:1163\n*E\n"})
    public static final class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final b f29641d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29642e = 0;

        private b() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            androidx.compose.runtime.composer.gapbuffer.e eVar2 = (androidx.compose.runtime.composer.gapbuffer.e) gVar.a(0);
            Object objA = gVar.a(1);
            if (objA instanceof g7) {
                eVar.e((g7) objA);
            }
            qVar.F(eVar2, objA);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "anchor" : i10 == 1 ? "value" : super.h(i10);
        }

        public final int i() {
            return 0;
        }

        public final int j() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$b0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Lkotlin/Function0;", "i", "()I", "Effect", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$SideEffect\n*L\n1#1,1159:1\n156#1:1160\n156#1:1161\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$SideEffect\n*L\n160#1:1160\n170#1:1161\n*E\n"})
    public static final class b0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final b0 f29643d = new b0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29644e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private b0() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            eVar.a((Function0) gVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "effect" : super.h(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$c;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/a;", "i", "()I", "Changes", "Landroidx/compose/runtime/internal/m0;", "j", "EffectiveNodeIndex", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$ApplyChangeList\n*L\n1#1,1159:1\n984#1:1160\n987#1:1161\n987#1:1162\n984#1:1163\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$ApplyChangeList\n*L\n991#1:1160\n992#1:1161\n1002#1:1162\n1004#1:1163\n*E\n"})
    public static final class c extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final c f29645d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29646e = 0;

        private c() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            m0 m0Var = (m0) gVar.a(1);
            int iA = m0Var != null ? m0Var.a() : 0;
            androidx.compose.runtime.composer.gapbuffer.changelist.a aVar = (androidx.compose.runtime.composer.gapbuffer.changelist.a) gVar.a(0);
            if (iA > 0) {
                hVar = new p5(hVar, iA);
            }
            aVar.g(hVar, qVar, eVar, hVar2 != null ? new j.a(hVar2, qVar) : null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "changes" : i10 == 1 ? "effectiveNodeIndex" : super.h(i10);
        }

        public final int i() {
            return 0;
        }

        public final int j() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$c0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class c0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final c0 f29647d = new c0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29648e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private c0() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            qVar.w1();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R \u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$d;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/internal/m0;", "i", "()I", "EffectiveNodeIndex", "", "", "j", "Nodes", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$CopyNodesToNewAnchorLocation\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,1159:1\n842#1:1160\n845#1:1161\n842#1:1162\n845#1:1163\n79#2,5:1164\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$CopyNodesToNewAnchorLocation\n*L\n849#1:1160\n850#1:1161\n860#1:1162\n861#1:1163\n863#1:1164,5\n*E\n"})
    public static final class d extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final d f29649d = new d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29650e = 0;

        private d() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            int iA = ((m0) gVar.a(0)).a();
            List list = (List) gVar.a(1);
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = list.get(i10);
                Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                int i11 = iA + i10;
                hVar.m(i11, obj);
                hVar.l(i11, obj);
            }
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "effectiveNodeIndex" : i10 == 1 ? "nodes" : super.h(i10);
        }

        public final int i() {
            return 0;
        }

        public final int j() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$d0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/m6;", "i", "()I", "Scope", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$StartResumingScope\n*L\n1#1,1159:1\n217#1:1160\n217#1:1161\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$StartResumingScope\n*L\n221#1:1160\n231#1:1161\n*E\n"})
    public static final class d0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final d0 f29651d = new d0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29652e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private d0() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            eVar.c((m6) gVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "scope" : super.h(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.composer.gapbuffer.changelist.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0018\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017¨\u0006!"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$e;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/u4;", "k", "()I", "ResolvedState", "Landroidx/compose/runtime/m0;", "j", "ParentCompositionContext", "Landroidx/compose/runtime/v4;", "i", "From", "l", "To", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$CopySlotTableToAnchorLocation\n*L\n1#1,1159:1\n874#1:1160\n877#1:1161\n880#1:1162\n883#1:1163\n880#1:1164\n883#1:1165\n877#1:1166\n874#1:1167\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$CopySlotTableToAnchorLocation\n*L\n887#1:1160\n888#1:1161\n889#1:1162\n890#1:1163\n900#1:1164\n901#1:1165\n902#1:1166\n905#1:1167\n*E\n"})
    public static final class C0212e extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final C0212e f29653d = new C0212e();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29654e = 0;

        private C0212e() {
            super(0, 4, 1, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            v4 v4Var = (v4) gVar.a(2);
            v4 v4Var2 = (v4) gVar.a(3);
            androidx.compose.runtime.m0 m0Var = (androidx.compose.runtime.m0) gVar.a(1);
            u4 u4VarR = (u4) gVar.a(0);
            if (u4VarR == null && (u4VarR = m0Var.r(v4Var)) == null) {
                throw o0.a("Could not resolve state for movable content");
            }
            List<androidx.compose.runtime.composer.gapbuffer.e> listS0 = qVar.S0(1, androidx.compose.runtime.composer.gapbuffer.p.z(u4VarR.b()), 2);
            m6.a aVar = m6.f30916h;
            j1 j1VarB = v4Var2.b();
            Intrinsics.n(j1VarB, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner");
            aVar.a(qVar, listS0, (o6) j1VarB);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "resolvedState" : i10 == 1 ? "resolvedCompositionContext" : i10 == 2 ? "from" : i10 == 3 ? "to" : super.h(i10);
        }

        public final int i() {
            return 2;
        }

        public final int j() {
            return 1;
        }

        public final int k() {
            return 0;
        }

        public final int l() {
            return 3;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012$\b\u0002\u0010\n\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0013\u001a\u00020\t*\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R3\u0010\n\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR#\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0006¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R+\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010%0$0\u001c8\u0006¢\u0006\u0012\n\u0004\b&\u0010\u001e\u0012\u0004\b(\u0010\"\u001a\u0004\b'\u0010 ¨\u0006*"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$e0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "", "ints", "objects", "Lkotlin/Function3;", "Landroidx/compose/runtime/h;", "Landroidx/compose/runtime/composer/gapbuffer/q;", "Le0/e;", "", "block", "<init>", "(IILkotlin/jvm/functions/Function3;)V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "applier", "slots", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "toString", "()Ljava/lang/String;", "d", "Lkotlin/jvm/functions/Function3;", "k", "()Lkotlin/jvm/functions/Function3;", "", "e", "Ljava/util/List;", "l", "()Ljava/util/List;", "m", "()V", "intParams", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "", "f", "n", "o", "objParams", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$TestOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1159:1\n1#2:1160\n*E\n"})
    public static final class e0 extends e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f29655g = 8;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final Function3<androidx.compose.runtime.h<?>, androidx.compose.runtime.composer.gapbuffer.q, e0.e, Unit> f29656d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final List<Integer> f29657e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final List<t<Object>> f29658f;

        @qd.p
        public e0() {
            this(0, 0, null, 7, null);
        }

        public static Unit i(androidx.compose.runtime.h hVar, androidx.compose.runtime.composer.gapbuffer.q qVar, e0.e eVar) {
            return Unit.f107790a;
        }

        private static final Unit j(androidx.compose.runtime.h hVar, androidx.compose.runtime.composer.gapbuffer.q qVar, e0.e eVar) {
            return Unit.f107790a;
        }

        public static /* synthetic */ void m() {
        }

        public static /* synthetic */ void o() {
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            this.f29656d.r(hVar, qVar, eVar);
        }

        @qd.l
        public final Function3<androidx.compose.runtime.h<?>, androidx.compose.runtime.composer.gapbuffer.q, e0.e, Unit> k() {
            return this.f29656d;
        }

        @qd.l
        public final List<Integer> l() {
            return this.f29657e;
        }

        @qd.l
        public final List<t<Object>> n() {
            return this.f29658f;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String toString() {
            return "TestOperation(ints = " + d() + ", objects = " + f() + ")@" + System.identityHashCode(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @qd.p
        public e0(int i10, int i11, @qd.l Function3<? super androidx.compose.runtime.h<?>, ? super androidx.compose.runtime.composer.gapbuffer.q, ? super e0.e, Unit> function3) {
            super(i10, i11, null);
            this.f29656d = function3;
            ArrayList arrayList = new ArrayList(i10);
            for (int i12 = 0; i12 < i10; i12++) {
                arrayList.add(Integer.valueOf(i12));
            }
            this.f29657e = arrayList;
            ArrayList arrayList2 = new ArrayList(i11);
            for (int i13 = 0; i13 < i11; i13++) {
                arrayList2.add(t.a(i13));
            }
            this.f29658f = arrayList2;
        }

        public /* synthetic */ e0(int i10, int i11, Function3 function3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? new androidx.compose.runtime.composer.gapbuffer.changelist.f() : function3);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$f;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class f extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final f f29659d = new f();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29660e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private f() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            p2.w(qVar, eVar);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$f0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "i", "()I", "Count", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$TrimParentValues\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotWriter\n*L\n1#1,1159:1\n288#1:1160\n288#1:1161\n1823#2,6:1162\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$TrimParentValues\n*L\n292#1:1160\n302#1:1161\n303#1:1162,6\n*E\n"})
    public static final class f0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final f0 f29661d = new f0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29662e = 0;

        private f0() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            int i10 = gVar.getInt(0);
            int iL0 = qVar.l0();
            int iD1 = qVar.D1(iL0);
            int iC1 = qVar.C1(iL0);
            for (int iMax = Math.max(iD1, iC1 - i10); iMax < iC1; iMax++) {
                Object obj = qVar.f29829c[qVar.T(iMax)];
                if (obj instanceof g7) {
                    eVar.d((g7) obj);
                } else if (obj instanceof m6) {
                    ((m6) obj).E();
                }
            }
            qVar.P1(i10);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "count" : super.g(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$g;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/internal/m0;", "j", "()I", "EffectiveNodeIndexOut", "Landroidx/compose/runtime/composer/gapbuffer/e;", "i", "Anchor", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$DetermineMovableContentNodeIndex\n*L\n1#1,1159:1\n809#1:1160\n812#1:1161\n809#1:1162\n812#1:1163\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$DetermineMovableContentNodeIndex\n*L\n816#1:1160\n817#1:1161\n827#1:1162\n832#1:1163\n*E\n"})
    public static final class g extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final g f29663d = new g();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29664e = 0;

        private g() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            m0 m0Var = (m0) gVar.a(0);
            androidx.compose.runtime.composer.gapbuffer.e eVar2 = (androidx.compose.runtime.composer.gapbuffer.e) gVar.a(1);
            Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            m0Var.b(androidx.compose.runtime.composer.gapbuffer.changelist.j.i(qVar, eVar2, hVar));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "effectiveNodeIndexOut" : i10 == 1 ? "anchor" : super.h(i10);
        }

        public final int i() {
            return 1;
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ9\u0010\u0016\u001a\u00020\u0015*\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001aR\u0012\u0010 \u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001a¨\u0006!"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$g0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "h", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "k", "()I", "Value", "Landroidx/compose/runtime/composer/gapbuffer/e;", "i", "Anchor", "j", "GroupSlotIndex", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateAnchoredValue\n*L\n1#1,1159:1\n362#1:1160\n356#1:1161\n359#1:1162\n356#1:1163\n359#1:1164\n362#1:1165\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateAnchoredValue\n*L\n366#1:1160\n372#1:1161\n373#1:1162\n383#1:1163\n384#1:1164\n385#1:1165\n*E\n"})
    public static final class g0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final g0 f29665d = new g0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29666e = 0;

        private g0() {
            super(1, 2, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Object objA = gVar.a(0);
            androidx.compose.runtime.composer.gapbuffer.e eVar2 = (androidx.compose.runtime.composer.gapbuffer.e) gVar.a(1);
            int i10 = gVar.getInt(0);
            if (objA instanceof g7) {
                eVar.e((g7) objA);
            }
            Object objR1 = qVar.r1(qVar.E(eVar2), i10, objA);
            if (objR1 instanceof g7) {
                eVar.d((g7) objR1);
            } else if (objR1 instanceof m6) {
                ((m6) objR1).E();
            }
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "groupSlotIndex" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "value" : i10 == 1 ? "anchor" : super.h(i10);
        }

        public final int i() {
            return 1;
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$h;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "", "i", "()I", "Nodes", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$Downs\n*L\n1#1,1159:1\n109#1:1160\n109#1:1161\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$Downs\n*L\n113#1:1160\n124#1:1161\n*E\n"})
    public static final class h extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final h f29667d = new h();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29668e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private h() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            for (Object obj : (Object[]) gVar.a(0)) {
                hVar.n(obj);
            }
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "nodes" : super.h(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$h0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "i", "()I", "Data", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateAuxData\n*L\n1#1,1159:1\n404#1:1160\n404#1:1161\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateAuxData\n*L\n408#1:1160\n418#1:1161\n*E\n"})
    public static final class h0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final h0 f29669d = new h0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29670e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private h0() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            qVar.T1(gVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "data" : super.h(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$i;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Lkotlin/Function1;", "Landroidx/compose/runtime/l0;", "i", "()I", "Action", "j", "Composition", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$EndCompositionScope\n*L\n1#1,1159:1\n508#1:1160\n511#1:1161\n508#1:1162\n511#1:1163\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$EndCompositionScope\n*L\n515#1:1160\n516#1:1161\n526#1:1162\n527#1:1163\n*E\n"})
    public static final class i extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final i f29671d = new i();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29672e = 0;

        private i() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            ((Function1) gVar.a(0)).invoke((androidx.compose.runtime.l0) gVar.a(1));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "anchor" : i10 == 1 ? "composition" : super.h(i10);
        }

        public final int i() {
            return 0;
        }

        public final int j() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R3\u0010\u001c\u001a#\u0012\u001f\u0012\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u00120\u0019¢\u0006\u0002\b\u001a0\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$i0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "j", "()I", "Value", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "i", "Block", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateNode\n*L\n1#1,1159:1\n546#1:1160\n549#1:1161\n546#1:1162\n549#1:1163\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateNode\n*L\n553#1:1160\n554#1:1161\n564#1:1162\n565#1:1163\n*E\n"})
    public static final class i0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final i0 f29673d = new i0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29674e = 0;

        private i0() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            hVar.k((Function2) gVar.a(1), gVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "value" : i10 == 1 ? "block" : super.h(i10);
        }

        public final int i() {
            return 1;
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$j;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class j extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final j f29675d = new j();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29676e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private j() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            qVar.W();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ9\u0010\u0016\u001a\u00020\u0015*\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0012\u0010\u001d\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$j0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "h", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "", "j", "()I", "Value", "i", "GroupSlotIndex", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateValue\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotWriter\n*L\n1#1,1159:1\n320#1:1160\n317#1:1161\n317#1:1162\n320#1:1163\n1756#2:1164\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateValue\n*L\n324#1:1160\n330#1:1161\n340#1:1162\n341#1:1163\n345#1:1164\n*E\n"})
    public static final class j0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final j0 f29677d = new j0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29678e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private j0() {
            int i10 = 1;
            super(i10, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Object objA = gVar.a(0);
            int i10 = gVar.getInt(0);
            if (objA instanceof g7) {
                eVar.e((g7) objA);
            }
            Object objR1 = qVar.r1(qVar.i0(), i10, objA);
            if (objR1 instanceof g7) {
                eVar.d((g7) objR1);
            } else if (objR1 instanceof m6) {
                ((m6) objR1).E();
            }
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "groupSlotIndex" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "value" : super.h(i10);
        }

        public final int i() {
            return 0;
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$k;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class k extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final k f29679d = new k();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29680e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private k() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            androidx.compose.runtime.composer.gapbuffer.changelist.j.j(qVar, hVar, 0);
            qVar.W();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$k0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "i", "()I", "Count", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$Ups\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1159:1\n89#1:1160\n89#1:1161\n1#2:1162\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$Ups\n*L\n93#1:1160\n103#1:1161\n*E\n"})
    public static final class k0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final k0 f29681d = new k0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29682e = 0;

        private k0() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            int i10 = gVar.getInt(0);
            for (int i11 = 0; i11 < i10; i11++) {
                hVar.o();
            }
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "count" : super.g(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$l;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/m6;", "i", "()I", "Scope", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$EndResumingScope\n*L\n1#1,1159:1\n238#1:1160\n238#1:1161\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$EndResumingScope\n*L\n242#1:1160\n252#1:1161\n*E\n"})
    public static final class l extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final l f29683d = new l();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29684e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private l() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            eVar.h((m6) gVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "scope" : super.h(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$l0;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class l0 extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final l0 f29685d = new l0();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29686e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private l0() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            hVar.e();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$m;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/composer/gapbuffer/e;", "i", "()I", "Anchor", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$EnsureGroupStarted\n*L\n1#1,1159:1\n435#1:1160\n435#1:1161\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$EnsureGroupStarted\n*L\n439#1:1160\n449#1:1161\n*E\n"})
    public static final class m extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final m f29687d = new m();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29688e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private m() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            qVar.Z((androidx.compose.runtime.composer.gapbuffer.e) gVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "anchor" : super.h(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$n;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class n extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final n f29689d = new n();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29690e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private n() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            qVar.Y(0);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0019\u001a\u00020\u0018*\u00020\f2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0012\u0010!\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0018\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\"\u0010\u001e¨\u0006$"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$o;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "h", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Landroidx/compose/runtime/composer/gapbuffer/e;", "c", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/composer/gapbuffer/q;)Landroidx/compose/runtime/composer/gapbuffer/e;", "Landroidx/compose/runtime/h;", "applier", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Lkotlin/Function0;", "", "i", "()I", "Factory", "k", "InsertIndex", "j", "GroupAnchor", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertNodeFixup\n*L\n1#1,1159:1\n706#1:1160\n703#1:1161\n709#1:1162\n709#1:1163\n703#1:1164\n709#1:1165\n706#1:1166\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertNodeFixup\n*L\n713#1:1160\n719#1:1161\n720#1:1162\n725#1:1163\n733#1:1164\n734#1:1165\n735#1:1166\n*E\n"})
    public static final class o extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final o f29691d = new o();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29692e = 0;

        private o() {
            super(1, 2, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            Object objInvoke = ((Function0) gVar.a(0)).invoke();
            androidx.compose.runtime.composer.gapbuffer.e eVar2 = (androidx.compose.runtime.composer.gapbuffer.e) gVar.a(1);
            int i10 = gVar.getInt(0);
            Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            qVar.X1(eVar2, objInvoke);
            hVar.l(i10, objInvoke);
            hVar.n(objInvoke);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.m
        protected androidx.compose.runtime.composer.gapbuffer.e c(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar) {
            return (androidx.compose.runtime.composer.gapbuffer.e) gVar.a(1);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "insertIndex" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "factory" : i10 == 1 ? "groupAnchor" : super.h(i10);
        }

        public final int i() {
            return 0;
        }

        public final int j() {
            return 1;
        }

        public final int k() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$p;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/composer/gapbuffer/e;", "i", "()I", "Anchor", "Landroidx/compose/runtime/composer/gapbuffer/n;", "j", "FromSlotTable", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertSlots\n*L\n1#1,1159:1\n624#1:1160\n627#1:1161\n627#1:1162\n624#1:1163\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertSlots\n*L\n631#1:1160\n632#1:1161\n642#1:1162\n643#1:1163\n*E\n"})
    public static final class p extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final p f29693d = new p();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29694e = 0;

        private p() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            androidx.compose.runtime.composer.gapbuffer.n nVar = (androidx.compose.runtime.composer.gapbuffer.n) gVar.a(1);
            androidx.compose.runtime.composer.gapbuffer.e eVar2 = (androidx.compose.runtime.composer.gapbuffer.e) gVar.a(0);
            qVar.I();
            eVar2.getClass();
            qVar.O0(nVar, nVar.a0(eVar2), false);
            qVar.X();
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "anchor" : i10 == 1 ? "from" : super.h(i10);
        }

        public final int i() {
            return 0;
        }

        public final int j() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$q;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/composer/gapbuffer/e;", "i", "()I", "Anchor", "Landroidx/compose/runtime/composer/gapbuffer/n;", "k", "FromSlotTable", "Landroidx/compose/runtime/composer/gapbuffer/changelist/d;", "j", "Fixups", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertSlotsWithFixups\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1159:1\n657#1:1160\n660#1:1161\n663#1:1162\n660#1:1163\n657#1:1164\n663#1:1165\n207#2,4:1166\n212#2,3:1171\n1#3:1170\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertSlotsWithFixups\n*L\n667#1:1160\n668#1:1161\n669#1:1162\n679#1:1163\n680#1:1164\n681#1:1165\n683#1:1166,4\n683#1:1171,3\n683#1:1170\n*E\n"})
    public static final class q extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final q f29695d = new q();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29696e = 0;

        private q() {
            super(0, 3, 1, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            j.a aVar;
            androidx.compose.runtime.composer.gapbuffer.n nVar = (androidx.compose.runtime.composer.gapbuffer.n) gVar.a(1);
            androidx.compose.runtime.composer.gapbuffer.e eVar2 = (androidx.compose.runtime.composer.gapbuffer.e) gVar.a(0);
            androidx.compose.runtime.composer.gapbuffer.changelist.d dVar = (androidx.compose.runtime.composer.gapbuffer.changelist.d) gVar.a(2);
            androidx.compose.runtime.composer.gapbuffer.q qVarE0 = nVar.E0();
            if (hVar2 != null) {
                try {
                    aVar = new j.a(hVar2, qVar);
                } catch (Throwable th) {
                    qVarE0.N(false);
                    throw th;
                }
            } else {
                aVar = null;
            }
            dVar.f(hVar, qVarE0, eVar, aVar);
            Unit unit = Unit.f107790a;
            qVarE0.N(true);
            qVar.I();
            eVar2.getClass();
            qVar.O0(nVar, nVar.a0(eVar2), false);
            qVar.X();
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "anchor" : i10 == 1 ? "from" : i10 == 2 ? "fixups" : super.h(i10);
        }

        public final int i() {
            return 0;
        }

        public final int j() {
            return 2;
        }

        public final int k() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$r;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "i", "()I", "Offset", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$MoveCurrentGroup\n*L\n1#1,1159:1\n466#1:1160\n466#1:1161\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$MoveCurrentGroup\n*L\n470#1:1160\n480#1:1161\n*E\n"})
    public static final class r extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final r f29697d = new r();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29698e = 0;

        private r() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            qVar.Q0(gVar.getInt(0));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "offset" : super.g(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0012\u0010\u001c\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$s;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "j", "()I", "From", "k", "To", "i", "Count", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$MoveNode\n*L\n1#1,1159:1\n596#1:1160\n599#1:1161\n602#1:1162\n596#1,7:1163\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$MoveNode\n*L\n606#1:1160\n607#1:1161\n608#1:1162\n618#1:1163,7\n*E\n"})
    public static final class s extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final s f29699d = new s();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29700e = 0;

        private s() {
            super(3, 0, 2, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            hVar.i(gVar.getInt(0), gVar.getInt(1), gVar.getInt(2));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "from" : i10 == 1 ? "to" : i10 == 2 ? "count" : super.g(i10);
        }

        public final int i() {
            return 2;
        }

        public final int j() {
            return 0;
        }

        public final int k() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "T", "", "", "offset", "b", "(I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    public static final class t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f29701a;

        private /* synthetic */ t(int i10) {
            this.f29701a = i10;
        }

        public static final /* synthetic */ t a(int i10) {
            return new t(i10);
        }

        public static <T> int b(int i10) {
            return i10;
        }

        public static boolean c(int i10, Object obj) {
            return (obj instanceof t) && i10 == ((t) obj).f29701a;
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
            return this.f29701a;
        }

        public boolean equals(Object obj) {
            return c(this.f29701a, obj);
        }

        public final /* synthetic */ int h() {
            return this.f29701a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f29701a);
        }

        public String toString() {
            return g(this.f29701a);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0019\u001a\u00020\u0018*\u00020\f2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0012\u0010\u001d\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001c¨\u0006 "}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$u;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "h", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Landroidx/compose/runtime/composer/gapbuffer/e;", "c", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/composer/gapbuffer/q;)Landroidx/compose/runtime/composer/gapbuffer/e;", "Landroidx/compose/runtime/h;", "applier", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "j", "()I", "InsertIndex", "i", "GroupAnchor", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$PostInsertNodeFixup\n*L\n1#1,1159:1\n746#1:1160\n749#1:1161\n749#1:1162\n749#1:1163\n746#1:1164\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$PostInsertNodeFixup\n*L\n753#1:1160\n759#1:1161\n764#1:1162\n772#1:1163\n773#1:1164\n*E\n"})
    public static final class u extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final u f29702d = new u();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29703e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private u() {
            int i10 = 1;
            super(i10, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            androidx.compose.runtime.composer.gapbuffer.e eVar2 = (androidx.compose.runtime.composer.gapbuffer.e) gVar.a(0);
            int i10 = gVar.getInt(0);
            hVar.o();
            hVar.m(i10, qVar.W0(eVar2));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.m
        protected androidx.compose.runtime.composer.gapbuffer.e c(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar) {
            return (androidx.compose.runtime.composer.gapbuffer.e) gVar.a(0);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "insertIndex" : super.g(i10);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "groupAnchor" : super.h(i10);
        }

        public final int i() {
            return 0;
        }

        public final int j() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$v;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/j1;", "i", "()I", "Composition", "Landroidx/compose/runtime/m0;", "j", "ParentCompositionContext", "Landroidx/compose/runtime/v4;", "k", "Reference", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$ReleaseMovableGroupAtCurrent\n*L\n1#1,1159:1\n946#1:1160\n949#1:1161\n952#1:1162\n946#1:1163\n952#1:1164\n949#1:1165\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$ReleaseMovableGroupAtCurrent\n*L\n956#1:1160\n957#1:1161\n958#1:1162\n968#1:1163\n969#1:1164\n970#1:1165\n*E\n"})
    public static final class v extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final v f29704d = new v();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29705e = 0;

        private v() {
            super(0, 3, 1, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            j1 j1Var = (j1) gVar.a(0);
            v4 v4Var = (v4) gVar.a(2);
            ((androidx.compose.runtime.m0) gVar.a(1)).q(v4Var, androidx.compose.runtime.j0.h(j1Var, v4Var, qVar, null), hVar);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "composition" : i10 == 1 ? "parentCompositionContext" : i10 == 2 ? "reference" : super.h(i10);
        }

        public final int i() {
            return 0;
        }

        public final int j() {
            return 1;
        }

        public final int k() {
            return 2;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$w;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/g7;", "i", "()I", "Value", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$Remember\n*L\n1#1,1159:1\n176#1:1160\n176#1:1161\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$Remember\n*L\n180#1:1160\n190#1:1161\n*E\n"})
    public static final class w extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final w f29706d = new w();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29707e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private w() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            eVar.e((g7) gVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "value" : super.h(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u0012*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$x;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "parameter", "", "h", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/m6;", "i", "()I", "Scope", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$RememberPausingScope\n*L\n1#1,1159:1\n196#1:1160\n196#1:1161\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$RememberPausingScope\n*L\n200#1:1160\n210#1:1161\n*E\n"})
    public static final class x extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final x f29708d = new x();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29709e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private x() {
            int i10 = 1;
            super(0, i10, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            eVar.g((m6) gVar.a(0));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String h(int i10) {
            return i10 == 0 ? "scope" : super.h(i10);
        }

        public final int i() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$y;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class y extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final y f29710d = new y();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29711e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private y() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            androidx.compose.runtime.j0.H(qVar, eVar);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0014\u001a\u00020\u0013*\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/e$z;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "<init>", "()V", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "", "g", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/g;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "j", "()I", "RemoveIndex", "i", "Count", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$RemoveNode\n*L\n1#1,1159:1\n572#1:1160\n575#1:1161\n572#1,4:1162\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$RemoveNode\n*L\n579#1:1160\n580#1:1161\n590#1:1162,4\n*E\n"})
    public static final class z extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final z f29712d = new z();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f29713e = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        private z() {
            int i10 = 2;
            super(i10, 0, i10, null);
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        protected void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
            hVar.b(gVar.getInt(0), gVar.getInt(1));
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.e
        @qd.l
        public String g(int i10) {
            return i10 == 0 ? "removeIndex" : i10 == 1 ? "count" : super.g(i10);
        }

        public final int i() {
            return 1;
        }

        public final int j() {
            return 0;
        }
    }

    public /* synthetic */ e(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }

    protected abstract void a(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2);

    public final void b(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) throws Throwable {
        androidx.compose.runtime.composer.gapbuffer.e eVarC = c(gVar, qVar);
        try {
            a(gVar, hVar, qVar, eVar, hVar2);
        } catch (Throwable th) {
            throw androidx.compose.runtime.composer.gapbuffer.changelist.j.f(th, hVar2, qVar, eVarC);
        }
    }

    @qd.m
    protected androidx.compose.runtime.composer.gapbuffer.e c(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.g gVar, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar) {
        return null;
    }

    public final int d() {
        return this.f29635a;
    }

    @qd.l
    public final String e() {
        String strV = ((ClassReference) Reflection.d(getClass())).V();
        return strV == null ? "" : strV;
    }

    public final int f() {
        return this.f29636b;
    }

    @qd.l
    public String g(int i10) {
        return androidx.compose.animation.core.z.a("IntParameter(", i10, ')');
    }

    @qd.l
    public String h(int i10) {
        return androidx.compose.animation.core.z.a("ObjectParameter(", i10, ')');
    }

    @qd.l
    public String toString() {
        return e();
    }

    public /* synthetic */ e(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11);
    }

    private e(int i10, int i11) {
        this.f29635a = i10;
        this.f29636b = i11;
    }
}