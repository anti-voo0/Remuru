.class final Landroidx/compose/ui/focus/g1$b;
.super Lkotlin/jvm/internal/Lambda;
.source "OneDimensionalFocusSearch.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/focus/g1;->f(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/layout/j$a;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/layout/j$a;",
        "",
        "d",
        "(Landroidx/compose/ui/layout/j$a;)Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/focus/z0;

.field final synthetic c:Landroidx/compose/ui/focus/z0;

.field final synthetic d:Landroidx/compose/ui/focus/z0;

.field final synthetic e:I

.field final synthetic f:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/z0;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/focus/z0;",
            "Landroidx/compose/ui/focus/z0;",
            "Landroidx/compose/ui/focus/z0;",
            "I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/z0;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/focus/g1$b;->b:Landroidx/compose/ui/focus/z0;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/focus/g1$b;->c:Landroidx/compose/ui/focus/z0;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/focus/g1$b;->d:Landroidx/compose/ui/focus/z0;

    .line 7
    iput p4, p0, Landroidx/compose/ui/focus/g1$b;->e:I

    .line 9
    iput-object p5, p0, Landroidx/compose/ui/focus/g1$b;->f:Lkotlin/jvm/functions/Function1;

    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 15
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/j$a;)Ljava/lang/Boolean;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/g1$b;->b:Landroidx/compose/ui/focus/z0;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/focus/g1$b;->c:Landroidx/compose/ui/focus/z0;

    .line 5
    invoke-static {v1}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 16
    move-result-object v1

    .line 17
    if-eq v0, v1, :cond_0

    .line 19
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    return-object p1

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/focus/g1$b;->c:Landroidx/compose/ui/focus/z0;

    .line 24
    iget-object v1, p0, Landroidx/compose/ui/focus/g1$b;->d:Landroidx/compose/ui/focus/z0;

    .line 26
    iget v2, p0, Landroidx/compose/ui/focus/g1$b;->e:I

    .line 28
    iget-object v3, p0, Landroidx/compose/ui/focus/g1$b;->f:Lkotlin/jvm/functions/Function1;

    .line 30
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/focus/g1;->a(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z

    .line 33
    move-result v0

    .line 34
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    move-result-object v1

    .line 38
    if-nez v0, :cond_2

    .line 40
    invoke-interface {p1}, Landroidx/compose/ui/layout/j$a;->a()Z

    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 p1, 0x0

    .line 48
    return-object p1

    .line 49
    :cond_2
    :goto_0
    return-object v1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/j$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/focus/g1$b;->d(Landroidx/compose/ui/layout/j$a;)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
