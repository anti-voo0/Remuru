.class Lcom/qiniu/android/storage/f;
.super Lcom/qiniu/android/storage/a;
.source "FormUpload.java"


# instance fields
.field private r:Z

.field private final s:Lcom/qiniu/android/storage/q;

.field private t:Lcom/qiniu/android/http/request/g;


# direct methods
.method protected constructor <init>([BLjava/lang/String;Ljava/lang/String;Lcom/qiniu/android/storage/t;Lcom/qiniu/android/storage/a0;Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Lcom/qiniu/android/storage/a;-><init>([BLjava/lang/String;Ljava/lang/String;Lcom/qiniu/android/storage/t;Lcom/qiniu/android/storage/a0;Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a$b;)V

    .line 4
    move-object p1, p0

    .line 5
    const/4 p2, 0x1

    .line 6
    iput-boolean p2, p1, Lcom/qiniu/android/storage/f;->r:Z

    .line 8
    new-instance p2, Lcom/qiniu/android/storage/q;

    .line 10
    iget-object p3, p1, Lcom/qiniu/android/storage/a;->f:Lcom/qiniu/android/storage/a0;

    .line 12
    iget-object p3, p3, Lcom/qiniu/android/storage/a0;->e:Lcom/qiniu/android/storage/s;

    .line 14
    invoke-direct {p2, p3}, Lcom/qiniu/android/storage/q;-><init>(Lcom/qiniu/android/storage/s;)V

    .line 17
    iput-object p2, p1, Lcom/qiniu/android/storage/f;->s:Lcom/qiniu/android/storage/q;

    .line 19
    return-void
.end method

.method static bridge synthetic s(Lcom/qiniu/android/storage/f;)Lcom/qiniu/android/storage/q;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/storage/f;->s:Lcom/qiniu/android/storage/q;

    .line 3
    return-object p0
.end method


# virtual methods
.method h()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "form"

    .line 3
    return-object v0
.end method

.method protected o()V
    .locals 8

    .prologue
    .line 1
    invoke-super {p0}, Lcom/qiniu/android/storage/a;->o()V

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    const-string v1, "key:"

    .line 8
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    iget-object v1, p0, Lcom/qiniu/android/storage/a;->a:Ljava/lang/String;

    .line 13
    invoke-static {v1}, Lcom/qiniu/android/utils/w;->k(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    const-string v1, " form\u4e0a\u4f20"

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lcom/qiniu/android/utils/q;->k(Ljava/lang/String;)I

    .line 32
    new-instance v1, Lcom/qiniu/android/http/request/g;

    .line 34
    iget-object v2, p0, Lcom/qiniu/android/storage/a;->g:Lcom/qiniu/android/storage/c;

    .line 36
    iget-object v3, p0, Lcom/qiniu/android/storage/a;->f:Lcom/qiniu/android/storage/a0;

    .line 38
    invoke-virtual {p0}, Lcom/qiniu/android/storage/a;->g()Lcom/qiniu/android/http/request/d;

    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {p0}, Lcom/qiniu/android/storage/a;->e()Lcom/qiniu/android/http/request/d;

    .line 45
    move-result-object v5

    .line 46
    iget-object v6, p0, Lcom/qiniu/android/storage/a;->a:Ljava/lang/String;

    .line 48
    iget-object v7, p0, Lcom/qiniu/android/storage/a;->e:Lcom/qiniu/android/storage/t;

    .line 50
    invoke-direct/range {v1 .. v7}, Lcom/qiniu/android/http/request/g;-><init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Lcom/qiniu/android/http/request/d;Lcom/qiniu/android/http/request/d;Ljava/lang/String;Lcom/qiniu/android/storage/t;)V

    .line 53
    iput-object v1, p0, Lcom/qiniu/android/storage/f;->t:Lcom/qiniu/android/http/request/g;

    .line 55
    new-instance v5, Lcom/qiniu/android/storage/f$a;

    .line 57
    invoke-direct {v5, p0}, Lcom/qiniu/android/storage/f$a;-><init>(Lcom/qiniu/android/storage/f;)V

    .line 60
    iget-object v2, p0, Lcom/qiniu/android/storage/a;->c:[B

    .line 62
    iget-object v3, p0, Lcom/qiniu/android/storage/a;->b:Ljava/lang/String;

    .line 64
    iget-boolean v4, p0, Lcom/qiniu/android/storage/f;->r:Z

    .line 66
    new-instance v6, Lcom/qiniu/android/storage/f$b;

    .line 68
    invoke-direct {v6, p0}, Lcom/qiniu/android/storage/f$b;-><init>(Lcom/qiniu/android/storage/f;)V

    .line 71
    invoke-virtual/range {v1 .. v6}, Lcom/qiniu/android/http/request/g;->n([BLjava/lang/String;ZLi8/b;Lcom/qiniu/android/http/request/g$w;)V

    .line 74
    return-void
.end method
