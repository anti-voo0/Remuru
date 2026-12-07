.class final Landroidx/work/impl/utils/d$c;
.super Lkotlin/jvm/internal/Lambda;
.source "CancelWorkRunnable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/utils/d;->g(Ljava/lang/String;Landroidx/work/impl/c1;)Landroidx/work/j0;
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
        "d",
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
.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Landroidx/work/impl/c1;


# direct methods
.method constructor <init>(Ljava/lang/String;Landroidx/work/impl/c1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/utils/d$c;->b:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/utils/d$c;->c:Landroidx/work/impl/c1;

    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/d$c;->b:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/utils/d$c;->c:Landroidx/work/impl/c1;

    .line 5
    invoke-static {v0, v1}, Landroidx/work/impl/utils/d;->h(Ljava/lang/String;Landroidx/work/impl/c1;)V

    .line 8
    iget-object v0, p0, Landroidx/work/impl/utils/d$c;->c:Landroidx/work/impl/c1;

    .line 10
    invoke-static {v0}, Landroidx/work/impl/utils/d;->c(Landroidx/work/impl/c1;)V

    .line 13
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/utils/d$c;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
