.class public final Landroidx/compose/foundation/text/m6$a;
.super Ljava/lang/Object;
.source "TextAutoSize.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/m6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J+\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/foundation/text/m6$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/a0;",
        "minFontSize",
        "maxFontSize",
        "stepSize",
        "Landroidx/compose/foundation/text/m6;",
        "a",
        "(JJJ)Landroidx/compose/foundation/text/m6;",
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
.field static final synthetic a:Landroidx/compose/foundation/text/m6$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/m6$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/m6$a;->a:Landroidx/compose/foundation/text/m6$a;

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

.method public static synthetic b(Landroidx/compose/foundation/text/m6$a;JJJILjava/lang/Object;)Landroidx/compose/foundation/text/m6;
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x1

    .line 3
    if-eqz p8, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/text/n6;->a:Landroidx/compose/foundation/text/n6;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/n6;->b()J

    .line 10
    move-result-wide p1

    .line 11
    :cond_0
    move-wide v1, p1

    .line 12
    and-int/lit8 p1, p7, 0x2

    .line 14
    if-eqz p1, :cond_1

    .line 16
    sget-object p1, Landroidx/compose/foundation/text/n6;->a:Landroidx/compose/foundation/text/n6;

    .line 18
    invoke-virtual {p1}, Landroidx/compose/foundation/text/n6;->a()J

    .line 21
    move-result-wide p3

    .line 22
    :cond_1
    move-wide v3, p3

    .line 23
    and-int/lit8 p1, p7, 0x4

    .line 25
    if-eqz p1, :cond_2

    .line 27
    const-wide/high16 p1, 0x3fd0000000000000L    # 0.25

    .line 29
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/b0;->k(D)J

    .line 32
    move-result-wide p5

    .line 33
    :cond_2
    move-object v0, p0

    .line 34
    move-wide v5, p5

    .line 35
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/foundation/text/m6$a;->a(JJJ)Landroidx/compose/foundation/text/m6;

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method


# virtual methods
.method public final a(JJJ)Landroidx/compose/foundation/text/m6;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/k;

    .line 3
    const/4 v7, 0x0

    .line 4
    move-wide v1, p1

    .line 5
    move-wide v3, p3

    .line 6
    move-wide v5, p5

    .line 7
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/k;-><init>(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    return-object v0
.end method
