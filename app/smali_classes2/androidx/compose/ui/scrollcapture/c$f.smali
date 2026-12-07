.class final Landroidx/compose/ui/scrollcapture/c$f;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "ComposeScrollCaptureCallback.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/scrollcapture/c;-><init>(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/unit/t;Lkotlinx/coroutines/r0;Landroidx/compose/ui/scrollcapture/c$a;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/lang/Float;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Float;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nComposeScrollCaptureCallback.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$scrollTracker$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,307:1\n91#2,5:308\n30#3:313\n53#4,3:314\n70#4:318\n69#5:317\n23#6:319\n*S KotlinDebug\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$scrollTracker$1\n*L\n76#1:308,5\n89#1:313\n89#1:314,3\n90#1:318\n90#1:317\n90#1:319\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0010\u0007\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "delta"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1"
    f = "ComposeScrollCaptureCallback.android.kt"
    i = {
        0x0
    }
    l = {
        0x59
    }
    m = "invokeSuspend"
    n = {
        "reverseScrolling"
    }
    s = {
        "Z$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nComposeScrollCaptureCallback.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$scrollTracker$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,307:1\n91#2,5:308\n30#3:313\n53#4,3:314\n70#4:318\n69#5:317\n23#6:319\n*S KotlinDebug\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$scrollTracker$1\n*L\n76#1:308,5\n89#1:313\n89#1:314,3\n90#1:318\n90#1:317\n90#1:319\n*E\n"
    }
.end annotation


# instance fields
.field a:Z

.field b:I

.field synthetic c:F

.field final synthetic d:Landroidx/compose/ui/scrollcapture/c;


# direct methods
.method constructor <init>(Landroidx/compose/ui/scrollcapture/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/scrollcapture/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/scrollcapture/c$f;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/scrollcapture/c$f;->d:Landroidx/compose/ui/scrollcapture/c;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/scrollcapture/c$f;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/scrollcapture/c$f;->d:Landroidx/compose/ui/scrollcapture/c;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/ui/scrollcapture/c$f;-><init>(Landroidx/compose/ui/scrollcapture/c;Lkotlin/coroutines/Continuation;)V

    .line 8
    check-cast p1, Ljava/lang/Number;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 13
    move-result p1

    .line 14
    iput p1, v0, Landroidx/compose/ui/scrollcapture/c$f;->c:F

    .line 16
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 6
    move-result p1

    .line 7
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/scrollcapture/c$f;->j(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/ui/scrollcapture/c$f;->b:I

    .line 5
    const/4 v2, 0x1

    .line 6
    const-wide v3, 0xffffffffL

    .line 11
    if-eqz v1, :cond_1

    .line 13
    if-ne v1, v2, :cond_0

    .line 15
    iget-boolean v0, p0, Landroidx/compose/ui/scrollcapture/c$f;->a:Z

    .line 17
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1

    .line 29
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 32
    iget p1, p0, Landroidx/compose/ui/scrollcapture/c$f;->c:F

    .line 34
    iget-object v1, p0, Landroidx/compose/ui/scrollcapture/c$f;->d:Landroidx/compose/ui/scrollcapture/c;

    .line 36
    invoke-static {v1}, Landroidx/compose/ui/scrollcapture/c;->b(Landroidx/compose/ui/scrollcapture/c;)Landroidx/compose/ui/semantics/z;

    .line 39
    move-result-object v1

    .line 40
    invoke-static {v1}, Landroidx/compose/ui/scrollcapture/m;->c(Landroidx/compose/ui/semantics/z;)Lkotlin/jvm/functions/Function2;

    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_5

    .line 46
    iget-object v5, p0, Landroidx/compose/ui/scrollcapture/c$f;->d:Landroidx/compose/ui/scrollcapture/c;

    .line 48
    invoke-static {v5}, Landroidx/compose/ui/scrollcapture/c;->b(Landroidx/compose/ui/scrollcapture/c;)Landroidx/compose/ui/semantics/z;

    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 55
    move-result-object v5

    .line 56
    sget-object v6, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 58
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->U()Landroidx/compose/ui/semantics/j0;

    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v5, v6}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 65
    move-result-object v5

    .line 66
    check-cast v5, Landroidx/compose/ui/semantics/p;

    .line 68
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_2

    .line 74
    neg-float p1, p1

    .line 75
    :cond_2
    const/4 v6, 0x0

    .line 76
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 79
    move-result v6

    .line 80
    int-to-long v6, v6

    .line 81
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 84
    move-result p1

    .line 85
    int-to-long v8, p1

    .line 86
    const/16 p1, 0x20

    .line 88
    shl-long/2addr v6, p1

    .line 89
    and-long/2addr v8, v3

    .line 90
    or-long/2addr v6, v8

    .line 91
    invoke-static {v6, v7}, Lo0/g;->d(J)Lo0/g;

    .line 94
    move-result-object p1

    .line 95
    iput-boolean v5, p0, Landroidx/compose/ui/scrollcapture/c$f;->a:Z

    .line 97
    iput v2, p0, Landroidx/compose/ui/scrollcapture/c$f;->b:I

    .line 99
    invoke-interface {v1, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    move-result-object p1

    .line 103
    if-ne p1, v0, :cond_3

    .line 105
    return-object v0

    .line 106
    :cond_3
    move v0, v5

    .line 107
    :goto_0
    check-cast p1, Lo0/g;

    .line 109
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 112
    move-result-wide v1

    .line 113
    if-eqz v0, :cond_4

    .line 115
    and-long v0, v1, v3

    .line 117
    long-to-int p1, v0

    .line 118
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 121
    move-result p1

    .line 122
    neg-float p1, p1

    .line 123
    goto :goto_1

    .line 124
    :cond_4
    and-long v0, v1, v3

    .line 126
    long-to-int p1, v0

    .line 127
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 130
    move-result p1

    .line 131
    :goto_1
    new-instance v0, Ljava/lang/Float;

    .line 133
    invoke-direct {v0, p1}, Ljava/lang/Float;-><init>(F)V

    .line 136
    return-object v0

    .line 137
    :cond_5
    const-string p1, "Required value was null."

    .line 139
    invoke-static {p1}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 142
    move-result-object p1

    .line 143
    throw p1
.end method

.method public final j(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Float;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/scrollcapture/c$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroidx/compose/ui/scrollcapture/c$f;

    .line 11
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    invoke-virtual {p1, p2}, Landroidx/compose/ui/scrollcapture/c$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
