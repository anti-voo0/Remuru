.class public final Landroidx/compose/runtime/u4;
.super Ljava/lang/Object;
.source "MovableContent.kt"


# annotations
.annotation build Landroidx/compose/runtime/c3;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\t\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/runtime/u4;",
        "",
        "Landroidx/compose/runtime/u7;",
        "slotStorage",
        "<init>",
        "(Landroidx/compose/runtime/u7;)V",
        "",
        "a",
        "()V",
        "Landroidx/compose/runtime/u7;",
        "b",
        "()Landroidx/compose/runtime/u7;",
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


# static fields
.field public static final b:I


# instance fields
.field private final a:Landroidx/compose/runtime/u7;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/u7;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/u7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/u4;->a:Landroidx/compose/runtime/u7;

    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/u4;->a:Landroidx/compose/runtime/u7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/u7;->B()V

    .line 6
    return-void
.end method

.method public final b()Landroidx/compose/runtime/u7;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/u4;->a:Landroidx/compose/runtime/u7;

    .line 3
    return-object v0
.end method
