.class public Lu4/a;
.super Ljava/lang/Object;
.source "ShareSearch.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu4/a$a;,
        Lu4/a$d;,
        Lu4/a$b;,
        Lu4/a$c;,
        Lu4/a$f;,
        Lu4/a$e;
    }
.end annotation


# static fields
.field public static final b:I = 0x0

.field public static final c:I = 0x1

.field public static final d:I = 0x2

.field public static final e:I = 0x3

.field public static final f:I = 0x4

.field public static final g:I = 0x5

.field public static final h:I = 0x0

.field public static final i:I = 0x1

.field public static final j:I = 0x2

.field public static final k:I = 0x3

.field public static final l:I = 0x4

.field public static final m:I = 0x5

.field public static final n:I = 0x6

.field public static final o:I = 0x7

.field public static final p:I = 0x8

.field public static final q:I = 0x0

.field public static final r:I = 0x1

.field public static final s:I = 0x2

.field public static final t:I = 0x3

.field public static final u:I = 0x4

.field public static final v:I = 0x5

.field public static final w:I = 0x6

.field public static final x:I = 0x7

.field public static final y:I = 0x8


# instance fields
.field private a:Lt4/l;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 6
    if-nez v0, :cond_0

    .line 8
    :try_start_0
    new-instance v0, Lcom/amap/api/col/s/i0;

    .line 10
    invoke-direct {v0, p1}, Lcom/amap/api/col/s/i0;-><init>(Landroid/content/Context;)V

    .line 13
    iput-object v0, p0, Lu4/a;->a:Lt4/l;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-void

    .line 16
    :catch_0
    move-exception p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 20
    :cond_0
    return-void
.end method


# virtual methods
.method public a(Lu4/a$b;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->l(Lu4/a$b;)Ljava/lang/String;

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public b(Lu4/a$b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->k(Lu4/a$b;)V

    .line 8
    :cond_0
    return-void
.end method

.method public c(Lu4/a$c;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->i(Lu4/a$c;)Ljava/lang/String;

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public d(Lu4/a$c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->e(Lu4/a$c;)V

    .line 8
    :cond_0
    return-void
.end method

.method public e(Lcom/amap/api/services/core/LatLonSharePoint;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->h(Lcom/amap/api/services/core/LatLonSharePoint;)Ljava/lang/String;

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public f(Lcom/amap/api/services/core/LatLonSharePoint;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->j(Lcom/amap/api/services/core/LatLonSharePoint;)V

    .line 8
    :cond_0
    return-void
.end method

.method public g(Lu4/a$e;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->d(Lu4/a$e;)Ljava/lang/String;

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public h(Lu4/a$e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->a(Lu4/a$e;)V

    .line 8
    :cond_0
    return-void
.end method

.method public i(Lcom/amap/api/services/core/PoiItem;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->m(Lcom/amap/api/services/core/PoiItem;)Ljava/lang/String;

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public j(Lcom/amap/api/services/core/PoiItem;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->g(Lcom/amap/api/services/core/PoiItem;)V

    .line 8
    :cond_0
    return-void
.end method

.method public k(Lu4/a$f;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->f(Lu4/a$f;)Ljava/lang/String;

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public l(Lu4/a$f;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->b(Lu4/a$f;)V

    .line 8
    :cond_0
    return-void
.end method

.method public m(Lu4/a$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lu4/a;->a:Lt4/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lt4/l;->c(Lu4/a$a;)V

    .line 8
    :cond_0
    return-void
.end method
