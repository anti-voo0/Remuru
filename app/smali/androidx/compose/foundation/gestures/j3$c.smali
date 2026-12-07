.class final Landroidx/compose/foundation/gestures/j3$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MouseWheelScrollingLogic.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/j3;->B(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/j3$a;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/foundation/gestures/m3;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/m3;",
        "",
        "<anonymous>",
        "(Landroidx/compose/foundation/gestures/m3;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3"
    f = "MouseWheelScrollingLogic.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x2,
        0x2
    }
    l = {
        0xe4,
        0xf1,
        0x105
    }
    m = "invokeSuspend"
    n = {
        "$this$userScroll",
        "requiredAnimation",
        "$this$userScroll",
        "requiredAnimation",
        "durationMillis",
        "$this$userScroll",
        "requiredAnimation"
    }
    s = {
        "L$0",
        "L$1",
        "L$0",
        "L$1",
        "I$0",
        "L$0",
        "L$1"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field d:I

.field private synthetic e:Ljava/lang/Object;

.field final synthetic f:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic g:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/animation/core/p<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic h:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/foundation/gestures/j3$a;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic i:F

.field final synthetic j:Landroidx/compose/foundation/gestures/j3;

.field final synthetic k:F

.field final synthetic l:Landroidx/compose/foundation/gestures/g5;


# direct methods
.method constructor <init>(Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;FLandroidx/compose/foundation/gestures/j3;FLandroidx/compose/foundation/gestures/g5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/animation/core/p<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;>;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/foundation/gestures/j3$a;",
            ">;F",
            "Landroidx/compose/foundation/gestures/j3;",
            "F",
            "Landroidx/compose/foundation/gestures/g5;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/j3$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/j3$c;->f:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/j3$c;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/j3$c;->h:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    iput p4, p0, Landroidx/compose/foundation/gestures/j3$c;->i:F

    .line 9
    iput-object p5, p0, Landroidx/compose/foundation/gestures/j3$c;->j:Landroidx/compose/foundation/gestures/j3;

    .line 11
    iput p6, p0, Landroidx/compose/foundation/gestures/j3$c;->k:F

    .line 13
    iput-object p7, p0, Landroidx/compose/foundation/gestures/j3$c;->l:Landroidx/compose/foundation/gestures/g5;

    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$BooleanRef;F)Z
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j3$c;->n(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$BooleanRef;F)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final n(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$BooleanRef;F)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/j3;->t(Landroidx/compose/foundation/gestures/j3;)Lkotlinx/coroutines/channels/p;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/foundation/gestures/j3;->v(Landroidx/compose/foundation/gestures/j3;Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/j3$a;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-static {p0, v0}, Landroidx/compose/foundation/gestures/j3;->w(Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/j3$a;)V

    .line 15
    iget-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 17
    check-cast p0, Landroidx/compose/foundation/gestures/j3$a;

    .line 19
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/gestures/j3$a;->i(Landroidx/compose/foundation/gestures/j3$a;)Landroidx/compose/foundation/gestures/j3$a;

    .line 22
    move-result-object p0

    .line 23
    iput-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 25
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/j3$a;->h()J

    .line 28
    move-result-wide p0

    .line 29
    invoke-virtual {p3, p0, p1}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 32
    move-result-wide p0

    .line 33
    invoke-virtual {p3, p0, p1}, Landroidx/compose/foundation/gestures/g5;->K(J)F

    .line 36
    move-result p0

    .line 37
    iput p0, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 39
    sub-float/2addr p0, p5

    .line 40
    invoke-static {p0}, Landroidx/compose/foundation/gestures/l3;->c(F)Z

    .line 43
    move-result p0

    .line 44
    xor-int/2addr p0, v1

    .line 45
    iput-boolean p0, p4, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 47
    :cond_0
    if-eqz v0, :cond_1

    .line 49
    return v1

    .line 50
    :cond_1
    const/4 p0, 0x0

    .line 51
    return p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Landroidx/compose/foundation/gestures/j3$c;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/j3$c;->f:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/j3$c;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/j3$c;->h:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 9
    iget v4, p0, Landroidx/compose/foundation/gestures/j3$c;->i:F

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/gestures/j3$c;->j:Landroidx/compose/foundation/gestures/j3;

    .line 13
    iget v6, p0, Landroidx/compose/foundation/gestures/j3$c;->k:F

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/gestures/j3$c;->l:Landroidx/compose/foundation/gestures/g5;

    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/gestures/j3$c;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;FLandroidx/compose/foundation/gestures/j3;FLandroidx/compose/foundation/gestures/g5;Lkotlin/coroutines/Continuation;)V

    .line 21
    iput-object p1, v0, Landroidx/compose/foundation/gestures/j3$c;->e:Ljava/lang/Object;

    .line 23
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/m3;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/j3$c;->l(Landroidx/compose/foundation/gestures/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .prologue
    .line 1
    move-object/from16 v7, p0

    .line 3
    sget-object v8, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v7, Landroidx/compose/foundation/gestures/j3$c;->d:I

    .line 7
    const/4 v9, 0x3

    .line 8
    const/4 v10, 0x2

    .line 9
    const/4 v11, 0x1

    .line 10
    if-eqz v0, :cond_3

    .line 12
    if-eq v0, v11, :cond_2

    .line 14
    if-eq v0, v10, :cond_1

    .line 16
    if-ne v0, v9, :cond_0

    .line 18
    iget-object v0, v7, Landroidx/compose/foundation/gestures/j3$c;->b:Ljava/lang/Object;

    .line 20
    check-cast v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 22
    iget-object v1, v7, Landroidx/compose/foundation/gestures/j3$c;->a:Ljava/lang/Object;

    .line 24
    check-cast v1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 26
    iget-object v2, v7, Landroidx/compose/foundation/gestures/j3$c;->e:Ljava/lang/Object;

    .line 28
    check-cast v2, Landroidx/compose/foundation/gestures/m3;

    .line 30
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 33
    move-object v12, v0

    .line 34
    move-object/from16 v0, p1

    .line 36
    goto/16 :goto_3

    .line 38
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 40
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 42
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    throw v0

    .line 46
    :cond_1
    iget v0, v7, Landroidx/compose/foundation/gestures/j3$c;->c:I

    .line 48
    iget-object v1, v7, Landroidx/compose/foundation/gestures/j3$c;->a:Ljava/lang/Object;

    .line 50
    check-cast v1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 52
    iget-object v2, v7, Landroidx/compose/foundation/gestures/j3$c;->e:Ljava/lang/Object;

    .line 54
    check-cast v2, Landroidx/compose/foundation/gestures/m3;

    .line 56
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 59
    move-object v12, v1

    .line 60
    move-object v13, v2

    .line 61
    goto/16 :goto_2

    .line 63
    :cond_2
    iget-object v0, v7, Landroidx/compose/foundation/gestures/j3$c;->b:Ljava/lang/Object;

    .line 65
    check-cast v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 67
    iget-object v1, v7, Landroidx/compose/foundation/gestures/j3$c;->a:Ljava/lang/Object;

    .line 69
    check-cast v1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 71
    iget-object v2, v7, Landroidx/compose/foundation/gestures/j3$c;->e:Ljava/lang/Object;

    .line 73
    check-cast v2, Landroidx/compose/foundation/gestures/m3;

    .line 75
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 78
    move-object v12, v0

    .line 79
    move-object/from16 v0, p1

    .line 81
    goto/16 :goto_7

    .line 83
    :cond_3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 86
    iget-object v0, v7, Landroidx/compose/foundation/gestures/j3$c;->e:Ljava/lang/Object;

    .line 88
    check-cast v0, Landroidx/compose/foundation/gestures/m3;

    .line 90
    new-instance v1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 92
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 95
    iput-boolean v11, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 97
    move-object/from16 v22, v1

    .line 99
    move-object v1, v0

    .line 100
    move-object/from16 v0, v22

    .line 102
    :goto_0
    iget-boolean v2, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 104
    if-eqz v2, :cond_b

    .line 106
    const/4 v2, 0x0

    .line 107
    iput-boolean v2, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 109
    iget-object v2, v7, Landroidx/compose/foundation/gestures/j3$c;->f:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 111
    iget v2, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 113
    iget-object v3, v7, Landroidx/compose/foundation/gestures/j3$c;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 115
    iget-object v3, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 117
    check-cast v3, Landroidx/compose/animation/core/p;

    .line 119
    invoke-virtual {v3}, Landroidx/compose/animation/core/p;->getValue()Ljava/lang/Object;

    .line 122
    move-result-object v3

    .line 123
    check-cast v3, Ljava/lang/Number;

    .line 125
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 128
    move-result v3

    .line 129
    sub-float/2addr v2, v3

    .line 130
    iget-object v3, v7, Landroidx/compose/foundation/gestures/j3$c;->h:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 132
    iget-object v3, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 134
    check-cast v3, Landroidx/compose/foundation/gestures/j3$a;

    .line 136
    invoke-virtual {v3}, Landroidx/compose/foundation/gestures/j3$a;->f()Z

    .line 139
    move-result v3

    .line 140
    if-nez v3, :cond_4

    .line 142
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 145
    move-result v3

    .line 146
    iget v4, v7, Landroidx/compose/foundation/gestures/j3$c;->i:F

    .line 148
    cmpg-float v3, v3, v4

    .line 150
    if-gez v3, :cond_5

    .line 152
    :cond_4
    move-object v12, v0

    .line 153
    move-object v13, v1

    .line 154
    goto/16 :goto_5

    .line 156
    :cond_5
    invoke-static {v2}, Ljava/lang/Math;->signum(F)F

    .line 159
    move-result v2

    .line 160
    iget v3, v7, Landroidx/compose/foundation/gestures/j3$c;->i:F

    .line 162
    mul-float/2addr v2, v3

    .line 163
    iget-object v3, v7, Landroidx/compose/foundation/gestures/j3$c;->j:Landroidx/compose/foundation/gestures/j3;

    .line 165
    invoke-static {v3, v1, v2}, Landroidx/compose/foundation/gestures/j3;->q(Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/m3;F)F

    .line 168
    iget-object v3, v7, Landroidx/compose/foundation/gestures/j3$c;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 170
    iget-object v4, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 172
    move-object v12, v4

    .line 173
    check-cast v12, Landroidx/compose/animation/core/p;

    .line 175
    invoke-virtual {v12}, Landroidx/compose/animation/core/p;->getValue()Ljava/lang/Object;

    .line 178
    move-result-object v4

    .line 179
    check-cast v4, Ljava/lang/Number;

    .line 181
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 184
    move-result v4

    .line 185
    add-float v13, v4, v2

    .line 187
    const-wide/16 v17, 0x0

    .line 189
    const/16 v19, 0x0

    .line 191
    const/4 v14, 0x0

    .line 192
    const-wide/16 v15, 0x0

    .line 194
    const/16 v20, 0x1e

    .line 196
    const/16 v21, 0x0

    .line 198
    invoke-static/range {v12 .. v21}, Landroidx/compose/animation/core/q;->g(Landroidx/compose/animation/core/p;FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/p;

    .line 201
    move-result-object v2

    .line 202
    iput-object v2, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 204
    iget-object v2, v7, Landroidx/compose/foundation/gestures/j3$c;->f:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 206
    iget v2, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 208
    iget-object v3, v7, Landroidx/compose/foundation/gestures/j3$c;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 210
    iget-object v3, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 212
    check-cast v3, Landroidx/compose/animation/core/p;

    .line 214
    invoke-virtual {v3}, Landroidx/compose/animation/core/p;->getValue()Ljava/lang/Object;

    .line 217
    move-result-object v3

    .line 218
    check-cast v3, Ljava/lang/Number;

    .line 220
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 223
    move-result v3

    .line 224
    sub-float/2addr v2, v3

    .line 225
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 228
    move-result v2

    .line 229
    iget v3, v7, Landroidx/compose/foundation/gestures/j3$c;->k:F

    .line 231
    div-float/2addr v2, v3

    .line 232
    invoke-static {v2}, Lkotlin/math/MathKt;->L0(F)I

    .line 235
    move-result v2

    .line 236
    const/16 v3, 0x64

    .line 238
    if-le v2, v3, :cond_6

    .line 240
    move v4, v3

    .line 241
    goto :goto_1

    .line 242
    :cond_6
    move v4, v2

    .line 243
    :goto_1
    iget-object v13, v7, Landroidx/compose/foundation/gestures/j3$c;->j:Landroidx/compose/foundation/gestures/j3;

    .line 245
    iget-object v2, v7, Landroidx/compose/foundation/gestures/j3$c;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 247
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 249
    check-cast v2, Landroidx/compose/animation/core/p;

    .line 251
    iget-object v15, v7, Landroidx/compose/foundation/gestures/j3$c;->f:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 253
    iget v3, v15, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 255
    iget-object v14, v7, Landroidx/compose/foundation/gestures/j3$c;->h:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 257
    iget-object v5, v7, Landroidx/compose/foundation/gestures/j3$c;->l:Landroidx/compose/foundation/gestures/g5;

    .line 259
    new-instance v12, Landroidx/compose/foundation/gestures/k3;

    .line 261
    move-object/from16 v17, v0

    .line 263
    move-object/from16 v16, v5

    .line 265
    invoke-direct/range {v12 .. v17}, Landroidx/compose/foundation/gestures/k3;-><init>(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 268
    move-object v5, v12

    .line 269
    move-object v0, v13

    .line 270
    move-object/from16 v12, v17

    .line 272
    iput-object v1, v7, Landroidx/compose/foundation/gestures/j3$c;->e:Ljava/lang/Object;

    .line 274
    iput-object v12, v7, Landroidx/compose/foundation/gestures/j3$c;->a:Ljava/lang/Object;

    .line 276
    const/4 v6, 0x0

    .line 277
    iput-object v6, v7, Landroidx/compose/foundation/gestures/j3$c;->b:Ljava/lang/Object;

    .line 279
    iput v4, v7, Landroidx/compose/foundation/gestures/j3$c;->c:I

    .line 281
    iput v10, v7, Landroidx/compose/foundation/gestures/j3$c;->d:I

    .line 283
    move-object v6, v7

    .line 284
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/gestures/j3;->p(Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/m3;Landroidx/compose/animation/core/p;FILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 287
    move-result-object v0

    .line 288
    move-object v13, v1

    .line 289
    if-ne v0, v8, :cond_7

    .line 291
    goto :goto_6

    .line 292
    :cond_7
    move v0, v4

    .line 293
    :goto_2
    iget-boolean v1, v12, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 295
    if-nez v1, :cond_9

    .line 297
    iget-object v1, v7, Landroidx/compose/foundation/gestures/j3$c;->j:Landroidx/compose/foundation/gestures/j3;

    .line 299
    move-object v2, v1

    .line 300
    iget-object v1, v7, Landroidx/compose/foundation/gestures/j3$c;->h:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 302
    move-object v3, v2

    .line 303
    iget-object v2, v7, Landroidx/compose/foundation/gestures/j3$c;->f:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 305
    move-object v4, v3

    .line 306
    iget-object v3, v7, Landroidx/compose/foundation/gestures/j3$c;->l:Landroidx/compose/foundation/gestures/g5;

    .line 308
    move-object v5, v4

    .line 309
    iget-object v4, v7, Landroidx/compose/foundation/gestures/j3$c;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 311
    const-wide/16 v16, 0x32

    .line 313
    int-to-long v14, v0

    .line 314
    sub-long v14, v16, v14

    .line 316
    iput-object v13, v7, Landroidx/compose/foundation/gestures/j3$c;->e:Ljava/lang/Object;

    .line 318
    iput-object v12, v7, Landroidx/compose/foundation/gestures/j3$c;->a:Ljava/lang/Object;

    .line 320
    iput-object v12, v7, Landroidx/compose/foundation/gestures/j3$c;->b:Ljava/lang/Object;

    .line 322
    iput v9, v7, Landroidx/compose/foundation/gestures/j3$c;->d:I

    .line 324
    move-object v0, v5

    .line 325
    move-wide v5, v14

    .line 326
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/gestures/j3;->s(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$ObjectRef;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 329
    move-result-object v0

    .line 330
    if-ne v0, v8, :cond_8

    .line 332
    goto :goto_6

    .line 333
    :cond_8
    move-object v1, v12

    .line 334
    move-object v2, v13

    .line 335
    :goto_3
    check-cast v0, Ljava/lang/Boolean;

    .line 337
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 340
    move-result v0

    .line 341
    iput-boolean v0, v12, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 343
    :goto_4
    move-object v0, v1

    .line 344
    move-object v1, v2

    .line 345
    goto/16 :goto_0

    .line 347
    :cond_9
    move-object v0, v12

    .line 348
    move-object v1, v13

    .line 349
    goto/16 :goto_0

    .line 351
    :goto_5
    iget-object v0, v7, Landroidx/compose/foundation/gestures/j3$c;->j:Landroidx/compose/foundation/gestures/j3;

    .line 353
    invoke-static {v0, v13, v2}, Landroidx/compose/foundation/gestures/j3;->q(Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/m3;F)F

    .line 356
    iget-object v0, v7, Landroidx/compose/foundation/gestures/j3$c;->j:Landroidx/compose/foundation/gestures/j3;

    .line 358
    iget-object v1, v7, Landroidx/compose/foundation/gestures/j3$c;->h:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 360
    iget-object v2, v7, Landroidx/compose/foundation/gestures/j3$c;->f:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 362
    iget-object v3, v7, Landroidx/compose/foundation/gestures/j3$c;->l:Landroidx/compose/foundation/gestures/g5;

    .line 364
    iget-object v4, v7, Landroidx/compose/foundation/gestures/j3$c;->g:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 366
    iput-object v13, v7, Landroidx/compose/foundation/gestures/j3$c;->e:Ljava/lang/Object;

    .line 368
    iput-object v12, v7, Landroidx/compose/foundation/gestures/j3$c;->a:Ljava/lang/Object;

    .line 370
    iput-object v12, v7, Landroidx/compose/foundation/gestures/j3$c;->b:Ljava/lang/Object;

    .line 372
    iput v11, v7, Landroidx/compose/foundation/gestures/j3$c;->d:I

    .line 374
    const-wide/16 v5, 0x32

    .line 376
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/gestures/j3;->s(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$ObjectRef;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 379
    move-result-object v0

    .line 380
    if-ne v0, v8, :cond_a

    .line 382
    :goto_6
    return-object v8

    .line 383
    :cond_a
    move-object v1, v12

    .line 384
    move-object v2, v13

    .line 385
    :goto_7
    check-cast v0, Ljava/lang/Boolean;

    .line 387
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 390
    move-result v0

    .line 391
    iput-boolean v0, v12, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 393
    move-object/from16 v7, p0

    .line 395
    goto :goto_4

    .line 396
    :cond_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 398
    return-object v0
.end method

.method public final l(Landroidx/compose/foundation/gestures/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/m3;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/j3$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/j3$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/j3$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
