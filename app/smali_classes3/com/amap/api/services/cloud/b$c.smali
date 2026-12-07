.class public Lcom/amap/api/services/cloud/b$c;
.super Ljava/lang/Object;
.source "CloudSearch.java"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/amap/api/services/cloud/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# static fields
.field public static final h:Ljava/lang/String;

.field public static final i:Ljava/lang/String;

.field public static final j:Ljava/lang/String;

.field public static final k:Ljava/lang/String;


# instance fields
.field private a:Lcom/amap/api/services/core/LatLonPoint;

.field private b:Lcom/amap/api/services/core/LatLonPoint;

.field private c:I

.field private d:Lcom/amap/api/services/core/LatLonPoint;

.field private e:Ljava/lang/String;

.field private f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/LatLonPoint;",
            ">;"
        }
    .end annotation
.end field

.field private g:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Bound"

    sput-object v0, Lcom/amap/api/services/cloud/b$c;->h:Ljava/lang/String;

    const-string v0, "Polygon"

    sput-object v0, Lcom/amap/api/services/cloud/b$c;->i:Ljava/lang/String;

    const-string v0, "Rectangle"

    sput-object v0, Lcom/amap/api/services/cloud/b$c;->j:Ljava/lang/String;

    const-string v0, "Local"

    sput-object v0, Lcom/amap/api/services/cloud/b$c;->k:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/amap/api/services/core/LatLonPoint;I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "Bound"

    iput-object v0, p0, Lcom/amap/api/services/cloud/b$c;->e:Ljava/lang/String;

    .line 3
    iput p2, p0, Lcom/amap/api/services/cloud/b$c;->c:I

    .line 4
    iput-object p1, p0, Lcom/amap/api/services/cloud/b$c;->d:Lcom/amap/api/services/core/LatLonPoint;

    return-void
.end method

.method public constructor <init>(Lcom/amap/api/services/core/LatLonPoint;Lcom/amap/api/services/core/LatLonPoint;)V
    .locals 2

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v0, "Rectangle"

    iput-object v0, p0, Lcom/amap/api/services/cloud/b$c;->e:Ljava/lang/String;

    .line 7
    iput-object p1, p0, Lcom/amap/api/services/cloud/b$c;->a:Lcom/amap/api/services/core/LatLonPoint;

    .line 8
    iput-object p2, p0, Lcom/amap/api/services/cloud/b$c;->b:Lcom/amap/api/services/core/LatLonPoint;

    if-eqz p1, :cond_2

    if-nez p2, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    move-result-wide p1

    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->b:Lcom/amap/api/services/core/LatLonPoint;

    invoke-virtual {v0}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    move-result-wide v0

    cmpl-double p1, p1, v0

    if-gez p1, :cond_2

    iget-object p1, p0, Lcom/amap/api/services/cloud/b$c;->a:Lcom/amap/api/services/core/LatLonPoint;

    .line 10
    invoke-virtual {p1}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    move-result-wide p1

    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->b:Lcom/amap/api/services/core/LatLonPoint;

    invoke-virtual {v0}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    move-result-wide v0

    cmpl-double p1, p1, v0

    if-ltz p1, :cond_1

    goto :goto_0

    :cond_1
    return-void

    .line 11
    :cond_2
    :goto_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "invalid rect "

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    const-string v0, "Local"

    iput-object v0, p0, Lcom/amap/api/services/cloud/b$c;->e:Ljava/lang/String;

    .line 17
    iput-object p1, p0, Lcom/amap/api/services/cloud/b$c;->g:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/LatLonPoint;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    const-string v0, "Polygon"

    iput-object v0, p0, Lcom/amap/api/services/cloud/b$c;->e:Ljava/lang/String;

    .line 14
    iput-object p1, p0, Lcom/amap/api/services/cloud/b$c;->f:Ljava/util/List;

    return-void
.end method

