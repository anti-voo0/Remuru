.class final Landroidx/navigationevent/compose/a;
.super Ljava/lang/Object;
.source "RememberNavigationEventDispatcherOwner.kt"

# interfaces
.implements Landroidx/navigationevent/d;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/navigationevent/compose/a;",
        "Landroidx/navigationevent/d;",
        "Landroidx/navigationevent/c;",
        "navigationEventDispatcher",
        "<init>",
        "(Landroidx/navigationevent/c;)V",
        "a",
        "Landroidx/navigationevent/c;",
        "getNavigationEventDispatcher",
        "()Landroidx/navigationevent/c;",
        "navigationevent-compose"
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
.field private final a:Landroidx/navigationevent/c;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/navigationevent/c;)V
    .locals 0
    .param p1    # Landroidx/navigationevent/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigationevent/compose/a;->a:Landroidx/navigationevent/c;

    .line 6
    return-void
.end method


# virtual methods
.method public getNavigationEventDispatcher()Landroidx/navigationevent/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/a;->a:Landroidx/navigationevent/c;

    .line 3
    return-object v0
.end method
