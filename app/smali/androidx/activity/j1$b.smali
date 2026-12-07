.class public final Landroidx/activity/j1$b;
.super Ljava/lang/Object;
.source "OnBackPressedDispatcher.kt"

# interfaces
.implements Landroidx/lifecycle/j0;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/j1;->f(Landroidx/lifecycle/o0;Landroidx/activity/f1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "androidx/activity/j1$b",
        "Landroidx/lifecycle/j0;",
        "Ljava/lang/AutoCloseable;",
        "Lkotlin/AutoCloseable;",
        "Landroidx/lifecycle/o0;",
        "source",
        "Landroidx/lifecycle/d0$a;",
        "event",
        "",
        "k",
        "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V",
        "close",
        "()V",
        "activity"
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
.field final synthetic a:Landroidx/activity/f1$a;

.field final synthetic b:Landroidx/activity/j1;

.field final synthetic c:Landroidx/lifecycle/d0;


# direct methods
.method constructor <init>(Landroidx/activity/f1$a;Landroidx/activity/j1;Landroidx/lifecycle/d0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/activity/j1$b;->a:Landroidx/activity/f1$a;

    .line 3
    iput-object p2, p0, Landroidx/activity/j1$b;->b:Landroidx/activity/j1;

    .line 5
    iput-object p3, p0, Landroidx/activity/j1$b;->c:Landroidx/lifecycle/d0;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/j1$b;->c:Landroidx/lifecycle/d0;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/lifecycle/d0;->g(Landroidx/lifecycle/n0;)V

    .line 6
    return-void
.end method

.method public k(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 4

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p1, "event"

    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-boolean p1, Landroidx/activity/a;->b:Z

    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p1, :cond_1

    .line 16
    sget-object p1, Landroidx/lifecycle/d0$a;->ON_START:Landroidx/lifecycle/d0$a;

    .line 18
    if-ne p2, p1, :cond_0

    .line 20
    iget-object p1, p0, Landroidx/activity/j1$b;->a:Landroidx/activity/f1$a;

    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-virtual {p1, v0}, Landroidx/activity/f1$a;->G(Z)V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    sget-object p1, Landroidx/lifecycle/d0$a;->ON_STOP:Landroidx/lifecycle/d0$a;

    .line 29
    if-ne p2, p1, :cond_3

    .line 31
    iget-object p1, p0, Landroidx/activity/j1$b;->a:Landroidx/activity/f1$a;

    .line 33
    invoke-virtual {p1, v0}, Landroidx/activity/f1$a;->G(Z)V

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sget-object p1, Landroidx/lifecycle/d0$a;->ON_START:Landroidx/lifecycle/d0$a;

    .line 39
    if-ne p2, p1, :cond_2

    .line 41
    iget-object p1, p0, Landroidx/activity/j1$b;->b:Landroidx/activity/j1;

    .line 43
    invoke-virtual {p1}, Landroidx/activity/j1;->k()Landroidx/navigationevent/c;

    .line 46
    move-result-object p1

    .line 47
    iget-object v1, p0, Landroidx/activity/j1$b;->a:Landroidx/activity/f1$a;

    .line 49
    const/4 v2, 0x2

    .line 50
    const/4 v3, 0x0

    .line 51
    invoke-static {p1, v1, v0, v2, v3}, Landroidx/navigationevent/c;->c(Landroidx/navigationevent/c;Landroidx/navigationevent/e;IILjava/lang/Object;)V

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    sget-object p1, Landroidx/lifecycle/d0$a;->ON_STOP:Landroidx/lifecycle/d0$a;

    .line 57
    if-ne p2, p1, :cond_3

    .line 59
    iget-object p1, p0, Landroidx/activity/j1$b;->a:Landroidx/activity/f1$a;

    .line 61
    invoke-virtual {p1}, Landroidx/navigationevent/e;->x()V

    .line 64
    :cond_3
    :goto_0
    sget-object p1, Landroidx/lifecycle/d0$a;->ON_DESTROY:Landroidx/lifecycle/d0$a;

    .line 66
    if-ne p2, p1, :cond_4

    .line 68
    iget-object p1, p0, Landroidx/activity/j1$b;->a:Landroidx/activity/f1$a;

    .line 70
    invoke-virtual {p1}, Landroidx/navigationevent/e;->x()V

    .line 73
    iget-object p1, p0, Landroidx/activity/j1$b;->c:Landroidx/lifecycle/d0;

    .line 75
    invoke-virtual {p1, p0}, Landroidx/lifecycle/d0;->g(Landroidx/lifecycle/n0;)V

    .line 78
    :cond_4
    return-void
.end method
