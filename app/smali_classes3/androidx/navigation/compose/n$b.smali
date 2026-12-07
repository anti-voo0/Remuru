.class public final Landroidx/navigation/compose/n$b;
.super Landroidx/navigation/a2;
.source "DialogNavigator.kt"

# interfaces
.implements Landroidx/navigation/v;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation build Landroidx/navigation/a2$a;
    value = Landroidx/compose/runtime/q;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/navigation/compose/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B2\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0002\u0008\n\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R+\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0002\u0008\n8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/navigation/compose/n$b;",
        "Landroidx/navigation/a2;",
        "Landroidx/navigation/v;",
        "Landroidx/navigation/compose/n;",
        "navigator",
        "Landroidx/compose/ui/window/l;",
        "dialogProperties",
        "Lkotlin/Function1;",
        "Landroidx/navigation/p0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "<init>",
        "(Landroidx/navigation/compose/n;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V",
        "h",
        "Landroidx/compose/ui/window/l;",
        "w0",
        "()Landroidx/compose/ui/window/l;",
        "i",
        "Lkotlin/jvm/functions/Function3;",
        "v0",
        "()Lkotlin/jvm/functions/Function3;",
        "navigation-compose_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final j:I = 0x8


# instance fields
.field private final h:Landroidx/compose/ui/window/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/navigation/p0;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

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

.method public constructor <init>(Landroidx/navigation/compose/n;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V
    .locals 0
    .param p1    # Landroidx/navigation/compose/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/window/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/compose/n;",
            "Landroidx/compose/ui/window/l;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/navigation/p0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0, p1}, Landroidx/navigation/a2;-><init>(Landroidx/navigation/t3;)V

    .line 4
    iput-object p2, p0, Landroidx/navigation/compose/n$b;->h:Landroidx/compose/ui/window/l;

    .line 5
    iput-object p3, p0, Landroidx/navigation/compose/n$b;->i:Lkotlin/jvm/functions/Function3;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/navigation/compose/n;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    .line 1
    new-instance v0, Landroidx/compose/ui/window/l;

    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/window/l;-><init>(ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object p2, v0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/navigation/compose/n$b;-><init>(Landroidx/navigation/compose/n;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V

    return-void
.end method


# virtual methods
.method public final v0()Lkotlin/jvm/functions/Function3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/navigation/p0;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/n$b;->i:Lkotlin/jvm/functions/Function3;

    .line 3
    return-object v0
.end method

.method public final w0()Landroidx/compose/ui/window/l;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/n$b;->h:Landroidx/compose/ui/window/l;

    .line 3
    return-object v0
.end method
