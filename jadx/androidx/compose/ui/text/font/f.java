package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.d;
import androidx.compose.ui.text.font.o0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidFontLoader.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\n \r*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/font/f;", "Landroidx/compose/ui/text/font/d1;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/compose/ui/text/font/x;", "font", "Landroid/graphics/Typeface;", "d", "(Landroidx/compose/ui/text/font/x;)Landroid/graphics/Typeface;", "b", "(Landroidx/compose/ui/text/font/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin.jvm.PlatformType", "a", "Landroid/content/Context;", "", "Ljava/lang/Object;", "()Ljava/lang/Object;", "cacheKey", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidFontLoader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontLoader.android.kt\nandroidx/compose/ui/text/font/AndroidFontLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class f implements d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36391c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f36392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Object f36393b;

    /* JADX INFO: compiled from: AndroidFontLoader.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.text.font.AndroidFontLoader", f = "AndroidFontLoader.android.kt", i = {1}, l = {55, 57}, m = "awaitLoad", n = {"font"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f36395b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36397d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f36395b = obj;
            this.f36397d |= Integer.MIN_VALUE;
            return f.this.b(null, this);
        }
    }

    public f(@qd.l Context context) {
        this.f36392a = context.getApplicationContext();
    }

    @Override // androidx.compose.ui.text.font.d1
    @qd.m
    public Object a() {
        return this.f36393b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.text.font.d1
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@qd.l x xVar, @qd.l Continuation<? super Typeface> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f36397d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f36397d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objD = aVar.f36395b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f36397d;
        if (i11 == 0) {
            ResultKt.n(objD);
            if (xVar instanceof d) {
                d dVar = (d) xVar;
                d.a aVarA = dVar.a();
                Context context = this.f36392a;
                aVar.f36397d = 1;
                aVarA.b(context, dVar, aVar);
                throw null;
            }
            if (!(xVar instanceof m1)) {
                throw new IllegalArgumentException("Unknown font type: " + xVar);
            }
            Context context2 = this.f36392a;
            aVar.f36394a = xVar;
            aVar.f36397d = 2;
            objD = g.d((m1) xVar, context2, aVar);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 == 1) {
                ResultKt.n(objD);
                return objD;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xVar = (x) aVar.f36394a;
            ResultKt.n(objD);
        }
        return q1.f36511a.a((Typeface) objD, ((m1) xVar).j(), this.f36392a);
    }

    @Override // androidx.compose.ui.text.font.d1
    @qd.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Typeface c(@qd.l x xVar) {
        Object objA;
        Typeface typefaceC;
        if (xVar instanceof d) {
            d dVar = (d) xVar;
            return dVar.a().a(this.f36392a, dVar);
        }
        if (!(xVar instanceof m1)) {
            return null;
        }
        m1 m1Var = (m1) xVar;
        int iC = m1Var.c();
        o0.a aVar = o0.f36495b;
        aVar.getClass();
        if (iC == o0.f36496c) {
            typefaceC = g.c(m1Var, this.f36392a);
        } else {
            aVar.getClass();
            if (iC != o0.f36497d) {
                aVar.getClass();
                if (iC == o0.f36498e) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) o0.j(m1Var.c())));
            }
            try {
                Result.Companion companion = Result.f107742b;
                objA = g.c((m1) xVar, this.f36392a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.f107742b;
                objA = ResultKt.a(th);
            }
            typefaceC = (Typeface) (Result.i(objA) ? null : objA);
        }
        return q1.f36511a.a(typefaceC, m1Var.j(), this.f36392a);
    }
}