.class final Lcom/google/firebase/encoders/json/f;
.super Ljava/lang/Object;
.source "JsonValueObjectEncoderContext.java"

# interfaces
.implements Lcom/google/firebase/encoders/e;
.implements Lcom/google/firebase/encoders/g;


# instance fields
.field private a:Lcom/google/firebase/encoders/json/f;

.field private b:Z

.field private final c:Landroid/util/JsonWriter;

.field private final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/google/firebase/encoders/d<",
            "*>;>;"
        }
    .end annotation
.end field

.field private final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/google/firebase/encoders/f<",
            "*>;>;"
        }
    .end annotation
.end field

.field private final f:Lcom/google/firebase/encoders/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/encoders/d<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Z


# direct methods
.method private constructor <init>(Lcom/google/firebase/encoders/json/f;)V
    .locals 1

    .prologue
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/google/firebase/encoders/json/f;->a:Lcom/google/firebase/encoders/json/f;

    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/google/firebase/encoders/json/f;->b:Z

    .line 12
    iget-object v0, p1, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    iput-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 13
    iget-object v0, p1, Lcom/google/firebase/encoders/json/f;->d:Ljava/util/Map;

    iput-object v0, p0, Lcom/google/firebase/encoders/json/f;->d:Ljava/util/Map;

    .line 14
    iget-object v0, p1, Lcom/google/firebase/encoders/json/f;->e:Ljava/util/Map;

    iput-object v0, p0, Lcom/google/firebase/encoders/json/f;->e:Ljava/util/Map;

    .line 15
    iget-object v0, p1, Lcom/google/firebase/encoders/json/f;->f:Lcom/google/firebase/encoders/d;

    iput-object v0, p0, Lcom/google/firebase/encoders/json/f;->f:Lcom/google/firebase/encoders/d;

    .line 16
    iget-boolean p1, p1, Lcom/google/firebase/encoders/json/f;->g:Z

    iput-boolean p1, p0, Lcom/google/firebase/encoders/json/f;->g:Z

    return-void
.end method

.method constructor <init>(Ljava/io/Writer;Ljava/util/Map;Ljava/util/Map;Lcom/google/firebase/encoders/d;Z)V
    .locals 1
    .param p1    # Ljava/io/Writer;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/Writer;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/google/firebase/encoders/d<",
            "*>;>;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/google/firebase/encoders/f<",
            "*>;>;",
            "Lcom/google/firebase/encoders/d<",
            "Ljava/lang/Object;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/google/firebase/encoders/json/f;->a:Lcom/google/firebase/encoders/json/f;

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/google/firebase/encoders/json/f;->b:Z

    .line 4
    new-instance v0, Landroid/util/JsonWriter;

    invoke-direct {v0, p1}, Landroid/util/JsonWriter;-><init>(Ljava/io/Writer;)V

    iput-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 5
    iput-object p2, p0, Lcom/google/firebase/encoders/json/f;->d:Ljava/util/Map;

    .line 6
    iput-object p3, p0, Lcom/google/firebase/encoders/json/f;->e:Ljava/util/Map;

    .line 7
    iput-object p4, p0, Lcom/google/firebase/encoders/json/f;->f:Lcom/google/firebase/encoders/d;

    .line 8
    iput-boolean p5, p0, Lcom/google/firebase/encoders/json/f;->g:Z

    return-void
.end method

