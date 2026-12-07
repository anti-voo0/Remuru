.class public final Landroidx/compose/foundation/layout/s9$a;
.super Ljava/lang/Object;
.source "WindowInsetsConnection.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/layout/s9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0008\u0004\n\u0002\u0008\u0004\n\u0002\u0008\u0004\n\u0002\u0008\u0005*\u0004\u000b\u000f\u0013\u0017\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/s9$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/foundation/layout/cc;",
        "side",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/foundation/layout/s9;",
        "a",
        "(ILandroidx/compose/ui/unit/x;)Landroidx/compose/foundation/layout/s9;",
        "androidx/compose/foundation/layout/s9$a$b",
        "b",
        "Landroidx/compose/foundation/layout/s9$a$b;",
        "LeftSideCalculator",
        "androidx/compose/foundation/layout/s9$a$d",
        "c",
        "Landroidx/compose/foundation/layout/s9$a$d;",
        "TopSideCalculator",
        "androidx/compose/foundation/layout/s9$a$c",
        "d",
        "Landroidx/compose/foundation/layout/s9$a$c;",
        "RightSideCalculator",
        "androidx/compose/foundation/layout/s9$a$a",
        "e",
        "Landroidx/compose/foundation/layout/s9$a$a;",
        "BottomSideCalculator",
        "foundation-layout"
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
.field static final synthetic a:Landroidx/compose/foundation/layout/s9$a;

.field private static final b:Landroidx/compose/foundation/layout/s9$a$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/compose/foundation/layout/s9$a$d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/foundation/layout/s9$a$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Landroidx/compose/foundation/layout/s9$a$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/s9$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/layout/s9$a;->a:Landroidx/compose/foundation/layout/s9$a;

    .line 8
    new-instance v0, Landroidx/compose/foundation/layout/s9$a$b;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/compose/foundation/layout/s9$a;->b:Landroidx/compose/foundation/layout/s9$a$b;

    .line 15
    new-instance v0, Landroidx/compose/foundation/layout/s9$a$d;

    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    sput-object v0, Landroidx/compose/foundation/layout/s9$a;->c:Landroidx/compose/foundation/layout/s9$a$d;

    .line 22
    new-instance v0, Landroidx/compose/foundation/layout/s9$a$c;

    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    sput-object v0, Landroidx/compose/foundation/layout/s9$a;->d:Landroidx/compose/foundation/layout/s9$a$c;

    .line 29
    new-instance v0, Landroidx/compose/foundation/layout/s9$a$a;

    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 34
    sput-object v0, Landroidx/compose/foundation/layout/s9$a;->e:Landroidx/compose/foundation/layout/s9$a$a;

    .line 36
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


# virtual methods
.method public final a(ILandroidx/compose/ui/unit/x;)Landroidx/compose/foundation/layout/s9;
    .locals 2
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/cc;->b:Landroidx/compose/foundation/layout/cc$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->h()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    sget-object p1, Landroidx/compose/foundation/layout/s9$a;->b:Landroidx/compose/foundation/layout/s9$a$b;

    .line 14
    return-object p1

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->k()I

    .line 21
    move-result v1

    .line 22
    if-ne p1, v1, :cond_1

    .line 24
    sget-object p1, Landroidx/compose/foundation/layout/s9$a;->c:Landroidx/compose/foundation/layout/s9$a$d;

    .line 26
    return-object p1

    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->i()I

    .line 33
    move-result v1

    .line 34
    if-ne p1, v1, :cond_2

    .line 36
    sget-object p1, Landroidx/compose/foundation/layout/s9$a;->d:Landroidx/compose/foundation/layout/s9$a$c;

    .line 38
    return-object p1

    .line 39
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->e()I

    .line 45
    move-result v1

    .line 46
    if-ne p1, v1, :cond_3

    .line 48
    sget-object p1, Landroidx/compose/foundation/layout/s9$a;->e:Landroidx/compose/foundation/layout/s9$a$a;

    .line 50
    return-object p1

    .line 51
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->j()I

    .line 57
    move-result v1

    .line 58
    if-ne p1, v1, :cond_5

    .line 60
    sget-object p1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 62
    if-ne p2, p1, :cond_4

    .line 64
    sget-object p1, Landroidx/compose/foundation/layout/s9$a;->b:Landroidx/compose/foundation/layout/s9$a$b;

    .line 66
    return-object p1

    .line 67
    :cond_4
    sget-object p1, Landroidx/compose/foundation/layout/s9$a;->d:Landroidx/compose/foundation/layout/s9$a$c;

    .line 69
    return-object p1

    .line 70
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    invoke-static {}, Landroidx/compose/foundation/layout/cc;->f()I

    .line 76
    move-result v0

    .line 77
    if-ne p1, v0, :cond_7

    .line 79
    sget-object p1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 81
    if-ne p2, p1, :cond_6

    .line 83
    sget-object p1, Landroidx/compose/foundation/layout/s9$a;->d:Landroidx/compose/foundation/layout/s9$a$c;

    .line 85
    return-object p1

    .line 86
    :cond_6
    sget-object p1, Landroidx/compose/foundation/layout/s9$a;->b:Landroidx/compose/foundation/layout/s9$a$b;

    .line 88
    return-object p1

    .line 89
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 91
    const-string p2, "Only Left, Top, Right, Bottom, Start and End are allowed"

    .line 93
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 96
    throw p1
.end method
