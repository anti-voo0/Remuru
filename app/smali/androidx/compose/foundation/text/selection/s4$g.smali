.class public final Landroidx/compose/foundation/text/selection/s4$g;
.super Ljava/lang/Object;
.source "TextFieldSelectionManager.kt"

# interfaces
.implements Landroidx/compose/foundation/text/r6;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/s4;->x0(Z)Landroidx/compose/foundation/text/r6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000c\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0008J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0008\u00a8\u0006\u0012"
    }
    d2 = {
        "androidx/compose/foundation/text/selection/s4$g",
        "Landroidx/compose/foundation/text/r6;",
        "Lo0/g;",
        "point",
        "",
        "a",
        "(J)V",
        "d",
        "()V",
        "startPoint",
        "Landroidx/compose/foundation/text/selection/c1;",
        "selectionAdjustment",
        "c",
        "(JLandroidx/compose/foundation/text/selection/c1;)V",
        "delta",
        "b",
        "onStop",
        "onCancel",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/text/selection/s4;

.field final synthetic b:Z


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/s4;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/foundation/text/selection/s4$g;->b:Z

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    iget-boolean p2, p0, Landroidx/compose/foundation/text/selection/s4$g;->b:Z

    .line 5
    if-eqz p2, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/foundation/text/m4;->SelectionStart:Landroidx/compose/foundation/text/m4;

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object p2, Landroidx/compose/foundation/text/m4;->SelectionEnd:Landroidx/compose/foundation/text/m4;

    .line 12
    :goto_0
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->q(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/m4;)V

    .line 15
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 17
    iget-boolean p2, p0, Landroidx/compose/foundation/text/selection/s4$g;->b:Z

    .line 19
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->b0(Z)J

    .line 22
    move-result-wide p1

    .line 23
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/d2;->a(J)J

    .line 26
    move-result-wide p1

    .line 27
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_3

    .line 35
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 38
    move-result-object v0

    .line 39
    if-nez v0, :cond_1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/text/r8;->n(J)J

    .line 45
    move-result-wide p1

    .line 46
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 48
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/selection/s4;->n(Landroidx/compose/foundation/text/selection/s4;J)V

    .line 51
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 53
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 56
    move-result-object p1

    .line 57
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 60
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 62
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 64
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    invoke-static {}, Lo0/g;->c()J

    .line 70
    move-result-wide v0

    .line 71
    invoke-static {p1, v0, v1}, Landroidx/compose/foundation/text/selection/s4;->p(Landroidx/compose/foundation/text/selection/s4;J)V

    .line 74
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 76
    const/4 p2, -0x1

    .line 77
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->s(Landroidx/compose/foundation/text/selection/s4;I)V

    .line 80
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 82
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 85
    move-result-object p1

    .line 86
    if-eqz p1, :cond_2

    .line 88
    const/4 p2, 0x1

    .line 89
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/s5;->N(Z)V

    .line 92
    :cond_2
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 94
    const/4 p2, 0x0

    .line 95
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->t(Landroidx/compose/foundation/text/selection/s4;Z)V

    .line 98
    :cond_3
    :goto_1
    return-void
.end method

.method public b(J)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/s4;->i(Landroidx/compose/foundation/text/selection/s4;)J

    .line 6
    move-result-wide v1

    .line 7
    invoke-static {v1, v2, p1, p2}, Lo0/g;->w(JJ)J

    .line 10
    move-result-wide p1

    .line 11
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/selection/s4;->p(Landroidx/compose/foundation/text/selection/s4;J)V

    .line 14
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 16
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s4;->g(Landroidx/compose/foundation/text/selection/s4;)J

    .line 19
    move-result-wide v0

    .line 20
    iget-object p2, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 22
    invoke-static {p2}, Landroidx/compose/foundation/text/selection/s4;->i(Landroidx/compose/foundation/text/selection/s4;)J

    .line 25
    move-result-wide v2

    .line 26
    invoke-static {v0, v1, v2, v3}, Lo0/g;->w(JJ)J

    .line 29
    move-result-wide v0

    .line 30
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 33
    move-result-object p2

    .line 34
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 37
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 39
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 42
    move-result-object v1

    .line 43
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 45
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->U()Lo0/g;

    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 52
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 55
    move-result-wide v2

    .line 56
    iget-boolean v5, p0, Landroidx/compose/foundation/text/selection/s4$g;->b:Z

    .line 58
    sget-object p1, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 60
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/c1$a;->l()Landroidx/compose/foundation/text/selection/c1;

    .line 63
    move-result-object v6

    .line 64
    sget-object p1, Lq0/b;->b:Lq0/b$a;

    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    sget-object p1, Lq0/d;->a:Lq0/d;

    .line 71
    invoke-virtual {p1}, Lq0/d;->j()I

    .line 74
    move-result p1

    .line 75
    invoke-static {p1}, Lq0/b;->a(I)Lq0/b;

    .line 78
    move-result-object v8

    .line 79
    const/4 v4, 0x0

    .line 80
    const/4 v7, 0x1

    .line 81
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/text/selection/s4;->u(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J

    .line 84
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 86
    const/4 p2, 0x0

    .line 87
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->t(Landroidx/compose/foundation/text/selection/s4;Z)V

    .line 90
    return-void
.end method

.method public c(JLandroidx/compose/foundation/text/selection/c1;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->q(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/m4;)V

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->t(Landroidx/compose/foundation/text/selection/s4;Z)V

    .line 18
    return-void
.end method

.method public onCancel()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public onStop()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->q(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/m4;)V

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$g;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->t(Landroidx/compose/foundation/text/selection/s4;Z)V

    .line 18
    return-void
.end method