.method private G(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    instance-of v0, p1, Ljava/util/Collection;

    .line 15
    if-nez v0, :cond_1

    .line 17
    instance-of v0, p1, Ljava/util/Date;

    .line 19
    if-nez v0, :cond_1

    .line 21
    instance-of v0, p1, Ljava/lang/Enum;

    .line 23
    if-nez v0, :cond_1

    .line 25
    instance-of p1, p1, Ljava/lang/Number;

    .line 27
    if-eqz p1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1

    .line 32
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 33
    return p1
.end method

.method private J(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/google/firebase/encoders/EncodingException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    invoke-virtual {v0, p1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 9
    if-nez p2, :cond_0

    .line 11
    iget-object p1, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 13
    invoke-virtual {p1}, Landroid/util/JsonWriter;->nullValue()Landroid/util/JsonWriter;

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    invoke-virtual {p0, p2, p1}, Lcom/google/firebase/encoders/json/f;->x(Ljava/lang/Object;Z)Lcom/google/firebase/encoders/json/f;

    .line 21
    return-object p0
.end method

.method private K(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/google/firebase/encoders/EncodingException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 7
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 9
    invoke-virtual {v0, p1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, p2, p1}, Lcom/google/firebase/encoders/json/f;->x(Ljava/lang/Object;Z)Lcom/google/firebase/encoders/json/f;

    .line 16
    return-object p0
.end method

.method private L()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/firebase/encoders/json/f;->b:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->a:Lcom/google/firebase/encoders/json/f;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {v0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 12
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->a:Lcom/google/firebase/encoders/json/f;

    .line 14
    const/4 v1, 0x0

    .line 15
    iput-boolean v1, v0, Lcom/google/firebase/encoders/json/f;->b:Z

    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/google/firebase/encoders/json/f;->a:Lcom/google/firebase/encoders/json/f;

    .line 20
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 22
    invoke-virtual {v0}, Landroid/util/JsonWriter;->endObject()Landroid/util/JsonWriter;

    .line 25
    :cond_0
    return-void

    .line 26
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    const-string v1, "Parent context used since this context was created. Cannot use this context anymore."

    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    throw v0
.end method


# virtual methods
.method public A(Ljava/lang/String;I)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    invoke-virtual {v0, p1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 9
    invoke-virtual {p0, p2}, Lcom/google/firebase/encoders/json/f;->v(I)Lcom/google/firebase/encoders/json/f;

    .line 12
    return-object p0
.end method

.method public B(Ljava/lang/String;J)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    invoke-virtual {v0, p1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 9
    invoke-virtual {p0, p2, p3}, Lcom/google/firebase/encoders/json/f;->w(J)Lcom/google/firebase/encoders/json/f;

    .line 12
    return-object p0
.end method

.method public C(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/firebase/encoders/json/f;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/google/firebase/encoders/json/f;->K(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/firebase/encoders/json/f;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/google/firebase/encoders/json/f;->J(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/firebase/encoders/json/f;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public D(Ljava/lang/String;Z)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    invoke-virtual {v0, p1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 9
    invoke-virtual {p0, p2}, Lcom/google/firebase/encoders/json/f;->E(Z)Lcom/google/firebase/encoders/json/f;

    .line 12
    return-object p0
.end method

.method public E(Z)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    invoke-virtual {v0, p1}, Landroid/util/JsonWriter;->value(Z)Landroid/util/JsonWriter;

    .line 9
    return-object p0
.end method

.method public F([B)Lcom/google/firebase/encoders/json/f;
    .locals 2
    .param p1    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    if-nez p1, :cond_0

    .line 6
    iget-object p1, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 8
    invoke-virtual {p1}, Landroid/util/JsonWriter;->nullValue()Landroid/util/JsonWriter;

    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-static {p1, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 22
    return-object p0
.end method

.method H()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    invoke-virtual {v0}, Landroid/util/JsonWriter;->flush()V

    .line 9
    return-void
.end method

.method I(Lcom/google/firebase/encoders/d;Ljava/lang/Object;Z)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/encoders/d<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            "Z)",
            "Lcom/google/firebase/encoders/json/f;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 5
    invoke-virtual {v0}, Landroid/util/JsonWriter;->beginObject()Landroid/util/JsonWriter;

    .line 8
    :cond_0
    invoke-interface {p1, p2, p0}, Lcom/google/firebase/encoders/d;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    if-nez p3, :cond_1

    .line 13
    iget-object p1, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 15
    invoke-virtual {p1}, Landroid/util/JsonWriter;->endObject()Landroid/util/JsonWriter;

    .line 18
    :cond_1
    return-object p0
.end method

.method public a(Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Lcom/google/firebase/encoders/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/firebase/encoders/c;->b()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/firebase/encoders/json/f;->s(Ljava/lang/String;)Lcom/google/firebase/encoders/e;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic add(I)Lcom/google/firebase/encoders/g;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/firebase/encoders/json/f;->v(I)Lcom/google/firebase/encoders/json/f;

    return-object p0
.end method

.method public bridge synthetic add(J)Lcom/google/firebase/encoders/g;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/encoders/json/f;->w(J)Lcom/google/firebase/encoders/json/f;

    return-object p0
.end method

.method public bridge synthetic b(Ljava/lang/String;)Lcom/google/firebase/encoders/g;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/firebase/encoders/json/f;->y(Ljava/lang/String;)Lcom/google/firebase/encoders/json/f;

    .line 4
    return-object p0
.end method

.method public bridge synthetic c(Z)Lcom/google/firebase/encoders/g;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/firebase/encoders/json/f;->E(Z)Lcom/google/firebase/encoders/json/f;

    .line 4
    return-object p0
.end method

.method public bridge synthetic d(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/encoders/json/f;->C(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/firebase/encoders/json/f;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(D)Lcom/google/firebase/encoders/g;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/encoders/json/f;->t(D)Lcom/google/firebase/encoders/json/f;

    .line 4
    return-object p0
.end method

.method public bridge synthetic f(F)Lcom/google/firebase/encoders/g;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/firebase/encoders/json/f;->u(F)Lcom/google/firebase/encoders/json/f;

    .line 4
    return-object p0
.end method

.method public bridge synthetic g([B)Lcom/google/firebase/encoders/g;
    .locals 0
    .param p1    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/firebase/encoders/json/f;->F([B)Lcom/google/firebase/encoders/json/f;

    .line 4
    return-object p0
.end method

.method public h(Lcom/google/firebase/encoders/c;Z)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Lcom/google/firebase/encoders/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/firebase/encoders/c;->b()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/encoders/json/f;->D(Ljava/lang/String;Z)Lcom/google/firebase/encoders/json/f;

    .line 8
    return-object p0
.end method

.method public i(Lcom/google/firebase/encoders/c;J)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Lcom/google/firebase/encoders/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/firebase/encoders/c;->b()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/firebase/encoders/json/f;->B(Ljava/lang/String;J)Lcom/google/firebase/encoders/json/f;

    .line 8
    return-object p0
.end method

.method public j(Lcom/google/firebase/encoders/c;I)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Lcom/google/firebase/encoders/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/firebase/encoders/c;->b()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/encoders/json/f;->A(Ljava/lang/String;I)Lcom/google/firebase/encoders/json/f;

    .line 8
    return-object p0
.end method

.method public k(Lcom/google/firebase/encoders/c;F)Lcom/google/firebase/encoders/e;
    .locals 2
    .param p1    # Lcom/google/firebase/encoders/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/firebase/encoders/c;->b()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    float-to-double v0, p2

    .line 6
    invoke-virtual {p0, p1, v0, v1}, Lcom/google/firebase/encoders/json/f;->z(Ljava/lang/String;D)Lcom/google/firebase/encoders/json/f;

    .line 9
    return-object p0
.end method

.method public l(Lcom/google/firebase/encoders/c;D)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Lcom/google/firebase/encoders/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/firebase/encoders/c;->b()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/firebase/encoders/json/f;->z(Ljava/lang/String;D)Lcom/google/firebase/encoders/json/f;

    .line 8
    return-object p0
.end method

.method public bridge synthetic m(Ljava/lang/String;Z)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/encoders/json/f;->D(Ljava/lang/String;Z)Lcom/google/firebase/encoders/json/f;

    .line 4
    return-object p0
.end method

.method public bridge synthetic n(Ljava/lang/String;D)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/firebase/encoders/json/f;->z(Ljava/lang/String;D)Lcom/google/firebase/encoders/json/f;

    .line 4
    return-object p0
.end method

.method public bridge synthetic o(Ljava/lang/String;J)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/firebase/encoders/json/f;->B(Ljava/lang/String;J)Lcom/google/firebase/encoders/json/f;

    .line 4
    return-object p0
.end method

.method public bridge synthetic p(Ljava/lang/String;I)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/encoders/json/f;->A(Ljava/lang/String;I)Lcom/google/firebase/encoders/json/f;

    .line 4
    return-object p0
.end method

.method public q(Lcom/google/firebase/encoders/c;Ljava/lang/Object;)Lcom/google/firebase/encoders/e;
    .locals 0
    .param p1    # Lcom/google/firebase/encoders/c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/firebase/encoders/c;->b()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/google/firebase/encoders/json/f;->C(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/firebase/encoders/json/f;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public r(Ljava/lang/Object;)Lcom/google/firebase/encoders/e;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/google/firebase/encoders/json/f;->x(Ljava/lang/Object;Z)Lcom/google/firebase/encoders/json/f;

    .line 5
    return-object p0
.end method

.method public s(Ljava/lang/String;)Lcom/google/firebase/encoders/e;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    new-instance v0, Lcom/google/firebase/encoders/json/f;

    .line 6
    invoke-direct {v0, p0}, Lcom/google/firebase/encoders/json/f;-><init>(Lcom/google/firebase/encoders/json/f;)V

    .line 9
    iput-object v0, p0, Lcom/google/firebase/encoders/json/f;->a:Lcom/google/firebase/encoders/json/f;

    .line 11
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 13
    invoke-virtual {v0, p1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 16
    iget-object p1, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 18
    invoke-virtual {p1}, Landroid/util/JsonWriter;->beginObject()Landroid/util/JsonWriter;

    .line 21
    iget-object p1, p0, Lcom/google/firebase/encoders/json/f;->a:Lcom/google/firebase/encoders/json/f;

    .line 23
    return-object p1
.end method

.method public t(D)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroid/util/JsonWriter;->value(D)Landroid/util/JsonWriter;

    .line 9
    return-object p0
.end method

.method public u(F)Lcom/google/firebase/encoders/json/f;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    float-to-double v1, p1

    .line 7
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(D)Landroid/util/JsonWriter;

    .line 10
    return-object p0
.end method

.method public v(I)Lcom/google/firebase/encoders/json/f;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    int-to-long v1, p1

    .line 7
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 10
    return-object p0
.end method

.method public w(J)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 9
    return-object p0
.end method

.method x(Ljava/lang/Object;Z)Lcom/google/firebase/encoders/json/f;
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    invoke-direct {p0, p1}, Lcom/google/firebase/encoders/json/f;->G(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    new-instance p2, Lcom/google/firebase/encoders/EncodingException;

    .line 11
    if-nez p1, :cond_0

    .line 13
    const/4 p1, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    move-result-object p1

    .line 19
    :goto_0
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    const-string v0, "%s cannot be encoded inline"

    .line 25
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p2

    .line 33
    :cond_1
    if-nez p1, :cond_2

    .line 35
    iget-object p1, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 37
    invoke-virtual {p1}, Landroid/util/JsonWriter;->nullValue()Landroid/util/JsonWriter;

    .line 40
    return-object p0

    .line 41
    :cond_2
    instance-of v0, p1, Ljava/lang/Number;

    .line 43
    if-eqz v0, :cond_3

    .line 45
    iget-object p2, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 47
    check-cast p1, Ljava/lang/Number;

    .line 49
    invoke-virtual {p2, p1}, Landroid/util/JsonWriter;->value(Ljava/lang/Number;)Landroid/util/JsonWriter;

    .line 52
    return-object p0

    .line 53
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    .line 60
    move-result v0

    .line 61
    const/4 v1, 0x0

    .line 62
    if-eqz v0, :cond_b

    .line 64
    instance-of p2, p1, [B

    .line 66
    if-eqz p2, :cond_4

    .line 68
    check-cast p1, [B

    .line 70
    invoke-virtual {p0, p1}, Lcom/google/firebase/encoders/json/f;->F([B)Lcom/google/firebase/encoders/json/f;

    .line 73
    return-object p0

    .line 74
    :cond_4
    iget-object p2, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 76
    invoke-virtual {p2}, Landroid/util/JsonWriter;->beginArray()Landroid/util/JsonWriter;

    .line 79
    instance-of p2, p1, [I

    .line 81
    if-eqz p2, :cond_5

    .line 83
    check-cast p1, [I

    .line 85
    array-length p2, p1

    .line 86
    :goto_1
    if-ge v1, p2, :cond_a

    .line 88
    aget v0, p1, v1

    .line 90
    iget-object v2, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 92
    int-to-long v3, v0

    .line 93
    invoke-virtual {v2, v3, v4}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 96
    add-int/lit8 v1, v1, 0x1

    .line 98
    goto :goto_1

    .line 99
    :cond_5
    instance-of p2, p1, [J

    .line 101
    if-eqz p2, :cond_6

    .line 103
    check-cast p1, [J

    .line 105
    array-length p2, p1

    .line 106
    :goto_2
    if-ge v1, p2, :cond_a

    .line 108
    aget-wide v2, p1, v1

    .line 110
    invoke-virtual {p0, v2, v3}, Lcom/google/firebase/encoders/json/f;->w(J)Lcom/google/firebase/encoders/json/f;

    .line 113
    add-int/lit8 v1, v1, 0x1

    .line 115
    goto :goto_2

    .line 116
    :cond_6
    instance-of p2, p1, [D

    .line 118
    if-eqz p2, :cond_7

    .line 120
    check-cast p1, [D

    .line 122
    array-length p2, p1

    .line 123
    :goto_3
    if-ge v1, p2, :cond_a

    .line 125
    aget-wide v2, p1, v1

    .line 127
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 129
    invoke-virtual {v0, v2, v3}, Landroid/util/JsonWriter;->value(D)Landroid/util/JsonWriter;

    .line 132
    add-int/lit8 v1, v1, 0x1

    .line 134
    goto :goto_3

    .line 135
    :cond_7
    instance-of p2, p1, [Z

    .line 137
    if-eqz p2, :cond_8

    .line 139
    check-cast p1, [Z

    .line 141
    array-length p2, p1

    .line 142
    :goto_4
    if-ge v1, p2, :cond_a

    .line 144
    aget-boolean v0, p1, v1

    .line 146
    iget-object v2, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 148
    invoke-virtual {v2, v0}, Landroid/util/JsonWriter;->value(Z)Landroid/util/JsonWriter;

    .line 151
    add-int/lit8 v1, v1, 0x1

    .line 153
    goto :goto_4

    .line 154
    :cond_8
    instance-of p2, p1, [Ljava/lang/Number;

    .line 156
    if-eqz p2, :cond_9

    .line 158
    check-cast p1, [Ljava/lang/Number;

    .line 160
    array-length p2, p1

    .line 161
    move v0, v1

    .line 162
    :goto_5
    if-ge v0, p2, :cond_a

    .line 164
    aget-object v2, p1, v0

    .line 166
    invoke-virtual {p0, v2, v1}, Lcom/google/firebase/encoders/json/f;->x(Ljava/lang/Object;Z)Lcom/google/firebase/encoders/json/f;

    .line 169
    add-int/lit8 v0, v0, 0x1

    .line 171
    goto :goto_5

    .line 172
    :cond_9
    check-cast p1, [Ljava/lang/Object;

    .line 174
    array-length p2, p1

    .line 175
    move v0, v1

    .line 176
    :goto_6
    if-ge v0, p2, :cond_a

    .line 178
    aget-object v2, p1, v0

    .line 180
    invoke-virtual {p0, v2, v1}, Lcom/google/firebase/encoders/json/f;->x(Ljava/lang/Object;Z)Lcom/google/firebase/encoders/json/f;

    .line 183
    add-int/lit8 v0, v0, 0x1

    .line 185
    goto :goto_6

    .line 186
    :cond_a
    iget-object p1, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 188
    invoke-virtual {p1}, Landroid/util/JsonWriter;->endArray()Landroid/util/JsonWriter;

    .line 191
    return-object p0

    .line 192
    :cond_b
    instance-of v0, p1, Ljava/util/Collection;

    .line 194
    if-eqz v0, :cond_d

    .line 196
    check-cast p1, Ljava/util/Collection;

    .line 198
    iget-object p2, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 200
    invoke-virtual {p2}, Landroid/util/JsonWriter;->beginArray()Landroid/util/JsonWriter;

    .line 203
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 206
    move-result-object p1

    .line 207
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 210
    move-result p2

    .line 211
    if-eqz p2, :cond_c

    .line 213
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 216
    move-result-object p2

    .line 217
    invoke-virtual {p0, p2, v1}, Lcom/google/firebase/encoders/json/f;->x(Ljava/lang/Object;Z)Lcom/google/firebase/encoders/json/f;

    .line 220
    goto :goto_7

    .line 221
    :cond_c
    iget-object p1, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 223
    invoke-virtual {p1}, Landroid/util/JsonWriter;->endArray()Landroid/util/JsonWriter;

    .line 226
    return-object p0

    .line 227
    :cond_d
    instance-of v0, p1, Ljava/util/Map;

    .line 229
    if-eqz v0, :cond_f

    .line 231
    check-cast p1, Ljava/util/Map;

    .line 233
    iget-object p2, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 235
    invoke-virtual {p2}, Landroid/util/JsonWriter;->beginObject()Landroid/util/JsonWriter;

    .line 238
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 241
    move-result-object p1

    .line 242
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 245
    move-result-object p1

    .line 246
    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 249
    move-result p2

    .line 250
    if-eqz p2, :cond_e

    .line 252
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 255
    move-result-object p2

    .line 256
    check-cast p2, Ljava/util/Map$Entry;

    .line 258
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 261
    move-result-object v0

    .line 262
    :try_start_0
    move-object v1, v0

    .line 263
    check-cast v1, Ljava/lang/String;

    .line 265
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 268
    move-result-object p2

    .line 269
    invoke-virtual {p0, v1, p2}, Lcom/google/firebase/encoders/json/f;->C(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/firebase/encoders/json/f;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 272
    goto :goto_8

    .line 273
    :catch_0
    move-exception p1

    .line 274
    new-instance p2, Lcom/google/firebase/encoders/EncodingException;

    .line 276
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 279
    move-result-object v1

    .line 280
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 283
    move-result-object v0

    .line 284
    const-string v1, "Only String keys are currently supported in maps, got %s of type %s instead."

    .line 286
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 289
    move-result-object v0

    .line 290
    invoke-direct {p2, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 293
    throw p2

    .line 294
    :cond_e
    iget-object p1, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 296
    invoke-virtual {p1}, Landroid/util/JsonWriter;->endObject()Landroid/util/JsonWriter;

    .line 299
    return-object p0

    .line 300
    :cond_f
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->d:Ljava/util/Map;

    .line 302
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    move-result-object v1

    .line 306
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    move-result-object v0

    .line 310
    check-cast v0, Lcom/google/firebase/encoders/d;

    .line 312
    if-eqz v0, :cond_10

    .line 314
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/firebase/encoders/json/f;->I(Lcom/google/firebase/encoders/d;Ljava/lang/Object;Z)Lcom/google/firebase/encoders/json/f;

    .line 317
    return-object p0

    .line 318
    :cond_10
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->e:Ljava/util/Map;

    .line 320
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 323
    move-result-object v1

    .line 324
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 327
    move-result-object v0

    .line 328
    check-cast v0, Lcom/google/firebase/encoders/f;

    .line 330
    if-eqz v0, :cond_11

    .line 332
    invoke-interface {v0, p1, p0}, Lcom/google/firebase/encoders/f;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 335
    return-object p0

    .line 336
    :cond_11
    instance-of v0, p1, Ljava/lang/Enum;

    .line 338
    if-eqz v0, :cond_13

    .line 340
    instance-of p2, p1, Lcom/google/firebase/encoders/json/g;

    .line 342
    if-eqz p2, :cond_12

    .line 344
    check-cast p1, Lcom/google/firebase/encoders/json/g;

    .line 346
    invoke-interface {p1}, Lcom/google/firebase/encoders/json/g;->getNumber()I

    .line 349
    move-result p1

    .line 350
    invoke-virtual {p0, p1}, Lcom/google/firebase/encoders/json/f;->v(I)Lcom/google/firebase/encoders/json/f;

    .line 353
    return-object p0

    .line 354
    :cond_12
    check-cast p1, Ljava/lang/Enum;

    .line 356
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 359
    move-result-object p1

    .line 360
    invoke-virtual {p0, p1}, Lcom/google/firebase/encoders/json/f;->y(Ljava/lang/String;)Lcom/google/firebase/encoders/json/f;

    .line 363
    return-object p0

    .line 364
    :cond_13
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->f:Lcom/google/firebase/encoders/d;

    .line 366
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/firebase/encoders/json/f;->I(Lcom/google/firebase/encoders/d;Ljava/lang/Object;Z)Lcom/google/firebase/encoders/json/f;

    .line 369
    return-object p0
.end method

.method public y(Ljava/lang/String;)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    invoke-virtual {v0, p1}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 9
    return-object p0
.end method

.method public z(Ljava/lang/String;D)Lcom/google/firebase/encoders/json/f;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/firebase/encoders/json/f;->L()V

    .line 4
    iget-object v0, p0, Lcom/google/firebase/encoders/json/f;->c:Landroid/util/JsonWriter;

    .line 6
    invoke-virtual {v0, p1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 9
    invoke-virtual {p0, p2, p3}, Lcom/google/firebase/encoders/json/f;->t(D)Lcom/google/firebase/encoders/json/f;

    .line 12
    return-object p0
.end method
