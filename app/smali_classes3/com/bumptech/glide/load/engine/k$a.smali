.class Lcom/bumptech/glide/load/engine/k$a;
.super Ljava/lang/Object;
.source "Engine.java"


# annotations
.annotation build Landroidx/annotation/m1;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/load/engine/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field final a:Lcom/bumptech/glide/load/engine/h$e;

.field final b:Landroidx/core/util/s$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/s$a<",
            "Lcom/bumptech/glide/load/engine/h<",
            "*>;>;"
        }
    .end annotation
.end field

.field private c:I


# direct methods
.method constructor <init>(Lcom/bumptech/glide/load/engine/h$e;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lcom/bumptech/glide/load/engine/k$a$a;

    .line 6
    invoke-direct {v0, p0}, Lcom/bumptech/glide/load/engine/k$a$a;-><init>(Lcom/bumptech/glide/load/engine/k$a;)V

    .line 9
    const/16 v1, 0x96

    .line 11
    invoke-static {v1, v0}, Lcom/bumptech/glide/util/pool/a;->e(ILcom/bumptech/glide/util/pool/a$d;)Landroidx/core/util/s$a;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/bumptech/glide/load/engine/k$a;->b:Landroidx/core/util/s$a;

    .line 17
    iput-object p1, p0, Lcom/bumptech/glide/load/engine/k$a;->a:Lcom/bumptech/glide/load/engine/h$e;

    .line 19
    return-void
.end method


# virtual methods
.method a(Lcom/bumptech/glide/d;Ljava/lang/Object;Lcom/bumptech/glide/load/engine/n;Lcom/bumptech/glide/load/f;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/h;Lcom/bumptech/glide/load/engine/j;Ljava/util/Map;ZZZLcom/bumptech/glide/load/i;Lcom/bumptech/glide/load/engine/h$b;)Lcom/bumptech/glide/load/engine/h;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/bumptech/glide/d;",
            "Ljava/lang/Object;",
            "Lcom/bumptech/glide/load/engine/n;",
            "Lcom/bumptech/glide/load/f;",
            "II",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Lcom/bumptech/glide/h;",
            "Lcom/bumptech/glide/load/engine/j;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/bumptech/glide/load/m<",
            "*>;>;ZZZ",
            "Lcom/bumptech/glide/load/i;",
            "Lcom/bumptech/glide/load/engine/h$b<",
            "TR;>;)",
            "Lcom/bumptech/glide/load/engine/h<",
            "TR;>;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lcom/bumptech/glide/load/engine/k$a;->b:Landroidx/core/util/s$a;

    .line 5
    invoke-interface {v1}, Landroidx/core/util/s$a;->a()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/bumptech/glide/load/engine/h;

    .line 12
    const-string v1, "Argument must not be null"

    .line 14
    invoke-static {v2, v1}, Lcom/bumptech/glide/util/k;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    iget v1, v0, Lcom/bumptech/glide/load/engine/k$a;->c:I

    .line 19
    add-int/lit8 v3, v1, 0x1

    .line 21
    iput v3, v0, Lcom/bumptech/glide/load/engine/k$a;->c:I

    .line 23
    move-object/from16 v3, p1

    .line 25
    move-object/from16 v4, p2

    .line 27
    move-object/from16 v5, p3

    .line 29
    move-object/from16 v6, p4

    .line 31
    move/from16 v7, p5

    .line 33
    move/from16 v8, p6

    .line 35
    move-object/from16 v9, p7

    .line 37
    move-object/from16 v10, p8

    .line 39
    move-object/from16 v11, p9

    .line 41
    move-object/from16 v12, p10

    .line 43
    move-object/from16 v13, p11

    .line 45
    move/from16 v14, p12

    .line 47
    move/from16 v15, p13

    .line 49
    move/from16 v16, p14

    .line 51
    move-object/from16 v17, p15

    .line 53
    move-object/from16 v18, p16

    .line 55
    move/from16 v19, v1

    .line 57
    invoke-virtual/range {v2 .. v19}, Lcom/bumptech/glide/load/engine/h;->n(Lcom/bumptech/glide/d;Ljava/lang/Object;Lcom/bumptech/glide/load/engine/n;Lcom/bumptech/glide/load/f;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/h;Lcom/bumptech/glide/load/engine/j;Ljava/util/Map;ZZZLcom/bumptech/glide/load/i;Lcom/bumptech/glide/load/engine/h$b;I)Lcom/bumptech/glide/load/engine/h;

    .line 60
    move-result-object v1

    .line 61
    return-object v1
.end method
