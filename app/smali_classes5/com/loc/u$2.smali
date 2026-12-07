.class final Lcom/loc/u$2;
.super Lcom/loc/cu;
.source "Privacy.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/loc/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:Landroid/content/Context;

.field final synthetic c:J

.field final synthetic d:Lorg/json/JSONObject;


# direct methods
.method constructor <init>(ZLandroid/content/Context;JLorg/json/JSONObject;)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/loc/u$2;->a:Z

    .line 3
    iput-object p2, p0, Lcom/loc/u$2;->b:Landroid/content/Context;

    .line 5
    iput-wide p3, p0, Lcom/loc/u$2;->c:J

    .line 7
    iput-object p5, p0, Lcom/loc/u$2;->d:Lorg/json/JSONObject;

    .line 9
    invoke-direct {p0}, Lcom/loc/cu;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/loc/u$2;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/loc/u$2;->b:Landroid/content/Context;

    .line 7
    invoke-static {v0}, Lcom/loc/u;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/loc/u;->a(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    if-ge v2, v1, :cond_0

    .line 22
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 28
    check-cast v3, Ljava/io/File;

    .line 30
    iget-object v4, p0, Lcom/loc/u$2;->b:Landroid/content/Context;

    .line 32
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 35
    move-result-object v3

    .line 36
    invoke-static {v4, v3}, Lcom/loc/u;->a(Landroid/content/Context;Ljava/lang/String;)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v0, p0, Lcom/loc/u$2;->b:Landroid/content/Context;

    .line 42
    invoke-static {v0}, Lcom/loc/u;->c(Landroid/content/Context;)V

    .line 45
    iget-object v0, p0, Lcom/loc/u$2;->b:Landroid/content/Context;

    .line 47
    iget-object v1, p0, Lcom/loc/u$2;->d:Lorg/json/JSONObject;

    .line 49
    iget-wide v2, p0, Lcom/loc/u$2;->c:J

    .line 51
    invoke-static {v0, v1, v2, v3}, Lcom/loc/u;->a(Landroid/content/Context;Lorg/json/JSONObject;J)V

    .line 54
    iget-object v0, p0, Lcom/loc/u$2;->b:Landroid/content/Context;

    .line 56
    iget-object v1, p0, Lcom/loc/u$2;->d:Lorg/json/JSONObject;

    .line 58
    invoke-static {v0, v1}, Lcom/loc/u;->a(Landroid/content/Context;Lorg/json/JSONObject;)Z

    .line 61
    move-result v0

    .line 62
    const/4 v1, 0x1

    .line 63
    if-ne v0, v1, :cond_1

    .line 65
    iget-object v1, p0, Lcom/loc/u$2;->b:Landroid/content/Context;

    .line 67
    iget-wide v2, p0, Lcom/loc/u$2;->c:J

    .line 69
    invoke-static {v2, v3}, Lcom/loc/u;->a(J)Ljava/lang/String;

    .line 72
    move-result-object v2

    .line 73
    invoke-static {v1, v2}, Lcom/loc/u;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 76
    :cond_1
    iget-boolean v1, p0, Lcom/loc/u$2;->a:Z

    .line 78
    if-eqz v1, :cond_2

    .line 80
    iget-object v1, p0, Lcom/loc/u$2;->b:Landroid/content/Context;

    .line 82
    invoke-static {v1}, Lcom/loc/u;->b(Landroid/content/Context;)V

    .line 85
    :cond_2
    if-nez v0, :cond_3

    .line 87
    iget-object v0, p0, Lcom/loc/u$2;->b:Landroid/content/Context;

    .line 89
    iget-wide v1, p0, Lcom/loc/u$2;->c:J

    .line 91
    invoke-static {v1, v2}, Lcom/loc/u;->a(J)Ljava/lang/String;

    .line 94
    move-result-object v1

    .line 95
    invoke-static {v0, v1}, Lcom/loc/u;->a(Landroid/content/Context;Ljava/lang/String;)V

    .line 98
    :cond_3
    return-void
.end method
