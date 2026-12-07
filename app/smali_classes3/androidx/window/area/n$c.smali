.class public final Landroidx/window/area/n$c;
.super Ljava/lang/Object;
.source "WindowAreaControllerImpl.kt"

# interfaces
.implements Landroidx/window/reflection/Consumer2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/area/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/window/reflection/Consumer2<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWindowAreaControllerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowAreaControllerImpl.kt\nandroidx/window/area/WindowAreaControllerImpl$RearDisplaySessionConsumer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1#2:373\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0080\u0004\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/window/area/n$c;",
        "Landroidx/window/reflection/Consumer2;",
        "",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Landroidx/window/area/x;",
        "appCallback",
        "Landroidx/window/extensions/area/WindowAreaComponent;",
        "extensionsComponent",
        "<init>",
        "(Landroidx/window/area/n;Ljava/util/concurrent/Executor;Landroidx/window/area/x;Landroidx/window/extensions/area/WindowAreaComponent;)V",
        "",
        "f",
        "()V",
        "d",
        "value",
        "c",
        "(I)V",
        "a",
        "Ljava/util/concurrent/Executor;",
        "b",
        "Landroidx/window/area/x;",
        "Landroidx/window/extensions/area/WindowAreaComponent;",
        "Landroidx/window/area/w;",
        "Landroidx/window/area/w;",
        "session",
        "window_release"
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
        "SMAP\nWindowAreaControllerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowAreaControllerImpl.kt\nandroidx/window/area/WindowAreaControllerImpl$RearDisplaySessionConsumer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1#2:373\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/Executor;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/window/area/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/window/extensions/area/WindowAreaComponent;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/window/area/w;
    .annotation build Lqd/m;
    .end annotation
.end field

.field final synthetic e:Landroidx/window/area/n;


# direct methods
.method public constructor <init>(Landroidx/window/area/n;Ljava/util/concurrent/Executor;Landroidx/window/area/x;Landroidx/window/extensions/area/WindowAreaComponent;)V
    .locals 1
    .param p1    # Landroidx/window/area/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/window/area/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Landroidx/window/area/x;",
            "Landroidx/window/extensions/area/WindowAreaComponent;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "executor"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "appCallback"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "extensionsComponent"

    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    iput-object p1, p0, Landroidx/window/area/n$c;->e:Landroidx/window/area/n;

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    iput-object p2, p0, Landroidx/window/area/n$c;->a:Ljava/util/concurrent/Executor;

    .line 23
    iput-object p3, p0, Landroidx/window/area/n$c;->b:Landroidx/window/area/x;

    .line 25
    iput-object p4, p0, Landroidx/window/area/n$c;->c:Landroidx/window/extensions/area/WindowAreaComponent;

    .line 27
    return-void
.end method

.method public static synthetic a(Landroidx/window/area/n$c;Landroidx/window/area/w;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/area/n$c;->g(Landroidx/window/area/n$c;Landroidx/window/area/w;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Landroidx/window/area/n$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/area/n$c;->e(Landroidx/window/area/n$c;)V

    .line 4
    return-void
.end method

.method private final d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/area/n$c;->e:Landroidx/window/area/n;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/window/area/n;->q(Landroidx/window/area/n;Z)V

    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Landroidx/window/area/n$c;->d:Landroidx/window/area/w;

    .line 10
    iget-object v0, p0, Landroidx/window/area/n$c;->a:Ljava/util/concurrent/Executor;

    .line 12
    new-instance v1, Landroidx/window/area/q;

    .line 14
    invoke-direct {v1, p0}, Landroidx/window/area/q;-><init>(Landroidx/window/area/n$c;)V

    .line 17
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 20
    return-void
.end method

.method private static final e(Landroidx/window/area/n$c;)V
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/window/area/n$c;->b:Landroidx/window/area/x;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, Landroidx/window/area/x;->a(Ljava/lang/Throwable;)V

    .line 7
    return-void
.end method

.method private final f()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/window/area/d;

    .line 3
    iget-object v1, p0, Landroidx/window/area/n$c;->c:Landroidx/window/extensions/area/WindowAreaComponent;

    .line 5
    invoke-direct {v0, v1}, Landroidx/window/area/d;-><init>(Landroidx/window/extensions/area/WindowAreaComponent;)V

    .line 8
    iput-object v0, p0, Landroidx/window/area/n$c;->d:Landroidx/window/area/w;

    .line 10
    iget-object v1, p0, Landroidx/window/area/n$c;->a:Ljava/util/concurrent/Executor;

    .line 12
    new-instance v2, Landroidx/window/area/p;

    .line 14
    invoke-direct {v2, p0, v0}, Landroidx/window/area/p;-><init>(Landroidx/window/area/n$c;Landroidx/window/area/w;)V

    .line 17
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 20
    return-void
.end method

.method private static final g(Landroidx/window/area/n$c;Landroidx/window/area/w;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/window/area/n$c;->b:Landroidx/window/area/x;

    .line 3
    invoke-interface {p0, p1}, Landroidx/window/area/x;->b(Landroidx/window/area/w;)V

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/window/area/n$c;->c(I)V

    .line 10
    return-void
.end method

.method public c(I)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_1

    .line 6
    sget-object p1, Landroidx/window/core/d;->a:Landroidx/window/core/d;

    .line 8
    invoke-virtual {p1}, Landroidx/window/core/d;->a()Landroidx/window/core/o;

    .line 11
    move-result-object p1

    .line 12
    sget-object v0, Landroidx/window/core/o;->STRICT:Landroidx/window/core/o;

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    invoke-static {}, Landroidx/window/area/n;->o()Ljava/lang/String;

    .line 19
    :cond_0
    invoke-direct {p0}, Landroidx/window/area/n$c;->d()V

    .line 22
    return-void

    .line 23
    :cond_1
    invoke-direct {p0}, Landroidx/window/area/n$c;->f()V

    .line 26
    return-void

    .line 27
    :cond_2
    invoke-direct {p0}, Landroidx/window/area/n$c;->d()V

    .line 30
    return-void
.end method
