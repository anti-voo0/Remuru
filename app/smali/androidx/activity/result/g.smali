.class public final Landroidx/activity/result/g;
.super Landroidx/activity/result/i;
.source "ActivityResultCaller.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<I:",
        "Ljava/lang/Object;",
        "O:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/activity/result/i<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\u0000\u0018\u0000*\u0004\u0008\u0000\u0010\u0001*\u0004\u0008\u0001\u0010\u00022\u0008\u0012\u0004\u0012\u00020\u00040\u0003B1\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\u0008\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u0008\u001a\u00028\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\'\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00068BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u0017R&\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00068\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010\u0015\u001a\u0004\u0008\u0012\u0010\u0017\u00a8\u0006!"
    }
    d2 = {
        "Landroidx/activity/result/g;",
        "I",
        "O",
        "Landroidx/activity/result/i;",
        "",
        "launcher",
        "Lb/a;",
        "callerContract",
        "callerInput",
        "<init>",
        "(Landroidx/activity/result/i;Lb/a;Ljava/lang/Object;)V",
        "input",
        "Landroidx/core/app/g;",
        "options",
        "i",
        "(Lkotlin/Unit;Landroidx/core/app/g;)V",
        "d",
        "()V",
        "a",
        "Landroidx/activity/result/i;",
        "b",
        "Lb/a;",
        "f",
        "()Lb/a;",
        "c",
        "Ljava/lang/Object;",
        "g",
        "()Ljava/lang/Object;",
        "Lkotlin/Lazy;",
        "h",
        "resultContract",
        "e",
        "contract",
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
.field private final a:Landroidx/activity/result/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/i<",
            "TI;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lb/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/a<",
            "TI;TO;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TI;"
        }
    .end annotation
.end field

.field private final d:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Lb/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/a<",
            "Lkotlin/Unit;",
            "TO;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/activity/result/i;Lb/a;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Landroidx/activity/result/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lb/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/activity/result/i<",
            "TI;>;",
            "Lb/a<",
            "TI;TO;>;TI;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "launcher"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "callerContract"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Landroidx/activity/result/i;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/activity/result/g;->a:Landroidx/activity/result/i;

    .line 16
    iput-object p2, p0, Landroidx/activity/result/g;->b:Lb/a;

    .line 18
    iput-object p3, p0, Landroidx/activity/result/g;->c:Ljava/lang/Object;

    .line 20
    new-instance p1, Landroidx/activity/result/f;

    .line 22
    invoke-direct {p1, p0}, Landroidx/activity/result/f;-><init>(Landroidx/activity/result/g;)V

    .line 25
    invoke-static {p1}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Landroidx/activity/result/g;->d:Lkotlin/Lazy;

    .line 31
    invoke-direct {p0}, Landroidx/activity/result/g;->h()Lb/a;

    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Landroidx/activity/result/g;->e:Lb/a;

    .line 37
    return-void
.end method

.method public static e(Landroidx/activity/result/g;)Landroidx/activity/result/g$a;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/activity/result/g$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/activity/result/g$a;-><init>(Landroidx/activity/result/g;)V

    .line 6
    return-object v0
.end method

.method private final h()Lb/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb/a<",
            "Lkotlin/Unit;",
            "TO;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/g;->d:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lb/a;

    .line 9
    return-object v0
.end method

.method private static final j(Landroidx/activity/result/g;)Landroidx/activity/result/g$a;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/activity/result/g$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/activity/result/g$a;-><init>(Landroidx/activity/result/g;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public a()Lb/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb/a<",
            "Lkotlin/Unit;",
            "TO;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/g;->e:Lb/a;

    .line 3
    return-object v0
.end method

.method public bridge synthetic c(Ljava/lang/Object;Landroidx/core/app/g;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/activity/result/g;->i(Lkotlin/Unit;Landroidx/core/app/g;)V

    .line 6
    return-void
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/g;->a:Landroidx/activity/result/i;

    .line 3
    invoke-virtual {v0}, Landroidx/activity/result/i;->d()V

    .line 6
    return-void
.end method

.method public final f()Lb/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb/a<",
            "TI;TO;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/g;->b:Lb/a;

    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TI;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/g;->c:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public i(Lkotlin/Unit;Landroidx/core/app/g;)V
    .locals 1
    .param p1    # Lkotlin/Unit;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/core/app/g;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Landroidx/activity/result/g;->a:Landroidx/activity/result/i;

    .line 8
    iget-object v0, p0, Landroidx/activity/result/g;->c:Ljava/lang/Object;

    .line 10
    invoke-virtual {p1, v0, p2}, Landroidx/activity/result/i;->c(Ljava/lang/Object;Landroidx/core/app/g;)V

    .line 13
    return-void
.end method