.method private a()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/LatLonPoint;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->f:Ljava/util/List;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    iget-object v1, p0, Lcom/amap/api/services/cloud/b$c;->f:Ljava/util/List;

    .line 14
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object v1

    .line 18
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 24
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Lcom/amap/api/services/core/LatLonPoint;

    .line 30
    new-instance v3, Lcom/amap/api/services/core/LatLonPoint;

    .line 32
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    .line 35
    move-result-wide v4

    .line 36
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    .line 39
    move-result-wide v6

    .line 40
    invoke-direct {v3, v4, v5, v6, v7}, Lcom/amap/api/services/core/LatLonPoint;-><init>(DD)V

    .line 43
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-object v0
.end method


# virtual methods
.method public b()Lcom/amap/api/services/cloud/b$c;
    .locals 3

    .prologue
    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    goto :goto_0

    .line 5
    :catch_0
    move-exception v0

    .line 6
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 9
    :goto_0
    invoke-virtual {p0}, Lcom/amap/api/services/cloud/b$c;->h()Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    const-string v1, "Bound"

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    new-instance v0, Lcom/amap/api/services/cloud/b$c;

    .line 23
    iget-object v1, p0, Lcom/amap/api/services/cloud/b$c;->d:Lcom/amap/api/services/core/LatLonPoint;

    .line 25
    iget v2, p0, Lcom/amap/api/services/cloud/b$c;->c:I

    .line 27
    invoke-direct {v0, v1, v2}, Lcom/amap/api/services/cloud/b$c;-><init>(Lcom/amap/api/services/core/LatLonPoint;I)V

    .line 30
    return-object v0

    .line 31
    :cond_0
    invoke-virtual {p0}, Lcom/amap/api/services/cloud/b$c;->h()Ljava/lang/String;

    .line 34
    move-result-object v0

    .line 35
    const-string v1, "Polygon"

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 43
    new-instance v0, Lcom/amap/api/services/cloud/b$c;

    .line 45
    invoke-direct {p0}, Lcom/amap/api/services/cloud/b$c;->a()Ljava/util/List;

    .line 48
    move-result-object v1

    .line 49
    invoke-direct {v0, v1}, Lcom/amap/api/services/cloud/b$c;-><init>(Ljava/util/List;)V

    .line 52
    return-object v0

    .line 53
    :cond_1
    invoke-virtual {p0}, Lcom/amap/api/services/cloud/b$c;->h()Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    const-string v1, "Local"

    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_2

    .line 65
    new-instance v0, Lcom/amap/api/services/cloud/b$c;

    .line 67
    iget-object v1, p0, Lcom/amap/api/services/cloud/b$c;->g:Ljava/lang/String;

    .line 69
    invoke-direct {v0, v1}, Lcom/amap/api/services/cloud/b$c;-><init>(Ljava/lang/String;)V

    .line 72
    return-object v0

    .line 73
    :cond_2
    new-instance v0, Lcom/amap/api/services/cloud/b$c;

    .line 75
    iget-object v1, p0, Lcom/amap/api/services/cloud/b$c;->a:Lcom/amap/api/services/core/LatLonPoint;

    .line 77
    iget-object v2, p0, Lcom/amap/api/services/cloud/b$c;->b:Lcom/amap/api/services/core/LatLonPoint;

    .line 79
    invoke-direct {v0, v1, v2}, Lcom/amap/api/services/cloud/b$c;-><init>(Lcom/amap/api/services/core/LatLonPoint;Lcom/amap/api/services/core/LatLonPoint;)V

    .line 82
    return-object v0
.end method

