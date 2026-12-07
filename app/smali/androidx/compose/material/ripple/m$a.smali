.class final Landroidx/compose/material/ripple/m$a;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "RippleAnimation.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/ripple/m;->f(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material.ripple.RippleAnimation"
    f = "RippleAnimation.kt"
    i = {}
    l = {
        0x4d,
        0x4f,
        0x50
    }
    m = "animate"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field synthetic a:Ljava/lang/Object;

.field final synthetic b:Landroidx/compose/material/ripple/m;

.field c:I


# direct methods
.method constructor <init>(Landroidx/compose/material/ripple/m;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/ripple/m;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material/ripple/m$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/ripple/m$a;->b:Landroidx/compose/material/ripple/m;

    .line 3
    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/ripple/m$a;->a:Ljava/lang/Object;

    .line 3
    iget p1, p0, Landroidx/compose/material/ripple/m$a;->c:I

    .line 5
    const/high16 v0, -0x80000000

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Landroidx/compose/material/ripple/m$a;->c:I

    .line 10
    iget-object p1, p0, Landroidx/compose/material/ripple/m$a;->b:Landroidx/compose/material/ripple/m;

    .line 12
    invoke-virtual {p1, p0}, Landroidx/compose/material/ripple/m;->f(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
