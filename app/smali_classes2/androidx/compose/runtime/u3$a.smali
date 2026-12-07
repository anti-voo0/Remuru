.class public final Landroidx/compose/runtime/u3$a;
.super Ljava/lang/Object;
.source "LinkComposer.kt"

# interfaces
.implements Landroidx/compose/runtime/f7;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/u3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\tR\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/runtime/u3$a;",
        "Landroidx/compose/runtime/f7;",
        "Landroidx/compose/runtime/u3$b;",
        "Landroidx/compose/runtime/u3;",
        "ref",
        "<init>",
        "(Landroidx/compose/runtime/u3$b;)V",
        "",
        "j",
        "()V",
        "q",
        "w",
        "a",
        "Landroidx/compose/runtime/u3$b;",
        "()Landroidx/compose/runtime/u3$b;",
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
.field public static final b:I = 0x8


# instance fields
.field private final a:Landroidx/compose/runtime/u3$b;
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

.method public constructor <init>(Landroidx/compose/runtime/u3$b;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/u3$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/u3$a;->a:Landroidx/compose/runtime/u3$b;

    .line 6
    return-void
.end method


# virtual methods
.method public final a()Landroidx/compose/runtime/u3$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/u3$a;->a:Landroidx/compose/runtime/u3$b;

    .line 3
    return-object v0
.end method

.method public j()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public q()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/u3$a;->a:Landroidx/compose/runtime/u3$b;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/u3$b;->C()V

    .line 6
    return-void
.end method

.method public w()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/u3$a;->a:Landroidx/compose/runtime/u3$b;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/u3$b;->C()V

    .line 6
    return-void
.end method
