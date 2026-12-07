package androidx.lifecycle.compose;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.lifecycle.d0;
import androidx.lifecycle.j0;
import androidx.lifecycle.o0;
import androidx.media3.exoplayer.i5;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: LifecycleEffect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a<\u0010\u0010\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aF\u0010\u0013\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aP\u0010\u0016\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aJ\u0010\u001a\u001a\u00020\u00052\u0016\u0010\u0019\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0018\"\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a2\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a8\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\f2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a<\u0010#\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b#\u0010\u0011\u001aF\u0010$\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b$\u0010\u0014\u001aP\u0010%\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b%\u0010\u0017\u001aJ\u0010&\u001a\u00020\u00052\u0016\u0010\u0019\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0018\"\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b&\u0010\u001b\u001a2\u0010'\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b'\u0010\u001d\u001a8\u0010(\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020!2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0004\b(\u0010)\"\u0014\u0010-\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010,\"\u0014\u0010/\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010,¨\u00061²\u0006\u0012\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/lifecycle/d0$a;", "event", "Landroidx/lifecycle/o0;", "lifecycleOwner", "Lkotlin/Function0;", "", "onEvent", "t", "(Landroidx/lifecycle/d0$a;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V", "", "key1", "Lkotlin/Function1;", "Landroidx/lifecycle/compose/a0;", "Landroidx/lifecycle/compose/b0;", "Lkotlin/ExtensionFunctionType;", "effects", "N", "(Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "key2", "O", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "key3", "P", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "", "keys", "Q", "([Ljava/lang/Object;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "M", "(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "scope", "W", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "Landroidx/lifecycle/compose/z;", "Landroidx/lifecycle/compose/y;", "z", "A", "B", "C", "y", "I", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/compose/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "", "a", "Ljava/lang/String;", "LifecycleStartEffectNoParamError", "b", "LifecycleResumeEffectNoParamError", "currentOnEvent", "lifecycle-runtime-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,719:1\n75#2:720\n75#2:727\n75#2:734\n75#2:741\n75#2:748\n75#2:759\n75#2:766\n75#2:773\n75#2:780\n75#2:787\n75#2:798\n1282#3,6:721\n1282#3,6:728\n1282#3,6:735\n1282#3,6:742\n1282#3,6:753\n1282#3,6:760\n1282#3,6:767\n1282#3,6:774\n1282#3,6:781\n1282#3,6:792\n1282#3,6:799\n85#4,4:749\n85#4,4:788\n85#5:805\n66#6,5:806\n66#6,5:812\n66#6,5:817\n1#7:811\n*S KotlinDebug\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n54#1:720\n128#1:727\n186#1:734\n249#1:741\n307#1:748\n332#1:759\n446#1:766\n505#1:773\n569#1:780\n628#1:787\n655#1:798\n67#1:721,6\n132#1:728,6\n190#1:735,6\n253#1:742,6\n311#1:753,6\n342#1:760,6\n450#1:767,6\n509#1:774,6\n573#1:781,6\n632#1:792,6\n665#1:799,6\n311#1:749,4\n632#1:788,4\n66#1:805\n76#1:806,5\n357#1:812,5\n680#1:817,5\n*E\n"})
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f46706a = "LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f46707b = "LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n1#1,69:1\n76#2:70\n*E\n"})
    public static final class a implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0 f46708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0 f46709b;

        public a(o0 o0Var, j0 j0Var) {
            this.f46708a = o0Var;
            this.f46709b = j0Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f46708a.getLifecycle().g(this.f46709b);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n1#1,69:1\n681#2,3:70\n*E\n"})
    public static final class b implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0 f46710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0 f46711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f46712c;

        public b(o0 o0Var, j0 j0Var, Ref.ObjectRef objectRef) {
            this.f46710a = o0Var;
            this.f46711b = j0Var;
            this.f46712c = objectRef;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f46710a.getLifecycle().g(this.f46711b);
            y yVar = (y) this.f46712c.f108336a;
            if (yVar != null) {
                yVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n1#1,69:1\n358#2,3:70\n*E\n"})
    public static final class c implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0 f46713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0 f46714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f46715c;

        public c(o0 o0Var, j0 j0Var, Ref.ObjectRef objectRef) {
            this.f46713a = o0Var;
            this.f46714b = j0Var;
            this.f46715c = objectRef;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f46713a.getLifecycle().g(this.f46714b);
            b0 b0Var = (b0) this.f46715c.f108336a;
            if (b0Var != null) {
                b0Var.a();
            }
        }
    }

    /* JADX INFO: compiled from: LifecycleEffect.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46716a;

        static {
            int[] iArr = new int[d0.a.values().length];
            try {
                iArr[d0.a.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d0.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f46716a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A(@qd.m final Object obj, @qd.m final Object obj2, @qd.m o0 o0Var, @qd.l final Function1<? super z, ? extends y> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        boolean zM;
        Object objR0;
        h0 h0VarA0 = h0Var.a0(752680142);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(obj) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(obj2) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i12 |= ((i11 & 4) == 0 && h0VarA0.t0(o0Var)) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function1) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 4) != 0) {
                    o0Var = (o0) h0VarA0.f0(d0.c());
                    i12 &= -897;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(752680142, i12, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:506)");
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(obj2) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM || objR0 == h0.f30440a.a()) {
                    objR0 = new z(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                }
                I(o0Var, (z) objR0, function1, h0VarA0, ((i12 >> 6) & 14) | ((i12 >> 3) & 896));
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(obj2) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM) {
                    objR0 = new z(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                    I(o0Var, (z) objR0, function1, h0VarA0, ((i12 >> 6) & 14) | ((i12 >> 3) & 896));
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        final o0 o0Var2 = o0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return w.E(obj, obj2, o0Var2, function1, i10, i11, (h0) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ff  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void B(@qd.m final Object obj, @qd.m final Object obj2, @qd.m final Object obj3, @qd.m o0 o0Var, @qd.l final Function1<? super z, ? extends y> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        boolean zM;
        Object objR0;
        h0 h0VarA0 = h0Var.a0(-485941842);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(obj) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(obj2) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(obj3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= ((i11 & 8) == 0 && h0VarA0.t0(o0Var)) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.t0(function1) ? 16384 : 8192;
        }
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 8) != 0) {
                    o0Var = (o0) h0VarA0.f0(d0.c());
                    i12 &= -7169;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-485941842, i12, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:570)");
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(obj2) | h0VarA0.M(obj3) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM || objR0 == h0.f30440a.a()) {
                    objR0 = new z(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                }
                I(o0Var, (z) objR0, function1, h0VarA0, ((i12 >> 9) & 14) | ((i12 >> 6) & 896));
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(obj2) | h0VarA0.M(obj3) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM) {
                    objR0 = new z(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                    I(o0Var, (z) objR0, function1, h0VarA0, ((i12 >> 9) & 14) | ((i12 >> 6) & 896));
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        final o0 o0Var2 = o0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return w.F(obj, obj2, obj3, o0Var2, function1, i10, i11, (h0) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c9 A[LOOP:1: B:57:0x00c7->B:58:0x00c9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ff  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void C(@qd.l final Object[] objArr, @qd.m o0 o0Var, @qd.l final Function1<? super z, ? extends y> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        boolean zM;
        Object objR0;
        h0 h0VarA0 = h0Var.a0(-781756895);
        int i12 = (i10 & 48) == 0 ? (((i11 & 2) == 0 && h0VarA0.t0(o0Var)) ? 32 : 16) | i10 : i10;
        if ((i11 & 4) != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        h0VarA0.v0(350902322, Integer.valueOf(objArr.length));
        int i13 = i12 | (h0VarA0.T(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i13 |= h0VarA0.t0(obj) ? 4 : 0;
        }
        h0VarA0.E0();
        if ((i13 & 14) == 0) {
            i13 |= 2;
        }
        if (h0VarA0.r((i13 & org.objectweb.asm.w.H2) != 146, i13 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 2) != 0) {
                    o0Var = (o0) h0VarA0.f0(d0.c());
                    i13 &= -113;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-781756895, i13, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:629)");
                }
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.b(objArr);
                spreadBuilder.a(o0Var);
                zM = false;
                for (Object obj2 : spreadBuilder.d(new Object[spreadBuilder.c()])) {
                    zM |= h0VarA0.M(obj2);
                }
                objR0 = h0VarA0.r0();
                if (!zM || objR0 == h0.f30440a.a()) {
                    objR0 = new z(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                }
                I(o0Var, (z) objR0, function1, h0VarA0, (i13 & 896) | ((i13 >> 3) & 14));
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 2) != 0) {
                    i13 &= -113;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
                spreadBuilder2.b(objArr);
                spreadBuilder2.a(o0Var);
                zM = false;
                while (i < r2) {
                }
                objR0 = h0VarA0.r0();
                if (!zM) {
                    objR0 = new z(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                    I(o0Var, (z) objR0, function1, h0VarA0, (i13 & 896) | ((i13 >> 3) & 14));
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        final o0 o0Var2 = o0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return w.G(objArr, o0Var2, function1, i10, i11, (h0) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(Object obj, o0 o0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        z(obj, o0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(Object obj, Object obj2, o0 o0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        A(obj, obj2, o0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(Object obj, Object obj2, Object obj3, o0 o0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        B(obj, obj2, obj3, o0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(Object[] objArr, o0 o0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        C(objArr, o0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(o0 o0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        y(o0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    private static final void I(final o0 o0Var, final z zVar, final Function1<? super z, ? extends y> function1, h0 h0Var, final int i10) {
        int i11;
        h0 h0VarA0 = h0Var.a0(912823238);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(o0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(zVar) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(912823238, i11, -1, "androidx.lifecycle.compose.LifecycleResumeEffectImpl (LifecycleEffect.kt:663)");
            }
            boolean zT0 = h0VarA0.t0(zVar) | ((i11 & 896) == 256) | h0VarA0.t0(o0Var);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.lifecycle.compose.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return w.J(o0Var, zVar, function1, (s1) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            y1.c(o0Var, zVar, (Function1) objR0, h0VarA0, i11 & 126);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return w.L(o0Var, zVar, function1, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 J(o0 o0Var, final z zVar, final Function1 function1, s1 s1Var) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        j0 j0Var = new j0() { // from class: androidx.lifecycle.compose.p
            @Override // androidx.lifecycle.j0
            public final void k(o0 o0Var2, d0.a aVar) {
                w.K(zVar, objectRef, function1, o0Var2, aVar);
            }
        };
        o0Var.getLifecycle().c(j0Var);
        return new b(o0Var, j0Var, objectRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    public static final void K(z zVar, Ref.ObjectRef objectRef, Function1 function1, o0 o0Var, d0.a aVar) {
        int i10 = d.f46716a[aVar.ordinal()];
        if (i10 == 3) {
            objectRef.f108336a = function1.invoke(zVar);
        } else {
            if (i10 != 4) {
                return;
            }
            y yVar = (y) objectRef.f108336a;
            if (yVar != null) {
                yVar.a();
            }
            objectRef.f108336a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(o0 o0Var, z zVar, Function1 function1, int i10, h0 h0Var, int i11) {
        I(o0Var, zVar, function1, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.")
    @androidx.compose.runtime.q
    public static final void M(@qd.m final o0 o0Var, @qd.l final Function1<? super a0, ? extends b0> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        h0 h0VarA0 = h0Var.a0(-50807951);
        int i12 = i10 & 1;
        if (!h0VarA0.r(i12 != 0, i12)) {
            h0VarA0.E();
            o7 o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
                ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return w.T(o0Var, function1, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        h0VarA0.u0();
        if (i12 != 0 && !h0VarA0.H()) {
            h0VarA0.E();
            if ((i11 & 1) != 0) {
                i10 &= -15;
            }
        } else if ((i11 & 1) != 0) {
            i10 &= -15;
        }
        h0VarA0.i0();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-50807951, i10, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:333)");
        }
        throw new IllegalStateException("LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c5  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void N(@qd.m final Object obj, @qd.m o0 o0Var, @qd.l final Function1<? super a0, ? extends b0> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        boolean zM;
        Object objR0;
        h0 h0VarA0 = h0Var.a0(-1408314671);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(obj) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i11 & 2) == 0 && h0VarA0.t0(o0Var)) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 2) != 0) {
                    o0Var = (o0) h0VarA0.f0(d0.c());
                    i12 &= -113;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1408314671, i12, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:129)");
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM || objR0 == h0.f30440a.a()) {
                    objR0 = new a0(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                }
                W(o0Var, (a0) objR0, function1, h0VarA0, ((i12 >> 3) & 14) | (i12 & 896));
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM) {
                    objR0 = new a0(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                    W(o0Var, (a0) objR0, function1, h0VarA0, ((i12 >> 3) & 14) | (i12 & 896));
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        final o0 o0Var2 = o0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return w.U(obj, o0Var2, function1, i10, i11, (h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void O(@qd.m final Object obj, @qd.m final Object obj2, @qd.m o0 o0Var, @qd.l final Function1<? super a0, ? extends b0> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        boolean zM;
        Object objR0;
        h0 h0VarA0 = h0Var.a0(696924721);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(obj) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(obj2) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i12 |= ((i11 & 4) == 0 && h0VarA0.t0(o0Var)) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function1) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 4) != 0) {
                    o0Var = (o0) h0VarA0.f0(d0.c());
                    i12 &= -897;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(696924721, i12, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:187)");
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(obj2) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM || objR0 == h0.f30440a.a()) {
                    objR0 = new a0(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                }
                W(o0Var, (a0) objR0, function1, h0VarA0, ((i12 >> 6) & 14) | ((i12 >> 3) & 896));
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(obj2) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM) {
                    objR0 = new a0(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                    W(o0Var, (a0) objR0, function1, h0VarA0, ((i12 >> 6) & 14) | ((i12 >> 3) & 896));
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        final o0 o0Var2 = o0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return w.V(obj, obj2, o0Var2, function1, i10, i11, (h0) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ff  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void P(@qd.m final Object obj, @qd.m final Object obj2, @qd.m final Object obj3, @qd.m o0 o0Var, @qd.l final Function1<? super a0, ? extends b0> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        boolean zM;
        Object objR0;
        h0 h0VarA0 = h0Var.a0(574812561);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(obj) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(obj2) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(obj3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= ((i11 & 8) == 0 && h0VarA0.t0(o0Var)) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.t0(function1) ? 16384 : 8192;
        }
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 8) != 0) {
                    o0Var = (o0) h0VarA0.f0(d0.c());
                    i12 &= -7169;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(574812561, i12, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:250)");
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(obj2) | h0VarA0.M(obj3) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM || objR0 == h0.f30440a.a()) {
                    objR0 = new a0(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                }
                W(o0Var, (a0) objR0, function1, h0VarA0, ((i12 >> 9) & 14) | ((i12 >> 6) & 896));
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(obj2) | h0VarA0.M(obj3) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM) {
                    objR0 = new a0(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                    W(o0Var, (a0) objR0, function1, h0VarA0, ((i12 >> 9) & 14) | ((i12 >> 6) & 896));
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        final o0 o0Var2 = o0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return w.R(obj, obj2, obj3, o0Var2, function1, i10, i11, (h0) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c9 A[LOOP:1: B:57:0x00c7->B:58:0x00c9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ff  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Q(@qd.l final Object[] objArr, @qd.m o0 o0Var, @qd.l final Function1<? super a0, ? extends b0> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        boolean zM;
        Object objR0;
        h0 h0VarA0 = h0Var.a0(-1510305724);
        int i12 = (i10 & 48) == 0 ? (((i11 & 2) == 0 && h0VarA0.t0(o0Var)) ? 32 : 16) | i10 : i10;
        if ((i11 & 4) != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        h0VarA0.v0(295146869, Integer.valueOf(objArr.length));
        int i13 = i12 | (h0VarA0.T(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i13 |= h0VarA0.t0(obj) ? 4 : 0;
        }
        h0VarA0.E0();
        if ((i13 & 14) == 0) {
            i13 |= 2;
        }
        if (h0VarA0.r((i13 & org.objectweb.asm.w.H2) != 146, i13 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 2) != 0) {
                    o0Var = (o0) h0VarA0.f0(d0.c());
                    i13 &= -113;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1510305724, i13, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:308)");
                }
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.b(objArr);
                spreadBuilder.a(o0Var);
                zM = false;
                for (Object obj2 : spreadBuilder.d(new Object[spreadBuilder.c()])) {
                    zM |= h0VarA0.M(obj2);
                }
                objR0 = h0VarA0.r0();
                if (!zM || objR0 == h0.f30440a.a()) {
                    objR0 = new a0(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                }
                W(o0Var, (a0) objR0, function1, h0VarA0, (i13 & 896) | ((i13 >> 3) & 14));
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 2) != 0) {
                    i13 &= -113;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
                spreadBuilder2.b(objArr);
                spreadBuilder2.a(o0Var);
                zM = false;
                while (i < r2) {
                }
                objR0 = h0VarA0.r0();
                if (!zM) {
                    objR0 = new a0(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                    W(o0Var, (a0) objR0, function1, h0VarA0, (i13 & 896) | ((i13 >> 3) & 14));
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        final o0 o0Var2 = o0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return w.S(objArr, o0Var2, function1, i10, i11, (h0) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(Object obj, Object obj2, Object obj3, o0 o0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        P(obj, obj2, obj3, o0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(Object[] objArr, o0 o0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        Q(objArr, o0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(o0 o0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        M(o0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(Object obj, o0 o0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        N(obj, o0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(Object obj, Object obj2, o0 o0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        O(obj, obj2, o0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    private static final void W(final o0 o0Var, final a0 a0Var, final Function1<? super a0, ? extends b0> function1, h0 h0Var, final int i10) {
        int i11;
        h0 h0VarA0 = h0Var.a0(228371534);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(o0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(a0Var) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(228371534, i11, -1, "androidx.lifecycle.compose.LifecycleStartEffectImpl (LifecycleEffect.kt:340)");
            }
            boolean zT0 = h0VarA0.t0(a0Var) | ((i11 & 896) == 256) | h0VarA0.t0(o0Var);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.lifecycle.compose.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return w.X(o0Var, a0Var, function1, (s1) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            y1.c(o0Var, a0Var, (Function1) objR0, h0VarA0, i11 & 126);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return w.Z(o0Var, a0Var, function1, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 X(o0 o0Var, final a0 a0Var, final Function1 function1, s1 s1Var) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        j0 j0Var = new j0() { // from class: androidx.lifecycle.compose.i
            @Override // androidx.lifecycle.j0
            public final void k(o0 o0Var2, d0.a aVar) {
                w.Y(a0Var, objectRef, function1, o0Var2, aVar);
            }
        };
        o0Var.getLifecycle().c(j0Var);
        return new c(o0Var, j0Var, objectRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    public static final void Y(a0 a0Var, Ref.ObjectRef objectRef, Function1 function1, o0 o0Var, d0.a aVar) {
        int i10 = d.f46716a[aVar.ordinal()];
        if (i10 == 1) {
            objectRef.f108336a = function1.invoke(a0Var);
        } else {
            if (i10 != 2) {
                return;
            }
            b0 b0Var = (b0) objectRef.f108336a;
            if (b0Var != null) {
                b0Var.a();
            }
            objectRef.f108336a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(o0 o0Var, a0 a0Var, Function1 function1, int i10, h0 h0Var, int i11) {
        W(o0Var, a0Var, function1, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dd  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(@qd.l final d0.a aVar, @qd.m final o0 o0Var, @qd.l final Function0<Unit> function0, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        h0 h0VarA0 = h0Var.a0(-709389590);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.T(aVar.ordinal()) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i11 & 2) == 0 && h0VarA0.t0(o0Var)) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function0) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 2) != 0) {
                    o0Var = (o0) h0VarA0.f0(d0.c());
                    i12 &= -113;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-709389590, i12, -1, "androidx.lifecycle.compose.LifecycleEventEffect (LifecycleEffect.kt:55)");
                }
                if (aVar != d0.a.ON_DESTROY) {
                    throw new IllegalArgumentException("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
                }
                final d9 d9VarW = t8.w(function0, h0VarA0, (i12 >> 6) & 14);
                boolean zM = h0VarA0.M(d9VarW) | ((i12 & 14) == 4) | h0VarA0.t0(o0Var);
                Object objR0 = h0VarA0.r0();
                if (zM || objR0 == h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.lifecycle.compose.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return w.v(o0Var, aVar, d9VarW, (s1) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                y1.d(o0Var, (Function1) objR0, h0VarA0, (i12 >> 3) & 14);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                if (aVar != d0.a.ON_DESTROY) {
                }
            }
        } else {
            h0VarA0.E();
        }
        final o0 o0Var2 = o0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return w.x(aVar, o0Var2, function0, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Function0<Unit> u(d9<? extends Function0<Unit>> d9Var) {
        return d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 v(o0 o0Var, final d0.a aVar, final d9 d9Var, s1 s1Var) {
        j0 j0Var = new j0() { // from class: androidx.lifecycle.compose.k
            @Override // androidx.lifecycle.j0
            public final void k(o0 o0Var2, d0.a aVar2) {
                w.w(aVar, d9Var, o0Var2, aVar2);
            }
        };
        o0Var.getLifecycle().c(j0Var);
        return new a(o0Var, j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(d0.a aVar, d9 d9Var, o0 o0Var, d0.a aVar2) {
        if (aVar2 == aVar) {
            ((Function0) d9Var.getValue()).invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(d0.a aVar, o0 o0Var, Function0 function0, int i10, int i11, h0 h0Var, int i12) {
        t(aVar, o0Var, function0, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.")
    @androidx.compose.runtime.q
    public static final void y(@qd.m final o0 o0Var, @qd.l final Function1<? super z, ? extends y> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        h0 h0VarA0 = h0Var.a0(-747476210);
        int i12 = i10 & 1;
        if (!h0VarA0.r(i12 != 0, i12)) {
            h0VarA0.E();
            o7 o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
                ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.r
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return w.H(o0Var, function1, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        h0VarA0.u0();
        if (i12 != 0 && !h0VarA0.H()) {
            h0VarA0.E();
            if ((i11 & 1) != 0) {
                i10 &= -15;
            }
        } else if ((i11 & 1) != 0) {
            i10 &= -15;
        }
        h0VarA0.i0();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-747476210, i10, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:656)");
        }
        throw new IllegalStateException("LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c5  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void z(@qd.m final Object obj, @qd.m o0 o0Var, @qd.l final Function1<? super z, ? extends y> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        boolean zM;
        Object objR0;
        h0 h0VarA0 = h0Var.a0(1220373486);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(obj) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i11 & 2) == 0 && h0VarA0.t0(o0Var)) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 2) != 0) {
                    o0Var = (o0) h0VarA0.f0(d0.c());
                    i12 &= -113;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1220373486, i12, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:447)");
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM || objR0 == h0.f30440a.a()) {
                    objR0 = new z(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                }
                I(o0Var, (z) objR0, function1, h0VarA0, ((i12 >> 3) & 14) | (i12 & 896));
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                zM = h0VarA0.M(obj) | h0VarA0.M(o0Var);
                objR0 = h0VarA0.r0();
                if (!zM) {
                    objR0 = new z(o0Var.getLifecycle());
                    h0VarA0.h0(objR0);
                    I(o0Var, (z) objR0, function1, h0VarA0, ((i12 >> 3) & 14) | (i12 & 896));
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        final o0 o0Var2 = o0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.lifecycle.compose.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return w.D(obj, o0Var2, function1, i10, i11, (h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }
}