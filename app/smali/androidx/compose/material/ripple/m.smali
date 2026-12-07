.class public final Landroidx/compose/material/ripple/m;
.super Ljava/lang/Object;
.source "RippleAnimation.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRippleAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,182:1\n85#2:183\n117#2,2:184\n85#2:186\n117#2,2:187\n225#3,8:189\n272#3,14:197\n*S KotlinDebug\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimation\n*L\n73#1:183\n73#1:184,2\n74#1:186\n74#1:187,2\n150#1:189,8\n150#1:197,14\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0001\u0018\u00002\u00020\u0001B!\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0082@\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\r\u001a\u00020\nH\u0082@\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u0010\u0010\u000e\u001a\u00020\nH\u0086@\u00a2\u0006\u0004\u0008\u000e\u0010\u000cJ\r\u0010\u000f\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\n*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\u0017R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010#R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010#R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010#R\u001a\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\n0\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010(R+\u00100\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00068B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010+\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010/R+\u00103\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00068B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00081\u0010+\u001a\u0004\u00081\u0010-\"\u0004\u00082\u0010/\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/material/ripple/m;",
        "",
        "Lo0/g;",
        "origin",
        "",
        "radius",
        "",
        "bounded",
        "<init>",
        "(Lo0/g;FZLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "h",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "i",
        "f",
        "j",
        "()V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "g",
        "(Landroidx/compose/ui/graphics/drawscope/f;J)V",
        "a",
        "Lo0/g;",
        "b",
        "F",
        "c",
        "Z",
        "d",
        "Ljava/lang/Float;",
        "startRadius",
        "e",
        "targetCenter",
        "Landroidx/compose/animation/core/c;",
        "Landroidx/compose/animation/core/r;",
        "Landroidx/compose/animation/core/c;",
        "animatedAlpha",
        "animatedRadiusPercent",
        "animatedCenterPercent",
        "Lkotlinx/coroutines/x;",
        "Lkotlinx/coroutines/x;",
        "finishSignalDeferred",
        "<set-?>",
        "Landroidx/compose/runtime/e5;",
        "l",
        "()Z",
        "n",
        "(Z)V",
        "finishedFadingIn",
        "k",
        "m",
        "finishRequested",
        "material-ripple"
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
        "SMAP\nRippleAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,182:1\n85#2:183\n117#2,2:184\n85#2:186\n117#2,2:187\n225#3,8:189\n272#3,14:197\n*S KotlinDebug\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimation\n*L\n73#1:183\n73#1:184,2\n74#1:186\n74#1:187,2\n150#1:189,8\n150#1:197,14\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I = 0x8


# instance fields
.field private a:Lo0/g;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final b:F

.field private final c:Z

.field private d:Ljava/lang/Float;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Lo0/g;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Lkotlinx/coroutines/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/x<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/runtime/e5;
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

