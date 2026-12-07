.class Landroidx/work/impl/model/v$a;
.super Landroidx/room/a0;
.source "WorkProgressDao_Impl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/model/v;-><init>(Landroidx/room/u1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/a0<",
        "Landroidx/work/impl/model/t;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic d:Landroidx/work/impl/model/v;


# direct methods
.method constructor <init>(Landroidx/work/impl/model/v;Landroidx/room/u1;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            "this$0",
            "database"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/model/v$a;->d:Landroidx/work/impl/model/v;

    .line 3
    invoke-direct {p0, p2}, Landroidx/room/a0;-><init>(Landroidx/room/u1;)V

    .line 6
    return-void
.end method


# virtual methods
.method protected e()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)"

    .line 3
    return-object v0
.end method

.method protected bridge synthetic j(Lv3/i;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Lv3/i;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x1010
        }
        names = {
            "statement",
            "entity"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Landroidx/work/impl/model/t;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/model/v$a;->u(Lv3/i;Landroidx/work/impl/model/t;)V

    .line 6
    return-void
.end method

.method protected u(Lv3/i;Landroidx/work/impl/model/t;)V
    .locals 2
    .param p1    # Lv3/i;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/model/t;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "statement",
            "entity"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/work/impl/model/t;->b()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {p1, v1, v0}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 9
    invoke-virtual {p2}, Landroidx/work/impl/model/t;->a()Landroidx/work/g;

    .line 12
    move-result-object p2

    .line 13
    invoke-static {p2}, Landroidx/work/g;->y(Landroidx/work/g;)[B

    .line 16
    move-result-object p2

    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-interface {p1, v0, p2}, Lv3/f;->J(I[B)V

    .line 21
    return-void
.end method
