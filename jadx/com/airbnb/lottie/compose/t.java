package com.airbnb.lottie.compose;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.compose.material3.ob;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.compose.l;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.e1;
import com.airbnb.lottie.x0;
import com.airbnb.lottie.y0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: rememberLottieComposition.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0090\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022H\b\u0002\u0010\u0011\u001aB\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aI\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a-\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a)\u0010'\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020\"2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*\u001a5\u0010+\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a1\u0010/\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010.\u001a\u00020-2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u00100\u001a!\u00104\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u0002H\u0002¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b6\u00107\u001a\u0013\u00108\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b8\u00107\"\u0014\u0010;\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010:\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006<"}, d2 = {"Lcom/airbnb/lottie/compose/l;", "spec", "", "imageAssetsFolder", "fontAssetsFolder", "fontFileExtension", "cacheKey", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "failCount", "", "previousException", "Lkotlin/coroutines/Continuation;", "", "", "onRetry", "Lcom/airbnb/lottie/compose/i;", "v", "(Lcom/airbnb/lottie/compose/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)Lcom/airbnb/lottie/compose/i;", "Landroid/content/Context;", "context", "Lcom/airbnb/lottie/k;", "q", "(Landroid/content/Context;Lcom/airbnb/lottie/compose/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isWarmingCache", "Lcom/airbnb/lottie/e1;", "r", "(Landroid/content/Context;Lcom/airbnb/lottie/compose/l;Ljava/lang/String;Z)Lcom/airbnb/lottie/e1;", "T", "l", "(Lcom/airbnb/lottie/e1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composition", "", "p", "(Landroid/content/Context;Lcom/airbnb/lottie/k;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/airbnb/lottie/x0;", "asset", "t", "(Landroid/content/Context;Lcom/airbnb/lottie/x0;Ljava/lang/String;)V", "s", "(Lcom/airbnb/lottie/x0;)V", "o", "(Landroid/content/Context;Lcom/airbnb/lottie/k;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/airbnb/lottie/model/c;", "font", "u", "(Landroid/content/Context;Lcom/airbnb/lottie/model/c;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/Typeface;", "typeface", "style", "x", "(Landroid/graphics/Typeface;Ljava/lang/String;)Landroid/graphics/Typeface;", "n", "(Ljava/lang/String;)Ljava/lang/String;", "m", "a", "Ljava/lang/String;", "DefaultCacheKey", "lottie-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nrememberLottieComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 rememberLottieComposition.kt\ncom/airbnb/lottie/compose/RememberLottieCompositionKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,313:1\n76#2:314\n36#3:315\n50#3:322\n49#3:323\n1114#4,6:316\n1114#4,6:324\n314#5,11:330\n76#6:341\n*S KotlinDebug\n*F\n+ 1 rememberLottieComposition.kt\ncom/airbnb/lottie/compose/RememberLottieCompositionKt\n*L\n83#1:314\n84#1:315\n87#1:322\n87#1:323\n84#1:316,6\n87#1:324,6\n190#1:330,11\n84#1:341\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f70208a = "__LottieInternalDefaultCacheKey__";

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "c", "kotlin.jvm.PlatformType", "onResult", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class a<T> implements y0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<T> f70209a;

        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.n<? super T> nVar) {
            this.f70209a = nVar;
        }

        @Override // com.airbnb.lottie.y0
        public final void onResult(T t10) {
            if (this.f70209a.o()) {
                return;
            }
            kotlinx.coroutines.n<T> nVar = this.f70209a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(t10);
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "kotlin.jvm.PlatformType", "e", "", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    static final class b<T> implements y0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<T> f70210a;

        /* JADX WARN: Multi-variable type inference failed */
        b(kotlinx.coroutines.n<? super T> nVar) {
            this.f70210a = nVar;
        }

        @Override // com.airbnb.lottie.y0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onResult(Throwable e10) {
            if (this.f70210a.o()) {
                return;
            }
            kotlinx.coroutines.n<T> nVar = this.f70210a;
            Result.Companion companion = Result.f107742b;
            Intrinsics.o(e10, "e");
            nVar.resumeWith(ResultKt.a(e10));
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadFontsFromAssets$2", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f70211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.k f70212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f70213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f70214d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f70215e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.airbnb.lottie.k kVar, Context context, String str, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f70212b = kVar;
            this.f70213c = context;
            this.f70214d = str;
            this.f70215e = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            return new c(this.f70212b, this.f70213c, this.f70214d, this.f70215e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f70211a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            for (com.airbnb.lottie.model.c font : this.f70212b.g().values()) {
                Context context = this.f70213c;
                Intrinsics.o(font, "font");
                t.u(context, font, this.f70214d, this.f70215e);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l r0 r0Var, @qd.m Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadImagesFromAssets$2", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f70216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.k f70217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f70218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f70219d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.airbnb.lottie.k kVar, Context context, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f70217b = kVar;
            this.f70218c = context;
            this.f70219d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            return new d(this.f70217b, this.f70218c, this.f70219d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f70216a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            for (x0 asset : this.f70217b.j().values()) {
                Intrinsics.o(asset, "asset");
                t.s(asset);
                t.t(this.f70218c, asset, this.f70219d);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l r0 r0Var, @qd.m Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt", f = "rememberLottieComposition.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2}, l = {126, 127, 128}, m = "lottieComposition", n = {"context", "imageAssetsFolder", "fontAssetsFolder", "fontFileExtension", "context", "fontAssetsFolder", "fontFileExtension", "composition", "composition"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f70220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f70221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f70222c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f70223d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f70224e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f70225f;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f70224e = obj;
            this.f70225f |= Integer.MIN_VALUE;
            return t.q(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$1", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function3<Integer, Throwable, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f70226a;

        f(Continuation<? super f> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f70226a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Boolean.FALSE;
        }

        @qd.m
        public final Object j(int i10, @qd.l Throwable th, @qd.m Continuation<? super Boolean> continuation) {
            new f(3, continuation).invokeSuspend(Unit.f107790a);
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(Integer num, Throwable th, Continuation<? super Boolean> continuation) {
            j(num.intValue(), th, continuation);
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$3", f = "rememberLottieComposition.kt", i = {0, 0, 1, 1}, l = {w.D1, w.F1}, m = "invokeSuspend", n = {"exception", "failedCount", "exception", "failedCount"}, s = {"L$0", "I$0", "L$0", "I$0"})
    static final class g extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f70227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f70228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f70229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<Integer, Throwable, Continuation<? super Boolean>, Object> f70230d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f70231e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l f70232f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f70233g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f70234h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f70235i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f70236j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e5<j> f70237k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, Context context, l lVar, String str, String str2, String str3, String str4, e5<j> e5Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f70230d = function3;
            this.f70231e = context;
            this.f70232f = lVar;
            this.f70233g = str;
            this.f70234h = str2;
            this.f70235i = str3;
            this.f70236j = str4;
            this.f70237k = e5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            return new g(this.f70230d, this.f70231e, this.f70232f, this.f70233g, this.f70234h, this.f70235i, this.f70236j, this.f70237k, continuation);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(15:6|(3:49|7|8)|47|30|51|31|32|33|15|(2:(3:18|(1:20)|21)(5:23|53|25|26|27)|29)|24|41|(1:44)|45|46) */
        /* JADX WARN: Can't wrap try/catch for region: R(17:6|49|7|8|47|30|51|31|32|33|15|(2:(3:18|(1:20)|21)(5:23|53|25|26|27)|29)|24|41|(1:44)|45|46) */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
        
            if (((java.lang.Boolean) r14).booleanValue() == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0091, code lost:
        
            if (r14 == r1) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[ADDED_TO_REGION] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0091 -> B:47:0x0094). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00ae -> B:35:0x00a6). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@qd.l Object obj) {
            int i10;
            Throwable th;
            int i11;
            g gVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i12 = this.f70229c;
            if (i12 == 0) {
                ResultKt.n(obj);
                i10 = 0;
                th = null;
                if (!((j) this.f70237k.getValue()).isSuccess()) {
                }
                if (!((j) this.f70237k.getValue()).b()) {
                    ((j) this.f70237k.getValue()).w(th);
                }
                return Unit.f107790a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i13 = this.f70228b;
                Throwable th2 = (Throwable) this.f70227a;
                try {
                    ResultKt.n(obj);
                    gVar = this;
                } catch (Throwable th3) {
                    th = th3;
                    i11 = i13;
                    i10 = i11 + 1;
                    if (!((j) this.f70237k.getValue()).isSuccess()) {
                    }
                    if (!((j) this.f70237k.getValue()).b()) {
                    }
                    return Unit.f107790a;
                }
                ((j) gVar.f70237k.getValue()).c((com.airbnb.lottie.k) obj);
                int i14 = i13;
                th = th2;
                i10 = i14;
                if (!((j) this.f70237k.getValue()).isSuccess()) {
                    if (i10 != 0) {
                        Function3<Integer, Throwable, Continuation<? super Boolean>, Object> function3 = this.f70230d;
                        Integer num = new Integer(i10);
                        Intrinsics.m(th);
                        this.f70227a = th;
                        this.f70228b = i10;
                        this.f70229c = 1;
                        obj = function3.r(num, th, this);
                        if (obj == coroutineSingletons) {
                        }
                    } else {
                        Throwable th4 = th;
                        i13 = i10;
                        th2 = th4;
                        try {
                        } catch (Throwable th5) {
                            Throwable th6 = th5;
                            int i15 = i13;
                            th = th6;
                            i11 = i15;
                            i10 = i11 + 1;
                            if (!((j) this.f70237k.getValue()).isSuccess()) {
                            }
                            if (!((j) this.f70237k.getValue()).b()) {
                            }
                            return Unit.f107790a;
                        }
                        Context context = this.f70231e;
                        l lVar = this.f70232f;
                        String strN = t.n(this.f70233g);
                        String strN2 = t.n(this.f70234h);
                        String strM = t.m(this.f70235i);
                        String str = this.f70236j;
                        this.f70227a = th2;
                        this.f70228b = i13;
                        this.f70229c = 2;
                        gVar = this;
                        obj = t.q(context, lVar, strN, strN2, strM, str, gVar);
                    }
                    return coroutineSingletons;
                }
                if (!((j) this.f70237k.getValue()).b() && th != null) {
                    ((j) this.f70237k.getValue()).w(th);
                }
                return Unit.f107790a;
            }
            i10 = this.f70228b;
            th = (Throwable) this.f70227a;
            ResultKt.n(obj);
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l r0 r0Var, @qd.m Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public static final j k(e5 e5Var) {
        return (j) e5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object l(e1<T> e1Var, Continuation<? super T> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        e1Var.d(new a(pVar)).c(new b(pVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String m(String str) {
        return (StringsKt.O3(str) || StringsKt.J2(str, ".", false, 2, null)) ? str : ".".concat(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String n(String str) {
        if (str == null || StringsKt.O3(str)) {
            return null;
        }
        if (StringsKt.s3(str, '/', false, 2, null)) {
            return str;
        }
        return str + '/';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object o(Context context, com.airbnb.lottie.k kVar, String str, String str2, Continuation<? super Unit> continuation) {
        if (kVar.g().isEmpty()) {
            return Unit.f107790a;
        }
        Object objH = kotlinx.coroutines.i.h(j1.c(), new c(kVar, context, str, str2, null), continuation);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object p(Context context, com.airbnb.lottie.k kVar, String str, Continuation<? super Unit> continuation) {
        if (!kVar.u()) {
            return Unit.f107790a;
        }
        Object objH = kotlinx.coroutines.i.h(j1.c(), new d(kVar, context, str, null), continuation);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object q(Context context, l lVar, String str, String str2, String str3, String str4, Continuation<? super com.airbnb.lottie.k> continuation) throws FileNotFoundException {
        e eVar;
        String str5;
        Context context2;
        com.airbnb.lottie.k kVar;
        String str6;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f70225f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f70225f = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object objL = eVar.f70224e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f70225f;
        if (i11 == 0) {
            ResultKt.n(objL);
            e1<com.airbnb.lottie.k> e1VarR = r(context, lVar, str4, false);
            if (e1VarR == null) {
                throw new IllegalArgumentException(("Unable to create parsing task for " + lVar + org.apache.commons.io.j.f116242a).toString());
            }
            eVar.f70220a = context;
            eVar.f70221b = str;
            eVar.f70222c = str2;
            eVar.f70223d = str3;
            eVar.f70225f = 1;
            objL = l(e1VarR, eVar);
            if (objL != coroutineSingletons) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.airbnb.lottie.k kVar2 = (com.airbnb.lottie.k) eVar.f70220a;
                ResultKt.n(objL);
                return kVar2;
            }
            kVar = (com.airbnb.lottie.k) eVar.f70223d;
            str6 = (String) eVar.f70222c;
            str5 = (String) eVar.f70221b;
            context2 = (Context) eVar.f70220a;
            ResultKt.n(objL);
            eVar.f70220a = kVar;
            eVar.f70221b = null;
            eVar.f70222c = null;
            eVar.f70223d = null;
            eVar.f70225f = 3;
            return o(context2, kVar, str5, str6, eVar) != coroutineSingletons ? coroutineSingletons : kVar;
        }
        str3 = (String) eVar.f70223d;
        str2 = (String) eVar.f70222c;
        str = (String) eVar.f70221b;
        context = (Context) eVar.f70220a;
        ResultKt.n(objL);
        com.airbnb.lottie.k kVar3 = (com.airbnb.lottie.k) objL;
        eVar.f70220a = context;
        eVar.f70221b = str2;
        eVar.f70222c = str3;
        eVar.f70223d = kVar3;
        eVar.f70225f = 2;
        if (p(context, kVar3, str, eVar) != coroutineSingletons) {
            str5 = str2;
            context2 = context;
            kVar = kVar3;
            str6 = str3;
            eVar.f70220a = kVar;
            eVar.f70221b = null;
            eVar.f70222c = null;
            eVar.f70223d = null;
            eVar.f70225f = 3;
            if (o(context2, kVar, str5, str6, eVar) != coroutineSingletons) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1<com.airbnb.lottie.k> r(Context context, l lVar, String str, boolean z10) throws FileNotFoundException {
        if (lVar instanceof l.e) {
            return Intrinsics.g(str, "__LottieInternalDefaultCacheKey__") ? d0.K(context, ((l.e) lVar).h()) : d0.L(context, ((l.e) lVar).h(), str);
        }
        if (lVar instanceof l.f) {
            return Intrinsics.g(str, "__LottieInternalDefaultCacheKey__") ? d0.O(context, ((l.f) lVar).h()) : d0.P(context, ((l.f) lVar).h(), str);
        }
        if (lVar instanceof l.c) {
            if (z10) {
                return null;
            }
            l.c cVar = (l.c) lVar;
            FileInputStream fileInputStream = new FileInputStream(cVar.h());
            if (!StringsKt.b2(cVar.h(), "zip", false, 2, null)) {
                if (Intrinsics.g(str, "__LottieInternalDefaultCacheKey__")) {
                    str = cVar.h();
                }
                return d0.A(fileInputStream, str);
            }
            ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
            if (Intrinsics.g(str, "__LottieInternalDefaultCacheKey__")) {
                str = cVar.h();
            }
            return d0.U(zipInputStream, str);
        }
        if (lVar instanceof l.a) {
            return Intrinsics.g(str, "__LottieInternalDefaultCacheKey__") ? d0.v(context, ((l.a) lVar).h()) : d0.w(context, ((l.a) lVar).h(), str);
        }
        if (lVar instanceof l.d) {
            if (Intrinsics.g(str, "__LottieInternalDefaultCacheKey__")) {
                str = String.valueOf(((l.d) lVar).h().hashCode());
            }
            return d0.H(((l.d) lVar).h(), str);
        }
        if (!(lVar instanceof l.b)) {
            throw new NoWhenBranchMatchedException();
        }
        l.b bVar = (l.b) lVar;
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(bVar.h());
        if (Intrinsics.g(str, "__LottieInternalDefaultCacheKey__")) {
            str = bVar.h().toString();
        }
        return d0.A(inputStreamOpenInputStream, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(x0 x0Var) {
        if (x0Var.a() != null) {
            return;
        }
        String filename = x0Var.c();
        Intrinsics.o(filename, "filename");
        if (!StringsKt.J2(filename, "data:", false, 2, null) || StringsKt.J3(filename, "base64,", 0, false, 6, null) <= 0) {
            return;
        }
        try {
            String strSubstring = filename.substring(StringsKt.I3(filename, StringUtil.COMMA, 0, false, 6, null) + 1);
            Intrinsics.o(strSubstring, "this as java.lang.String).substring(startIndex)");
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = true;
            options.inDensity = 160;
            x0Var.h(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
        } catch (IllegalArgumentException e10) {
            com.airbnb.lottie.utils.d.f("data URL did not have correct base64 format.", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(Context context, x0 x0Var, String str) {
        if (x0Var.a() != null || str == null) {
            return;
        }
        String strC = x0Var.c();
        try {
            InputStream inputStreamOpen = context.getAssets().open(str + strC);
            Intrinsics.o(inputStreamOpen, "try {\n        context.as…, e)\n        return\n    }");
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                x0Var.h(com.airbnb.lottie.utils.j.m(BitmapFactory.decodeStream(inputStreamOpen, null, options), x0Var.f(), x0Var.d()));
            } catch (IllegalArgumentException e10) {
                com.airbnb.lottie.utils.d.f("Unable to decode image.", e10);
            }
        } catch (IOException e11) {
            com.airbnb.lottie.utils.d.f("Unable to open asset.", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(Context context, com.airbnb.lottie.model.c cVar, String str, String str2) {
        StringBuilder sbA = ob.a(str);
        sbA.append(cVar.b());
        sbA.append(str2);
        String string = sbA.toString();
        try {
            Typeface typefaceWithDefaultStyle = Typeface.createFromAsset(context.getAssets(), string);
            try {
                Intrinsics.o(typefaceWithDefaultStyle, "typefaceWithDefaultStyle");
                String strD = cVar.d();
                Intrinsics.o(strD, "font.style");
                cVar.f(x(typefaceWithDefaultStyle, strD));
            } catch (Exception e10) {
                com.airbnb.lottie.utils.d.c("Failed to create " + cVar.b() + " typeface with style=" + cVar.d() + '!', e10);
            }
        } catch (Exception e11) {
            com.airbnb.lottie.utils.d.c("Failed to find typeface in assets with path " + string + org.apache.commons.io.j.f116242a, e11);
        }
    }

    @JvmOverloads
    @qd.l
    @androidx.compose.runtime.q
    public static final i v(@qd.l l spec, @qd.m String str, @qd.m String str2, @qd.m String str3, @qd.m String str4, @qd.m Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, @qd.m h0 h0Var, int i10, int i11) {
        Intrinsics.p(spec, "spec");
        h0Var.q0(-1248473602);
        String str5 = (i11 & 2) != 0 ? null : str;
        String str6 = (i11 & 4) != 0 ? "fonts/" : str2;
        String str7 = (i11 & 8) != 0 ? ".ttf" : str3;
        String str8 = (i11 & 16) != 0 ? "__LottieInternalDefaultCacheKey__" : str4;
        Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> fVar = (i11 & 32) != 0 ? new f(3, null) : function3;
        if (j0.G()) {
            j0.Q(-1248473602, i10, -1, "com.airbnb.lottie.compose.rememberLottieComposition (rememberLottieComposition.kt:74)");
        }
        Context context = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        int i12 = i10 & 14;
        h0Var.q0(1157296644);
        boolean zM = h0Var.M(spec);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = t8.l(new j(), null, 2, null);
            h0Var.h0(objR0);
        }
        h0Var.F0();
        e5 e5Var = (e5) objR0;
        int i13 = (i10 >> 9) & w.Y1;
        h0Var.q0(511388516);
        boolean zM2 = h0Var.M(spec) | h0Var.M(str8);
        Object objR02 = h0Var.r0();
        if (zM2 || objR02 == h0.f30440a.a()) {
            h0Var.h0(r(context, spec, str8, true));
        }
        h0Var.F0();
        y1.h(spec, str8, new g(fVar, context, spec, str5, str6, str7, str8, e5Var, null), h0Var, i12 | 512 | i13);
        j jVar = (j) e5Var.getValue();
        if (j0.G()) {
            j0.P();
        }
        h0Var.F0();
        return jVar;
    }

    private static final j w(e5<j> e5Var) {
        return (j) e5Var.getValue();
    }

    private static final Typeface x(Typeface typeface, String str) {
        int i10 = 0;
        boolean zN3 = StringsKt.n3(str, "Italic", false, 2, null);
        boolean zN32 = StringsKt.n3(str, "Bold", false, 2, null);
        if (zN3 && zN32) {
            i10 = 3;
        } else if (zN3) {
            i10 = 2;
        } else if (zN32) {
            i10 = 1;
        }
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }
}