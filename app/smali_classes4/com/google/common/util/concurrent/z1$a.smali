.class public abstract Lcom/google/common/util/concurrent/z1$a;
.super Ljava/lang/Object;
.source "Monitor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/util/concurrent/z1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# instance fields
.field final a:Lcom/google/common/util/concurrent/z1;
    .annotation build Lf7/m;
    .end annotation
.end field

.field final b:Ljava/util/concurrent/locks/Condition;

.field c:I
    .annotation build Lz5/a;
        value = "monitor.lock"
    .end annotation
.end field

.field d:Lcom/google/common/util/concurrent/z1$a;
    .annotation runtime Ltb/a;
    .end annotation

    .annotation build Lz5/a;
        value = "monitor.lock"
    .end annotation
.end field


# direct methods
.method protected constructor <init>(Lcom/google/common/util/concurrent/z1;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "monitor"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/common/util/concurrent/z1$a;->c:I

    .line 7
    const-string v0, "monitor"

    .line 9
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    iput-object p1, p0, Lcom/google/common/util/concurrent/z1$a;->a:Lcom/google/common/util/concurrent/z1;

    .line 14
    invoke-static {p1}, Lcom/google/common/util/concurrent/z1;->a(Lcom/google/common/util/concurrent/z1;)Ljava/util/concurrent/locks/ReentrantLock;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantLock;->newCondition()Ljava/util/concurrent/locks/Condition;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/google/common/util/concurrent/z1$a;->b:Ljava/util/concurrent/locks/Condition;

    .line 24
    return-void
.end method


# virtual methods
.method public abstract a()Z
.end method
