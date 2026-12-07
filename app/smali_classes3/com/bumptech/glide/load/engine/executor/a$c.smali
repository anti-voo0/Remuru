.class public interface abstract Lcom/bumptech/glide/load/engine/executor/a$c;
.super Ljava/lang/Object;
.source "GlideExecutor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/load/engine/executor/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "c"
.end annotation


# static fields
.field public static final a:Lcom/bumptech/glide/load/engine/executor/a$c;

.field public static final b:Lcom/bumptech/glide/load/engine/executor/a$c;

.field public static final c:Lcom/bumptech/glide/load/engine/executor/a$c;

.field public static final d:Lcom/bumptech/glide/load/engine/executor/a$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/engine/executor/a$c$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/bumptech/glide/load/engine/executor/a$c;->a:Lcom/bumptech/glide/load/engine/executor/a$c;

    .line 8
    new-instance v0, Lcom/bumptech/glide/load/engine/executor/a$c$b;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Lcom/bumptech/glide/load/engine/executor/a$c;->b:Lcom/bumptech/glide/load/engine/executor/a$c;

    .line 15
    new-instance v1, Lcom/bumptech/glide/load/engine/executor/a$c$c;

    .line 17
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 20
    sput-object v1, Lcom/bumptech/glide/load/engine/executor/a$c;->c:Lcom/bumptech/glide/load/engine/executor/a$c;

    .line 22
    sput-object v0, Lcom/bumptech/glide/load/engine/executor/a$c;->d:Lcom/bumptech/glide/load/engine/executor/a$c;

    .line 24
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/Throwable;)V
.end method
