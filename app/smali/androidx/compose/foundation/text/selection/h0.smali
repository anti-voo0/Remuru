.class public final Landroidx/compose/foundation/text/selection/h0;
.super Ljava/lang/Object;
.source "PlatformSelectionBehaviors.android.kt"

# interfaces
.implements Landroidx/compose/foundation/text/selection/b0;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1c
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,363:1\n85#2:364\n117#2,2:365\n1#3:367\n116#4,11:368\n116#4,11:379\n71#5,5:390\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl\n*L\n121#1:364\n121#1:365,2\n192#1:368,11\n204#1:379,11\n230#1:390,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J(\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016JA\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u00172\'\u0010\u001c\u001a#\u0008\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018\u00a2\u0006\u0002\u0008\u001bH\u0082@\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\"\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0004\u0008\u001f\u0010\u0012J*\u0010\"\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0010!\u001a\u0004\u0018\u00010 H\u0096@\u00a2\u0006\u0004\u0008\"\u0010#J \u0010$\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0004\u0008$\u0010\u0012J<\u0010(\u001a\u00020\u0010*\u00020%2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\'\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00100&\u00a2\u0006\u0002\u0008\u001bH\u0000\u00a2\u0006\u0004\u0008(\u0010)J\u001f\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010/R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R/\u0010A\u001a\u0004\u0018\u0001092\u0008\u0010:\u001a\u0004\u0018\u0001098B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>\"\u0004\u0008?\u0010@R\u0014\u0010D\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0014\u0010H\u001a\u00020E8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008F\u0010G\u00a8\u0006I"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/h0;",
        "Landroidx/compose/foundation/text/selection/b0;",
        "Lkotlin/coroutines/CoroutineContext;",
        "coroutineContext",
        "Landroid/content/Context;",
        "context",
        "Landroidx/compose/foundation/text/selection/v0;",
        "selectedTextType",
        "La1/e;",
        "localeList",
        "<init>",
        "(Lkotlin/coroutines/CoroutineContext;Landroid/content/Context;Landroidx/compose/foundation/text/selection/v0;La1/e;)V",
        "",
        "text",
        "Landroidx/compose/ui/text/t4;",
        "selection",
        "",
        "r",
        "(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroid/view/textclassifier/TextClassifier;",
        "textClassifier",
        "o",
        "(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "T",
        "Lkotlin/Function2;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "s",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "c",
        "Lo0/g;",
        "secondaryClickLocation",
        "a",
        "(Ljava/lang/CharSequence;JLo0/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "b",
        "Lz/a;",
        "Lkotlin/Function1;",
        "child",
        "n",
        "(Lz/a;Ljava/lang/CharSequence;JLkotlin/jvm/functions/Function1;)V",
        "Landroid/view/textclassifier/TextClassification;",
        "u",
        "(Ljava/lang/CharSequence;J)Landroid/view/textclassifier/TextClassification;",
        "Lkotlin/coroutines/CoroutineContext;",
        "Landroid/content/Context;",
        "Landroidx/compose/foundation/text/selection/v0;",
        "d",
        "La1/e;",
        "Lkotlinx/coroutines/sync/a;",
        "e",
        "Lkotlinx/coroutines/sync/a;",
        "mutex",
        "f",
        "Landroid/view/textclassifier/TextClassifier;",
        "textClassificationSession",
        "Landroidx/compose/foundation/text/selection/j4;",
        "<set-?>",
        "g",
        "Landroidx/compose/runtime/e5;",
        "q",
        "()Landroidx/compose/foundation/text/selection/j4;",
        "t",
        "(Landroidx/compose/foundation/text/selection/j4;)V",
        "textClassificationResult",
        "h",
        "Ljava/lang/Object;",
        "AssistantItemKey",
        "Landroid/os/LocaleList;",
        "p",
        "()Landroid/os/LocaleList;",
        "androidLocalList",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,363:1\n85#2:364\n117#2,2:365\n1#3:367\n116#4,11:368\n116#4,11:379\n71#5,5:390\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl\n*L\n121#1:364\n121#1:365,2\n192#1:368,11\n204#1:379,11\n230#1:390,5\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I = 0x8


