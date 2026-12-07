.class final Landroidx/compose/ui/draganddrop/f$f;
.super Lkotlin/jvm/internal/Lambda;
.source "DragAndDropNode.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/draganddrop/f;->qc(Landroidx/compose/ui/draganddrop/i;JLkotlin/jvm/functions/Function0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/draganddrop/f;",
        "Landroidx/compose/ui/node/r2$a$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/compose/ui/draganddrop/f;",
        "currentNode",
        "Landroidx/compose/ui/node/r2$a$a;",
        "d",
        "(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/node/r2$a$a;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:J

.field final synthetic c:Landroidx/compose/ui/layout/j0;

.field final synthetic d:Landroidx/compose/ui/draganddrop/i;

.field final synthetic e:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(JLandroidx/compose/ui/layout/j0;Landroidx/compose/ui/draganddrop/i;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/layout/j0;",
            "Landroidx/compose/ui/draganddrop/i;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/draganddrop/f$f;->b:J

    .line 3
    iput-object p3, p0, Landroidx/compose/ui/draganddrop/f$f;->c:Landroidx/compose/ui/layout/j0;

    .line 5
    iput-object p4, p0, Landroidx/compose/ui/draganddrop/f$f;->d:Landroidx/compose/ui/draganddrop/i;

    .line 7
    iput-object p5, p0, Landroidx/compose/ui/draganddrop/f$f;->e:Lkotlin/jvm/functions/Function0;

    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/node/r2$a$a;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object p1, Landroidx/compose/ui/node/r2$a$a;->SkipSubtreeAndContinueTraversal:Landroidx/compose/ui/node/r2$a$a;

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-static {p1}, Landroidx/compose/ui/draganddrop/f;->ic(Landroidx/compose/ui/draganddrop/f;)Lkotlin/jvm/functions/Function2;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 16
    sget-object p1, Landroidx/compose/ui/node/r2$a$a;->ContinueTraversal:Landroidx/compose/ui/node/r2$a$a;

    .line 18
    return-object p1

    .line 19
    :cond_1
    iget-wide v1, p0, Landroidx/compose/ui/draganddrop/f$f;->b:J

    .line 21
    sget-object v3, Lo0/g;->b:Lo0/g$a;

    .line 23
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Lo0/g;->b()J

    .line 29
    move-result-wide v4

    .line 30
    invoke-static {v1, v2, v4, v5}, Lo0/g;->l(JJ)Z

    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_3

    .line 36
    invoke-static {p1}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->X()Landroidx/compose/ui/layout/j0;

    .line 43
    move-result-object v1

    .line 44
    iget-object v2, p0, Landroidx/compose/ui/draganddrop/f$f;->c:Landroidx/compose/ui/layout/j0;

    .line 46
    iget-wide v3, p0, Landroidx/compose/ui/draganddrop/f$f;->b:J

    .line 48
    check-cast v1, Landroidx/compose/ui/node/m1;

    .line 50
    const/4 v5, 0x1

    .line 51
    invoke-virtual {v1, v2, v3, v4, v5}, Landroidx/compose/ui/node/m1;->S(Landroidx/compose/ui/layout/j0;JZ)J

    .line 54
    move-result-wide v1

    .line 55
    invoke-virtual {p1}, Landroidx/compose/ui/draganddrop/f;->nc()J

    .line 58
    move-result-wide v3

    .line 59
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 62
    move-result-wide v3

    .line 63
    invoke-static {v3, v4}, Lo0/o;->m(J)Lo0/j;

    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1, v1, v2}, Lo0/j;->f(J)Z

    .line 70
    move-result p1

    .line 71
    if-nez p1, :cond_2

    .line 73
    sget-object p1, Landroidx/compose/ui/node/r2$a$a;->ContinueTraversal:Landroidx/compose/ui/node/r2$a$a;

    .line 75
    return-object p1

    .line 76
    :cond_2
    iget-object p1, p0, Landroidx/compose/ui/draganddrop/f$f;->d:Landroidx/compose/ui/draganddrop/i;

    .line 78
    invoke-static {v1, v2}, Lo0/g;->d(J)Lo0/g;

    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v0, p1, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    goto :goto_0

    .line 86
    :cond_3
    iget-object p1, p0, Landroidx/compose/ui/draganddrop/f$f;->d:Landroidx/compose/ui/draganddrop/i;

    .line 88
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    invoke-static {}, Lo0/g;->b()J

    .line 94
    move-result-wide v1

    .line 95
    invoke-static {v1, v2}, Lo0/g;->d(J)Lo0/g;

    .line 98
    move-result-object v1

    .line 99
    invoke-interface {v0, p1, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    :goto_0
    iget-object p1, p0, Landroidx/compose/ui/draganddrop/f$f;->e:Lkotlin/jvm/functions/Function0;

    .line 104
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 107
    move-result-object p1

    .line 108
    check-cast p1, Ljava/lang/Boolean;

    .line 110
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_4

    .line 116
    sget-object p1, Landroidx/compose/ui/node/r2$a$a;->CancelTraversal:Landroidx/compose/ui/node/r2$a$a;

    .line 118
    return-object p1

    .line 119
    :cond_4
    sget-object p1, Landroidx/compose/ui/node/r2$a$a;->ContinueTraversal:Landroidx/compose/ui/node/r2$a$a;

    .line 121
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/draganddrop/f;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/draganddrop/f$f;->d(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/node/r2$a$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
