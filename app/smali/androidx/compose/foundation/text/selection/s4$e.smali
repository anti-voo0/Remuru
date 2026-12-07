.class public final Landroidx/compose/foundation/text/selection/s4$e;
.super Ljava/lang/Object;
.source "TextFieldSelectionManager.kt"

# interfaces
.implements Landroidx/compose/foundation/text/r6;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/s4;->H()Landroidx/compose/foundation/text/r6;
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
        "androidx/compose/foundation/text/selection/s4$e",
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


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/s4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public b(J)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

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
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 16
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_3

    .line 22
    invoke-virtual {p1}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_3

    .line 28
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 30
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s4;->g(Landroidx/compose/foundation/text/selection/s4;)J

    .line 33
    move-result-wide v1

    .line 34
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s4;->i(Landroidx/compose/foundation/text/selection/s4;)J

    .line 37
    move-result-wide v3

    .line 38
    invoke-static {v1, v2, v3, v4}, Lo0/g;->w(JJ)J

    .line 41
    move-result-wide v1

    .line 42
    invoke-static {v1, v2}, Lo0/g;->d(J)Lo0/g;

    .line 45
    move-result-object p2

    .line 46
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 49
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->h0()Landroidx/compose/ui/text/input/m0;

    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->U()Lo0/g;

    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 60
    invoke-virtual {v1}, Lo0/g;->B()J

    .line 63
    move-result-wide v1

    .line 64
    const/4 v4, 0x2

    .line 65
    const/4 v5, 0x0

    .line 66
    const/4 v3, 0x0

    .line 67
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/r8;->h(Landroidx/compose/foundation/text/r8;JZILjava/lang/Object;)I

    .line 70
    move-result v0

    .line 71
    invoke-interface {p2, v0}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 74
    move-result p2

    .line 75
    invoke-static {p2, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 78
    move-result-wide v0

    .line 79
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 86
    move-result-wide v2

    .line 87
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 90
    move-result p2

    .line 91
    if-eqz p2, :cond_0

    .line 93
    goto :goto_1

    .line 94
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 97
    move-result-object p2

    .line 98
    if-eqz p2, :cond_1

    .line 100
    invoke-virtual {p2}, Landroidx/compose/foundation/text/s5;->D()Z

    .line 103
    move-result p2

    .line 104
    if-nez p2, :cond_1

    .line 106
    goto :goto_0

    .line 107
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->c0()Lq0/a;

    .line 110
    move-result-object p2

    .line 111
    if-eqz p2, :cond_2

    .line 113
    sget-object v2, Lq0/b;->b:Lq0/b$a;

    .line 115
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    sget-object v2, Lq0/d;->a:Lq0/d;

    .line 120
    invoke-virtual {v2}, Lq0/d;->j()I

    .line 123
    move-result v2

    .line 124
    invoke-interface {p2, v2}, Lq0/a;->a(I)V

    .line 127
    :cond_2
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->i0()Lkotlin/jvm/functions/Function1;

    .line 130
    move-result-object p2

    .line 131
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 138
    move-result-object v2

    .line 139
    invoke-static {p1, v2, v0, v1}, Landroidx/compose/foundation/text/selection/s4;->d(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;

    .line 142
    move-result-object v2

    .line 143
    invoke-interface {p2, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 149
    move-result-object p2

    .line 150
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->V0(Landroidx/compose/ui/text/t4;)V

    .line 153
    :cond_3
    :goto_1
    return-void
.end method

.method public c(JLandroidx/compose/foundation/text/selection/c1;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 p2, 0x1

    .line 4
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->b0(Z)J

    .line 7
    move-result-wide p1

    .line 8
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/d2;->a(J)J

    .line 11
    move-result-wide p1

    .line 12
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 14
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 17
    move-result-object p3

    .line 18
    if-eqz p3, :cond_1

    .line 20
    invoke-virtual {p3}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 23
    move-result-object p3

    .line 24
    if-nez p3, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p3, p1, p2}, Landroidx/compose/foundation/text/r8;->n(J)J

    .line 30
    move-result-wide p1

    .line 31
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 33
    invoke-static {p3, p1, p2}, Landroidx/compose/foundation/text/selection/s4;->n(Landroidx/compose/foundation/text/selection/s4;J)V

    .line 36
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 38
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 41
    move-result-object p1

    .line 42
    invoke-static {p3, p1}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 45
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 47
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 49
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    invoke-static {}, Lo0/g;->c()J

    .line 55
    move-result-wide p2

    .line 56
    invoke-static {p1, p2, p3}, Landroidx/compose/foundation/text/selection/s4;->p(Landroidx/compose/foundation/text/selection/s4;J)V

    .line 59
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 61
    sget-object p2, Landroidx/compose/foundation/text/m4;->Cursor:Landroidx/compose/foundation/text/m4;

    .line 63
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->q(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/m4;)V

    .line 66
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 68
    const/4 p2, 0x0

    .line 69
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->t(Landroidx/compose/foundation/text/selection/s4;Z)V

    .line 72
    :cond_1
    :goto_0
    return-void
.end method

.method public d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->q(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/m4;)V

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 12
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
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->q(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/m4;)V

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$e;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 12
    return-void
.end method
