.class final Landroidx/concurrent/futures/b$c;
.super Ljava/lang/Object;
.source "AbstractResolvableFuture.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/concurrent/futures/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# static fields
.field static final c:Landroidx/concurrent/futures/b$c;

.field static final d:Landroidx/concurrent/futures/b$c;


# instance fields
.field final a:Z

.field final b:Ljava/lang/Throwable;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    sget-boolean v0, Landroidx/concurrent/futures/b;->d:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    sput-object v1, Landroidx/concurrent/futures/b$c;->d:Landroidx/concurrent/futures/b$c;

    .line 8
    sput-object v1, Landroidx/concurrent/futures/b$c;->c:Landroidx/concurrent/futures/b$c;

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Landroidx/concurrent/futures/b$c;

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v0, v2, v1}, Landroidx/concurrent/futures/b$c;-><init>(ZLjava/lang/Throwable;)V

    .line 17
    sput-object v0, Landroidx/concurrent/futures/b$c;->d:Landroidx/concurrent/futures/b$c;

    .line 19
    new-instance v0, Landroidx/concurrent/futures/b$c;

    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-direct {v0, v2, v1}, Landroidx/concurrent/futures/b$c;-><init>(ZLjava/lang/Throwable;)V

    .line 25
    sput-object v0, Landroidx/concurrent/futures/b$c;->c:Landroidx/concurrent/futures/b$c;

    .line 27
    return-void
.end method

.method constructor <init>(ZLjava/lang/Throwable;)V
    .locals 0
    .param p2    # Ljava/lang/Throwable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/concurrent/futures/b$c;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/concurrent/futures/b$c;->b:Ljava/lang/Throwable;

    .line 8
    return-void
.end method
