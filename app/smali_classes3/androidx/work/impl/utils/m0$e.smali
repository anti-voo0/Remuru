.class final Landroidx/work/impl/utils/m0$e;
.super Lkotlin/jvm/internal/Lambda;
.source "StatusRunnable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/utils/m0;->e(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/b1;)Lcom/google/common/util/concurrent/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/work/impl/WorkDatabase;",
        "Ljava/util/List<",
        "+",
        "Landroidx/work/z0;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroidx/work/impl/WorkDatabase;",
        "db",
        "",
        "Landroidx/work/z0;",
        "d",
        "(Landroidx/work/impl/WorkDatabase;)Ljava/util/List;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/work/b1;


# direct methods
.method constructor <init>(Landroidx/work/b1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/utils/m0$e;->b:Landroidx/work/b1;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/work/impl/WorkDatabase;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/WorkDatabase;",
            ")",
            "Ljava/util/List<",
            "Landroidx/work/z0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "db"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/work/impl/model/x;->B:Li/a;

    .line 8
    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->u0()Landroidx/work/impl/model/g;

    .line 11
    move-result-object p1

    .line 12
    iget-object v1, p0, Landroidx/work/impl/utils/m0$e;->b:Landroidx/work/b1;

    .line 14
    invoke-static {v1}, Landroidx/work/impl/utils/k0;->b(Landroidx/work/b1;)Lv3/g;

    .line 17
    move-result-object v1

    .line 18
    invoke-interface {p1, v1}, Landroidx/work/impl/model/g;->c(Lv3/g;)Ljava/util/List;

    .line 21
    move-result-object p1

    .line 22
    invoke-interface {v0, p1}, Li/a;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    const-string v0, "WORK_INFO_MAPPER.apply(d\u2026(querySpec.toRawQuery()))"

    .line 28
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    check-cast p1, Ljava/util/List;

    .line 33
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/work/impl/WorkDatabase;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/work/impl/utils/m0$e;->d(Landroidx/work/impl/WorkDatabase;)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
