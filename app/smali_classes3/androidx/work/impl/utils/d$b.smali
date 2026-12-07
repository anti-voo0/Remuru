.class final Landroidx/work/impl/utils/d$b;
.super Lkotlin/jvm/internal/Lambda;
.source "CancelWorkRunnable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/utils/d;->f(Ljava/util/UUID;Landroidx/work/impl/c1;)Landroidx/work/j0;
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

.field final synthetic c:Ljava/util/UUID;


# direct methods
.method constructor <init>(Landroidx/work/impl/c1;Ljava/util/UUID;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/utils/d$b;->b:Landroidx/work/impl/c1;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/utils/d$b;->c:Ljava/util/UUID;

    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method

.method public static synthetic d(Landroidx/work/impl/c1;Ljava/util/UUID;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/work/impl/utils/d$b;->h(Landroidx/work/impl/c1;Ljava/util/UUID;)V

    .line 4
    return-void
.end method

.method private static final h(Landroidx/work/impl/c1;Ljava/util/UUID;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "id.toString()"

    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-static {p0, p1}, Landroidx/work/impl/utils/d;->b(Landroidx/work/impl/c1;Ljava/lang/String;)V

    .line 13
    return-void
.end method


# virtual methods
.method public final e()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/d$b;->b:Landroidx/work/impl/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "workManagerImpl.workDatabase"

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    iget-object v1, p0, Landroidx/work/impl/utils/d$b;->b:Landroidx/work/impl/c1;

    .line 14
    iget-object v2, p0, Landroidx/work/impl/utils/d$b;->c:Ljava/util/UUID;

    .line 16
    new-instance v3, Landroidx/work/impl/utils/e;

    .line 18
    invoke-direct {v3, v1, v2}, Landroidx/work/impl/utils/e;-><init>(Landroidx/work/impl/c1;Ljava/util/UUID;)V

    .line 21
    invoke-virtual {v0, v3}, Landroidx/room/u1;->j0(Ljava/lang/Runnable;)V

    .line 24
    iget-object v0, p0, Landroidx/work/impl/utils/d$b;->b:Landroidx/work/impl/c1;

    .line 26
    invoke-static {v0}, Landroidx/work/impl/utils/d;->c(Landroidx/work/impl/c1;)V

    .line 29
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/utils/d$b;->e()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
