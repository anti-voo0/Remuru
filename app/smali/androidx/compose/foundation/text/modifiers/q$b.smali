.class public final Landroidx/compose/foundation/text/modifiers/q$b;
.super Ljava/lang/Object;
.source "SelectionController.kt"

# interfaces
.implements Landroidx/compose/foundation/text/r6;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/modifiers/q;->a(Landroidx/compose/foundation/text/selection/w3;JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0016*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000c\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0008J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0008R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0006R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u0012\u001a\u0004\u0008\u0017\u0010\u0014\"\u0004\u0008\u0018\u0010\u0006R\"\u0010\u001f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "androidx/compose/foundation/text/modifiers/q$b",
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
        "J",
        "f",
        "()J",
        "i",
        "lastPosition",
        "e",
        "h",
        "dragTotalDistance",
        "Landroidx/compose/foundation/text/selection/c1;",
        "g",
        "()Landroidx/compose/foundation/text/selection/c1;",
        "j",
        "(Landroidx/compose/foundation/text/selection/c1;)V",
        "selectionAdjustmentMode",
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
.field private a:J

.field private b:J

.field private c:Landroidx/compose/foundation/text/selection/c1;

.field final synthetic d:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/layout/j0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/foundation/text/selection/w3;

.field final synthetic f:J


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/text/selection/w3;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;",
            "Landroidx/compose/foundation/text/selection/w3;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->d:Lkotlin/jvm/functions/Function0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/q$b;->e:Landroidx/compose/foundation/text/selection/w3;

    .line 5
    iput-wide p3, p0, Landroidx/compose/foundation/text/modifiers/q$b;->f:J

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Lo0/g;->c()J

    .line 18
    move-result-wide p2

    .line 19
    iput-wide p2, p0, Landroidx/compose/foundation/text/modifiers/q$b;->a:J

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Lo0/g;->c()J

    .line 27
    move-result-wide p1

    .line 28
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->b:J

    .line 30
    sget-object p1, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 32
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 38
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
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$b;->d:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    move-object v2, v0

    .line 8
    check-cast v2, Landroidx/compose/ui/layout/j0;

    .line 10
    if-eqz v2, :cond_2

    .line 12
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->e:Landroidx/compose/foundation/text/selection/w3;

    .line 14
    iget-wide v3, p0, Landroidx/compose/foundation/text/modifiers/q$b;->f:J

    .line 16
    invoke-interface {v2}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {v1, v3, v4}, Landroidx/compose/foundation/text/selection/e4;->d(Landroidx/compose/foundation/text/selection/w3;J)Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-wide v3, p0, Landroidx/compose/foundation/text/modifiers/q$b;->b:J

    .line 32
    invoke-static {v3, v4, p1, p2}, Lo0/g;->w(JJ)J

    .line 35
    move-result-wide p1

    .line 36
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->b:J

    .line 38
    iget-wide v3, p0, Landroidx/compose/foundation/text/modifiers/q$b;->a:J

    .line 40
    invoke-static {v3, v4, p1, p2}, Lo0/g;->w(JJ)J

    .line 43
    move-result-wide v3

    .line 44
    iget-wide v5, p0, Landroidx/compose/foundation/text/modifiers/q$b;->a:J

    .line 46
    iget-object v8, p0, Landroidx/compose/foundation/text/modifiers/q$b;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v9, 0x1

    .line 50
    invoke-interface/range {v1 .. v9}, Landroidx/compose/foundation/text/selection/w3;->c(Landroidx/compose/ui/layout/j0;JJZLandroidx/compose/foundation/text/selection/c1;Z)Z

    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_2

    .line 56
    iput-wide v3, p0, Landroidx/compose/foundation/text/modifiers/q$b;->a:J

    .line 58
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 60
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    invoke-static {}, Lo0/g;->c()J

    .line 66
    move-result-wide p1

    .line 67
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->b:J

    .line 69
    :cond_2
    :goto_0
    return-void
.end method

.method public c(JLandroidx/compose/foundation/text/selection/c1;)V
    .locals 6

    .prologue
    .line 1
    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/q$b;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 3
    iget-object p3, p0, Landroidx/compose/foundation/text/modifiers/q$b;->d:Lkotlin/jvm/functions/Function0;

    .line 5
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    move-result-object p3

    .line 9
    move-object v1, p3

    .line 10
    check-cast v1, Landroidx/compose/ui/layout/j0;

    .line 12
    if-eqz v1, :cond_1

    .line 14
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$b;->e:Landroidx/compose/foundation/text/selection/w3;

    .line 16
    invoke-interface {v1}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 19
    move-result p3

    .line 20
    if-nez p3, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v4, p0, Landroidx/compose/foundation/text/modifiers/q$b;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 25
    const/4 v5, 0x1

    .line 26
    move-wide v2, p1

    .line 27
    invoke-interface/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/w3;->i(Landroidx/compose/ui/layout/j0;JLandroidx/compose/foundation/text/selection/c1;Z)V

    .line 30
    iput-wide v2, p0, Landroidx/compose/foundation/text/modifiers/q$b;->a:J

    .line 32
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->e:Landroidx/compose/foundation/text/selection/w3;

    .line 34
    iget-wide p2, p0, Landroidx/compose/foundation/text/modifiers/q$b;->f:J

    .line 36
    invoke-static {p1, p2, p3}, Landroidx/compose/foundation/text/selection/e4;->d(Landroidx/compose/foundation/text/selection/w3;J)Z

    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_2

    .line 42
    :goto_0
    return-void

    .line 43
    :cond_2
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Lo0/g;->c()J

    .line 51
    move-result-wide p1

    .line 52
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->b:J

    .line 54
    return-void
.end method

.method public d()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/modifiers/q$b;->b:J

    .line 3
    return-wide v0
.end method

.method public final f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/modifiers/q$b;->a:J

    .line 3
    return-wide v0
.end method

.method public final g()Landroidx/compose/foundation/text/selection/c1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$b;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 3
    return-object v0
.end method

.method public final h(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->b:J

    .line 3
    return-void
.end method

.method public final i(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->a:J

    .line 3
    return-void
.end method

.method public final j(Landroidx/compose/foundation/text/selection/c1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 3
    return-void
.end method

.method public onCancel()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$b;->e:Landroidx/compose/foundation/text/selection/w3;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->f:J

    .line 5
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/selection/e4;->d(Landroidx/compose/foundation/text/selection/w3;J)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$b;->e:Landroidx/compose/foundation/text/selection/w3;

    .line 13
    invoke-interface {v0}, Landroidx/compose/foundation/text/selection/w3;->d()V

    .line 16
    :cond_0
    return-void
.end method

.method public onStop()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$b;->e:Landroidx/compose/foundation/text/selection/w3;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/text/modifiers/q$b;->f:J

    .line 5
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/selection/e4;->d(Landroidx/compose/foundation/text/selection/w3;J)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$b;->e:Landroidx/compose/foundation/text/selection/w3;

    .line 13
    invoke-interface {v0}, Landroidx/compose/foundation/text/selection/w3;->d()V

    .line 16
    :cond_0
    return-void
.end method
