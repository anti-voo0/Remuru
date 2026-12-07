.class public final Li9/a;
.super Ljava/lang/Object;
.source "PushEventReceiver.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\t\u0008\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\u000c\u001a\u00020\u00042\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000bH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00042\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000eH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0011H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00188\u0006@\u0006X\u0087.\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0019\u001a\u0004\u0008\u0015\u0010\u001a\"\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Li9/a;",
        "",
        "<init>",
        "()V",
        "",
        "b",
        "d",
        "Lj9/b;",
        "event",
        "onPushConnectStateChangeEvent",
        "(Lj9/b;)V",
        "Lk9/h;",
        "onHeartBeatSuccessEvent",
        "(Lk9/h;)V",
        "Lk9/f;",
        "onHeartBeatFailedEvent",
        "(Lk9/f;)V",
        "Lj9/a;",
        "onCheckPushServiceEvent",
        "(Lj9/a;)V",
        "Lorg/apache/log4j/Logger;",
        "a",
        "Lorg/apache/log4j/Logger;",
        "logger",
        "Lorg/greenrobot/eventbus/c;",
        "Lorg/greenrobot/eventbus/c;",
        "()Lorg/greenrobot/eventbus/c;",
        "c",
        "(Lorg/greenrobot/eventbus/c;)V",
        "mBus",
        "common_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lwb/f;
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Lorg/apache/log4j/Logger;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public b:Lorg/greenrobot/eventbus/c;
    .annotation runtime Lwb/a;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2
    .annotation runtime Lwb/a;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lcom/sand/airdroidkid/common/configs/log/e;->c:Lcom/sand/airdroidkid/common/configs/log/e$a;

    .line 6
    const-string v1, "PushEventReceiver"

    .line 8
    invoke-virtual {v0, v1}, Lcom/sand/airdroidkid/common/configs/log/e$a;->f(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Li9/a;->a:Lorg/apache/log4j/Logger;

    .line 14
    return-void
.end method


# virtual methods
.method public final a()Lorg/greenrobot/eventbus/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Li9/a;->b:Lorg/greenrobot/eventbus/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "mBus"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final b()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Li9/a;->a()Lorg/greenrobot/eventbus/c;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/c;->v(Ljava/lang/Object;)V

    .line 8
    return-void
.end method

.method public final c(Lorg/greenrobot/eventbus/c;)V
    .locals 1
    .param p1    # Lorg/greenrobot/eventbus/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Li9/a;->b:Lorg/greenrobot/eventbus/c;

    .line 8
    return-void
.end method

.method public final d()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Li9/a;->a()Lorg/greenrobot/eventbus/c;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/c;->A(Ljava/lang/Object;)V

    .line 8
    return-void
.end method

.method public final onCheckPushServiceEvent(Lj9/a;)V
    .locals 4
    .param p1    # Lj9/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lorg/greenrobot/eventbus/l;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->BACKGROUND:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Li9/a;->a:Lorg/apache/log4j/Logger;

    .line 8
    invoke-virtual {p1}, Lj9/a;->c()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1}, Lj9/a;->b()Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    const-string v3, "PushService[ACTION_CHECK]: "

    .line 20
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    const-string v1, " , "

    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 41
    return-void
.end method

.method public final onHeartBeatFailedEvent(Lk9/f;)V
    .locals 1
    .param p1    # Lk9/f;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation runtime Lorg/greenrobot/eventbus/l;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->BACKGROUND:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Li9/a;->a:Lorg/apache/log4j/Logger;

    .line 3
    const-string v0, "HeartBeatFailedEvent"

    .line 5
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 8
    return-void
.end method

.method public final onHeartBeatSuccessEvent(Lk9/h;)V
    .locals 0
    .param p1    # Lk9/h;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation runtime Lorg/greenrobot/eventbus/l;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->BACKGROUND:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public final onPushConnectStateChangeEvent(Lj9/b;)V
    .locals 2
    .param p1    # Lj9/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lorg/greenrobot/eventbus/l;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->BACKGROUND:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Li9/a;->a:Lorg/apache/log4j/Logger;

    .line 8
    invoke-virtual {p1}, Lj9/b;->a()I

    .line 11
    move-result p1

    .line 12
    invoke-static {p1}, Lcom/sand/airdroidkid/common/base/a;->f(I)Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    const-string v1, "PushConnectStateChangeEvent: "

    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 25
    return-void
.end method