.method public c()Lcom/amap/api/services/core/LatLonPoint;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->d:Lcom/amap/api/services/core/LatLonPoint;

    .line 3
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/amap/api/services/cloud/b$c;->b()Lcom/amap/api/services/cloud/b$c;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public e()Lcom/amap/api/services/core/LatLonPoint;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->a:Lcom/amap/api/services/core/LatLonPoint;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_7

    .line 4
    instance-of v1, p1, Lcom/amap/api/services/cloud/b$c;

    .line 6
    if-nez v1, :cond_0

    .line 8
    goto/16 :goto_2

    .line 10
    :cond_0
    check-cast p1, Lcom/amap/api/services/cloud/b$c;

    .line 12
    invoke-virtual {p0}, Lcom/amap/api/services/cloud/b$c;->h()Ljava/lang/String;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1}, Lcom/amap/api/services/cloud/b$c;->h()Ljava/lang/String;

    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 26
    goto/16 :goto_2

    .line 28
    :cond_1
    invoke-virtual {p0}, Lcom/amap/api/services/cloud/b$c;->h()Ljava/lang/String;

    .line 31
    move-result-object v1

    .line 32
    const-string v2, "Bound"

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 40
    iget-object v1, p1, Lcom/amap/api/services/cloud/b$c;->d:Lcom/amap/api/services/core/LatLonPoint;

    .line 42
    iget-object v2, p0, Lcom/amap/api/services/cloud/b$c;->d:Lcom/amap/api/services/core/LatLonPoint;

    .line 44
    invoke-virtual {v1, v2}, Lcom/amap/api/services/core/LatLonPoint;->equals(Ljava/lang/Object;)Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_7

    .line 50
    iget p1, p1, Lcom/amap/api/services/cloud/b$c;->c:I

    .line 52
    iget v1, p0, Lcom/amap/api/services/cloud/b$c;->c:I

    .line 54
    if-ne p1, v1, :cond_7

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    invoke-virtual {p0}, Lcom/amap/api/services/cloud/b$c;->h()Ljava/lang/String;

    .line 60
    move-result-object v1

    .line 61
    const-string v2, "Polygon"

    .line 63
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_4

    .line 69
    iget-object p1, p1, Lcom/amap/api/services/cloud/b$c;->f:Ljava/util/List;

    .line 71
    iget-object v1, p0, Lcom/amap/api/services/cloud/b$c;->f:Ljava/util/List;

    .line 73
    if-nez p1, :cond_3

    .line 75
    if-nez v1, :cond_3

    .line 77
    goto :goto_1

    .line 78
    :cond_3
    if-eqz p1, :cond_7

    .line 80
    if-eqz v1, :cond_7

    .line 82
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 85
    move-result v2

    .line 86
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 89
    move-result v3

    .line 90
    if-ne v2, v3, :cond_7

    .line 92
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 95
    move-result v2

    .line 96
    move v3, v0

    .line 97
    :goto_0
    if-ge v3, v2, :cond_6

    .line 99
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    move-result-object v4

    .line 103
    check-cast v4, Lcom/amap/api/services/core/LatLonPoint;

    .line 105
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    move-result-object v5

    .line 109
    invoke-virtual {v4, v5}, Lcom/amap/api/services/core/LatLonPoint;->equals(Ljava/lang/Object;)Z

    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_7

    .line 115
    add-int/lit8 v3, v3, 0x1

    .line 117
    goto :goto_0

    .line 118
    :cond_4
    invoke-virtual {p0}, Lcom/amap/api/services/cloud/b$c;->h()Ljava/lang/String;

    .line 121
    move-result-object v1

    .line 122
    const-string v2, "Local"

    .line 124
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_5

    .line 130
    iget-object p1, p1, Lcom/amap/api/services/cloud/b$c;->g:Ljava/lang/String;

    .line 132
    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->g:Ljava/lang/String;

    .line 134
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    move-result p1

    .line 138
    return p1

    .line 139
    :cond_5
    iget-object v1, p1, Lcom/amap/api/services/cloud/b$c;->a:Lcom/amap/api/services/core/LatLonPoint;

    .line 141
    iget-object v2, p0, Lcom/amap/api/services/cloud/b$c;->a:Lcom/amap/api/services/core/LatLonPoint;

    .line 143
    invoke-virtual {v1, v2}, Lcom/amap/api/services/core/LatLonPoint;->equals(Ljava/lang/Object;)Z

    .line 146
    move-result v1

    .line 147
    if-eqz v1, :cond_7

    .line 149
    iget-object p1, p1, Lcom/amap/api/services/cloud/b$c;->b:Lcom/amap/api/services/core/LatLonPoint;

    .line 151
    iget-object v1, p0, Lcom/amap/api/services/cloud/b$c;->b:Lcom/amap/api/services/core/LatLonPoint;

    .line 153
    invoke-virtual {p1, v1}, Lcom/amap/api/services/core/LatLonPoint;->equals(Ljava/lang/Object;)Z

    .line 156
    move-result p1

    .line 157
    if-eqz p1, :cond_7

    .line 159
    :cond_6
    :goto_1
    const/4 p1, 0x1

    .line 160
    return p1

    .line 161
    :cond_7
    :goto_2
    return v0
