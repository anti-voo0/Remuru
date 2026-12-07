.class public final Landroidx/compose/ui/platform/u2$b;
.super Ljava/lang/Object;
.source "LifecycleRetainedValuesStoreOwner.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/platform/u2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u0015\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\r\u0010\n\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\u0003R\u0014\u0010\u000f\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0011\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0016\u0010\u0018\"\u0004\u0008\u0019\u0010\u001aR(\u0010!\u001a\u0004\u0018\u00010\u001c2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u001e\"\u0004\u0008\u001f\u0010 \u00a8\u0006\""
    }
    d2 = {
        "Landroidx/compose/ui/platform/u2$b;",
        "",
        "<init>",
        "()V",
        "",
        "h",
        "Landroidx/compose/ui/platform/u2$a;",
        "frameEndScheduler",
        "i",
        "(Landroidx/compose/ui/platform/u2$a;)V",
        "d",
        "e",
        "Landroidx/compose/ui/platform/t2;",
        "a",
        "Landroidx/compose/ui/platform/t2;",
        "_retainedValuesStore",
        "Landroidx/compose/runtime/retain/z;",
        "b",
        "Landroidx/compose/runtime/retain/z;",
        "()Landroidx/compose/runtime/retain/z;",
        "retainedValuesStore",
        "",
        "c",
        "Z",
        "()Z",
        "g",
        "(Z)V",
        "isInUse",
        "Landroidx/compose/runtime/m;",
        "value",
        "Landroidx/compose/runtime/m;",
        "f",
        "(Landroidx/compose/runtime/m;)V",
        "endRetainCancellationHandle",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final e:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/platform/t2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/retain/z;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Z

.field private d:Landroidx/compose/runtime/m;
    .annotation build Lqd/m;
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
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/ui/platform/t2;

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2, v1}, Landroidx/compose/ui/platform/t2;-><init>(Landroidx/compose/runtime/retain/f;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    iput-object v0, p0, Landroidx/compose/ui/platform/u2$b;->a:Landroidx/compose/ui/platform/t2;

    .line 13
    iput-object v0, p0, Landroidx/compose/ui/platform/u2$b;->b:Landroidx/compose/runtime/retain/z;

    .line 15
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/platform/u2$b;)Landroidx/compose/ui/platform/t2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/u2$b;->a:Landroidx/compose/ui/platform/t2;

    .line 3
    return-object p0
.end method

.method private final f(Landroidx/compose/runtime/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/u2$b;->d:Landroidx/compose/runtime/m;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/runtime/m;->cancel()V

    .line 8
    :cond_0
    iput-object p1, p0, Landroidx/compose/ui/platform/u2$b;->d:Landroidx/compose/runtime/m;

    .line 10
    return-void
.end method


# virtual methods
.method public final b()Landroidx/compose/runtime/retain/z;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/u2$b;->b:Landroidx/compose/runtime/retain/z;

    .line 3
    return-object v0
.end method

.method public final c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/u2$b;->c:Z

    .line 3
    return v0
.end method

.method public final d()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/u2$b;->f(Landroidx/compose/runtime/m;)V

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/u2$b;->a:Landroidx/compose/ui/platform/t2;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/platform/t2;->e()V

    .line 10
    return-void
.end method

.method public final e()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/platform/u2$b;->c:Z

    .line 4
    return-void
.end method

.method public final g(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/platform/u2$b;->c:Z

    .line 3
    return-void
.end method

.method public final h()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/u2$b;->a:Landroidx/compose/ui/platform/t2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/t2;->h()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/platform/u2$b;->a:Landroidx/compose/ui/platform/t2;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/platform/t2;->i()V

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/u2$b;->f(Landroidx/compose/runtime/m;)V

    .line 19
    return-void
.end method

.method public final i(Landroidx/compose/ui/platform/u2$a;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/platform/u2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/u2$b;->a:Landroidx/compose/ui/platform/t2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/t2;->h()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    :try_start_0
    new-instance v0, Landroidx/compose/ui/platform/u2$b$a;

    .line 11
    invoke-direct {v0, p0}, Landroidx/compose/ui/platform/u2$b$a;-><init>(Landroidx/compose/ui/platform/u2$b;)V

    .line 14
    invoke-interface {p1, v0}, Landroidx/compose/ui/platform/u2$a;->j(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;

    .line 17
    move-result-object p1
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    goto :goto_0

    .line 19
    :catch_0
    iget-object p1, p0, Landroidx/compose/ui/platform/u2$b;->a:Landroidx/compose/ui/platform/t2;

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/platform/t2;->f()V

    .line 24
    const/4 p1, 0x0

    .line 25
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/u2$b;->f(Landroidx/compose/runtime/m;)V

    .line 28
    :cond_0
    return-void
.end method
