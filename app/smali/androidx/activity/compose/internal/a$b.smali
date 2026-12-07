.class public final Landroidx/activity/compose/internal/a$b;
.super Landroidx/activity/f1;
.source "BackHandlerCompat.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/compose/internal/a;-><init>(Landroidx/navigationevent/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "androidx/activity/compose/internal/a$b",
        "Landroidx/activity/f1;",
        "Landroidx/activity/m;",
        "backEvent",
        "",
        "handleOnBackStarted",
        "(Landroidx/activity/m;)V",
        "handleOnBackProgressed",
        "handleOnBackPressed",
        "()V",
        "handleOnBackCancelled",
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
.field final synthetic a:Landroidx/activity/compose/internal/a;


# direct methods
.method constructor <init>(Landroidx/activity/compose/internal/a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/activity/compose/internal/a$b;->a:Landroidx/activity/compose/internal/a;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Landroidx/activity/f1;-><init>(Z)V

    .line 7
    return-void
.end method


# virtual methods
.method public handleOnBackCancelled()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a$b;->a:Landroidx/activity/compose/internal/a;

    .line 3
    invoke-virtual {v0}, Landroidx/activity/compose/internal/a;->e()V

    .line 6
    return-void
.end method

.method public handleOnBackPressed()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a$b;->a:Landroidx/activity/compose/internal/a;

    .line 3
    invoke-virtual {v0}, Landroidx/activity/compose/internal/a;->f()V

    .line 6
    return-void
.end method

.method public handleOnBackProgressed(Landroidx/activity/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a$b;->a:Landroidx/activity/compose/internal/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/compose/internal/a;->g(Landroidx/activity/m;)V

    .line 6
    return-void
.end method

.method public handleOnBackStarted(Landroidx/activity/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a$b;->a:Landroidx/activity/compose/internal/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/compose/internal/a;->h(Landroidx/activity/m;)V

    .line 6
    return-void
.end method
