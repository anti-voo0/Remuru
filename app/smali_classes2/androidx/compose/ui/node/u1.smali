.class public final Landroidx/compose/ui/node/u1;
.super Ljava/lang/Object;
.source "ObserverModifierNode.kt"

# interfaces
.implements Landroidx/compose/ui/node/a2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/u1$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000 \u00082\u00020\u0001:\u0001\u0008B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/compose/ui/node/u1;",
        "Landroidx/compose/ui/node/a2;",
        "Landroidx/compose/ui/node/s1;",
        "observerNode",
        "<init>",
        "(Landroidx/compose/ui/node/s1;)V",
        "a",
        "Landroidx/compose/ui/node/s1;",
        "b",
        "()Landroidx/compose/ui/node/s1;",
        "",
        "E3",
        "()Z",
        "isValidOwnerScope",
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
.field public static final b:Landroidx/compose/ui/node/u1$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I = 0x8

.field private static final d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/node/u1;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/compose/ui/node/s1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/u1$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/node/u1;->b:Landroidx/compose/ui/node/u1$b;

    .line 8
    sget-object v0, Landroidx/compose/ui/node/u1$a;->b:Landroidx/compose/ui/node/u1$a;

    .line 10
    sput-object v0, Landroidx/compose/ui/node/u1;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/node/s1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/s1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/node/u1;->a:Landroidx/compose/ui/node/s1;

    .line 6
    return-void
.end method

.method public static final synthetic a()Lkotlin/jvm/functions/Function1;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/u1;->d:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method


# virtual methods
.method public E3()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u1;->a:Landroidx/compose/ui/node/s1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final b()Landroidx/compose/ui/node/s1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u1;->a:Landroidx/compose/ui/node/s1;

    .line 3
    return-object v0
.end method
