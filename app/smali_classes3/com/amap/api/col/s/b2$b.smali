.class public final enum Lcom/amap/api/col/s/b2$b;
.super Ljava/lang/Enum;
.source "Request.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/amap/api/col/s/b2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/amap/api/col/s/b2$b;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lcom/amap/api/col/s/b2$b;

.field public static final enum b:Lcom/amap/api/col/s/b2$b;

.field public static final enum c:Lcom/amap/api/col/s/b2$b;

.field public static final enum d:Lcom/amap/api/col/s/b2$b;

.field public static final enum e:Lcom/amap/api/col/s/b2$b;

.field public static final enum f:Lcom/amap/api/col/s/b2$b;

.field public static final enum g:Lcom/amap/api/col/s/b2$b;

.field private static final synthetic i:[Lcom/amap/api/col/s/b2$b;


# instance fields
.field private h:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .prologue
    .line 1
    new-instance v0, Lcom/amap/api/col/s/b2$b;

    .line 3
    const-string v1, "FIRST_NONDEGRADE"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/amap/api/col/s/b2$b;-><init>(Ljava/lang/String;II)V

    .line 9
    sput-object v0, Lcom/amap/api/col/s/b2$b;->a:Lcom/amap/api/col/s/b2$b;

    .line 11
    new-instance v1, Lcom/amap/api/col/s/b2$b;

    .line 13
    const-string v2, "NEVER_GRADE"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lcom/amap/api/col/s/b2$b;-><init>(Ljava/lang/String;II)V

    .line 19
    sput-object v1, Lcom/amap/api/col/s/b2$b;->b:Lcom/amap/api/col/s/b2$b;

    .line 21
    new-instance v2, Lcom/amap/api/col/s/b2$b;

    .line 23
    const-string v3, "DEGRADE_BYERROR"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lcom/amap/api/col/s/b2$b;-><init>(Ljava/lang/String;II)V

    .line 29
    sput-object v2, Lcom/amap/api/col/s/b2$b;->c:Lcom/amap/api/col/s/b2$b;

    .line 31
    new-instance v3, Lcom/amap/api/col/s/b2$b;

    .line 33
    const-string v4, "DEGRADE_ONLY"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lcom/amap/api/col/s/b2$b;-><init>(Ljava/lang/String;II)V

    .line 39
    sput-object v3, Lcom/amap/api/col/s/b2$b;->d:Lcom/amap/api/col/s/b2$b;

    .line 41
    new-instance v4, Lcom/amap/api/col/s/b2$b;

    .line 43
    const-string v5, "FIX_NONDEGRADE"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, Lcom/amap/api/col/s/b2$b;-><init>(Ljava/lang/String;II)V

    .line 49
    sput-object v4, Lcom/amap/api/col/s/b2$b;->e:Lcom/amap/api/col/s/b2$b;

    .line 51
    new-instance v5, Lcom/amap/api/col/s/b2$b;

    .line 53
    const-string v6, "FIX_DEGRADE_BYERROR"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7}, Lcom/amap/api/col/s/b2$b;-><init>(Ljava/lang/String;II)V

    .line 59
    sput-object v5, Lcom/amap/api/col/s/b2$b;->f:Lcom/amap/api/col/s/b2$b;

    .line 61
    new-instance v6, Lcom/amap/api/col/s/b2$b;

    .line 63
    const-string v7, "FIX_DEGRADE_ONLY"

    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8, v8}, Lcom/amap/api/col/s/b2$b;-><init>(Ljava/lang/String;II)V

    .line 69
    sput-object v6, Lcom/amap/api/col/s/b2$b;->g:Lcom/amap/api/col/s/b2$b;

    .line 71
    filled-new-array/range {v0 .. v6}, [Lcom/amap/api/col/s/b2$b;

    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Lcom/amap/api/col/s/b2$b;->i:[Lcom/amap/api/col/s/b2$b;

    .line 77
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput p3, p0, Lcom/amap/api/col/s/b2$b;->h:I

    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/amap/api/col/s/b2$b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/b2$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/amap/api/col/s/b2$b;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/amap/api/col/s/b2$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/amap/api/col/s/b2$b;->i:[Lcom/amap/api/col/s/b2$b;

    .line 3
    invoke-virtual {v0}, [Lcom/amap/api/col/s/b2$b;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/amap/api/col/s/b2$b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/amap/api/col/s/b2$b;->h:I

    .line 3
    return v0
.end method

.method public final b()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/amap/api/col/s/b2$b;->h:I

    .line 3
    sget-object v1, Lcom/amap/api/col/s/b2$b;->a:Lcom/amap/api/col/s/b2$b;

    .line 5
    iget v1, v1, Lcom/amap/api/col/s/b2$b;->h:I

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    sget-object v1, Lcom/amap/api/col/s/b2$b;->b:Lcom/amap/api/col/s/b2$b;

    .line 11
    iget v1, v1, Lcom/amap/api/col/s/b2$b;->h:I

    .line 13
    if-eq v0, v1, :cond_1

    .line 15
    sget-object v1, Lcom/amap/api/col/s/b2$b;->e:Lcom/amap/api/col/s/b2$b;

    .line 17
    iget v1, v1, Lcom/amap/api/col/s/b2$b;->h:I

    .line 19
    if-ne v0, v1, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 25
    return v0
.end method

.method public final c()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/amap/api/col/s/b2$b;->h:I

    .line 3
    sget-object v1, Lcom/amap/api/col/s/b2$b;->c:Lcom/amap/api/col/s/b2$b;

    .line 5
    iget v1, v1, Lcom/amap/api/col/s/b2$b;->h:I

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    sget-object v1, Lcom/amap/api/col/s/b2$b;->d:Lcom/amap/api/col/s/b2$b;

    .line 11
    iget v1, v1, Lcom/amap/api/col/s/b2$b;->h:I

    .line 13
    if-eq v0, v1, :cond_1

    .line 15
    sget-object v1, Lcom/amap/api/col/s/b2$b;->f:Lcom/amap/api/col/s/b2$b;

    .line 17
    iget v1, v1, Lcom/amap/api/col/s/b2$b;->h:I

    .line 19
    if-eq v0, v1, :cond_1

    .line 21
    sget-object v1, Lcom/amap/api/col/s/b2$b;->g:Lcom/amap/api/col/s/b2$b;

    .line 23
    iget v1, v1, Lcom/amap/api/col/s/b2$b;->h:I

    .line 25
    if-ne v0, v1, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    return v0

    .line 30
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 31
    return v0
.end method

.method public final d()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/amap/api/col/s/b2$b;->h:I

    .line 3
    sget-object v1, Lcom/amap/api/col/s/b2$b;->c:Lcom/amap/api/col/s/b2$b;

    .line 5
    iget v1, v1, Lcom/amap/api/col/s/b2$b;->h:I

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    sget-object v1, Lcom/amap/api/col/s/b2$b;->f:Lcom/amap/api/col/s/b2$b;

    .line 11
    iget v1, v1, Lcom/amap/api/col/s/b2$b;->h:I

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    return v0
.end method

.method public final e()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/amap/api/col/s/b2$b;->h:I

    .line 3
    sget-object v1, Lcom/amap/api/col/s/b2$b;->b:Lcom/amap/api/col/s/b2$b;

    .line 5
    iget v1, v1, Lcom/amap/api/col/s/b2$b;->h:I

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method
