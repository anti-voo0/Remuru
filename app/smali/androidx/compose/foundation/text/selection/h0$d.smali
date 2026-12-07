.class final Landroidx/compose/foundation/text/selection/h0$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "PlatformSelectionBehaviors.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/h0;->c(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroid/view/textclassifier/TextClassifier;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Landroidx/compose/ui/text/t4;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,363:1\n116#2,11:364\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2\n*L\n150#1:364,11\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroid/view/textclassifier/TextClassifier;",
        "Landroidx/compose/ui/text/t4;",
        "<anonymous>",
        "(Landroid/view/textclassifier/TextClassifier;)Landroidx/compose/ui/text/t4;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2"
    f = "PlatformSelectionBehaviors.android.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x1
    }
    l = {
        0x171,
        0x9f
    }
    m = "invokeSuspend"
    n = {
        "suggestedSelection",
        "$this$withLock_u24default$iv",
        "newSelection",
        "newSelection"
    }
    s = {
        "L$0",
        "L$1",
        "J$0",
        "J$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,363:1\n116#2,11:364\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2\n*L\n150#1:364,11\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:J

.field e:I

.field private synthetic f:Ljava/lang/Object;

.field final synthetic g:Ljava/lang/CharSequence;

.field final synthetic h:J

.field final synthetic i:Landroidx/compose/foundation/text/selection/h0;


# direct methods
.method constructor <init>(Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/selection/h0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "J",
            "Landroidx/compose/foundation/text/selection/h0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/selection/h0$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/h0$d;->g:Ljava/lang/CharSequence;

    .line 3
    iput-wide p2, p0, Landroidx/compose/foundation/text/selection/h0$d;->h:J

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/text/selection/h0$d;->i:Landroidx/compose/foundation/text/selection/h0;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Landroidx/compose/foundation/text/selection/h0$d;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/h0$d;->g:Ljava/lang/CharSequence;

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/text/selection/h0$d;->h:J

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/h0$d;->i:Landroidx/compose/foundation/text/selection/h0;

    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/h0$d;-><init>(Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/selection/h0;Lkotlin/coroutines/Continuation;)V

    .line 13
    iput-object p1, v0, Landroidx/compose/foundation/text/selection/h0$d;->f:Ljava/lang/Object;

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroid/view/textclassifier/TextClassifier;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/h0$d;->j(Landroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v5, p0

    .line 3
    sget-object v6, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v5, Landroidx/compose/foundation/text/selection/h0$d;->e:I

    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v0, :cond_2

    .line 12
    if-eq v0, v2, :cond_1

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    iget-wide v0, v5, Landroidx/compose/foundation/text/selection/h0$d;->d:J

    .line 18
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 21
    goto/16 :goto_2

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    throw v0

    .line 31
    :cond_1
    iget-wide v0, v5, Landroidx/compose/foundation/text/selection/h0$d;->d:J

    .line 33
    iget-object v2, v5, Landroidx/compose/foundation/text/selection/h0$d;->c:Ljava/lang/Object;

    .line 35
    check-cast v2, Ljava/lang/CharSequence;

    .line 37
    iget-object v4, v5, Landroidx/compose/foundation/text/selection/h0$d;->b:Ljava/lang/Object;

    .line 39
    check-cast v4, Landroidx/compose/foundation/text/selection/h0;

    .line 41
    iget-object v6, v5, Landroidx/compose/foundation/text/selection/h0$d;->a:Ljava/lang/Object;

    .line 43
    check-cast v6, Lkotlinx/coroutines/sync/a;

    .line 45
    iget-object v7, v5, Landroidx/compose/foundation/text/selection/h0$d;->f:Ljava/lang/Object;

    .line 47
    check-cast v7, Landroid/view/textclassifier/TextSelection;

    .line 49
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    move-wide v13, v0

    .line 53
    move-object v12, v2

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 58
    iget-object v0, v5, Landroidx/compose/foundation/text/selection/h0$d;->f:Ljava/lang/Object;

    .line 60
    move-object v4, v0

    .line 61
    check-cast v4, Landroid/view/textclassifier/TextClassifier;

    .line 63
    invoke-static {}, Landroidx/compose/foundation/text/selection/p0;->a()V

    .line 66
    iget-object v0, v5, Landroidx/compose/foundation/text/selection/h0$d;->g:Ljava/lang/CharSequence;

    .line 68
    iget-wide v7, v5, Landroidx/compose/foundation/text/selection/h0$d;->h:J

    .line 70
    invoke-static {v7, v8}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 73
    move-result v7

    .line 74
    iget-wide v8, v5, Landroidx/compose/foundation/text/selection/h0$d;->h:J

    .line 76
    invoke-static {v8, v9}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 79
    move-result v8

    .line 80
    invoke-static {v0, v7, v8}, Landroidx/compose/foundation/text/selection/o0;->a(Ljava/lang/CharSequence;II)Landroid/view/textclassifier/TextSelection$Request$Builder;

    .line 83
    move-result-object v0

    .line 84
    iget-object v7, v5, Landroidx/compose/foundation/text/selection/h0$d;->i:Landroidx/compose/foundation/text/selection/h0;

    .line 86
    invoke-static {v7}, Landroidx/compose/foundation/text/selection/h0;->e(Landroidx/compose/foundation/text/selection/h0;)Landroid/os/LocaleList;

    .line 89
    move-result-object v7

    .line 90
    invoke-static {v0, v7}, Landroidx/compose/foundation/text/selection/j0;->a(Landroid/view/textclassifier/TextSelection$Request$Builder;Landroid/os/LocaleList;)Landroid/view/textclassifier/TextSelection$Request$Builder;

    .line 93
    move-result-object v0

    .line 94
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 96
    const/16 v8, 0x1f

    .line 98
    if-lt v7, v8, :cond_3

    .line 100
    invoke-static {v0, v2}, Landroidx/compose/foundation/text/selection/k0;->a(Landroid/view/textclassifier/TextSelection$Request$Builder;Z)Landroid/view/textclassifier/TextSelection$Request$Builder;

    .line 103
    :cond_3
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/l0;->a(Landroid/view/textclassifier/TextSelection$Request$Builder;)Landroid/view/textclassifier/TextSelection$Request;

    .line 106
    move-result-object v0

    .line 107
    invoke-static {v4, v0}, Landroidx/compose/foundation/text/selection/m0;->a(Landroid/view/textclassifier/TextClassifier;Landroid/view/textclassifier/TextSelection$Request;)Landroid/view/textclassifier/TextSelection;

    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Landroid/view/textclassifier/TextSelection;->getSelectionStartIndex()I

    .line 114
    move-result v9

    .line 115
    invoke-virtual {v0}, Landroid/view/textclassifier/TextSelection;->getSelectionEndIndex()I

    .line 118
    move-result v10

    .line 119
    invoke-static {v9, v10}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 122
    move-result-wide v9

    .line 123
    if-lt v7, v8, :cond_5

    .line 125
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/n0;->a(Landroid/view/textclassifier/TextSelection;)Landroid/view/textclassifier/TextClassification;

    .line 128
    move-result-object v7

    .line 129
    if-eqz v7, :cond_5

    .line 131
    iget-object v1, v5, Landroidx/compose/foundation/text/selection/h0$d;->i:Landroidx/compose/foundation/text/selection/h0;

    .line 133
    invoke-static {v1}, Landroidx/compose/foundation/text/selection/h0;->g(Landroidx/compose/foundation/text/selection/h0;)Lkotlinx/coroutines/sync/a;

    .line 136
    move-result-object v1

    .line 137
    iget-object v4, v5, Landroidx/compose/foundation/text/selection/h0$d;->i:Landroidx/compose/foundation/text/selection/h0;

    .line 139
    iget-object v7, v5, Landroidx/compose/foundation/text/selection/h0$d;->g:Ljava/lang/CharSequence;

    .line 141
    iput-object v0, v5, Landroidx/compose/foundation/text/selection/h0$d;->f:Ljava/lang/Object;

    .line 143
    iput-object v1, v5, Landroidx/compose/foundation/text/selection/h0$d;->a:Ljava/lang/Object;

    .line 145
    iput-object v4, v5, Landroidx/compose/foundation/text/selection/h0$d;->b:Ljava/lang/Object;

    .line 147
    iput-object v7, v5, Landroidx/compose/foundation/text/selection/h0$d;->c:Ljava/lang/Object;

    .line 149
    iput-wide v9, v5, Landroidx/compose/foundation/text/selection/h0$d;->d:J

    .line 151
    iput v2, v5, Landroidx/compose/foundation/text/selection/h0$d;->e:I

    .line 153
    invoke-interface {v1, v3, v5}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 156
    move-result-object v2

    .line 157
    if-ne v2, v6, :cond_4

    .line 159
    goto :goto_1

    .line 160
    :cond_4
    move-object v6, v1

    .line 161
    move-object v12, v7

    .line 162
    move-wide v13, v9

    .line 163
    move-object v7, v0

    .line 164
    :goto_0
    :try_start_0
    new-instance v11, Landroidx/compose/foundation/text/selection/j4;

    .line 166
    invoke-static {v7}, Landroidx/compose/foundation/text/selection/n0;->a(Landroid/view/textclassifier/TextSelection;)Landroid/view/textclassifier/TextClassification;

    .line 169
    move-result-object v15

    .line 170
    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 173
    const/16 v16, 0x0

    .line 175
    invoke-direct/range {v11 .. v16}, Landroidx/compose/foundation/text/selection/j4;-><init>(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassification;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 178
    invoke-static {v4, v11}, Landroidx/compose/foundation/text/selection/h0;->l(Landroidx/compose/foundation/text/selection/h0;Landroidx/compose/foundation/text/selection/j4;)V

    .line 181
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 183
    invoke-interface {v6, v3}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 186
    goto :goto_3

    .line 187
    :catchall_0
    move-exception v0

    .line 188
    invoke-interface {v6, v3}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 191
    throw v0

    .line 192
    :cond_5
    iget-object v0, v5, Landroidx/compose/foundation/text/selection/h0$d;->i:Landroidx/compose/foundation/text/selection/h0;

    .line 194
    iget-object v2, v5, Landroidx/compose/foundation/text/selection/h0$d;->g:Ljava/lang/CharSequence;

    .line 196
    iput-wide v9, v5, Landroidx/compose/foundation/text/selection/h0$d;->d:J

    .line 198
    iput v1, v5, Landroidx/compose/foundation/text/selection/h0$d;->e:I

    .line 200
    move-object v1, v2

    .line 201
    move-wide v2, v9

    .line 202
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/h0;->d(Landroidx/compose/foundation/text/selection/h0;Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 205
    move-result-object v0

    .line 206
    if-ne v0, v6, :cond_6

    .line 208
    :goto_1
    return-object v6

    .line 209
    :cond_6
    move-wide v0, v2

    .line 210
    :goto_2
    move-wide v13, v0

    .line 211
    :goto_3
    invoke-static {v13, v14}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 214
    move-result-object v0

    .line 215
    return-object v0
.end method

.method public final j(Landroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/textclassifier/TextClassifier;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/text/t4;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/h0$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/selection/h0$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/h0$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
