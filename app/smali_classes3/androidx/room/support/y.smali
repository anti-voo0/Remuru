.class public final Landroidx/room/support/y;
.super Ljava/lang/Object;
.source "PrePackagedCopyOpenHelperFactory.android.kt"

# interfaces
.implements Lv3/e$c;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0000\u0018\u00002\u00020\u0001B3\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0011R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u001c\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Landroidx/room/support/y;",
        "Lv3/e$c;",
        "",
        "copyFromAssetPath",
        "Ljava/io/File;",
        "copyFromFile",
        "Ljava/util/concurrent/Callable;",
        "Ljava/io/InputStream;",
        "copyFromInputStream",
        "delegate",
        "<init>",
        "(Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Lv3/e$c;)V",
        "Lv3/e$b;",
        "configuration",
        "Lv3/e;",
        "a",
        "(Lv3/e$b;)Lv3/e;",
        "Ljava/lang/String;",
        "b",
        "Ljava/io/File;",
        "c",
        "Ljava/util/concurrent/Callable;",
        "d",
        "Lv3/e$c;",
        "room-runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final b:Ljava/io/File;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Lv3/e$c;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Lv3/e$c;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/io/File;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Ljava/util/concurrent/Callable;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lv3/e$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/io/File;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/io/InputStream;",
            ">;",
            "Lv3/e$c;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "delegate"

    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/room/support/y;->a:Ljava/lang/String;

    .line 11
    iput-object p2, p0, Landroidx/room/support/y;->b:Ljava/io/File;

    .line 13
    iput-object p3, p0, Landroidx/room/support/y;->c:Ljava/util/concurrent/Callable;

    .line 15
    iput-object p4, p0, Landroidx/room/support/y;->d:Lv3/e$c;

    .line 17
    return-void
.end method


# virtual methods
.method public a(Lv3/e$b;)Lv3/e;
    .locals 8
    .param p1    # Lv3/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "configuration"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v1, Landroidx/room/support/x;

    .line 8
    iget-object v2, p1, Lv3/e$b;->a:Landroid/content/Context;

    .line 10
    iget-object v3, p0, Landroidx/room/support/y;->a:Ljava/lang/String;

    .line 12
    iget-object v4, p0, Landroidx/room/support/y;->b:Ljava/io/File;

    .line 14
    iget-object v5, p0, Landroidx/room/support/y;->c:Ljava/util/concurrent/Callable;

    .line 16
    iget-object v0, p1, Lv3/e$b;->c:Lv3/e$a;

    .line 18
    iget v6, v0, Lv3/e$a;->a:I

    .line 20
    iget-object v0, p0, Landroidx/room/support/y;->d:Lv3/e$c;

    .line 22
    invoke-interface {v0, p1}, Lv3/e$c;->a(Lv3/e$b;)Lv3/e;

    .line 25
    move-result-object v7

    .line 26
    invoke-direct/range {v1 .. v7}, Landroidx/room/support/x;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILv3/e;)V

    .line 29
    return-object v1
.end method
