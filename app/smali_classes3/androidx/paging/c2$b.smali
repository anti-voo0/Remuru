.class abstract Landroidx/paging/c2$b;
.super Ljava/lang/Object;
.source "PageFetcher.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/c2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x40a
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/c2$b$a;,
        Landroidx/paging/c2$b$b;,
        Landroidx/paging/c2$b$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00082\u0018\u00002\u00020\u0001:\u0003\t\u0006\nB\u0011\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u0082\u0001\u0003\u000b\u000c\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/paging/c2$b;",
        "",
        "Landroidx/paging/r1;",
        "loadType",
        "<init>",
        "(Landroidx/paging/r1;)V",
        "a",
        "Landroidx/paging/r1;",
        "()Landroidx/paging/r1;",
        "c",
        "b",
        "Landroidx/paging/c2$b$a;",
        "Landroidx/paging/c2$b$b;",
        "Landroidx/paging/c2$b$c;",
        "paging-common"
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
.field private final a:Landroidx/paging/r1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/paging/r1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/paging/c2$b;->a:Landroidx/paging/r1;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/paging/r1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/paging/c2$b;-><init>(Landroidx/paging/r1;)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/paging/r1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/c2$b;->a:Landroidx/paging/r1;

    .line 3
    return-object v0
.end method