.end method

.method public f()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/LatLonPoint;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->f:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/amap/api/services/cloud/b$c;->c:I

    .line 3
    return v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->d:Lcom/amap/api/services/core/LatLonPoint;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Lcom/amap/api/services/core/LatLonPoint;->hashCode()I

    .line 11
    move-result v0

    .line 12
    :goto_0
    add-int/lit8 v0, v0, 0x1f

    .line 14
    mul-int/lit8 v0, v0, 0x1f

    .line 16
    iget-object v2, p0, Lcom/amap/api/services/cloud/b$c;->a:Lcom/amap/api/services/core/LatLonPoint;

    .line 18
    if-nez v2, :cond_1

    .line 20
    move v2, v1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->hashCode()I

    .line 25
    move-result v2

    .line 26
    :goto_1
    add-int/2addr v0, v2

    .line 27
    mul-int/lit8 v0, v0, 0x1f

    .line 29
    iget-object v2, p0, Lcom/amap/api/services/cloud/b$c;->b:Lcom/amap/api/services/core/LatLonPoint;

    .line 31
    if-nez v2, :cond_2

    .line 33
    move v2, v1

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->hashCode()I

    .line 38
    move-result v2

    .line 39
    :goto_2
    add-int/2addr v0, v2

    .line 40
    mul-int/lit8 v0, v0, 0x1f

    .line 42
    iget-object v2, p0, Lcom/amap/api/services/cloud/b$c;->f:Ljava/util/List;

    .line 44
    if-nez v2, :cond_3

    .line 46
    move v2, v1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    invoke-interface {v2}, Ljava/util/List;->hashCode()I

    .line 51
    move-result v2

    .line 52
    :goto_3
    add-int/2addr v0, v2

    .line 53
    mul-int/lit8 v0, v0, 0x1f

    .line 55
    iget v2, p0, Lcom/amap/api/services/cloud/b$c;->c:I

    .line 57
    add-int/2addr v0, v2

    .line 58
    mul-int/lit8 v0, v0, 0x1f

    .line 60
    iget-object v2, p0, Lcom/amap/api/services/cloud/b$c;->e:Ljava/lang/String;

    .line 62
    if-nez v2, :cond_4

    .line 64
    move v2, v1

    .line 65
    goto :goto_4

    .line 66
    :cond_4
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 69
    move-result v2

    .line 70
    :goto_4
    add-int/2addr v0, v2

    .line 71
    mul-int/lit8 v0, v0, 0x1f

    .line 73
    iget-object v2, p0, Lcom/amap/api/services/cloud/b$c;->g:Ljava/lang/String;

    .line 75
    if-nez v2, :cond_5

    .line 77
    goto :goto_5

    .line 78
    :cond_5
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 81
    move-result v1

    .line 82
    :goto_5
    add-int/2addr v0, v1

    .line 83
    return v0
.end method

.method public i()Lcom/amap/api/services/core/LatLonPoint;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/cloud/b$c;->b:Lcom/amap/api/services/core/LatLonPoint;

    .line 3
    return-object v0
.end method
