.class public final Landroidx/navigation/g$c;
.super Ljava/lang/Object;
.source "ActivityNavigator.android.kt"

# interfaces
.implements Landroidx/navigation/t3$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/navigation/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/g$c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u0001:\u0001\u0008B\u001b\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000c\u001a\u0004\u0008\u0008\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/navigation/g$c;",
        "Landroidx/navigation/t3$a;",
        "",
        "flags",
        "Landroidx/core/app/g;",
        "activityOptions",
        "<init>",
        "(ILandroidx/core/app/g;)V",
        "a",
        "I",
        "b",
        "()I",
        "Landroidx/core/app/g;",
        "()Landroidx/core/app/g;",
        "navigation-runtime_release"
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
.field private final a:I

.field private final b:Landroidx/core/app/g;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILandroidx/core/app/g;)V
    .locals 0
    .param p2    # Landroidx/core/app/g;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/navigation/g$c;->a:I

    .line 6
    iput-object p2, p0, Landroidx/navigation/g$c;->b:Landroidx/core/app/g;

    .line 8
    return-void
.end method


# virtual methods
.method public final a()Landroidx/core/app/g;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/g$c;->b:Landroidx/core/app/g;

    .line 3
    return-object v0
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/navigation/g$c;->a:I

    .line 3
    return v0
.end method
