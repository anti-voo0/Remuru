.class final Landroidx/activity/j1$a;
.super Landroidx/navigationevent/h;
.source "OnBackPressedDispatcher.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/activity/j1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOnBackPressedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher$OnBackPressedEventInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\r\u0010\u000e\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0010\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/activity/j1$a;",
        "Landroidx/navigationevent/h;",
        "<init>",
        "(Landroidx/activity/j1;)V",
        "",
        "hasEnabledHandlers",
        "",
        "o",
        "(Z)V",
        "Landroidx/navigationevent/b;",
        "event",
        "w",
        "(Landroidx/navigationevent/b;)V",
        "v",
        "t",
        "()V",
        "u",
        "Landroidx/navigationevent/c;",
        "d",
        "Landroidx/navigationevent/c;",
        "y",
        "()Landroidx/navigationevent/c;",
        "dispatcher",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nOnBackPressedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher$OnBackPressedEventInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"
    }
.end annotation


# instance fields
.field private final d:Landroidx/navigationevent/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field final synthetic e:Landroidx/activity/j1;


# direct methods
.method public constructor <init>(Landroidx/activity/j1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/activity/j1$a;->e:Landroidx/activity/j1;

    .line 3
    invoke-direct {p0}, Landroidx/navigationevent/h;-><init>()V

    .line 6
    new-instance v0, Landroidx/navigationevent/c;

    .line 8
    new-instance v1, Landroidx/activity/i1;

    .line 10
    invoke-direct {v1, p1}, Landroidx/activity/i1;-><init>(Landroidx/activity/j1;)V

    .line 13
    invoke-direct {v0, v1}, Landroidx/navigationevent/c;-><init>(Landroidx/navigationevent/l;)V

    .line 16
    invoke-virtual {v0, p0}, Landroidx/navigationevent/c;->d(Landroidx/navigationevent/h;)V

    .line 19
    iput-object v0, p0, Landroidx/activity/j1$a;->d:Landroidx/navigationevent/c;

    .line 21
    return-void
.end method

.method public static synthetic s(Landroidx/activity/j1;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/activity/j1$a;->x(Landroidx/activity/j1;)V

    .line 4
    return-void
.end method

.method private static final x(Landroidx/activity/j1;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/activity/j1;->b(Landroidx/activity/j1;)Ljava/lang/Runnable;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method protected o(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/j1$a;->e:Landroidx/activity/j1;

    .line 3
    invoke-static {v0, p1}, Landroidx/activity/j1;->d(Landroidx/activity/j1;Z)V

    .line 6
    iget-object v0, p0, Landroidx/activity/j1$a;->e:Landroidx/activity/j1;

    .line 8
    invoke-static {v0}, Landroidx/activity/j1;->c(Landroidx/activity/j1;)Landroidx/core/util/e;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 17
    move-result-object p1

    .line 18
    invoke-interface {v0, p1}, Landroidx/core/util/e;->accept(Ljava/lang/Object;)V

    .line 21
    :cond_0
    return-void
.end method

.method public final t()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/navigationevent/h;->a()V

    .line 4
    return-void
.end method

.method public final u()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/navigationevent/h;->b()V

    .line 4
    return-void
.end method

.method public final v(Landroidx/navigationevent/b;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1}, Landroidx/navigationevent/h;->c(Landroidx/navigationevent/b;)V

    .line 9
    return-void
.end method

.method public final w(Landroidx/navigationevent/b;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1}, Landroidx/navigationevent/h;->d(Landroidx/navigationevent/b;)V

    .line 9
    return-void
.end method

.method public final y()Landroidx/navigationevent/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/j1$a;->d:Landroidx/navigationevent/c;

    .line 3
    return-object v0
.end method
