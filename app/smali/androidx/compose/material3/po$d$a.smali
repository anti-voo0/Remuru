.class final Landroidx/compose/material3/po$d$a;
.super Ljava/lang/Object;
.source "NavigationDrawer.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/po$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/j;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/be;

.field final synthetic b:Z

.field final synthetic c:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic e:Lkotlin/jvm/internal/Ref$FloatRef;


# direct methods
.method constructor <init>(Landroidx/compose/material3/be;ZLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/po$d$a;->a:Landroidx/compose/material3/be;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/po$d$a;->b:Z

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/po$d$a;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/po$d$a;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/po$d$a;->e:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public final a(Landroidx/activity/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/activity/m;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/po$d$a;->a:Landroidx/compose/material3/be;

    .line 3
    sget-object p2, Landroidx/compose/material3/internal/g3;->a:Landroidx/compose/material3/internal/g3;

    .line 5
    invoke-virtual {p1}, Landroidx/activity/m;->b()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p2, v1}, Landroidx/compose/material3/internal/g3;->a(F)F

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p1}, Landroidx/activity/m;->c()I

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 19
    const/4 p1, 0x1

    .line 20
    :goto_0
    move v2, p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    iget-boolean v3, p0, Landroidx/compose/material3/po$d$a;->b:Z

    .line 26
    iget-object p1, p0, Landroidx/compose/material3/po$d$a;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 28
    iget v4, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 30
    iget-object p1, p0, Landroidx/compose/material3/po$d$a;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 32
    iget v5, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 34
    iget-object p1, p0, Landroidx/compose/material3/po$d$a;->e:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 36
    iget v6, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 38
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/material3/be;->h(FZZFFF)V

    .line 41
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/activity/m;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/po$d$a;->a(Landroidx/activity/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
