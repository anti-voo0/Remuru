.class public final Landroidx/activity/compose/internal/a$a;
.super Landroidx/navigationevent/e;
.source "BackHandlerCompat.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/compose/internal/a;-><init>(Landroidx/navigationevent/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/navigationevent/e<",
        "Landroidx/navigationevent/g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0014\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u0008\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0014\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "androidx/activity/compose/internal/a$a",
        "Landroidx/navigationevent/e;",
        "Landroidx/navigationevent/g;",
        "Landroidx/navigationevent/b;",
        "event",
        "",
        "s",
        "(Landroidx/navigationevent/b;)V",
        "r",
        "q",
        "()V",
        "p",
        "activity-compose"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic h:Landroidx/activity/compose/internal/a;


# direct methods
.method constructor <init>(Landroidx/activity/compose/internal/a;Landroidx/navigationevent/g;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/activity/compose/internal/a$a;->h:Landroidx/activity/compose/internal/a;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p2, p1}, Landroidx/navigationevent/e;-><init>(Landroidx/navigationevent/g;Z)V

    .line 7
    return-void
.end method


# virtual methods
.method protected p()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a$a;->h:Landroidx/activity/compose/internal/a;

    .line 3
    invoke-virtual {v0}, Landroidx/activity/compose/internal/a;->e()V

    .line 6
    return-void
.end method

.method protected q()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a$a;->h:Landroidx/activity/compose/internal/a;

    .line 3
    invoke-virtual {v0}, Landroidx/activity/compose/internal/a;->f()V

    .line 6
    return-void
.end method

.method protected r(Landroidx/navigationevent/b;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a$a;->h:Landroidx/activity/compose/internal/a;

    .line 3
    new-instance v1, Landroidx/activity/m;

    .line 5
    invoke-direct {v1, p1}, Landroidx/activity/m;-><init>(Landroidx/navigationevent/b;)V

    .line 8
    invoke-virtual {v0, v1}, Landroidx/activity/compose/internal/a;->g(Landroidx/activity/m;)V

    .line 11
    return-void
.end method

.method protected s(Landroidx/navigationevent/b;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a$a;->h:Landroidx/activity/compose/internal/a;

    .line 3
    new-instance v1, Landroidx/activity/m;

    .line 5
    invoke-direct {v1, p1}, Landroidx/activity/m;-><init>(Landroidx/navigationevent/b;)V

    .line 8
    invoke-virtual {v0, v1}, Landroidx/activity/compose/internal/a;->h(Landroidx/activity/m;)V

    .line 11
    return-void
.end method
