.class final Landroidx/compose/animation/t1$a;
.super Lkotlin/jvm/internal/Lambda;
.source "SharedContentNode.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/t1;->oc(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;)Landroidx/compose/ui/layout/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/layout/t2$a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "d",
        "(Landroidx/compose/ui/layout/t2$a;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/t1;

.field final synthetic c:Landroidx/compose/ui/layout/t2;


# direct methods
.method constructor <init>(Landroidx/compose/animation/t1;Landroidx/compose/ui/layout/t2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/t1$a;->b:Landroidx/compose/animation/t1;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/t1$a;->c:Landroidx/compose/ui/layout/t2;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/t2$a;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t1$a;->b:Landroidx/compose/animation/t1;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/compose/animation/t1;->nc(Landroidx/compose/animation/t1;Z)V

    .line 7
    iget-object v0, p0, Landroidx/compose/animation/t1$a;->b:Landroidx/compose/animation/t1;

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1}, Landroidx/compose/animation/t1;->mc(Landroidx/compose/animation/t1;Lo0/j;)V

    .line 13
    iget-object v0, p0, Landroidx/compose/animation/t1$a;->b:Landroidx/compose/animation/t1;

    .line 15
    invoke-static {v0}, Landroidx/compose/animation/t1;->kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->m()Landroidx/compose/animation/g2$a;

    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Landroidx/compose/animation/t1$a;->b:Landroidx/compose/animation/t1;

    .line 25
    invoke-virtual {v1}, Landroidx/compose/animation/t1;->yc()Landroidx/compose/animation/x1;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Landroidx/compose/animation/x1;->u()Z

    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_0

    .line 35
    iget-object v1, p0, Landroidx/compose/animation/t1$a;->c:Landroidx/compose/ui/layout/t2;

    .line 37
    const/4 v3, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    const/4 v2, 0x0

    .line 40
    const/4 v5, 0x4

    .line 41
    const/4 v6, 0x0

    .line 42
    move-object v0, p1

    .line 43
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 46
    return-void

    .line 47
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->d()Z

    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_4

    .line 53
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->e()Landroidx/compose/animation/x2;

    .line 56
    move-result-object v2

    .line 57
    if-eqz v2, :cond_3

    .line 59
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->c()Lo0/j;

    .line 62
    move-result-object v3

    .line 63
    if-eqz v3, :cond_2

    .line 65
    iget-object v0, p0, Landroidx/compose/animation/t1$a;->b:Landroidx/compose/animation/t1;

    .line 67
    invoke-static {v0}, Landroidx/compose/animation/t1;->kc(Landroidx/compose/animation/t1;)Landroidx/compose/animation/w1;

    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->o()Z

    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_1

    .line 81
    iget-object v0, p0, Landroidx/compose/animation/t1$a;->b:Landroidx/compose/animation/t1;

    .line 83
    iget-object v4, p0, Landroidx/compose/animation/t1$a;->c:Landroidx/compose/ui/layout/t2;

    .line 85
    invoke-virtual {v0, p1, v4, v2, v3}, Landroidx/compose/animation/t1;->qc(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/compose/animation/x2;Lo0/j;)V

    .line 88
    return-void

    .line 89
    :cond_1
    iget-object v0, p0, Landroidx/compose/animation/t1$a;->b:Landroidx/compose/animation/t1;

    .line 91
    iget-object v2, p0, Landroidx/compose/animation/t1$a;->c:Landroidx/compose/ui/layout/t2;

    .line 93
    invoke-static {v0, p1, v2, v3}, Landroidx/compose/animation/t1;->ic(Landroidx/compose/animation/t1;Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Lo0/j;)V

    .line 96
    return-void

    .line 97
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 99
    const-string v2, "Match State is configured, but current bounds is null. State = "

    .line 101
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    move-result-object v0

    .line 111
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 113
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 116
    move-result-object v0

    .line 117
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 120
    throw v1

    .line 121
    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 123
    const-string v2, "Match State is configured, but target data is null. State = "

    .line 125
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 128
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 131
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    move-result-object v0

    .line 135
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 137
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 140
    move-result-object v0

    .line 141
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 144
    throw v1

    .line 145
    :cond_4
    iget-object v1, p0, Landroidx/compose/animation/t1$a;->c:Landroidx/compose/ui/layout/t2;

    .line 147
    const/4 v3, 0x0

    .line 148
    const/4 v4, 0x0

    .line 149
    const/4 v2, 0x0

    .line 150
    const/4 v5, 0x4

    .line 151
    const/4 v6, 0x0

    .line 152
    move-object v0, p1

    .line 153
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 156
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/t1$a;->d(Landroidx/compose/ui/layout/t2$a;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
