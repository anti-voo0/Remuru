.class public final Landroidx/compose/foundation/text/modifiers/q$c;
.super Ljava/lang/Object;
.source "SelectionController.kt"

# interfaces
.implements Landroidx/compose/foundation/text/selection/v;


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
        "\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\t*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "androidx/compose/foundation/text/modifiers/q$c",
        "Landroidx/compose/foundation/text/selection/v;",
        "Lo0/g;",
        "downPosition",
        "",
        "e",
        "(J)Z",
        "dragPosition",
        "d",
        "Landroidx/compose/foundation/text/selection/c1;",
        "adjustment",
        "",
        "clickCount",
        "b",
        "(JLandroidx/compose/foundation/text/selection/c1;I)Z",
        "a",
        "(JLandroidx/compose/foundation/text/selection/c1;)Z",
        "",
        "c",
        "()V",
        "J",
        "f",
        "()J",
        "g",
        "(J)V",
        "lastPosition",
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

.field final synthetic b:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/layout/j0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/foundation/text/selection/w3;

.field final synthetic d:J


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
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/q$c;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/q$c;->c:Landroidx/compose/foundation/text/selection/w3;

    .line 5
    iput-wide p3, p0, Landroidx/compose/foundation/text/modifiers/q$c;->d:J

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Lo0/g;->c()J

    .line 18
    move-result-wide p1

    .line 19
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/q$c;->a:J

    .line 21
    return-void
.end method


# virtual methods
.method public a(JLandroidx/compose/foundation/text/selection/c1;)Z
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$c;->b:Lkotlin/jvm/functions/Function0;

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
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/q$c;->c:Landroidx/compose/foundation/text/selection/w3;

    .line 14
    iget-wide v3, p0, Landroidx/compose/foundation/text/modifiers/q$c;->d:J

    .line 16
    invoke-interface {v2}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 19
    move-result v0

    .line 20
    const/4 v5, 0x0

    .line 21
    if-nez v0, :cond_0

    .line 23
    return v5

    .line 24
    :cond_0
    invoke-static {v1, v3, v4}, Landroidx/compose/foundation/text/selection/e4;->d(Landroidx/compose/foundation/text/selection/w3;J)Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 30
    return v5

    .line 31
    :cond_1
    iget-wide v5, p0, Landroidx/compose/foundation/text/modifiers/q$c;->a:J

    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v9, 0x0

    .line 35
    move-wide v3, p1

    .line 36
    move-object v8, p3

    .line 37
    invoke-interface/range {v1 .. v9}, Landroidx/compose/foundation/text/selection/w3;->c(Landroidx/compose/ui/layout/j0;JJZLandroidx/compose/foundation/text/selection/c1;Z)Z

    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 43
    iput-wide v3, p0, Landroidx/compose/foundation/text/modifiers/q$c;->a:J

    .line 45
    :cond_2
    const/4 p1, 0x1

    .line 46
    return p1
.end method

.method public b(JLandroidx/compose/foundation/text/selection/c1;I)Z
    .locals 8

    .prologue
    .line 1
    iget-object p4, p0, Landroidx/compose/foundation/text/modifiers/q$c;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {p4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object p4

    .line 7
    move-object v1, p4

    .line 8
    check-cast v1, Landroidx/compose/ui/layout/j0;

    .line 10
    const/4 p4, 0x0

    .line 11
    if-eqz v1, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$c;->c:Landroidx/compose/foundation/text/selection/w3;

    .line 15
    iget-wide v6, p0, Landroidx/compose/foundation/text/modifiers/q$c;->d:J

    .line 17
    invoke-interface {v1}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 23
    return p4

    .line 24
    :cond_0
    const/4 v5, 0x0

    .line 25
    move-wide v2, p1

    .line 26
    move-object v4, p3

    .line 27
    invoke-interface/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/w3;->i(Landroidx/compose/ui/layout/j0;JLandroidx/compose/foundation/text/selection/c1;Z)V

    .line 30
    iput-wide v2, p0, Landroidx/compose/foundation/text/modifiers/q$c;->a:J

    .line 32
    invoke-static {v0, v6, v7}, Landroidx/compose/foundation/text/selection/e4;->d(Landroidx/compose/foundation/text/selection/w3;J)Z

    .line 35
    move-result p1

    .line 36
    return p1

    .line 37
    :cond_1
    return p4
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$c;->c:Landroidx/compose/foundation/text/selection/w3;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/text/selection/w3;->d()V

    .line 6
    return-void
.end method

.method public d(J)Z
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$c;->b:Lkotlin/jvm/functions/Function0;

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
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/q$c;->c:Landroidx/compose/foundation/text/selection/w3;

    .line 14
    iget-wide v3, p0, Landroidx/compose/foundation/text/modifiers/q$c;->d:J

    .line 16
    invoke-interface {v2}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 19
    move-result v0

    .line 20
    const/4 v5, 0x0

    .line 21
    if-nez v0, :cond_0

    .line 23
    return v5

    .line 24
    :cond_0
    invoke-static {v1, v3, v4}, Landroidx/compose/foundation/text/selection/e4;->d(Landroidx/compose/foundation/text/selection/w3;J)Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 30
    return v5

    .line 31
    :cond_1
    iget-wide v5, p0, Landroidx/compose/foundation/text/modifiers/q$c;->a:J

    .line 33
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 38
    move-result-object v8

    .line 39
    const/4 v9, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    move-wide v3, p1

    .line 42
    invoke-interface/range {v1 .. v9}, Landroidx/compose/foundation/text/selection/w3;->c(Landroidx/compose/ui/layout/j0;JJZLandroidx/compose/foundation/text/selection/c1;Z)Z

    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_2

    .line 48
    iput-wide v3, p0, Landroidx/compose/foundation/text/modifiers/q$c;->a:J

    .line 50
    :cond_2
    const/4 p1, 0x1

    .line 51
    return p1
.end method

.method public e(J)Z
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$c;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    move-object v2, v0

    .line 8
    check-cast v2, Landroidx/compose/ui/layout/j0;

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz v2, :cond_2

    .line 13
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/q$c;->c:Landroidx/compose/foundation/text/selection/w3;

    .line 15
    iget-wide v10, p0, Landroidx/compose/foundation/text/modifiers/q$c;->d:J

    .line 17
    invoke-interface {v2}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 23
    return v0

    .line 24
    :cond_0
    iget-wide v5, p0, Landroidx/compose/foundation/text/modifiers/q$c;->a:J

    .line 26
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 28
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 31
    move-result-object v8

    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    move-wide v3, p1

    .line 35
    invoke-interface/range {v1 .. v9}, Landroidx/compose/foundation/text/selection/w3;->c(Landroidx/compose/ui/layout/j0;JJZLandroidx/compose/foundation/text/selection/c1;Z)Z

    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 41
    iput-wide v3, p0, Landroidx/compose/foundation/text/modifiers/q$c;->a:J

    .line 43
    :cond_1
    invoke-static {v1, v10, v11}, Landroidx/compose/foundation/text/selection/e4;->d(Landroidx/compose/foundation/text/selection/w3;J)Z

    .line 46
    move-result p1

    .line 47
    return p1

    .line 48
    :cond_2
    return v0
.end method

.method public final f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/modifiers/q$c;->a:J

    .line 3
    return-wide v0
.end method

.method public final g(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/q$c;->a:J

    .line 3
    return-void
.end method
