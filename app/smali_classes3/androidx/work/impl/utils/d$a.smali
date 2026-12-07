.class final Landroidx/work/impl/utils/d$a;
.super Lkotlin/jvm/internal/Lambda;
.source "CancelWorkRunnable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/utils/d;->e(Landroidx/work/impl/c1;)Landroidx/work/j0;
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


# direct methods
.method constructor <init>(Landroidx/work/impl/c1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/utils/d$a;->b:Landroidx/work/impl/c1;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method

.method public static synthetic d(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/c1;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/work/impl/utils/d$a;->h(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/c1;)V

    .line 4
    return-void
.end method

.method private static final h(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/c1;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/work/impl/model/y;->v()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_0

    .line 18
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 24
    check-cast v3, Ljava/lang/String;

    .line 26
    invoke-static {p1, v3}, Landroidx/work/impl/utils/d;->b(Landroidx/work/impl/c1;Ljava/lang/String;)V

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v0, Landroidx/work/impl/utils/h0;

    .line 32
    invoke-direct {v0, p0}, Landroidx/work/impl/utils/h0;-><init>(Landroidx/work/impl/WorkDatabase;)V

    .line 35
    invoke-virtual {p1}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Landroidx/work/c;->a()Landroidx/work/b;

    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0}, Landroidx/work/b;->currentTimeMillis()J

    .line 46
    move-result-wide p0

    .line 47
    invoke-virtual {v0, p0, p1}, Landroidx/work/impl/utils/h0;->g(J)V

    .line 50
    return-void
.end method


# virtual methods
.method public final e()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/d$a;->b:Landroidx/work/impl/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "workManagerImpl.workDatabase"

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    iget-object v1, p0, Landroidx/work/impl/utils/d$a;->b:Landroidx/work/impl/c1;

    .line 14
    new-instance v2, Landroidx/work/impl/utils/c;

    .line 16
    invoke-direct {v2, v0, v1}, Landroidx/work/impl/utils/c;-><init>(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/c1;)V

    .line 19
    invoke-virtual {v0, v2}, Landroidx/room/u1;->j0(Ljava/lang/Runnable;)V

    .line 22
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/utils/d$a;->e()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
