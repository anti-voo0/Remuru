.class final Landroidx/work/impl/constraints/controllers/a$a$a;
.super Lkotlin/jvm/internal/Lambda;
.source "ContraintControllers.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/constraints/controllers/a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "T",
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
.field final synthetic b:Landroidx/work/impl/constraints/controllers/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/work/impl/constraints/controllers/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/work/impl/constraints/controllers/a$a$b;


# direct methods
.method constructor <init>(Landroidx/work/impl/constraints/controllers/a;Landroidx/work/impl/constraints/controllers/a$a$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/constraints/controllers/a<",
            "TT;>;",
            "Landroidx/work/impl/constraints/controllers/a$a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/constraints/controllers/a$a$a;->b:Landroidx/work/impl/constraints/controllers/a;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/constraints/controllers/a$a$a;->c:Landroidx/work/impl/constraints/controllers/a$a$b;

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
    iget-object v0, p0, Landroidx/work/impl/constraints/controllers/a$a$a;->b:Landroidx/work/impl/constraints/controllers/a;

    .line 3
    invoke-static {v0}, Landroidx/work/impl/constraints/controllers/a;->d(Landroidx/work/impl/constraints/controllers/a;)Landroidx/work/impl/constraints/trackers/g;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/work/impl/constraints/controllers/a$a$a;->c:Landroidx/work/impl/constraints/controllers/a$a$b;

    .line 9
    invoke-virtual {v0, v1}, Landroidx/work/impl/constraints/trackers/g;->g(Landroidx/work/impl/constraints/a;)V

    .line 12
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/constraints/controllers/a$a$a;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
