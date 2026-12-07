.class public final Lv/h;
.super Ljava/lang/Object;
.source "TransferableContent.kt"


# annotations
.annotation build Landroidx/compose/foundation/w2;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv/h$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u000cB-\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0016\u001a\u0004\u0008\u0012\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lv/h;",
        "",
        "Landroidx/compose/ui/platform/f1;",
        "clipEntry",
        "Landroidx/compose/ui/platform/g1;",
        "clipMetadata",
        "Lv/h$a;",
        "source",
        "Lv/b;",
        "platformTransferableContent",
        "<init>",
        "(Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;ILv/b;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "a",
        "Landroidx/compose/ui/platform/f1;",
        "()Landroidx/compose/ui/platform/f1;",
        "b",
        "Landroidx/compose/ui/platform/g1;",
        "()Landroidx/compose/ui/platform/g1;",
        "c",
        "I",
        "d",
        "()I",
        "Lv/b;",
        "()Lv/b;",
        "foundation"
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
.field private final a:Landroidx/compose/ui/platform/f1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/platform/g1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:I

.field private final d:Lv/b;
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

.method private constructor <init>(Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;ILv/b;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lv/h;->a:Landroidx/compose/ui/platform/f1;

    .line 5
    iput-object p2, p0, Lv/h;->b:Landroidx/compose/ui/platform/g1;

    .line 6
    iput p3, p0, Lv/h;->c:I

    .line 7
    iput-object p4, p0, Lv/h;->d:Lv/b;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;ILv/b;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lv/h;-><init>(Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;ILv/b;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;ILv/b;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lv/h;-><init>(Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;ILv/b;)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/compose/ui/platform/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lv/h;->a:Landroidx/compose/ui/platform/f1;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/compose/ui/platform/g1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lv/h;->b:Landroidx/compose/ui/platform/g1;

    .line 3
    return-object v0
.end method

.method public final c()Lv/b;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lv/h;->d:Lv/b;

    .line 3
    return-object v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lv/h;->c:I

    .line 3
    return v0
.end method
