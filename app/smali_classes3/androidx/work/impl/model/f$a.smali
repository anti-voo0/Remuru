.class Landroidx/work/impl/model/f$a;
.super Landroidx/room/a0;
.source "PreferenceDao_Impl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/model/f;-><init>(Landroidx/room/u1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/a0<",
        "Landroidx/work/impl/model/d;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic d:Landroidx/work/impl/model/f;


# direct methods
.method constructor <init>(Landroidx/work/impl/model/f;Landroidx/room/u1;)V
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
    iput-object p1, p0, Landroidx/work/impl/model/f$a;->d:Landroidx/work/impl/model/f;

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
    const-string v0, "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)"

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
    check-cast p2, Landroidx/work/impl/model/d;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/model/f$a;->u(Lv3/i;Landroidx/work/impl/model/d;)V

    .line 6
    return-void
.end method

.method protected u(Lv3/i;Landroidx/work/impl/model/d;)V
    .locals 4
    .param p1    # Lv3/i;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/model/d;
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
    invoke-virtual {p2}, Landroidx/work/impl/model/d;->e()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {p1, v1, v0}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 9
    invoke-virtual {p2}, Landroidx/work/impl/model/d;->f()Ljava/lang/Long;

    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x2

    .line 14
    if-nez v0, :cond_0

    .line 16
    invoke-interface {p1, v1}, Lv3/f;->M(I)V

    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p2}, Landroidx/work/impl/model/d;->f()Ljava/lang/Long;

    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 27
    move-result-wide v2

    .line 28
    invoke-interface {p1, v1, v2, v3}, Lv3/f;->G(IJ)V

    .line 31
    return-void
.end method