# instance fields
.field private final a:Lkotlin/coroutines/CoroutineContext;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/text/selection/v0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:La1/e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final e:Lkotlinx/coroutines/sync/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Landroid/view/textclassifier/TextClassifier;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Lkotlin/coroutines/CoroutineContext;Landroid/content/Context;Landroidx/compose/foundation/text/selection/v0;La1/e;)V
    .locals 0
    .param p1    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/selection/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # La1/e;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/h0;->a:Lkotlin/coroutines/CoroutineContext;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/h0;->b:Landroid/content/Context;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/h0;->c:Landroidx/compose/foundation/text/selection/v0;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/selection/h0;->d:La1/e;

    .line 12
    const/4 p1, 0x0

    .line 13
    const/4 p2, 0x1

    .line 14
    const/4 p3, 0x0

    .line 15
    invoke-static {p1, p2, p3}, Lkotlinx/coroutines/sync/g;->b(ZILjava/lang/Object;)Lkotlinx/coroutines/sync/a;

    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/h0;->e:Lkotlinx/coroutines/sync/a;

    .line 21
    const/4 p1, 0x2

    .line 22
    invoke-static {p3, p3, p1, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/h0;->g:Landroidx/compose/runtime/e5;

    .line 28
    new-instance p1, Ljava/lang/Object;

    .line 30
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 33
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/h0;->h:Ljava/lang/Object;

    .line 35
    return-void
.end method

.method public static final synthetic d(Landroidx/compose/foundation/text/selection/h0;Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/text/selection/h0;->o(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/foundation/text/selection/h0;)Landroid/os/LocaleList;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/h0;->p()Landroid/os/LocaleList;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/foundation/text/selection/h0;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/selection/h0;->b:Landroid/content/Context;

    .line 3
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/foundation/text/selection/h0;)Lkotlinx/coroutines/sync/a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/selection/h0;->e:Lkotlinx/coroutines/sync/a;

    .line 3
    return-object p0
.end method

.method public static final synthetic h(Landroidx/compose/foundation/text/selection/h0;)Landroidx/compose/foundation/text/selection/v0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/selection/h0;->c:Landroidx/compose/foundation/text/selection/v0;

    .line 3
    return-object p0
.end method

.method public static final synthetic i(Landroidx/compose/foundation/text/selection/h0;)Landroid/view/textclassifier/TextClassifier;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/selection/h0;->f:Landroid/view/textclassifier/TextClassifier;

    .line 3
    return-object p0
.end method

.method public static final synthetic j(Landroidx/compose/foundation/text/selection/h0;Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/selection/h0;->r(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic k(Landroidx/compose/foundation/text/selection/h0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/selection/h0;->s(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic l(Landroidx/compose/foundation/text/selection/h0;Landroidx/compose/foundation/text/selection/j4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/h0;->t(Landroidx/compose/foundation/text/selection/j4;)V

    .line 4
    return-void
.end method

.method public static final synthetic m(Landroidx/compose/foundation/text/selection/h0;Landroid/view/textclassifier/TextClassifier;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/h0;->f:Landroid/view/textclassifier/TextClassifier;

    .line 3
    return-void
.end method

.method private final o(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "J",
            "Landroid/view/textclassifier/TextClassifier;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p5

    .line 5
    instance-of v2, v0, Landroidx/compose/foundation/text/selection/h0$a;

    .line 7
    if-eqz v2, :cond_0

    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Landroidx/compose/foundation/text/selection/h0$a;

    .line 12
    iget v3, v2, Landroidx/compose/foundation/text/selection/h0$a;->g:I

    .line 14
    const/high16 v4, -0x80000000

    .line 16
    and-int v5, v3, v4

    .line 18
    if-eqz v5, :cond_0

    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Landroidx/compose/foundation/text/selection/h0$a;->g:I

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Landroidx/compose/foundation/text/selection/h0$a;

    .line 26
    invoke-direct {v2, v1, v0}, Landroidx/compose/foundation/text/selection/h0$a;-><init>(Landroidx/compose/foundation/text/selection/h0;Lkotlin/coroutines/Continuation;)V

    .line 29
    :goto_0
    iget-object v0, v2, Landroidx/compose/foundation/text/selection/h0$a;->e:Ljava/lang/Object;

    .line 31
    sget-object v3, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 33
    iget v4, v2, Landroidx/compose/foundation/text/selection/h0$a;->g:I

    .line 35
    const/4 v5, 0x2

    .line 36
    const/4 v6, 0x1

    .line 37
    const/4 v7, 0x0

    .line 38
    if-eqz v4, :cond_3

    .line 40
    if-eq v4, v6, :cond_2

    .line 42
    if-ne v4, v5, :cond_1

    .line 44
    iget-wide v3, v2, Landroidx/compose/foundation/text/selection/h0$a;->d:J

    .line 46
    iget-object v5, v2, Landroidx/compose/foundation/text/selection/h0$a;->c:Ljava/lang/Object;

    .line 48
    check-cast v5, Lkotlinx/coroutines/sync/a;

    .line 50
    iget-object v6, v2, Landroidx/compose/foundation/text/selection/h0$a;->b:Ljava/lang/Object;

    .line 52
    check-cast v6, Landroid/view/textclassifier/TextClassification;

    .line 54
    iget-object v2, v2, Landroidx/compose/foundation/text/selection/h0$a;->a:Ljava/lang/Object;

    .line 56
    check-cast v2, Ljava/lang/CharSequence;

    .line 58
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 61
    move-object v13, v2

    .line 62
    move-wide v14, v3

    .line 63
    :goto_1
    move-object/from16 v16, v6

    .line 65
    goto/16 :goto_4

    .line 67
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 69
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 71
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    throw v0

    .line 75
    :cond_2
    iget-wide v8, v2, Landroidx/compose/foundation/text/selection/h0$a;->d:J

    .line 77
    iget-object v4, v2, Landroidx/compose/foundation/text/selection/h0$a;->c:Ljava/lang/Object;

    .line 79
    check-cast v4, Lkotlinx/coroutines/sync/a;

    .line 81
    iget-object v10, v2, Landroidx/compose/foundation/text/selection/h0$a;->b:Ljava/lang/Object;

    .line 83
    check-cast v10, Landroid/view/textclassifier/TextClassifier;

    .line 85
    iget-object v11, v2, Landroidx/compose/foundation/text/selection/h0$a;->a:Ljava/lang/Object;

    .line 87
    check-cast v11, Ljava/lang/CharSequence;

    .line 89
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 92
    goto :goto_2

    .line 93
    :cond_3
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 96
    iget-object v4, v1, Landroidx/compose/foundation/text/selection/h0;->e:Lkotlinx/coroutines/sync/a;

    .line 98
    move-object/from16 v0, p1

    .line 100
    iput-object v0, v2, Landroidx/compose/foundation/text/selection/h0$a;->a:Ljava/lang/Object;

    .line 102
    move-object/from16 v8, p4

    .line 104
    iput-object v8, v2, Landroidx/compose/foundation/text/selection/h0$a;->b:Ljava/lang/Object;

    .line 106
    iput-object v4, v2, Landroidx/compose/foundation/text/selection/h0$a;->c:Ljava/lang/Object;

    .line 108
    move-wide/from16 v9, p2

    .line 110
    iput-wide v9, v2, Landroidx/compose/foundation/text/selection/h0$a;->d:J

    .line 112
    iput v6, v2, Landroidx/compose/foundation/text/selection/h0$a;->g:I

    .line 114
    invoke-interface {v4, v7, v2}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 117
    move-result-object v11

    .line 118
    if-ne v11, v3, :cond_4

    .line 120
    goto :goto_3

    .line 121
    :cond_4
    move-wide/from16 v18, v9

    .line 123
    move-object v10, v8

    .line 124
    move-wide/from16 v8, v18

    .line 126
    move-object v11, v0

    .line 127
    :goto_2
    :try_start_0
    invoke-direct {v1}, Landroidx/compose/foundation/text/selection/h0;->q()Landroidx/compose/foundation/text/selection/j4;

    .line 130
    move-result-object v0

    .line 131
    if-eqz v0, :cond_5

    .line 133
    invoke-static {v0, v11, v8, v9}, Landroidx/compose/foundation/text/selection/s0;->e(Landroidx/compose/foundation/text/selection/j4;Ljava/lang/CharSequence;J)Z

    .line 136
    move-result v0

    .line 137
    if-ne v0, v6, :cond_5

    .line 139
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 141
    invoke-interface {v4, v7}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 144
    return-object v0

    .line 145
    :catchall_0
    move-exception v0

    .line 146
    goto :goto_5

    .line 147
    :cond_5
    :try_start_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 149
    invoke-interface {v4, v7}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 152
    invoke-static {}, Landroidx/compose/foundation/text/selection/g0;->a()V

    .line 155
    invoke-static {v8, v9}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 158
    move-result v0

    .line 159
    invoke-static {v8, v9}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 162
    move-result v4

    .line 163
    invoke-static {v11, v0, v4}, Landroidx/compose/foundation/text/selection/f0;->a(Ljava/lang/CharSequence;II)Landroid/view/textclassifier/TextClassification$Request$Builder;

    .line 166
    move-result-object v0

    .line 167
    invoke-direct {v1}, Landroidx/compose/foundation/text/selection/h0;->p()Landroid/os/LocaleList;

    .line 170
    move-result-object v4

    .line 171
    invoke-static {v0, v4}, Landroidx/compose/foundation/text/selection/c0;->a(Landroid/view/textclassifier/TextClassification$Request$Builder;Landroid/os/LocaleList;)Landroid/view/textclassifier/TextClassification$Request$Builder;

    .line 174
    move-result-object v0

    .line 175
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/d0;->a(Landroid/view/textclassifier/TextClassification$Request$Builder;)Landroid/view/textclassifier/TextClassification$Request;

    .line 178
    move-result-object v0

    .line 179
    invoke-static {v10, v0}, Landroidx/compose/foundation/text/selection/e0;->a(Landroid/view/textclassifier/TextClassifier;Landroid/view/textclassifier/TextClassification$Request;)Landroid/view/textclassifier/TextClassification;

    .line 182
    move-result-object v6

    .line 183
    iget-object v0, v1, Landroidx/compose/foundation/text/selection/h0;->e:Lkotlinx/coroutines/sync/a;

    .line 185
    iput-object v11, v2, Landroidx/compose/foundation/text/selection/h0$a;->a:Ljava/lang/Object;

    .line 187
    iput-object v6, v2, Landroidx/compose/foundation/text/selection/h0$a;->b:Ljava/lang/Object;

    .line 189
    iput-object v0, v2, Landroidx/compose/foundation/text/selection/h0$a;->c:Ljava/lang/Object;

    .line 191
    iput-wide v8, v2, Landroidx/compose/foundation/text/selection/h0$a;->d:J

    .line 193
    iput v5, v2, Landroidx/compose/foundation/text/selection/h0$a;->g:I

    .line 195
    invoke-interface {v0, v7, v2}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 198
    move-result-object v2

    .line 199
    if-ne v2, v3, :cond_6

    .line 201
    :goto_3
    return-object v3

    .line 202
    :cond_6
    move-object v5, v0

    .line 203
    move-wide v14, v8

    .line 204
    move-object v13, v11

    .line 205
    goto/16 :goto_1

    .line 207
    :goto_4
    :try_start_2
    new-instance v12, Landroidx/compose/foundation/text/selection/j4;

    .line 209
    const/16 v17, 0x0

    .line 211
    invoke-direct/range {v12 .. v17}, Landroidx/compose/foundation/text/selection/j4;-><init>(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassification;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 214
    invoke-direct {v1, v12}, Landroidx/compose/foundation/text/selection/h0;->t(Landroidx/compose/foundation/text/selection/j4;)V

    .line 217
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 219
    invoke-interface {v5, v7}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 222
    return-object v0

    .line 223
    :catchall_1
    move-exception v0

    .line 224
    invoke-interface {v5, v7}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 227
    throw v0

    .line 228
    :goto_5
    invoke-interface {v4, v7}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 231
    throw v0
.end method

.method private final p()Landroid/os/LocaleList;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/h0;->d:La1/e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v1, Landroidx/compose/foundation/text/selection/o4;->a:Landroidx/compose/foundation/text/selection/o4;

    .line 7
    invoke-virtual {v1, v0}, Landroidx/compose/foundation/text/selection/o4;->c(La1/e;)Landroid/os/LocaleList;

    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Landroid/os/LocaleList;

    .line 14
    sget-object v1, La1/d;->b:La1/d$a;

    .line 16
    invoke-virtual {v1}, La1/d$a;->a()La1/d;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, La1/d;->b()Ljava/util/Locale;

    .line 23
    move-result-object v1

    .line 24
    filled-new-array {v1}, [Ljava/util/Locale;

    .line 27
    move-result-object v1

    .line 28
    invoke-direct {v0, v1}, Landroid/os/LocaleList;-><init>([Ljava/util/Locale;)V

    .line 31
    return-object v0
.end method

.method private final q()Landroidx/compose/foundation/text/selection/j4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/h0;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/selection/j4;

    .line 9
    return-object v0
.end method

.method private final r(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1

    .line 17
    :cond_1
    new-instance v0, Landroidx/compose/foundation/text/selection/h0$b;

    .line 19
    const/4 v5, 0x0

    .line 20
    move-object v1, p0

    .line 21
    move-object v2, p1

    .line 22
    move-wide v3, p2

    .line 23
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/h0$b;-><init>(Landroidx/compose/foundation/text/selection/h0;Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)V

    .line 26
    invoke-direct {p0, v0, p4}, Landroidx/compose/foundation/text/selection/h0;->s(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method private final s(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroid/view/textclassifier/TextClassifier;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/h0;->a:Lkotlin/coroutines/CoroutineContext;

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/selection/h0$c;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, v2}, Landroidx/compose/foundation/text/selection/h0$c;-><init>(Landroidx/compose/foundation/text/selection/h0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 9
    invoke-static {v0, v1, p2}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method private final t(Landroidx/compose/foundation/text/selection/j4;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/h0;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/CharSequence;JLo0/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lo0/g;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "J",
            "Lo0/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p5}, Landroidx/compose/foundation/text/selection/h0;->r(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 7
    if-ne p1, p2, :cond_0

    .line 9
    return-object p1

    .line 10
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p1
.end method

.method public b(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/selection/h0;->r(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 7
    if-ne p1, p2, :cond_0

    .line 9
    return-object p1

    .line 10
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p1
.end method

.method public c(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/text/t4;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    :goto_0
    const/4 p1, 0x0

    .line 15
    return-object p1

    .line 16
    :cond_1
    new-instance v0, Landroidx/compose/foundation/text/selection/h0$d;

    .line 18
    const/4 v5, 0x0

    .line 19
    move-object v4, p0

    .line 20
    move-object v1, p1

    .line 21
    move-wide v2, p2

    .line 22
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/h0$d;-><init>(Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/selection/h0;Lkotlin/coroutines/Continuation;)V

    .line 25
    invoke-direct {p0, v0, p4}, Landroidx/compose/foundation/text/selection/h0;->s(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final n(Lz/a;Ljava/lang/CharSequence;JLkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lz/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz/a;",
            "Ljava/lang/CharSequence;",
            "J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lz/a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p2, p3, p4}, Landroidx/compose/foundation/text/selection/h0;->u(Ljava/lang/CharSequence;J)Landroid/view/textclassifier/TextClassification;

    .line 4
    move-result-object p2

    .line 5
    if-nez p2, :cond_0

    .line 7
    invoke-interface {p5, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-static {p2}, Landroidx/compose/foundation/text/contextmenu/internal/a1;->a(Landroid/view/textclassifier/TextClassification;)Ljava/util/List;

    .line 14
    move-result-object p3

    .line 15
    check-cast p3, Ljava/util/Collection;

    .line 17
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 20
    move-result p3

    .line 21
    const/4 p4, 0x0

    .line 22
    if-nez p3, :cond_1

    .line 24
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/h0;->h:Ljava/lang/Object;

    .line 26
    invoke-static {p1, p3, p2, p4}, Lz/c;->c(Lz/a;Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    sget-object p3, Landroidx/compose/foundation/text/selection/o4;->a:Landroidx/compose/foundation/text/selection/o4;

    .line 32
    invoke-virtual {p3, p2}, Landroidx/compose/foundation/text/selection/o4;->b(Landroid/view/textclassifier/TextClassification;)Z

    .line 35
    move-result p3

    .line 36
    if-eqz p3, :cond_2

    .line 38
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/h0;->h:Ljava/lang/Object;

    .line 40
    const/4 v0, -0x1

    .line 41
    invoke-static {p1, p3, p2, v0}, Lz/c;->c(Lz/a;Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V

    .line 44
    :cond_2
    :goto_0
    invoke-interface {p5, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    invoke-static {p2}, Landroidx/compose/foundation/text/contextmenu/internal/a1;->a(Landroid/view/textclassifier/TextClassification;)Ljava/util/List;

    .line 50
    move-result-object p3

    .line 51
    move-object p5, p3

    .line 52
    check-cast p5, Ljava/util/Collection;

    .line 54
    invoke-interface {p5}, Ljava/util/Collection;->size()I

    .line 57
    move-result p5

    .line 58
    :goto_1
    if-ge p4, p5, :cond_4

    .line 60
    invoke-interface {p3, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/app/RemoteAction;

    .line 66
    if-lez p4, :cond_3

    .line 68
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/h0;->h:Ljava/lang/Object;

    .line 70
    invoke-static {p1, v0, p2, p4}, Lz/c;->c(Lz/a;Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V

    .line 73
    :cond_3
    add-int/lit8 p4, p4, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    return-void
.end method

.method public final u(Ljava/lang/CharSequence;J)Landroid/view/textclassifier/TextClassification;
    .locals 3
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/h0;->e:Lkotlinx/coroutines/sync/a;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/sync/a$a;->c(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;ILjava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-object v1

    .line 12
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/h0;->q()Landroidx/compose/foundation/text/selection/j4;

    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-static {v0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/s0;->e(Landroidx/compose/foundation/text/selection/j4;Ljava/lang/CharSequence;J)Z

    .line 21
    move-result p1

    .line 22
    if-ne p1, v2, :cond_1

    .line 24
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/j4;->h()Landroid/view/textclassifier/TextClassification;

    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-object p1, v1

    .line 30
    :goto_0
    iget-object p2, p0, Landroidx/compose/foundation/text/selection/h0;->e:Lkotlinx/coroutines/sync/a;

    .line 32
    invoke-static {p2, v1, v2, v1}, Lkotlinx/coroutines/sync/a$a;->d(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 35
    return-object p1
.end method
