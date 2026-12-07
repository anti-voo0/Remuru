.class public final Landroidx/compose/ui/layout/x0$j;
.super Ljava/lang/Object;
.source "SubcomposeLayout.kt"

# interfaces
.implements Landroidx/compose/ui/layout/q2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/x0;->S(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/m3$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precomposePaused$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,1577:1\n1#2:1578\n614#3,7:1579\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precomposePaused$2\n*L\n1220#1:1579,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "androidx/compose/ui/layout/x0$j",
        "Landroidx/compose/ui/layout/q2;",
        "",
        "cancel",
        "()V",
        "Landroidx/compose/runtime/p7;",
        "shouldPause",
        "",
        "c",
        "(Landroidx/compose/runtime/p7;)Z",
        "Landroidx/compose/ui/layout/m3$b;",
        "apply",
        "()Landroidx/compose/ui/layout/m3$b;",
        "Landroidx/compose/ui/layout/x0$b;",
        "a",
        "()Landroidx/compose/ui/layout/x0$b;",
        "nodeState",
        "b",
        "()Z",
        "isComplete",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precomposePaused$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,1577:1\n1#2:1578\n614#3,7:1579\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precomposePaused$2\n*L\n1220#1:1579,7\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/ui/layout/x0;

.field final synthetic b:Ljava/lang/Object;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/x0;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/x0$j;->a:Landroidx/compose/ui/layout/x0;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/layout/x0$j;->b:Ljava/lang/Object;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method private final a()Landroidx/compose/ui/layout/x0$b;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$j;->a:Landroidx/compose/ui/layout/x0;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/layout/x0;->m(Landroidx/compose/ui/layout/x0;)Landroidx/collection/r2;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/layout/x0$j;->b:Ljava/lang/Object;

    .line 9
    invoke-virtual {v0, v1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/ui/node/l0;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v1, p0, Landroidx/compose/ui/layout/x0$j;->a:Landroidx/compose/ui/layout/x0;

    .line 19
    invoke-static {v1}, Landroidx/compose/ui/layout/x0;->l(Landroidx/compose/ui/layout/x0;)Landroidx/collection/r2;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1, v0}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroidx/compose/ui/layout/x0$b;

    .line 29
    return-object v0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    return-object v0
.end method


# virtual methods
.method public apply()Landroidx/compose/ui/layout/m3$b;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/x0$j;->a()Landroidx/compose/ui/layout/x0$b;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/layout/x0$j;->a:Landroidx/compose/ui/layout/x0;

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v1, v0, v2}, Landroidx/compose/ui/layout/x0;->b(Landroidx/compose/ui/layout/x0;Landroidx/compose/ui/layout/x0$b;Z)V

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$j;->a:Landroidx/compose/ui/layout/x0;

    .line 15
    iget-object v1, p0, Landroidx/compose/ui/layout/x0$j;->b:Ljava/lang/Object;

    .line 17
    invoke-static {v0, v1}, Landroidx/compose/ui/layout/x0;->d(Landroidx/compose/ui/layout/x0;Ljava/lang/Object;)Landroidx/compose/ui/layout/m3$b;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/x0$j;->a()Landroidx/compose/ui/layout/x0$b;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x0$b;->i()Landroidx/compose/runtime/v5;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {v0}, Landroidx/compose/runtime/v5;->b()Z

    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v0, 0x1

    .line 19
    return v0
.end method

.method public c(Landroidx/compose/runtime/p7;)Z
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/x0$j;->a()Landroidx/compose/ui/layout/x0$b;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x0$b;->i()Landroidx/compose/runtime/v5;

    .line 11
    move-result-object v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v2, v1

    .line 14
    :goto_0
    if-eqz v2, :cond_3

    .line 16
    invoke-interface {v2}, Landroidx/compose/runtime/v5;->b()Z

    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_3

    .line 22
    sget-object v3, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 24
    iget-object v4, p0, Landroidx/compose/ui/layout/x0$j;->b:Ljava/lang/Object;

    .line 26
    invoke-virtual {v3}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 29
    move-result-object v5

    .line 30
    if-eqz v5, :cond_1

    .line 32
    invoke-virtual {v5}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 35
    move-result-object v1

    .line 36
    :cond_1
    invoke-virtual {v3, v5}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 39
    move-result-object v6

    .line 40
    :try_start_0
    invoke-interface {v2, p1}, Landroidx/compose/runtime/v5;->c(Landroidx/compose/runtime/p7;)Z

    .line 43
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    invoke-virtual {v3, v5, v6, v1}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 47
    return p1

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    :try_start_1
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x0$b;->h()Landroidx/collection/y1;

    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_2

    .line 55
    new-instance v2, Landroidx/compose/ui/layout/l3;

    .line 57
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x0$b;->h()Landroidx/collection/y1;

    .line 60
    move-result-object v0

    .line 61
    invoke-direct {v2, v0, v4, p1}, Landroidx/compose/ui/layout/l3;-><init>(Landroidx/collection/m0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 64
    throw v2

    .line 65
    :catchall_1
    move-exception p1

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 68
    :goto_1
    invoke-virtual {v3, v5, v6, v1}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 71
    throw p1

    .line 72
    :cond_3
    const/4 p1, 0x1

    .line 73
    return p1
.end method

.method public cancel()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/x0$j;->a()Landroidx/compose/ui/layout/x0$b;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x0$b;->i()Landroidx/compose/runtime/v5;

    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$j;->a:Landroidx/compose/ui/layout/x0;

    .line 17
    iget-object v1, p0, Landroidx/compose/ui/layout/x0$j;->b:Ljava/lang/Object;

    .line 19
    invoke-static {v0, v1}, Landroidx/compose/ui/layout/x0;->f(Landroidx/compose/ui/layout/x0;Ljava/lang/Object;)V

    .line 22
    :cond_1
    return-void
.end method
