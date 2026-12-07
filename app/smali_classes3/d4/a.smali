.class public final Ld4/a;
.super Ljava/lang/Object;
.source "WindowAreaAdapter.kt"


# annotations
.annotation build Landroidx/window/core/f;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Ld4/a;",
        "",
        "<init>",
        "()V",
        "",
        "status",
        "",
        "sessionActive",
        "vendorApiLevel",
        "Landroidx/window/area/g$b;",
        "a",
        "(IZI)Landroidx/window/area/g$b;",
        "window_release"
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
.field public static final a:Ld4/a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ld4/a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Ld4/a;->a:Ld4/a;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic b(Ld4/a;IZIILjava/lang/Object;)Landroidx/window/area/g$b;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    if-eqz p4, :cond_1

    .line 10
    sget-object p3, Landroidx/window/core/h;->a:Landroidx/window/core/h;

    .line 12
    invoke-virtual {p3}, Landroidx/window/core/h;->a()I

    .line 15
    move-result p3

    .line 16
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Ld4/a;->a(IZI)Landroidx/window/area/g$b;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method


# virtual methods
.method public final a(IZI)Landroidx/window/area/g$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    if-gt p3, v0, :cond_0

    .line 4
    sget-object p3, Ld4/b;->a:Ld4/b;

    .line 6
    invoke-virtual {p3, p1, p2}, Ld4/b;->a(IZ)Landroidx/window/area/g$b;

    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :cond_0
    sget-object p2, Ld4/c;->a:Ld4/c;

    .line 13
    invoke-virtual {p2, p1}, Ld4/c;->a(I)Landroidx/window/area/g$b;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
