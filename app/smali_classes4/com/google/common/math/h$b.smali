.class abstract enum Lcom/google/common/math/h$b;
.super Ljava/lang/Enum;
.source "LongMath.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/math/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x440a
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/common/math/h$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/common/math/h$b;

.field public static final enum LARGE:Lcom/google/common/math/h$b;

.field public static final enum SMALL:Lcom/google/common/math/h$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/math/h$b$a;

    .line 3
    const-string v1, "SMALL"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/google/common/math/h$b$a;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/google/common/math/h$b;->SMALL:Lcom/google/common/math/h$b;

    .line 11
    new-instance v0, Lcom/google/common/math/h$b$b;

    .line 13
    const-string v1, "LARGE"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/google/common/math/h$b$b;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Lcom/google/common/math/h$b;->LARGE:Lcom/google/common/math/h$b;

    .line 21
    invoke-static {}, Lcom/google/common/math/h$b;->a()[Lcom/google/common/math/h$b;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/google/common/math/h$b;->$VALUES:[Lcom/google/common/math/h$b;

    .line 27
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "$enum$name",
            "$enum$ordinal"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method constructor <init>(Ljava/lang/String;ILcom/google/common/math/h$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method private static synthetic a()[Lcom/google/common/math/h$b;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/math/h$b;->SMALL:Lcom/google/common/math/h$b;

    .line 3
    sget-object v1, Lcom/google/common/math/h$b;->LARGE:Lcom/google/common/math/h$b;

    .line 5
    filled-new-array {v0, v1}, [Lcom/google/common/math/h$b;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private c(JJJ)J
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "a",
            "p",
            "m"
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x1

    .line 3
    move-wide v5, p1

    .line 4
    move-wide v3, v0

    .line 5
    :goto_0
    const-wide/16 p1, 0x0

    .line 7
    cmp-long v2, p3, p1

    .line 9
    if-eqz v2, :cond_1

    .line 11
    and-long v7, p3, v0

    .line 13
    cmp-long p1, v7, p1

    .line 15
    move-object v2, p0

    .line 16
    move-wide v7, p5

    .line 17
    if-eqz p1, :cond_0

    .line 19
    invoke-virtual/range {v2 .. v8}, Lcom/google/common/math/h$b;->b(JJJ)J

    .line 22
    move-result-wide v3

    .line 23
    :cond_0
    invoke-virtual {p0, v5, v6, v7, v8}, Lcom/google/common/math/h$b;->d(JJ)J

    .line 26
    move-result-wide v5

    .line 27
    const/4 p1, 0x1

    .line 28
    shr-long/2addr p3, p1

    .line 29
    move-wide p5, v7

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move-object v2, p0

    .line 32
    return-wide v3
.end method

.method static e(JJ)Z
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "base",
            "n"
        }
    .end annotation

    .prologue
    .line 1
    const-wide v0, 0xb504f333L

    .line 6
    cmp-long v0, p2, v0

    .line 8
    if-gtz v0, :cond_0

    .line 10
    sget-object v0, Lcom/google/common/math/h$b;->SMALL:Lcom/google/common/math/h$b;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v0, Lcom/google/common/math/h$b;->LARGE:Lcom/google/common/math/h$b;

    .line 15
    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/google/common/math/h$b;->f(JJ)Z

    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method private f(JJ)Z
    .locals 12
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "base",
            "n"
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v7, 0x1

    .line 3
    sub-long v9, p3, v7

    .line 5
    invoke-static {v9, v10}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 8
    move-result v11

    .line 9
    shr-long v3, v9, v11

    .line 11
    rem-long v1, p1, p3

    .line 13
    const-wide/16 p1, 0x0

    .line 15
    cmp-long p1, v1, p1

    .line 17
    const/4 p2, 0x1

    .line 18
    if-nez p1, :cond_0

    .line 20
    return p2

    .line 21
    :cond_0
    move-object v0, p0

    .line 22
    move-wide v5, p3

    .line 23
    invoke-direct/range {v0 .. v6}, Lcom/google/common/math/h$b;->c(JJJ)J

    .line 26
    move-result-wide v1

    .line 27
    cmp-long p1, v1, v7

    .line 29
    if-nez p1, :cond_1

    .line 31
    return p2

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    move v3, p1

    .line 34
    :goto_0
    cmp-long v4, v1, v9

    .line 36
    if-eqz v4, :cond_3

    .line 38
    add-int/2addr v3, p2

    .line 39
    if-ne v3, v11, :cond_2

    .line 41
    return p1

    .line 42
    :cond_2
    invoke-virtual {p0, v1, v2, v5, v6}, Lcom/google/common/math/h$b;->d(JJ)J

    .line 45
    move-result-wide v1

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    return p2
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/common/math/h$b;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            "name"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/common/math/h$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/common/math/h$b;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/common/math/h$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/math/h$b;->$VALUES:[Lcom/google/common/math/h$b;

    .line 3
    invoke-virtual {v0}, [Lcom/google/common/math/h$b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/common/math/h$b;

    .line 9
    return-object v0
.end method


# virtual methods
.method abstract b(JJJ)J
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "a",
            "b",
            "m"
        }
    .end annotation
.end method

.method abstract d(JJ)J
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "a",
            "m"
        }
    .end annotation
.end method
