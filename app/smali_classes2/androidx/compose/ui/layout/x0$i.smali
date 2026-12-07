.class public final Landroidx/compose/ui/layout/x0$i;
.super Ljava/lang/Object;
.source "SubcomposeLayout.kt"

# interfaces
.implements Landroidx/compose/ui/layout/q2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/x0;->S(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/m3$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0008*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "androidx/compose/ui/layout/x0$i",
        "Landroidx/compose/ui/layout/q2;",
        "Landroidx/compose/runtime/p7;",
        "shouldPause",
        "",
        "c",
        "(Landroidx/compose/runtime/p7;)Z",
        "Landroidx/compose/ui/layout/m3$b;",
        "apply",
        "()Landroidx/compose/ui/layout/m3$b;",
        "",
        "cancel",
        "()V",
        "a",
        "Z",
        "b",
        "()Z",
        "isComplete",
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


# instance fields
.field private final a:Z

.field final synthetic b:Landroidx/compose/ui/layout/x0;

.field final synthetic c:Ljava/lang/Object;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/x0;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/x0$i;->b:Landroidx/compose/ui/layout/x0;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/layout/x0$i;->c:Ljava/lang/Object;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Landroidx/compose/ui/layout/x0$i;->a:Z

    .line 11
    return-void
.end method


# virtual methods
.method public apply()Landroidx/compose/ui/layout/m3$b;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/x0$i;->b:Landroidx/compose/ui/layout/x0;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/layout/x0$i;->c:Ljava/lang/Object;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/layout/x0;->d(Landroidx/compose/ui/layout/x0;Ljava/lang/Object;)Landroidx/compose/ui/layout/m3$b;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/layout/x0$i;->a:Z

    .line 3
    return v0
.end method

.method public c(Landroidx/compose/runtime/p7;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public cancel()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
