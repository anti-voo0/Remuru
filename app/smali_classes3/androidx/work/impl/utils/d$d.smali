.class final Landroidx/work/impl/utils/d$d;
.super Lkotlin/jvm/internal/Lambda;
.source "CancelWorkRunnable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/utils/d;->j(Ljava/lang/String;Landroidx/work/impl/c1;)Landroidx/work/j0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "e",
        "()V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/work/impl/c1;

.field final synthetic c:Ljava/lang/String;


# direct methods
.method constructor <init>(Landroidx/work/impl/c1;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/utils/d$d;->b:Landroidx/work/impl/c1;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/utils/d$d;->c:Ljava/lang/String;

    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method

.method public static synthetic d(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Landroidx/work/impl/c1;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/work/impl/utils/d$d;->h(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Landroidx/work/impl/c1;)V

    .line 4
    return-void
.end method

.method private static final h(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Landroidx/work/impl/c1;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Landroidx/work/impl/model/y;->l(Ljava/lang/String;)Ljava/util/List;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/util/ArrayList;

    .line 11
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result p1

    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-ge v0, p1, :cond_0

    .line 18
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 24
    check-cast v1, Ljava/lang/String;

    .line 26
    invoke-static {p2, v1}, Landroidx/work/impl/utils/d;->b(Landroidx/work/impl/c1;Ljava/lang/String;)V

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method


# virtual methods
.method public final e()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/d$d;->b:Landroidx/work/impl/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "workManagerImpl.workDatabase"

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    iget-object v1, p0, Landroidx/work/impl/utils/d$d;->c:Ljava/lang/String;

    .line 14
    iget-object v2, p0, Landroidx/work/impl/utils/d$d;->b:Landroidx/work/impl/c1;

    .line 16
    new-instance v3, Landroidx/work/impl/utils/f;

    .line 18
    invoke-direct {v3, v0, v1, v2}, Landroidx/work/impl/utils/f;-><init>(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Landroidx/work/impl/c1;)V

    .line 21
    invoke-virtual {v0, v3}, Landroidx/room/u1;->j0(Ljava/lang/Runnable;)V

    .line 24
    iget-object v0, p0, Landroidx/work/impl/utils/d$d;->b:Landroidx/work/impl/c1;

    .line 26
    invoke-static {v0}, Landroidx/work/impl/utils/d;->c(Landroidx/work/impl/c1;)V

    .line 29
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/utils/d$d;->e()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
