.class final Landroidx/compose/runtime/w6$b;
.super Ljava/lang/Object;
.source "Recomposer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/w6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\u0008J\r\u0010\n\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u0008R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u000bR!\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00060\u000c\u00a2\u0006\u0002\u0008\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/runtime/w6$b;",
        "",
        "Landroidx/compose/runtime/p0;",
        "composition",
        "<init>",
        "(Landroidx/compose/runtime/p0;)V",
        "",
        "a",
        "()V",
        "c",
        "b",
        "Landroidx/compose/runtime/p0;",
        "Lkotlin/Function0;",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/jvm/functions/Function2;",
        "composable",
        "runtime"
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
.field private final a:Landroidx/compose/runtime/p0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/p0;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/w6$b;->a:Landroidx/compose/runtime/p0;

    .line 6
    invoke-virtual {p1}, Landroidx/compose/runtime/p0;->H()Lkotlin/jvm/functions/Function2;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Landroidx/compose/runtime/w6$b;->b:Lkotlin/jvm/functions/Function2;

    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w6$b;->a:Landroidx/compose/runtime/p0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/p0;->X()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/runtime/w6$b;->a:Landroidx/compose/runtime/p0;

    .line 11
    sget-object v1, Landroidx/compose/runtime/x;->a:Landroidx/compose/runtime/x;

    .line 13
    invoke-virtual {v1}, Landroidx/compose/runtime/x;->b()Lkotlin/jvm/functions/Function2;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/p0;->c(Lkotlin/jvm/functions/Function2;)V

    .line 20
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w6$b;->a:Landroidx/compose/runtime/p0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/p0;->X()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/runtime/w6$b;->a:Landroidx/compose/runtime/p0;

    .line 11
    iget-object v1, p0, Landroidx/compose/runtime/w6$b;->b:Lkotlin/jvm/functions/Function2;

    .line 13
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/p0;->c(Lkotlin/jvm/functions/Function2;)V

    .line 16
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w6$b;->a:Landroidx/compose/runtime/p0;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/w6$b;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/p0;->c0(Lkotlin/jvm/functions/Function2;)V

    .line 8
    return-void
.end method