.method private constructor <init>(Lo0/g;FZ)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/material/ripple/m;->a:Lo0/g;

    .line 4
    iput p2, p0, Landroidx/compose/material/ripple/m;->b:F

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material/ripple/m;->c:Z

    const/4 p1, 0x0

    const/4 p2, 0x2

    const/4 p3, 0x0

    .line 6
    invoke-static {p1, p1, p2, p3}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material/ripple/m;->f:Landroidx/compose/animation/core/c;

    .line 7
    invoke-static {p1, p1, p2, p3}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material/ripple/m;->g:Landroidx/compose/animation/core/c;

    .line 8
    invoke-static {p1, p1, p2, p3}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material/ripple/m;->h:Landroidx/compose/animation/core/c;

    .line 9
    invoke-static {p3}, Lkotlinx/coroutines/z;->b(Lkotlinx/coroutines/m2;)Lkotlinx/coroutines/x;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material/ripple/m;->i:Lkotlinx/coroutines/x;

    .line 10
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, p3, p2, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material/ripple/m;->j:Landroidx/compose/runtime/e5;

    .line 11
    invoke-static {p1, p3, p2, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material/ripple/m;->k:Landroidx/compose/runtime/e5;

    return-void
.end method

.method public synthetic constructor <init>(Lo0/g;FZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/material/ripple/m;-><init>(Lo0/g;FZ)V

    return-void
.end method

.method public static final synthetic a(Landroidx/compose/material/ripple/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material/ripple/m;->h(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/material/ripple/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material/ripple/m;->i(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/material/ripple/m;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material/ripple/m;->f:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/material/ripple/m;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material/ripple/m;->h:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/material/ripple/m;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material/ripple/m;->g:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method private final h(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/ripple/m$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/compose/material/ripple/m$b;-><init>(Landroidx/compose/material/ripple/m;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {v0, p1}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    if-ne p1, v0, :cond_0

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p1
.end method

.method private final i(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/ripple/m$c;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/compose/material/ripple/m$c;-><init>(Landroidx/compose/material/ripple/m;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {v0, p1}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    if-ne p1, v0, :cond_0

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p1
.end method

.method private final k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/m;->k:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method private final l()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/m;->j:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method private final m(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/m;->k:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final n(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/m;->j:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method


# virtual methods
.method public final f(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    instance-of v0, p1, Landroidx/compose/material/ripple/m$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/material/ripple/m$a;

    .line 8
    iget v1, v0, Landroidx/compose/material/ripple/m$a;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material/ripple/m$a;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/material/ripple/m$a;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/material/ripple/m$a;-><init>(Landroidx/compose/material/ripple/m;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/material/ripple/m$a;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/material/ripple/m$a;->c:I

    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 36
    if-eq v2, v5, :cond_3

    .line 38
    if-eq v2, v4, :cond_2

    .line 40
    if-ne v2, v3, :cond_1

    .line 42
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 45
    goto :goto_4

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p1

    .line 54
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 61
    goto :goto_1

    .line 62
    :cond_4
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 65
    iput v5, v0, Landroidx/compose/material/ripple/m$a;->c:I

    .line 67
    invoke-direct {p0, v0}, Landroidx/compose/material/ripple/m;->h(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_5

    .line 73
    goto :goto_3

    .line 74
    :cond_5
    :goto_1
    invoke-direct {p0, v5}, Landroidx/compose/material/ripple/m;->n(Z)V

    .line 77
    iget-object p1, p0, Landroidx/compose/material/ripple/m;->i:Lkotlinx/coroutines/x;

    .line 79
    iput v4, v0, Landroidx/compose/material/ripple/m$a;->c:I

    .line 81
    invoke-interface {p1, v0}, Lkotlinx/coroutines/z0;->f(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v1, :cond_6

    .line 87
    goto :goto_3

    .line 88
    :cond_6
    :goto_2
    iput v3, v0, Landroidx/compose/material/ripple/m$a;->c:I

    .line 90
    invoke-direct {p0, v0}, Landroidx/compose/material/ripple/m;->i(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    move-result-object p1

    .line 94
    if-ne p1, v1, :cond_7

    .line 96
    :goto_3
    return-object v1

    .line 97
    :cond_7
    :goto_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    return-object p1
.end method

.method public final g(Landroidx/compose/ui/graphics/drawscope/f;J)V
    .locals 19
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Landroidx/compose/material/ripple/m;->d:Ljava/lang/Float;

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 10
    move-result-wide v2

    .line 11
    invoke-static {v2, v3}, Landroidx/compose/material/ripple/n;->b(J)F

    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, v1, Landroidx/compose/material/ripple/m;->d:Ljava/lang/Float;

    .line 21
    :cond_0
    iget-object v0, v1, Landroidx/compose/material/ripple/m;->a:Lo0/g;

    .line 23
    if-nez v0, :cond_1

    .line 25
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 28
    move-result-wide v2

    .line 29
    invoke-static {v2, v3}, Lo0/g;->d(J)Lo0/g;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, v1, Landroidx/compose/material/ripple/m;->a:Lo0/g;

    .line 35
    :cond_1
    iget-object v0, v1, Landroidx/compose/material/ripple/m;->e:Lo0/g;

    .line 37
    if-nez v0, :cond_2

    .line 39
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 42
    move-result-wide v2

    .line 43
    invoke-static {v2, v3}, Lo0/n;->t(J)F

    .line 46
    move-result v0

    .line 47
    const/high16 v2, 0x40000000    # 2.0f

    .line 49
    div-float/2addr v0, v2

    .line 50
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 53
    move-result-wide v3

    .line 54
    invoke-static {v3, v4}, Lo0/n;->m(J)F

    .line 57
    move-result v3

    .line 58
    div-float/2addr v3, v2

    .line 59
    invoke-static {v0, v3}, Lo0/h;->a(FF)J

    .line 62
    move-result-wide v2

    .line 63
    invoke-static {v2, v3}, Lo0/g;->d(J)Lo0/g;

    .line 66
    move-result-object v0

    .line 67
    iput-object v0, v1, Landroidx/compose/material/ripple/m;->e:Lo0/g;

    .line 69
    :cond_2
    invoke-direct {v1}, Landroidx/compose/material/ripple/m;->k()Z

    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_3

    .line 75
    invoke-direct {v1}, Landroidx/compose/material/ripple/m;->l()Z

    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_3

    .line 81
    const/high16 v0, 0x3f800000    # 1.0f

    .line 83
    goto :goto_0

    .line 84
    :cond_3
    iget-object v0, v1, Landroidx/compose/material/ripple/m;->f:Landroidx/compose/animation/core/c;

    .line 86
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Ljava/lang/Number;

    .line 92
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 95
    move-result v0

    .line 96
    :goto_0
    iget-object v2, v1, Landroidx/compose/material/ripple/m;->d:Ljava/lang/Float;

    .line 98
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 101
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 104
    move-result v2

    .line 105
    iget v3, v1, Landroidx/compose/material/ripple/m;->b:F

    .line 107
    iget-object v4, v1, Landroidx/compose/material/ripple/m;->g:Landroidx/compose/animation/core/c;

    .line 109
    invoke-virtual {v4}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 112
    move-result-object v4

    .line 113
    check-cast v4, Ljava/lang/Number;

    .line 115
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 118
    move-result v4

    .line 119
    invoke-static {v2, v3, v4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 122
    move-result v8

    .line 123
    iget-object v2, v1, Landroidx/compose/material/ripple/m;->a:Lo0/g;

    .line 125
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 128
    invoke-virtual {v2}, Lo0/g;->B()J

    .line 131
    move-result-wide v2

    .line 132
    invoke-static {v2, v3}, Lo0/g;->q(J)F

    .line 135
    move-result v2

    .line 136
    iget-object v3, v1, Landroidx/compose/material/ripple/m;->e:Lo0/g;

    .line 138
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 141
    invoke-virtual {v3}, Lo0/g;->B()J

    .line 144
    move-result-wide v3

    .line 145
    invoke-static {v3, v4}, Lo0/g;->q(J)F

    .line 148
    move-result v3

    .line 149
    iget-object v4, v1, Landroidx/compose/material/ripple/m;->h:Landroidx/compose/animation/core/c;

    .line 151
    invoke-virtual {v4}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 154
    move-result-object v4

    .line 155
    check-cast v4, Ljava/lang/Number;

    .line 157
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 160
    move-result v4

    .line 161
    invoke-static {v2, v3, v4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 164
    move-result v2

    .line 165
    iget-object v3, v1, Landroidx/compose/material/ripple/m;->a:Lo0/g;

    .line 167
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 170
    invoke-virtual {v3}, Lo0/g;->B()J

    .line 173
    move-result-wide v3

    .line 174
    invoke-static {v3, v4}, Lo0/g;->s(J)F

    .line 177
    move-result v3

    .line 178
    iget-object v4, v1, Landroidx/compose/material/ripple/m;->e:Lo0/g;

    .line 180
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 183
    invoke-virtual {v4}, Lo0/g;->B()J

    .line 186
    move-result-wide v4

    .line 187
    invoke-static {v4, v5}, Lo0/g;->s(J)F

    .line 190
    move-result v4

    .line 191
    iget-object v5, v1, Landroidx/compose/material/ripple/m;->h:Landroidx/compose/animation/core/c;

    .line 193
    invoke-virtual {v5}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 196
    move-result-object v5

    .line 197
    check-cast v5, Ljava/lang/Number;

    .line 199
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 202
    move-result v5

    .line 203
    invoke-static {v3, v4, v5}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 206
    move-result v3

    .line 207
    invoke-static {v2, v3}, Lo0/h;->a(FF)J

    .line 210
    move-result-wide v9

    .line 211
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 214
    move-result v2

    .line 215
    mul-float v13, v2, v0

    .line 217
    const/4 v15, 0x0

    .line 218
    const/16 v16, 0x0

    .line 220
    const/4 v14, 0x0

    .line 221
    const/16 v17, 0xe

    .line 223
    const/16 v18, 0x0

    .line 225
    move-wide/from16 v11, p2

    .line 227
    invoke-static/range {v11 .. v18}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 230
    move-result-wide v6

    .line 231
    iget-boolean v0, v1, Landroidx/compose/material/ripple/m;->c:Z

    .line 233
    if-eqz v0, :cond_4

    .line 235
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 238
    move-result-wide v2

    .line 239
    invoke-static {v2, v3}, Lo0/n;->t(J)F

    .line 242
    move-result v14

    .line 243
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 246
    move-result-wide v2

    .line 247
    invoke-static {v2, v3}, Lo0/n;->m(J)F

    .line 250
    move-result v15

    .line 251
    sget-object v0, Landroidx/compose/ui/graphics/g2;->b:Landroidx/compose/ui/graphics/g2$a;

    .line 253
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    invoke-static {}, Landroidx/compose/ui/graphics/g2;->b()I

    .line 259
    move-result v16

    .line 260
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 263
    move-result-object v2

    .line 264
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 267
    move-result-wide v3

    .line 268
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 271
    move-result-object v0

    .line 272
    invoke-interface {v0}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 275
    :try_start_0
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 278
    move-result-object v11

    .line 279
    const/4 v12, 0x0

    .line 280
    const/4 v13, 0x0

    .line 281
    invoke-interface/range {v11 .. v16}, Landroidx/compose/ui/graphics/drawscope/j;->b(FFFFI)V

    .line 284
    const/4 v13, 0x0

    .line 285
    const/4 v14, 0x0

    .line 286
    const/16 v15, 0x78

    .line 288
    const/16 v16, 0x0

    .line 290
    const/4 v11, 0x0

    .line 291
    const/4 v12, 0x0

    .line 292
    move-object/from16 v5, p1

    .line 294
    invoke-static/range {v5 .. v16}, Landroidx/compose/ui/graphics/drawscope/f;->X5(Landroidx/compose/ui/graphics/drawscope/f;JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 297
    invoke-static {v2, v3, v4}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 300
    return-void

    .line 301
    :catchall_0
    move-exception v0

    .line 302
    invoke-static {v2, v3, v4}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 305
    throw v0

    .line 306
    :cond_4
    const/4 v13, 0x0

    .line 307
    const/4 v14, 0x0

    .line 308
    const/4 v11, 0x0

    .line 309
    const/4 v12, 0x0

    .line 310
    const/16 v15, 0x78

    .line 312
    const/16 v16, 0x0

    .line 314
    move-object/from16 v5, p1

    .line 316
    invoke-static/range {v5 .. v16}, Landroidx/compose/ui/graphics/drawscope/f;->X5(Landroidx/compose/ui/graphics/drawscope/f;JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 319
    return-void
.end method

.method public final j()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/material/ripple/m;->m(Z)V

    .line 5
    iget-object v0, p0, Landroidx/compose/material/ripple/m;->i:Lkotlinx/coroutines/x;

    .line 7
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-interface {v0, v1}, Lkotlinx/coroutines/x;->h(Ljava/lang/Object;)Z

    .line 12
    return-void
.end method
