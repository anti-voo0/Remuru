.class public final Lx8/h;
.super Ljava/lang/Object;
.source "FCMChannelManager.kt"

# interfaces
.implements Lw8/b;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx8/h$a;,
        Lx8/h$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001*B\u0011\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008\'\u0010&J\u000f\u0010(\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008(\u0010\u0008J\u000f\u0010)\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008)\u0010\u0008J\u000f\u0010*\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008*\u0010#J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008.\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010/\u001a\u0004\u00080\u00101R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u00103R\u0016\u00106\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u00105R\u0016\u00108\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u00109R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u00107\u00a8\u0006<"
    }
    d2 = {
        "Lx8/h;",
        "Lw8/b;",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "",
        "x",
        "()V",
        "Lw8/b$a;",
        "getState",
        "()Lw8/b$a;",
        "Lw8/a;",
        "channelManager",
        "",
        "vendorName",
        "e",
        "(Lw8/a;Ljava/lang/String;)V",
        "Lw8/c;",
        "receiveHandler",
        "g",
        "(Lw8/c;)Lw8/b;",
        "Lw8/d;",
        "refreshCallback",
        "i",
        "(Lw8/d;)Lw8/b;",
        "appKey",
        "secretKey",
        "h",
        "(Ljava/lang/String;Ljava/lang/String;)Lw8/b;",
        "",
        "appKeyConstants",
        "d",
        "(Ljava/lang/Object;)Lw8/b;",
        "b",
        "()Ljava/lang/String;",
        "",
        "c",
        "()Z",
        "m",
        "l",
        "j",
        "a",
        "token",
        "k",
        "(Ljava/lang/String;)V",
        "f",
        "Landroid/content/Context;",
        "u",
        "()Landroid/content/Context;",
        "Lorg/apache/log4j/Logger;",
        "Lorg/apache/log4j/Logger;",
        "logger",
        "Lw8/b$a;",
        "state",
        "Ljava/lang/String;",
        "mVendorName",
        "Lw8/a;",
        "mChannelManager",
        "mVendorToken",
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


# static fields
.field public static final g:Lx8/h$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final h:I = 0x8

.field public static final i:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final j:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lorg/apache/log4j/Logger;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private volatile c:Lw8/b$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Lw8/a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "977824335919"

    sput-object v0, Lx8/h;->i:Ljava/lang/String;

    const-string v0, "94870192826"

    sput-object v0, Lx8/h;->j:Ljava/lang/String;

    .line 1
    new-instance v0, Lx8/h$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lx8/h;->g:Lx8/h$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lwb/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lx8/h;->a:Landroid/content/Context;

    .line 11
    sget-object p1, Lcom/sand/airdroidkid/common/configs/log/e;->c:Lcom/sand/airdroidkid/common/configs/log/e$a;

    .line 13
    const-string v0, "FCMChannelManager"

    .line 15
    invoke-virtual {p1, v0}, Lcom/sand/airdroidkid/common/configs/log/e$a;->f(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 21
    sget-object p1, Lw8/b$a;->NotInit:Lw8/b$a;

    .line 23
    iput-object p1, p0, Lx8/h;->c:Lw8/b$a;

    .line 25
    const-string p1, ""

    .line 27
    iput-object p1, p0, Lx8/h;->d:Ljava/lang/String;

    .line 29
    iput-object p1, p0, Lx8/h;->f:Ljava/lang/String;

    .line 31
    return-void
.end method

.method private static final A(Lx8/h;Ljava/lang/Exception;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    const-string v1, "getTokenAsync(): OnFailure type:"

    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 25
    sget-object p1, Lw8/b$a;->Failure:Lw8/b$a;

    .line 27
    iput-object p1, p0, Lx8/h;->c:Lw8/b$a;

    .line 29
    return-void
.end method

.method private static final B(Lx8/h;Ljava/lang/String;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 3
    sget-object v1, Lcom/sand/airdroidkid/common/configs/log/k;->a:Lcom/sand/airdroidkid/common/configs/log/k;

    .line 5
    invoke-virtual {v1, p1}, Lcom/sand/airdroidkid/common/configs/log/k;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    const-string v1, "getTokenAsync(): OnSuccess "

    .line 11
    invoke-static {v1, p1, v0}, Lcom/sand/airdroidkid/common/base/q4;->a(Ljava/lang/String;Ljava/lang/String;Lorg/apache/log4j/Logger;)V

    .line 14
    sget-object p1, Lw8/b$a;->Success:Lw8/b$a;

    .line 16
    iput-object p1, p0, Lx8/h;->c:Lw8/b$a;

    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p0
.end method

.method private static final C(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    return-void
.end method

.method public static n(Lx8/h;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lx8/h;->x()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic o(Lx8/h;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lx8/h;->v(Lx8/h;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Lx8/h;Ljava/lang/Exception;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lx8/h;->A(Lx8/h;Ljava/lang/Exception;)V

    .line 4
    return-void
.end method

.method public static synthetic q(Lx8/h;Lcom/google/android/gms/tasks/Task;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lx8/h;->y(Lx8/h;Lcom/google/android/gms/tasks/Task;)V

    .line 4
    return-void
.end method

.method public static synthetic r(Lx8/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lx8/h;->z(Lx8/h;)V

    .line 4
    return-void
.end method

.method public static synthetic s(Lx8/h;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lx8/h;->B(Lx8/h;Ljava/lang/String;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static t(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    return-void
.end method

.method private static final v(Lx8/h;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lw8/b$a;->CompleteFailure:Lw8/b$a;

    .line 3
    iput-object v0, p0, Lx8/h;->c:Lw8/b$a;

    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    return-object p0
.end method

.method private static final w(Lx8/h;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lx8/h;->x()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final x()V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->y()Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->B()Lcom/google/android/gms/tasks/Task;

    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lx8/c;

    .line 11
    invoke-direct {v1, p0}, Lx8/c;-><init>(Lx8/h;)V

    .line 14
    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/Task;->addOnCompleteListener(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lx8/d;

    .line 20
    invoke-direct {v1, p0}, Lx8/d;-><init>(Lx8/h;)V

    .line 23
    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/Task;->addOnCanceledListener(Lcom/google/android/gms/tasks/OnCanceledListener;)Lcom/google/android/gms/tasks/Task;

    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lx8/e;

    .line 29
    invoke-direct {v1, p0}, Lx8/e;-><init>(Lx8/h;)V

    .line 32
    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/Task;->addOnFailureListener(Lcom/google/android/gms/tasks/OnFailureListener;)Lcom/google/android/gms/tasks/Task;

    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Lx8/f;

    .line 38
    invoke-direct {v1, p0}, Lx8/f;-><init>(Lx8/h;)V

    .line 41
    new-instance v2, Lx8/g;

    .line 43
    invoke-direct {v2, v1}, Lx8/g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 46
    invoke-virtual {v0, v2}, Lcom/google/android/gms/tasks/Task;->addOnSuccessListener(Lcom/google/android/gms/tasks/OnSuccessListener;)Lcom/google/android/gms/tasks/Task;

    .line 49
    return-void
.end method

.method private static final y(Lx8/h;Lcom/google/android/gms/tasks/Task;)V
    .locals 4

    .prologue
    .line 1
    const-string v0, "task"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->isSuccessful()Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 12
    sget-object v0, Lw8/b$a;->CompleteFailure:Lw8/b$a;

    .line 14
    iput-object v0, p0, Lx8/h;->c:Lw8/b$a;

    .line 16
    iget-object p0, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 18
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->getException()Ljava/lang/Exception;

    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_0

    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    :goto_0
    const-string v0, "Fetching FCM registration token failed, type:"

    .line 36
    invoke-static {v0, p1, p0}, Lcom/sand/airdroid/j0;->a(Ljava/lang/String;Ljava/lang/String;Lorg/apache/log4j/Logger;)V

    .line 39
    return-void

    .line 40
    :cond_1
    sget-object v0, Lw8/b$a;->CompleteSuccess:Lw8/b$a;

    .line 42
    iput-object v0, p0, Lx8/h;->c:Lw8/b$a;

    .line 44
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Ljava/lang/String;

    .line 50
    if-eqz p1, :cond_2

    .line 52
    iget-object v0, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 54
    sget-object v1, Lcom/sand/airdroidkid/common/configs/log/k;->a:Lcom/sand/airdroidkid/common/configs/log/k;

    .line 56
    invoke-virtual {v1, p1}, Lcom/sand/airdroidkid/common/configs/log/k;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    move-result-object v1

    .line 60
    new-instance v2, Ljava/lang/StringBuilder;

    .line 62
    const-string v3, "Fetching FCM registration token "

    .line 64
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 77
    invoke-virtual {p0, p1}, Lx8/h;->k(Ljava/lang/String;)V

    .line 80
    :cond_2
    return-void
.end method

.method private static final z(Lx8/h;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 3
    const-string v1, "getTokenAsync(): OnCanceled"

    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 8
    sget-object v0, Lw8/b$a;->Cancel:Lw8/b$a;

    .line 10
    iput-object v0, p0, Lx8/h;->c:Lw8/b$a;

    .line 12
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lx8/h;->f:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lx8/h;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public c()Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/sand/airdroidkid/common/components/g2;->m:Lcom/sand/airdroidkid/common/components/g2;

    .line 3
    iget-object v1, p0, Lx8/h;->a:Landroid/content/Context;

    .line 5
    invoke-virtual {v0, v1}, Lcom/sand/airdroidkid/common/components/g2;->M(Landroid/content/Context;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    sget-object v0, Lcom/sand/airdroidkid/common/base/w0;->a:Lcom/sand/airdroidkid/common/base/w0;

    .line 13
    iget-object v1, p0, Lx8/h;->a:Landroid/content/Context;

    .line 15
    invoke-virtual {v0, v1}, Lcom/sand/airdroidkid/common/base/w0;->a(Landroid/content/Context;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public d(Ljava/lang/Object;)Lw8/b;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "appKeyConstants"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p1, Lkotlin/NotImplementedError;

    .line 8
    const-string v0, "An operation is not implemented: Not yet implemented"

    .line 10
    invoke-direct {p1, v0}, Lkotlin/NotImplementedError;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public e(Lw8/a;Ljava/lang/String;)V
    .locals 1
    .param p1    # Lw8/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "channelManager"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "vendorName"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iput-object p2, p0, Lx8/h;->d:Ljava/lang/String;

    .line 13
    iput-object p1, p0, Lx8/h;->e:Lw8/a;

    .line 15
    return-void
.end method

.method public f()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lx8/h;->c:Lw8/b$a;

    .line 3
    sget-object v1, Lx8/h$b;->a:[I

    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v0

    .line 9
    aget v0, v1, v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_0

    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq v0, v2, :cond_0

    .line 17
    const/4 v2, 0x3

    .line 18
    if-eq v0, v2, :cond_0

    .line 20
    const/4 v0, 0x0

    .line 21
    return v0

    .line 22
    :cond_0
    return v1
.end method

.method public g(Lw8/c;)Lw8/b;
    .locals 1
    .param p1    # Lw8/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "receiveHandler"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 8
    const-string v0, "FCM receiver handler is register in Firebase libraries"

    .line 10
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 13
    return-object p0
.end method

.method public getState()Lw8/b$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lx8/h;->c:Lw8/b$a;

    .line 3
    return-object v0
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;)Lw8/b;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "appKey"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p1, "secretKey"

    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object p1, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 13
    const-string p2, "FCM keys is auto import in Firebase libraries"

    .line 15
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 18
    return-object p0
.end method

.method public i(Lw8/d;)Lw8/b;
    .locals 1
    .param p1    # Lw8/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "refreshCallback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 8
    const-string v0, "FCM refresh is register in Firebase libraries"

    .line 10
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 13
    return-object p0
.end method

.method public j()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 3
    const-string v1, "FCM token refresh is build in Firebase libraries"

    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 8
    return-void
.end method

.method public k(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "token"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Lx8/h;->f:Ljava/lang/String;

    .line 8
    iget-object p1, p0, Lx8/h;->e:Lw8/a;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    iget-object v0, p0, Lx8/h;->d:Ljava/lang/String;

    .line 14
    invoke-interface {p1, v0, p0}, Lw8/a;->a(Ljava/lang/String;Lw8/b;)V

    .line 17
    :cond_0
    return-void
.end method

.method public l()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lx8/h;->b:Lorg/apache/log4j/Logger;

    .line 3
    iget-object v1, p0, Lx8/h;->c:Lw8/b$a;

    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 7
    const-string v3, "getTokenAsync "

    .line 9
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 22
    sget-object v0, Lw8/b$a;->Registering:Lw8/b$a;

    .line 24
    iput-object v0, p0, Lx8/h;->c:Lw8/b$a;

    .line 26
    sget-object v1, Lcom/sand/airdroidkid/common/firebase/FirebaseStartup;->a:Lcom/sand/airdroidkid/common/firebase/FirebaseStartup;

    .line 28
    new-instance v2, Lx8/a;

    .line 30
    invoke-direct {v2, p0}, Lx8/a;-><init>(Lx8/h;)V

    .line 33
    new-instance v5, Lx8/b;

    .line 35
    invoke-direct {v5, p0}, Lx8/b;-><init>(Lx8/h;)V

    .line 38
    const/4 v6, 0x2

    .line 39
    const/4 v7, 0x0

    .line 40
    const-wide/16 v3, 0x0

    .line 42
    invoke-static/range {v1 .. v7}, Lcom/sand/airdroidkid/common/firebase/FirebaseStartup;->q(Lcom/sand/airdroidkid/common/firebase/FirebaseStartup;Lkotlin/jvm/functions/Function0;JLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 45
    return-void
.end method

.method public m()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final u()Landroid/content/Context;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lx8/h;->a:Landroid/content/Context;

    .line 3
    return-object v0
.end method
