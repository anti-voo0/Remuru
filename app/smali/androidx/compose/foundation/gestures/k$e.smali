.class final Landroidx/compose/foundation/gestures/k$e;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnchoredDraggable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/k;->L(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;FLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function4<",
        "Landroidx/compose/foundation/gestures/a;",
        "Landroidx/compose/foundation/gestures/p2<",
        "TT;>;TT;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n+ 2 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1#1,1819:1\n1815#2,4:1820\n1815#2,4:1824\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n*L\n1430#1:1820,4\n1442#1:1824,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"
    }
    d2 = {
        "T",
        "Landroidx/compose/foundation/gestures/a;",
        "Landroidx/compose/foundation/gestures/p2;",
        "anchors",
        "latestTarget",
        "",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2"
    f = "AnchoredDraggable.kt"
    i = {}
    l = {
        0x591,
        0x5a3,
        0x5bb
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n+ 2 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1#1,1819:1\n1815#2,4:1820\n1815#2,4:1824\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n*L\n1430#1:1820,4\n1442#1:1824,4\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field synthetic c:Ljava/lang/Object;

.field synthetic d:Ljava/lang/Object;

.field final synthetic e:Landroidx/compose/foundation/gestures/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic f:F

.field final synthetic g:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic i:Landroidx/compose/animation/core/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/y;FLandroidx/compose/animation/core/n;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;F",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/k$e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/k$e;->e:Landroidx/compose/foundation/gestures/y;

    .line 3
    iput p2, p0, Landroidx/compose/foundation/gestures/k$e;->f:F

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/k$e;->g:Landroidx/compose/animation/core/n;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/gestures/k$e;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    iput-object p5, p0, Landroidx/compose/foundation/gestures/k$e;->i:Landroidx/compose/animation/core/g0;

    .line 11
    const/4 p1, 0x4

    .line 12
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    return-void
.end method

.method public static synthetic j(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/a;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/k$e;->n(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/a;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/a;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result v0

    .line 11
    cmpg-float v0, v0, p0

    .line 13
    if-gez v0, :cond_0

    .line 15
    iget v0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 17
    cmpl-float v0, v0, p0

    .line 19
    if-gtz v0, :cond_1

    .line 21
    :cond_0
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Number;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 30
    move-result v0

    .line 31
    cmpl-float v0, v0, p0

    .line 33
    if-lez v0, :cond_3

    .line 35
    iget v0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 37
    cmpg-float v0, v0, p0

    .line 39
    if-gez v0, :cond_3

    .line 41
    :cond_1
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/Number;

    .line 47
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 50
    move-result v0

    .line 51
    invoke-static {v0, p0}, Landroidx/compose/foundation/gestures/k;->r(FF)F

    .line 54
    move-result p0

    .line 55
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->h()Ljava/lang/Object;

    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Ljava/lang/Number;

    .line 61
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 64
    move-result v0

    .line 65
    invoke-interface {p2, p0, v0}, Landroidx/compose/foundation/gestures/a;->a(FF)V

    .line 68
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->h()Ljava/lang/Object;

    .line 71
    move-result-object p2

    .line 72
    check-cast p2, Ljava/lang/Number;

    .line 74
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 77
    move-result p2

    .line 78
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 81
    move-result p2

    .line 82
    if-eqz p2, :cond_2

    .line 84
    const/4 p2, 0x0

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->h()Ljava/lang/Object;

    .line 89
    move-result-object p2

    .line 90
    check-cast p2, Ljava/lang/Number;

    .line 92
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 95
    move-result p2

    .line 96
    :goto_0
    iput p2, p3, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 98
    iput p0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 100
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->a()V

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 107
    move-result-object p0

    .line 108
    check-cast p0, Ljava/lang/Number;

    .line 110
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 113
    move-result p0

    .line 114
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->h()Ljava/lang/Object;

    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Ljava/lang/Number;

    .line 120
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 123
    move-result v0

    .line 124
    invoke-interface {p2, p0, v0}, Landroidx/compose/foundation/gestures/a;->a(FF)V

    .line 127
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->h()Ljava/lang/Object;

    .line 130
    move-result-object p0

    .line 131
    check-cast p0, Ljava/lang/Number;

    .line 133
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 136
    move-result p0

    .line 137
    iput p0, p3, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 139
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 142
    move-result-object p0

    .line 143
    check-cast p0, Ljava/lang/Number;

    .line 145
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 148
    move-result p0

    .line 149
    iput p0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 151
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 153
    return-object p0
.end method


# virtual methods
.method public bridge synthetic H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/a;

    .line 3
    check-cast p2, Landroidx/compose/foundation/gestures/p2;

    .line 5
    check-cast p4, Lkotlin/coroutines/Continuation;

    .line 7
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/k$e;->l(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .prologue
    .line 1
    move-object/from16 v6, p0

    .line 3
    sget-object v7, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v6, Landroidx/compose/foundation/gestures/k$e;->a:I

    .line 7
    const/4 v1, 0x3

    .line 8
    const/4 v2, 0x2

    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v8, 0x0

    .line 11
    if-eqz v0, :cond_3

    .line 13
    if-eq v0, v3, :cond_2

    .line 15
    if-eq v0, v2, :cond_1

    .line 17
    if-ne v0, v1, :cond_0

    .line 19
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 22
    goto/16 :goto_3

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    throw v0

    .line 32
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 35
    goto/16 :goto_7

    .line 37
    :cond_2
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 40
    goto/16 :goto_6

    .line 42
    :cond_3
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 45
    iget-object v0, v6, Landroidx/compose/foundation/gestures/k$e;->b:Ljava/lang/Object;

    .line 47
    check-cast v0, Landroidx/compose/foundation/gestures/a;

    .line 49
    iget-object v4, v6, Landroidx/compose/foundation/gestures/k$e;->c:Ljava/lang/Object;

    .line 51
    check-cast v4, Landroidx/compose/foundation/gestures/p2;

    .line 53
    iget-object v5, v6, Landroidx/compose/foundation/gestures/k$e;->d:Ljava/lang/Object;

    .line 55
    invoke-interface {v4, v5}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 58
    move-result v9

    .line 59
    invoke-static {v9}, Ljava/lang/Float;->isNaN(F)Z

    .line 62
    move-result v10

    .line 63
    if-nez v10, :cond_d

    .line 65
    new-instance v10, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 67
    invoke-direct {v10}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 70
    iget-object v11, v6, Landroidx/compose/foundation/gestures/k$e;->e:Landroidx/compose/foundation/gestures/y;

    .line 72
    invoke-virtual {v11}, Landroidx/compose/foundation/gestures/y;->A()F

    .line 75
    move-result v11

    .line 76
    invoke-static {v11}, Ljava/lang/Float;->isNaN(F)Z

    .line 79
    move-result v11

    .line 80
    if-eqz v11, :cond_4

    .line 82
    move v11, v8

    .line 83
    goto :goto_0

    .line 84
    :cond_4
    iget-object v11, v6, Landroidx/compose/foundation/gestures/k$e;->e:Landroidx/compose/foundation/gestures/y;

    .line 86
    invoke-virtual {v11}, Landroidx/compose/foundation/gestures/y;->A()F

    .line 89
    move-result v11

    .line 90
    :goto_0
    iput v11, v10, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 92
    cmpg-float v12, v11, v9

    .line 94
    if-nez v12, :cond_5

    .line 96
    goto/16 :goto_7

    .line 98
    :cond_5
    iget v12, v6, Landroidx/compose/foundation/gestures/k$e;->f:F

    .line 100
    sub-float v13, v9, v11

    .line 102
    mul-float/2addr v13, v12

    .line 103
    cmpg-float v13, v13, v8

    .line 105
    const/4 v14, 0x0

    .line 106
    if-ltz v13, :cond_6

    .line 108
    cmpg-float v13, v12, v8

    .line 110
    if-nez v13, :cond_7

    .line 112
    :cond_6
    move-object v2, v0

    .line 113
    move-object v1, v4

    .line 114
    move-object v4, v5

    .line 115
    goto/16 :goto_4

    .line 117
    :cond_7
    iget-object v3, v6, Landroidx/compose/foundation/gestures/k$e;->i:Landroidx/compose/animation/core/g0;

    .line 119
    invoke-static {v3, v11, v12}, Landroidx/compose/animation/core/i0;->a(Landroidx/compose/animation/core/g0;FF)F

    .line 122
    move-result v3

    .line 123
    iget v11, v6, Landroidx/compose/foundation/gestures/k$e;->f:F

    .line 125
    cmpl-float v12, v11, v8

    .line 127
    if-lez v12, :cond_9

    .line 129
    cmpl-float v3, v3, v9

    .line 131
    if-ltz v3, :cond_8

    .line 133
    goto :goto_1

    .line 134
    :cond_8
    move-object v2, v0

    .line 135
    move/from16 v16, v11

    .line 137
    goto :goto_2

    .line 138
    :cond_9
    cmpg-float v3, v3, v9

    .line 140
    if-gtz v3, :cond_a

    .line 142
    :goto_1
    iget v15, v10, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 144
    const/16 v22, 0x1c

    .line 146
    const/16 v23, 0x0

    .line 148
    const-wide/16 v17, 0x0

    .line 150
    const-wide/16 v19, 0x0

    .line 152
    const/16 v21, 0x0

    .line 154
    move/from16 v16, v11

    .line 156
    invoke-static/range {v15 .. v23}, Landroidx/compose/animation/core/q;->c(FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/p;

    .line 159
    move-result-object v1

    .line 160
    move-object v3, v1

    .line 161
    iget-object v1, v6, Landroidx/compose/foundation/gestures/k$e;->i:Landroidx/compose/animation/core/g0;

    .line 163
    iget-object v4, v6, Landroidx/compose/foundation/gestures/k$e;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 165
    move-object v5, v3

    .line 166
    new-instance v3, Landroidx/compose/foundation/gestures/l;

    .line 168
    invoke-direct {v3, v9, v10, v0, v4}, Landroidx/compose/foundation/gestures/l;-><init>(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/a;Lkotlin/jvm/internal/Ref$FloatRef;)V

    .line 171
    iput-object v14, v6, Landroidx/compose/foundation/gestures/k$e;->b:Ljava/lang/Object;

    .line 173
    iput-object v14, v6, Landroidx/compose/foundation/gestures/k$e;->c:Ljava/lang/Object;

    .line 175
    iput v2, v6, Landroidx/compose/foundation/gestures/k$e;->a:I

    .line 177
    const/4 v2, 0x0

    .line 178
    move-object v0, v5

    .line 179
    const/4 v5, 0x2

    .line 180
    const/4 v6, 0x0

    .line 181
    move-object/from16 v4, p0

    .line 183
    invoke-static/range {v0 .. v6}, Landroidx/compose/animation/core/h3;->z(Landroidx/compose/animation/core/p;Landroidx/compose/animation/core/g0;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 186
    move-result-object v0

    .line 187
    move-object v6, v4

    .line 188
    if-ne v0, v7, :cond_d

    .line 190
    goto :goto_5

    .line 191
    :cond_a
    move/from16 v16, v11

    .line 193
    move-object v2, v0

    .line 194
    :goto_2
    iget-object v0, v6, Landroidx/compose/foundation/gestures/k$e;->e:Landroidx/compose/foundation/gestures/y;

    .line 196
    move-object v3, v4

    .line 197
    move-object v4, v5

    .line 198
    iget-object v5, v6, Landroidx/compose/foundation/gestures/k$e;->g:Landroidx/compose/animation/core/n;

    .line 200
    iput-object v14, v6, Landroidx/compose/foundation/gestures/k$e;->b:Ljava/lang/Object;

    .line 202
    iput-object v14, v6, Landroidx/compose/foundation/gestures/k$e;->c:Ljava/lang/Object;

    .line 204
    iput v1, v6, Landroidx/compose/foundation/gestures/k$e;->a:I

    .line 206
    move/from16 v1, v16

    .line 208
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/gestures/k;->q(Landroidx/compose/foundation/gestures/y;FLandroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 211
    move-result-object v0

    .line 212
    if-ne v0, v7, :cond_b

    .line 214
    goto :goto_5

    .line 215
    :cond_b
    :goto_3
    iget-object v0, v6, Landroidx/compose/foundation/gestures/k$e;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 217
    iput v8, v0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 219
    goto :goto_7

    .line 220
    :goto_4
    iget-object v0, v6, Landroidx/compose/foundation/gestures/k$e;->e:Landroidx/compose/foundation/gestures/y;

    .line 222
    iget-object v5, v6, Landroidx/compose/foundation/gestures/k$e;->g:Landroidx/compose/animation/core/n;

    .line 224
    iput-object v14, v6, Landroidx/compose/foundation/gestures/k$e;->b:Ljava/lang/Object;

    .line 226
    iput-object v14, v6, Landroidx/compose/foundation/gestures/k$e;->c:Ljava/lang/Object;

    .line 228
    iput v3, v6, Landroidx/compose/foundation/gestures/k$e;->a:I

    .line 230
    move-object v3, v1

    .line 231
    move v1, v12

    .line 232
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/gestures/k;->q(Landroidx/compose/foundation/gestures/y;FLandroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 235
    move-result-object v0

    .line 236
    if-ne v0, v7, :cond_c

    .line 238
    :goto_5
    return-object v7

    .line 239
    :cond_c
    :goto_6
    iget-object v0, v6, Landroidx/compose/foundation/gestures/k$e;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 241
    iput v8, v0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 243
    :cond_d
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 245
    return-object v0
.end method

.method public final l(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/a;",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;TT;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/k$e;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/k$e;->e:Landroidx/compose/foundation/gestures/y;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/gestures/k$e;->f:F

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/k$e;->g:Landroidx/compose/animation/core/n;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/gestures/k$e;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/gestures/k$e;->i:Landroidx/compose/animation/core/g0;

    .line 13
    move-object v6, p4

    .line 14
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/gestures/k$e;-><init>(Landroidx/compose/foundation/gestures/y;FLandroidx/compose/animation/core/n;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;)V

    .line 17
    iput-object p1, v0, Landroidx/compose/foundation/gestures/k$e;->b:Ljava/lang/Object;

    .line 19
    iput-object p2, v0, Landroidx/compose/foundation/gestures/k$e;->c:Ljava/lang/Object;

    .line 21
    iput-object p3, v0, Landroidx/compose/foundation/gestures/k$e;->d:Ljava/lang/Object;

    .line 23
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/gestures/k$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method
