.class public abstract Landroidx/activity/compose/internal/a;
.super Ljava/lang/Object;
.source "BackHandlerCompat.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u001d\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00188\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0019\u001a\u0004\u0008\u0013\u0010\u001aR$\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8W@WX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!\u00a8\u0006#"
    }
    d2 = {
        "Landroidx/activity/compose/internal/a;",
        "",
        "Landroidx/navigationevent/g;",
        "info",
        "<init>",
        "(Landroidx/navigationevent/g;)V",
        "Landroidx/activity/m;",
        "event",
        "",
        "h",
        "(Landroidx/activity/m;)V",
        "g",
        "f",
        "()V",
        "e",
        "a",
        "Landroidx/navigationevent/g;",
        "()Landroidx/navigationevent/g;",
        "Landroidx/activity/f1;",
        "b",
        "Landroidx/activity/f1;",
        "c",
        "()Landroidx/activity/f1;",
        "onBackPressedCallback",
        "Landroidx/navigationevent/e;",
        "Landroidx/navigationevent/e;",
        "()Landroidx/navigationevent/e;",
        "navigationEventHandler",
        "",
        "value",
        "d",
        "()Z",
        "i",
        "(Z)V",
        "isBackEnabled",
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


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final a:Landroidx/navigationevent/g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/activity/f1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/navigationevent/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/navigationevent/e<",
            "Landroidx/navigationevent/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/navigationevent/g;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/g;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/compose/internal/a;->a:Landroidx/navigationevent/g;

    .line 6
    new-instance v0, Landroidx/activity/compose/internal/a$b;

    .line 8
    invoke-direct {v0, p0}, Landroidx/activity/compose/internal/a$b;-><init>(Landroidx/activity/compose/internal/a;)V

    .line 11
    iput-object v0, p0, Landroidx/activity/compose/internal/a;->b:Landroidx/activity/f1;

    .line 13
    new-instance v0, Landroidx/activity/compose/internal/a$a;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/activity/compose/internal/a$a;-><init>(Landroidx/activity/compose/internal/a;Landroidx/navigationevent/g;)V

    .line 18
    iput-object v0, p0, Landroidx/activity/compose/internal/a;->c:Landroidx/navigationevent/e;

    .line 20
    return-void
.end method


# virtual methods
.method public final a()Landroidx/navigationevent/g;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a;->a:Landroidx/navigationevent/g;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/navigationevent/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/navigationevent/e<",
            "Landroidx/navigationevent/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a;->c:Landroidx/navigationevent/e;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/activity/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a;->b:Landroidx/activity/f1;

    .line 3
    return-object v0
.end method

.method public d()Z
    .locals 1
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a;->b:Landroidx/activity/f1;

    .line 3
    invoke-virtual {v0}, Landroidx/activity/f1;->isEnabled()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/activity/compose/internal/a;->c:Landroidx/navigationevent/e;

    .line 11
    invoke-virtual {v0}, Landroidx/navigationevent/e;->n()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public e()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract f()V
.end method

.method public g(Landroidx/activity/m;)V
    .locals 0
    .param p1    # Landroidx/activity/m;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public h(Landroidx/activity/m;)V
    .locals 0
    .param p1    # Landroidx/activity/m;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public i(Z)V
    .locals 1
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/compose/internal/a;->b:Landroidx/activity/f1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/f1;->setEnabled(Z)V

    .line 6
    iget-object v0, p0, Landroidx/activity/compose/internal/a;->c:Landroidx/navigationevent/e;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/navigationevent/e;->y(Z)V

    .line 11
    return-void
.end method
