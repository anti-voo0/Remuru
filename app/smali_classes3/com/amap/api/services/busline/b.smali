.class public final Lcom/amap/api/services/busline/b;
.super Ljava/lang/Object;
.source "BusLineResult.java"


# instance fields
.field private a:I

.field private b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/busline/BusLineItem;",
            ">;"
        }
    .end annotation
.end field

.field private c:Lcom/amap/api/services/busline/a;

.field private d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lcom/amap/api/services/busline/a;ILjava/util/List;Ljava/util/List;Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/amap/api/services/busline/a;",
            "I",
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/c;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/busline/BusLineItem;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/amap/api/services/busline/b;->b:Ljava/util/ArrayList;

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    iput-object v0, p0, Lcom/amap/api/services/busline/b;->d:Ljava/util/List;

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    iput-object v0, p0, Lcom/amap/api/services/busline/b;->e:Ljava/util/List;

    .line 25
    iput-object p1, p0, Lcom/amap/api/services/busline/b;->c:Lcom/amap/api/services/busline/a;

    .line 27
    invoke-virtual {p1}, Lcom/amap/api/services/busline/a;->f()I

    .line 30
    move-result p1

    .line 31
    const/4 v0, 0x1

    .line 32
    invoke-static {p2, p1, v0, p1}, Landroidx/compose/foundation/layout/o9;->a(IIII)I

    .line 35
    move-result p1

    .line 36
    const/16 p2, 0x1e

    .line 38
    if-le p1, p2, :cond_0

    .line 40
    move p1, p2

    .line 41
    :cond_0
    iput p1, p0, Lcom/amap/api/services/busline/b;->a:I

    .line 43
    iput-object p3, p0, Lcom/amap/api/services/busline/b;->e:Ljava/util/List;

    .line 45
    iput-object p4, p0, Lcom/amap/api/services/busline/b;->d:Ljava/util/List;

    .line 47
    iput-object p5, p0, Lcom/amap/api/services/busline/b;->b:Ljava/util/ArrayList;

    .line 49
    return-void
.end method

.method public static a(Lcom/amap/api/services/busline/a;ILjava/util/List;Ljava/util/List;Ljava/util/ArrayList;)Lcom/amap/api/services/busline/b;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/amap/api/services/busline/a;",
            "I",
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/c;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/busline/BusLineItem;",
            ">;)",
            "Lcom/amap/api/services/busline/b;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/amap/api/services/busline/b;

    .line 3
    move-object v1, p0

    .line 4
    move v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/amap/api/services/busline/b;-><init>(Lcom/amap/api/services/busline/a;ILjava/util/List;Ljava/util/List;Ljava/util/ArrayList;)V

    .line 11
    return-object v0
.end method


# virtual methods
.method public final b()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/amap/api/services/busline/BusLineItem;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/busline/b;->b:Ljava/util/ArrayList;

    .line 3
    return-object v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/amap/api/services/busline/b;->a:I

    .line 3
    return v0
.end method

.method public final d()Lcom/amap/api/services/busline/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/busline/b;->c:Lcom/amap/api/services/busline/a;

    .line 3
    return-object v0
.end method

.method public final e()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/busline/b;->e:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final f()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/services/busline/b;->d:Ljava/util/List;

    .line 3
    return-object v0
.end method
